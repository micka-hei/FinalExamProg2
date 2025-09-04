import java.time.Instant;

class Examen {
    private int id;
    private String titre;
    private Cours cours;
    private Instant dateHeure;
    private double coefficient;

    public Examen(int id, String titre, Cours cours, Instant dateHeure, double coefficient) {
        this.id = id;
        this.titre = titre;
        this.cours = cours;
        this.dateHeure = dateHeure;
        this.coefficient = coefficient;
    }

    public int getId() { return id; }
    public String getTitre() { return titre; }
    public Cours getCours() { return cours; }
    public Instant getDateHeure() { return dateHeure; }
    public double getCoefficient() { return coefficient; }
}