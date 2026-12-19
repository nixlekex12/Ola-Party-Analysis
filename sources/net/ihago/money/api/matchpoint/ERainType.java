package net.ihago.money.api.matchpoint;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERainType extends Enum<ERainType> implements WireEnum {
    private static final /* synthetic */ ERainType[] $VALUES = null;
    public static final ProtoAdapter<ERainType> ADAPTER = null;
    public static final ERainType RAIN_LUCKY_BAG_DEFEND = null;
    public static final ERainType RAIN_LUCKY_BAG_SURPASS = null;
    public static final ERainType RAIN_NONE = null;
    public static final ERainType RAIN_SPOIL = null;
    public static final ERainType ROOM_RAIN_SPOIL = null;
    public static final ERainType UNRECOGNIZED = null;
    private final int value;

    static {
        ERainType r0 = new ERainType("RAIN_NONE", 0, 0);
        RAIN_NONE = r0;
        ERainType r1 = new ERainType("RAIN_LUCKY_BAG_SURPASS", 1, 1);
        RAIN_LUCKY_BAG_SURPASS = r1;
        ERainType r3 = new ERainType("RAIN_LUCKY_BAG_DEFEND", 2, 2);
        RAIN_LUCKY_BAG_DEFEND = r3;
        ERainType r5 = new ERainType("RAIN_SPOIL", 3, 10);
        RAIN_SPOIL = r5;
        ERainType r7 = new ERainType("ROOM_RAIN_SPOIL", 4, 20);
        ROOM_RAIN_SPOIL = r7;
        ERainType r9 = new ERainType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ERainType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERainType.class);
    }

    private ERainType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERainType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 10) goto L16;
        if (r1 == 20) goto L14;
        return UNRECOGNIZED;
    L14:
        return ROOM_RAIN_SPOIL;
    L16:
        return RAIN_SPOIL;
    L18:
        return RAIN_LUCKY_BAG_DEFEND;
    L20:
        return RAIN_LUCKY_BAG_SURPASS;
    L22:
        return RAIN_NONE;
    }

    public static ERainType valueOf(String r1) {
        return (ERainType) Enum.valueOf(ERainType.class, r1);
    }

    public static ERainType[] values() {
        return (ERainType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
