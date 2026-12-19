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
public final class ServerEventBatch extends Message<ServerEventBatch, Builder> {
    public static final ProtoAdapter<ServerEventBatch> ADAPTER = null;
    public static final Long DEFAULT_MAX_SEQUENCE_ID_ON_INSTANCE = null;
    public static final Double DEFAULT_SERVER_UPLOAD_TS = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 3)
    public final Long max_sequence_id_on_instance;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.ServerEvent#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<ServerEvent> server_events;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 1)
    public final Double server_upload_ts;

    public static final class Builder extends Message.Builder<ServerEventBatch, Builder> {
        public Long max_sequence_id_on_instance;
        public List<ServerEvent> server_events;
        public Double server_upload_ts;

        public Builder() {
            this.server_events = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerEventBatch build() {
            return new ServerEventBatch(this.server_upload_ts, this.max_sequence_id_on_instance, this.server_events, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder max_sequence_id_on_instance(Long r1) {
            this.max_sequence_id_on_instance = r1;
            return this;
        }

        public Builder server_events(List<ServerEvent> r1) {
            Internal.checkElementsNotNull(r1);
            this.server_events = r1;
            return this;
        }

        public Builder server_upload_ts(Double r1) {
            this.server_upload_ts = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_ServerEventBatch extends ProtoAdapter<ServerEventBatch> {
        public ProtoAdapter_ServerEventBatch() {
            super(FieldEncoding.LENGTH_DELIMITED, ServerEventBatch.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ServerEventBatch decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L15;
            if (r3 != 1) goto L8;
            r0.server_upload_ts(ProtoAdapter.DOUBLE.decode(r7));
            goto L3
        L8:
            if (r3 != 3) goto L10;
            r0.max_sequence_id_on_instance(ProtoAdapter.UINT64.decode(r7));
            goto L3
        L10:
            if (r3 != 4) goto L11;
            r0.server_events.add(ServerEvent.ADAPTER.decode(r7));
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
        public /* bridge */ /* synthetic */ ServerEventBatch decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, ServerEventBatch r5) throws IOException {
            ProtoAdapter.DOUBLE.encodeWithTag(r4, 1, r5.server_upload_ts);
            ProtoAdapter.UINT64.encodeWithTag(r4, 3, r5.max_sequence_id_on_instance);
            ServerEvent.ADAPTER.asRepeated().encodeWithTag(r4, 4, r5.server_events);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, ServerEventBatch r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(ServerEventBatch r5) {
            return ((ProtoAdapter.DOUBLE.encodedSizeWithTag(1, r5.server_upload_ts) + ProtoAdapter.UINT64.encodedSizeWithTag(3, r5.max_sequence_id_on_instance)) + ServerEvent.ADAPTER.asRepeated().encodedSizeWithTag(4, r5.server_events)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(ServerEventBatch r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public ServerEventBatch redact2(ServerEventBatch r3) {
            Builder r4 = r3.newBuilder();
            Internal.redactElements(r4.server_events, ServerEvent.ADAPTER);
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ ServerEventBatch redact(ServerEventBatch r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_ServerEventBatch();
        DEFAULT_SERVER_UPLOAD_TS = Double.valueOf(0.0d);
        DEFAULT_MAX_SEQUENCE_ID_ON_INSTANCE = 0L;
    }

    public ServerEventBatch(Double r2, Long r3, List<ServerEvent> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ServerEventBatch(Double r2, Long r3, List<ServerEvent> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.server_upload_ts = r2;
        this.max_sequence_id_on_instance = r3;
        this.server_events = Internal.immutableCopyOf("server_events", r4);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerEventBatch) == true) goto L8;
        return false;
    L8:
        ServerEventBatch r6 = (ServerEventBatch) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.server_upload_ts, r6.server_upload_ts) == false) goto L17;
        if (Internal.equals(this.max_sequence_id_on_instance, r6.max_sequence_id_on_instance) == false) goto L17;
        if (this.server_events.equals(r6.server_events) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Double r2 = this.server_upload_ts;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.max_sequence_id_on_instance;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.server_events.hashCode();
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
        r0.server_upload_ts = this.server_upload_ts;
        r0.max_sequence_id_on_instance = this.max_sequence_id_on_instance;
        r0.server_events = Internal.copyOf("server_events", this.server_events);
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
        if (this.server_upload_ts == null) goto L6;
        r0.append(", server_upload_ts=");
        r0.append(this.server_upload_ts);
    L6:
        if (this.max_sequence_id_on_instance == null) goto L9;
        r0.append(", max_sequence_id_on_instance=");
        r0.append(this.max_sequence_id_on_instance);
    L9:
        if (this.server_events.isEmpty() == true) goto L11;
        r0.append(", server_events=");
        r0.append(this.server_events);
    L11:
        StringBuilder r1 = r0.replace(0, 2, "ServerEventBatch{");
        r1.append('}');
        return r1.toString();
    }
}
