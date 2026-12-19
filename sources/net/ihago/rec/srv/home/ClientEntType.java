package net.ihago.rec.srv.home;

import com.applovin.mediation.MaxErrorCodes;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ClientEntType extends Enum<ClientEntType> implements WireEnum {
    private static final /* synthetic */ ClientEntType[] $VALUES = null;
    public static final ProtoAdapter<ClientEntType> ADAPTER = null;
    public static final ClientEntType ClientChannelEntEChat = null;
    public static final ClientEntType ClientChannelEntEGame = null;
    public static final ClientEntType ClientChannelEntEKTV = null;
    public static final ClientEntType ClientChannelEntEMultiVideo = null;
    public static final ClientEntType ClientChannelEntEPickMe = null;
    public static final ClientEntType ClientChannelEntERadio = null;
    public static final ClientEntType ClientClassifyEntTypeCategories = null;
    public static final ClientEntType ClientClassifyEntTypeGameRank = null;
    public static final ClientEntType ClientClassifyEntTypeGoldCoin = null;
    public static final ClientEntType ClientClassifyEntTypeMultiVideo = null;
    public static final ClientEntType ClientClassifyEntTypePartyGames = null;
    public static final ClientEntType ClientEntTypeAct = null;
    public static final ClientEntType ClientEntTypeBBS = null;
    public static final ClientEntType ClientEntTypeChannel = null;
    public static final ClientEntType ClientEntTypeDiscoverPeople = null;
    public static final ClientEntType ClientEntTypeNone = null;
    public static final ClientEntType ClientEntTypePlayWithFriend = null;
    public static final ClientEntType ClientEntTypeWeMeet = null;
    public static final ClientEntType ClientTopPullDown = null;
    public static final ClientEntType UNRECOGNIZED = null;
    private final int value;

    static {
        ClientEntType r0 = new ClientEntType("ClientEntTypeNone", 0, 0);
        ClientEntTypeNone = r0;
        ClientEntType r1 = new ClientEntType("ClientEntTypeDiscoverPeople", 1, 1);
        ClientEntTypeDiscoverPeople = r1;
        ClientEntType r3 = new ClientEntType("ClientEntTypeWeMeet", 2, 2);
        ClientEntTypeWeMeet = r3;
        ClientEntType r5 = new ClientEntType("ClientEntTypePlayWithFriend", 3, 3);
        ClientEntTypePlayWithFriend = r5;
        ClientEntType r7 = new ClientEntType("ClientEntTypeChannel", 4, 4);
        ClientEntTypeChannel = r7;
        ClientEntType r9 = new ClientEntType("ClientEntTypeBBS", 5, 5);
        ClientEntTypeBBS = r9;
        ClientEntType r11 = new ClientEntType("ClientEntTypeAct", 6, 6);
        ClientEntTypeAct = r11;
        ClientEntType r13 = new ClientEntType("ClientClassifyEntTypeCategories", 7, 100);
        ClientClassifyEntTypeCategories = r13;
        ClientEntType r12 = new ClientEntType("ClientClassifyEntTypeGoldCoin", 8, 101);
        ClientClassifyEntTypeGoldCoin = r12;
        ClientEntType r10 = new ClientEntType("ClientClassifyEntTypeGameRank", 9, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        ClientClassifyEntTypeGameRank = r10;
        ClientEntType r8 = new ClientEntType("ClientClassifyEntTypePartyGames", 10, 103);
        ClientClassifyEntTypePartyGames = r8;
        ClientEntType r6 = new ClientEntType("ClientClassifyEntTypeMultiVideo", 11, LocationRequest.PRIORITY_LOW_POWER);
        ClientClassifyEntTypeMultiVideo = r6;
        ClientEntType r4 = new ClientEntType("ClientChannelEntEGame", 12, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        ClientChannelEntEGame = r4;
        ClientEntType r2 = new ClientEntType("ClientChannelEntEKTV", 13, 201);
        ClientChannelEntEKTV = r2;
        ClientEntType r14 = new ClientEntType("ClientChannelEntEMultiVideo", 14, 202);
        ClientChannelEntEMultiVideo = r14;
        ClientEntType r15 = new ClientEntType("ClientChannelEntEPickMe", 15, 203);
        ClientChannelEntEPickMe = r15;
        ClientEntType r16 = new ClientEntType("ClientChannelEntEChat", 16, MaxErrorCodes.NO_FILL);
        ClientChannelEntEChat = r16;
        ClientEntType r17 = new ClientEntType("ClientChannelEntERadio", 17, 205);
        ClientChannelEntERadio = r17;
        ClientEntType r18 = new ClientEntType("ClientTopPullDown", 18, 250);
        ClientTopPullDown = r18;
        ClientEntType r19 = new ClientEntType("UNRECOGNIZED", 19, -1);
        UNRECOGNIZED = r19;
        $VALUES = new ClientEntType[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19};
        ADAPTER = ProtoAdapter.newEnumAdapter(ClientEntType.class);
    }

    private ClientEntType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ClientEntType fromValue(int r1) {
        if (r1 == 250) goto L46;
        switch(r1) {
            case 0: goto L44;
            case 1: goto L42;
            case 2: goto L40;
            case 3: goto L38;
            case 4: goto L36;
            case 5: goto L34;
            case 6: goto L32;
            default: goto L5;
        };
    L5:
        switch(r1) {
            case 100: goto L30;
            case 101: goto L28;
            case 102: goto L26;
            case 103: goto L24;
            case 104: goto L22;
            default: goto L6;
        };
    L6:
        switch(r1) {
            case 200: goto L20;
            case 201: goto L18;
            case 202: goto L16;
            case 203: goto L14;
            case 204: goto L12;
            case 205: goto L10;
            default: goto L8;
        };
    L8:
        return UNRECOGNIZED;
    L10:
        return ClientChannelEntERadio;
    L12:
        return ClientChannelEntEChat;
    L14:
        return ClientChannelEntEPickMe;
    L16:
        return ClientChannelEntEMultiVideo;
    L18:
        return ClientChannelEntEKTV;
    L20:
        return ClientChannelEntEGame;
    L22:
        return ClientClassifyEntTypeMultiVideo;
    L24:
        return ClientClassifyEntTypePartyGames;
    L26:
        return ClientClassifyEntTypeGameRank;
    L28:
        return ClientClassifyEntTypeGoldCoin;
    L30:
        return ClientClassifyEntTypeCategories;
    L32:
        return ClientEntTypeAct;
    L34:
        return ClientEntTypeBBS;
    L36:
        return ClientEntTypeChannel;
    L38:
        return ClientEntTypePlayWithFriend;
    L40:
        return ClientEntTypeWeMeet;
    L42:
        return ClientEntTypeDiscoverPeople;
    L44:
        return ClientEntTypeNone;
    L46:
        return ClientTopPullDown;
    }

    public static ClientEntType valueOf(String r1) {
        return (ClientEntType) Enum.valueOf(ClientEntType.class, r1);
    }

    public static ClientEntType[] values() {
        return (ClientEntType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
