package net.ihago.money.api.floatingmsg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MsgBroadCastUri extends Enum<MsgBroadCastUri> implements WireEnum {
    private static final /* synthetic */ MsgBroadCastUri[] $VALUES = null;
    public static final ProtoAdapter<MsgBroadCastUri> ADAPTER = null;
    public static final MsgBroadCastUri UNRECOGNIZED = null;
    public static final MsgBroadCastUri kUriAllRoomOnline = null;
    public static final MsgBroadCastUri kUriNone = null;
    public static final MsgBroadCastUri kUriRoomIdOnline = null;
    private final int value;

    static {
        MsgBroadCastUri r0 = new MsgBroadCastUri("kUriNone", 0, 0);
        kUriNone = r0;
        MsgBroadCastUri r1 = new MsgBroadCastUri("kUriRoomIdOnline", 1, 1);
        kUriRoomIdOnline = r1;
        MsgBroadCastUri r3 = new MsgBroadCastUri("kUriAllRoomOnline", 2, 2);
        kUriAllRoomOnline = r3;
        MsgBroadCastUri r5 = new MsgBroadCastUri("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MsgBroadCastUri[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MsgBroadCastUri.class);
    }

    private MsgBroadCastUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MsgBroadCastUri fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kUriAllRoomOnline;
    L12:
        return kUriRoomIdOnline;
    L14:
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
