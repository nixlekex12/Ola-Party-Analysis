package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EStyle extends Enum<EStyle> implements WireEnum {
    private static final /* synthetic */ EStyle[] $VALUES = null;
    public static final ProtoAdapter<EStyle> ADAPTER = null;
    public static final EStyle NoStyle = null;
    public static final EStyle StyleChatBroadcast = null;
    public static final EStyle StyleFive = null;
    public static final EStyle StyleFour = null;
    public static final EStyle StyleGroup = null;
    public static final EStyle StyleOne = null;
    public static final EStyle StyleRubyGameModule = null;
    public static final EStyle StyleSeven = null;
    public static final EStyle StyleSix = null;
    public static final EStyle StyleThree = null;
    public static final EStyle StyleTwo = null;
    public static final EStyle UNRECOGNIZED = null;
    private final int value;

    static {
        EStyle r0 = new EStyle("NoStyle", 0, 0);
        NoStyle = r0;
        EStyle r1 = new EStyle("StyleOne", 1, 1);
        StyleOne = r1;
        EStyle r3 = new EStyle("StyleTwo", 2, 2);
        StyleTwo = r3;
        EStyle r5 = new EStyle("StyleThree", 3, 3);
        StyleThree = r5;
        EStyle r7 = new EStyle("StyleFour", 4, 4);
        StyleFour = r7;
        EStyle r9 = new EStyle("StyleFive", 5, 5);
        StyleFive = r9;
        EStyle r11 = new EStyle("StyleSix", 6, 6);
        StyleSix = r11;
        EStyle r13 = new EStyle("StyleSeven", 7, 7);
        StyleSeven = r13;
        EStyle r15 = new EStyle("StyleChatBroadcast", 8, 8);
        StyleChatBroadcast = r15;
        EStyle r14 = new EStyle("StyleGroup", 9, 9);
        StyleGroup = r14;
        EStyle r12 = new EStyle("StyleRubyGameModule", 10, 10);
        StyleRubyGameModule = r12;
        EStyle r10 = new EStyle("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r10;
        $VALUES = new EStyle[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(EStyle.class);
    }

    private EStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EStyle fromValue(int r0) {
        switch(r0) {
            case 0: goto L26;
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L12;
            case 8: goto L10;
            case 9: goto L8;
            case 10: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return StyleRubyGameModule;
    L8:
        return StyleGroup;
    L10:
        return StyleChatBroadcast;
    L12:
        return StyleSeven;
    L14:
        return StyleSix;
    L16:
        return StyleFive;
    L18:
        return StyleFour;
    L20:
        return StyleThree;
    L22:
        return StyleTwo;
    L24:
        return StyleOne;
    L26:
        return NoStyle;
    }

    public static EStyle valueOf(String r1) {
        return (EStyle) Enum.valueOf(EStyle.class, r1);
    }

    public static EStyle[] values() {
        return (EStyle[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
