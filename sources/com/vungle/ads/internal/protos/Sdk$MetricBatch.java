package com.vungle.ads.internal.protos;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.i;
import com.google.protobuf.o;
import com.google.protobuf.v0;
import com.google.protobuf.x;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Sdk$MetricBatch extends GeneratedMessageLite<Sdk$MetricBatch, a> implements b {
    private static final Sdk$MetricBatch DEFAULT_INSTANCE = null;
    private static volatile v0<Sdk$MetricBatch> PARSER;
    private x.i<Sdk$SDKMetric> metrics_;

    public static final class a extends GeneratedMessageLite.b<Sdk$MetricBatch, a> implements b {
        private a() {
            super(Sdk$MetricBatch.access$5100());
        }

        /* synthetic */ a(com.vungle.ads.internal.protos.a r1) {
            this();
        }

        public a addAllMetrics(Iterable<? extends Sdk$SDKMetric> r2) {
            copyOnWrite();
            Sdk$MetricBatch.access$5500((Sdk$MetricBatch) this.instance, r2);
            return this;
        }

        public a addMetrics(int r2, Sdk$SDKMetric.a r3) {
            copyOnWrite();
            Sdk$MetricBatch.access$5400((Sdk$MetricBatch) this.instance, r2, r3.build());
            return this;
        }

        public a addMetrics(int r2, Sdk$SDKMetric r3) {
            copyOnWrite();
            Sdk$MetricBatch.access$5400((Sdk$MetricBatch) this.instance, r2, r3);
            return this;
        }

        public a addMetrics(Sdk$SDKMetric.a r2) {
            copyOnWrite();
            Sdk$MetricBatch.access$5300((Sdk$MetricBatch) this.instance, r2.build());
            return this;
        }

        public a addMetrics(Sdk$SDKMetric r2) {
            copyOnWrite();
            Sdk$MetricBatch.access$5300((Sdk$MetricBatch) this.instance, r2);
            return this;
        }

        public a clearMetrics() {
            copyOnWrite();
            Sdk$MetricBatch.access$5600((Sdk$MetricBatch) this.instance);
            return this;
        }

        @Override // com.vungle.ads.internal.protos.b
        public Sdk$SDKMetric getMetrics(int r2) {
            return ((Sdk$MetricBatch) this.instance).getMetrics(r2);
        }

        @Override // com.vungle.ads.internal.protos.b
        public int getMetricsCount() {
            return ((Sdk$MetricBatch) this.instance).getMetricsCount();
        }

        @Override // com.vungle.ads.internal.protos.b
        public List<Sdk$SDKMetric> getMetricsList() {
            return Collections.unmodifiableList(((Sdk$MetricBatch) this.instance).getMetricsList());
        }

        public a removeMetrics(int r2) {
            copyOnWrite();
            Sdk$MetricBatch.access$5700((Sdk$MetricBatch) this.instance, r2);
            return this;
        }

        public a setMetrics(int r2, Sdk$SDKMetric.a r3) {
            copyOnWrite();
            Sdk$MetricBatch.access$5200((Sdk$MetricBatch) this.instance, r2, r3.build());
            return this;
        }

        public a setMetrics(int r2, Sdk$SDKMetric r3) {
            copyOnWrite();
            Sdk$MetricBatch.access$5200((Sdk$MetricBatch) this.instance, r2, r3);
            return this;
        }
    }

    static {
        Sdk$MetricBatch r0 = new Sdk$MetricBatch();
        DEFAULT_INSTANCE = r0;
        GeneratedMessageLite.registerDefaultInstance(Sdk$MetricBatch.class, r0);
    }

    private Sdk$MetricBatch() {
        this.metrics_ = GeneratedMessageLite.emptyProtobufList();
    }

    static /* synthetic */ Sdk$MetricBatch access$5100() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ void access$5200(Sdk$MetricBatch r0, int r1, Sdk$SDKMetric r2) {
        r0.setMetrics(r1, r2);
    }

    static /* synthetic */ void access$5300(Sdk$MetricBatch r0, Sdk$SDKMetric r1) {
        r0.addMetrics(r1);
    }

    static /* synthetic */ void access$5400(Sdk$MetricBatch r0, int r1, Sdk$SDKMetric r2) {
        r0.addMetrics(r1, r2);
    }

    static /* synthetic */ void access$5500(Sdk$MetricBatch r0, Iterable r1) {
        r0.addAllMetrics(r1);
    }

    static /* synthetic */ void access$5600(Sdk$MetricBatch r0) {
        r0.clearMetrics();
    }

    static /* synthetic */ void access$5700(Sdk$MetricBatch r0, int r1) {
        r0.removeMetrics(r1);
    }

    private void addAllMetrics(Iterable<? extends Sdk$SDKMetric> r2) {
        ensureMetricsIsMutable();
        com.google.protobuf.a.addAll(r2, this.metrics_);
    }

    private void addMetrics(int r2, Sdk$SDKMetric r3) {
        r3.getClass();
        ensureMetricsIsMutable();
        this.metrics_.add(r2, r3);
    }

    private void addMetrics(Sdk$SDKMetric r2) {
        r2.getClass();
        ensureMetricsIsMutable();
        this.metrics_.add(r2);
    }

    private void clearMetrics() {
        this.metrics_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureMetricsIsMutable() {
        x.i<Sdk$SDKMetric> r0 = this.metrics_;
        if (r0.isModifiable() == true) goto L6;
        this.metrics_ = GeneratedMessageLite.mutableCopy(r0);
        return;
    }

    public static Sdk$MetricBatch getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static a newBuilder(Sdk$MetricBatch r1) {
        return DEFAULT_INSTANCE.createBuilder(r1);
    }

    public static Sdk$MetricBatch parseDelimitedFrom(InputStream r1) throws IOException {
        return (Sdk$MetricBatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$MetricBatch parseDelimitedFrom(InputStream r1, o r2) throws IOException {
        return (Sdk$MetricBatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$MetricBatch parseFrom(ByteString r1) throws InvalidProtocolBufferException {
        return (Sdk$MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$MetricBatch parseFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
        return (Sdk$MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$MetricBatch parseFrom(i r1) throws IOException {
        return (Sdk$MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$MetricBatch parseFrom(i r1, o r2) throws IOException {
        return (Sdk$MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$MetricBatch parseFrom(InputStream r1) throws IOException {
        return (Sdk$MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$MetricBatch parseFrom(InputStream r1, o r2) throws IOException {
        return (Sdk$MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$MetricBatch parseFrom(ByteBuffer r1) throws InvalidProtocolBufferException {
        return (Sdk$MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$MetricBatch parseFrom(ByteBuffer r1, o r2) throws InvalidProtocolBufferException {
        return (Sdk$MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$MetricBatch parseFrom(byte[] r1) throws InvalidProtocolBufferException {
        return (Sdk$MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$MetricBatch parseFrom(byte[] r1, o r2) throws InvalidProtocolBufferException {
        return (Sdk$MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static v0<Sdk$MetricBatch> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void removeMetrics(int r2) {
        ensureMetricsIsMutable();
        this.metrics_.remove(r2);
    }

    private void setMetrics(int r2, Sdk$SDKMetric r3) {
        r3.getClass();
        ensureMetricsIsMutable();
        this.metrics_.set(r2, r3);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r2, Object r3, Object r4) {
        com.vungle.ads.internal.protos.a r5 = null;
        switch(com.vungle.ads.internal.protos.a.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[r2.ordinal()]) {
            case 1: goto L29;
            case 2: goto L27;
            case 3: goto L25;
            case 4: goto L23;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        return null;
    L9:
        v0<Sdk$MetricBatch> r6 = PARSER;
        if (r6 == null) goto L12;
    L21:
        return r6;
    L12:
        monitor-enter(Sdk$MetricBatch.class);
        r6 = PARSER;     // Catch: Throwable -> L18
        if (r6 != null) goto L16;
        r6 = new GeneratedMessageLite.c(DEFAULT_INSTANCE);     // Catch: Throwable -> L18
        PARSER = r6;     // Catch: Throwable -> L18
    L16:
        monitor-exit(Sdk$MetricBatch.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L5:
        throw new UnsupportedOperationException();
    L8:
        return (byte) 1;
    L23:
        return DEFAULT_INSTANCE;
    L25:
        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"metrics_", Sdk$SDKMetric.class});
    L27:
        return new a(r5);
    L29:
        return new Sdk$MetricBatch();
    }

    @Override // com.vungle.ads.internal.protos.b
    public Sdk$SDKMetric getMetrics(int r2) {
        return this.metrics_.get(r2);
    }

    @Override // com.vungle.ads.internal.protos.b
    public int getMetricsCount() {
        return this.metrics_.size();
    }

    @Override // com.vungle.ads.internal.protos.b
    public List<Sdk$SDKMetric> getMetricsList() {
        return this.metrics_;
    }

    public e getMetricsOrBuilder(int r2) {
        return this.metrics_.get(r2);
    }

    public List<? extends e> getMetricsOrBuilderList() {
        return this.metrics_;
    }
}
