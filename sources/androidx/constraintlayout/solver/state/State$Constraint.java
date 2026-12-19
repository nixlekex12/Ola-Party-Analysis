package androidx.constraintlayout.solver.state;

/* JADX INFO: loaded from: classes.dex */
public final enum State$Constraint extends Enum<State$Constraint> {
    private static final /* synthetic */ State$Constraint[] $VALUES = null;
    public static final State$Constraint BASELINE_TO_BASELINE = null;
    public static final State$Constraint BOTTOM_TO_BOTTOM = null;
    public static final State$Constraint BOTTOM_TO_TOP = null;
    public static final State$Constraint CENTER_HORIZONTALLY = null;
    public static final State$Constraint CENTER_VERTICALLY = null;
    public static final State$Constraint END_TO_END = null;
    public static final State$Constraint END_TO_START = null;
    public static final State$Constraint LEFT_TO_LEFT = null;
    public static final State$Constraint LEFT_TO_RIGHT = null;
    public static final State$Constraint RIGHT_TO_LEFT = null;
    public static final State$Constraint RIGHT_TO_RIGHT = null;
    public static final State$Constraint START_TO_END = null;
    public static final State$Constraint START_TO_START = null;
    public static final State$Constraint TOP_TO_BOTTOM = null;
    public static final State$Constraint TOP_TO_TOP = null;

    static {
        State$Constraint r0 = new State$Constraint("LEFT_TO_LEFT", 0);
        LEFT_TO_LEFT = r0;
        State$Constraint r1 = new State$Constraint("LEFT_TO_RIGHT", 1);
        LEFT_TO_RIGHT = r1;
        State$Constraint r3 = new State$Constraint("RIGHT_TO_LEFT", 2);
        RIGHT_TO_LEFT = r3;
        State$Constraint r5 = new State$Constraint("RIGHT_TO_RIGHT", 3);
        RIGHT_TO_RIGHT = r5;
        State$Constraint r7 = new State$Constraint("START_TO_START", 4);
        START_TO_START = r7;
        State$Constraint r9 = new State$Constraint("START_TO_END", 5);
        START_TO_END = r9;
        State$Constraint r11 = new State$Constraint("END_TO_START", 6);
        END_TO_START = r11;
        State$Constraint r13 = new State$Constraint("END_TO_END", 7);
        END_TO_END = r13;
        State$Constraint r15 = new State$Constraint("TOP_TO_TOP", 8);
        TOP_TO_TOP = r15;
        State$Constraint r14 = new State$Constraint("TOP_TO_BOTTOM", 9);
        TOP_TO_BOTTOM = r14;
        State$Constraint r12 = new State$Constraint("BOTTOM_TO_TOP", 10);
        BOTTOM_TO_TOP = r12;
        State$Constraint r10 = new State$Constraint("BOTTOM_TO_BOTTOM", 11);
        BOTTOM_TO_BOTTOM = r10;
        State$Constraint r8 = new State$Constraint("BASELINE_TO_BASELINE", 12);
        BASELINE_TO_BASELINE = r8;
        State$Constraint r6 = new State$Constraint("CENTER_HORIZONTALLY", 13);
        CENTER_HORIZONTALLY = r6;
        State$Constraint r4 = new State$Constraint("CENTER_VERTICALLY", 14);
        CENTER_VERTICALLY = r4;
        $VALUES = new State$Constraint[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4};
    }

    private State$Constraint(String r1, int r2) {
        super(r1, r2);
    }

    public static State$Constraint valueOf(String r1) {
        return (State$Constraint) Enum.valueOf(State$Constraint.class, r1);
    }

    public static State$Constraint[] values() {
        return (State$Constraint[]) $VALUES.clone();
    }
}
