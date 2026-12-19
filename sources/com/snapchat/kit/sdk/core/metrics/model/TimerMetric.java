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
public final class TimerMetric extends Message<TimerMetric, Builder> {
    public static final ProtoAdapter<TimerMetric> ADAPTER = null;
    public static final Long DEFAULT_LATENCY_MILLIS = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long latency_millis;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String name;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.Timestamp#ADAPTER", tag = 2)
    public final Timestamp timestamp;

    public static final class Builder extends Message.Builder<TimerMetric, Builder> {
        public Long latency_millis;
        public String name;
        public Timestamp timestamp;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public TimerMetric build() {
            return new TimerMetric(this.name, this.timestamp, this.latency_millis, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder latency_millis(Long r1) {
            this.latency_millis = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder timestamp(Timestamp r1) {
            this.timestamp = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_TimerMetric extends ProtoAdapter<TimerMetric> {
        public ProtoAdapter_TimerMetric() {
            super(FieldEncoding.LENGTH_DELIMITED, TimerMetric.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TimerMetric decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L15;
            if (r3 != 1) goto L8;
            r0.name(ProtoAdapter.STRING.decode(r7));
            goto L3
        L8:
            if (r3 != 2) goto L10;
            r0.timestamp(Timestamp.ADAPTER.decode(r7));
            goto L3
        L10:
            if (r3 != 3) goto L11;
            r0.latency_millis(ProtoAdapter.INT64.decode(r7));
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
        public /* bridge */ /* synthetic */ TimerMetric decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, TimerMetric r5) throws IOException {
            ProtoAdapter.STRING.encodeWithTag(r4, 1, r5.name);
            Timestamp.ADAPTER.encodeWithTag(r4, 2, r5.timestamp);
            ProtoAdapter.INT64.encodeWithTag(r4, 3, r5.latency_millis);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, TimerMetric r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(TimerMetric r5) {
            return ((ProtoAdapter.STRING.encodedSizeWithTag(1, r5.name) + Timestamp.ADAPTER.encodedSizeWithTag(2, r5.timestamp)) + ProtoAdapter.INT64.encodedSizeWithTag(3, r5.latency_millis)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(TimerMetric r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public TimerMetric redact2(TimerMetric r3) {
            Builder r4 = r3.newBuilder();
            Timestamp r0 = r4.timestamp;
            if (r0 == null) goto L5;
            r4.timestamp = Timestamp.ADAPTER.redact(r0);
        L5:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ TimerMetric redact(TimerMetric r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_TimerMetric();
        DEFAULT_LATENCY_MILLIS = 0L;
    }

    public TimerMetric(String r2, Timestamp r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TimerMetric(String r2, Timestamp r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.name = r2;
        this.timestamp = r3;
        this.latency_millis = r4;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TimerMetric) == true) goto L8;
        return false;
    L8:
        TimerMetric r6 = (TimerMetric) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.name, r6.name) == false) goto L17;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L17;
        if (Internal.equals(this.latency_millis, r6.latency_millis) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Timestamp r6 = this.timestamp;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.latency_millis;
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
        r0.name = this.name;
        r0.timestamp = this.timestamp;
        r0.latency_millis = this.latency_millis;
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
        if (this.name == null) goto L6;
        r0.append(", name=");
        r0.append(this.name);
    L6:
        if (this.timestamp == null) goto L9;
        r0.append(", timestamp=");
        r0.append(this.timestamp);
    L9:
        if (this.latency_millis == null) goto L11;
        r0.append(", latency_millis=");
        r0.append(this.latency_millis);
    L11:
        StringBuilder r1 = r0.replace(0, 2, "TimerMetric{");
        r1.append('}');
        return r1.toString();
    }
}
