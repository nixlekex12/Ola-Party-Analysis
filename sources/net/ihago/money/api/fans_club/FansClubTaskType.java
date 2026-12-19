package net.ihago.money.api.fans_club;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FansClubTaskType extends Enum<FansClubTaskType> implements WireEnum {
    private static final /* synthetic */ FansClubTaskType[] $VALUES = null;
    public static final ProtoAdapter<FansClubTaskType> ADAPTER = null;
    public static final FansClubTaskType DISPLAY = null;
    public static final FansClubTaskType GIFT = null;
    public static final FansClubTaskType LIVING = null;
    public static final FansClubTaskType UNRECOGNIZED = null;
    private final int value;

    static {
        FansClubTaskType r0 = new FansClubTaskType("LIVING", 0, 0);
        LIVING = r0;
        FansClubTaskType r1 = new FansClubTaskType("GIFT", 1, 1);
        GIFT = r1;
        FansClubTaskType r3 = new FansClubTaskType("DISPLAY", 2, 2);
        DISPLAY = r3;
        FansClubTaskType r5 = new FansClubTaskType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new FansClubTaskType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(FansClubTaskType.class);
    }

    private FansClubTaskType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FansClubTaskType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return DISPLAY;
    L12:
        return GIFT;
    L14:
        return LIVING;
    }

    public static FansClubTaskType valueOf(String r1) {
        return (FansClubTaskType) Enum.valueOf(FansClubTaskType.class, r1);
    }

    public static FansClubTaskType[] values() {
        return (FansClubTaskType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
