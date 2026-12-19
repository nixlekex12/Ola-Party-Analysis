package net.ihago.money.api.redpacket;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GrabOrigin extends Enum<GrabOrigin> implements WireEnum {
    private static final /* synthetic */ GrabOrigin[] $VALUES = null;
    public static final ProtoAdapter<GrabOrigin> ADAPTER = null;
    public static final GrabOrigin JoinRoomNotify = null;
    public static final GrabOrigin PacketRain = null;
    public static final GrabOrigin RoomMsg = null;
    public static final GrabOrigin UNRECOGNIZED = null;
    private final int value;

    static {
        GrabOrigin r0 = new GrabOrigin("PacketRain", 0, 0);
        PacketRain = r0;
        GrabOrigin r1 = new GrabOrigin("RoomMsg", 1, 1);
        RoomMsg = r1;
        GrabOrigin r3 = new GrabOrigin("JoinRoomNotify", 2, 2);
        JoinRoomNotify = r3;
        GrabOrigin r5 = new GrabOrigin("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GrabOrigin[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GrabOrigin.class);
    }

    private GrabOrigin(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GrabOrigin fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return JoinRoomNotify;
    L12:
        return RoomMsg;
    L14:
        return PacketRain;
    }

    public static GrabOrigin valueOf(String r1) {
        return (GrabOrigin) Enum.valueOf(GrabOrigin.class, r1);
    }

    public static GrabOrigin[] values() {
        return (GrabOrigin[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
