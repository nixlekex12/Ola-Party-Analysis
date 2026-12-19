package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ImRecomType extends Enum<ImRecomType> implements WireEnum {
    private static final /* synthetic */ ImRecomType[] $VALUES = null;
    public static final ProtoAdapter<ImRecomType> ADAPTER = null;
    public static final ImRecomType IM_RECOM_TYPE_25D = null;
    public static final ImRecomType IM_RECOM_TYPE_3D = null;
    public static final ImRecomType IM_RECOM_TYPE_EDGE_BALL = null;
    public static final ImRecomType IM_RECOM_TYPE_GANG_UP = null;
    public static final ImRecomType IM_RECOM_TYPE_HOT = null;
    public static final ImRecomType IM_RECOM_TYPE_SOCIAL = null;
    public static final ImRecomType IM_RECOM_TYPE_UNSPECIFIED = null;
    public static final ImRecomType UNRECOGNIZED = null;
    private final int value;

    static {
        ImRecomType r0 = new ImRecomType("IM_RECOM_TYPE_UNSPECIFIED", 0, 0);
        IM_RECOM_TYPE_UNSPECIFIED = r0;
        ImRecomType r1 = new ImRecomType("IM_RECOM_TYPE_SOCIAL", 1, 1);
        IM_RECOM_TYPE_SOCIAL = r1;
        ImRecomType r3 = new ImRecomType("IM_RECOM_TYPE_GANG_UP", 2, 2);
        IM_RECOM_TYPE_GANG_UP = r3;
        ImRecomType r5 = new ImRecomType("IM_RECOM_TYPE_HOT", 3, 3);
        IM_RECOM_TYPE_HOT = r5;
        ImRecomType r7 = new ImRecomType("IM_RECOM_TYPE_3D", 4, 4);
        IM_RECOM_TYPE_3D = r7;
        ImRecomType r9 = new ImRecomType("IM_RECOM_TYPE_25D", 5, 5);
        IM_RECOM_TYPE_25D = r9;
        ImRecomType r11 = new ImRecomType("IM_RECOM_TYPE_EDGE_BALL", 6, 6);
        IM_RECOM_TYPE_EDGE_BALL = r11;
        ImRecomType r13 = new ImRecomType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ImRecomType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ImRecomType.class);
    }

    private ImRecomType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ImRecomType fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return IM_RECOM_TYPE_EDGE_BALL;
    L8:
        return IM_RECOM_TYPE_25D;
    L10:
        return IM_RECOM_TYPE_3D;
    L12:
        return IM_RECOM_TYPE_HOT;
    L14:
        return IM_RECOM_TYPE_GANG_UP;
    L16:
        return IM_RECOM_TYPE_SOCIAL;
    L18:
        return IM_RECOM_TYPE_UNSPECIFIED;
    }

    public static ImRecomType valueOf(String r1) {
        return (ImRecomType) Enum.valueOf(ImRecomType.class, r1);
    }

    public static ImRecomType[] values() {
        return (ImRecomType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
