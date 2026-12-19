package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Gift2DType extends Enum<Gift2DType> implements WireEnum {
    private static final /* synthetic */ Gift2DType[] $VALUES = null;
    public static final ProtoAdapter<Gift2DType> ADAPTER = null;
    public static final Gift2DType Gift2DTypeAmbience = null;
    public static final Gift2DType Gift2DTypeBlindBox = null;
    public static final Gift2DType Gift2DTypeCP = null;
    public static final Gift2DType Gift2DTypeChangeFace = null;
    public static final Gift2DType Gift2DTypeChatPK = null;
    public static final Gift2DType Gift2DTypeDIY = null;
    public static final Gift2DType Gift2DTypeFamily = null;
    public static final Gift2DType Gift2DTypeFansClub = null;
    public static final Gift2DType Gift2DTypeFlyVoice = null;
    public static final Gift2DType Gift2DTypeFree = null;
    public static final Gift2DType Gift2DTypeGiftBox = null;
    public static final Gift2DType Gift2DTypeGreetingCard = null;
    public static final Gift2DType Gift2DTypeKTV = null;
    public static final Gift2DType Gift2DTypeLucky = null;
    public static final Gift2DType Gift2DTypeNone = null;
    public static final Gift2DType Gift2DTypeObtainableGoldCoin = null;
    public static final Gift2DType Gift2DTypePay = null;
    public static final Gift2DType Gift2DTypeShowPK = null;
    public static final Gift2DType Gift2DTypeThirdGameProps = null;
    public static final Gift2DType Gift2DTypeWhiteList = null;
    public static final Gift2DType UNRECOGNIZED = null;
    private final int value;

    static {
        Gift2DType r0 = new Gift2DType("Gift2DTypeNone", 0, 0);
        Gift2DTypeNone = r0;
        Gift2DType r1 = new Gift2DType("Gift2DTypePay", 1, 2);
        Gift2DTypePay = r1;
        Gift2DType r3 = new Gift2DType("Gift2DTypeFree", 2, 10);
        Gift2DTypeFree = r3;
        Gift2DType r6 = new Gift2DType("Gift2DTypeFamily", 3, 11);
        Gift2DTypeFamily = r6;
        Gift2DType r8 = new Gift2DType("Gift2DTypeGreetingCard", 4, 13);
        Gift2DTypeGreetingCard = r8;
        Gift2DType r11 = new Gift2DType("Gift2DTypeObtainableGoldCoin", 5, 14);
        Gift2DTypeObtainableGoldCoin = r11;
        Gift2DType r14 = new Gift2DType("Gift2DTypeGiftBox", 6, 15);
        Gift2DTypeGiftBox = r14;
        Gift2DType r15 = new Gift2DType("Gift2DTypeLucky", 7, 16);
        Gift2DTypeLucky = r15;
        Gift2DType r9 = new Gift2DType("Gift2DTypeKTV", 8, 17);
        Gift2DTypeKTV = r9;
        Gift2DType r4 = new Gift2DType("Gift2DTypeChatPK", 9, 20);
        Gift2DTypeChatPK = r4;
        Gift2DType r2 = new Gift2DType("Gift2DTypeShowPK", 10, 21);
        Gift2DTypeShowPK = r2;
        Gift2DType r5 = new Gift2DType("Gift2DTypeCP", 11, 23);
        Gift2DTypeCP = r5;
        Gift2DType r7 = new Gift2DType("Gift2DTypeWhiteList", 12, 24);
        Gift2DTypeWhiteList = r7;
        Gift2DType r12 = new Gift2DType("Gift2DTypeFansClub", 13, 25);
        Gift2DTypeFansClub = r12;
        Gift2DType r10 = new Gift2DType("Gift2DTypeDIY", 14, 29);
        Gift2DTypeDIY = r10;
        Gift2DType r13 = new Gift2DType("Gift2DTypeChangeFace", 15, 30);
        Gift2DTypeChangeFace = r13;
        Gift2DType r16 = new Gift2DType("Gift2DTypeAmbience", 16, 31);
        Gift2DTypeAmbience = r16;
        Gift2DType r17 = new Gift2DType("Gift2DTypeThirdGameProps", 17, 32);
        Gift2DTypeThirdGameProps = r17;
        Gift2DType r18 = new Gift2DType("Gift2DTypeBlindBox", 18, 33);
        Gift2DTypeBlindBox = r18;
        Gift2DType r19 = new Gift2DType("Gift2DTypeFlyVoice", 19, 34);
        Gift2DTypeFlyVoice = r19;
        Gift2DType r20 = new Gift2DType("UNRECOGNIZED", 20, -1);
        UNRECOGNIZED = r20;
        $VALUES = new Gift2DType[]{r0, r1, r3, r6, r8, r11, r14, r15, r9, r4, r2, r5, r7, r12, r10, r13, r16, r17, r18, r19, r20};
        ADAPTER = ProtoAdapter.newEnumAdapter(Gift2DType.class);
    }

    private Gift2DType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Gift2DType fromValue(int r1) {
        if (r1 == 0) goto L57;
        if (r1 == 2) goto L55;
        if (r1 == 10) goto L53;
        if (r1 == 11) goto L51;
        if (r1 == 20) goto L49;
        if (r1 == 21) goto L47;
        switch(r1) {
            case 13: goto L45;
            case 14: goto L43;
            case 15: goto L41;
            case 16: goto L39;
            case 17: goto L37;
            default: goto L14;
        };
    L14:
        switch(r1) {
            case 23: goto L35;
            case 24: goto L33;
            case 25: goto L31;
            default: goto L15;
        };
    L15:
        switch(r1) {
            case 29: goto L29;
            case 30: goto L27;
            case 31: goto L25;
            case 32: goto L23;
            case 33: goto L21;
            case 34: goto L19;
            default: goto L17;
        };
    L17:
        return UNRECOGNIZED;
    L19:
        return Gift2DTypeFlyVoice;
    L21:
        return Gift2DTypeBlindBox;
    L23:
        return Gift2DTypeThirdGameProps;
    L25:
        return Gift2DTypeAmbience;
    L27:
        return Gift2DTypeChangeFace;
    L29:
        return Gift2DTypeDIY;
    L31:
        return Gift2DTypeFansClub;
    L33:
        return Gift2DTypeWhiteList;
    L35:
        return Gift2DTypeCP;
    L37:
        return Gift2DTypeKTV;
    L39:
        return Gift2DTypeLucky;
    L41:
        return Gift2DTypeGiftBox;
    L43:
        return Gift2DTypeObtainableGoldCoin;
    L45:
        return Gift2DTypeGreetingCard;
    L47:
        return Gift2DTypeShowPK;
    L49:
        return Gift2DTypeChatPK;
    L51:
        return Gift2DTypeFamily;
    L53:
        return Gift2DTypeFree;
    L55:
        return Gift2DTypePay;
    L57:
        return Gift2DTypeNone;
    }

    public static Gift2DType valueOf(String r1) {
        return (Gift2DType) Enum.valueOf(Gift2DType.class, r1);
    }

    public static Gift2DType[] values() {
        return (Gift2DType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
