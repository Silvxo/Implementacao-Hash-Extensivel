import src.Tests;

public class Main {
    public static void main(String[] args) {
    Tests test1 = new Tests(2, "tests//test_insert.txt");
    test1.runTest();
    Tests test2 = new Tests(2, "tests//test_split_depthIncrease.txt");
    test2.runTest();
    Tests test3 = new Tests(2, "tests//testeGenerico.txt");
    test3.runTest();
    Tests test4 = new Tests(2, "tests//test_search.txt");
    test4.runTest();
    Tests test5 = new Tests(3, "tests//test_insert_bigger_bucket.txt");
    test5.runTest();
    Tests test6 = new Tests(2, "tests//test_insert_and_remove.txt");
    test6.runTest();
    }
}
