package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BackgroundOverlayAttrType extends Enum<BackgroundOverlayAttrType> implements WireEnum {
    private static final /* synthetic */ BackgroundOverlayAttrType[] $VALUES = null;
    public static final ProtoAdapter<BackgroundOverlayAttrType> ADAPTER = null;
    public static final BackgroundOverlayAttrType BOAT_AVATAR = null;
    public static final BackgroundOverlayAttrType BOAT_NICK = null;
    public static final BackgroundOverlayAttrType BOAT_NONE = null;
    public static final BackgroundOverlayAttrType BOAT_TEXT = null;
    public static final BackgroundOverlayAttrType UNRECOGNIZED = null;
    private final int value;

    static {
        BackgroundOverlayAttrType r0 = new BackgroundOverlayAttrType("BOAT_NONE", 0, 0);
        BOAT_NONE = r0;
        BackgroundOverlayAttrType r1 = new BackgroundOverlayAttrType("BOAT_AVATAR", 1, 1);
        BOAT_AVATAR = r1;
        BackgroundOverlayAttrType r3 = new BackgroundOverlayAttrType("BOAT_NICK", 2, 2);
        BOAT_NICK = r3;
        BackgroundOverlayAttrType r5 = new BackgroundOverlayAttrType("BOAT_TEXT", 3, 3);
        BOAT_TEXT = r5;
        BackgroundOverlayAttrType r7 = new BackgroundOverlayAttrType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new BackgroundOverlayAttrType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(BackgroundOverlayAttrType.class);
    }

    private BackgroundOverlayAttrType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BackgroundOverlayAttrType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return BOAT_TEXT;
    L14:
        return BOAT_NICK;
    L16:
        return BOAT_AVATAR;
    L18:
        return BOAT_NONE;
    }

    public static BackgroundOverlayAttrType valueOf(String r1) {
        return (BackgroundOverlayAttrType) Enum.valueOf(BackgroundOverlayAttrType.class, r1);
    }

    public static BackgroundOverlayAttrType[] values() {
        return (BackgroundOverlayAttrType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
