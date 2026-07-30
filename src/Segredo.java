public class Segredo {
    static void main() {
    String segredo = "777";
    String tentativa = "";

    while (!segredo.equals(tentativa)){
        IO.println(("Errou"));
        tentativa = IO.readln("Digtie o segredo");
    }
        IO.println("Parebéns vc acertou");
    }
}