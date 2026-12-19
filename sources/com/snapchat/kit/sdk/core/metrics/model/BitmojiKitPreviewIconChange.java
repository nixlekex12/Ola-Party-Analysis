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
public final class BitmojiKitPreviewIconChange extends Message<BitmojiKitPreviewIconChange, Builder> {
    public static final ProtoAdapter<BitmojiKitPreviewIconChange> ADAPTER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitEventBase#ADAPTER", tag = 1)
    public final BitmojiKitEventBase bitmoji_kit_event_base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String preview_sticker_id;

    public static final class Builder extends Message.Builder<BitmojiKitPreviewIconChange, Builder> {
        public BitmojiKitEventBase bitmoji_kit_event_base;
        public String preview_sticker_id;

        public Builder() {
        }

        public Builder bitmoji_kit_event_base(BitmojiKitEventBase r1) {
            this.bitmoji_kit_event_base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BitmojiKitPreviewIconChange build() {
            return new BitmojiKitPreviewIconChange(this.bitmoji_kit_event_base, this.preview_sticker_id, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder preview_sticker_id(String r1) {
            this.preview_sticker_id = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_BitmojiKitPreviewIconChange extends ProtoAdapter<BitmojiKitPreviewIconChange> {
        public ProtoAdapter_BitmojiKitPreviewIconChange() {
            super(FieldEncoding.LENGTH_DELIMITED, BitmojiKitPreviewIconChange.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BitmojiKitPreviewIconChange decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L12;
            if (r3 != 1) goto L8;
            r0.bitmoji_kit_event_base(BitmojiKitEventBase.ADAPTER.decode(r7));
            goto L3
        L8:
            if (r3 != 2) goto L9;
            r0.preview_sticker_id(ProtoAdapter.STRING.decode(r7));
            goto L3
        L9:
            FieldEncoding r4 = r7.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r7));
            goto L3
        L12:
            r7.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ BitmojiKitPreviewIconChange decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, BitmojiKitPreviewIconChange r5) throws IOException {
            BitmojiKitEventBase.ADAPTER.encodeWithTag(r4, 1, r5.bitmoji_kit_event_base);
            ProtoAdapter.STRING.encodeWithTag(r4, 2, r5.preview_sticker_id);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, BitmojiKitPreviewIconChange r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(BitmojiKitPreviewIconChange r5) {
            return (BitmojiKitEventBase.ADAPTER.encodedSizeWithTag(1, r5.bitmoji_kit_event_base) + ProtoAdapter.STRING.encodedSizeWithTag(2, r5.preview_sticker_id)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(BitmojiKitPreviewIconChange r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public BitmojiKitPreviewIconChange redact2(BitmojiKitPreviewIconChange r3) {
            Builder r4 = r3.newBuilder();
            BitmojiKitEventBase r0 = r4.bitmoji_kit_event_base;
            if (r0 == null) goto L5;
            r4.bitmoji_kit_event_base = BitmojiKitEventBase.ADAPTER.redact(r0);
        L5:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ BitmojiKitPreviewIconChange redact(BitmojiKitPreviewIconChange r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_BitmojiKitPreviewIconChange();
    }

    public BitmojiKitPreviewIconChange(BitmojiKitEventBase r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BitmojiKitPreviewIconChange(BitmojiKitEventBase r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.bitmoji_kit_event_base = r2;
        this.preview_sticker_id = r3;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BitmojiKitPreviewIconChange) == true) goto L8;
        return false;
    L8:
        BitmojiKitPreviewIconChange r6 = (BitmojiKitPreviewIconChange) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.bitmoji_kit_event_base, r6.bitmoji_kit_event_base) == false) goto L15;
        if (Internal.equals(this.preview_sticker_id, r6.preview_sticker_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        BitmojiKitEventBase r2 = this.bitmoji_kit_event_base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.preview_sticker_id;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.bitmoji_kit_event_base = this.bitmoji_kit_event_base;
        r0.preview_sticker_id = this.preview_sticker_id;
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
        if (this.preview_sticker_id == null) goto L8;
        r0.append(", preview_sticker_id=");
        r0.append(this.preview_sticker_id);
    L8:
        StringBuilder r1 = r0.replace(0, 2, "BitmojiKitPreviewIconChange{");
        r1.append('}');
        return r1.toString();
    }
}
