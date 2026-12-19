package net.ihago.room.api.bigemoji;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoundPannelItemType extends Enum<RoundPannelItemType> implements WireEnum {
    private static final /* synthetic */ RoundPannelItemType[] $VALUES = null;
    public static final ProtoAdapter<RoundPannelItemType> ADAPTER = null;
    public static final RoundPannelItemType RPGift = null;
    public static final RoundPannelItemType RPImitate = null;
    public static final RoundPannelItemType RPNone = null;
    public static final RoundPannelItemType RPScene = null;
    public static final RoundPannelItemType RPSing = null;
    public static final RoundPannelItemType UNRECOGNIZED = null;
    private final int value;

    static {
        RoundPannelItemType r0 = new RoundPannelItemType("RPNone", 0, 0);
        RPNone = r0;
        RoundPannelItemType r1 = new RoundPannelItemType("RPGift", 1, 1);
        RPGift = r1;
        RoundPannelItemType r3 = new RoundPannelItemType("RPScene", 2, 2);
        RPScene = r3;
        RoundPannelItemType r5 = new RoundPannelItemType("RPImitate", 3, 3);
        RPImitate = r5;
        RoundPannelItemType r7 = new RoundPannelItemType("RPSing", 4, 4);
        RPSing = r7;
        RoundPannelItemType r9 = new RoundPannelItemType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new RoundPannelItemType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoundPannelItemType.class);
    }

    private RoundPannelItemType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoundPannelItemType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return RPSing;
    L16:
        return RPImitate;
    L18:
        return RPScene;
    L20:
        return RPGift;
    L22:
        return RPNone;
    }

    public static RoundPannelItemType valueOf(String r1) {
        return (RoundPannelItemType) Enum.valueOf(RoundPannelItemType.class, r1);
    }

    public static RoundPannelItemType[] values() {
        return (RoundPannelItemType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
