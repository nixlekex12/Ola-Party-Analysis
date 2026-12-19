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
public final class Metrics extends Message<Metrics, Builder> {
    public static final ProtoAdapter<Metrics> ADAPTER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.CounterMetric#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<CounterMetric> counters;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.LevelMetric#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<LevelMetric> levels;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.TimerMetric#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<TimerMetric> timers;

    public static final class Builder extends Message.Builder<Metrics, Builder> {
        public List<CounterMetric> counters;
        public List<LevelMetric> levels;
        public List<TimerMetric> timers;

        public Builder() {
            this.counters = Internal.newMutableList();
            this.timers = Internal.newMutableList();
            this.levels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public Metrics build() {
            return new Metrics(this.counters, this.timers, this.levels, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder counters(List<CounterMetric> r1) {
            Internal.checkElementsNotNull(r1);
            this.counters = r1;
            return this;
        }

        public Builder levels(List<LevelMetric> r1) {
            Internal.checkElementsNotNull(r1);
            this.levels = r1;
            return this;
        }

        public Builder timers(List<TimerMetric> r1) {
            Internal.checkElementsNotNull(r1);
            this.timers = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_Metrics extends ProtoAdapter<Metrics> {
        public ProtoAdapter_Metrics() {
            super(FieldEncoding.LENGTH_DELIMITED, Metrics.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Metrics decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L16;
            if (r3 == 1) goto L14;
            if (r3 == 2) goto L13;
            if (r3 != 3) goto L11;
            List r4 = r0.levels;
            ProtoAdapter r5 = LevelMetric.ADAPTER;
        L15:
            r4.add(r5.decode(r7));
            goto L3
        L11:
            FieldEncoding r6 = r7.peekFieldEncoding();
            r0.addUnknownField(r3, r6, r6.rawProtoAdapter().decode(r7));
            goto L3
        L13:
            r4 = r0.timers;
            r5 = TimerMetric.ADAPTER;
            goto L15
        L14:
            r4 = r0.counters;
            r5 = CounterMetric.ADAPTER;
            goto L15
        L16:
            r7.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ Metrics decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, Metrics r5) throws IOException {
            CounterMetric.ADAPTER.asRepeated().encodeWithTag(r4, 1, r5.counters);
            TimerMetric.ADAPTER.asRepeated().encodeWithTag(r4, 2, r5.timers);
            LevelMetric.ADAPTER.asRepeated().encodeWithTag(r4, 3, r5.levels);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, Metrics r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(Metrics r5) {
            return ((CounterMetric.ADAPTER.asRepeated().encodedSizeWithTag(1, r5.counters) + TimerMetric.ADAPTER.asRepeated().encodedSizeWithTag(2, r5.timers)) + LevelMetric.ADAPTER.asRepeated().encodedSizeWithTag(3, r5.levels)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(Metrics r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public Metrics redact2(Metrics r3) {
            Builder r4 = r3.newBuilder();
            Internal.redactElements(r4.counters, CounterMetric.ADAPTER);
            Internal.redactElements(r4.timers, TimerMetric.ADAPTER);
            Internal.redactElements(r4.levels, LevelMetric.ADAPTER);
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ Metrics redact(Metrics r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_Metrics();
    }

    public Metrics(List<CounterMetric> r2, List<TimerMetric> r3, List<LevelMetric> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public Metrics(List<CounterMetric> r2, List<TimerMetric> r3, List<LevelMetric> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.counters = Internal.immutableCopyOf("counters", r2);
        this.timers = Internal.immutableCopyOf("timers", r3);
        this.levels = Internal.immutableCopyOf("levels", r4);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Metrics) == true) goto L8;
        return false;
    L8:
        Metrics r6 = (Metrics) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.counters.equals(r6.counters) == false) goto L17;
        if (this.timers.equals(r6.timers) == false) goto L17;
        if (this.levels.equals(r6.levels) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (((((unknownFields().hashCode() * 37) + this.counters.hashCode()) * 37) + this.timers.hashCode()) * 37) + this.levels.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.counters = Internal.copyOf("counters", this.counters);
        r0.timers = Internal.copyOf("timers", this.timers);
        r0.levels = Internal.copyOf("levels", this.levels);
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
        if (this.counters.isEmpty() == true) goto L6;
        r0.append(", counters=");
        r0.append(this.counters);
    L6:
        if (this.timers.isEmpty() == true) goto L9;
        r0.append(", timers=");
        r0.append(this.timers);
    L9:
        if (this.levels.isEmpty() == true) goto L11;
        r0.append(", levels=");
        r0.append(this.levels);
    L11:
        StringBuilder r1 = r0.replace(0, 2, "Metrics{");
        r1.append('}');
        return r1.toString();
    }
}
