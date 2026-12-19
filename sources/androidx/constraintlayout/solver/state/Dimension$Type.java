package androidx.constraintlayout.solver.state;

/* JADX INFO: loaded from: classes.dex */
public final enum Dimension$Type extends Enum<Dimension$Type> {
    private static final /* synthetic */ Dimension$Type[] $VALUES = null;
    public static final Dimension$Type FIXED = null;
    public static final Dimension$Type MATCH_CONSTRAINT = null;
    public static final Dimension$Type MATCH_PARENT = null;
    public static final Dimension$Type WRAP = null;

    static {
        Dimension$Type r0 = new Dimension$Type("FIXED", 0);
        FIXED = r0;
        Dimension$Type r1 = new Dimension$Type("WRAP", 1);
        WRAP = r1;
        Dimension$Type r3 = new Dimension$Type("MATCH_PARENT", 2);
        MATCH_PARENT = r3;
        Dimension$Type r5 = new Dimension$Type("MATCH_CONSTRAINT", 3);
        MATCH_CONSTRAINT = r5;
        $VALUES = new Dimension$Type[]{r0, r1, r3, r5};
    }

    private Dimension$Type(String r1, int r2) {
        super(r1, r2);
    }

    public static Dimension$Type valueOf(String r1) {
        return (Dimension$Type) Enum.valueOf(Dimension$Type.class, r1);
    }

    public static Dimension$Type[] values() {
        return (Dimension$Type[]) $VALUES.clone();
    }
}
