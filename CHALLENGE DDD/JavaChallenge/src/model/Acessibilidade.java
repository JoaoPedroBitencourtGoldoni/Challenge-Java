package model;

public class Acessibilidade {
    private boolean modoVozAtivado;
    private boolean modoLeituraTela;
    private boolean feedbackTatilAtivado;


    public Acessibilidade(boolean modoVozAtivado, boolean modoLeituraTela, boolean feedbackTatilAtivado) {
        this.modoVozAtivado = modoVozAtivado;
        this.modoLeituraTela = modoLeituraTela;
        this.feedbackTatilAtivado = feedbackTatilAtivado;
    }


    public boolean isModoVozAtivado() {
        return modoVozAtivado;
    }

    public void setModoVozAtivado(boolean modoVozAtivado) {
        this.modoVozAtivado = modoVozAtivado;
    }

    public boolean isModoLeituraTela() {
        return modoLeituraTela;
    }

    public void setModoLeituraTela(boolean modoLeituraTela) {
        this.modoLeituraTela = modoLeituraTela;
    }

    public boolean isFeedbackTatilAtivado() {
        return feedbackTatilAtivado;
    }

    public void setFeedbackTatilAtivado(boolean feedbackTatilAtivado) {
        this.feedbackTatilAtivado = feedbackTatilAtivado;
    }


    public void ativarModoVoz() {
        System.out.println("Modo voz ativado.");
        this.modoVozAtivado = true;
    }

    public void ativarLeituraTela() {
        System.out.println("Leitura de tela ativada.");
        this.modoLeituraTela = true;
    }

    public void ativarFeedbackTatil() {
        System.out.println("Feedback tátil ativado.");
        this.feedbackTatilAtivado = true;
    }
}
