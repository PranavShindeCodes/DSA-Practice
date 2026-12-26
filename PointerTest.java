public class PointerTest {
    int data;
    PointerTest next;

    public static void main(String args[]) {

        PointerTest obj = new PointerTest();
        PointerTest obj2 = new PointerTest();
        obj.data = 100;
        obj2.data = 200;
        obj.next = obj2;
        System.out.println(obj.next.data);

    }
}
