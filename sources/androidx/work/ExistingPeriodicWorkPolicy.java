package androidx.work;

/* JADX INFO: loaded from: classes.dex */
public final enum ExistingPeriodicWorkPolicy extends Enum<ExistingPeriodicWorkPolicy> {
    private static final /* synthetic */ ExistingPeriodicWorkPolicy[] $VALUES = null;
    public static final ExistingPeriodicWorkPolicy KEEP = null;
    public static final ExistingPeriodicWorkPolicy REPLACE = null;

    static {
        ExistingPeriodicWorkPolicy r0 = new ExistingPeriodicWorkPolicy("REPLACE", 0);
        REPLACE = r0;
        ExistingPeriodicWorkPolicy r1 = new ExistingPeriodicWorkPolicy("KEEP", 1);
        KEEP = r1;
        $VALUES = new ExistingPeriodicWorkPolicy[]{r0, r1};
    }

    private ExistingPeriodicWorkPolicy(String r1, int r2) {
        super(r1, r2);
    }

    public static ExistingPeriodicWorkPolicy valueOf(String r1) {
        return (ExistingPeriodicWorkPolicy) Enum.valueOf(ExistingPeriodicWorkPolicy.class, r1);
    }

    public static ExistingPeriodicWorkPolicy[] values() {
        return (ExistingPeriodicWorkPolicy[]) $VALUES.clone();
    }
}
