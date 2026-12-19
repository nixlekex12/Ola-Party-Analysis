package net.ihago.money.api.usercard;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECardType extends Enum<ECardType> implements WireEnum {
    private static final /* synthetic */ ECardType[] $VALUES = null;
    public static final ProtoAdapter<ECardType> ADAPTER = null;
    public static final ECardType CARD_TYPE_ANCHOR_LEVEL = null;
    public static final ECardType CARD_TYPE_CUSTOM_MEDAL = null;
    public static final ECardType CARD_TYPE_FAMILY_MEDAL = null;
    public static final ECardType CARD_TYPE_FAMILY_MEMBER = null;
    public static final ECardType CARD_TYPE_NOBLE = null;
    public static final ECardType CARD_TYPE_NT_USER_LEVEL = null;
    public static final ECardType CARD_TYPE_OPERATOR_MEDAL = null;
    public static final ECardType CARD_TYPE_OTHER = null;
    public static final ECardType CARD_TYPE_PAY_LEVEL = null;
    public static final ECardType CARD_TYPE_RECHARGE_AGENCY = null;
    public static final ECardType CARD_TYPE_USER_GROWTH = null;
    public static final ECardType CARD_TYPE_VIP = null;
    public static final ECardType CARD_TYPE_VIP_SHADING = null;
    public static final ECardType UNRECOGNIZED = null;
    private final int value;

    static {
        ECardType r0 = new ECardType("CARD_TYPE_OTHER", 0, 0);
        CARD_TYPE_OTHER = r0;
        ECardType r1 = new ECardType("CARD_TYPE_PAY_LEVEL", 1, 1);
        CARD_TYPE_PAY_LEVEL = r1;
        ECardType r3 = new ECardType("CARD_TYPE_FAMILY_MEDAL", 2, 2);
        CARD_TYPE_FAMILY_MEDAL = r3;
        ECardType r5 = new ECardType("CARD_TYPE_RECHARGE_AGENCY", 3, 3);
        CARD_TYPE_RECHARGE_AGENCY = r5;
        ECardType r7 = new ECardType("CARD_TYPE_VIP", 4, 4);
        CARD_TYPE_VIP = r7;
        ECardType r9 = new ECardType("CARD_TYPE_USER_GROWTH", 5, 5);
        CARD_TYPE_USER_GROWTH = r9;
        ECardType r11 = new ECardType("CARD_TYPE_NOBLE", 6, 6);
        CARD_TYPE_NOBLE = r11;
        ECardType r13 = new ECardType("CARD_TYPE_FAMILY_MEMBER", 7, 7);
        CARD_TYPE_FAMILY_MEMBER = r13;
        ECardType r15 = new ECardType("CARD_TYPE_ANCHOR_LEVEL", 8, 8);
        CARD_TYPE_ANCHOR_LEVEL = r15;
        ECardType r14 = new ECardType("CARD_TYPE_OPERATOR_MEDAL", 9, 9);
        CARD_TYPE_OPERATOR_MEDAL = r14;
        ECardType r12 = new ECardType("CARD_TYPE_NT_USER_LEVEL", 10, 10);
        CARD_TYPE_NT_USER_LEVEL = r12;
        ECardType r10 = new ECardType("CARD_TYPE_VIP_SHADING", 11, 11);
        CARD_TYPE_VIP_SHADING = r10;
        ECardType r8 = new ECardType("CARD_TYPE_CUSTOM_MEDAL", 12, 12);
        CARD_TYPE_CUSTOM_MEDAL = r8;
        ECardType r6 = new ECardType("UNRECOGNIZED", 13, -1);
        UNRECOGNIZED = r6;
        $VALUES = new ECardType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECardType.class);
    }

    private ECardType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECardType fromValue(int r0) {
        switch(r0) {
            case 0: goto L30;
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L12;
            case 10: goto L10;
            case 11: goto L8;
            case 12: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return CARD_TYPE_CUSTOM_MEDAL;
    L8:
        return CARD_TYPE_VIP_SHADING;
    L10:
        return CARD_TYPE_NT_USER_LEVEL;
    L12:
        return CARD_TYPE_OPERATOR_MEDAL;
    L14:
        return CARD_TYPE_ANCHOR_LEVEL;
    L16:
        return CARD_TYPE_FAMILY_MEMBER;
    L18:
        return CARD_TYPE_NOBLE;
    L20:
        return CARD_TYPE_USER_GROWTH;
    L22:
        return CARD_TYPE_VIP;
    L24:
        return CARD_TYPE_RECHARGE_AGENCY;
    L26:
        return CARD_TYPE_FAMILY_MEDAL;
    L28:
        return CARD_TYPE_PAY_LEVEL;
    L30:
        return CARD_TYPE_OTHER;
    }

    public static ECardType valueOf(String r1) {
        return (ECardType) Enum.valueOf(ECardType.class, r1);
    }

    public static ECardType[] values() {
        return (ECardType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
