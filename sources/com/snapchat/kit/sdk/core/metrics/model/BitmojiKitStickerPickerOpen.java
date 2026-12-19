package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class BitmojiKitStickerPickerOpen extends Message<BitmojiKitStickerPickerOpen, Builder> {
    public static final ProtoAdapter<BitmojiKitStickerPickerOpen> ADAPTER = null;
    public static final BitmojiKitSearchBarConfiguration DEFAULT_SEARCH_BAR_CONFIGURATION = null;
    public static final BitmojiKitStickerPickerView DEFAULT_STICKER_PICKER_VIEW = null;
    public static final BitmojiKitTagSelectorConfiguration DEFAULT_TAG_SELECTOR_CONFIGURATION = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitEventBase#ADAPTER", tag = 1)
    public final BitmojiKitEventBase bitmoji_kit_event_base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String preview_icon_sticker_id;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitSearchBarConfiguration#ADAPTER", tag = 3)
    public final BitmojiKitSearchBarConfiguration search_bar_configuration;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitStickerPickerView#ADAPTER", tag = 2)
    public final BitmojiKitStickerPickerView sticker_picker_view;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitTagSelectorConfiguration#ADAPTER", tag = 4)
    public final BitmojiKitTagSelectorConfiguration tag_selector_configuration;

    public static final class Builder extends Message.Builder<BitmojiKitStickerPickerOpen, Builder> {
        public BitmojiKitEventBase bitmoji_kit_event_base;
        public String preview_icon_sticker_id;
        public BitmojiKitSearchBarConfiguration search_bar_configuration;
        public BitmojiKitStickerPickerView sticker_picker_view;
        public BitmojiKitTagSelectorConfiguration tag_selector_configuration;

        public Builder() {
        }

        public Builder bitmoji_kit_event_base(BitmojiKitEventBase r1) {
            this.bitmoji_kit_event_base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BitmojiKitStickerPickerOpen build() {
            return new BitmojiKitStickerPickerOpen(this.bitmoji_kit_event_base, this.sticker_picker_view, this.search_bar_configuration, this.tag_selector_configuration, this.preview_icon_sticker_id, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder preview_icon_sticker_id(String r1) {
            this.preview_icon_sticker_id = r1;
            return this;
        }

        public Builder search_bar_configuration(BitmojiKitSearchBarConfiguration r1) {
            this.search_bar_configuration = r1;
            return this;
        }

        public Builder sticker_picker_view(BitmojiKitStickerPickerView r1) {
            this.sticker_picker_view = r1;
            return this;
        }

        public Builder tag_selector_configuration(BitmojiKitTagSelectorConfiguration r1) {
            this.tag_selector_configuration = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_BitmojiKitStickerPickerOpen extends ProtoAdapter<BitmojiKitStickerPickerOpen> {
        public ProtoAdapter_BitmojiKitStickerPickerOpen() {
            super(FieldEncoding.LENGTH_DELIMITED, BitmojiKitStickerPickerOpen.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BitmojiKitStickerPickerOpen decode(ProtoReader r9) throws IOException {
            Builder r0 = new Builder();
            long r1 = r9.beginMessage();
        L3:
            int r3 = r9.nextTag();
            if (r3 == (-1)) goto L24;
            if (r3 != 1) goto L8;
            r0.bitmoji_kit_event_base(BitmojiKitEventBase.ADAPTER.decode(r9));
            goto L3
        L8:
            if (r3 != 2) goto L10;
            r0.sticker_picker_view(BitmojiKitStickerPickerView.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L21
            goto L3
        L10:
            if (r3 != 3) goto L12;
            r0.search_bar_configuration(BitmojiKitSearchBarConfiguration.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L21
            goto L3
        L12:
            if (r3 != 4) goto L14;
            r0.tag_selector_configuration(BitmojiKitTagSelectorConfiguration.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L21
        L21:
            e = move-exception;
            r0.addUnknownField(r3, FieldEncoding.VARINT, Long.valueOf(e.value));
            goto L3
        L14:
            if (r3 != 5) goto L15;
            r0.preview_icon_sticker_id(ProtoAdapter.STRING.decode(r9));
            goto L3
        L15:
            FieldEncoding r4 = r9.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r9));
            goto L3
        L24:
            r9.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ BitmojiKitStickerPickerOpen decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, BitmojiKitStickerPickerOpen r5) throws IOException {
            BitmojiKitEventBase.ADAPTER.encodeWithTag(r4, 1, r5.bitmoji_kit_event_base);
            BitmojiKitStickerPickerView.ADAPTER.encodeWithTag(r4, 2, r5.sticker_picker_view);
            BitmojiKitSearchBarConfiguration.ADAPTER.encodeWithTag(r4, 3, r5.search_bar_configuration);
            BitmojiKitTagSelectorConfiguration.ADAPTER.encodeWithTag(r4, 4, r5.tag_selector_configuration);
            ProtoAdapter.STRING.encodeWithTag(r4, 5, r5.preview_icon_sticker_id);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, BitmojiKitStickerPickerOpen r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(BitmojiKitStickerPickerOpen r5) {
            return ((((BitmojiKitEventBase.ADAPTER.encodedSizeWithTag(1, r5.bitmoji_kit_event_base) + BitmojiKitStickerPickerView.ADAPTER.encodedSizeWithTag(2, r5.sticker_picker_view)) + BitmojiKitSearchBarConfiguration.ADAPTER.encodedSizeWithTag(3, r5.search_bar_configuration)) + BitmojiKitTagSelectorConfiguration.ADAPTER.encodedSizeWithTag(4, r5.tag_selector_configuration)) + ProtoAdapter.STRING.encodedSizeWithTag(5, r5.preview_icon_sticker_id)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(BitmojiKitStickerPickerOpen r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public BitmojiKitStickerPickerOpen redact2(BitmojiKitStickerPickerOpen r3) {
            Builder r4 = r3.newBuilder();
            BitmojiKitEventBase r0 = r4.bitmoji_kit_event_base;
            if (r0 == null) goto L5;
            r4.bitmoji_kit_event_base = BitmojiKitEventBase.ADAPTER.redact(r0);
        L5:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ BitmojiKitStickerPickerOpen redact(BitmojiKitStickerPickerOpen r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_BitmojiKitStickerPickerOpen();
        DEFAULT_STICKER_PICKER_VIEW = BitmojiKitStickerPickerView.UNKNOWN_BITMOJI_KIT_PICKER_VIEW;
        DEFAULT_SEARCH_BAR_CONFIGURATION = BitmojiKitSearchBarConfiguration.SEARCH_BAR_VISIBLE;
        DEFAULT_TAG_SELECTOR_CONFIGURATION = BitmojiKitTagSelectorConfiguration.TAG_SELECTOR_VISIBLE;
    }

    public BitmojiKitStickerPickerOpen(BitmojiKitEventBase r8, BitmojiKitStickerPickerView r9, BitmojiKitSearchBarConfiguration r10, BitmojiKitTagSelectorConfiguration r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public BitmojiKitStickerPickerOpen(BitmojiKitEventBase r2, BitmojiKitStickerPickerView r3, BitmojiKitSearchBarConfiguration r4, BitmojiKitTagSelectorConfiguration r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.bitmoji_kit_event_base = r2;
        this.sticker_picker_view = r3;
        this.search_bar_configuration = r4;
        this.tag_selector_configuration = r5;
        this.preview_icon_sticker_id = r6;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BitmojiKitStickerPickerOpen) == true) goto L8;
        return false;
    L8:
        BitmojiKitStickerPickerOpen r6 = (BitmojiKitStickerPickerOpen) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.bitmoji_kit_event_base, r6.bitmoji_kit_event_base) == false) goto L21;
        if (Internal.equals(this.sticker_picker_view, r6.sticker_picker_view) == false) goto L21;
        if (Internal.equals(this.search_bar_configuration, r6.search_bar_configuration) == false) goto L21;
        if (Internal.equals(this.tag_selector_configuration, r6.tag_selector_configuration) == false) goto L21;
        if (Internal.equals(this.preview_icon_sticker_id, r6.preview_icon_sticker_id) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        BitmojiKitEventBase r2 = this.bitmoji_kit_event_base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        BitmojiKitStickerPickerView r6 = this.sticker_picker_view;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        BitmojiKitSearchBarConfiguration r9 = this.search_bar_configuration;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        BitmojiKitTagSelectorConfiguration r12 = this.tag_selector_configuration;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.preview_icon_sticker_id;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.bitmoji_kit_event_base = this.bitmoji_kit_event_base;
        r0.sticker_picker_view = this.sticker_picker_view;
        r0.search_bar_configuration = this.search_bar_configuration;
        r0.tag_selector_configuration = this.tag_selector_configuration;
        r0.preview_icon_sticker_id = this.preview_icon_sticker_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        if (this.bitmoji_kit_event_base == null) goto L6;
        r0.append(", bitmoji_kit_event_base=");
        r0.append(this.bitmoji_kit_event_base);
    L6:
        if (this.sticker_picker_view == null) goto L9;
        r0.append(", sticker_picker_view=");
        r0.append(this.sticker_picker_view);
    L9:
        if (this.search_bar_configuration == null) goto L12;
        r0.append(", search_bar_configuration=");
        r0.append(this.search_bar_configuration);
    L12:
        if (this.tag_selector_configuration == null) goto L15;
        r0.append(", tag_selector_configuration=");
        r0.append(this.tag_selector_configuration);
    L15:
        if (this.preview_icon_sticker_id == null) goto L17;
        r0.append(", preview_icon_sticker_id=");
        r0.append(this.preview_icon_sticker_id);
    L17:
        StringBuilder r1 = r0.replace(0, 2, "BitmojiKitStickerPickerOpen{");
        r1.append('}');
        return r1.toString();
    }
}
