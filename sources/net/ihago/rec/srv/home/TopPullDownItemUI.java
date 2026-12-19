package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TopPullDownItemUI extends Enum<TopPullDownItemUI> implements WireEnum {
    private static final /* synthetic */ TopPullDownItemUI[] $VALUES = null;
    public static final ProtoAdapter<TopPullDownItemUI> ADAPTER = null;
    public static final TopPullDownItemUI ItemUI_BOTTOM_BUTTON = null;
    public static final TopPullDownItemUI ItemUI_BOTTOM_SUPERMATANT = null;
    public static final TopPullDownItemUI ItemUI_NONE = null;
    public static final TopPullDownItemUI UNRECOGNIZED = null;
    private final int value;

    static {
        TopPullDownItemUI r0 = new TopPullDownItemUI("ItemUI_NONE", 0, 0);
        ItemUI_NONE = r0;
        TopPullDownItemUI r1 = new TopPullDownItemUI("ItemUI_BOTTOM_SUPERMATANT", 1, 1);
        ItemUI_BOTTOM_SUPERMATANT = r1;
        TopPullDownItemUI r3 = new TopPullDownItemUI("ItemUI_BOTTOM_BUTTON", 2, 2);
        ItemUI_BOTTOM_BUTTON = r3;
        TopPullDownItemUI r5 = new TopPullDownItemUI("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new TopPullDownItemUI[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(TopPullDownItemUI.class);
    }

    private TopPullDownItemUI(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TopPullDownItemUI fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ItemUI_BOTTOM_BUTTON;
    L12:
        return ItemUI_BOTTOM_SUPERMATANT;
    L14:
        return ItemUI_NONE;
    }

    public static TopPullDownItemUI valueOf(String r1) {
        return (TopPullDownItemUI) Enum.valueOf(TopPullDownItemUI.class, r1);
    }

    public static TopPullDownItemUI[] values() {
        return (TopPullDownItemUI[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
