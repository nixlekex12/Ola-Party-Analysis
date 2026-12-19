package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.GlobalMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.firebase.transport.LogSourceMetrics;
import com.google.android.datatransport.runtime.firebase.transport.StorageMetrics;
import com.google.android.datatransport.runtime.firebase.transport.TimeWindow;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements Configurator {
    public static final Configurator CONFIG = null;

    private static final class ClientMetricsEncoder implements ObjectEncoder<ClientMetrics> {
        private static final FieldDescriptor APPNAMESPACE_DESCRIPTOR = null;
        private static final FieldDescriptor GLOBALMETRICS_DESCRIPTOR = null;
        static final ClientMetricsEncoder INSTANCE = null;
        private static final FieldDescriptor LOGSOURCEMETRICS_DESCRIPTOR = null;
        private static final FieldDescriptor WINDOW_DESCRIPTOR = null;

        static {
            INSTANCE = new ClientMetricsEncoder();
            WINDOW_DESCRIPTOR = FieldDescriptor.builder("window").withProperty(AtProtobuf.builder().tag(1).build()).build();
            LOGSOURCEMETRICS_DESCRIPTOR = FieldDescriptor.builder("logSourceMetrics").withProperty(AtProtobuf.builder().tag(2).build()).build();
            GLOBALMETRICS_DESCRIPTOR = FieldDescriptor.builder("globalMetrics").withProperty(AtProtobuf.builder().tag(3).build()).build();
            APPNAMESPACE_DESCRIPTOR = FieldDescriptor.builder("appNamespace").withProperty(AtProtobuf.builder().tag(4).build()).build();
        }

        private ClientMetricsEncoder() {
        }

        public void encode(ClientMetrics r3, ObjectEncoderContext r4) throws IOException {
            r4.add(WINDOW_DESCRIPTOR, r3.getWindowInternal());
            r4.add(LOGSOURCEMETRICS_DESCRIPTOR, r3.getLogSourceMetricsList());
            r4.add(GLOBALMETRICS_DESCRIPTOR, r3.getGlobalMetricsInternal());
            r4.add(APPNAMESPACE_DESCRIPTOR, r3.getAppNamespace());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((ClientMetrics) r1, r2);
        }
    }

    private static final class GlobalMetricsEncoder implements ObjectEncoder<GlobalMetrics> {
        static final GlobalMetricsEncoder INSTANCE = null;
        private static final FieldDescriptor STORAGEMETRICS_DESCRIPTOR = null;

        static {
            INSTANCE = new GlobalMetricsEncoder();
            STORAGEMETRICS_DESCRIPTOR = FieldDescriptor.builder("storageMetrics").withProperty(AtProtobuf.builder().tag(1).build()).build();
        }

        private GlobalMetricsEncoder() {
        }

        public void encode(GlobalMetrics r2, ObjectEncoderContext r3) throws IOException {
            r3.add(STORAGEMETRICS_DESCRIPTOR, r2.getStorageMetricsInternal());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((GlobalMetrics) r1, r2);
        }
    }

    private static final class LogEventDroppedEncoder implements ObjectEncoder<LogEventDropped> {
        private static final FieldDescriptor EVENTSDROPPEDCOUNT_DESCRIPTOR = null;
        static final LogEventDroppedEncoder INSTANCE = null;
        private static final FieldDescriptor REASON_DESCRIPTOR = null;

        static {
            INSTANCE = new LogEventDroppedEncoder();
            EVENTSDROPPEDCOUNT_DESCRIPTOR = FieldDescriptor.builder("eventsDroppedCount").withProperty(AtProtobuf.builder().tag(1).build()).build();
            REASON_DESCRIPTOR = FieldDescriptor.builder("reason").withProperty(AtProtobuf.builder().tag(3).build()).build();
        }

        private LogEventDroppedEncoder() {
        }

        public void encode(LogEventDropped r4, ObjectEncoderContext r5) throws IOException {
            r5.add(EVENTSDROPPEDCOUNT_DESCRIPTOR, r4.getEventsDroppedCount());
            r5.add(REASON_DESCRIPTOR, r4.getReason());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((LogEventDropped) r1, r2);
        }
    }

    private static final class LogSourceMetricsEncoder implements ObjectEncoder<LogSourceMetrics> {
        static final LogSourceMetricsEncoder INSTANCE = null;
        private static final FieldDescriptor LOGEVENTDROPPED_DESCRIPTOR = null;
        private static final FieldDescriptor LOGSOURCE_DESCRIPTOR = null;

        static {
            INSTANCE = new LogSourceMetricsEncoder();
            LOGSOURCE_DESCRIPTOR = FieldDescriptor.builder("logSource").withProperty(AtProtobuf.builder().tag(1).build()).build();
            LOGEVENTDROPPED_DESCRIPTOR = FieldDescriptor.builder("logEventDropped").withProperty(AtProtobuf.builder().tag(2).build()).build();
        }

        private LogSourceMetricsEncoder() {
        }

        public void encode(LogSourceMetrics r3, ObjectEncoderContext r4) throws IOException {
            r4.add(LOGSOURCE_DESCRIPTOR, r3.getLogSource());
            r4.add(LOGEVENTDROPPED_DESCRIPTOR, r3.getLogEventDroppedList());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((LogSourceMetrics) r1, r2);
        }
    }

    private static final class ProtoEncoderDoNotUseEncoder implements ObjectEncoder<ProtoEncoderDoNotUse> {
        private static final FieldDescriptor CLIENTMETRICS_DESCRIPTOR = null;
        static final ProtoEncoderDoNotUseEncoder INSTANCE = null;

        static {
            INSTANCE = new ProtoEncoderDoNotUseEncoder();
            CLIENTMETRICS_DESCRIPTOR = FieldDescriptor.of("clientMetrics");
        }

        private ProtoEncoderDoNotUseEncoder() {
        }

        public void encode(ProtoEncoderDoNotUse r2, ObjectEncoderContext r3) throws IOException {
            r3.add(CLIENTMETRICS_DESCRIPTOR, r2.getClientMetrics());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((ProtoEncoderDoNotUse) r1, r2);
        }
    }

    private static final class StorageMetricsEncoder implements ObjectEncoder<StorageMetrics> {
        private static final FieldDescriptor CURRENTCACHESIZEBYTES_DESCRIPTOR = null;
        static final StorageMetricsEncoder INSTANCE = null;
        private static final FieldDescriptor MAXCACHESIZEBYTES_DESCRIPTOR = null;

        static {
            INSTANCE = new StorageMetricsEncoder();
            CURRENTCACHESIZEBYTES_DESCRIPTOR = FieldDescriptor.builder("currentCacheSizeBytes").withProperty(AtProtobuf.builder().tag(1).build()).build();
            MAXCACHESIZEBYTES_DESCRIPTOR = FieldDescriptor.builder("maxCacheSizeBytes").withProperty(AtProtobuf.builder().tag(2).build()).build();
        }

        private StorageMetricsEncoder() {
        }

        public void encode(StorageMetrics r4, ObjectEncoderContext r5) throws IOException {
            r5.add(CURRENTCACHESIZEBYTES_DESCRIPTOR, r4.getCurrentCacheSizeBytes());
            r5.add(MAXCACHESIZEBYTES_DESCRIPTOR, r4.getMaxCacheSizeBytes());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((StorageMetrics) r1, r2);
        }
    }

    private static final class TimeWindowEncoder implements ObjectEncoder<TimeWindow> {
        private static final FieldDescriptor ENDMS_DESCRIPTOR = null;
        static final TimeWindowEncoder INSTANCE = null;
        private static final FieldDescriptor STARTMS_DESCRIPTOR = null;

        static {
            INSTANCE = new TimeWindowEncoder();
            STARTMS_DESCRIPTOR = FieldDescriptor.builder("startMs").withProperty(AtProtobuf.builder().tag(1).build()).build();
            ENDMS_DESCRIPTOR = FieldDescriptor.builder("endMs").withProperty(AtProtobuf.builder().tag(2).build()).build();
        }

        private TimeWindowEncoder() {
        }

        public void encode(TimeWindow r4, ObjectEncoderContext r5) throws IOException {
            r5.add(STARTMS_DESCRIPTOR, r4.getStartMs());
            r5.add(ENDMS_DESCRIPTOR, r4.getEndMs());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((TimeWindow) r1, r2);
        }
    }

    static {
        CONFIG = new AutoProtoEncoderDoNotUseEncoder();
    }

    private AutoProtoEncoderDoNotUseEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig<?> r3) {
        r3.registerEncoder(ProtoEncoderDoNotUse.class, ProtoEncoderDoNotUseEncoder.INSTANCE);
        r3.registerEncoder(ClientMetrics.class, ClientMetricsEncoder.INSTANCE);
        r3.registerEncoder(TimeWindow.class, TimeWindowEncoder.INSTANCE);
        r3.registerEncoder(LogSourceMetrics.class, LogSourceMetricsEncoder.INSTANCE);
        r3.registerEncoder(LogEventDropped.class, LogEventDroppedEncoder.INSTANCE);
        r3.registerEncoder(GlobalMetrics.class, GlobalMetricsEncoder.INSTANCE);
        r3.registerEncoder(StorageMetrics.class, StorageMetricsEncoder.INSTANCE);
    }
}
