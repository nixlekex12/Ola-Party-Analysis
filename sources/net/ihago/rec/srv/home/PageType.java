package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PageType extends Enum<PageType> implements WireEnum {
    private static final /* synthetic */ PageType[] $VALUES = null;
    public static final ProtoAdapter<PageType> ADAPTER = null;
    public static final PageType EPT_DISCOVER = null;
    public static final PageType EPT_GAME = null;
    public static final PageType EPT_ME = null;
    public static final PageType EPT_MESSAGE = null;
    public static final PageType EPT_NONE = null;
    public static final PageType EPT_PARTY = null;
    public static final PageType UNRECOGNIZED = null;
    private final int value;

    static {
        PageType r0 = new PageType("EPT_NONE", 0, 0);
        EPT_NONE = r0;
        PageType r1 = new PageType("EPT_PARTY", 1, 1);
        EPT_PARTY = r1;
        PageType r3 = new PageType("EPT_GAME", 2, 2);
        EPT_GAME = r3;
        PageType r5 = new PageType("EPT_DISCOVER", 3, 3);
        EPT_DISCOVER = r5;
        PageType r7 = new PageType("EPT_MESSAGE", 4, 4);
        EPT_MESSAGE = r7;
        PageType r9 = new PageType("EPT_ME", 5, 5);
        EPT_ME = r9;
        PageType r11 = new PageType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new PageType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(PageType.class);
    }

    private PageType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PageType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return EPT_ME;
    L18:
        return EPT_MESSAGE;
    L20:
        return EPT_DISCOVER;
    L22:
        return EPT_GAME;
    L24:
        return EPT_PARTY;
    L26:
        return EPT_NONE;
    }

    public static PageType valueOf(String r1) {
        return (PageType) Enum.valueOf(PageType.class, r1);
    }

    public static PageType[] values() {
        return (PageType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
