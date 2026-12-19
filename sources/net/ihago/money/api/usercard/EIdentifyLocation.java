package net.ihago.money.api.usercard;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EIdentifyLocation extends Enum<EIdentifyLocation> implements WireEnum {
    private static final /* synthetic */ EIdentifyLocation[] $VALUES = null;
    public static final ProtoAdapter<EIdentifyLocation> ADAPTER = null;
    public static final EIdentifyLocation LOCATION_BIG_CARD = null;
    public static final EIdentifyLocation LOCATION_CHANNEL_MEMBER = null;
    public static final EIdentifyLocation LOCATION_CHANNEL_MSG_APP = null;
    public static final EIdentifyLocation LOCATION_CHANNEL_MSG_SVR = null;
    public static final EIdentifyLocation LOCATION_ENTER_ROOM = null;
    public static final EIdentifyLocation LOCATION_FAMILY_GROUP = null;
    public static final EIdentifyLocation LOCATION_INSHOW = null;
    public static final EIdentifyLocation LOCATION_MINI_CARD = null;
    public static final EIdentifyLocation LOCATION_NONE = null;
    public static final EIdentifyLocation LOCATION_USER_CENTER = null;
    public static final EIdentifyLocation LOCATION_USER_CENTER_NT = null;
    public static final EIdentifyLocation UNRECOGNIZED = null;
    private final int value;

    static {
        EIdentifyLocation r0 = new EIdentifyLocation("LOCATION_NONE", 0, 0);
        LOCATION_NONE = r0;
        EIdentifyLocation r1 = new EIdentifyLocation("LOCATION_CHANNEL_MSG_APP", 1, 1);
        LOCATION_CHANNEL_MSG_APP = r1;
        EIdentifyLocation r3 = new EIdentifyLocation("LOCATION_CHANNEL_MSG_SVR", 2, 2);
        LOCATION_CHANNEL_MSG_SVR = r3;
        EIdentifyLocation r5 = new EIdentifyLocation("LOCATION_MINI_CARD", 3, 3);
        LOCATION_MINI_CARD = r5;
        EIdentifyLocation r7 = new EIdentifyLocation("LOCATION_BIG_CARD", 4, 4);
        LOCATION_BIG_CARD = r7;
        EIdentifyLocation r9 = new EIdentifyLocation("LOCATION_CHANNEL_MEMBER", 5, 5);
        LOCATION_CHANNEL_MEMBER = r9;
        EIdentifyLocation r11 = new EIdentifyLocation("LOCATION_FAMILY_GROUP", 6, 6);
        LOCATION_FAMILY_GROUP = r11;
        EIdentifyLocation r13 = new EIdentifyLocation("LOCATION_INSHOW", 7, 7);
        LOCATION_INSHOW = r13;
        EIdentifyLocation r15 = new EIdentifyLocation("LOCATION_USER_CENTER", 8, 8);
        LOCATION_USER_CENTER = r15;
        EIdentifyLocation r14 = new EIdentifyLocation("LOCATION_ENTER_ROOM", 9, 9);
        LOCATION_ENTER_ROOM = r14;
        EIdentifyLocation r12 = new EIdentifyLocation("LOCATION_USER_CENTER_NT", 10, 20);
        LOCATION_USER_CENTER_NT = r12;
        EIdentifyLocation r6 = new EIdentifyLocation("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r6;
        $VALUES = new EIdentifyLocation[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(EIdentifyLocation.class);
    }

    private EIdentifyLocation(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EIdentifyLocation fromValue(int r1) {
        if (r1 == 20) goto L28;
        switch(r1) {
            case 0: goto L26;
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L12;
            case 8: goto L10;
            case 9: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return LOCATION_ENTER_ROOM;
    L10:
        return LOCATION_USER_CENTER;
    L12:
        return LOCATION_INSHOW;
    L14:
        return LOCATION_FAMILY_GROUP;
    L16:
        return LOCATION_CHANNEL_MEMBER;
    L18:
        return LOCATION_BIG_CARD;
    L20:
        return LOCATION_MINI_CARD;
    L22:
        return LOCATION_CHANNEL_MSG_SVR;
    L24:
        return LOCATION_CHANNEL_MSG_APP;
    L26:
        return LOCATION_NONE;
    L28:
        return LOCATION_USER_CENTER_NT;
    }

    public static EIdentifyLocation valueOf(String r1) {
        return (EIdentifyLocation) Enum.valueOf(EIdentifyLocation.class, r1);
    }

    public static EIdentifyLocation[] values() {
        return (EIdentifyLocation[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
