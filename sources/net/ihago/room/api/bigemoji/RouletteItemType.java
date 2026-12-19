package net.ihago.room.api.bigemoji;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RouletteItemType extends Enum<RouletteItemType> implements WireEnum {
    private static final /* synthetic */ RouletteItemType[] $VALUES = null;
    public static final ProtoAdapter<RouletteItemType> ADAPTER = null;
    public static final RouletteItemType RITGift = null;
    public static final RouletteItemType RITImitate = null;
    public static final RouletteItemType RITNone = null;
    public static final RouletteItemType RITScene = null;
    public static final RouletteItemType RITSing = null;
    public static final RouletteItemType UNRECOGNIZED = null;
    private final int value;

    static {
        RouletteItemType r0 = new RouletteItemType("RITNone", 0, 0);
        RITNone = r0;
        RouletteItemType r1 = new RouletteItemType("RITGift", 1, 1);
        RITGift = r1;
        RouletteItemType r3 = new RouletteItemType("RITScene", 2, 2);
        RITScene = r3;
        RouletteItemType r5 = new RouletteItemType("RITImitate", 3, 3);
        RITImitate = r5;
        RouletteItemType r7 = new RouletteItemType("RITSing", 4, 4);
        RITSing = r7;
        RouletteItemType r9 = new RouletteItemType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new RouletteItemType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(RouletteItemType.class);
    }

    private RouletteItemType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RouletteItemType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return RITSing;
    L16:
        return RITImitate;
    L18:
        return RITScene;
    L20:
        return RITGift;
    L22:
        return RITNone;
    }

    public static RouletteItemType valueOf(String r1) {
        return (RouletteItemType) Enum.valueOf(RouletteItemType.class, r1);
    }

    public static RouletteItemType[] values() {
        return (RouletteItemType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
