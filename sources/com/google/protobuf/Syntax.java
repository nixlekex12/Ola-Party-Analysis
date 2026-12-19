package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
public final enum Syntax extends Enum<Syntax> implements x.c {
    private static final /* synthetic */ Syntax[] $VALUES = null;
    public static final Syntax SYNTAX_PROTO2 = null;
    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final Syntax SYNTAX_PROTO3 = null;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    public static final Syntax UNRECOGNIZED = null;
    private static final x.d<Syntax> internalValueMap = null;
    private final int value;

    private static final class b implements x.e {
        static final x.e INSTANCE = null;

        static {
            INSTANCE = new b();
        }

        private b() {
        }

        @Override // com.google.protobuf.x.e
        public boolean isInRange(int r1) {
            if (Syntax.forNumber(r1) == null) goto L5;
            return true;
        L5:
            return false;
        }
    }

    private static /* synthetic */ Syntax[] $values() {
        return new Syntax[]{SYNTAX_PROTO2, SYNTAX_PROTO3, UNRECOGNIZED};
    }

    static {
        SYNTAX_PROTO2 = new Syntax("SYNTAX_PROTO2", 0, 0);
        SYNTAX_PROTO3 = new Syntax("SYNTAX_PROTO3", 1, 1);
        UNRECOGNIZED = new Syntax("UNRECOGNIZED", 2, -1);
        $VALUES = $values();
        internalValueMap = new a();
    }

    private Syntax(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Syntax forNumber(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return null;
    L8:
        return SYNTAX_PROTO3;
    L10:
        return SYNTAX_PROTO2;
    }

    public static x.d<Syntax> internalGetValueMap() {
        return internalValueMap;
    }

    public static x.e internalGetVerifier() {
        return b.INSTANCE;
    }

    @Deprecated
    public static Syntax valueOf(int r0) {
        return forNumber(r0);
    }

    public static Syntax valueOf(String r1) {
        return (Syntax) Enum.valueOf(Syntax.class, r1);
    }

    public static Syntax[] values() {
        return (Syntax[]) $VALUES.clone();
    }

    @Override // com.google.protobuf.x.c
    public final int getNumber() {
        if (this == UNRECOGNIZED) goto L7;
        return this.value;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
