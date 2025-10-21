public class SegmentDiscontinu implements Segment {
    private final Segment gauche;
    private final Segment droite;

    public SegmentDiscontinu(Segment g, Segment d) {
        this.gauche = g;
        this.droite = d;
    }

    @Override
    public float remplissage() {
        return (gauche.remplissage() + droite.remplissage()) / 2.0f;
    }

    @Override
    public Segment simplification() {
        Segment s1 = gauche.simplification();
        Segment s2 = droite.simplification();

        if (s1 instanceof SegmentContinu && s2 instanceof SegmentContinu
                && s1.getClass() == s2.getClass()) {
            return s1;
        } else {
            return new SegmentDiscontinu(s1, s2);
        }
    }

    @Override
    public String toString() {
        return "Discontinu (" + gauche + " et " + droite + ")";
    }
}
