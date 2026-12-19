package net.ihago.money.api.roommsg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MsgBroadCastUri extends Enum<MsgBroadCastUri> implements WireEnum {
    private static final /* synthetic */ MsgBroadCastUri[] $VALUES = null;
    public static final ProtoAdapter<MsgBroadCastUri> ADAPTER = null;
    public static final MsgBroadCastUri KUriNewComerSendMsgOnline = null;
    public static final MsgBroadCastUri UNRECOGNIZED = null;
    public static final MsgBroadCastUri kUriAllRoomOnline = null;
    public static final MsgBroadCastUri kUriBulletScreen = null;
    public static final MsgBroadCastUri kUriNewComerOnline = null;
    public static final MsgBroadCastUri kUriNone = null;
    public static final MsgBroadCastUri kUriRoomIdOnline = null;
    public static final MsgBroadCastUri kUriRoomMsg = null;
    private final int value;

    static {
        MsgBroadCastUri r0 = new MsgBroadCastUri("kUriNone", 0, 0);
        kUriNone = r0;
        MsgBroadCastUri r1 = new MsgBroadCastUri("kUriRoomIdOnline", 1, 1);
        kUriRoomIdOnline = r1;
        MsgBroadCastUri r3 = new MsgBroadCastUri("kUriAllRoomOnline", 2, 2);
        kUriAllRoomOnline = r3;
        MsgBroadCastUri r5 = new MsgBroadCastUri("kUriNewComerOnline", 3, 3);
        kUriNewComerOnline = r5;
        MsgBroadCastUri r7 = new MsgBroadCastUri("KUriNewComerSendMsgOnline", 4, 4);
        KUriNewComerSendMsgOnline = r7;
        MsgBroadCastUri r9 = new MsgBroadCastUri("kUriRoomMsg", 5, 10);
        kUriRoomMsg = r9;
        MsgBroadCastUri r11 = new MsgBroadCastUri("kUriBulletScreen", 6, 31);
        kUriBulletScreen = r11;
        MsgBroadCastUri r13 = new MsgBroadCastUri("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new MsgBroadCastUri[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(MsgBroadCastUri.class);
    }

    private MsgBroadCastUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MsgBroadCastUri fromValue(int r1) {
        if (r1 == 0) goto L30;
        if (r1 == 1) goto L28;
        if (r1 == 2) goto L26;
        if (r1 == 3) goto L24;
        if (r1 == 4) goto L22;
        if (r1 == 10) goto L20;
        if (r1 == 31) goto L18;
        return UNRECOGNIZED;
    L18:
        return kUriBulletScreen;
    L20:
        return kUriRoomMsg;
    L22:
        return KUriNewComerSendMsgOnline;
    L24:
        return kUriNewComerOnline;
    L26:
        return kUriAllRoomOnline;
    L28:
        return kUriRoomIdOnline;
    L30:
        return kUriNone;
    }

    public static MsgBroadCastUri valueOf(String r1) {
        return (MsgBroadCastUri) Enum.valueOf(MsgBroadCastUri.class, r1);
    }

    public static MsgBroadCastUri[] values() {
        return (MsgBroadCastUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
