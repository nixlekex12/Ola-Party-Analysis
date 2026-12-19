package net.ihago.base.srv.strategy;

import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EDiscoverType extends Enum<EDiscoverType> implements WireEnum {
    private static final /* synthetic */ EDiscoverType[] $VALUES = null;
    public static final ProtoAdapter<EDiscoverType> ADAPTER = null;
    public static final EDiscoverType DiscoverALL = null;
    public static final EDiscoverType DiscoverAddr = null;
    public static final EDiscoverType DiscoverBBSBeauty = null;
    public static final EDiscoverType DiscoverBBSCore = null;
    public static final EDiscoverType DiscoverBBSQualityCreator = null;
    public static final EDiscoverType DiscoverBBSRookie = null;
    public static final EDiscoverType DiscoverBothFollow = null;
    public static final EDiscoverType DiscoverChannelGame = null;
    public static final EDiscoverType DiscoverChannelLiveQuality = null;
    public static final EDiscoverType DiscoverChannelPartyQuality = null;
    public static final EDiscoverType DiscoverChannelUser = null;
    public static final EDiscoverType DiscoverFB = null;
    public static final EDiscoverType DiscoverFBAddrBifollow = null;
    public static final EDiscoverType DiscoverFans = null;
    public static final EDiscoverType DiscoverFirstRelation = null;
    public static final EDiscoverType DiscoverFollowedFollow = null;
    public static final EDiscoverType DiscoverGameMaster = null;
    public static final EDiscoverType DiscoverGameMedal = null;
    public static final EDiscoverType DiscoverGangUp = null;
    public static final EDiscoverType DiscoverGroups0 = null;
    public static final EDiscoverType DiscoverGroups1 = null;
    public static final EDiscoverType DiscoverGroups2 = null;
    public static final EDiscoverType DiscoverInAddr = null;
    public static final EDiscoverType DiscoverLiveParty = null;
    public static final EDiscoverType DiscoverLocalUser = null;
    public static final EDiscoverType DiscoverMakeFriends = null;
    public static final EDiscoverType DiscoverNearby = null;
    public static final EDiscoverType DiscoverNone = null;
    public static final EDiscoverType DiscoverOnMic = null;
    public static final EDiscoverType DiscoverRecommend = null;
    public static final EDiscoverType DiscoverSelfieTag = null;
    public static final EDiscoverType DiscoverSuboptimumSelfie = null;
    public static final EDiscoverType DiscoverTopFans = null;
    public static final EDiscoverType UNRECOGNIZED = null;
    private final int value;

    static {
        EDiscoverType r0 = new EDiscoverType("DiscoverNone", 0, 0);
        DiscoverNone = r0;
        EDiscoverType r1 = new EDiscoverType("DiscoverAddr", 1, 1);
        DiscoverAddr = r1;
        EDiscoverType r3 = new EDiscoverType("DiscoverInAddr", 2, 2);
        DiscoverInAddr = r3;
        EDiscoverType r5 = new EDiscoverType("DiscoverFB", 3, 3);
        DiscoverFB = r5;
        EDiscoverType r7 = new EDiscoverType("DiscoverFans", 4, 4);
        DiscoverFans = r7;
        EDiscoverType r9 = new EDiscoverType("DiscoverBothFollow", 5, 5);
        DiscoverBothFollow = r9;
        EDiscoverType r11 = new EDiscoverType("DiscoverFollowedFollow", 6, 6);
        DiscoverFollowedFollow = r11;
        EDiscoverType r13 = new EDiscoverType("DiscoverFBAddrBifollow", 7, 7);
        DiscoverFBAddrBifollow = r13;
        EDiscoverType r15 = new EDiscoverType("DiscoverBBSRookie", 8, 8);
        DiscoverBBSRookie = r15;
        EDiscoverType r14 = new EDiscoverType("DiscoverBBSBeauty", 9, 9);
        DiscoverBBSBeauty = r14;
        EDiscoverType r12 = new EDiscoverType("DiscoverNearby", 10, 10);
        DiscoverNearby = r12;
        EDiscoverType r10 = new EDiscoverType("DiscoverBBSQualityCreator", 11, 11);
        DiscoverBBSQualityCreator = r10;
        EDiscoverType r8 = new EDiscoverType("DiscoverBBSCore", 12, 12);
        DiscoverBBSCore = r8;
        EDiscoverType r6 = new EDiscoverType("DiscoverChannelGame", 13, 13);
        DiscoverChannelGame = r6;
        EDiscoverType r4 = new EDiscoverType("DiscoverChannelPartyQuality", 14, 14);
        DiscoverChannelPartyQuality = r4;
        EDiscoverType r2 = new EDiscoverType("DiscoverChannelLiveQuality", 15, 15);
        DiscoverChannelLiveQuality = r2;
        EDiscoverType r16 = new EDiscoverType("DiscoverGameMedal", 16, 16);
        DiscoverGameMedal = r16;
        EDiscoverType r17 = new EDiscoverType("DiscoverGameMaster", 17, 17);
        DiscoverGameMaster = r17;
        EDiscoverType r18 = new EDiscoverType("DiscoverTopFans", 18, 18);
        DiscoverTopFans = r18;
        EDiscoverType r19 = new EDiscoverType("DiscoverOnMic", 19, 20);
        DiscoverOnMic = r19;
        EDiscoverType r20 = new EDiscoverType("DiscoverLiveParty", 20, 21);
        DiscoverLiveParty = r20;
        EDiscoverType r21 = new EDiscoverType("DiscoverSelfieTag", 21, 22);
        DiscoverSelfieTag = r21;
        EDiscoverType r22 = new EDiscoverType("DiscoverGroups0", 22, 30);
        DiscoverGroups0 = r22;
        EDiscoverType r23 = new EDiscoverType("DiscoverGroups1", 23, 31);
        DiscoverGroups1 = r23;
        EDiscoverType r24 = new EDiscoverType("DiscoverGroups2", 24, 32);
        DiscoverGroups2 = r24;
        EDiscoverType r25 = new EDiscoverType("DiscoverMakeFriends", 25, 41);
        DiscoverMakeFriends = r25;
        EDiscoverType r26 = new EDiscoverType("DiscoverGangUp", 26, 42);
        DiscoverGangUp = r26;
        EDiscoverType r27 = new EDiscoverType("DiscoverSuboptimumSelfie", 27, 44);
        DiscoverSuboptimumSelfie = r27;
        EDiscoverType r28 = new EDiscoverType("DiscoverFirstRelation", 28, 98);
        DiscoverFirstRelation = r28;
        EDiscoverType r29 = new EDiscoverType("DiscoverChannelUser", 29, 99);
        DiscoverChannelUser = r29;
        EDiscoverType r30 = new EDiscoverType("DiscoverALL", 30, 100);
        DiscoverALL = r30;
        EDiscoverType r31 = new EDiscoverType("DiscoverLocalUser", 31, 101);
        DiscoverLocalUser = r31;
        EDiscoverType r32 = new EDiscoverType("DiscoverRecommend", 32, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        DiscoverRecommend = r32;
        EDiscoverType r33 = new EDiscoverType("UNRECOGNIZED", 33, -1);
        UNRECOGNIZED = r33;
        $VALUES = new EDiscoverType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33};
        ADAPTER = ProtoAdapter.newEnumAdapter(EDiscoverType.class);
    }

    private EDiscoverType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EDiscoverType fromValue(int r1) {
        if (r1 == 41) goto L79;
        if (r1 == 42) goto L77;
        if (r1 == 44) goto L75;
        switch(r1) {
            case 0: goto L73;
            case 1: goto L71;
            case 2: goto L69;
            case 3: goto L67;
            case 4: goto L65;
            case 5: goto L63;
            case 6: goto L61;
            case 7: goto L59;
            case 8: goto L57;
            case 9: goto L55;
            case 10: goto L53;
            case 11: goto L51;
            case 12: goto L49;
            case 13: goto L47;
            case 14: goto L45;
            case 15: goto L43;
            case 16: goto L41;
            case 17: goto L39;
            case 18: goto L37;
            default: goto L9;
        };
    L9:
        switch(r1) {
            case 20: goto L35;
            case 21: goto L33;
            case 22: goto L31;
            default: goto L10;
        };
    L10:
        switch(r1) {
            case 30: goto L29;
            case 31: goto L27;
            case 32: goto L25;
            default: goto L11;
        };
    L11:
        switch(r1) {
            case 98: goto L23;
            case 99: goto L21;
            case 100: goto L19;
            case 101: goto L17;
            case 102: goto L15;
            default: goto L13;
        };
    L13:
        return UNRECOGNIZED;
    L15:
        return DiscoverRecommend;
    L17:
        return DiscoverLocalUser;
    L19:
        return DiscoverALL;
    L21:
        return DiscoverChannelUser;
    L23:
        return DiscoverFirstRelation;
    L25:
        return DiscoverGroups2;
    L27:
        return DiscoverGroups1;
    L29:
        return DiscoverGroups0;
    L31:
        return DiscoverSelfieTag;
    L33:
        return DiscoverLiveParty;
    L35:
        return DiscoverOnMic;
    L37:
        return DiscoverTopFans;
    L39:
        return DiscoverGameMaster;
    L41:
        return DiscoverGameMedal;
    L43:
        return DiscoverChannelLiveQuality;
    L45:
        return DiscoverChannelPartyQuality;
    L47:
        return DiscoverChannelGame;
    L49:
        return DiscoverBBSCore;
    L51:
        return DiscoverBBSQualityCreator;
    L53:
        return DiscoverNearby;
    L55:
        return DiscoverBBSBeauty;
    L57:
        return DiscoverBBSRookie;
    L59:
        return DiscoverFBAddrBifollow;
    L61:
        return DiscoverFollowedFollow;
    L63:
        return DiscoverBothFollow;
    L65:
        return DiscoverFans;
    L67:
        return DiscoverFB;
    L69:
        return DiscoverInAddr;
    L71:
        return DiscoverAddr;
    L73:
        return DiscoverNone;
    L75:
        return DiscoverSuboptimumSelfie;
    L77:
        return DiscoverGangUp;
    L79:
        return DiscoverMakeFriends;
    }

    public static EDiscoverType valueOf(String r1) {
        return (EDiscoverType) Enum.valueOf(EDiscoverType.class, r1);
    }

    public static EDiscoverType[] values() {
        return (EDiscoverType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
