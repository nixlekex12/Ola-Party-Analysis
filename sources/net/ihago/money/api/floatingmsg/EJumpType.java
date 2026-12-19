package net.ihago.money.api.floatingmsg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EJumpType extends Enum<EJumpType> implements WireEnum {
    private static final /* synthetic */ EJumpType[] $VALUES = null;
    public static final ProtoAdapter<EJumpType> ADAPTER = null;
    public static final EJumpType EJumpTypeCpSendGift = null;
    public static final EJumpType EJumpTypeFullH5 = null;
    public static final EJumpType EJumpTypeGiftPanel = null;
    public static final EJumpType EJumpTypeNewWinH5 = null;
    public static final EJumpType EJumpTypeRechargeWin = null;
    public static final EJumpType EJumpTypeSendGift = null;
    public static final EJumpType EJumpType_EJumpTypeUrl = null;
    public static final EJumpType UNRECOGNIZED = null;
    private final int value;

    static {
        EJumpType r0 = new EJumpType("EJumpTypeNewWinH5", 0, 0);
        EJumpTypeNewWinH5 = r0;
        EJumpType r1 = new EJumpType("EJumpTypeFullH5", 1, 1);
        EJumpTypeFullH5 = r1;
        EJumpType r3 = new EJumpType("EJumpTypeGiftPanel", 2, 2);
        EJumpTypeGiftPanel = r3;
        EJumpType r5 = new EJumpType("EJumpTypeRechargeWin", 3, 3);
        EJumpTypeRechargeWin = r5;
        EJumpType r7 = new EJumpType("EJumpTypeSendGift", 4, 4);
        EJumpTypeSendGift = r7;
        EJumpType r9 = new EJumpType("EJumpTypeCpSendGift", 5, 5);
        EJumpTypeCpSendGift = r9;
        EJumpType r11 = new EJumpType("EJumpType_EJumpTypeUrl", 6, 6);
        EJumpType_EJumpTypeUrl = r11;
        EJumpType r13 = new EJumpType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new EJumpType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(EJumpType.class);
    }

    private EJumpType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EJumpType fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return EJumpType_EJumpTypeUrl;
    L8:
        return EJumpTypeCpSendGift;
    L10:
        return EJumpTypeSendGift;
    L12:
        return EJumpTypeRechargeWin;
    L14:
        return EJumpTypeGiftPanel;
    L16:
        return EJumpTypeFullH5;
    L18:
        return EJumpTypeNewWinH5;
    }

    public static EJumpType valueOf(String r1) {
        return (EJumpType) Enum.valueOf(EJumpType.class, r1);
    }

    public static EJumpType[] values() {
        return (EJumpType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
