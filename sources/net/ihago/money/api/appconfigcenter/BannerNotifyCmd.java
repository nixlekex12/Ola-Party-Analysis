package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BannerNotifyCmd extends Enum<BannerNotifyCmd> implements WireEnum {
    private static final /* synthetic */ BannerNotifyCmd[] $VALUES = null;
    public static final ProtoAdapter<BannerNotifyCmd> ADAPTER = null;
    public static final BannerNotifyCmd CmdAddActType = null;
    public static final BannerNotifyCmd CmdCloseActId = null;
    public static final BannerNotifyCmd CmdCloseActType = null;
    public static final BannerNotifyCmd CmdCloseBanner = null;
    public static final BannerNotifyCmd CmdNone = null;
    public static final BannerNotifyCmd CmdOpen = null;
    public static final BannerNotifyCmd CmdRefresh = null;
    public static final BannerNotifyCmd CmdRefreshNew = null;
    public static final BannerNotifyCmd UNRECOGNIZED = null;
    private final int value;

    static {
        BannerNotifyCmd r0 = new BannerNotifyCmd("CmdNone", 0, 0);
        CmdNone = r0;
        BannerNotifyCmd r1 = new BannerNotifyCmd("CmdOpen", 1, 1);
        CmdOpen = r1;
        BannerNotifyCmd r3 = new BannerNotifyCmd("CmdCloseBanner", 2, 2);
        CmdCloseBanner = r3;
        BannerNotifyCmd r5 = new BannerNotifyCmd("CmdCloseActType", 3, 3);
        CmdCloseActType = r5;
        BannerNotifyCmd r7 = new BannerNotifyCmd("CmdCloseActId", 4, 4);
        CmdCloseActId = r7;
        BannerNotifyCmd r9 = new BannerNotifyCmd("CmdRefresh", 5, 5);
        CmdRefresh = r9;
        BannerNotifyCmd r11 = new BannerNotifyCmd("CmdRefreshNew", 6, 6);
        CmdRefreshNew = r11;
        BannerNotifyCmd r13 = new BannerNotifyCmd("CmdAddActType", 7, 7);
        CmdAddActType = r13;
        BannerNotifyCmd r15 = new BannerNotifyCmd("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new BannerNotifyCmd[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(BannerNotifyCmd.class);
    }

    private BannerNotifyCmd(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BannerNotifyCmd fromValue(int r0) {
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
        return CmdAddActType;
    L8:
        return CmdRefreshNew;
    L10:
        return CmdRefresh;
    L12:
        return CmdCloseActId;
    L14:
        return CmdCloseActType;
    L16:
        return CmdCloseBanner;
    L18:
        return CmdOpen;
    L20:
        return CmdNone;
    }

    public static BannerNotifyCmd valueOf(String r1) {
        return (BannerNotifyCmd) Enum.valueOf(BannerNotifyCmd.class, r1);
    }

    public static BannerNotifyCmd[] values() {
        return (BannerNotifyCmd[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
