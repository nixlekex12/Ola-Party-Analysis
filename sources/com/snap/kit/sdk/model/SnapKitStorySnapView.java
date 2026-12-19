package com.snap.kit.sdk.model;

import com.snapchat.kit.sdk.core.metrics.model.Timestamp;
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
public final class SnapKitStorySnapView extends Message<SnapKitStorySnapView, Builder> {
    public static final ProtoAdapter<SnapKitStorySnapView> ADAPTER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.google.protobuf.Timestamp#ADAPTER", tag = 1)
    public final Timestamp client_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String owner_external_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String snap_id;

    public static final class Builder extends Message.Builder<SnapKitStorySnapView, Builder> {
        public Timestamp client_timestamp;
        public String owner_external_id;
        public String snap_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public SnapKitStorySnapView build() {
            return new SnapKitStorySnapView(this.client_timestamp, this.snap_id, this.owner_external_id, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder client_timestamp(Timestamp r1) {
            this.client_timestamp = r1;
            return this;
        }

        public Builder owner_external_id(String r1) {
            this.owner_external_id = r1;
            return this;
        }

        public Builder snap_id(String r1) {
            this.snap_id = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_SnapKitStorySnapView extends ProtoAdapter<SnapKitStorySnapView> {
        public ProtoAdapter_SnapKitStorySnapView() {
            super(FieldEncoding.LENGTH_DELIMITED, SnapKitStorySnapView.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SnapKitStorySnapView decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L15;
            if (r3 != 1) goto L8;
            r0.client_timestamp(Timestamp.ADAPTER.decode(r7));
            goto L3
        L8:
            if (r3 != 2) goto L10;
            r0.snap_id(ProtoAdapter.STRING.decode(r7));
            goto L3
        L10:
            if (r3 != 3) goto L11;
            r0.owner_external_id(ProtoAdapter.STRING.decode(r7));
            goto L3
        L11:
            FieldEncoding r4 = r7.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r7));
            goto L3
        L15:
            r7.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ SnapKitStorySnapView decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, SnapKitStorySnapView r5) throws IOException {
            Timestamp.ADAPTER.encodeWithTag(r4, 1, r5.client_timestamp);
            ProtoAdapter<String> r0 = ProtoAdapter.STRING;
            r0.encodeWithTag(r4, 2, r5.snap_id);
            r0.encodeWithTag(r4, 3, r5.owner_external_id);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, SnapKitStorySnapView r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(SnapKitStorySnapView r5) {
            int r0 = Timestamp.ADAPTER.encodedSizeWithTag(1, r5.client_timestamp);
            ProtoAdapter<String> r1 = ProtoAdapter.STRING;
            return ((r0 + r1.encodedSizeWithTag(2, r5.snap_id)) + r1.encodedSizeWithTag(3, r5.owner_external_id)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(SnapKitStorySnapView r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public SnapKitStorySnapView redact2(SnapKitStorySnapView r3) {
            Builder r4 = r3.newBuilder();
            Timestamp r0 = r4.client_timestamp;
            if (r0 == null) goto L5;
            r4.client_timestamp = Timestamp.ADAPTER.redact(r0);
        L5:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ SnapKitStorySnapView redact(SnapKitStorySnapView r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_SnapKitStorySnapView();
    }

    public SnapKitStorySnapView(Timestamp r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SnapKitStorySnapView(Timestamp r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.client_timestamp = r2;
        this.snap_id = r3;
        this.owner_external_id = r4;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SnapKitStorySnapView) == true) goto L8;
        return false;
    L8:
        SnapKitStorySnapView r6 = (SnapKitStorySnapView) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.client_timestamp, r6.client_timestamp) == false) goto L17;
        if (Internal.equals(this.snap_id, r6.snap_id) == false) goto L17;
        if (Internal.equals(this.owner_external_id, r6.owner_external_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Timestamp r2 = this.client_timestamp;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.snap_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.owner_external_id;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.client_timestamp = this.client_timestamp;
        r0.snap_id = this.snap_id;
        r0.owner_external_id = this.owner_external_id;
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
        if (this.client_timestamp == null) goto L6;
        r0.append(", client_timestamp=");
        r0.append(this.client_timestamp);
    L6:
        if (this.snap_id == null) goto L9;
        r0.append(", snap_id=");
        r0.append(this.snap_id);
    L9:
        if (this.owner_external_id == null) goto L11;
        r0.append(", owner_external_id=");
        r0.append(this.owner_external_id);
    L11:
        StringBuilder r1 = r0.replace(0, 2, "SnapKitStorySnapView{");
        r1.append('}');
        return r1.toString();
    }
}
