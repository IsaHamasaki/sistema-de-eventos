package model;

public enum Categoria {
	 	TECNOLOGIA("Tecnologia"),
	    CULTURA("Cultura"),
	    ESPORTE("Esporte"),
	    SHOW("Show"),
	    CONFERENCIA("Conferência"),
	    GASTRONOMIA("Gastronomia"),
	    OUTRO("Outro");

	    private final String descricao;

	    Categoria(String descricao) {
	        this.descricao = descricao;
	    }

	    @Override
	    public String toString() {
	        return descricao;
	    }
}
