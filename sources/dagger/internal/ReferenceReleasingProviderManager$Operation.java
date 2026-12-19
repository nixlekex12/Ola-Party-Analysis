package dagger.internal;

/* JADX INFO: loaded from: classes10.dex */
abstract enum ReferenceReleasingProviderManager$Operation extends Enum<ReferenceReleasingProviderManager$Operation> {
    private static final /* synthetic */ ReferenceReleasingProviderManager$Operation[] $VALUES = null;
    public static final ReferenceReleasingProviderManager$Operation RELEASE = null;
    public static final ReferenceReleasingProviderManager$Operation RESTORE = null;

    static {
        final String r1 = "RELEASE";
        final int r2 = 0;
        ReferenceReleasingProviderManager$Operation r0 = new AnonymousClass1(r1, r2);
        RELEASE = r0;
        final String r3 = "RESTORE";
        final int r4 = 1;
        ReferenceReleasingProviderManager$Operation r5 = new AnonymousClass2(r3, r4);
        RESTORE = r5;
        $VALUES = new ReferenceReleasingProviderManager$Operation[]{r0, r5};
    }

    private ReferenceReleasingProviderManager$Operation(String r1, int r2) {
        super(r1, r2);
    }

    /* synthetic */ ReferenceReleasingProviderManager$Operation(String r1, int r2, f r3) {
        this(r1, r2);
    }

    public static ReferenceReleasingProviderManager$Operation valueOf(String r1) {
        return (ReferenceReleasingProviderManager$Operation) Enum.valueOf(ReferenceReleasingProviderManager$Operation.class, r1);
    }

    public static ReferenceReleasingProviderManager$Operation[] values() {
        return (ReferenceReleasingProviderManager$Operation[]) $VALUES.clone();
    }

    abstract void execute(e<?> r1);
}
