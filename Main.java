public class Main {
    public static void main(String[] args) {
        Segment s = new SegmentDiscontinu(
                new SegmentPlein(),
                new SegmentDiscontinu(
                        new SegmentDiscontinu(new SegmentPlein(), new SegmentVide()),
                        new SegmentPlein()));

        System.out.println(" Remplissage initial = " + s.remplissage());
        Segment s2 = s.simplification();
        System.out.println(" Après simplification : " + s2);
        System.out.println(" Remplissage simplifié = " + s2.remplissage());

    }

}
