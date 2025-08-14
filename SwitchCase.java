public class SwitchCase {
    public static void main(String[] args) {
        int diaDasemana=4;
        String nomeDodia;
        switch (diaDasemana) {
            case 1:nomeDodia="Domingo";break;
            case 2:nomeDodia="Segunda";break;
            case 3:nomeDodia="Terça";break;
            case 4:nomeDodia="Quarta";break;
            case 5:nomeDodia="Quinta";break;
            case 6:nomeDodia="Sexta";break;
            case 7:nomeDodia="Sábado";break;
            default:nomeDodia="Dia inválido";
        }
        System.out.println(nomeDodia);

    }
}
