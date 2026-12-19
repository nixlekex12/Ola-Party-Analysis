package ikxd.msg;

import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum MsgTag extends Enum<MsgTag> implements WireEnum {
    private static final /* synthetic */ MsgTag[] $VALUES = null;
    public static final ProtoAdapter<MsgTag> ADAPTER = null;
    public static final MsgTag UNRECOGNIZED = null;
    public static final MsgTag kMsgTagFriendMatch = null;
    public static final MsgTag kMsgTagFromMT = null;
    public static final MsgTag kMsgTagGift = null;
    public static final MsgTag kMsgTagMaskMatch = null;
    public static final MsgTag kMsgTagMessageBottle = null;
    public static final MsgTag kMsgTagMessageBottleServer = null;
    public static final MsgTag kMsgTagNearbyMatch = null;
    public static final MsgTag kMsgTagNone = null;
    public static final MsgTag kMsgTagSoulMatch = null;
    public static final MsgTag kMsgTagToMT = null;
    public static final MsgTag kMsgTagTodayMatch = null;
    private final int value;

    static {
        MsgTag r0 = new MsgTag("kMsgTagNone", 0, 0);
        kMsgTagNone = r0;
        MsgTag r1 = new MsgTag("kMsgTagToMT", 1, 1);
        kMsgTagToMT = r1;
        MsgTag r3 = new MsgTag("kMsgTagFromMT", 2, 2);
        kMsgTagFromMT = r3;
        MsgTag r5 = new MsgTag("kMsgTagFriendMatch", 3, 100);
        kMsgTagFriendMatch = r5;
        MsgTag r7 = new MsgTag("kMsgTagSoulMatch", 4, 101);
        kMsgTagSoulMatch = r7;
        MsgTag r9 = new MsgTag("kMsgTagNearbyMatch", 5, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        kMsgTagNearbyMatch = r9;
        MsgTag r11 = new MsgTag("kMsgTagTodayMatch", 6, 103);
        kMsgTagTodayMatch = r11;
        MsgTag r13 = new MsgTag("kMsgTagMessageBottle", 7, 110);
        kMsgTagMessageBottle = r13;
        MsgTag r12 = new MsgTag("kMsgTagMessageBottleServer", 8, 111);
        kMsgTagMessageBottleServer = r12;
        MsgTag r10 = new MsgTag("kMsgTagGift", 9, 120);
        kMsgTagGift = r10;
        MsgTag r8 = new MsgTag("kMsgTagMaskMatch", 10, 130);
        kMsgTagMaskMatch = r8;
        MsgTag r6 = new MsgTag("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r6;
        $VALUES = new MsgTag[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(MsgTag.class);
    }

    private MsgTag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MsgTag fromValue(int r1) {
        if (r1 == 0) goto L39;
        if (r1 == 1) goto L37;
        if (r1 == 2) goto L35;
        if (r1 == 110) goto L33;
        if (r1 == 111) goto L31;
        if (r1 == 120) goto L29;
        if (r1 == 130) goto L27;
        switch(r1) {
            case 100: goto L25;
            case 101: goto L23;
            case 102: goto L21;
            case 103: goto L19;
            default: goto L17;
        };
    L17:
        return UNRECOGNIZED;
    L19:
        return kMsgTagTodayMatch;
    L21:
        return kMsgTagNearbyMatch;
    L23:
        return kMsgTagSoulMatch;
    L25:
        return kMsgTagFriendMatch;
    L27:
        return kMsgTagMaskMatch;
    L29:
        return kMsgTagGift;
    L31:
        return kMsgTagMessageBottleServer;
    L33:
        return kMsgTagMessageBottle;
    L35:
        return kMsgTagFromMT;
    L37:
        return kMsgTagToMT;
    L39:
        return kMsgTagNone;
    }

    public static MsgTag valueOf(String r1) {
        return (MsgTag) Enum.valueOf(MsgTag.class, r1);
    }

    public static MsgTag[] values() {
        return (MsgTag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
