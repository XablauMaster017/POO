/**
 * RN03 - Exceção customizada CHECKED.
 *
 * Estende Exception: o compilador OBRIGA tratamento via try-catch
 * ou declaração "throws" em quem chama. Lançada quando a RAM do servidor
 * seria ultrapassada ao alocar mais um container.
 */
public class CapacidadeExcedidaException extends Exception {

    public CapacidadeExcedidaException(String mensagem) {
        super(mensagem);
    }
}
