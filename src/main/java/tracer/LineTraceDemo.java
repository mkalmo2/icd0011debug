package tracer;

import com.sun.jdi.*;
import com.sun.jdi.connect.*;
import com.sun.jdi.event.*;
import com.sun.jdi.request.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class LineTraceDemo {

    public static void main(String[] args) throws Exception {
        VirtualMachineManager vmm = Bootstrap.virtualMachineManager();

        AttachingConnector connector = getAttachingConnector(vmm);

        Map<String, Connector.Argument> env = connector.defaultArguments();
        env.get("hostname").setValue("localhost");
        env.get("port").setValue("5005");

        VirtualMachine vm = connector.attach(env);
        System.out.println("Attached to the target JVM");

        EventRequestManager erm = vm.eventRequestManager();
        ThreadReference mainThread = vm.allThreads().getFirst();

        // Create a StepRequest that steps through every line
        StepRequest stepRequest = erm.createStepRequest(mainThread, StepRequest.STEP_LINE, StepRequest.STEP_INTO);
        stepRequest.setSuspendPolicy(StepRequest.SUSPEND_EVENT_THREAD);
        stepRequest.enable();

        EventQueue queue = vm.eventQueue();
        while (true) {
            EventSet eventSet = queue.remove();

            getExecutedLineNumber(eventSet).ifPresent(System.out::println);

            eventSet.resume();
        }
    }

    private static void dumpVariables(StepEvent stepEvent) {
        try {
            StackFrame stackFrame = stepEvent.thread().frame(0);
            List<LocalVariable> localVariables = stackFrame.visibleVariables();

            System.out.println("---------variables-------------");
            for (LocalVariable variable : localVariables) {
                Value value = stackFrame.getValue(variable);
                System.out.printf("%s: %s%n", variable.name(), value);
            }
            System.out.println("-------------------------------");

        } catch (AbsentInformationException e) {
            throw new RuntimeException("Debug information is not available for this method.");
        } catch (IncompatibleThreadStateException e) {
            throw new RuntimeException(e);
        }
    }

    private static Optional<Integer> getExecutedLineNumber(EventSet eventSet) {
        for (Event event : eventSet) {
            if (event instanceof StepEvent stepEvent) {
                Method method = stepEvent.location().method();

                if (TargetApp.class.getName().equals(
                        method.declaringType().name()) && method.name().equals("runMyTargetProgram")) {

                    int lineNumber = stepEvent.location().lineNumber();

                    if (lineNumber == 13) {
                        System.out.println("-----------------start-------------------");
                    }

                    if (lineNumber == 17) {
                        dumpVariables(stepEvent);
                    }

                    return Optional.of(lineNumber);
                }
            }
        }

        return Optional.empty();
    }

    private static AttachingConnector getAttachingConnector(VirtualMachineManager vmm) {
        for (AttachingConnector ac : vmm.attachingConnectors()) {
            if (ac.name().equals("com.sun.jdi.SocketAttach")) {
                return ac;
            }
        }

        throw new IllegalStateException("No socket attaching connector found.");
    }
}
