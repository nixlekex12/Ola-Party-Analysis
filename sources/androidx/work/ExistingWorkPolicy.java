package androidx.work;

/* JADX INFO: loaded from: classes.dex */
public final enum ExistingWorkPolicy extends Enum<ExistingWorkPolicy> {
    private static final /* synthetic */ ExistingWorkPolicy[] $VALUES = null;
    public static final ExistingWorkPolicy APPEND = null;
    public static final ExistingWorkPolicy APPEND_OR_REPLACE = null;
    public static final ExistingWorkPolicy KEEP = null;
    public static final ExistingWorkPolicy REPLACE = null;

    static {
        ExistingWorkPolicy r0 = new ExistingWorkPolicy("REPLACE", 0);
        REPLACE = r0;
        ExistingWorkPolicy r1 = new ExistingWorkPolicy("KEEP", 1);
        KEEP = r1;
        ExistingWorkPolicy r3 = new ExistingWorkPolicy("APPEND", 2);
        APPEND = r3;
        ExistingWorkPolicy r5 = new ExistingWorkPolicy("APPEND_OR_REPLACE", 3);
        APPEND_OR_REPLACE = r5;
        $VALUES = new ExistingWorkPolicy[]{r0, r1, r3, r5};
    }

    private ExistingWorkPolicy(String r1, int r2) {
        super(r1, r2);
    }

    public static ExistingWorkPolicy valueOf(String r1) {
        return (ExistingWorkPolicy) Enum.valueOf(ExistingWorkPolicy.class, r1);
    }

    public static ExistingWorkPolicy[] values() {
        return (ExistingWorkPolicy[]) $VALUES.clone();
    }
}
