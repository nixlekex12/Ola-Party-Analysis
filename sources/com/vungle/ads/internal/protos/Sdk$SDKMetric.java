package com.vungle.ads.internal.protos;

import com.facebook.ads.AdError;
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

/* JADX INFO: loaded from: classes4.dex */
public final class Sdk$SDKMetric extends GeneratedMessageLite<Sdk$SDKMetric, a> implements e {
    private static final Sdk$SDKMetric DEFAULT_INSTANCE = null;
    private static volatile v0<Sdk$SDKMetric> PARSER;
    private String connectionTypeDetail_;
    private String connectionType_;
    private String creativeId_;
    private String eventId_;
    private String make_;
    private String meta_;
    private String model_;
    private String osVersion_;
    private String os_;
    private String placementReferenceId_;
    private String sessionId_;
    private int type_;
    private long value_;

    public static final enum SDKMetricType extends Enum<SDKMetricType> implements x.c {
        private static final /* synthetic */ SDKMetricType[] $VALUES = null;
        public static final SDKMetricType AD_DISPLAY_TO_CLICK_DURATION_MS = null;

        @Deprecated
        public static final SDKMetricType AD_EXPIRED_BEFORE_PLAY = null;

        @Deprecated
        public static final int AD_EXPIRED_BEFORE_PLAY_VALUE = 22;
        public static final SDKMetricType AD_LOAD_FAIL = null;
        public static final SDKMetricType AD_PLAY_RESET_ON_DEINIT = null;
        public static final SDKMetricType AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS = null;
        public static final SDKMetricType AD_REQUEST_TO_CALLBACK_DURATION_MS = null;
        public static final SDKMetricType AD_REQUEST_TO_RESPONSE_DURATION_MS = null;
        public static final SDKMetricType AD_RESPONSE_TO_SHOW_DURATION_MS = null;
        public static final SDKMetricType AD_SHOW_TO_DISPLAY_DURATION_MS = null;
        public static final SDKMetricType ASSET_DOWNLOAD_DURATION_MS = null;
        public static final SDKMetricType ASSET_FILE_SIZE = null;
        public static final SDKMetricType CACHED_ASSETS_USED = null;
        public static final SDKMetricType HARDWARE_ACCELERATE_DISABLED = null;
        public static final SDKMetricType IDFV_RESTRICTED = null;
        public static final SDKMetricType IDFV_VALUE_CHANGED = null;
        public static final SDKMetricType INIT_REQUEST_TO_RESPONSE_DURATION_MS = null;
        public static final SDKMetricType IOS_STORE_KIT_LOAD_TIME_MS = null;
        public static final SDKMetricType LAUNCH_SAFARI_REQUEST = null;
        public static final SDKMetricType LAUNCH_SKOVERLAY_REQUEST = null;
        public static final SDKMetricType LAUNCH_STORE_KIT_REQUEST = null;
        public static final SDKMetricType LOAD_AD_API = null;
        public static final SDKMetricType LOCAL_ASSETS_USED = null;
        public static final SDKMetricType MRAID_DOWNLOAD_JS_RETRY_SUCCESS = null;
        public static final SDKMetricType NOTIFICATION_REDIRECT = null;
        public static final SDKMetricType NOTIFICATION_WAIT_FOR_CONNECTIVITY = null;
        public static final SDKMetricType OMSDK_DOWNLOAD_JS_RETRY_SUCCESS = null;
        public static final SDKMetricType PLAY_AD_API = null;
        public static final SDKMetricType PRIVACY_URL_OPENED = null;
        public static final SDKMetricType REMOTE_ASSETS_USED = null;
        public static final SDKMetricType SAFARI_PRESENTED_FOR_AD = null;
        public static final SDKMetricType SKOVERLAY_PRESENTED_FOR_AD = null;
        public static final SDKMetricType STORE_KIT_NOT_READY = null;
        public static final SDKMetricType STORE_KIT_PRESENTED_FOR_AD = null;
        public static final SDKMetricType TEMPLATE_DOWNLOAD_DURATION_MS = null;
        public static final SDKMetricType TEMPLATE_HTML_SIZE = null;
        public static final SDKMetricType TEMPLATE_ZIP_SIZE = null;
        public static final SDKMetricType TPAT_FIRED = null;
        public static final SDKMetricType TPAT_SUCCESS = null;
        public static final SDKMetricType UNKNOWN_METRIC_TYPE = null;
        public static final SDKMetricType UNRECOGNIZED = null;
        public static final SDKMetricType USER_AGENT_LOAD_DURATION_MS = null;
        public static final SDKMetricType VIEW_NOT_VISIBLE_ON_PLAY = null;
        public static final SDKMetricType WIN_NOTIF_FIRED = null;
        public static final SDKMetricType WIN_NOTIF_SUCCESS = null;
        private static final x.d<SDKMetricType> internalValueMap = null;
        private final int value;

        class a implements x.d<SDKMetricType> {
            a() {
            }

            @Override // com.google.protobuf.x.d
            public /* bridge */ /* synthetic */ x.c findValueByNumber(int r1) {
                return findValueByNumber(r1);
            }

            @Override // com.google.protobuf.x.d
            public SDKMetricType findValueByNumber(int r1) {
                return SDKMetricType.forNumber(r1);
            }
        }

        private static final class b implements x.e {
            static final x.e INSTANCE = null;

            static {
                INSTANCE = new b();
            }

            private b() {
            }

            @Override // com.google.protobuf.x.e
            public boolean isInRange(int r1) {
                if (SDKMetricType.forNumber(r1) == null) goto L5;
                return true;
            L5:
                return false;
            }
        }

        private static /* synthetic */ SDKMetricType[] $values() {
            return new SDKMetricType[]{UNKNOWN_METRIC_TYPE, AD_REQUEST_TO_RESPONSE_DURATION_MS, AD_RESPONSE_TO_SHOW_DURATION_MS, AD_SHOW_TO_DISPLAY_DURATION_MS, AD_DISPLAY_TO_CLICK_DURATION_MS, IOS_STORE_KIT_LOAD_TIME_MS, INIT_REQUEST_TO_RESPONSE_DURATION_MS, ASSET_DOWNLOAD_DURATION_MS, LOCAL_ASSETS_USED, REMOTE_ASSETS_USED, TEMPLATE_DOWNLOAD_DURATION_MS, AD_REQUEST_TO_CALLBACK_DURATION_MS, AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS, ASSET_FILE_SIZE, USER_AGENT_LOAD_DURATION_MS, TEMPLATE_ZIP_SIZE, CACHED_ASSETS_USED, LOAD_AD_API, TPAT_FIRED, TPAT_SUCCESS, WIN_NOTIF_FIRED, WIN_NOTIF_SUCCESS, AD_EXPIRED_BEFORE_PLAY, PLAY_AD_API, AD_LOAD_FAIL, VIEW_NOT_VISIBLE_ON_PLAY, MRAID_DOWNLOAD_JS_RETRY_SUCCESS, OMSDK_DOWNLOAD_JS_RETRY_SUCCESS, PRIVACY_URL_OPENED, NOTIFICATION_REDIRECT, AD_PLAY_RESET_ON_DEINIT, TEMPLATE_HTML_SIZE, SKOVERLAY_PRESENTED_FOR_AD, SAFARI_PRESENTED_FOR_AD, STORE_KIT_PRESENTED_FOR_AD, STORE_KIT_NOT_READY, LAUNCH_STORE_KIT_REQUEST, LAUNCH_SKOVERLAY_REQUEST, LAUNCH_SAFARI_REQUEST, IDFV_RESTRICTED, NOTIFICATION_WAIT_FOR_CONNECTIVITY, IDFV_VALUE_CHANGED, HARDWARE_ACCELERATE_DISABLED, UNRECOGNIZED};
        }

        static {
            UNKNOWN_METRIC_TYPE = new SDKMetricType("UNKNOWN_METRIC_TYPE", 0, 0);
            AD_REQUEST_TO_RESPONSE_DURATION_MS = new SDKMetricType("AD_REQUEST_TO_RESPONSE_DURATION_MS", 1, 1);
            AD_RESPONSE_TO_SHOW_DURATION_MS = new SDKMetricType("AD_RESPONSE_TO_SHOW_DURATION_MS", 2, 2);
            AD_SHOW_TO_DISPLAY_DURATION_MS = new SDKMetricType("AD_SHOW_TO_DISPLAY_DURATION_MS", 3, 3);
            AD_DISPLAY_TO_CLICK_DURATION_MS = new SDKMetricType("AD_DISPLAY_TO_CLICK_DURATION_MS", 4, 4);
            IOS_STORE_KIT_LOAD_TIME_MS = new SDKMetricType("IOS_STORE_KIT_LOAD_TIME_MS", 5, 5);
            INIT_REQUEST_TO_RESPONSE_DURATION_MS = new SDKMetricType("INIT_REQUEST_TO_RESPONSE_DURATION_MS", 6, 6);
            ASSET_DOWNLOAD_DURATION_MS = new SDKMetricType("ASSET_DOWNLOAD_DURATION_MS", 7, 7);
            LOCAL_ASSETS_USED = new SDKMetricType("LOCAL_ASSETS_USED", 8, 8);
            REMOTE_ASSETS_USED = new SDKMetricType("REMOTE_ASSETS_USED", 9, 9);
            TEMPLATE_DOWNLOAD_DURATION_MS = new SDKMetricType("TEMPLATE_DOWNLOAD_DURATION_MS", 10, 10);
            AD_REQUEST_TO_CALLBACK_DURATION_MS = new SDKMetricType("AD_REQUEST_TO_CALLBACK_DURATION_MS", 11, 11);
            AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS = new SDKMetricType("AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS", 12, 12);
            ASSET_FILE_SIZE = new SDKMetricType("ASSET_FILE_SIZE", 13, 13);
            USER_AGENT_LOAD_DURATION_MS = new SDKMetricType("USER_AGENT_LOAD_DURATION_MS", 14, 14);
            TEMPLATE_ZIP_SIZE = new SDKMetricType("TEMPLATE_ZIP_SIZE", 15, 15);
            CACHED_ASSETS_USED = new SDKMetricType("CACHED_ASSETS_USED", 16, 16);
            LOAD_AD_API = new SDKMetricType("LOAD_AD_API", 17, 17);
            TPAT_FIRED = new SDKMetricType("TPAT_FIRED", 18, 18);
            TPAT_SUCCESS = new SDKMetricType("TPAT_SUCCESS", 19, 19);
            WIN_NOTIF_FIRED = new SDKMetricType("WIN_NOTIF_FIRED", 20, 20);
            WIN_NOTIF_SUCCESS = new SDKMetricType("WIN_NOTIF_SUCCESS", 21, 21);
            AD_EXPIRED_BEFORE_PLAY = new SDKMetricType("AD_EXPIRED_BEFORE_PLAY", 22, 22);
            PLAY_AD_API = new SDKMetricType("PLAY_AD_API", 23, 23);
            AD_LOAD_FAIL = new SDKMetricType("AD_LOAD_FAIL", 24, 24);
            VIEW_NOT_VISIBLE_ON_PLAY = new SDKMetricType("VIEW_NOT_VISIBLE_ON_PLAY", 25, 25);
            MRAID_DOWNLOAD_JS_RETRY_SUCCESS = new SDKMetricType("MRAID_DOWNLOAD_JS_RETRY_SUCCESS", 26, 26);
            OMSDK_DOWNLOAD_JS_RETRY_SUCCESS = new SDKMetricType("OMSDK_DOWNLOAD_JS_RETRY_SUCCESS", 27, 27);
            PRIVACY_URL_OPENED = new SDKMetricType("PRIVACY_URL_OPENED", 28, 28);
            NOTIFICATION_REDIRECT = new SDKMetricType("NOTIFICATION_REDIRECT", 29, 29);
            AD_PLAY_RESET_ON_DEINIT = new SDKMetricType("AD_PLAY_RESET_ON_DEINIT", 30, 30);
            TEMPLATE_HTML_SIZE = new SDKMetricType("TEMPLATE_HTML_SIZE", 31, 31);
            SKOVERLAY_PRESENTED_FOR_AD = new SDKMetricType("SKOVERLAY_PRESENTED_FOR_AD", 32, AdError.SERVER_ERROR_CODE);
            SAFARI_PRESENTED_FOR_AD = new SDKMetricType("SAFARI_PRESENTED_FOR_AD", 33, AdError.INTERNAL_ERROR_CODE);
            STORE_KIT_PRESENTED_FOR_AD = new SDKMetricType("STORE_KIT_PRESENTED_FOR_AD", 34, AdError.CACHE_ERROR_CODE);
            STORE_KIT_NOT_READY = new SDKMetricType("STORE_KIT_NOT_READY", 35, AdError.INTERNAL_ERROR_2003);
            LAUNCH_STORE_KIT_REQUEST = new SDKMetricType("LAUNCH_STORE_KIT_REQUEST", 36, AdError.INTERNAL_ERROR_2004);
            LAUNCH_SKOVERLAY_REQUEST = new SDKMetricType("LAUNCH_SKOVERLAY_REQUEST", 37, 2005);
            LAUNCH_SAFARI_REQUEST = new SDKMetricType("LAUNCH_SAFARI_REQUEST", 38, AdError.INTERNAL_ERROR_2006);
            IDFV_RESTRICTED = new SDKMetricType("IDFV_RESTRICTED", 39, 2007);
            NOTIFICATION_WAIT_FOR_CONNECTIVITY = new SDKMetricType("NOTIFICATION_WAIT_FOR_CONNECTIVITY", 40, AdError.REMOTE_ADS_SERVICE_ERROR);
            IDFV_VALUE_CHANGED = new SDKMetricType("IDFV_VALUE_CHANGED", 41, AdError.INTERSTITIAL_AD_TIMEOUT);
            HARDWARE_ACCELERATE_DISABLED = new SDKMetricType("HARDWARE_ACCELERATE_DISABLED", 42, AdError.MEDIATION_ERROR_CODE);
            UNRECOGNIZED = new SDKMetricType("UNRECOGNIZED", 43, -1);
            $VALUES = $values();
            internalValueMap = new a();
        }

        private SDKMetricType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static SDKMetricType forNumber(int r1) {
            if (r1 == 3001) goto L93;
            switch(r1) {
                case 0: goto L91;
                case 1: goto L89;
                case 2: goto L87;
                case 3: goto L85;
                case 4: goto L83;
                case 5: goto L81;
                case 6: goto L79;
                case 7: goto L77;
                case 8: goto L75;
                case 9: goto L73;
                case 10: goto L71;
                case 11: goto L69;
                case 12: goto L67;
                case 13: goto L65;
                case 14: goto L63;
                case 15: goto L61;
                case 16: goto L59;
                case 17: goto L57;
                case 18: goto L55;
                case 19: goto L53;
                case 20: goto L51;
                case 21: goto L49;
                case 22: goto L47;
                case 23: goto L45;
                case 24: goto L43;
                case 25: goto L41;
                case 26: goto L39;
                case 27: goto L37;
                case 28: goto L35;
                case 29: goto L33;
                case 30: goto L31;
                case 31: goto L29;
                default: goto L5;
            };
        L5:
            switch(r1) {
                case 2000: goto L27;
                case 2001: goto L25;
                case 2002: goto L23;
                case 2003: goto L21;
                case 2004: goto L19;
                case 2005: goto L17;
                case 2006: goto L15;
                case 2007: goto L13;
                case 2008: goto L11;
                case 2009: goto L9;
                default: goto L6;
            };
        L6:
            return null;
        L9:
            return IDFV_VALUE_CHANGED;
        L11:
            return NOTIFICATION_WAIT_FOR_CONNECTIVITY;
        L13:
            return IDFV_RESTRICTED;
        L15:
            return LAUNCH_SAFARI_REQUEST;
        L17:
            return LAUNCH_SKOVERLAY_REQUEST;
        L19:
            return LAUNCH_STORE_KIT_REQUEST;
        L21:
            return STORE_KIT_NOT_READY;
        L23:
            return STORE_KIT_PRESENTED_FOR_AD;
        L25:
            return SAFARI_PRESENTED_FOR_AD;
        L27:
            return SKOVERLAY_PRESENTED_FOR_AD;
        L29:
            return TEMPLATE_HTML_SIZE;
        L31:
            return AD_PLAY_RESET_ON_DEINIT;
        L33:
            return NOTIFICATION_REDIRECT;
        L35:
            return PRIVACY_URL_OPENED;
        L37:
            return OMSDK_DOWNLOAD_JS_RETRY_SUCCESS;
        L39:
            return MRAID_DOWNLOAD_JS_RETRY_SUCCESS;
        L41:
            return VIEW_NOT_VISIBLE_ON_PLAY;
        L43:
            return AD_LOAD_FAIL;
        L45:
            return PLAY_AD_API;
        L47:
            return AD_EXPIRED_BEFORE_PLAY;
        L49:
            return WIN_NOTIF_SUCCESS;
        L51:
            return WIN_NOTIF_FIRED;
        L53:
            return TPAT_SUCCESS;
        L55:
            return TPAT_FIRED;
        L57:
            return LOAD_AD_API;
        L59:
            return CACHED_ASSETS_USED;
        L61:
            return TEMPLATE_ZIP_SIZE;
        L63:
            return USER_AGENT_LOAD_DURATION_MS;
        L65:
            return ASSET_FILE_SIZE;
        L67:
            return AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS;
        L69:
            return AD_REQUEST_TO_CALLBACK_DURATION_MS;
        L71:
            return TEMPLATE_DOWNLOAD_DURATION_MS;
        L73:
            return REMOTE_ASSETS_USED;
        L75:
            return LOCAL_ASSETS_USED;
        L77:
            return ASSET_DOWNLOAD_DURATION_MS;
        L79:
            return INIT_REQUEST_TO_RESPONSE_DURATION_MS;
        L81:
            return IOS_STORE_KIT_LOAD_TIME_MS;
        L83:
            return AD_DISPLAY_TO_CLICK_DURATION_MS;
        L85:
            return AD_SHOW_TO_DISPLAY_DURATION_MS;
        L87:
            return AD_RESPONSE_TO_SHOW_DURATION_MS;
        L89:
            return AD_REQUEST_TO_RESPONSE_DURATION_MS;
        L91:
            return UNKNOWN_METRIC_TYPE;
        L93:
            return HARDWARE_ACCELERATE_DISABLED;
        }

        public static x.d<SDKMetricType> internalGetValueMap() {
            return internalValueMap;
        }

        public static x.e internalGetVerifier() {
            return b.INSTANCE;
        }

        @Deprecated
        public static SDKMetricType valueOf(int r0) {
            return forNumber(r0);
        }

        public static SDKMetricType valueOf(String r1) {
            return (SDKMetricType) Enum.valueOf(SDKMetricType.class, r1);
        }

        public static SDKMetricType[] values() {
            return (SDKMetricType[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.x.c
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    public static final class a extends GeneratedMessageLite.b<Sdk$SDKMetric, a> implements e {
        private a() {
            super(Sdk$SDKMetric.access$5900());
        }

        /* synthetic */ a(com.vungle.ads.internal.protos.a r1) {
            this();
        }

        public a clearConnectionType() {
            copyOnWrite();
            Sdk$SDKMetric.access$8100((Sdk$SDKMetric) this.instance);
            return this;
        }

        public a clearConnectionTypeDetail() {
            copyOnWrite();
            Sdk$SDKMetric.access$8400((Sdk$SDKMetric) this.instance);
            return this;
        }

        public a clearCreativeId() {
            copyOnWrite();
            Sdk$SDKMetric.access$9000((Sdk$SDKMetric) this.instance);
            return this;
        }

        public a clearEventId() {
            copyOnWrite();
            Sdk$SDKMetric.access$9300((Sdk$SDKMetric) this.instance);
            return this;
        }

        public a clearMake() {
            copyOnWrite();
            Sdk$SDKMetric.access$6900((Sdk$SDKMetric) this.instance);
            return this;
        }

        public a clearMeta() {
            copyOnWrite();
            Sdk$SDKMetric.access$6600((Sdk$SDKMetric) this.instance);
            return this;
        }

        public a clearModel() {
            copyOnWrite();
            Sdk$SDKMetric.access$7200((Sdk$SDKMetric) this.instance);
            return this;
        }

        public a clearOs() {
            copyOnWrite();
            Sdk$SDKMetric.access$7500((Sdk$SDKMetric) this.instance);
            return this;
        }

        public a clearOsVersion() {
            copyOnWrite();
            Sdk$SDKMetric.access$7800((Sdk$SDKMetric) this.instance);
            return this;
        }

        public a clearPlacementReferenceId() {
            copyOnWrite();
            Sdk$SDKMetric.access$8700((Sdk$SDKMetric) this.instance);
            return this;
        }

        public a clearSessionId() {
            copyOnWrite();
            Sdk$SDKMetric.access$9600((Sdk$SDKMetric) this.instance);
            return this;
        }

        public a clearType() {
            copyOnWrite();
            Sdk$SDKMetric.access$6200((Sdk$SDKMetric) this.instance);
            return this;
        }

        public a clearValue() {
            copyOnWrite();
            Sdk$SDKMetric.access$6400((Sdk$SDKMetric) this.instance);
            return this;
        }

        @Override // com.vungle.ads.internal.protos.e
        public String getConnectionType() {
            return ((Sdk$SDKMetric) this.instance).getConnectionType();
        }

        @Override // com.vungle.ads.internal.protos.e
        public ByteString getConnectionTypeBytes() {
            return ((Sdk$SDKMetric) this.instance).getConnectionTypeBytes();
        }

        @Override // com.vungle.ads.internal.protos.e
        public String getConnectionTypeDetail() {
            return ((Sdk$SDKMetric) this.instance).getConnectionTypeDetail();
        }

        @Override // com.vungle.ads.internal.protos.e
        public ByteString getConnectionTypeDetailBytes() {
            return ((Sdk$SDKMetric) this.instance).getConnectionTypeDetailBytes();
        }

        @Override // com.vungle.ads.internal.protos.e
        public String getCreativeId() {
            return ((Sdk$SDKMetric) this.instance).getCreativeId();
        }

        @Override // com.vungle.ads.internal.protos.e
        public ByteString getCreativeIdBytes() {
            return ((Sdk$SDKMetric) this.instance).getCreativeIdBytes();
        }

        @Override // com.vungle.ads.internal.protos.e
        public String getEventId() {
            return ((Sdk$SDKMetric) this.instance).getEventId();
        }

        @Override // com.vungle.ads.internal.protos.e
        public ByteString getEventIdBytes() {
            return ((Sdk$SDKMetric) this.instance).getEventIdBytes();
        }

        @Override // com.vungle.ads.internal.protos.e
        public String getMake() {
            return ((Sdk$SDKMetric) this.instance).getMake();
        }

        @Override // com.vungle.ads.internal.protos.e
        public ByteString getMakeBytes() {
            return ((Sdk$SDKMetric) this.instance).getMakeBytes();
        }

        @Override // com.vungle.ads.internal.protos.e
        public String getMeta() {
            return ((Sdk$SDKMetric) this.instance).getMeta();
        }

        @Override // com.vungle.ads.internal.protos.e
        public ByteString getMetaBytes() {
            return ((Sdk$SDKMetric) this.instance).getMetaBytes();
        }

        @Override // com.vungle.ads.internal.protos.e
        public String getModel() {
            return ((Sdk$SDKMetric) this.instance).getModel();
        }

        @Override // com.vungle.ads.internal.protos.e
        public ByteString getModelBytes() {
            return ((Sdk$SDKMetric) this.instance).getModelBytes();
        }

        @Override // com.vungle.ads.internal.protos.e
        public String getOs() {
            return ((Sdk$SDKMetric) this.instance).getOs();
        }

        @Override // com.vungle.ads.internal.protos.e
        public ByteString getOsBytes() {
            return ((Sdk$SDKMetric) this.instance).getOsBytes();
        }

        @Override // com.vungle.ads.internal.protos.e
        public String getOsVersion() {
            return ((Sdk$SDKMetric) this.instance).getOsVersion();
        }

        @Override // com.vungle.ads.internal.protos.e
        public ByteString getOsVersionBytes() {
            return ((Sdk$SDKMetric) this.instance).getOsVersionBytes();
        }

        @Override // com.vungle.ads.internal.protos.e
        public String getPlacementReferenceId() {
            return ((Sdk$SDKMetric) this.instance).getPlacementReferenceId();
        }

        @Override // com.vungle.ads.internal.protos.e
        public ByteString getPlacementReferenceIdBytes() {
            return ((Sdk$SDKMetric) this.instance).getPlacementReferenceIdBytes();
        }

        @Override // com.vungle.ads.internal.protos.e
        public String getSessionId() {
            return ((Sdk$SDKMetric) this.instance).getSessionId();
        }

        @Override // com.vungle.ads.internal.protos.e
        public ByteString getSessionIdBytes() {
            return ((Sdk$SDKMetric) this.instance).getSessionIdBytes();
        }

        @Override // com.vungle.ads.internal.protos.e
        public SDKMetricType getType() {
            return ((Sdk$SDKMetric) this.instance).getType();
        }

        @Override // com.vungle.ads.internal.protos.e
        public int getTypeValue() {
            return ((Sdk$SDKMetric) this.instance).getTypeValue();
        }

        @Override // com.vungle.ads.internal.protos.e
        public long getValue() {
            return ((Sdk$SDKMetric) this.instance).getValue();
        }

        public a setConnectionType(String r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$8000((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setConnectionTypeBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$8200((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setConnectionTypeDetail(String r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$8300((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setConnectionTypeDetailBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$8500((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setCreativeId(String r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$8900((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setCreativeIdBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$9100((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setEventId(String r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$9200((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setEventIdBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$9400((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setMake(String r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$6800((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setMakeBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$7000((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setMeta(String r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$6500((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setMetaBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$6700((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setModel(String r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$7100((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setModelBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$7300((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setOs(String r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$7400((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setOsBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$7600((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setOsVersion(String r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$7700((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setOsVersionBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$7900((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setPlacementReferenceId(String r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$8600((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setPlacementReferenceIdBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$8800((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setSessionId(String r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$9500((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setSessionIdBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$9700((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setType(SDKMetricType r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$6100((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setTypeValue(int r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$6000((Sdk$SDKMetric) this.instance, r2);
            return this;
        }

        public a setValue(long r2) {
            copyOnWrite();
            Sdk$SDKMetric.access$6300((Sdk$SDKMetric) this.instance, r2);
            return this;
        }
    }

    static {
        Sdk$SDKMetric r0 = new Sdk$SDKMetric();
        DEFAULT_INSTANCE = r0;
        GeneratedMessageLite.registerDefaultInstance(Sdk$SDKMetric.class, r0);
    }

    private Sdk$SDKMetric() {
        this.meta_ = "";
        this.make_ = "";
        this.model_ = "";
        this.os_ = "";
        this.osVersion_ = "";
        this.connectionType_ = "";
        this.connectionTypeDetail_ = "";
        this.placementReferenceId_ = "";
        this.creativeId_ = "";
        this.eventId_ = "";
        this.sessionId_ = "";
    }

    static /* synthetic */ Sdk$SDKMetric access$5900() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ void access$6000(Sdk$SDKMetric r0, int r1) {
        r0.setTypeValue(r1);
    }

    static /* synthetic */ void access$6100(Sdk$SDKMetric r0, SDKMetricType r1) {
        r0.setType(r1);
    }

    static /* synthetic */ void access$6200(Sdk$SDKMetric r0) {
        r0.clearType();
    }

    static /* synthetic */ void access$6300(Sdk$SDKMetric r0, long r1) {
        r0.setValue(r1);
    }

    static /* synthetic */ void access$6400(Sdk$SDKMetric r0) {
        r0.clearValue();
    }

    static /* synthetic */ void access$6500(Sdk$SDKMetric r0, String r1) {
        r0.setMeta(r1);
    }

    static /* synthetic */ void access$6600(Sdk$SDKMetric r0) {
        r0.clearMeta();
    }

    static /* synthetic */ void access$6700(Sdk$SDKMetric r0, ByteString r1) {
        r0.setMetaBytes(r1);
    }

    static /* synthetic */ void access$6800(Sdk$SDKMetric r0, String r1) {
        r0.setMake(r1);
    }

    static /* synthetic */ void access$6900(Sdk$SDKMetric r0) {
        r0.clearMake();
    }

    static /* synthetic */ void access$7000(Sdk$SDKMetric r0, ByteString r1) {
        r0.setMakeBytes(r1);
    }

    static /* synthetic */ void access$7100(Sdk$SDKMetric r0, String r1) {
        r0.setModel(r1);
    }

    static /* synthetic */ void access$7200(Sdk$SDKMetric r0) {
        r0.clearModel();
    }

    static /* synthetic */ void access$7300(Sdk$SDKMetric r0, ByteString r1) {
        r0.setModelBytes(r1);
    }

    static /* synthetic */ void access$7400(Sdk$SDKMetric r0, String r1) {
        r0.setOs(r1);
    }

    static /* synthetic */ void access$7500(Sdk$SDKMetric r0) {
        r0.clearOs();
    }

    static /* synthetic */ void access$7600(Sdk$SDKMetric r0, ByteString r1) {
        r0.setOsBytes(r1);
    }

    static /* synthetic */ void access$7700(Sdk$SDKMetric r0, String r1) {
        r0.setOsVersion(r1);
    }

    static /* synthetic */ void access$7800(Sdk$SDKMetric r0) {
        r0.clearOsVersion();
    }

    static /* synthetic */ void access$7900(Sdk$SDKMetric r0, ByteString r1) {
        r0.setOsVersionBytes(r1);
    }

    static /* synthetic */ void access$8000(Sdk$SDKMetric r0, String r1) {
        r0.setConnectionType(r1);
    }

    static /* synthetic */ void access$8100(Sdk$SDKMetric r0) {
        r0.clearConnectionType();
    }

    static /* synthetic */ void access$8200(Sdk$SDKMetric r0, ByteString r1) {
        r0.setConnectionTypeBytes(r1);
    }

    static /* synthetic */ void access$8300(Sdk$SDKMetric r0, String r1) {
        r0.setConnectionTypeDetail(r1);
    }

    static /* synthetic */ void access$8400(Sdk$SDKMetric r0) {
        r0.clearConnectionTypeDetail();
    }

    static /* synthetic */ void access$8500(Sdk$SDKMetric r0, ByteString r1) {
        r0.setConnectionTypeDetailBytes(r1);
    }

    static /* synthetic */ void access$8600(Sdk$SDKMetric r0, String r1) {
        r0.setPlacementReferenceId(r1);
    }

    static /* synthetic */ void access$8700(Sdk$SDKMetric r0) {
        r0.clearPlacementReferenceId();
    }

    static /* synthetic */ void access$8800(Sdk$SDKMetric r0, ByteString r1) {
        r0.setPlacementReferenceIdBytes(r1);
    }

    static /* synthetic */ void access$8900(Sdk$SDKMetric r0, String r1) {
        r0.setCreativeId(r1);
    }

    static /* synthetic */ void access$9000(Sdk$SDKMetric r0) {
        r0.clearCreativeId();
    }

    static /* synthetic */ void access$9100(Sdk$SDKMetric r0, ByteString r1) {
        r0.setCreativeIdBytes(r1);
    }

    static /* synthetic */ void access$9200(Sdk$SDKMetric r0, String r1) {
        r0.setEventId(r1);
    }

    static /* synthetic */ void access$9300(Sdk$SDKMetric r0) {
        r0.clearEventId();
    }

    static /* synthetic */ void access$9400(Sdk$SDKMetric r0, ByteString r1) {
        r0.setEventIdBytes(r1);
    }

    static /* synthetic */ void access$9500(Sdk$SDKMetric r0, String r1) {
        r0.setSessionId(r1);
    }

    static /* synthetic */ void access$9600(Sdk$SDKMetric r0) {
        r0.clearSessionId();
    }

    static /* synthetic */ void access$9700(Sdk$SDKMetric r0, ByteString r1) {
        r0.setSessionIdBytes(r1);
    }

    private void clearConnectionType() {
        this.connectionType_ = getDefaultInstance().getConnectionType();
    }

    private void clearConnectionTypeDetail() {
        this.connectionTypeDetail_ = getDefaultInstance().getConnectionTypeDetail();
    }

    private void clearCreativeId() {
        this.creativeId_ = getDefaultInstance().getCreativeId();
    }

    private void clearEventId() {
        this.eventId_ = getDefaultInstance().getEventId();
    }

    private void clearMake() {
        this.make_ = getDefaultInstance().getMake();
    }

    private void clearMeta() {
        this.meta_ = getDefaultInstance().getMeta();
    }

    private void clearModel() {
        this.model_ = getDefaultInstance().getModel();
    }

    private void clearOs() {
        this.os_ = getDefaultInstance().getOs();
    }

    private void clearOsVersion() {
        this.osVersion_ = getDefaultInstance().getOsVersion();
    }

    private void clearPlacementReferenceId() {
        this.placementReferenceId_ = getDefaultInstance().getPlacementReferenceId();
    }

    private void clearSessionId() {
        this.sessionId_ = getDefaultInstance().getSessionId();
    }

    private void clearType() {
        this.type_ = 0;
    }

    private void clearValue() {
        this.value_ = 0;
    }

    public static Sdk$SDKMetric getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static a newBuilder(Sdk$SDKMetric r1) {
        return DEFAULT_INSTANCE.createBuilder(r1);
    }

    public static Sdk$SDKMetric parseDelimitedFrom(InputStream r1) throws IOException {
        return (Sdk$SDKMetric) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKMetric parseDelimitedFrom(InputStream r1, o r2) throws IOException {
        return (Sdk$SDKMetric) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKMetric parseFrom(ByteString r1) throws InvalidProtocolBufferException {
        return (Sdk$SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKMetric parseFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
        return (Sdk$SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKMetric parseFrom(i r1) throws IOException {
        return (Sdk$SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKMetric parseFrom(i r1, o r2) throws IOException {
        return (Sdk$SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKMetric parseFrom(InputStream r1) throws IOException {
        return (Sdk$SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKMetric parseFrom(InputStream r1, o r2) throws IOException {
        return (Sdk$SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKMetric parseFrom(ByteBuffer r1) throws InvalidProtocolBufferException {
        return (Sdk$SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKMetric parseFrom(ByteBuffer r1, o r2) throws InvalidProtocolBufferException {
        return (Sdk$SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKMetric parseFrom(byte[] r1) throws InvalidProtocolBufferException {
        return (Sdk$SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKMetric parseFrom(byte[] r1, o r2) throws InvalidProtocolBufferException {
        return (Sdk$SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static v0<Sdk$SDKMetric> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setConnectionType(String r1) {
        r1.getClass();
        this.connectionType_ = r1;
    }

    private void setConnectionTypeBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.connectionType_ = r1.toStringUtf8();
    }

    private void setConnectionTypeDetail(String r1) {
        r1.getClass();
        this.connectionTypeDetail_ = r1;
    }

    private void setConnectionTypeDetailBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.connectionTypeDetail_ = r1.toStringUtf8();
    }

    private void setCreativeId(String r1) {
        r1.getClass();
        this.creativeId_ = r1;
    }

    private void setCreativeIdBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.creativeId_ = r1.toStringUtf8();
    }

    private void setEventId(String r1) {
        r1.getClass();
        this.eventId_ = r1;
    }

    private void setEventIdBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.eventId_ = r1.toStringUtf8();
    }

    private void setMake(String r1) {
        r1.getClass();
        this.make_ = r1;
    }

    private void setMakeBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.make_ = r1.toStringUtf8();
    }

    private void setMeta(String r1) {
        r1.getClass();
        this.meta_ = r1;
    }

    private void setMetaBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.meta_ = r1.toStringUtf8();
    }

    private void setModel(String r1) {
        r1.getClass();
        this.model_ = r1;
    }

    private void setModelBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.model_ = r1.toStringUtf8();
    }

    private void setOs(String r1) {
        r1.getClass();
        this.os_ = r1;
    }

    private void setOsBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.os_ = r1.toStringUtf8();
    }

    private void setOsVersion(String r1) {
        r1.getClass();
        this.osVersion_ = r1;
    }

    private void setOsVersionBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.osVersion_ = r1.toStringUtf8();
    }

    private void setPlacementReferenceId(String r1) {
        r1.getClass();
        this.placementReferenceId_ = r1;
    }

    private void setPlacementReferenceIdBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.placementReferenceId_ = r1.toStringUtf8();
    }

    private void setSessionId(String r1) {
        r1.getClass();
        this.sessionId_ = r1;
    }

    private void setSessionIdBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.sessionId_ = r1.toStringUtf8();
    }

    private void setType(SDKMetricType r1) {
        this.type_ = r1.getNumber();
    }

    private void setTypeValue(int r1) {
        this.type_ = r1;
    }

    private void setValue(long r1) {
        this.value_ = r1;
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
        v0<Sdk$SDKMetric> r6 = PARSER;
        if (r6 == null) goto L12;
    L21:
        return r6;
    L12:
        monitor-enter(Sdk$SDKMetric.class);
        r6 = PARSER;     // Catch: Throwable -> L18
        if (r6 != null) goto L16;
        r6 = new GeneratedMessageLite.c(DEFAULT_INSTANCE);     // Catch: Throwable -> L18
        PARSER = r6;     // Catch: Throwable -> L18
    L16:
        monitor-exit(Sdk$SDKMetric.class);     // Catch: Throwable -> L18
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
        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\r\u0000\u0000\u0001\r\r\u0000\u0000\u0000\u0001\f\u0002\u0002\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\fȈ\rȈ", new Object[]{"type_", "value_", "meta_", "make_", "model_", "os_", "osVersion_", "connectionType_", "connectionTypeDetail_", "placementReferenceId_", "creativeId_", "eventId_", "sessionId_"});
    L27:
        return new a(r5);
    L29:
        return new Sdk$SDKMetric();
    }

    @Override // com.vungle.ads.internal.protos.e
    public String getConnectionType() {
        return this.connectionType_;
    }

    @Override // com.vungle.ads.internal.protos.e
    public ByteString getConnectionTypeBytes() {
        return ByteString.copyFromUtf8(this.connectionType_);
    }

    @Override // com.vungle.ads.internal.protos.e
    public String getConnectionTypeDetail() {
        return this.connectionTypeDetail_;
    }

    @Override // com.vungle.ads.internal.protos.e
    public ByteString getConnectionTypeDetailBytes() {
        return ByteString.copyFromUtf8(this.connectionTypeDetail_);
    }

    @Override // com.vungle.ads.internal.protos.e
    public String getCreativeId() {
        return this.creativeId_;
    }

    @Override // com.vungle.ads.internal.protos.e
    public ByteString getCreativeIdBytes() {
        return ByteString.copyFromUtf8(this.creativeId_);
    }

    @Override // com.vungle.ads.internal.protos.e
    public String getEventId() {
        return this.eventId_;
    }

    @Override // com.vungle.ads.internal.protos.e
    public ByteString getEventIdBytes() {
        return ByteString.copyFromUtf8(this.eventId_);
    }

    @Override // com.vungle.ads.internal.protos.e
    public String getMake() {
        return this.make_;
    }

    @Override // com.vungle.ads.internal.protos.e
    public ByteString getMakeBytes() {
        return ByteString.copyFromUtf8(this.make_);
    }

    @Override // com.vungle.ads.internal.protos.e
    public String getMeta() {
        return this.meta_;
    }

    @Override // com.vungle.ads.internal.protos.e
    public ByteString getMetaBytes() {
        return ByteString.copyFromUtf8(this.meta_);
    }

    @Override // com.vungle.ads.internal.protos.e
    public String getModel() {
        return this.model_;
    }

    @Override // com.vungle.ads.internal.protos.e
    public ByteString getModelBytes() {
        return ByteString.copyFromUtf8(this.model_);
    }

    @Override // com.vungle.ads.internal.protos.e
    public String getOs() {
        return this.os_;
    }

    @Override // com.vungle.ads.internal.protos.e
    public ByteString getOsBytes() {
        return ByteString.copyFromUtf8(this.os_);
    }

    @Override // com.vungle.ads.internal.protos.e
    public String getOsVersion() {
        return this.osVersion_;
    }

    @Override // com.vungle.ads.internal.protos.e
    public ByteString getOsVersionBytes() {
        return ByteString.copyFromUtf8(this.osVersion_);
    }

    @Override // com.vungle.ads.internal.protos.e
    public String getPlacementReferenceId() {
        return this.placementReferenceId_;
    }

    @Override // com.vungle.ads.internal.protos.e
    public ByteString getPlacementReferenceIdBytes() {
        return ByteString.copyFromUtf8(this.placementReferenceId_);
    }

    @Override // com.vungle.ads.internal.protos.e
    public String getSessionId() {
        return this.sessionId_;
    }

    @Override // com.vungle.ads.internal.protos.e
    public ByteString getSessionIdBytes() {
        return ByteString.copyFromUtf8(this.sessionId_);
    }

    @Override // com.vungle.ads.internal.protos.e
    public SDKMetricType getType() {
        SDKMetricType r0 = SDKMetricType.forNumber(this.type_);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return SDKMetricType.UNRECOGNIZED;
    }

    @Override // com.vungle.ads.internal.protos.e
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.vungle.ads.internal.protos.e
    public long getValue() {
        return this.value_;
    }
}
