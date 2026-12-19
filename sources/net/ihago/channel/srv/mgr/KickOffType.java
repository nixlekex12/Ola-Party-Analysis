package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum KickOffType extends Enum<KickOffType> implements WireEnum {
    private static final /* synthetic */ KickOffType[] $VALUES = null;
    public static final ProtoAdapter<KickOffType> ADAPTER = null;
    public static final KickOffType KOT_FORCE = null;
    public static final KickOffType KOT_GAMBLING_DARK = null;
    public static final KickOffType KOT_GAMBLING_NOT_PERMIT = null;
    public static final KickOffType KOT_GROUNDLESS = null;
    public static final KickOffType KOT_NONE = null;
    public static final KickOffType KOT_NON_INTERACTION = null;
    public static final KickOffType KOT_STRANGER = null;
    public static final KickOffType KOT_UNFRIENDLY = null;
    public static final KickOffType UNRECOGNIZED = null;
    private final int value;

    static {
        KickOffType r0 = new KickOffType("KOT_NONE", 0, 0);
        KOT_NONE = r0;
        KickOffType r1 = new KickOffType("KOT_GAMBLING_DARK", 1, 1);
        KOT_GAMBLING_DARK = r1;
        KickOffType r3 = new KickOffType("KOT_GAMBLING_NOT_PERMIT", 2, 2);
        KOT_GAMBLING_NOT_PERMIT = r3;
        KickOffType r5 = new KickOffType("KOT_FORCE", 3, 3);
        KOT_FORCE = r5;
        KickOffType r7 = new KickOffType("KOT_UNFRIENDLY", 4, 4);
        KOT_UNFRIENDLY = r7;
        KickOffType r9 = new KickOffType("KOT_NON_INTERACTION", 5, 5);
        KOT_NON_INTERACTION = r9;
        KickOffType r11 = new KickOffType("KOT_STRANGER", 6, 6);
        KOT_STRANGER = r11;
        KickOffType r13 = new KickOffType("KOT_GROUNDLESS", 7, 7);
        KOT_GROUNDLESS = r13;
        KickOffType r15 = new KickOffType("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new KickOffType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(KickOffType.class);
    }

    private KickOffType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static KickOffType fromValue(int r0) {
        switch(r0) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return KOT_GROUNDLESS;
    L8:
        return KOT_STRANGER;
    L10:
        return KOT_NON_INTERACTION;
    L12:
        return KOT_UNFRIENDLY;
    L14:
        return KOT_FORCE;
    L16:
        return KOT_GAMBLING_NOT_PERMIT;
    L18:
        return KOT_GAMBLING_DARK;
    L20:
        return KOT_NONE;
    }

    public static KickOffType valueOf(String r1) {
        return (KickOffType) Enum.valueOf(KickOffType.class, r1);
    }

    public static KickOffType[] values() {
        return (KickOffType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
