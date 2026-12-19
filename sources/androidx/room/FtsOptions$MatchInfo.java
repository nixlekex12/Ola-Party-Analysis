package androidx.room;

/* JADX INFO: loaded from: classes.dex */
public final enum FtsOptions$MatchInfo extends Enum<FtsOptions$MatchInfo> {
    private static final /* synthetic */ FtsOptions$MatchInfo[] $VALUES = null;
    public static final FtsOptions$MatchInfo FTS3 = null;
    public static final FtsOptions$MatchInfo FTS4 = null;

    static {
        FtsOptions$MatchInfo r0 = new FtsOptions$MatchInfo("FTS3", 0);
        FTS3 = r0;
        FtsOptions$MatchInfo r1 = new FtsOptions$MatchInfo("FTS4", 1);
        FTS4 = r1;
        $VALUES = new FtsOptions$MatchInfo[]{r0, r1};
    }

    private FtsOptions$MatchInfo(String r1, int r2) {
        super(r1, r2);
    }

    public static FtsOptions$MatchInfo valueOf(String r1) {
        return (FtsOptions$MatchInfo) Enum.valueOf(FtsOptions$MatchInfo.class, r1);
    }

    public static FtsOptions$MatchInfo[] values() {
        return (FtsOptions$MatchInfo[]) $VALUES.clone();
    }
}
