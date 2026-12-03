package siga;

abstract class EstadoEmprestimo {

    abstract String getSituacao();

    EstadoEmprestimo emprestar() {
        throw operacaoInvalida("emprestar");
    }

    EstadoEmprestimo restituir() {
        throw operacaoInvalida("restituir");
    }

    EstadoEmprestimo anular() {
        throw operacaoInvalida("anular");
    }

    private IllegalStateException operacaoInvalida(String operacao) {
        return new IllegalStateException(
                "Nao e possivel " + operacao + " em " + getSituacao() + ".");
    }
}
