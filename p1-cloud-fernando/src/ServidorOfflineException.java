/**
 * RN03 - Exceção customizada UNCHECKED.
 *
 * Estende RuntimeException: não obriga try-catch nem declaração "throws".
 * Lançada quando se tenta alocar um container em um servidor desligado.
 */
public class ServidorOfflineException extends RuntimeException {

    public ServidorOfflineException(String mensagem) {
        super(mensagem);
    }
}
