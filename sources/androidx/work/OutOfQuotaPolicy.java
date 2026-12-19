package androidx.work;

/* JADX INFO: loaded from: classes.dex */
public final enum OutOfQuotaPolicy extends Enum<OutOfQuotaPolicy> {
    private static final /* synthetic */ OutOfQuotaPolicy[] $VALUES = null;
    public static final OutOfQuotaPolicy DROP_WORK_REQUEST = null;
    public static final OutOfQuotaPolicy RUN_AS_NON_EXPEDITED_WORK_REQUEST = null;

    static {
        OutOfQuotaPolicy r0 = new OutOfQuotaPolicy("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
        RUN_AS_NON_EXPEDITED_WORK_REQUEST = r0;
        OutOfQuotaPolicy r1 = new OutOfQuotaPolicy("DROP_WORK_REQUEST", 1);
        DROP_WORK_REQUEST = r1;
        $VALUES = new OutOfQuotaPolicy[]{r0, r1};
    }

    private OutOfQuotaPolicy(String r1, int r2) {
        super(r1, r2);
    }

    public static OutOfQuotaPolicy valueOf(String r1) {
        return (OutOfQuotaPolicy) Enum.valueOf(OutOfQuotaPolicy.class, r1);
    }

    public static OutOfQuotaPolicy[] values() {
        return (OutOfQuotaPolicy[]) $VALUES.clone();
    }
}
