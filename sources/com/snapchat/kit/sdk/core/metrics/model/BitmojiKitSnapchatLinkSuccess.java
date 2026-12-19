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
public final class BitmojiKitSnapchatLinkSuccess extends Message<BitmojiKitSnapchatLinkSuccess, Builder> {
    public static final ProtoAdapter<BitmojiKitSnapchatLinkSuccess> ADAPTER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitEventBase#ADAPTER", tag = 1)
    public final BitmojiKitEventBase bitmoji_kit_event_base;

    public static final class Builder extends Message.Builder<BitmojiKitSnapchatLinkSuccess, Builder> {
        public BitmojiKitEventBase bitmoji_kit_event_base;

        public Builder() {
        }

        public Builder bitmoji_kit_event_base(BitmojiKitEventBase r1) {
            this.bitmoji_kit_event_base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BitmojiKitSnapchatLinkSuccess build() {
            return new BitmojiKitSnapchatLinkSuccess(this.bitmoji_kit_event_base, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }
    }

    private static final class ProtoAdapter_BitmojiKitSnapchatLinkSuccess extends ProtoAdapter<BitmojiKitSnapchatLinkSuccess> {
        public ProtoAdapter_BitmojiKitSnapchatLinkSuccess() {
            super(FieldEncoding.LENGTH_DELIMITED, BitmojiKitSnapchatLinkSuccess.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BitmojiKitSnapchatLinkSuccess decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L9;
            if (r3 != 1) goto L7;
            r0.bitmoji_kit_event_base(BitmojiKitEventBase.ADAPTER.decode(r7));
            goto L3
        L7:
            FieldEncoding r4 = r7.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r7));
            goto L3
        L9:
            r7.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ BitmojiKitSnapchatLinkSuccess decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, BitmojiKitSnapchatLinkSuccess r5) throws IOException {
            BitmojiKitEventBase.ADAPTER.encodeWithTag(r4, 1, r5.bitmoji_kit_event_base);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, BitmojiKitSnapchatLinkSuccess r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(BitmojiKitSnapchatLinkSuccess r4) {
            return BitmojiKitEventBase.ADAPTER.encodedSizeWithTag(1, r4.bitmoji_kit_event_base) + r4.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(BitmojiKitSnapchatLinkSuccess r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public BitmojiKitSnapchatLinkSuccess redact2(BitmojiKitSnapchatLinkSuccess r3) {
            Builder r4 = r3.newBuilder();
            BitmojiKitEventBase r0 = r4.bitmoji_kit_event_base;
            if (r0 == null) goto L5;
            r4.bitmoji_kit_event_base = BitmojiKitEventBase.ADAPTER.redact(r0);
        L5:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ BitmojiKitSnapchatLinkSuccess redact(BitmojiKitSnapchatLinkSuccess r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_BitmojiKitSnapchatLinkSuccess();
    }

    public BitmojiKitSnapchatLinkSuccess(BitmojiKitEventBase r2) {
        this(r2, ByteString.EMPTY);
    }

    public BitmojiKitSnapchatLinkSuccess(BitmojiKitEventBase r2, ByteString r3) {
        super(ADAPTER, r3);
        this.bitmoji_kit_event_base = r2;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BitmojiKitSnapchatLinkSuccess) == true) goto L8;
        return false;
    L8:
        BitmojiKitSnapchatLinkSuccess r6 = (BitmojiKitSnapchatLinkSuccess) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.bitmoji_kit_event_base, r6.bitmoji_kit_event_base) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        BitmojiKitEventBase r2 = this.bitmoji_kit_event_base;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.bitmoji_kit_event_base = this.bitmoji_kit_event_base;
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
        if (this.bitmoji_kit_event_base == null) goto L5;
        r0.append(", bitmoji_kit_event_base=");
        r0.append(this.bitmoji_kit_event_base);
    L5:
        StringBuilder r1 = r0.replace(0, 2, "BitmojiKitSnapchatLinkSuccess{");
        r1.append('}');
        return r1.toString();
    }
}
