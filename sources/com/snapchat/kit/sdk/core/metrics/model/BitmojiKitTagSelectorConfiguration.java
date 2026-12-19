package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final enum BitmojiKitTagSelectorConfiguration extends Enum<BitmojiKitTagSelectorConfiguration> implements WireEnum {
    private static final /* synthetic */ BitmojiKitTagSelectorConfiguration[] $VALUES = null;
    public static final ProtoAdapter<BitmojiKitTagSelectorConfiguration> ADAPTER = null;
    public static final BitmojiKitTagSelectorConfiguration TAG_SELECTOR_HIDDEN = null;
    public static final BitmojiKitTagSelectorConfiguration TAG_SELECTOR_VISIBLE = null;
    private final int value;

    static {
        BitmojiKitTagSelectorConfiguration r0 = new BitmojiKitTagSelectorConfiguration("TAG_SELECTOR_VISIBLE", 0, 0);
        TAG_SELECTOR_VISIBLE = r0;
        BitmojiKitTagSelectorConfiguration r1 = new BitmojiKitTagSelectorConfiguration("TAG_SELECTOR_HIDDEN", 1, 1);
        TAG_SELECTOR_HIDDEN = r1;
        $VALUES = new BitmojiKitTagSelectorConfiguration[]{r0, r1};
        ADAPTER = new ProtoAdapter_BitmojiKitTagSelectorConfiguration();
    }

    private BitmojiKitTagSelectorConfiguration(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BitmojiKitTagSelectorConfiguration fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return null;
    L8:
        return TAG_SELECTOR_HIDDEN;
    L10:
        return TAG_SELECTOR_VISIBLE;
    }

    public static BitmojiKitTagSelectorConfiguration valueOf(String r1) {
        return (BitmojiKitTagSelectorConfiguration) Enum.valueOf(BitmojiKitTagSelectorConfiguration.class, r1);
    }

    public static BitmojiKitTagSelectorConfiguration[] values() {
        return (BitmojiKitTagSelectorConfiguration[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
