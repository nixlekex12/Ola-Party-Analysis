package net.ihago.money.api.broadcast;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BroadCastUri extends Enum<BroadCastUri> implements WireEnum {
    private static final /* synthetic */ BroadCastUri[] $VALUES = null;
    public static final ProtoAdapter<BroadCastUri> ADAPTER = null;
    public static final BroadCastUri UNRECOGNIZED = null;
    public static final BroadCastUri kUriAllRoomOnline = null;
    public static final BroadCastUri kUriNone = null;
    public static final BroadCastUri kUriRoomIdOnline = null;
    public static final BroadCastUri kUriSvgaBroadCast = null;
    public static final BroadCastUri kUriSvgaBroadCastWithPluginType = null;
    private final int value;

    static {
        BroadCastUri r0 = new BroadCastUri("kUriNone", 0, 0);
        kUriNone = r0;
        BroadCastUri r1 = new BroadCastUri("kUriRoomIdOnline", 1, 1);
        kUriRoomIdOnline = r1;
        BroadCastUri r3 = new BroadCastUri("kUriAllRoomOnline", 2, 2);
        kUriAllRoomOnline = r3;
        BroadCastUri r5 = new BroadCastUri("kUriSvgaBroadCast", 3, 3);
        kUriSvgaBroadCast = r5;
        BroadCastUri r7 = new BroadCastUri("kUriSvgaBroadCastWithPluginType", 4, 4);
        kUriSvgaBroadCastWithPluginType = r7;
        BroadCastUri r9 = new BroadCastUri("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new BroadCastUri[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(BroadCastUri.class);
    }

    private BroadCastUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BroadCastUri fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kUriSvgaBroadCastWithPluginType;
    L16:
        return kUriSvgaBroadCast;
    L18:
        return kUriAllRoomOnline;
    L20:
        return kUriRoomIdOnline;
    L22:
        return kUriNone;
    }

    public static BroadCastUri valueOf(String r1) {
        return (BroadCastUri) Enum.valueOf(BroadCastUri.class, r1);
    }

    public static BroadCastUri[] values() {
        return (BroadCastUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
