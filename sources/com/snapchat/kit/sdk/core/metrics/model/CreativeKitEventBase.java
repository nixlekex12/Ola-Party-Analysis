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
public final class CreativeKitEventBase extends Message<CreativeKitEventBase, Builder> {
    public static final ProtoAdapter<CreativeKitEventBase> ADAPTER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.KitEventBase#ADAPTER", tag = 1)
    public final KitEventBase kit_event_base;

    public static final class Builder extends Message.Builder<CreativeKitEventBase, Builder> {
        public KitEventBase kit_event_base;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public CreativeKitEventBase build() {
            return new CreativeKitEventBase(this.kit_event_base, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder kit_event_base(KitEventBase r1) {
            this.kit_event_base = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_CreativeKitEventBase extends ProtoAdapter<CreativeKitEventBase> {
        public ProtoAdapter_CreativeKitEventBase() {
            super(FieldEncoding.LENGTH_DELIMITED, CreativeKitEventBase.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CreativeKitEventBase decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L9;
            if (r3 != 1) goto L7;
            r0.kit_event_base(KitEventBase.ADAPTER.decode(r7));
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
        public /* bridge */ /* synthetic */ CreativeKitEventBase decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, CreativeKitEventBase r5) throws IOException {
            KitEventBase.ADAPTER.encodeWithTag(r4, 1, r5.kit_event_base);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, CreativeKitEventBase r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(CreativeKitEventBase r4) {
            return KitEventBase.ADAPTER.encodedSizeWithTag(1, r4.kit_event_base) + r4.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(CreativeKitEventBase r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public CreativeKitEventBase redact2(CreativeKitEventBase r3) {
            Builder r4 = r3.newBuilder();
            KitEventBase r0 = r4.kit_event_base;
            if (r0 == null) goto L5;
            r4.kit_event_base = KitEventBase.ADAPTER.redact(r0);
        L5:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ CreativeKitEventBase redact(CreativeKitEventBase r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_CreativeKitEventBase();
    }

    public CreativeKitEventBase(KitEventBase r2) {
        this(r2, ByteString.EMPTY);
    }

    public CreativeKitEventBase(KitEventBase r2, ByteString r3) {
        super(ADAPTER, r3);
        this.kit_event_base = r2;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreativeKitEventBase) == true) goto L8;
        return false;
    L8:
        CreativeKitEventBase r6 = (CreativeKitEventBase) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.kit_event_base, r6.kit_event_base) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        KitEventBase r2 = this.kit_event_base;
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
        r0.kit_event_base = this.kit_event_base;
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
        if (this.kit_event_base == null) goto L5;
        r0.append(", kit_event_base=");
        r0.append(this.kit_event_base);
    L5:
        StringBuilder r1 = r0.replace(0, 2, "CreativeKitEventBase{");
        r1.append('}');
        return r1.toString();
    }
}
