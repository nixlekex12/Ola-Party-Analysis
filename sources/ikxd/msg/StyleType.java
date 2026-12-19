package ikxd.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum StyleType extends Enum<StyleType> implements WireEnum {
    private static final /* synthetic */ StyleType[] $VALUES = null;
    public static final ProtoAdapter<StyleType> ADAPTER = null;
    public static final StyleType StyleTypeAcceptSquareSmallButton = null;
    public static final StyleType StyleTypeBackgroundStyle = null;
    public static final StyleType StyleTypeBackgroundTitleStyle = null;
    public static final StyleType StyleTypeBig = null;
    public static final StyleType StyleTypeBig64 = null;
    public static final StyleType StyleTypeBigButton = null;
    public static final StyleType StyleTypeBigClose = null;
    public static final StyleType StyleTypeFriend = null;
    public static final StyleType StyleTypeGameInvite = null;
    public static final StyleType StyleTypeLockScreen1 = null;
    public static final StyleType StyleTypeLockScreen2 = null;
    public static final StyleType StyleTypeMedia = null;
    public static final StyleType StyleTypeSmall = null;
    public static final StyleType StyleTypeSmall64 = null;
    public static final StyleType StyleTypeSmallButton = null;
    public static final StyleType StyleTypeTitleAcceptButton = null;
    public static final StyleType StyleTypeUnknown = null;
    public static final StyleType StyleTypeViewCircleSmallButton = null;
    public static final StyleType StyleTypeViewSquareSmallButton = null;
    public static final StyleType UNRECOGNIZED = null;
    private final int value;

    static {
        StyleType r0 = new StyleType("StyleTypeUnknown", 0, 0);
        StyleTypeUnknown = r0;
        StyleType r1 = new StyleType("StyleTypeSmall", 1, 1);
        StyleTypeSmall = r1;
        StyleType r3 = new StyleType("StyleTypeSmallButton", 2, 2);
        StyleTypeSmallButton = r3;
        StyleType r5 = new StyleType("StyleTypeBig", 3, 3);
        StyleTypeBig = r5;
        StyleType r7 = new StyleType("StyleTypeBigButton", 4, 4);
        StyleTypeBigButton = r7;
        StyleType r9 = new StyleType("StyleTypeGameInvite", 5, 5);
        StyleTypeGameInvite = r9;
        StyleType r11 = new StyleType("StyleTypeFriend", 6, 6);
        StyleTypeFriend = r11;
        StyleType r13 = new StyleType("StyleTypeBigClose", 7, 7);
        StyleTypeBigClose = r13;
        StyleType r15 = new StyleType("StyleTypeSmall64", 8, 8);
        StyleTypeSmall64 = r15;
        StyleType r14 = new StyleType("StyleTypeBig64", 9, 9);
        StyleTypeBig64 = r14;
        StyleType r12 = new StyleType("StyleTypeAcceptSquareSmallButton", 10, 10);
        StyleTypeAcceptSquareSmallButton = r12;
        StyleType r10 = new StyleType("StyleTypeViewSquareSmallButton", 11, 11);
        StyleTypeViewSquareSmallButton = r10;
        StyleType r8 = new StyleType("StyleTypeViewCircleSmallButton", 12, 12);
        StyleTypeViewCircleSmallButton = r8;
        StyleType r6 = new StyleType("StyleTypeTitleAcceptButton", 13, 13);
        StyleTypeTitleAcceptButton = r6;
        StyleType r4 = new StyleType("StyleTypeBackgroundTitleStyle", 14, 14);
        StyleTypeBackgroundTitleStyle = r4;
        StyleType r2 = new StyleType("StyleTypeBackgroundStyle", 15, 15);
        StyleTypeBackgroundStyle = r2;
        StyleType r16 = new StyleType("StyleTypeMedia", 16, 16);
        StyleTypeMedia = r16;
        StyleType r17 = new StyleType("StyleTypeLockScreen1", 17, 17);
        StyleTypeLockScreen1 = r17;
        StyleType r18 = new StyleType("StyleTypeLockScreen2", 18, 18);
        StyleTypeLockScreen2 = r18;
        StyleType r19 = new StyleType("UNRECOGNIZED", 19, -1);
        UNRECOGNIZED = r19;
        $VALUES = new StyleType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19};
        ADAPTER = ProtoAdapter.newEnumAdapter(StyleType.class);
    }

    private StyleType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static StyleType fromValue(int r0) {
        switch(r0) {
            case 0: goto L42;
            case 1: goto L40;
            case 2: goto L38;
            case 3: goto L36;
            case 4: goto L34;
            case 5: goto L32;
            case 6: goto L30;
            case 7: goto L28;
            case 8: goto L26;
            case 9: goto L24;
            case 10: goto L22;
            case 11: goto L20;
            case 12: goto L18;
            case 13: goto L16;
            case 14: goto L14;
            case 15: goto L12;
            case 16: goto L10;
            case 17: goto L8;
            case 18: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return StyleTypeLockScreen2;
    L8:
        return StyleTypeLockScreen1;
    L10:
        return StyleTypeMedia;
    L12:
        return StyleTypeBackgroundStyle;
    L14:
        return StyleTypeBackgroundTitleStyle;
    L16:
        return StyleTypeTitleAcceptButton;
    L18:
        return StyleTypeViewCircleSmallButton;
    L20:
        return StyleTypeViewSquareSmallButton;
    L22:
        return StyleTypeAcceptSquareSmallButton;
    L24:
        return StyleTypeBig64;
    L26:
        return StyleTypeSmall64;
    L28:
        return StyleTypeBigClose;
    L30:
        return StyleTypeFriend;
    L32:
        return StyleTypeGameInvite;
    L34:
        return StyleTypeBigButton;
    L36:
        return StyleTypeBig;
    L38:
        return StyleTypeSmallButton;
    L40:
        return StyleTypeSmall;
    L42:
        return StyleTypeUnknown;
    }

    public static StyleType valueOf(String r1) {
        return (StyleType) Enum.valueOf(StyleType.class, r1);
    }

    public static StyleType[] values() {
        return (StyleType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
