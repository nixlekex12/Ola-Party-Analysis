package com.snapchat.kit.sdk.core.metrics.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class BitmojiKitSearch extends Message<BitmojiKitSearch, Builder> {
    public static final ProtoAdapter<BitmojiKitSearch> ADAPTER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitEventBase#ADAPTER", tag = 1)
    public final BitmojiKitEventBase bitmoji_kit_event_base;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitSearchTerm#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<BitmojiKitSearchTerm> search_terms;

    public static final class Builder extends Message.Builder<BitmojiKitSearch, Builder> {
        public BitmojiKitEventBase bitmoji_kit_event_base;
        public List<BitmojiKitSearchTerm> search_terms;

        public Builder() {
            this.search_terms = Internal.newMutableList();
        }

        public Builder bitmoji_kit_event_base(BitmojiKitEventBase r1) {
            this.bitmoji_kit_event_base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BitmojiKitSearch build() {
            return new BitmojiKitSearch(this.bitmoji_kit_event_base, this.search_terms, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder search_terms(List<BitmojiKitSearchTerm> r1) {
            Internal.checkElementsNotNull(r1);
            this.search_terms = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_BitmojiKitSearch extends ProtoAdapter<BitmojiKitSearch> {
        public ProtoAdapter_BitmojiKitSearch() {
            super(FieldEncoding.LENGTH_DELIMITED, BitmojiKitSearch.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BitmojiKitSearch decode(ProtoReader r7) throws IOException {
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
            r0.search_terms.add(BitmojiKitSearchTerm.ADAPTER.decode(r7));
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
        public /* bridge */ /* synthetic */ BitmojiKitSearch decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, BitmojiKitSearch r5) throws IOException {
            BitmojiKitEventBase.ADAPTER.encodeWithTag(r4, 1, r5.bitmoji_kit_event_base);
            BitmojiKitSearchTerm.ADAPTER.asRepeated().encodeWithTag(r4, 2, r5.search_terms);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, BitmojiKitSearch r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(BitmojiKitSearch r5) {
            return (BitmojiKitEventBase.ADAPTER.encodedSizeWithTag(1, r5.bitmoji_kit_event_base) + BitmojiKitSearchTerm.ADAPTER.asRepeated().encodedSizeWithTag(2, r5.search_terms)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(BitmojiKitSearch r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public BitmojiKitSearch redact2(BitmojiKitSearch r3) {
            Builder r4 = r3.newBuilder();
            BitmojiKitEventBase r0 = r4.bitmoji_kit_event_base;
            if (r0 == null) goto L5;
            r4.bitmoji_kit_event_base = BitmojiKitEventBase.ADAPTER.redact(r0);
        L5:
            Internal.redactElements(r4.search_terms, BitmojiKitSearchTerm.ADAPTER);
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ BitmojiKitSearch redact(BitmojiKitSearch r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_BitmojiKitSearch();
    }

    public BitmojiKitSearch(BitmojiKitEventBase r2, List<BitmojiKitSearchTerm> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BitmojiKitSearch(BitmojiKitEventBase r2, List<BitmojiKitSearchTerm> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.bitmoji_kit_event_base = r2;
        this.search_terms = Internal.immutableCopyOf("search_terms", r3);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BitmojiKitSearch) == true) goto L8;
        return false;
    L8:
        BitmojiKitSearch r6 = (BitmojiKitSearch) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.bitmoji_kit_event_base, r6.bitmoji_kit_event_base) == false) goto L15;
        if (this.search_terms.equals(r6.search_terms) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.search_terms.hashCode();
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
        r0.search_terms = Internal.copyOf("search_terms", this.search_terms);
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
        if (this.search_terms.isEmpty() == true) goto L8;
        r0.append(", search_terms=");
        r0.append(this.search_terms);
    L8:
        StringBuilder r1 = r0.replace(0, 2, "BitmojiKitSearch{");
        r1.append('}');
        return r1.toString();
    }
}
