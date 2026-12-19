package io.objectbox.annotation;

/* JADX INFO: loaded from: classes10.dex */
public final enum ConflictStrategy extends Enum<ConflictStrategy> {
    private static final /* synthetic */ ConflictStrategy[] $VALUES = null;
    public static final ConflictStrategy FAIL = null;
    public static final ConflictStrategy REPLACE = null;

    static {
        ConflictStrategy r0 = new ConflictStrategy("FAIL", 0);
        FAIL = r0;
        ConflictStrategy r1 = new ConflictStrategy("REPLACE", 1);
        REPLACE = r1;
        $VALUES = new ConflictStrategy[]{r0, r1};
    }

    private ConflictStrategy(String r1, int r2) {
        super(r1, r2);
    }

    public static ConflictStrategy valueOf(String r1) {
        return (ConflictStrategy) Enum.valueOf(ConflictStrategy.class, r1);
    }

    public static ConflictStrategy[] values() {
        return (ConflictStrategy[]) $VALUES.clone();
    }
}
