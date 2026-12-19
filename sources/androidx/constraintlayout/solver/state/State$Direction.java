package androidx.constraintlayout.solver.state;

/* JADX INFO: loaded from: classes.dex */
public final enum State$Direction extends Enum<State$Direction> {
    private static final /* synthetic */ State$Direction[] $VALUES = null;
    public static final State$Direction BOTTOM = null;
    public static final State$Direction END = null;
    public static final State$Direction LEFT = null;
    public static final State$Direction RIGHT = null;
    public static final State$Direction START = null;
    public static final State$Direction TOP = null;

    static {
        State$Direction r0 = new State$Direction("LEFT", 0);
        LEFT = r0;
        State$Direction r1 = new State$Direction("RIGHT", 1);
        RIGHT = r1;
        State$Direction r3 = new State$Direction("START", 2);
        START = r3;
        State$Direction r5 = new State$Direction("END", 3);
        END = r5;
        State$Direction r7 = new State$Direction("TOP", 4);
        TOP = r7;
        State$Direction r9 = new State$Direction("BOTTOM", 5);
        BOTTOM = r9;
        $VALUES = new State$Direction[]{r0, r1, r3, r5, r7, r9};
    }

    private State$Direction(String r1, int r2) {
        super(r1, r2);
    }

    public static State$Direction valueOf(String r1) {
        return (State$Direction) Enum.valueOf(State$Direction.class, r1);
    }

    public static State$Direction[] values() {
        return (State$Direction[]) $VALUES.clone();
    }
}
