package net.ihago.money.api.theme3d;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FurnitureStatus extends Enum<FurnitureStatus> implements WireEnum {
    private static final /* synthetic */ FurnitureStatus[] $VALUES = null;
    public static final ProtoAdapter<FurnitureStatus> ADAPTER = null;
    public static final FurnitureStatus FURNITURE_STATUS_DOING = null;
    public static final FurnitureStatus FURNITURE_STATUS_FINISH = null;
    public static final FurnitureStatus FURNITURE_STATUS_NONE = null;
    public static final FurnitureStatus FURNITURE_STATUS_NOT_START = null;
    public static final FurnitureStatus UNRECOGNIZED = null;
    private final int value;

    static {
        FurnitureStatus r0 = new FurnitureStatus("FURNITURE_STATUS_NONE", 0, 0);
        FURNITURE_STATUS_NONE = r0;
        FurnitureStatus r1 = new FurnitureStatus("FURNITURE_STATUS_NOT_START", 1, 1);
        FURNITURE_STATUS_NOT_START = r1;
        FurnitureStatus r3 = new FurnitureStatus("FURNITURE_STATUS_DOING", 2, 2);
        FURNITURE_STATUS_DOING = r3;
        FurnitureStatus r5 = new FurnitureStatus("FURNITURE_STATUS_FINISH", 3, 3);
        FURNITURE_STATUS_FINISH = r5;
        FurnitureStatus r7 = new FurnitureStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new FurnitureStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(FurnitureStatus.class);
    }

    private FurnitureStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FurnitureStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return FURNITURE_STATUS_FINISH;
    L14:
        return FURNITURE_STATUS_DOING;
    L16:
        return FURNITURE_STATUS_NOT_START;
    L18:
        return FURNITURE_STATUS_NONE;
    }

    public static FurnitureStatus valueOf(String r1) {
        return (FurnitureStatus) Enum.valueOf(FurnitureStatus.class, r1);
    }

    public static FurnitureStatus[] values() {
        return (FurnitureStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
