package net.ihago.act.api.lowactive;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ERecommendRoomGroup extends Enum<ERecommendRoomGroup> implements WireEnum {
    private static final /* synthetic */ ERecommendRoomGroup[] $VALUES = null;
    public static final ProtoAdapter<ERecommendRoomGroup> ADAPTER = null;
    public static final ERecommendRoomGroup UNRECOGNIZED = null;
    public static final ERecommendRoomGroup kRRGNone = null;
    public static final ERecommendRoomGroup kRRG_A = null;
    public static final ERecommendRoomGroup kRRG_B = null;
    public static final ERecommendRoomGroup kRRG_C = null;
    private final int value;

    static {
        ERecommendRoomGroup r0 = new ERecommendRoomGroup("kRRGNone", 0, 0);
        kRRGNone = r0;
        ERecommendRoomGroup r1 = new ERecommendRoomGroup("kRRG_A", 1, 1);
        kRRG_A = r1;
        ERecommendRoomGroup r3 = new ERecommendRoomGroup("kRRG_B", 2, 2);
        kRRG_B = r3;
        ERecommendRoomGroup r5 = new ERecommendRoomGroup("kRRG_C", 3, 3);
        kRRG_C = r5;
        ERecommendRoomGroup r7 = new ERecommendRoomGroup("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ERecommendRoomGroup[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERecommendRoomGroup.class);
    }

    private ERecommendRoomGroup(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERecommendRoomGroup fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kRRG_C;
    L14:
        return kRRG_B;
    L16:
        return kRRG_A;
    L18:
        return kRRGNone;
    }

    public static ERecommendRoomGroup valueOf(String r1) {
        return (ERecommendRoomGroup) Enum.valueOf(ERecommendRoomGroup.class, r1);
    }

    public static ERecommendRoomGroup[] values() {
        return (ERecommendRoomGroup[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
