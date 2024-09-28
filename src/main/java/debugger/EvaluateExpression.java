package debugger;

public class EvaluateExpression {

    public static void main(String[] args) {
        Person person = new Person("Alice", 20);

        if (someCondition() && getPerson().equals(person)) {
            // do sth
        }
    }

    private static Person getPerson() {
        return new Person("Bob", 21);
    }

    private static boolean someCondition() {
        return true;
    }


}
