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
public final class CreativeKitShareComplete extends Message<CreativeKitShareComplete, Builder> {
    public static final ProtoAdapter<CreativeKitShareComplete> ADAPTER = null;
    public static final Boolean DEFAULT_IS_SUCCESS = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.CreativeKitEventBase#ADAPTER", tag = 1)
    public final CreativeKitEventBase creative_kit_event_base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_success;

    public static final class Builder extends Message.Builder<CreativeKitShareComplete, Builder> {
        public CreativeKitEventBase creative_kit_event_base;
        public Boolean is_success;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public CreativeKitShareComplete build() {
            return new CreativeKitShareComplete(this.creative_kit_event_base, this.is_success, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder creative_kit_event_base(CreativeKitEventBase r1) {
            this.creative_kit_event_base = r1;
            return this;
        }

        public Builder is_success(Boolean r1) {
            this.is_success = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_CreativeKitShareComplete extends ProtoAdapter<CreativeKitShareComplete> {
        public ProtoAdapter_CreativeKitShareComplete() {
            super(FieldEncoding.LENGTH_DELIMITED, CreativeKitShareComplete.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CreativeKitShareComplete decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L12;
            if (r3 != 1) goto L8;
            r0.creative_kit_event_base(CreativeKitEventBase.ADAPTER.decode(r7));
            goto L3
        L8:
            if (r3 != 2) goto L9;
            r0.is_success(ProtoAdapter.BOOL.decode(r7));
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
        public /* bridge */ /* synthetic */ CreativeKitShareComplete decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, CreativeKitShareComplete r5) throws IOException {
            CreativeKitEventBase.ADAPTER.encodeWithTag(r4, 1, r5.creative_kit_event_base);
            ProtoAdapter.BOOL.encodeWithTag(r4, 2, r5.is_success);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, CreativeKitShareComplete r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(CreativeKitShareComplete r5) {
            return (CreativeKitEventBase.ADAPTER.encodedSizeWithTag(1, r5.creative_kit_event_base) + ProtoAdapter.BOOL.encodedSizeWithTag(2, r5.is_success)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(CreativeKitShareComplete r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public CreativeKitShareComplete redact2(CreativeKitShareComplete r3) {
            Builder r4 = r3.newBuilder();
            CreativeKitEventBase r0 = r4.creative_kit_event_base;
            if (r0 == null) goto L5;
            r4.creative_kit_event_base = CreativeKitEventBase.ADAPTER.redact(r0);
        L5:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ CreativeKitShareComplete redact(CreativeKitShareComplete r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_CreativeKitShareComplete();
        DEFAULT_IS_SUCCESS = Boolean.FALSE;
    }

    public CreativeKitShareComplete(CreativeKitEventBase r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CreativeKitShareComplete(CreativeKitEventBase r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.creative_kit_event_base = r2;
        this.is_success = r3;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreativeKitShareComplete) == true) goto L8;
        return false;
    L8:
        CreativeKitShareComplete r6 = (CreativeKitShareComplete) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.creative_kit_event_base, r6.creative_kit_event_base) == false) goto L15;
        if (Internal.equals(this.is_success, r6.is_success) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        CreativeKitEventBase r2 = this.creative_kit_event_base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_success;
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
        r0.creative_kit_event_base = this.creative_kit_event_base;
        r0.is_success = this.is_success;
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
        if (this.creative_kit_event_base == null) goto L6;
        r0.append(", creative_kit_event_base=");
        r0.append(this.creative_kit_event_base);
    L6:
        if (this.is_success == null) goto L8;
        r0.append(", is_success=");
        r0.append(this.is_success);
    L8:
        StringBuilder r1 = r0.replace(0, 2, "CreativeKitShareComplete{");
        r1.append('}');
        return r1.toString();
    }
}
