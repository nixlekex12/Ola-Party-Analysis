package net.ihago.room.srv.follow;

import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EPath extends Enum<EPath> implements WireEnum {
    private static final /* synthetic */ EPath[] $VALUES = null;
    public static final ProtoAdapter<EPath> ADAPTER = null;
    public static final EPath PATH_BBS = null;
    public static final EPath PATH_CHANNEL = null;
    public static final EPath PATH_FAKE = null;
    public static final EPath PATH_FROM_DISCOVER = null;
    public static final EPath PATH_FROM_DISCOVER_FRIENDS = null;
    public static final EPath PATH_FROM_FACEBOOK = null;
    public static final EPath PATH_FROM_FOLLOW_BACK = null;
    public static final EPath PATH_FROM_GAME = null;
    public static final EPath PATH_FROM_HAGO_FOLLOW_MT = null;
    public static final EPath PATH_FROM_MESSAGE = null;
    public static final EPath PATH_FROM_MOBILE_CONTACT = null;
    public static final EPath PATH_FROM_NT = null;
    public static final EPath PATH_FROM_PARTY = null;
    public static final EPath PATH_FROM_PLAY_WITH_FRIENDS = null;
    public static final EPath PATH_FROM_PROFILE = null;
    public static final EPath PATH_FROM_SEARCH = null;
    public static final EPath PATH_FROM_ZALO = null;
    public static final EPath PATH_GAME = null;
    public static final EPath PATH_GROUP = null;
    public static final EPath PATH_OLD_FRIENDS = null;
    public static final EPath PATH_OTHER = null;
    public static final EPath PATH_VIDEO = null;
    public static final EPath PATH_VOICE = null;
    public static final EPath UNRECOGNIZED = null;
    private final int value;

    static {
        EPath r0 = new EPath("PATH_CHANNEL", 0, 0);
        PATH_CHANNEL = r0;
        EPath r1 = new EPath("PATH_BBS", 1, 1);
        PATH_BBS = r1;
        EPath r3 = new EPath("PATH_GAME", 2, 2);
        PATH_GAME = r3;
        EPath r5 = new EPath("PATH_VOICE", 3, 3);
        PATH_VOICE = r5;
        EPath r7 = new EPath("PATH_VIDEO", 4, 4);
        PATH_VIDEO = r7;
        EPath r9 = new EPath("PATH_GROUP", 5, 5);
        PATH_GROUP = r9;
        EPath r11 = new EPath("PATH_OLD_FRIENDS", 6, 10);
        PATH_OLD_FRIENDS = r11;
        EPath r13 = new EPath("PATH_FAKE", 7, 30);
        PATH_FAKE = r13;
        EPath r10 = new EPath("PATH_FROM_PARTY", 8, 31);
        PATH_FROM_PARTY = r10;
        EPath r8 = new EPath("PATH_FROM_DISCOVER", 9, 32);
        PATH_FROM_DISCOVER = r8;
        EPath r6 = new EPath("PATH_FROM_DISCOVER_FRIENDS", 10, 33);
        PATH_FROM_DISCOVER_FRIENDS = r6;
        EPath r12 = new EPath("PATH_FROM_GAME", 11, 34);
        PATH_FROM_GAME = r12;
        EPath r4 = new EPath("PATH_FROM_SEARCH", 12, 35);
        PATH_FROM_SEARCH = r4;
        EPath r2 = new EPath("PATH_FROM_PROFILE", 13, 36);
        PATH_FROM_PROFILE = r2;
        EPath r14 = new EPath("PATH_FROM_FOLLOW_BACK", 14, 37);
        PATH_FROM_FOLLOW_BACK = r14;
        EPath r15 = new EPath("PATH_FROM_PLAY_WITH_FRIENDS", 15, 38);
        PATH_FROM_PLAY_WITH_FRIENDS = r15;
        EPath r16 = new EPath("PATH_FROM_MESSAGE", 16, 39);
        PATH_FROM_MESSAGE = r16;
        EPath r17 = new EPath("PATH_FROM_FACEBOOK", 17, 40);
        PATH_FROM_FACEBOOK = r17;
        EPath r18 = new EPath("PATH_FROM_MOBILE_CONTACT", 18, 41);
        PATH_FROM_MOBILE_CONTACT = r18;
        EPath r19 = new EPath("PATH_FROM_ZALO", 19, 42);
        PATH_FROM_ZALO = r19;
        EPath r20 = new EPath("PATH_FROM_NT", 20, 99);
        PATH_FROM_NT = r20;
        EPath r21 = new EPath("PATH_OTHER", 21, 100);
        PATH_OTHER = r21;
        EPath r22 = new EPath("PATH_FROM_HAGO_FOLLOW_MT", 22, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        PATH_FROM_HAGO_FOLLOW_MT = r22;
        EPath r23 = new EPath("UNRECOGNIZED", 23, -1);
        UNRECOGNIZED = r23;
        $VALUES = new EPath[]{r0, r1, r3, r5, r7, r9, r11, r13, r10, r8, r6, r12, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPath.class);
    }

    private EPath(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPath fromValue(int r1) {
        if (r1 == 0) goto L69;
        if (r1 == 1) goto L67;
        if (r1 == 2) goto L65;
        if (r1 == 3) goto L63;
        if (r1 == 4) goto L61;
        if (r1 == 5) goto L59;
        if (r1 == 10) goto L57;
        if (r1 == 200) goto L55;
        if (r1 == 99) goto L53;
        if (r1 == 100) goto L51;
        switch(r1) {
            case 30: goto L49;
            case 31: goto L47;
            case 32: goto L45;
            case 33: goto L43;
            case 34: goto L41;
            case 35: goto L39;
            case 36: goto L37;
            case 37: goto L35;
            case 38: goto L33;
            case 39: goto L31;
            case 40: goto L29;
            case 41: goto L27;
            case 42: goto L25;
            default: goto L23;
        };
    L23:
        return UNRECOGNIZED;
    L25:
        return PATH_FROM_ZALO;
    L27:
        return PATH_FROM_MOBILE_CONTACT;
    L29:
        return PATH_FROM_FACEBOOK;
    L31:
        return PATH_FROM_MESSAGE;
    L33:
        return PATH_FROM_PLAY_WITH_FRIENDS;
    L35:
        return PATH_FROM_FOLLOW_BACK;
    L37:
        return PATH_FROM_PROFILE;
    L39:
        return PATH_FROM_SEARCH;
    L41:
        return PATH_FROM_GAME;
    L43:
        return PATH_FROM_DISCOVER_FRIENDS;
    L45:
        return PATH_FROM_DISCOVER;
    L47:
        return PATH_FROM_PARTY;
    L49:
        return PATH_FAKE;
    L51:
        return PATH_OTHER;
    L53:
        return PATH_FROM_NT;
    L55:
        return PATH_FROM_HAGO_FOLLOW_MT;
    L57:
        return PATH_OLD_FRIENDS;
    L59:
        return PATH_GROUP;
    L61:
        return PATH_VIDEO;
    L63:
        return PATH_VOICE;
    L65:
        return PATH_GAME;
    L67:
        return PATH_BBS;
    L69:
        return PATH_CHANNEL;
    }

    public static EPath valueOf(String r1) {
        return (EPath) Enum.valueOf(EPath.class, r1);
    }

    public static EPath[] values() {
        return (EPath[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
