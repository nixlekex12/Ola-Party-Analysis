package net.ihago.money.api.roomnotify;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FloatingMsgType extends Enum<FloatingMsgType> implements WireEnum {
    private static final /* synthetic */ FloatingMsgType[] $VALUES = null;
    public static final ProtoAdapter<FloatingMsgType> ADAPTER = null;
    public static final FloatingMsgType UNRECOGNIZED = null;
    public static final FloatingMsgType kFloatingMsgNone = null;
    public static final FloatingMsgType kFloatingMsgNormal = null;
    public static final FloatingMsgType kFloatingMsgRank = null;
    private final int value;

    static {
        FloatingMsgType r0 = new FloatingMsgType("kFloatingMsgNone", 0, 0);
        kFloatingMsgNone = r0;
        FloatingMsgType r1 = new FloatingMsgType("kFloatingMsgNormal", 1, 1);
        kFloatingMsgNormal = r1;
        FloatingMsgType r3 = new FloatingMsgType("kFloatingMsgRank", 2, 2);
        kFloatingMsgRank = r3;
        FloatingMsgType r5 = new FloatingMsgType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new FloatingMsgType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(FloatingMsgType.class);
    }

    private FloatingMsgType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FloatingMsgType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kFloatingMsgRank;
    L12:
        return kFloatingMsgNormal;
    L14:
        return kFloatingMsgNone;
    }

    public static FloatingMsgType valueOf(String r1) {
        return (FloatingMsgType) Enum.valueOf(FloatingMsgType.class, r1);
    }

    public static FloatingMsgType[] values() {
        return (FloatingMsgType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
