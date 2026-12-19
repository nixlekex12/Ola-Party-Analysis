package ikxd.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum PushPayloadType extends Enum<PushPayloadType> implements WireEnum {
    private static final /* synthetic */ PushPayloadType[] $VALUES = null;
    public static final ProtoAdapter<PushPayloadType> ADAPTER = null;
    public static final PushPayloadType PushPayloadCertificationInvite = null;
    public static final PushPayloadType UNRECOGNIZED = null;
    public static final PushPayloadType kPushPayloadAppJump = null;
    public static final PushPayloadType kPushPayloadAutoGuestLogin = null;
    public static final PushPayloadType kPushPayloadBBS = null;
    public static final PushPayloadType kPushPayloadBBSSPost = null;
    public static final PushPayloadType kPushPayloadBBSSquare = null;
    public static final PushPayloadType kPushPayloadBBSTag = null;
    public static final PushPayloadType kPushPayloadBifollow = null;
    public static final PushPayloadType kPushPayloadChannel = null;
    public static final PushPayloadType kPushPayloadChannelRecall = null;
    public static final PushPayloadType kPushPayloadChatRoomPlayType = null;
    public static final PushPayloadType kPushPayloadContactsQuiz = null;
    public static final PushPayloadType kPushPayloadContactsQuizOfficialWelcome = null;
    public static final PushPayloadType kPushPayloadContactsQuizRegisterNotify = null;
    public static final PushPayloadType kPushPayloadDiscover = null;
    public static final PushPayloadType kPushPayloadDiscoverPeople = null;
    public static final PushPayloadType kPushPayloadFans = null;
    public static final PushPayloadType kPushPayloadFirstRadioRoom = null;
    public static final PushPayloadType kPushPayloadFriend = null;
    public static final PushPayloadType kPushPayloadGame = null;
    public static final PushPayloadType kPushPayloadGamePublic = null;
    public static final PushPayloadType kPushPayloadGameRank = null;
    public static final PushPayloadType kPushPayloadGroup = null;
    public static final PushPayloadType kPushPayloadGroupNotify = null;
    public static final PushPayloadType kPushPayloadIm = null;
    public static final PushPayloadType kPushPayloadImMain = null;
    public static final PushPayloadType kPushPayloadIndependentGame = null;
    public static final PushPayloadType kPushPayloadJump = null;
    public static final PushPayloadType kPushPayloadMain = null;
    public static final PushPayloadType kPushPayloadOfficialAccount = null;
    public static final PushPayloadType kPushPayloadPKOverdue = null;
    public static final PushPayloadType kPushPayloadPopUp = null;
    public static final PushPayloadType kPushPayloadRandomVoiceChat = null;
    public static final PushPayloadType kPushPayloadSScreenGame = null;
    public static final PushPayloadType kPushPayloadSingleGame = null;
    public static final PushPayloadType kPushPayloadTeamMatch = null;
    public static final PushPayloadType kPushPayloadTinder = null;
    public static final PushPayloadType kPushPayloadUInfo = null;
    public static final PushPayloadType kPushPayloadUnknown = null;
    public static final PushPayloadType kPushPayloadVoiceChat = null;
    public static final PushPayloadType kPushPayloadVoiceChatInvite = null;
    public static final PushPayloadType kPushPayloadWebJump = null;
    public static final PushPayloadType kPushPayloadWemeet = null;
    public static final PushPayloadType kPushPayloadWolf = null;
    public static final PushPayloadType kPushPayloadnionUOperGame = null;
    private final int value;

    static {
        PushPayloadType r0 = new PushPayloadType("kPushPayloadUnknown", 0, 0);
        kPushPayloadUnknown = r0;
        PushPayloadType r1 = new PushPayloadType("kPushPayloadIm", 1, 1);
        kPushPayloadIm = r1;
        PushPayloadType r3 = new PushPayloadType("kPushPayloadWebJump", 2, 2);
        kPushPayloadWebJump = r3;
        PushPayloadType r5 = new PushPayloadType("kPushPayloadAppJump", 3, 3);
        kPushPayloadAppJump = r5;
        PushPayloadType r7 = new PushPayloadType("kPushPayloadFriend", 4, 4);
        kPushPayloadFriend = r7;
        PushPayloadType r9 = new PushPayloadType("kPushPayloadWolf", 5, 5);
        kPushPayloadWolf = r9;
        PushPayloadType r11 = new PushPayloadType("kPushPayloadUInfo", 6, 6);
        kPushPayloadUInfo = r11;
        PushPayloadType r13 = new PushPayloadType("kPushPayloadSingleGame", 7, 7);
        kPushPayloadSingleGame = r13;
        PushPayloadType r15 = new PushPayloadType("kPushPayloadSScreenGame", 8, 8);
        kPushPayloadSScreenGame = r15;
        PushPayloadType r14 = new PushPayloadType("kPushPayloadGame", 9, 9);
        kPushPayloadGame = r14;
        PushPayloadType r12 = new PushPayloadType("kPushPayloadGameRank", 10, 10);
        kPushPayloadGameRank = r12;
        PushPayloadType r10 = new PushPayloadType("kPushPayloadMain", 11, 11);
        kPushPayloadMain = r10;
        PushPayloadType r8 = new PushPayloadType("kPushPayloadImMain", 12, 12);
        kPushPayloadImMain = r8;
        PushPayloadType r6 = new PushPayloadType("kPushPayloadTeamMatch", 13, 13);
        kPushPayloadTeamMatch = r6;
        PushPayloadType r4 = new PushPayloadType("kPushPayloadTinder", 14, 14);
        kPushPayloadTinder = r4;
        PushPayloadType r2 = new PushPayloadType("kPushPayloadWemeet", 15, 15);
        kPushPayloadWemeet = r2;
        PushPayloadType r16 = new PushPayloadType("kPushPayloadContactsQuizRegisterNotify", 16, 16);
        kPushPayloadContactsQuizRegisterNotify = r16;
        PushPayloadType r17 = new PushPayloadType("kPushPayloadContactsQuizOfficialWelcome", 17, 17);
        kPushPayloadContactsQuizOfficialWelcome = r17;
        PushPayloadType r18 = new PushPayloadType("kPushPayloadContactsQuiz", 18, 18);
        kPushPayloadContactsQuiz = r18;
        PushPayloadType r19 = new PushPayloadType("kPushPayloadVoiceChatInvite", 19, 19);
        kPushPayloadVoiceChatInvite = r19;
        PushPayloadType r20 = new PushPayloadType("kPushPayloadDiscover", 20, 20);
        kPushPayloadDiscover = r20;
        PushPayloadType r21 = new PushPayloadType("kPushPayloadVoiceChat", 21, 21);
        kPushPayloadVoiceChat = r21;
        PushPayloadType r22 = new PushPayloadType("kPushPayloadIndependentGame", 22, 22);
        kPushPayloadIndependentGame = r22;
        PushPayloadType r23 = new PushPayloadType("kPushPayloadGroup", 23, 23);
        kPushPayloadGroup = r23;
        PushPayloadType r24 = new PushPayloadType("kPushPayloadChannel", 24, 24);
        kPushPayloadChannel = r24;
        PushPayloadType r25 = new PushPayloadType("kPushPayloadPopUp", 25, 25);
        kPushPayloadPopUp = r25;
        PushPayloadType r26 = new PushPayloadType("kPushPayloadJump", 26, 26);
        kPushPayloadJump = r26;
        PushPayloadType r27 = new PushPayloadType("kPushPayloadGamePublic", 27, 27);
        kPushPayloadGamePublic = r27;
        PushPayloadType r28 = new PushPayloadType("kPushPayloadChatRoomPlayType", 28, 28);
        kPushPayloadChatRoomPlayType = r28;
        PushPayloadType r29 = new PushPayloadType("kPushPayloadBBS", 29, 29);
        kPushPayloadBBS = r29;
        PushPayloadType r30 = new PushPayloadType("kPushPayloadOfficialAccount", 30, 30);
        kPushPayloadOfficialAccount = r30;
        PushPayloadType r31 = new PushPayloadType("kPushPayloadRandomVoiceChat", 31, 31);
        kPushPayloadRandomVoiceChat = r31;
        PushPayloadType r32 = new PushPayloadType("kPushPayloadBBSSquare", 32, 32);
        kPushPayloadBBSSquare = r32;
        PushPayloadType r33 = new PushPayloadType("kPushPayloadBBSTag", 33, 33);
        kPushPayloadBBSTag = r33;
        PushPayloadType r34 = new PushPayloadType("kPushPayloadBBSSPost", 34, 34);
        kPushPayloadBBSSPost = r34;
        PushPayloadType r35 = new PushPayloadType("kPushPayloadnionUOperGame", 35, 35);
        kPushPayloadnionUOperGame = r35;
        PushPayloadType r36 = new PushPayloadType("kPushPayloadFans", 36, 36);
        kPushPayloadFans = r36;
        PushPayloadType r37 = new PushPayloadType("kPushPayloadBifollow", 37, 37);
        kPushPayloadBifollow = r37;
        PushPayloadType r38 = new PushPayloadType("kPushPayloadPKOverdue", 38, 38);
        kPushPayloadPKOverdue = r38;
        PushPayloadType r39 = new PushPayloadType("PushPayloadCertificationInvite", 39, 39);
        PushPayloadCertificationInvite = r39;
        PushPayloadType r40 = new PushPayloadType("kPushPayloadFirstRadioRoom", 40, 40);
        kPushPayloadFirstRadioRoom = r40;
        PushPayloadType r41 = new PushPayloadType("kPushPayloadAutoGuestLogin", 41, 41);
        kPushPayloadAutoGuestLogin = r41;
        PushPayloadType r42 = new PushPayloadType("kPushPayloadDiscoverPeople", 42, 42);
        kPushPayloadDiscoverPeople = r42;
        PushPayloadType r43 = new PushPayloadType("kPushPayloadChannelRecall", 43, 43);
        kPushPayloadChannelRecall = r43;
        PushPayloadType r44 = new PushPayloadType("kPushPayloadGroupNotify", 44, 44);
        kPushPayloadGroupNotify = r44;
        PushPayloadType r45 = new PushPayloadType("UNRECOGNIZED", 45, -1);
        UNRECOGNIZED = r45;
        $VALUES = new PushPayloadType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45};
        ADAPTER = ProtoAdapter.newEnumAdapter(PushPayloadType.class);
    }

    private PushPayloadType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PushPayloadType fromValue(int r0) {
        switch(r0) {
            case 0: goto L94;
            case 1: goto L92;
            case 2: goto L90;
            case 3: goto L88;
            case 4: goto L86;
            case 5: goto L84;
            case 6: goto L82;
            case 7: goto L80;
            case 8: goto L78;
            case 9: goto L76;
            case 10: goto L74;
            case 11: goto L72;
            case 12: goto L70;
            case 13: goto L68;
            case 14: goto L66;
            case 15: goto L64;
            case 16: goto L62;
            case 17: goto L60;
            case 18: goto L58;
            case 19: goto L56;
            case 20: goto L54;
            case 21: goto L52;
            case 22: goto L50;
            case 23: goto L48;
            case 24: goto L46;
            case 25: goto L44;
            case 26: goto L42;
            case 27: goto L40;
            case 28: goto L38;
            case 29: goto L36;
            case 30: goto L34;
            case 31: goto L32;
            case 32: goto L30;
            case 33: goto L28;
            case 34: goto L26;
            case 35: goto L24;
            case 36: goto L22;
            case 37: goto L20;
            case 38: goto L18;
            case 39: goto L16;
            case 40: goto L14;
            case 41: goto L12;
            case 42: goto L10;
            case 43: goto L8;
            case 44: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kPushPayloadGroupNotify;
    L8:
        return kPushPayloadChannelRecall;
    L10:
        return kPushPayloadDiscoverPeople;
    L12:
        return kPushPayloadAutoGuestLogin;
    L14:
        return kPushPayloadFirstRadioRoom;
    L16:
        return PushPayloadCertificationInvite;
    L18:
        return kPushPayloadPKOverdue;
    L20:
        return kPushPayloadBifollow;
    L22:
        return kPushPayloadFans;
    L24:
        return kPushPayloadnionUOperGame;
    L26:
        return kPushPayloadBBSSPost;
    L28:
        return kPushPayloadBBSTag;
    L30:
        return kPushPayloadBBSSquare;
    L32:
        return kPushPayloadRandomVoiceChat;
    L34:
        return kPushPayloadOfficialAccount;
    L36:
        return kPushPayloadBBS;
    L38:
        return kPushPayloadChatRoomPlayType;
    L40:
        return kPushPayloadGamePublic;
    L42:
        return kPushPayloadJump;
    L44:
        return kPushPayloadPopUp;
    L46:
        return kPushPayloadChannel;
    L48:
        return kPushPayloadGroup;
    L50:
        return kPushPayloadIndependentGame;
    L52:
        return kPushPayloadVoiceChat;
    L54:
        return kPushPayloadDiscover;
    L56:
        return kPushPayloadVoiceChatInvite;
    L58:
        return kPushPayloadContactsQuiz;
    L60:
        return kPushPayloadContactsQuizOfficialWelcome;
    L62:
        return kPushPayloadContactsQuizRegisterNotify;
    L64:
        return kPushPayloadWemeet;
    L66:
        return kPushPayloadTinder;
    L68:
        return kPushPayloadTeamMatch;
    L70:
        return kPushPayloadImMain;
    L72:
        return kPushPayloadMain;
    L74:
        return kPushPayloadGameRank;
    L76:
        return kPushPayloadGame;
    L78:
        return kPushPayloadSScreenGame;
    L80:
        return kPushPayloadSingleGame;
    L82:
        return kPushPayloadUInfo;
    L84:
        return kPushPayloadWolf;
    L86:
        return kPushPayloadFriend;
    L88:
        return kPushPayloadAppJump;
    L90:
        return kPushPayloadWebJump;
    L92:
        return kPushPayloadIm;
    L94:
        return kPushPayloadUnknown;
    }

    public static PushPayloadType valueOf(String r1) {
        return (PushPayloadType) Enum.valueOf(PushPayloadType.class, r1);
    }

    public static PushPayloadType[] values() {
        return (PushPayloadType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
