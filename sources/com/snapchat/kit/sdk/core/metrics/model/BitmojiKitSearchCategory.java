package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final enum BitmojiKitSearchCategory extends Enum<BitmojiKitSearchCategory> implements WireEnum {
    private static final /* synthetic */ BitmojiKitSearchCategory[] $VALUES = null;
    public static final ProtoAdapter<BitmojiKitSearchCategory> ADAPTER = null;
    public static final BitmojiKitSearchCategory AUTOCOMPLETE = null;
    public static final BitmojiKitSearchCategory PROGRAMMED_PILLS = null;
    public static final BitmojiKitSearchCategory SEED_SEARCH = null;
    public static final BitmojiKitSearchCategory TEXT = null;
    public static final BitmojiKitSearchCategory UNKNOWN_BITMOJI_KIT_SEARCH_CATEGORY = null;
    private final int value;

    static {
        BitmojiKitSearchCategory r0 = new BitmojiKitSearchCategory("UNKNOWN_BITMOJI_KIT_SEARCH_CATEGORY", 0, 0);
        UNKNOWN_BITMOJI_KIT_SEARCH_CATEGORY = r0;
        BitmojiKitSearchCategory r1 = new BitmojiKitSearchCategory("TEXT", 1, 1);
        TEXT = r1;
        BitmojiKitSearchCategory r3 = new BitmojiKitSearchCategory("AUTOCOMPLETE", 2, 2);
        AUTOCOMPLETE = r3;
        BitmojiKitSearchCategory r5 = new BitmojiKitSearchCategory("PROGRAMMED_PILLS", 3, 3);
        PROGRAMMED_PILLS = r5;
        BitmojiKitSearchCategory r7 = new BitmojiKitSearchCategory("SEED_SEARCH", 4, 4);
        SEED_SEARCH = r7;
        $VALUES = new BitmojiKitSearchCategory[]{r0, r1, r3, r5, r7};
        ADAPTER = new ProtoAdapter_BitmojiKitSearchCategory();
    }

    private BitmojiKitSearchCategory(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BitmojiKitSearchCategory fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return null;
    L14:
        return SEED_SEARCH;
    L16:
        return PROGRAMMED_PILLS;
    L18:
        return AUTOCOMPLETE;
    L20:
        return TEXT;
    L22:
        return UNKNOWN_BITMOJI_KIT_SEARCH_CATEGORY;
    }

    public static BitmojiKitSearchCategory valueOf(String r1) {
        return (BitmojiKitSearchCategory) Enum.valueOf(BitmojiKitSearchCategory.class, r1);
    }

    public static BitmojiKitSearchCategory[] values() {
        return (BitmojiKitSearchCategory[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
