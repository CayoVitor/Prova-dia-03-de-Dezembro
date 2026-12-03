package siga;

class Reservado extends EstadoEmprestimo {

    @Override
    String getSituacao() {
        return "RESERVADO";
    }

    @Override
    EstadoEmprestimo emprestar() {
        return new Emprestado();
    }

    @Override
    EstadoEmprestimo anular() {
        return new Encerrado();
    }
}
