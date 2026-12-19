package net.ihago.money.api.inshow;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ShowType extends Enum<ShowType> implements WireEnum {
    private static final /* synthetic */ ShowType[] $VALUES = null;
    public static final ProtoAdapter<ShowType> ADAPTER = null;
    public static final ShowType ShowTypeBigArea = null;
    public static final ShowType ShowTypeBigMount = null;
    public static final ShowType ShowTypeDynamicInShow = null;
    public static final ShowType ShowTypeFullScreenMount = null;
    public static final ShowType ShowTypeMount = null;
    public static final ShowType ShowTypeNone = null;
    public static final ShowType ShowTypeSide = null;
    public static final ShowType ShowTypeStaticInShow = null;
    public static final ShowType UNRECOGNIZED = null;
    private final int value;

    static {
        ShowType r0 = new ShowType("ShowTypeNone", 0, 0);
        ShowTypeNone = r0;
        ShowType r1 = new ShowType("ShowTypeSide", 1, 1);
        ShowTypeSide = r1;
        ShowType r3 = new ShowType("ShowTypeBigArea", 2, 2);
        ShowTypeBigArea = r3;
        ShowType r5 = new ShowType("ShowTypeMount", 3, 3);
        ShowTypeMount = r5;
        ShowType r7 = new ShowType("ShowTypeBigMount", 4, 4);
        ShowTypeBigMount = r7;
        ShowType r9 = new ShowType("ShowTypeFullScreenMount", 5, 5);
        ShowTypeFullScreenMount = r9;
        ShowType r11 = new ShowType("ShowTypeDynamicInShow", 6, 6);
        ShowTypeDynamicInShow = r11;
        ShowType r13 = new ShowType("ShowTypeStaticInShow", 7, 7);
        ShowTypeStaticInShow = r13;
        ShowType r15 = new ShowType("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new ShowType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(ShowType.class);
    }

    private ShowType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ShowType fromValue(int r0) {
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
        return ShowTypeStaticInShow;
    L8:
        return ShowTypeDynamicInShow;
    L10:
        return ShowTypeFullScreenMount;
    L12:
        return ShowTypeBigMount;
    L14:
        return ShowTypeMount;
    L16:
        return ShowTypeBigArea;
    L18:
        return ShowTypeSide;
    L20:
        return ShowTypeNone;
    }

    public static ShowType valueOf(String r1) {
        return (ShowType) Enum.valueOf(ShowType.class, r1);
    }

    public static ShowType[] values() {
        return (ShowType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
