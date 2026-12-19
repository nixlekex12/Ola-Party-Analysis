package net.ihago.money.api.privilegemall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RoomBackgroundDynamicType extends Enum<RoomBackgroundDynamicType> implements WireEnum {
    private static final /* synthetic */ RoomBackgroundDynamicType[] $VALUES = null;
    public static final ProtoAdapter<RoomBackgroundDynamicType> ADAPTER = null;
    public static final RoomBackgroundDynamicType RBDT_MP4 = null;
    public static final RoomBackgroundDynamicType RBDT_STATIC = null;
    public static final RoomBackgroundDynamicType RBDT_SVGA = null;
    public static final RoomBackgroundDynamicType UNRECOGNIZED = null;
    private final int value;

    static {
        RoomBackgroundDynamicType r0 = new RoomBackgroundDynamicType("RBDT_STATIC", 0, 0);
        RBDT_STATIC = r0;
        RoomBackgroundDynamicType r1 = new RoomBackgroundDynamicType("RBDT_SVGA", 1, 1);
        RBDT_SVGA = r1;
        RoomBackgroundDynamicType r3 = new RoomBackgroundDynamicType("RBDT_MP4", 2, 2);
        RBDT_MP4 = r3;
        RoomBackgroundDynamicType r5 = new RoomBackgroundDynamicType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RoomBackgroundDynamicType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomBackgroundDynamicType.class);
    }

    private RoomBackgroundDynamicType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomBackgroundDynamicType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return RBDT_MP4;
    L12:
        return RBDT_SVGA;
    L14:
        return RBDT_STATIC;
    }

    public static RoomBackgroundDynamicType valueOf(String r1) {
        return (RoomBackgroundDynamicType) Enum.valueOf(RoomBackgroundDynamicType.class, r1);
    }

    public static RoomBackgroundDynamicType[] values() {
        return (RoomBackgroundDynamicType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
