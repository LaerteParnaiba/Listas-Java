package Q6;

public class ExcecaoComCausa {

    static class ProcessamentoException extends Exception {
        ProcessamentoException(String mensagem, Throwable causa) {
            super(mensagem, causa);
        }
    }

    static int converter(String texto) throws ProcessamentoException {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new ProcessamentoException("Falha ao processar o valor", e);
        }
    }

    public static void main(String[] args) {
        try {
            converter("abc");
        } catch (ProcessamentoException e) {
            Throwable causa = e.getCause();

            System.out.println("Exceção relançada: " + e.getMessage());
            System.out.println("Tipo da causa: " + causa.getClass().getSimpleName());
            System.out.println("Mensagem da causa: " + causa.getMessage());
        }
    }
}
