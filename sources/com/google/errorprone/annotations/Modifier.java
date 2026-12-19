package com.google.errorprone.annotations;

/* JADX INFO: loaded from: classes2.dex */
public final enum Modifier extends Enum<Modifier> {
    private static final /* synthetic */ Modifier[] $VALUES = null;
    public static final Modifier ABSTRACT = null;
    public static final Modifier DEFAULT = null;
    public static final Modifier FINAL = null;
    public static final Modifier NATIVE = null;
    public static final Modifier PRIVATE = null;
    public static final Modifier PROTECTED = null;
    public static final Modifier PUBLIC = null;
    public static final Modifier STATIC = null;
    public static final Modifier STRICTFP = null;
    public static final Modifier SYNCHRONIZED = null;
    public static final Modifier TRANSIENT = null;
    public static final Modifier VOLATILE = null;

    static {
        Modifier r0 = new Modifier("PUBLIC", 0);
        PUBLIC = r0;
        Modifier r1 = new Modifier("PROTECTED", 1);
        PROTECTED = r1;
        Modifier r3 = new Modifier("PRIVATE", 2);
        PRIVATE = r3;
        Modifier r5 = new Modifier("ABSTRACT", 3);
        ABSTRACT = r5;
        Modifier r7 = new Modifier("DEFAULT", 4);
        DEFAULT = r7;
        Modifier r9 = new Modifier("STATIC", 5);
        STATIC = r9;
        Modifier r11 = new Modifier("FINAL", 6);
        FINAL = r11;
        Modifier r13 = new Modifier("TRANSIENT", 7);
        TRANSIENT = r13;
        Modifier r15 = new Modifier("VOLATILE", 8);
        VOLATILE = r15;
        Modifier r14 = new Modifier("SYNCHRONIZED", 9);
        SYNCHRONIZED = r14;
        Modifier r12 = new Modifier("NATIVE", 10);
        NATIVE = r12;
        Modifier r10 = new Modifier("STRICTFP", 11);
        STRICTFP = r10;
        $VALUES = new Modifier[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10};
    }

    private Modifier(String r1, int r2) {
        super(r1, r2);
    }

    public static Modifier valueOf(String r1) {
        return (Modifier) Enum.valueOf(Modifier.class, r1);
    }

    public static Modifier[] values() {
        return (Modifier[]) $VALUES.clone();
    }
}
