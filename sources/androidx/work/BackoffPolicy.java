package androidx.work;

/* JADX INFO: loaded from: classes.dex */
public final enum BackoffPolicy extends Enum<BackoffPolicy> {
    private static final /* synthetic */ BackoffPolicy[] $VALUES = null;
    public static final BackoffPolicy EXPONENTIAL = null;
    public static final BackoffPolicy LINEAR = null;

    static {
        BackoffPolicy r0 = new BackoffPolicy("EXPONENTIAL", 0);
        EXPONENTIAL = r0;
        BackoffPolicy r1 = new BackoffPolicy("LINEAR", 1);
        LINEAR = r1;
        $VALUES = new BackoffPolicy[]{r0, r1};
    }

    private BackoffPolicy(String r1, int r2) {
        super(r1, r2);
    }

    public static BackoffPolicy valueOf(String r1) {
        return (BackoffPolicy) Enum.valueOf(BackoffPolicy.class, r1);
    }

    public static BackoffPolicy[] values() {
        return (BackoffPolicy[]) $VALUES.clone();
    }
}
