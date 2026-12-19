package ikxd.pkgame;

import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final enum IKXDPKGameUri extends Enum<IKXDPKGameUri> implements WireEnum {
    private static final /* synthetic */ IKXDPKGameUri[] $VALUES = null;
    public static final ProtoAdapter<IKXDPKGameUri> ADAPTER = null;
    public static final IKXDPKGameUri UNRECOGNIZED = null;
    public static final IKXDPKGameUri kUriAcceptMatchInviteNotify = null;
    public static final IKXDPKGameUri kUriAcceptMatchInviteReq = null;
    public static final IKXDPKGameUri kUriAcceptMatchInviteRes = null;
    public static final IKXDPKGameUri kUriCancelMatchInviteNotify = null;
    public static final IKXDPKGameUri kUriCreateTeamReq = null;
    public static final IKXDPKGameUri kUriCreateTeamRes = null;
    public static final IKXDPKGameUri kUriGameDownloadFinishReq = null;
    public static final IKXDPKGameUri kUriGameDownloadFinishRes = null;
    public static final IKXDPKGameUri kUriGameVersionLimitReq = null;
    public static final IKXDPKGameUri kUriGameVersionLimitRes = null;
    public static final IKXDPKGameUri kUriIKXDPKGameImPkAcceptNotify = null;
    public static final IKXDPKGameUri kUriIKXDPKGameImPkCheckReq = null;
    public static final IKXDPKGameUri kUriIKXDPKGameImPkCheckRes = null;
    public static final IKXDPKGameUri kUriIKXDPKGameSinglePlayerGameReq = null;
    public static final IKXDPKGameUri kUriIKXDPKGameSinglePlayerGameRes = null;
    public static final IKXDPKGameUri kUriIKXDPkGameCancelUserMatchReq = null;
    public static final IKXDPKGameUri kUriIKXDPkGameCancelUserMatchRes = null;
    public static final IKXDPKGameUri kUriIKXDPkGameCancelUserMatchToIMReq = null;
    public static final IKXDPKGameUri kUriIKXDPkGameCancelUserMatchToIMRes = null;
    public static final IKXDPKGameUri kUriIKXDPkGameImPkAcceptReq = null;
    public static final IKXDPKGameUri kUriIKXDPkGameImPkAcceptRes = null;
    public static final IKXDPKGameUri kUriIKXDPkGameImPkCancelNotify = null;
    public static final IKXDPKGameUri kUriIKXDPkGameImPkCancelReq = null;
    public static final IKXDPKGameUri kUriIKXDPkGameImPkCancelRes = null;
    public static final IKXDPKGameUri kUriIKXDPkGameImPkNotify = null;
    public static final IKXDPKGameUri kUriIKXDPkGameImPkReq = null;
    public static final IKXDPKGameUri kUriIKXDPkGameImPkRes = null;
    public static final IKXDPKGameUri kUriIKXDPkGameIndepGameAcceptReq = null;
    public static final IKXDPKGameUri kUriIKXDPkGameIndepGameAcceptRes = null;
    public static final IKXDPKGameUri kUriIKXDPkGameNone = null;
    public static final IKXDPKGameUri kUriIKXDPkGameUserMatchHeartbeatReq = null;
    public static final IKXDPKGameUri kUriIKXDPkGameUserMatchHeartbeatRes = null;
    public static final IKXDPKGameUri kUriIKXDPkGameUserMatchNotify = null;
    public static final IKXDPKGameUri kUriIKXDPkGameUserMatchReq = null;
    public static final IKXDPKGameUri kUriIKXDPkGameUserMatchRes = null;
    public static final IKXDPKGameUri kUriIKXDPkGameUserMatchToIMHeartbeatReq = null;
    public static final IKXDPKGameUri kUriIKXDPkGameUserMatchToIMHeartbeatRes = null;
    public static final IKXDPKGameUri kUriIKXDPkGameUserMatchToIMNotify = null;
    public static final IKXDPKGameUri kUriIKXDPkGameUserMatchToIMRecentRecordReq = null;
    public static final IKXDPKGameUri kUriIKXDPkGameUserMatchToIMRecentRecordRes = null;
    public static final IKXDPKGameUri kUriIKXDPkGameUserMatchToIMReq = null;
    public static final IKXDPKGameUri kUriIKXDPkGameUserMatchToIMRes = null;
    public static final IKXDPKGameUri kUriImCancelCreateTeamReq = null;
    public static final IKXDPKGameUri kUriImCancelCreateTeamRes = null;
    public static final IKXDPKGameUri kUriImInviteCreateTeamReq = null;
    public static final IKXDPKGameUri kUriImInviteCreateTeamRes = null;
    public static final IKXDPKGameUri kUriJoinTeamReq = null;
    public static final IKXDPKGameUri kUriJoinTeamRes = null;
    public static final IKXDPKGameUri kUriLeaveTeamReq = null;
    public static final IKXDPKGameUri kUriLeaveTeamRes = null;
    public static final IKXDPKGameUri kUriMatchInviteNotify = null;
    public static final IKXDPKGameUri kUriRejectMatchInviteReq = null;
    public static final IKXDPKGameUri kUriRejectMatchInviteRes = null;
    public static final IKXDPKGameUri kUriSendAiImReq = null;
    public static final IKXDPKGameUri kUriSendAiImRes = null;
    public static final IKXDPKGameUri kUriTeamChangeNotify = null;
    public static final IKXDPKGameUri kUriTeamChangeTemplateReq = null;
    public static final IKXDPKGameUri kUriTeamChangeTemplateRes = null;
    public static final IKXDPKGameUri kUriTeamGetGameInfoReq = null;
    public static final IKXDPKGameUri kUriTeamGetGameInfoRes = null;
    public static final IKXDPKGameUri kUriTeamGetTeamInfoReq = null;
    public static final IKXDPKGameUri kUriTeamGetTeamInfoRes = null;
    public static final IKXDPKGameUri kUriTeamHeartbeatReq = null;
    public static final IKXDPKGameUri kUriTeamHeartbeatRes = null;
    public static final IKXDPKGameUri kUriTeamImInviteAcceptNotify = null;
    public static final IKXDPKGameUri kUriTeamImInviteAcceptReq = null;
    public static final IKXDPKGameUri kUriTeamImInviteAcceptRes = null;
    public static final IKXDPKGameUri kUriTeamMatchCancelNotify = null;
    public static final IKXDPKGameUri kUriTeamMatchCancelReq = null;
    public static final IKXDPKGameUri kUriTeamMatchCancelRes = null;
    public static final IKXDPKGameUri kUriTeamMatchNotify = null;
    public static final IKXDPKGameUri kUriTeamMatchReq = null;
    public static final IKXDPKGameUri kUriTeamMatchRes = null;
    public static final IKXDPKGameUri kUriTeamMatchStartNotify = null;
    public static final IKXDPKGameUri kUriTeamPlayAgainReq = null;
    public static final IKXDPKGameUri kUriTeamPlayAgainRes = null;
    public static final IKXDPKGameUri kUriUser2V2MatchNotify = null;
    public static final IKXDPKGameUri kUriUser2V2TeammateLeaveNotify = null;
    private final int value;

    static {
        IKXDPKGameUri r0 = new IKXDPKGameUri("kUriIKXDPkGameNone", 0, 0);
        kUriIKXDPkGameNone = r0;
        IKXDPKGameUri r1 = new IKXDPKGameUri("kUriIKXDPkGameUserMatchReq", 1, 10);
        kUriIKXDPkGameUserMatchReq = r1;
        IKXDPKGameUri r3 = new IKXDPKGameUri("kUriIKXDPkGameUserMatchRes", 2, 11);
        kUriIKXDPkGameUserMatchRes = r3;
        IKXDPKGameUri r4 = new IKXDPKGameUri("kUriIKXDPkGameCancelUserMatchReq", 3, 12);
        kUriIKXDPkGameCancelUserMatchReq = r4;
        IKXDPKGameUri r6 = new IKXDPKGameUri("kUriIKXDPkGameCancelUserMatchRes", 4, 13);
        kUriIKXDPkGameCancelUserMatchRes = r6;
        IKXDPKGameUri r8 = new IKXDPKGameUri("kUriIKXDPkGameUserMatchNotify", 5, 14);
        kUriIKXDPkGameUserMatchNotify = r8;
        IKXDPKGameUri r10 = new IKXDPKGameUri("kUriIKXDPkGameUserMatchHeartbeatReq", 6, 15);
        kUriIKXDPkGameUserMatchHeartbeatReq = r10;
        IKXDPKGameUri r12 = new IKXDPKGameUri("kUriIKXDPkGameUserMatchHeartbeatRes", 7, 16);
        kUriIKXDPkGameUserMatchHeartbeatRes = r12;
        IKXDPKGameUri r2 = new IKXDPKGameUri("kUriIKXDPkGameImPkReq", 8, 17);
        kUriIKXDPkGameImPkReq = r2;
        IKXDPKGameUri r14 = new IKXDPKGameUri("kUriIKXDPkGameImPkRes", 9, 18);
        kUriIKXDPkGameImPkRes = r14;
        IKXDPKGameUri r13 = new IKXDPKGameUri("kUriIKXDPkGameImPkAcceptReq", 10, 19);
        kUriIKXDPkGameImPkAcceptReq = r13;
        IKXDPKGameUri r15 = new IKXDPKGameUri("kUriIKXDPkGameImPkAcceptRes", 11, 20);
        kUriIKXDPkGameImPkAcceptRes = r15;
        IKXDPKGameUri r5 = new IKXDPKGameUri("kUriIKXDPKGameImPkAcceptNotify", 12, 21);
        kUriIKXDPKGameImPkAcceptNotify = r5;
        IKXDPKGameUri r7 = new IKXDPKGameUri("kUriIKXDPkGameImPkNotify", 13, 22);
        kUriIKXDPkGameImPkNotify = r7;
        IKXDPKGameUri r9 = new IKXDPKGameUri("kUriIKXDPkGameImPkCancelReq", 14, 23);
        kUriIKXDPkGameImPkCancelReq = r9;
        IKXDPKGameUri r11 = new IKXDPKGameUri("kUriIKXDPkGameImPkCancelRes", 15, 24);
        kUriIKXDPkGameImPkCancelRes = r11;
        IKXDPKGameUri r16 = new IKXDPKGameUri("kUriIKXDPkGameImPkCancelNotify", 16, 25);
        kUriIKXDPkGameImPkCancelNotify = r16;
        IKXDPKGameUri r17 = new IKXDPKGameUri("kUriIKXDPKGameSinglePlayerGameReq", 17, 26);
        kUriIKXDPKGameSinglePlayerGameReq = r17;
        IKXDPKGameUri r18 = new IKXDPKGameUri("kUriIKXDPKGameSinglePlayerGameRes", 18, 27);
        kUriIKXDPKGameSinglePlayerGameRes = r18;
        IKXDPKGameUri r19 = new IKXDPKGameUri("kUriIKXDPKGameImPkCheckReq", 19, 28);
        kUriIKXDPKGameImPkCheckReq = r19;
        IKXDPKGameUri r20 = new IKXDPKGameUri("kUriIKXDPKGameImPkCheckRes", 20, 29);
        kUriIKXDPKGameImPkCheckRes = r20;
        IKXDPKGameUri r21 = new IKXDPKGameUri("kUriIKXDPkGameUserMatchToIMReq", 21, 30);
        kUriIKXDPkGameUserMatchToIMReq = r21;
        IKXDPKGameUri r22 = new IKXDPKGameUri("kUriIKXDPkGameUserMatchToIMRes", 22, 31);
        kUriIKXDPkGameUserMatchToIMRes = r22;
        IKXDPKGameUri r23 = new IKXDPKGameUri("kUriIKXDPkGameCancelUserMatchToIMReq", 23, 32);
        kUriIKXDPkGameCancelUserMatchToIMReq = r23;
        IKXDPKGameUri r24 = new IKXDPKGameUri("kUriIKXDPkGameCancelUserMatchToIMRes", 24, 33);
        kUriIKXDPkGameCancelUserMatchToIMRes = r24;
        IKXDPKGameUri r25 = new IKXDPKGameUri("kUriIKXDPkGameUserMatchToIMNotify", 25, 34);
        kUriIKXDPkGameUserMatchToIMNotify = r25;
        IKXDPKGameUri r26 = new IKXDPKGameUri("kUriIKXDPkGameUserMatchToIMHeartbeatReq", 26, 35);
        kUriIKXDPkGameUserMatchToIMHeartbeatReq = r26;
        IKXDPKGameUri r27 = new IKXDPKGameUri("kUriIKXDPkGameUserMatchToIMHeartbeatRes", 27, 36);
        kUriIKXDPkGameUserMatchToIMHeartbeatRes = r27;
        IKXDPKGameUri r28 = new IKXDPKGameUri("kUriIKXDPkGameUserMatchToIMRecentRecordReq", 28, 37);
        kUriIKXDPkGameUserMatchToIMRecentRecordReq = r28;
        IKXDPKGameUri r29 = new IKXDPKGameUri("kUriIKXDPkGameUserMatchToIMRecentRecordRes", 29, 38);
        kUriIKXDPkGameUserMatchToIMRecentRecordRes = r29;
        IKXDPKGameUri r30 = new IKXDPKGameUri("kUriIKXDPkGameIndepGameAcceptReq", 30, 39);
        kUriIKXDPkGameIndepGameAcceptReq = r30;
        IKXDPKGameUri r31 = new IKXDPKGameUri("kUriIKXDPkGameIndepGameAcceptRes", 31, 40);
        kUriIKXDPkGameIndepGameAcceptRes = r31;
        IKXDPKGameUri r32 = new IKXDPKGameUri("kUriSendAiImReq", 32, 41);
        kUriSendAiImReq = r32;
        IKXDPKGameUri r33 = new IKXDPKGameUri("kUriSendAiImRes", 33, 42);
        kUriSendAiImRes = r33;
        IKXDPKGameUri r34 = new IKXDPKGameUri("kUriUser2V2MatchNotify", 34, 43);
        kUriUser2V2MatchNotify = r34;
        IKXDPKGameUri r35 = new IKXDPKGameUri("kUriUser2V2TeammateLeaveNotify", 35, 44);
        kUriUser2V2TeammateLeaveNotify = r35;
        IKXDPKGameUri r36 = new IKXDPKGameUri("kUriMatchInviteNotify", 36, 45);
        kUriMatchInviteNotify = r36;
        IKXDPKGameUri r37 = new IKXDPKGameUri("kUriAcceptMatchInviteNotify", 37, 46);
        kUriAcceptMatchInviteNotify = r37;
        IKXDPKGameUri r38 = new IKXDPKGameUri("kUriCancelMatchInviteNotify", 38, 47);
        kUriCancelMatchInviteNotify = r38;
        IKXDPKGameUri r39 = new IKXDPKGameUri("kUriAcceptMatchInviteReq", 39, 48);
        kUriAcceptMatchInviteReq = r39;
        IKXDPKGameUri r40 = new IKXDPKGameUri("kUriAcceptMatchInviteRes", 40, 49);
        kUriAcceptMatchInviteRes = r40;
        IKXDPKGameUri r41 = new IKXDPKGameUri("kUriRejectMatchInviteReq", 41, 50);
        kUriRejectMatchInviteReq = r41;
        IKXDPKGameUri r42 = new IKXDPKGameUri("kUriRejectMatchInviteRes", 42, 51);
        kUriRejectMatchInviteRes = r42;
        IKXDPKGameUri r43 = new IKXDPKGameUri("kUriGameDownloadFinishReq", 43, 52);
        kUriGameDownloadFinishReq = r43;
        IKXDPKGameUri r44 = new IKXDPKGameUri("kUriGameDownloadFinishRes", 44, 53);
        kUriGameDownloadFinishRes = r44;
        IKXDPKGameUri r45 = new IKXDPKGameUri("kUriCreateTeamReq", 45, 100);
        kUriCreateTeamReq = r45;
        IKXDPKGameUri r46 = new IKXDPKGameUri("kUriCreateTeamRes", 46, 101);
        kUriCreateTeamRes = r46;
        IKXDPKGameUri r47 = new IKXDPKGameUri("kUriImInviteCreateTeamReq", 47, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        kUriImInviteCreateTeamReq = r47;
        IKXDPKGameUri r48 = new IKXDPKGameUri("kUriImInviteCreateTeamRes", 48, 103);
        kUriImInviteCreateTeamRes = r48;
        IKXDPKGameUri r49 = new IKXDPKGameUri("kUriImCancelCreateTeamReq", 49, LocationRequest.PRIORITY_LOW_POWER);
        kUriImCancelCreateTeamReq = r49;
        IKXDPKGameUri r50 = new IKXDPKGameUri("kUriImCancelCreateTeamRes", 50, LocationRequest.PRIORITY_NO_POWER);
        kUriImCancelCreateTeamRes = r50;
        IKXDPKGameUri r51 = new IKXDPKGameUri("kUriJoinTeamReq", 51, 106);
        kUriJoinTeamReq = r51;
        IKXDPKGameUri r52 = new IKXDPKGameUri("kUriJoinTeamRes", 52, 107);
        kUriJoinTeamRes = r52;
        IKXDPKGameUri r53 = new IKXDPKGameUri("kUriLeaveTeamReq", 53, 108);
        kUriLeaveTeamReq = r53;
        IKXDPKGameUri r54 = new IKXDPKGameUri("kUriLeaveTeamRes", 54, 109);
        kUriLeaveTeamRes = r54;
        IKXDPKGameUri r55 = new IKXDPKGameUri("kUriTeamChangeNotify", 55, 110);
        kUriTeamChangeNotify = r55;
        IKXDPKGameUri r56 = new IKXDPKGameUri("kUriTeamHeartbeatReq", 56, 111);
        kUriTeamHeartbeatReq = r56;
        IKXDPKGameUri r57 = new IKXDPKGameUri("kUriTeamHeartbeatRes", 57, 112);
        kUriTeamHeartbeatRes = r57;
        IKXDPKGameUri r58 = new IKXDPKGameUri("kUriTeamMatchReq", 58, 113);
        kUriTeamMatchReq = r58;
        IKXDPKGameUri r59 = new IKXDPKGameUri("kUriTeamMatchRes", 59, 114);
        kUriTeamMatchRes = r59;
        IKXDPKGameUri r60 = new IKXDPKGameUri("kUriTeamMatchStartNotify", 60, 115);
        kUriTeamMatchStartNotify = r60;
        IKXDPKGameUri r61 = new IKXDPKGameUri("kUriTeamMatchNotify", 61, 116);
        kUriTeamMatchNotify = r61;
        IKXDPKGameUri r62 = new IKXDPKGameUri("kUriTeamMatchCancelReq", 62, 117);
        kUriTeamMatchCancelReq = r62;
        IKXDPKGameUri r63 = new IKXDPKGameUri("kUriTeamMatchCancelRes", 63, 118);
        kUriTeamMatchCancelRes = r63;
        IKXDPKGameUri r64 = new IKXDPKGameUri("kUriTeamMatchCancelNotify", 64, 119);
        kUriTeamMatchCancelNotify = r64;
        IKXDPKGameUri r65 = new IKXDPKGameUri("kUriTeamPlayAgainReq", 65, 120);
        kUriTeamPlayAgainReq = r65;
        IKXDPKGameUri r66 = new IKXDPKGameUri("kUriTeamPlayAgainRes", 66, 121);
        kUriTeamPlayAgainRes = r66;
        IKXDPKGameUri r67 = new IKXDPKGameUri("kUriTeamGetTeamInfoReq", 67, 122);
        kUriTeamGetTeamInfoReq = r67;
        IKXDPKGameUri r68 = new IKXDPKGameUri("kUriTeamGetTeamInfoRes", 68, 123);
        kUriTeamGetTeamInfoRes = r68;
        IKXDPKGameUri r69 = new IKXDPKGameUri("kUriTeamGetGameInfoReq", 69, 124);
        kUriTeamGetGameInfoReq = r69;
        IKXDPKGameUri r70 = new IKXDPKGameUri("kUriTeamGetGameInfoRes", 70, 125);
        kUriTeamGetGameInfoRes = r70;
        IKXDPKGameUri r71 = new IKXDPKGameUri("kUriTeamImInviteAcceptReq", 71, 126);
        kUriTeamImInviteAcceptReq = r71;
        IKXDPKGameUri r72 = new IKXDPKGameUri("kUriTeamImInviteAcceptRes", 72, 127);
        kUriTeamImInviteAcceptRes = r72;
        IKXDPKGameUri r73 = new IKXDPKGameUri("kUriTeamImInviteAcceptNotify", 73, TJ.FLAG_FORCESSE3);
        kUriTeamImInviteAcceptNotify = r73;
        IKXDPKGameUri r74 = new IKXDPKGameUri("kUriTeamChangeTemplateReq", 74, 129);
        kUriTeamChangeTemplateReq = r74;
        IKXDPKGameUri r75 = new IKXDPKGameUri("kUriTeamChangeTemplateRes", 75, 130);
        kUriTeamChangeTemplateRes = r75;
        IKXDPKGameUri r76 = new IKXDPKGameUri("kUriGameVersionLimitReq", 76, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        kUriGameVersionLimitReq = r76;
        IKXDPKGameUri r77 = new IKXDPKGameUri("kUriGameVersionLimitRes", 77, 201);
        kUriGameVersionLimitRes = r77;
        IKXDPKGameUri r78 = new IKXDPKGameUri("UNRECOGNIZED", 78, -1);
        UNRECOGNIZED = r78;
        $VALUES = new IKXDPKGameUri[]{r0, r1, r3, r4, r6, r8, r10, r12, r2, r14, r13, r15, r5, r7, r9, r11, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78};
        ADAPTER = ProtoAdapter.newEnumAdapter(IKXDPKGameUri.class);
    }

    private IKXDPKGameUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static IKXDPKGameUri fromValue(int r1) {
        if (r1 == 0) goto L166;
        if (r1 == 200) goto L164;
        if (r1 == 201) goto L162;
        switch(r1) {
            case 10: goto L160;
            case 11: goto L158;
            case 12: goto L156;
            case 13: goto L154;
            case 14: goto L152;
            case 15: goto L150;
            case 16: goto L148;
            case 17: goto L146;
            case 18: goto L144;
            case 19: goto L142;
            case 20: goto L140;
            case 21: goto L138;
            case 22: goto L136;
            case 23: goto L134;
            case 24: goto L132;
            case 25: goto L130;
            case 26: goto L128;
            case 27: goto L126;
            case 28: goto L124;
            case 29: goto L122;
            case 30: goto L120;
            case 31: goto L118;
            case 32: goto L116;
            case 33: goto L114;
            case 34: goto L112;
            case 35: goto L110;
            case 36: goto L108;
            case 37: goto L106;
            case 38: goto L104;
            case 39: goto L102;
            case 40: goto L100;
            case 41: goto L98;
            case 42: goto L96;
            case 43: goto L94;
            case 44: goto L92;
            case 45: goto L90;
            case 46: goto L88;
            case 47: goto L86;
            case 48: goto L84;
            case 49: goto L82;
            case 50: goto L80;
            case 51: goto L78;
            case 52: goto L76;
            case 53: goto L74;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 100: goto L72;
            case 101: goto L70;
            case 102: goto L68;
            case 103: goto L66;
            case 104: goto L64;
            case 105: goto L62;
            case 106: goto L60;
            case 107: goto L58;
            case 108: goto L56;
            case 109: goto L54;
            case 110: goto L52;
            case 111: goto L50;
            case 112: goto L48;
            case 113: goto L46;
            case 114: goto L44;
            case 115: goto L42;
            case 116: goto L40;
            case 117: goto L38;
            case 118: goto L36;
            case 119: goto L34;
            case 120: goto L32;
            case 121: goto L30;
            case 122: goto L28;
            case 123: goto L26;
            case 124: goto L24;
            case 125: goto L22;
            case 126: goto L20;
            case 127: goto L18;
            case 128: goto L16;
            case 129: goto L14;
            case 130: goto L12;
            default: goto L10;
        };
    L10:
        return UNRECOGNIZED;
    L12:
        return kUriTeamChangeTemplateRes;
    L14:
        return kUriTeamChangeTemplateReq;
    L16:
        return kUriTeamImInviteAcceptNotify;
    L18:
        return kUriTeamImInviteAcceptRes;
    L20:
        return kUriTeamImInviteAcceptReq;
    L22:
        return kUriTeamGetGameInfoRes;
    L24:
        return kUriTeamGetGameInfoReq;
    L26:
        return kUriTeamGetTeamInfoRes;
    L28:
        return kUriTeamGetTeamInfoReq;
    L30:
        return kUriTeamPlayAgainRes;
    L32:
        return kUriTeamPlayAgainReq;
    L34:
        return kUriTeamMatchCancelNotify;
    L36:
        return kUriTeamMatchCancelRes;
    L38:
        return kUriTeamMatchCancelReq;
    L40:
        return kUriTeamMatchNotify;
    L42:
        return kUriTeamMatchStartNotify;
    L44:
        return kUriTeamMatchRes;
    L46:
        return kUriTeamMatchReq;
    L48:
        return kUriTeamHeartbeatRes;
    L50:
        return kUriTeamHeartbeatReq;
    L52:
        return kUriTeamChangeNotify;
    L54:
        return kUriLeaveTeamRes;
    L56:
        return kUriLeaveTeamReq;
    L58:
        return kUriJoinTeamRes;
    L60:
        return kUriJoinTeamReq;
    L62:
        return kUriImCancelCreateTeamRes;
    L64:
        return kUriImCancelCreateTeamReq;
    L66:
        return kUriImInviteCreateTeamRes;
    L68:
        return kUriImInviteCreateTeamReq;
    L70:
        return kUriCreateTeamRes;
    L72:
        return kUriCreateTeamReq;
    L74:
        return kUriGameDownloadFinishRes;
    L76:
        return kUriGameDownloadFinishReq;
    L78:
        return kUriRejectMatchInviteRes;
    L80:
        return kUriRejectMatchInviteReq;
    L82:
        return kUriAcceptMatchInviteRes;
    L84:
        return kUriAcceptMatchInviteReq;
    L86:
        return kUriCancelMatchInviteNotify;
    L88:
        return kUriAcceptMatchInviteNotify;
    L90:
        return kUriMatchInviteNotify;
    L92:
        return kUriUser2V2TeammateLeaveNotify;
    L94:
        return kUriUser2V2MatchNotify;
    L96:
        return kUriSendAiImRes;
    L98:
        return kUriSendAiImReq;
    L100:
        return kUriIKXDPkGameIndepGameAcceptRes;
    L102:
        return kUriIKXDPkGameIndepGameAcceptReq;
    L104:
        return kUriIKXDPkGameUserMatchToIMRecentRecordRes;
    L106:
        return kUriIKXDPkGameUserMatchToIMRecentRecordReq;
    L108:
        return kUriIKXDPkGameUserMatchToIMHeartbeatRes;
    L110:
        return kUriIKXDPkGameUserMatchToIMHeartbeatReq;
    L112:
        return kUriIKXDPkGameUserMatchToIMNotify;
    L114:
        return kUriIKXDPkGameCancelUserMatchToIMRes;
    L116:
        return kUriIKXDPkGameCancelUserMatchToIMReq;
    L118:
        return kUriIKXDPkGameUserMatchToIMRes;
    L120:
        return kUriIKXDPkGameUserMatchToIMReq;
    L122:
        return kUriIKXDPKGameImPkCheckRes;
    L124:
        return kUriIKXDPKGameImPkCheckReq;
    L126:
        return kUriIKXDPKGameSinglePlayerGameRes;
    L128:
        return kUriIKXDPKGameSinglePlayerGameReq;
    L130:
        return kUriIKXDPkGameImPkCancelNotify;
    L132:
        return kUriIKXDPkGameImPkCancelRes;
    L134:
        return kUriIKXDPkGameImPkCancelReq;
    L136:
        return kUriIKXDPkGameImPkNotify;
    L138:
        return kUriIKXDPKGameImPkAcceptNotify;
    L140:
        return kUriIKXDPkGameImPkAcceptRes;
    L142:
        return kUriIKXDPkGameImPkAcceptReq;
    L144:
        return kUriIKXDPkGameImPkRes;
    L146:
        return kUriIKXDPkGameImPkReq;
    L148:
        return kUriIKXDPkGameUserMatchHeartbeatRes;
    L150:
        return kUriIKXDPkGameUserMatchHeartbeatReq;
    L152:
        return kUriIKXDPkGameUserMatchNotify;
    L154:
        return kUriIKXDPkGameCancelUserMatchRes;
    L156:
        return kUriIKXDPkGameCancelUserMatchReq;
    L158:
        return kUriIKXDPkGameUserMatchRes;
    L160:
        return kUriIKXDPkGameUserMatchReq;
    L162:
        return kUriGameVersionLimitRes;
    L164:
        return kUriGameVersionLimitReq;
    L166:
        return kUriIKXDPkGameNone;
    }

    public static IKXDPKGameUri valueOf(String r1) {
        return (IKXDPKGameUri) Enum.valueOf(IKXDPKGameUri.class, r1);
    }

    public static IKXDPKGameUri[] values() {
        return (IKXDPKGameUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
