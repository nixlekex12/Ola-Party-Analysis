package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriARGift = null;
    public static final Uri UriAcceptJoinMic = null;
    public static final Uri UriBanned = null;
    public static final Uri UriBgMusicNotify = null;
    public static final Uri UriChangeJoinMicType = null;
    public static final Uri UriChangeJoinMode = null;
    public static final Uri UriChangeSeat = null;
    public static final Uri UriChannelBanned = null;
    public static final Uri UriChannelLock = null;
    public static final Uri UriChannelManager = null;
    public static final Uri UriChannelRoomPartyEntry = null;
    public static final Uri UriChannelUpgradeNotify = null;
    public static final Uri UriCloseJoinMic = null;
    public static final Uri UriCloseRoom = null;
    public static final Uri UriEnter = null;
    public static final Uri UriExecuteEnter = null;
    public static final Uri UriForbidAgeOpenCamera = null;
    public static final Uri UriForceLeaveNotify = null;
    public static final Uri UriFreeSitdownApply = null;
    public static final Uri UriGameFinish = null;
    public static final Uri UriGlobalLeaveNotify = null;
    public static final Uri UriInviteJoinMic = null;
    public static final Uri UriJoinMicBalanceBelow = null;
    public static final Uri UriJoinMicPriceChange = null;
    public static final Uri UriJoinMicQueue = null;
    public static final Uri UriKTVStatusNotify = null;
    public static final Uri UriKickOff = null;
    public static final Uri UriLeave = null;
    public static final Uri UriLoadPlugin = null;
    public static final Uri UriLockAllSeats = null;
    public static final Uri UriLockSeat = null;
    public static final Uri UriNewBackground = null;
    public static final Uri UriNone = null;
    public static final Uri UriOnlines = null;
    public static final Uri UriOnlinesDisplay = null;
    public static final Uri UriOpenVoiceChat = null;
    public static final Uri UriProbe = null;
    public static final Uri UriRadioStationNotify = null;
    public static final Uri UriReady = null;
    public static final Uri UriReceiveMsg = null;
    public static final Uri UriRejectJoinMic = null;
    public static final Uri UriRemindPlayerEnter = null;
    public static final Uri UriRoomAnchorTextMsg = null;
    public static final Uri UriSeat = null;
    public static final Uri UriSeatPattern = null;
    public static final Uri UriSetBackground = null;
    public static final Uri UriSetMic = null;
    public static final Uri UriSetPartyBackgroundNotify = null;
    public static final Uri UriSetVideo = null;
    public static final Uri UriSitDown = null;
    public static final Uri UriSitDownPlzAccept = null;
    public static final Uri UriSitdownApplyListChange = null;
    public static final Uri UriSitdownApplyResult = null;
    public static final Uri UriSitdownPlz = null;
    public static final Uri UriSitdownRemind = null;
    public static final Uri UriStandUp = null;
    public static final Uri UriStandUpPlz = null;
    public static final Uri UriStartGame = null;
    public static final Uri UriStartJoinMic = null;
    public static final Uri UriSwitchLbsNotify = null;
    public static final Uri UriUnlockSeat = null;
    public static final Uri UriUpdateBgMusicSettingNotify = null;
    public static final Uri UriVideoStatusNotify = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriOnlines", 1, 10);
        UriOnlines = r1;
        Uri r3 = new Uri("UriBanned", 2, 11);
        UriBanned = r3;
        Uri r4 = new Uri("UriReceiveMsg", 3, 12);
        UriReceiveMsg = r4;
        Uri r6 = new Uri("UriKickOff", 4, 13);
        UriKickOff = r6;
        Uri r8 = new Uri("UriChannelBanned", 5, 14);
        UriChannelBanned = r8;
        Uri r10 = new Uri("UriSeat", 6, 15);
        UriSeat = r10;
        Uri r12 = new Uri("UriLoadPlugin", 7, 16);
        UriLoadPlugin = r12;
        Uri r2 = new Uri("UriProbe", 8, 18);
        UriProbe = r2;
        Uri r14 = new Uri("UriChangeJoinMode", 9, 19);
        UriChangeJoinMode = r14;
        Uri r13 = new Uri("UriEnter", 10, 20);
        UriEnter = r13;
        Uri r15 = new Uri("UriLeave", 11, 21);
        UriLeave = r15;
        Uri r5 = new Uri("UriSitDown", 12, 30);
        UriSitDown = r5;
        Uri r7 = new Uri("UriStandUp", 13, 31);
        UriStandUp = r7;
        Uri r9 = new Uri("UriSitdownPlz", 14, 32);
        UriSitdownPlz = r9;
        Uri r11 = new Uri("UriSitDownPlzAccept", 15, 33);
        UriSitDownPlzAccept = r11;
        Uri r16 = new Uri("UriStandUpPlz", 16, 34);
        UriStandUpPlz = r16;
        Uri r17 = new Uri("UriLockSeat", 17, 35);
        UriLockSeat = r17;
        Uri r18 = new Uri("UriSetMic", 18, 36);
        UriSetMic = r18;
        Uri r19 = new Uri("UriChangeSeat", 19, 37);
        UriChangeSeat = r19;
        Uri r20 = new Uri("UriSetBackground", 20, 38);
        UriSetBackground = r20;
        Uri r21 = new Uri("UriNewBackground", 21, 39);
        UriNewBackground = r21;
        Uri r22 = new Uri("UriUnlockSeat", 22, 40);
        UriUnlockSeat = r22;
        Uri r23 = new Uri("UriOpenVoiceChat", 23, 41);
        UriOpenVoiceChat = r23;
        Uri r24 = new Uri("UriChannelLock", 24, 42);
        UriChannelLock = r24;
        Uri r25 = new Uri("UriReady", 25, 43);
        UriReady = r25;
        Uri r26 = new Uri("UriStartGame", 26, 44);
        UriStartGame = r26;
        Uri r27 = new Uri("UriGameFinish", 27, 45);
        UriGameFinish = r27;
        Uri r28 = new Uri("UriChannelManager", 28, 46);
        UriChannelManager = r28;
        Uri r29 = new Uri("UriExecuteEnter", 29, 47);
        UriExecuteEnter = r29;
        Uri r30 = new Uri("UriRadioStationNotify", 30, 48);
        UriRadioStationNotify = r30;
        Uri r31 = new Uri("UriVideoStatusNotify", 31, 49);
        UriVideoStatusNotify = r31;
        Uri r32 = new Uri("UriKTVStatusNotify", 32, 50);
        UriKTVStatusNotify = r32;
        Uri r33 = new Uri("UriChannelUpgradeNotify", 33, 51);
        UriChannelUpgradeNotify = r33;
        Uri r34 = new Uri("UriSwitchLbsNotify", 34, 52);
        UriSwitchLbsNotify = r34;
        Uri r35 = new Uri("UriSetPartyBackgroundNotify", 35, 53);
        UriSetPartyBackgroundNotify = r35;
        Uri r36 = new Uri("UriBgMusicNotify", 36, 54);
        UriBgMusicNotify = r36;
        Uri r37 = new Uri("UriUpdateBgMusicSettingNotify", 37, 55);
        UriUpdateBgMusicSettingNotify = r37;
        Uri r38 = new Uri("UriGlobalLeaveNotify", 38, 56);
        UriGlobalLeaveNotify = r38;
        Uri r39 = new Uri("UriForceLeaveNotify", 39, 57);
        UriForceLeaveNotify = r39;
        Uri r40 = new Uri("UriSetVideo", 40, 58);
        UriSetVideo = r40;
        Uri r41 = new Uri("UriLockAllSeats", 41, 59);
        UriLockAllSeats = r41;
        Uri r42 = new Uri("UriRemindPlayerEnter", 42, 60);
        UriRemindPlayerEnter = r42;
        Uri r43 = new Uri("UriARGift", 43, 61);
        UriARGift = r43;
        Uri r44 = new Uri("UriJoinMicQueue", 44, 62);
        UriJoinMicQueue = r44;
        Uri r45 = new Uri("UriStartJoinMic", 45, 63);
        UriStartJoinMic = r45;
        Uri r46 = new Uri("UriChangeJoinMicType", 46, 64);
        UriChangeJoinMicType = r46;
        Uri r47 = new Uri("UriCloseJoinMic", 47, 65);
        UriCloseJoinMic = r47;
        Uri r48 = new Uri("UriInviteJoinMic", 48, 66);
        UriInviteJoinMic = r48;
        Uri r49 = new Uri("UriAcceptJoinMic", 49, 67);
        UriAcceptJoinMic = r49;
        Uri r50 = new Uri("UriRejectJoinMic", 50, 68);
        UriRejectJoinMic = r50;
        Uri r51 = new Uri("UriRoomAnchorTextMsg", 51, 69);
        UriRoomAnchorTextMsg = r51;
        Uri r52 = new Uri("UriForbidAgeOpenCamera", 52, 70);
        UriForbidAgeOpenCamera = r52;
        Uri r53 = new Uri("UriChannelRoomPartyEntry", 53, 71);
        UriChannelRoomPartyEntry = r53;
        Uri r54 = new Uri("UriCloseRoom", 54, 72);
        UriCloseRoom = r54;
        Uri r55 = new Uri("UriSitdownApplyListChange", 55, 73);
        UriSitdownApplyListChange = r55;
        Uri r56 = new Uri("UriSitdownApplyResult", 56, 74);
        UriSitdownApplyResult = r56;
        Uri r57 = new Uri("UriSitdownRemind", 57, 75);
        UriSitdownRemind = r57;
        Uri r58 = new Uri("UriSeatPattern", 58, 76);
        UriSeatPattern = r58;
        Uri r59 = new Uri("UriJoinMicBalanceBelow", 59, 77);
        UriJoinMicBalanceBelow = r59;
        Uri r60 = new Uri("UriJoinMicPriceChange", 60, 78);
        UriJoinMicPriceChange = r60;
        Uri r61 = new Uri("UriFreeSitdownApply", 61, 79);
        UriFreeSitdownApply = r61;
        Uri r62 = new Uri("UriOnlinesDisplay", 62, 80);
        UriOnlinesDisplay = r62;
        Uri r63 = new Uri("UNRECOGNIZED", 63, -1);
        UNRECOGNIZED = r63;
        $VALUES = new Uri[]{r0, r1, r3, r4, r6, r8, r10, r12, r2, r14, r13, r15, r5, r7, r9, r11, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        if (r0 == 0) goto L133;
        switch(r0) {
            case 10: goto L131;
            case 11: goto L129;
            case 12: goto L127;
            case 13: goto L125;
            case 14: goto L123;
            case 15: goto L121;
            case 16: goto L119;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 18: goto L117;
            case 19: goto L115;
            case 20: goto L113;
            case 21: goto L111;
            default: goto L5;
        };
    L5:
        switch(r0) {
            case 30: goto L109;
            case 31: goto L107;
            case 32: goto L105;
            case 33: goto L103;
            case 34: goto L101;
            case 35: goto L99;
            case 36: goto L97;
            case 37: goto L95;
            case 38: goto L93;
            case 39: goto L91;
            case 40: goto L89;
            case 41: goto L87;
            case 42: goto L85;
            case 43: goto L83;
            case 44: goto L81;
            case 45: goto L79;
            case 46: goto L77;
            case 47: goto L75;
            case 48: goto L73;
            case 49: goto L71;
            case 50: goto L69;
            case 51: goto L67;
            case 52: goto L65;
            case 53: goto L63;
            case 54: goto L61;
            case 55: goto L59;
            case 56: goto L57;
            case 57: goto L55;
            case 58: goto L53;
            case 59: goto L51;
            case 60: goto L49;
            case 61: goto L47;
            case 62: goto L45;
            case 63: goto L43;
            case 64: goto L41;
            case 65: goto L39;
            case 66: goto L37;
            case 67: goto L35;
            case 68: goto L33;
            case 69: goto L31;
            case 70: goto L29;
            case 71: goto L27;
            case 72: goto L25;
            case 73: goto L23;
            case 74: goto L21;
            case 75: goto L19;
            case 76: goto L17;
            case 77: goto L15;
            case 78: goto L13;
            case 79: goto L11;
            case 80: goto L9;
            default: goto L7;
        };
    L7:
        return UNRECOGNIZED;
    L9:
        return UriOnlinesDisplay;
    L11:
        return UriFreeSitdownApply;
    L13:
        return UriJoinMicPriceChange;
    L15:
        return UriJoinMicBalanceBelow;
    L17:
        return UriSeatPattern;
    L19:
        return UriSitdownRemind;
    L21:
        return UriSitdownApplyResult;
    L23:
        return UriSitdownApplyListChange;
    L25:
        return UriCloseRoom;
    L27:
        return UriChannelRoomPartyEntry;
    L29:
        return UriForbidAgeOpenCamera;
    L31:
        return UriRoomAnchorTextMsg;
    L33:
        return UriRejectJoinMic;
    L35:
        return UriAcceptJoinMic;
    L37:
        return UriInviteJoinMic;
    L39:
        return UriCloseJoinMic;
    L41:
        return UriChangeJoinMicType;
    L43:
        return UriStartJoinMic;
    L45:
        return UriJoinMicQueue;
    L47:
        return UriARGift;
    L49:
        return UriRemindPlayerEnter;
    L51:
        return UriLockAllSeats;
    L53:
        return UriSetVideo;
    L55:
        return UriForceLeaveNotify;
    L57:
        return UriGlobalLeaveNotify;
    L59:
        return UriUpdateBgMusicSettingNotify;
    L61:
        return UriBgMusicNotify;
    L63:
        return UriSetPartyBackgroundNotify;
    L65:
        return UriSwitchLbsNotify;
    L67:
        return UriChannelUpgradeNotify;
    L69:
        return UriKTVStatusNotify;
    L71:
        return UriVideoStatusNotify;
    L73:
        return UriRadioStationNotify;
    L75:
        return UriExecuteEnter;
    L77:
        return UriChannelManager;
    L79:
        return UriGameFinish;
    L81:
        return UriStartGame;
    L83:
        return UriReady;
    L85:
        return UriChannelLock;
    L87:
        return UriOpenVoiceChat;
    L89:
        return UriUnlockSeat;
    L91:
        return UriNewBackground;
    L93:
        return UriSetBackground;
    L95:
        return UriChangeSeat;
    L97:
        return UriSetMic;
    L99:
        return UriLockSeat;
    L101:
        return UriStandUpPlz;
    L103:
        return UriSitDownPlzAccept;
    L105:
        return UriSitdownPlz;
    L107:
        return UriStandUp;
    L109:
        return UriSitDown;
    L111:
        return UriLeave;
    L113:
        return UriEnter;
    L115:
        return UriChangeJoinMode;
    L117:
        return UriProbe;
    L119:
        return UriLoadPlugin;
    L121:
        return UriSeat;
    L123:
        return UriChannelBanned;
    L125:
        return UriKickOff;
    L127:
        return UriReceiveMsg;
    L129:
        return UriBanned;
    L131:
        return UriOnlines;
    L133:
        return UriNone;
    }

    public static Uri valueOf(String r1) {
        return (Uri) Enum.valueOf(Uri.class, r1);
    }

    public static Uri[] values() {
        return (Uri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
