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
public final class BitmojiKitShare extends Message<BitmojiKitShare, Builder> {
    public static final ProtoAdapter<BitmojiKitShare> ADAPTER = null;
    public static final BitmojiKitSearchCategory DEFAULT_SEARCH_CATEGORY = null;
    public static final BitmojiKitShareCategory DEFAULT_SHARE_CATEGORY = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitEventBase#ADAPTER", tag = 1)
    public final BitmojiKitEventBase bitmoji_kit_event_base;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitSearchCategory#ADAPTER", tag = 5)
    public final BitmojiKitSearchCategory search_category;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitShareCategory#ADAPTER", tag = 4)
    public final BitmojiKitShareCategory share_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String sticker_id;

    public static final class Builder extends Message.Builder<BitmojiKitShare, Builder> {
        public BitmojiKitEventBase bitmoji_kit_event_base;
        public BitmojiKitSearchCategory search_category;
        public BitmojiKitShareCategory share_category;
        public String sticker_id;

        public Builder() {
        }

        public Builder bitmoji_kit_event_base(BitmojiKitEventBase r1) {
            this.bitmoji_kit_event_base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BitmojiKitShare build() {
            return new BitmojiKitShare(this.bitmoji_kit_event_base, this.sticker_id, this.share_category, this.search_category, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder search_category(BitmojiKitSearchCategory r1) {
            this.search_category = r1;
            return this;
        }

        public Builder share_category(BitmojiKitShareCategory r1) {
            this.share_category = r1;
            return this;
        }

        public Builder sticker_id(String r1) {
            this.sticker_id = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_BitmojiKitShare extends ProtoAdapter<BitmojiKitShare> {
        public ProtoAdapter_BitmojiKitShare() {
            super(FieldEncoding.LENGTH_DELIMITED, BitmojiKitShare.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BitmojiKitShare decode(ProtoReader r9) throws IOException {
            Builder r0 = new Builder();
            long r1 = r9.beginMessage();
        L3:
            int r3 = r9.nextTag();
            if (r3 == (-1)) goto L21;
            if (r3 != 1) goto L8;
            r0.bitmoji_kit_event_base(BitmojiKitEventBase.ADAPTER.decode(r9));
            goto L3
        L8:
            if (r3 != 3) goto L10;
            r0.sticker_id(ProtoAdapter.STRING.decode(r9));
            goto L3
        L10:
            if (r3 != 4) goto L12;
            r0.share_category(BitmojiKitShareCategory.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L17
            goto L3
        L12:
            if (r3 != 5) goto L13;
            r0.search_category(BitmojiKitSearchCategory.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L17
        L17:
            e = move-exception;
            r0.addUnknownField(r3, FieldEncoding.VARINT, Long.valueOf(e.value));
            goto L3
        L13:
            FieldEncoding r4 = r9.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r9));
            goto L3
        L21:
            r9.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ BitmojiKitShare decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, BitmojiKitShare r5) throws IOException {
            BitmojiKitEventBase.ADAPTER.encodeWithTag(r4, 1, r5.bitmoji_kit_event_base);
            ProtoAdapter.STRING.encodeWithTag(r4, 3, r5.sticker_id);
            BitmojiKitShareCategory.ADAPTER.encodeWithTag(r4, 4, r5.share_category);
            BitmojiKitSearchCategory.ADAPTER.encodeWithTag(r4, 5, r5.search_category);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, BitmojiKitShare r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(BitmojiKitShare r5) {
            return (((BitmojiKitEventBase.ADAPTER.encodedSizeWithTag(1, r5.bitmoji_kit_event_base) + ProtoAdapter.STRING.encodedSizeWithTag(3, r5.sticker_id)) + BitmojiKitShareCategory.ADAPTER.encodedSizeWithTag(4, r5.share_category)) + BitmojiKitSearchCategory.ADAPTER.encodedSizeWithTag(5, r5.search_category)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(BitmojiKitShare r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public BitmojiKitShare redact2(BitmojiKitShare r3) {
            Builder r4 = r3.newBuilder();
            BitmojiKitEventBase r0 = r4.bitmoji_kit_event_base;
            if (r0 == null) goto L5;
            r4.bitmoji_kit_event_base = BitmojiKitEventBase.ADAPTER.redact(r0);
        L5:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ BitmojiKitShare redact(BitmojiKitShare r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_BitmojiKitShare();
        DEFAULT_SHARE_CATEGORY = BitmojiKitShareCategory.UNKNOWN_BITMOJI_KIT_SHARE_CATEGORY;
        DEFAULT_SEARCH_CATEGORY = BitmojiKitSearchCategory.UNKNOWN_BITMOJI_KIT_SEARCH_CATEGORY;
    }

    public BitmojiKitShare(BitmojiKitEventBase r7, String r8, BitmojiKitShareCategory r9, BitmojiKitSearchCategory r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BitmojiKitShare(BitmojiKitEventBase r2, String r3, BitmojiKitShareCategory r4, BitmojiKitSearchCategory r5, ByteString r6) {
        super(ADAPTER, r6);
        this.bitmoji_kit_event_base = r2;
        this.sticker_id = r3;
        this.share_category = r4;
        this.search_category = r5;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BitmojiKitShare) == true) goto L8;
        return false;
    L8:
        BitmojiKitShare r6 = (BitmojiKitShare) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.bitmoji_kit_event_base, r6.bitmoji_kit_event_base) == false) goto L19;
        if (Internal.equals(this.sticker_id, r6.sticker_id) == false) goto L19;
        if (Internal.equals(this.share_category, r6.share_category) == false) goto L19;
        if (Internal.equals(this.search_category, r6.search_category) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        BitmojiKitEventBase r2 = this.bitmoji_kit_event_base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.sticker_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        BitmojiKitShareCategory r9 = this.share_category;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        BitmojiKitSearchCategory r12 = this.search_category;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.bitmoji_kit_event_base = this.bitmoji_kit_event_base;
        r0.sticker_id = this.sticker_id;
        r0.share_category = this.share_category;
        r0.search_category = this.search_category;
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
        if (this.sticker_id == null) goto L9;
        r0.append(", sticker_id=");
        r0.append(this.sticker_id);
    L9:
        if (this.share_category == null) goto L12;
        r0.append(", share_category=");
        r0.append(this.share_category);
    L12:
        if (this.search_category == null) goto L14;
        r0.append(", search_category=");
        r0.append(this.search_category);
    L14:
        StringBuilder r1 = r0.replace(0, 2, "BitmojiKitShare{");
        r1.append('}');
        return r1.toString();
    }
}
