package com.google.android.datatransport.cct.internal;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class AutoBatchedLogRequestEncoder implements Configurator {
    public static final Configurator CONFIG = null;

    private static final class AndroidClientInfoEncoder implements ObjectEncoder<AndroidClientInfo> {
        private static final FieldDescriptor APPLICATIONBUILD_DESCRIPTOR = null;
        private static final FieldDescriptor COUNTRY_DESCRIPTOR = null;
        private static final FieldDescriptor DEVICE_DESCRIPTOR = null;
        private static final FieldDescriptor FINGERPRINT_DESCRIPTOR = null;
        private static final FieldDescriptor HARDWARE_DESCRIPTOR = null;
        static final AndroidClientInfoEncoder INSTANCE = null;
        private static final FieldDescriptor LOCALE_DESCRIPTOR = null;
        private static final FieldDescriptor MANUFACTURER_DESCRIPTOR = null;
        private static final FieldDescriptor MCCMNC_DESCRIPTOR = null;
        private static final FieldDescriptor MODEL_DESCRIPTOR = null;
        private static final FieldDescriptor OSBUILD_DESCRIPTOR = null;
        private static final FieldDescriptor PRODUCT_DESCRIPTOR = null;
        private static final FieldDescriptor SDKVERSION_DESCRIPTOR = null;

        static {
            INSTANCE = new AndroidClientInfoEncoder();
            SDKVERSION_DESCRIPTOR = FieldDescriptor.of("sdkVersion");
            MODEL_DESCRIPTOR = FieldDescriptor.of("model");
            HARDWARE_DESCRIPTOR = FieldDescriptor.of("hardware");
            DEVICE_DESCRIPTOR = FieldDescriptor.of("device");
            PRODUCT_DESCRIPTOR = FieldDescriptor.of("product");
            OSBUILD_DESCRIPTOR = FieldDescriptor.of("osBuild");
            MANUFACTURER_DESCRIPTOR = FieldDescriptor.of("manufacturer");
            FINGERPRINT_DESCRIPTOR = FieldDescriptor.of("fingerprint");
            LOCALE_DESCRIPTOR = FieldDescriptor.of("locale");
            COUNTRY_DESCRIPTOR = FieldDescriptor.of("country");
            MCCMNC_DESCRIPTOR = FieldDescriptor.of("mccMnc");
            APPLICATIONBUILD_DESCRIPTOR = FieldDescriptor.of("applicationBuild");
        }

        private AndroidClientInfoEncoder() {
        }

        public void encode(AndroidClientInfo r3, ObjectEncoderContext r4) throws IOException {
            r4.add(SDKVERSION_DESCRIPTOR, r3.getSdkVersion());
            r4.add(MODEL_DESCRIPTOR, r3.getModel());
            r4.add(HARDWARE_DESCRIPTOR, r3.getHardware());
            r4.add(DEVICE_DESCRIPTOR, r3.getDevice());
            r4.add(PRODUCT_DESCRIPTOR, r3.getProduct());
            r4.add(OSBUILD_DESCRIPTOR, r3.getOsBuild());
            r4.add(MANUFACTURER_DESCRIPTOR, r3.getManufacturer());
            r4.add(FINGERPRINT_DESCRIPTOR, r3.getFingerprint());
            r4.add(LOCALE_DESCRIPTOR, r3.getLocale());
            r4.add(COUNTRY_DESCRIPTOR, r3.getCountry());
            r4.add(MCCMNC_DESCRIPTOR, r3.getMccMnc());
            r4.add(APPLICATIONBUILD_DESCRIPTOR, r3.getApplicationBuild());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((AndroidClientInfo) r1, r2);
        }
    }

    private static final class BatchedLogRequestEncoder implements ObjectEncoder<BatchedLogRequest> {
        static final BatchedLogRequestEncoder INSTANCE = null;
        private static final FieldDescriptor LOGREQUEST_DESCRIPTOR = null;

        static {
            INSTANCE = new BatchedLogRequestEncoder();
            LOGREQUEST_DESCRIPTOR = FieldDescriptor.of("logRequest");
        }

        private BatchedLogRequestEncoder() {
        }

        public void encode(BatchedLogRequest r2, ObjectEncoderContext r3) throws IOException {
            r3.add(LOGREQUEST_DESCRIPTOR, r2.getLogRequests());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((BatchedLogRequest) r1, r2);
        }
    }

    private static final class ClientInfoEncoder implements ObjectEncoder<ClientInfo> {
        private static final FieldDescriptor ANDROIDCLIENTINFO_DESCRIPTOR = null;
        private static final FieldDescriptor CLIENTTYPE_DESCRIPTOR = null;
        static final ClientInfoEncoder INSTANCE = null;

        static {
            INSTANCE = new ClientInfoEncoder();
            CLIENTTYPE_DESCRIPTOR = FieldDescriptor.of("clientType");
            ANDROIDCLIENTINFO_DESCRIPTOR = FieldDescriptor.of("androidClientInfo");
        }

        private ClientInfoEncoder() {
        }

        public void encode(ClientInfo r3, ObjectEncoderContext r4) throws IOException {
            r4.add(CLIENTTYPE_DESCRIPTOR, r3.getClientType());
            r4.add(ANDROIDCLIENTINFO_DESCRIPTOR, r3.getAndroidClientInfo());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((ClientInfo) r1, r2);
        }
    }

    private static final class LogEventEncoder implements ObjectEncoder<LogEvent> {
        private static final FieldDescriptor EVENTCODE_DESCRIPTOR = null;
        private static final FieldDescriptor EVENTTIMEMS_DESCRIPTOR = null;
        private static final FieldDescriptor EVENTUPTIMEMS_DESCRIPTOR = null;
        static final LogEventEncoder INSTANCE = null;
        private static final FieldDescriptor NETWORKCONNECTIONINFO_DESCRIPTOR = null;
        private static final FieldDescriptor SOURCEEXTENSIONJSONPROTO3_DESCRIPTOR = null;
        private static final FieldDescriptor SOURCEEXTENSION_DESCRIPTOR = null;
        private static final FieldDescriptor TIMEZONEOFFSETSECONDS_DESCRIPTOR = null;

        static {
            INSTANCE = new LogEventEncoder();
            EVENTTIMEMS_DESCRIPTOR = FieldDescriptor.of("eventTimeMs");
            EVENTCODE_DESCRIPTOR = FieldDescriptor.of("eventCode");
            EVENTUPTIMEMS_DESCRIPTOR = FieldDescriptor.of("eventUptimeMs");
            SOURCEEXTENSION_DESCRIPTOR = FieldDescriptor.of("sourceExtension");
            SOURCEEXTENSIONJSONPROTO3_DESCRIPTOR = FieldDescriptor.of("sourceExtensionJsonProto3");
            TIMEZONEOFFSETSECONDS_DESCRIPTOR = FieldDescriptor.of("timezoneOffsetSeconds");
            NETWORKCONNECTIONINFO_DESCRIPTOR = FieldDescriptor.of("networkConnectionInfo");
        }

        private LogEventEncoder() {
        }

        public void encode(LogEvent r4, ObjectEncoderContext r5) throws IOException {
            r5.add(EVENTTIMEMS_DESCRIPTOR, r4.getEventTimeMs());
            r5.add(EVENTCODE_DESCRIPTOR, r4.getEventCode());
            r5.add(EVENTUPTIMEMS_DESCRIPTOR, r4.getEventUptimeMs());
            r5.add(SOURCEEXTENSION_DESCRIPTOR, r4.getSourceExtension());
            r5.add(SOURCEEXTENSIONJSONPROTO3_DESCRIPTOR, r4.getSourceExtensionJsonProto3());
            r5.add(TIMEZONEOFFSETSECONDS_DESCRIPTOR, r4.getTimezoneOffsetSeconds());
            r5.add(NETWORKCONNECTIONINFO_DESCRIPTOR, r4.getNetworkConnectionInfo());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((LogEvent) r1, r2);
        }
    }

    private static final class LogRequestEncoder implements ObjectEncoder<LogRequest> {
        private static final FieldDescriptor CLIENTINFO_DESCRIPTOR = null;
        static final LogRequestEncoder INSTANCE = null;
        private static final FieldDescriptor LOGEVENT_DESCRIPTOR = null;
        private static final FieldDescriptor LOGSOURCENAME_DESCRIPTOR = null;
        private static final FieldDescriptor LOGSOURCE_DESCRIPTOR = null;
        private static final FieldDescriptor QOSTIER_DESCRIPTOR = null;
        private static final FieldDescriptor REQUESTTIMEMS_DESCRIPTOR = null;
        private static final FieldDescriptor REQUESTUPTIMEMS_DESCRIPTOR = null;

        static {
            INSTANCE = new LogRequestEncoder();
            REQUESTTIMEMS_DESCRIPTOR = FieldDescriptor.of("requestTimeMs");
            REQUESTUPTIMEMS_DESCRIPTOR = FieldDescriptor.of("requestUptimeMs");
            CLIENTINFO_DESCRIPTOR = FieldDescriptor.of("clientInfo");
            LOGSOURCE_DESCRIPTOR = FieldDescriptor.of("logSource");
            LOGSOURCENAME_DESCRIPTOR = FieldDescriptor.of("logSourceName");
            LOGEVENT_DESCRIPTOR = FieldDescriptor.of("logEvent");
            QOSTIER_DESCRIPTOR = FieldDescriptor.of("qosTier");
        }

        private LogRequestEncoder() {
        }

        public void encode(LogRequest r4, ObjectEncoderContext r5) throws IOException {
            r5.add(REQUESTTIMEMS_DESCRIPTOR, r4.getRequestTimeMs());
            r5.add(REQUESTUPTIMEMS_DESCRIPTOR, r4.getRequestUptimeMs());
            r5.add(CLIENTINFO_DESCRIPTOR, r4.getClientInfo());
            r5.add(LOGSOURCE_DESCRIPTOR, r4.getLogSource());
            r5.add(LOGSOURCENAME_DESCRIPTOR, r4.getLogSourceName());
            r5.add(LOGEVENT_DESCRIPTOR, r4.getLogEvents());
            r5.add(QOSTIER_DESCRIPTOR, r4.getQosTier());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((LogRequest) r1, r2);
        }
    }

    private static final class NetworkConnectionInfoEncoder implements ObjectEncoder<NetworkConnectionInfo> {
        static final NetworkConnectionInfoEncoder INSTANCE = null;
        private static final FieldDescriptor MOBILESUBTYPE_DESCRIPTOR = null;
        private static final FieldDescriptor NETWORKTYPE_DESCRIPTOR = null;

        static {
            INSTANCE = new NetworkConnectionInfoEncoder();
            NETWORKTYPE_DESCRIPTOR = FieldDescriptor.of("networkType");
            MOBILESUBTYPE_DESCRIPTOR = FieldDescriptor.of("mobileSubtype");
        }

        private NetworkConnectionInfoEncoder() {
        }

        public void encode(NetworkConnectionInfo r3, ObjectEncoderContext r4) throws IOException {
            r4.add(NETWORKTYPE_DESCRIPTOR, r3.getNetworkType());
            r4.add(MOBILESUBTYPE_DESCRIPTOR, r3.getMobileSubtype());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((NetworkConnectionInfo) r1, r2);
        }
    }

    static {
        CONFIG = new AutoBatchedLogRequestEncoder();
    }

    private AutoBatchedLogRequestEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig<?> r3) {
        BatchedLogRequestEncoder r1 = BatchedLogRequestEncoder.INSTANCE;
        r3.registerEncoder(BatchedLogRequest.class, r1);
        r3.registerEncoder(AutoValue_BatchedLogRequest.class, r1);
        LogRequestEncoder r2 = LogRequestEncoder.INSTANCE;
        r3.registerEncoder(LogRequest.class, r2);
        r3.registerEncoder(AutoValue_LogRequest.class, r2);
        ClientInfoEncoder r4 = ClientInfoEncoder.INSTANCE;
        r3.registerEncoder(ClientInfo.class, r4);
        r3.registerEncoder(AutoValue_ClientInfo.class, r4);
        AndroidClientInfoEncoder r5 = AndroidClientInfoEncoder.INSTANCE;
        r3.registerEncoder(AndroidClientInfo.class, r5);
        r3.registerEncoder(AutoValue_AndroidClientInfo.class, r5);
        LogEventEncoder r6 = LogEventEncoder.INSTANCE;
        r3.registerEncoder(LogEvent.class, r6);
        r3.registerEncoder(AutoValue_LogEvent.class, r6);
        NetworkConnectionInfoEncoder r7 = NetworkConnectionInfoEncoder.INSTANCE;
        r3.registerEncoder(NetworkConnectionInfo.class, r7);
        r3.registerEncoder(AutoValue_NetworkConnectionInfo.class, r7);
    }
}
