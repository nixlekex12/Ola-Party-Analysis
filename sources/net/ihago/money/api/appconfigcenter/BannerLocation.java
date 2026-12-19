package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BannerLocation extends Enum<BannerLocation> implements WireEnum {
    private static final /* synthetic */ BannerLocation[] $VALUES = null;
    public static final ProtoAdapter<BannerLocation> ADAPTER = null;
    public static final BannerLocation BoCaibanner = null;
    public static final BannerLocation ChannelWidget = null;
    public static final BannerLocation FamilyActivity = null;
    public static final BannerLocation FamilyBanner = null;
    public static final BannerLocation FamilyChattingWindow = null;
    public static final BannerLocation GiftPanelBanner = null;
    public static final BannerLocation GiftPannelRight = null;
    public static final BannerLocation Invalid = null;
    public static final BannerLocation NotEnoughWindow = null;
    public static final BannerLocation OutsideWallet = null;
    public static final BannerLocation PrivilegeCenter = null;
    public static final BannerLocation PrivilegeCenterBubble = null;
    public static final BannerLocation RechargePointWidget = null;
    public static final BannerLocation RechargeSVIPBanner = null;
    public static final BannerLocation RoomDynamicBanner = null;
    public static final BannerLocation RoomGift = null;
    public static final BannerLocation RoomPluginCenter = null;
    public static final BannerLocation RoomRightBottom = null;
    public static final BannerLocation RoomToolBar = null;
    public static final BannerLocation ShowTopLeft = null;
    public static final BannerLocation SpinachList = null;
    public static final BannerLocation TextCenter = null;
    public static final BannerLocation UNRECOGNIZED = null;
    public static final BannerLocation Wallet = null;
    private final int value;

    static {
        BannerLocation r0 = new BannerLocation("Invalid", 0, 0);
        Invalid = r0;
        BannerLocation r1 = new BannerLocation("RoomGift", 1, 1);
        RoomGift = r1;
        BannerLocation r3 = new BannerLocation("Wallet", 2, 2);
        Wallet = r3;
        BannerLocation r5 = new BannerLocation("RoomRightBottom", 3, 3);
        RoomRightBottom = r5;
        BannerLocation r7 = new BannerLocation("GiftPannelRight", 4, 4);
        GiftPannelRight = r7;
        BannerLocation r9 = new BannerLocation("RoomToolBar", 5, 5);
        RoomToolBar = r9;
        BannerLocation r11 = new BannerLocation("NotEnoughWindow", 6, 6);
        NotEnoughWindow = r11;
        BannerLocation r13 = new BannerLocation("PrivilegeCenter", 7, 7);
        PrivilegeCenter = r13;
        BannerLocation r15 = new BannerLocation("TextCenter", 8, 8);
        TextCenter = r15;
        BannerLocation r14 = new BannerLocation("SpinachList", 9, 9);
        SpinachList = r14;
        BannerLocation r12 = new BannerLocation("RoomDynamicBanner", 10, 10);
        RoomDynamicBanner = r12;
        BannerLocation r10 = new BannerLocation("FamilyBanner", 11, 11);
        FamilyBanner = r10;
        BannerLocation r8 = new BannerLocation("RechargeSVIPBanner", 12, 12);
        RechargeSVIPBanner = r8;
        BannerLocation r6 = new BannerLocation("ShowTopLeft", 13, 13);
        ShowTopLeft = r6;
        BannerLocation r4 = new BannerLocation("OutsideWallet", 14, 14);
        OutsideWallet = r4;
        BannerLocation r2 = new BannerLocation("FamilyActivity", 15, 15);
        FamilyActivity = r2;
        BannerLocation r16 = new BannerLocation("FamilyChattingWindow", 16, 16);
        FamilyChattingWindow = r16;
        BannerLocation r17 = new BannerLocation("ChannelWidget", 17, 17);
        ChannelWidget = r17;
        BannerLocation r18 = new BannerLocation("RechargePointWidget", 18, 18);
        RechargePointWidget = r18;
        BannerLocation r19 = new BannerLocation("PrivilegeCenterBubble", 19, 19);
        PrivilegeCenterBubble = r19;
        BannerLocation r20 = new BannerLocation("GiftPanelBanner", 20, 20);
        GiftPanelBanner = r20;
        BannerLocation r21 = new BannerLocation("BoCaibanner", 21, 32);
        BoCaibanner = r21;
        BannerLocation r22 = new BannerLocation("RoomPluginCenter", 22, 34);
        RoomPluginCenter = r22;
        BannerLocation r23 = new BannerLocation("UNRECOGNIZED", 23, -1);
        UNRECOGNIZED = r23;
        $VALUES = new BannerLocation[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23};
        ADAPTER = ProtoAdapter.newEnumAdapter(BannerLocation.class);
    }

    private BannerLocation(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BannerLocation fromValue(int r1) {
        if (r1 == 32) goto L54;
        if (r1 == 34) goto L52;
        switch(r1) {
            case 0: goto L50;
            case 1: goto L48;
            case 2: goto L46;
            case 3: goto L44;
            case 4: goto L42;
            case 5: goto L40;
            case 6: goto L38;
            case 7: goto L36;
            case 8: goto L34;
            case 9: goto L32;
            case 10: goto L30;
            case 11: goto L28;
            case 12: goto L26;
            case 13: goto L24;
            case 14: goto L22;
            case 15: goto L20;
            case 16: goto L18;
            case 17: goto L16;
            case 18: goto L14;
            case 19: goto L12;
            case 20: goto L10;
            default: goto L8;
        };
    L8:
        return UNRECOGNIZED;
    L10:
        return GiftPanelBanner;
    L12:
        return PrivilegeCenterBubble;
    L14:
        return RechargePointWidget;
    L16:
        return ChannelWidget;
    L18:
        return FamilyChattingWindow;
    L20:
        return FamilyActivity;
    L22:
        return OutsideWallet;
    L24:
        return ShowTopLeft;
    L26:
        return RechargeSVIPBanner;
    L28:
        return FamilyBanner;
    L30:
        return RoomDynamicBanner;
    L32:
        return SpinachList;
    L34:
        return TextCenter;
    L36:
        return PrivilegeCenter;
    L38:
        return NotEnoughWindow;
    L40:
        return RoomToolBar;
    L42:
        return GiftPannelRight;
    L44:
        return RoomRightBottom;
    L46:
        return Wallet;
    L48:
        return RoomGift;
    L50:
        return Invalid;
    L52:
        return RoomPluginCenter;
    L54:
        return BoCaibanner;
    }

    public static BannerLocation valueOf(String r1) {
        return (BannerLocation) Enum.valueOf(BannerLocation.class, r1);
    }

    public static BannerLocation[] values() {
        return (BannerLocation[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
