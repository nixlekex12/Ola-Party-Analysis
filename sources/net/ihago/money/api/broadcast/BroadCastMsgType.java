package net.ihago.money.api.broadcast;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BroadCastMsgType extends Enum<BroadCastMsgType> implements WireEnum {
    private static final /* synthetic */ BroadCastMsgType[] $VALUES = null;
    public static final ProtoAdapter<BroadCastMsgType> ADAPTER = null;
    public static final BroadCastMsgType UNRECOGNIZED = null;
    public static final BroadCastMsgType kBroadCastMsgSvga = null;
    public static final BroadCastMsgType kBroadCastMsgSvgaUserInfo = null;
    public static final BroadCastMsgType kBroadCastMsgTxt = null;
    public static final BroadCastMsgType kBroadCastMsgTxtCenter = null;
    public static final BroadCastMsgType kBroadCastMsgUnknown = null;
    public static final BroadCastMsgType kBroadCastMsgUserInfo = null;
    private final int value;

    static {
        BroadCastMsgType r0 = new BroadCastMsgType("kBroadCastMsgUnknown", 0, 0);
        kBroadCastMsgUnknown = r0;
        BroadCastMsgType r1 = new BroadCastMsgType("kBroadCastMsgTxt", 1, 1);
        kBroadCastMsgTxt = r1;
        BroadCastMsgType r3 = new BroadCastMsgType("kBroadCastMsgUserInfo", 2, 2);
        kBroadCastMsgUserInfo = r3;
        BroadCastMsgType r5 = new BroadCastMsgType("kBroadCastMsgSvga", 3, 3);
        kBroadCastMsgSvga = r5;
        BroadCastMsgType r7 = new BroadCastMsgType("kBroadCastMsgTxtCenter", 4, 4);
        kBroadCastMsgTxtCenter = r7;
        BroadCastMsgType r9 = new BroadCastMsgType("kBroadCastMsgSvgaUserInfo", 5, 5);
        kBroadCastMsgSvgaUserInfo = r9;
        BroadCastMsgType r11 = new BroadCastMsgType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new BroadCastMsgType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(BroadCastMsgType.class);
    }

    private BroadCastMsgType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BroadCastMsgType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return kBroadCastMsgSvgaUserInfo;
    L18:
        return kBroadCastMsgTxtCenter;
    L20:
        return kBroadCastMsgSvga;
    L22:
        return kBroadCastMsgUserInfo;
    L24:
        return kBroadCastMsgTxt;
    L26:
        return kBroadCastMsgUnknown;
    }

    public static BroadCastMsgType valueOf(String r1) {
        return (BroadCastMsgType) Enum.valueOf(BroadCastMsgType.class, r1);
    }

    public static BroadCastMsgType[] values() {
        return (BroadCastMsgType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
