package androidx.constraintlayout.solver.state;

/* JADX INFO: loaded from: classes.dex */
public final enum State$Helper extends Enum<State$Helper> {
    private static final /* synthetic */ State$Helper[] $VALUES = null;
    public static final State$Helper ALIGN_HORIZONTALLY = null;
    public static final State$Helper ALIGN_VERTICALLY = null;
    public static final State$Helper BARRIER = null;
    public static final State$Helper FLOW = null;
    public static final State$Helper HORIZONTAL_CHAIN = null;
    public static final State$Helper LAYER = null;
    public static final State$Helper VERTICAL_CHAIN = null;

    static {
        State$Helper r0 = new State$Helper("HORIZONTAL_CHAIN", 0);
        HORIZONTAL_CHAIN = r0;
        State$Helper r1 = new State$Helper("VERTICAL_CHAIN", 1);
        VERTICAL_CHAIN = r1;
        State$Helper r3 = new State$Helper("ALIGN_HORIZONTALLY", 2);
        ALIGN_HORIZONTALLY = r3;
        State$Helper r5 = new State$Helper("ALIGN_VERTICALLY", 3);
        ALIGN_VERTICALLY = r5;
        State$Helper r7 = new State$Helper("BARRIER", 4);
        BARRIER = r7;
        State$Helper r9 = new State$Helper("LAYER", 5);
        LAYER = r9;
        State$Helper r11 = new State$Helper("FLOW", 6);
        FLOW = r11;
        $VALUES = new State$Helper[]{r0, r1, r3, r5, r7, r9, r11};
    }

    private State$Helper(String r1, int r2) {
        super(r1, r2);
    }

    public static State$Helper valueOf(String r1) {
        return (State$Helper) Enum.valueOf(State$Helper.class, r1);
    }

    public static State$Helper[] values() {
        return (State$Helper[]) $VALUES.clone();
    }
}
