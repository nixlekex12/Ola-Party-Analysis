package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final enum BitmojiKitStickerPickerView extends Enum<BitmojiKitStickerPickerView> implements WireEnum {
    private static final /* synthetic */ BitmojiKitStickerPickerView[] $VALUES = null;
    public static final ProtoAdapter<BitmojiKitStickerPickerView> ADAPTER = null;
    public static final BitmojiKitStickerPickerView CREATE_AVATAR = null;
    public static final BitmojiKitStickerPickerView ERROR_VIEW = null;
    public static final BitmojiKitStickerPickerView LINK_ACCOUNT = null;
    public static final BitmojiKitStickerPickerView NOT_AUTHORIZED = null;
    public static final BitmojiKitStickerPickerView STICKER_PICKER = null;
    public static final BitmojiKitStickerPickerView UNKNOWN_BITMOJI_KIT_PICKER_VIEW = null;
    private final int value;

    static {
        BitmojiKitStickerPickerView r0 = new BitmojiKitStickerPickerView("UNKNOWN_BITMOJI_KIT_PICKER_VIEW", 0, 0);
        UNKNOWN_BITMOJI_KIT_PICKER_VIEW = r0;
        BitmojiKitStickerPickerView r1 = new BitmojiKitStickerPickerView("STICKER_PICKER", 1, 1);
        STICKER_PICKER = r1;
        BitmojiKitStickerPickerView r3 = new BitmojiKitStickerPickerView("CREATE_AVATAR", 2, 2);
        CREATE_AVATAR = r3;
        BitmojiKitStickerPickerView r5 = new BitmojiKitStickerPickerView("LINK_ACCOUNT", 3, 3);
        LINK_ACCOUNT = r5;
        BitmojiKitStickerPickerView r7 = new BitmojiKitStickerPickerView("NOT_AUTHORIZED", 4, 4);
        NOT_AUTHORIZED = r7;
        BitmojiKitStickerPickerView r9 = new BitmojiKitStickerPickerView("ERROR_VIEW", 5, 5);
        ERROR_VIEW = r9;
        $VALUES = new BitmojiKitStickerPickerView[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = new ProtoAdapter_BitmojiKitStickerPickerView();
    }

    private BitmojiKitStickerPickerView(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BitmojiKitStickerPickerView fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return null;
    L16:
        return ERROR_VIEW;
    L18:
        return NOT_AUTHORIZED;
    L20:
        return LINK_ACCOUNT;
    L22:
        return CREATE_AVATAR;
    L24:
        return STICKER_PICKER;
    L26:
        return UNKNOWN_BITMOJI_KIT_PICKER_VIEW;
    }

    public static BitmojiKitStickerPickerView valueOf(String r1) {
        return (BitmojiKitStickerPickerView) Enum.valueOf(BitmojiKitStickerPickerView.class, r1);
    }

    public static BitmojiKitStickerPickerView[] values() {
        return (BitmojiKitStickerPickerView[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
