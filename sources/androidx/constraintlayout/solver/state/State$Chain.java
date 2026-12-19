package androidx.constraintlayout.solver.state;

/* JADX INFO: loaded from: classes.dex */
public final enum State$Chain extends Enum<State$Chain> {
    private static final /* synthetic */ State$Chain[] $VALUES = null;
    public static final State$Chain PACKED = null;
    public static final State$Chain SPREAD = null;
    public static final State$Chain SPREAD_INSIDE = null;

    static {
        State$Chain r0 = new State$Chain("SPREAD", 0);
        SPREAD = r0;
        State$Chain r1 = new State$Chain("SPREAD_INSIDE", 1);
        SPREAD_INSIDE = r1;
        State$Chain r3 = new State$Chain("PACKED", 2);
        PACKED = r3;
        $VALUES = new State$Chain[]{r0, r1, r3};
    }

    private State$Chain(String r1, int r2) {
        super(r1, r2);
    }

    public static State$Chain valueOf(String r1) {
        return (State$Chain) Enum.valueOf(State$Chain.class, r1);
    }

    public static State$Chain[] values() {
        return (State$Chain[]) $VALUES.clone();
    }
}
