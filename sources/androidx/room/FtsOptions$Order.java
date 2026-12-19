package androidx.room;

/* JADX INFO: loaded from: classes.dex */
public final enum FtsOptions$Order extends Enum<FtsOptions$Order> {
    private static final /* synthetic */ FtsOptions$Order[] $VALUES = null;
    public static final FtsOptions$Order ASC = null;
    public static final FtsOptions$Order DESC = null;

    static {
        FtsOptions$Order r0 = new FtsOptions$Order("ASC", 0);
        ASC = r0;
        FtsOptions$Order r1 = new FtsOptions$Order("DESC", 1);
        DESC = r1;
        $VALUES = new FtsOptions$Order[]{r0, r1};
    }

    private FtsOptions$Order(String r1, int r2) {
        super(r1, r2);
    }

    public static FtsOptions$Order valueOf(String r1) {
        return (FtsOptions$Order) Enum.valueOf(FtsOptions$Order.class, r1);
    }

    public static FtsOptions$Order[] values() {
        return (FtsOptions$Order[]) $VALUES.clone();
    }
}
