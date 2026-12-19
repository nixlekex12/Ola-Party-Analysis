package net.ihago.money.api.floatingmsg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum StyleType extends Enum<StyleType> implements WireEnum {
    private static final /* synthetic */ StyleType[] $VALUES = null;
    public static final ProtoAdapter<StyleType> ADAPTER = null;
    public static final StyleType StyleNone = null;
    public static final StyleType StyleSendGift = null;
    public static final StyleType StyleThemeRoomOpen = null;
    public static final StyleType UNRECOGNIZED = null;
    private final int value;

    static {
        StyleType r0 = new StyleType("StyleNone", 0, 0);
        StyleNone = r0;
        StyleType r1 = new StyleType("StyleSendGift", 1, 1);
        StyleSendGift = r1;
        StyleType r3 = new StyleType("StyleThemeRoomOpen", 2, 2);
        StyleThemeRoomOpen = r3;
        StyleType r5 = new StyleType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new StyleType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(StyleType.class);
    }

    private StyleType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static StyleType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return StyleThemeRoomOpen;
    L12:
        return StyleSendGift;
    L14:
        return StyleNone;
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
