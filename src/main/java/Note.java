import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

class Note {
    private Etudiant etudiant;
    private Examen examen;
    private List<NoteChange> historique;

    public Note(Etudiant etudiant, Examen examen, double valeurInitiale, Instant dateInitiale, String motifInitial) {
        this.etudiant = etudiant;
        this.examen = examen;
        this.historique = new ArrayList<>();
        this.historique.add(new NoteChange(valeurInitiale, dateInitiale, motifInitial));
    }

    public void ajouterChangement(double nouvelleValeur, Instant date, String motif) {
        historique.add(new NoteChange(nouvelleValeur, date, motif));
    }

    public double getValeurActuelle() {
        if (historique.isEmpty()) return 0;
        return historique.get(historique.size() - 1).getValeur();
    }

    public double getValeurA(Instant t) {
        double valeur = 0;
        for (NoteChange changement : historique) {
            if (!changement.getDateHeure().isAfter(t)) {
                valeur = changement.getValeur();
            } else {
                break;
            }
        }
        return valeur;
    }

    public Etudiant getEtudiant() { return etudiant; }
    public Examen getExamen() { return examen; }
    class NoteChange {
        private double valeur;
        private Instant dateHeure;
        private String motif;

        public NoteChange(double valeur, Instant dateHeure, String motif) {
            this.valeur = valeur;
            this.dateHeure = dateHeure;
            this.motif = motif;
        }

        public double getValeur() { return valeur; }
        public Instant getDateHeure() { return dateHeure; }
        public String getMotif() { return motif; }
    }
    class GestionNotes {
        private List<Note> notes;
        private List<Examen> examens;
        private List<Cours> cours;

        public GestionNotes() {
            this.notes = new ArrayList<>();
            this.examens = new ArrayList<>();
            this.cours = new ArrayList<>();
        }

        public void ajouterNote(Note note) {
            notes.add(note);
        }

        public void ajouterExamen(Examen examen) {
            examens.add(examen);
        }

        public void ajouterCours(Cours cours) {
            this.cours.add(cours);
        }

        public double getExamGrade(Examen exam, Etudiant student, Instant t) {
            for (Note note : notes) {
                if (note.getExamen().equals(exam) && note.getEtudiant().equals(student)) {
                    return note.getValeurA(t);
                }
            }
            return 0; // Retourne 0 si aucune note trouvée
        }

        public double getCourseGrade(Cours course, Etudiant student, Instant t) {
            double totalNotes = 0;
            double totalCoefficients = 0;

            for (Examen exam : examens) {
                if (exam.getCours().equals(course)) {
                    double note = getExamGrade(exam, student, t);
                    double coefficient = exam.getCoefficient();

                    totalNotes += note * coefficient;
                    totalCoefficients += coefficient;
                }
            }

            if (totalCoefficients == 0) return 0;
            return totalNotes / totalCoefficients;
        }
    }

}