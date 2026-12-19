package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final enum BitmojiKitShareCategory extends Enum<BitmojiKitShareCategory> implements WireEnum {
    private static final /* synthetic */ BitmojiKitShareCategory[] $VALUES = null;
    public static final ProtoAdapter<BitmojiKitShareCategory> ADAPTER = null;
    public static final BitmojiKitShareCategory POPULAR = null;
    public static final BitmojiKitShareCategory SEARCH = null;
    public static final BitmojiKitShareCategory UNKNOWN_BITMOJI_KIT_SHARE_CATEGORY = null;
    private final int value;

    static {
        BitmojiKitShareCategory r0 = new BitmojiKitShareCategory("UNKNOWN_BITMOJI_KIT_SHARE_CATEGORY", 0, 0);
        UNKNOWN_BITMOJI_KIT_SHARE_CATEGORY = r0;
        BitmojiKitShareCategory r1 = new BitmojiKitShareCategory("POPULAR", 1, 1);
        POPULAR = r1;
        BitmojiKitShareCategory r3 = new BitmojiKitShareCategory("SEARCH", 2, 2);
        SEARCH = r3;
        $VALUES = new BitmojiKitShareCategory[]{r0, r1, r3};
        ADAPTER = new ProtoAdapter_BitmojiKitShareCategory();
    }

    private BitmojiKitShareCategory(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BitmojiKitShareCategory fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return null;
    L10:
        return SEARCH;
    L12:
        return POPULAR;
    L14:
        return UNKNOWN_BITMOJI_KIT_SHARE_CATEGORY;
    }

    public static BitmojiKitShareCategory valueOf(String r1) {
        return (BitmojiKitShareCategory) Enum.valueOf(BitmojiKitShareCategory.class, r1);
    }

    public static BitmojiKitShareCategory[] values() {
        return (BitmojiKitShareCategory[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
