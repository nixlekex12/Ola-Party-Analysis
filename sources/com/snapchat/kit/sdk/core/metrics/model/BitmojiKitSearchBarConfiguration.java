package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final enum BitmojiKitSearchBarConfiguration extends Enum<BitmojiKitSearchBarConfiguration> implements WireEnum {
    private static final /* synthetic */ BitmojiKitSearchBarConfiguration[] $VALUES = null;
    public static final ProtoAdapter<BitmojiKitSearchBarConfiguration> ADAPTER = null;
    public static final BitmojiKitSearchBarConfiguration SEARCH_BAR_HIDDEN = null;
    public static final BitmojiKitSearchBarConfiguration SEARCH_BAR_VISIBLE = null;
    private final int value;

    static {
        BitmojiKitSearchBarConfiguration r0 = new BitmojiKitSearchBarConfiguration("SEARCH_BAR_VISIBLE", 0, 0);
        SEARCH_BAR_VISIBLE = r0;
        BitmojiKitSearchBarConfiguration r1 = new BitmojiKitSearchBarConfiguration("SEARCH_BAR_HIDDEN", 1, 1);
        SEARCH_BAR_HIDDEN = r1;
        $VALUES = new BitmojiKitSearchBarConfiguration[]{r0, r1};
        ADAPTER = new ProtoAdapter_BitmojiKitSearchBarConfiguration();
    }

    private BitmojiKitSearchBarConfiguration(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BitmojiKitSearchBarConfiguration fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return null;
    L8:
        return SEARCH_BAR_HIDDEN;
    L10:
        return SEARCH_BAR_VISIBLE;
    }

    public static BitmojiKitSearchBarConfiguration valueOf(String r1) {
        return (BitmojiKitSearchBarConfiguration) Enum.valueOf(BitmojiKitSearchBarConfiguration.class, r1);
    }

    public static BitmojiKitSearchBarConfiguration[] values() {
        return (BitmojiKitSearchBarConfiguration[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
