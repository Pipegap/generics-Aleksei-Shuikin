package firstTask;

public class PairRunner {

    public static void main(String[] args) {
        Pair<Integer, String> pair1 = new Pair<>();
        Pair<Boolean, String > pair2 = new Pair<>();
        Pair<Double, Character> pair3 = new Pair<>();

        pair1.setFirst(1);
        pair1.setSecond("Номер 1");

        pair2.setFirst(true);
        pair2.setSecond("Да");

        pair3.setFirst(12.2);
        pair3.setSecond('P');
        System.out.println("Пара 1: {" + pair1.getFirst() + "; " + pair1.getSecond() + "}\n" +
                "Пара 2: {" + pair2.getFirst() + "; " + pair2.getSecond() + "}\n" +
                "Пара 3: {" + pair3.getFirst() + "; " + pair3.getSecond() + "}");
    }

}
