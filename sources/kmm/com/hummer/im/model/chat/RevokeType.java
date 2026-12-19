package kmm.com.hummer.im.model.chat;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum RevokeType extends Enum<RevokeType> {
    private static final /* synthetic */ RevokeType[] $VALUES = null;
    public static final RevokeType ReportRevoke = null;
    public static final RevokeType Unrecognized = null;
    public static final RevokeType UserRevoke = null;

    private static final /* synthetic */ RevokeType[] $values() {
        return new RevokeType[]{UserRevoke, ReportRevoke, Unrecognized};
    }

    static {
        UserRevoke = new RevokeType("UserRevoke", 0);
        ReportRevoke = new RevokeType("ReportRevoke", 1);
        Unrecognized = new RevokeType("Unrecognized", 2);
        $VALUES = $values();
    }

    private RevokeType(String r1, int r2) {
        super(r1, r2);
    }

    public static RevokeType valueOf(String r1) {
        return (RevokeType) Enum.valueOf(RevokeType.class, r1);
    }

    public static RevokeType[] values() {
        return (RevokeType[]) $VALUES.clone();
    }
}
