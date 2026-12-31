//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Repository test = new Repository();

    test.add("test.txt");
    test.commit("Erste Datei");

    test.commit("A");
    test.commit("B");
    test.createBranch("feature");
    test.checkout("feature");
    test.commit("C");
    test.log();              // C, B, A, Erste Datei
    test.checkout("main");
    test.log();              // B, A, Erste Datei
}
