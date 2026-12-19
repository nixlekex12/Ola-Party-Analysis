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
public final class BitmojiKitPermissionUpdate extends Message<BitmojiKitPermissionUpdate, Builder> {
    public static final ProtoAdapter<BitmojiKitPermissionUpdate> ADAPTER = null;
    public static final BitmojiKitPermissionUpdateStatus DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitEventBase#ADAPTER", tag = 1)
    public final BitmojiKitEventBase bitmoji_kit_event_base;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitPermissionUpdateStatus#ADAPTER", tag = 2)
    public final BitmojiKitPermissionUpdateStatus status;

    public static final class Builder extends Message.Builder<BitmojiKitPermissionUpdate, Builder> {
        public BitmojiKitEventBase bitmoji_kit_event_base;
        public BitmojiKitPermissionUpdateStatus status;

        public Builder() {
        }

        public Builder bitmoji_kit_event_base(BitmojiKitEventBase r1) {
            this.bitmoji_kit_event_base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BitmojiKitPermissionUpdate build() {
            return new BitmojiKitPermissionUpdate(this.bitmoji_kit_event_base, this.status, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder status(BitmojiKitPermissionUpdateStatus r1) {
            this.status = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_BitmojiKitPermissionUpdate extends ProtoAdapter<BitmojiKitPermissionUpdate> {
        public ProtoAdapter_BitmojiKitPermissionUpdate() {
            super(FieldEncoding.LENGTH_DELIMITED, BitmojiKitPermissionUpdate.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BitmojiKitPermissionUpdate decode(ProtoReader r9) throws IOException {
            Builder r0 = new Builder();
            long r1 = r9.beginMessage();
        L3:
            int r3 = r9.nextTag();
            if (r3 == (-1)) goto L15;
            if (r3 != 1) goto L8;
            r0.bitmoji_kit_event_base(BitmojiKitEventBase.ADAPTER.decode(r9));
            goto L3
        L8:
            if (r3 != 2) goto L9;
            r0.status(BitmojiKitPermissionUpdateStatus.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L12
        L12:
            e = move-exception;
            r0.addUnknownField(r3, FieldEncoding.VARINT, Long.valueOf(e.value));
            goto L3
        L9:
            FieldEncoding r4 = r9.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r9));
            goto L3
        L15:
            r9.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ BitmojiKitPermissionUpdate decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, BitmojiKitPermissionUpdate r5) throws IOException {
            BitmojiKitEventBase.ADAPTER.encodeWithTag(r4, 1, r5.bitmoji_kit_event_base);
            BitmojiKitPermissionUpdateStatus.ADAPTER.encodeWithTag(r4, 2, r5.status);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, BitmojiKitPermissionUpdate r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(BitmojiKitPermissionUpdate r5) {
            return (BitmojiKitEventBase.ADAPTER.encodedSizeWithTag(1, r5.bitmoji_kit_event_base) + BitmojiKitPermissionUpdateStatus.ADAPTER.encodedSizeWithTag(2, r5.status)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(BitmojiKitPermissionUpdate r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public BitmojiKitPermissionUpdate redact2(BitmojiKitPermissionUpdate r3) {
            Builder r4 = r3.newBuilder();
            BitmojiKitEventBase r0 = r4.bitmoji_kit_event_base;
            if (r0 == null) goto L5;
            r4.bitmoji_kit_event_base = BitmojiKitEventBase.ADAPTER.redact(r0);
        L5:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ BitmojiKitPermissionUpdate redact(BitmojiKitPermissionUpdate r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_BitmojiKitPermissionUpdate();
        DEFAULT_STATUS = BitmojiKitPermissionUpdateStatus.UNKNOWN_BITMOJI_KIT_PERMISSION_UPDATE_STATUS;
    }

    public BitmojiKitPermissionUpdate(BitmojiKitEventBase r2, BitmojiKitPermissionUpdateStatus r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BitmojiKitPermissionUpdate(BitmojiKitEventBase r2, BitmojiKitPermissionUpdateStatus r3, ByteString r4) {
        super(ADAPTER, r4);
        this.bitmoji_kit_event_base = r2;
        this.status = r3;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BitmojiKitPermissionUpdate) == true) goto L8;
        return false;
    L8:
        BitmojiKitPermissionUpdate r6 = (BitmojiKitPermissionUpdate) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.bitmoji_kit_event_base, r6.bitmoji_kit_event_base) == false) goto L15;
        if (Internal.equals(this.status, r6.status) == false) goto L15;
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
        BitmojiKitPermissionUpdateStatus r6 = this.status;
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
        r0.status = this.status;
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
        if (this.status == null) goto L8;
        r0.append(", status=");
        r0.append(this.status);
    L8:
        StringBuilder r1 = r0.replace(0, 2, "BitmojiKitPermissionUpdate{");
        r1.append('}');
        return r1.toString();
    }
}
