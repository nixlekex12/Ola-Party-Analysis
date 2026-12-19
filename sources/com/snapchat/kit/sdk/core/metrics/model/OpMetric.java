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
public final class OpMetric extends Message<OpMetric, Builder> {
    public static final ProtoAdapter<OpMetric> ADAPTER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.CounterMetric#ADAPTER", tag = 1)
    public final CounterMetric counter_metric;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.LevelMetric#ADAPTER", tag = 3)
    public final LevelMetric level_metric;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.TimerMetric#ADAPTER", tag = 2)
    public final TimerMetric timer_metric;

    public static final class Builder extends Message.Builder<OpMetric, Builder> {
        public CounterMetric counter_metric;
        public LevelMetric level_metric;
        public TimerMetric timer_metric;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public OpMetric build() {
            return new OpMetric(this.counter_metric, this.timer_metric, this.level_metric, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder counter_metric(CounterMetric r1) {
            this.counter_metric = r1;
            this.timer_metric = null;
            this.level_metric = null;
            return this;
        }

        public Builder level_metric(LevelMetric r1) {
            this.level_metric = r1;
            this.counter_metric = null;
            this.timer_metric = null;
            return this;
        }

        public Builder timer_metric(TimerMetric r1) {
            this.timer_metric = r1;
            this.counter_metric = null;
            this.level_metric = null;
            return this;
        }
    }

    private static final class ProtoAdapter_OpMetric extends ProtoAdapter<OpMetric> {
        public ProtoAdapter_OpMetric() {
            super(FieldEncoding.LENGTH_DELIMITED, OpMetric.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public OpMetric decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L15;
            if (r3 != 1) goto L8;
            r0.counter_metric(CounterMetric.ADAPTER.decode(r7));
            goto L3
        L8:
            if (r3 != 2) goto L10;
            r0.timer_metric(TimerMetric.ADAPTER.decode(r7));
            goto L3
        L10:
            if (r3 != 3) goto L11;
            r0.level_metric(LevelMetric.ADAPTER.decode(r7));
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
        public /* bridge */ /* synthetic */ OpMetric decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, OpMetric r5) throws IOException {
            CounterMetric.ADAPTER.encodeWithTag(r4, 1, r5.counter_metric);
            TimerMetric.ADAPTER.encodeWithTag(r4, 2, r5.timer_metric);
            LevelMetric.ADAPTER.encodeWithTag(r4, 3, r5.level_metric);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, OpMetric r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(OpMetric r5) {
            return ((CounterMetric.ADAPTER.encodedSizeWithTag(1, r5.counter_metric) + TimerMetric.ADAPTER.encodedSizeWithTag(2, r5.timer_metric)) + LevelMetric.ADAPTER.encodedSizeWithTag(3, r5.level_metric)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(OpMetric r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public OpMetric redact2(OpMetric r3) {
            Builder r4 = r3.newBuilder();
            CounterMetric r0 = r4.counter_metric;
            if (r0 == null) goto L5;
            r4.counter_metric = CounterMetric.ADAPTER.redact(r0);
        L5:
            TimerMetric r1 = r4.timer_metric;
            if (r1 == null) goto L8;
            r4.timer_metric = TimerMetric.ADAPTER.redact(r1);
        L8:
            LevelMetric r2 = r4.level_metric;
            if (r2 == null) goto L11;
            r4.level_metric = LevelMetric.ADAPTER.redact(r2);
        L11:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ OpMetric redact(OpMetric r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_OpMetric();
    }

    public OpMetric(CounterMetric r2, TimerMetric r3, LevelMetric r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public OpMetric(CounterMetric r2, TimerMetric r3, LevelMetric r4, ByteString r5) {
        super(ADAPTER, r5);
        if (Internal.countNonNull(r2, r3, r4) > 1) goto L7;
        this.counter_metric = r2;
        this.timer_metric = r3;
        this.level_metric = r4;
        return;
    L7:
        throw new IllegalArgumentException("at most one of counter_metric, timer_metric, level_metric may be non-null");
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OpMetric) == true) goto L8;
        return false;
    L8:
        OpMetric r6 = (OpMetric) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.counter_metric, r6.counter_metric) == false) goto L17;
        if (Internal.equals(this.timer_metric, r6.timer_metric) == false) goto L17;
        if (Internal.equals(this.level_metric, r6.level_metric) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        CounterMetric r2 = this.counter_metric;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        TimerMetric r6 = this.timer_metric;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        LevelMetric r9 = this.level_metric;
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
        r0.counter_metric = this.counter_metric;
        r0.timer_metric = this.timer_metric;
        r0.level_metric = this.level_metric;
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
        if (this.counter_metric == null) goto L6;
        r0.append(", counter_metric=");
        r0.append(this.counter_metric);
    L6:
        if (this.timer_metric == null) goto L9;
        r0.append(", timer_metric=");
        r0.append(this.timer_metric);
    L9:
        if (this.level_metric == null) goto L11;
        r0.append(", level_metric=");
        r0.append(this.level_metric);
    L11:
        StringBuilder r1 = r0.replace(0, 2, "OpMetric{");
        r1.append('}');
        return r1.toString();
    }
}
