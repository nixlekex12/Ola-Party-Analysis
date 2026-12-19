package com.vungle.ads.internal.protos;

import com.applovin.mediation.MaxErrorCodes;
import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.i;
import com.google.protobuf.o;
import com.google.protobuf.v0;
import com.google.protobuf.x;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public final class Sdk$SDKError extends GeneratedMessageLite<Sdk$SDKError, a> implements d {
    private static final Sdk$SDKError DEFAULT_INSTANCE = null;
    private static volatile v0<Sdk$SDKError> PARSER;
    private long at_;
    private String connectionTypeDetailAndroid_;
    private String connectionTypeDetail_;
    private String connectionType_;
    private String creativeId_;
    private String eventId_;
    private String make_;
    private String message_;
    private String model_;
    private String osVersion_;
    private String os_;
    private String placementReferenceId_;
    private int reason_;
    private String sessionId_;

    public static final enum Reason extends Enum<Reason> implements x.c {
        private static final /* synthetic */ Reason[] $VALUES = null;
        public static final Reason AD_ALREADY_FAILED = null;
        public static final Reason AD_ALREADY_LOADED = null;
        public static final Reason AD_CLOSED_MISSING_HEARTBEAT = null;
        public static final Reason AD_CLOSED_TEMPLATE_ERROR = null;
        public static final Reason AD_CONSUMED = null;
        public static final Reason AD_EXPIRED = null;
        public static final Reason AD_EXPIRED_ON_PLAY = null;
        public static final Reason AD_HTML_FAILED_TO_LOAD = null;
        public static final Reason AD_INTERNAL_INTEGRATION_ERROR = null;
        public static final Reason AD_IS_LOADING = null;
        public static final Reason AD_IS_PLAYING = null;
        public static final Reason AD_LOAD_FAIL_RETRY_AFTER = null;
        public static final Reason AD_LOAD_TOO_FREQUENTLY = null;
        public static final Reason AD_NOT_LOADED = null;
        public static final Reason AD_NO_FILL = null;
        public static final Reason AD_PUBLISHER_MISMATCH = null;
        public static final Reason AD_RESPONSE_EMPTY = null;
        public static final Reason AD_RESPONSE_INVALID_TEMPLATE_TYPE = null;
        public static final Reason AD_RESPONSE_RETRY_AFTER = null;
        public static final Reason AD_RESPONSE_TIMED_OUT = null;
        public static final Reason AD_SERVER_ERROR = null;
        public static final Reason AD_WIN_NOTIFICATION_ERROR = null;
        public static final Reason ALREADY_INITIALIZED = null;
        public static final Reason API_FAILED_STATUS_CODE = null;
        public static final Reason API_REQUEST_ERROR = null;
        public static final Reason API_RESPONSE_DATA_ERROR = null;
        public static final Reason API_RESPONSE_DECODE_ERROR = null;
        public static final Reason ASSET_FAILED_INSUFFICIENT_SPACE = null;
        public static final Reason ASSET_FAILED_MAX_SPACE_EXCEEDED = null;
        public static final Reason ASSET_FAILED_STATUS_CODE = null;
        public static final Reason ASSET_FAILED_TO_DELETE = null;
        public static final Reason ASSET_REQUEST_ERROR = null;
        public static final Reason ASSET_RESPONSE_DATA_ERROR = null;
        public static final Reason ASSET_WRITE_ERROR = null;
        public static final Reason BANNER_VIEW_INVALID_SIZE = null;
        public static final Reason CONCURRENT_PLAYBACK_UNSUPPORTED = null;
        public static final Reason CONFIG_REFRESH_FAILED = null;
        public static final Reason CURRENTLY_INITIALIZING = null;
        public static final Reason DEEPLINK_OPEN_FAILED = null;
        public static final Reason EMPTY_TPAT_ERROR = null;
        public static final Reason EVALUATE_JAVASCRIPT_FAILED = null;
        public static final Reason GENERATE_JSON_DATA_ERROR = null;
        public static final Reason GZIP_ENCODE_ERROR = null;
        public static final Reason INVALID_ADS_ENDPOINT = null;
        public static final Reason INVALID_ADUNIT_BID_PAYLOAD = null;
        public static final Reason INVALID_APP_ID = null;
        public static final Reason INVALID_ASSET_URL = null;
        public static final Reason INVALID_BID_PAYLOAD = null;
        public static final Reason INVALID_CONFIG_RESPONSE = null;
        public static final Reason INVALID_CTA_URL = null;
        public static final Reason INVALID_EVENT_ID_ERROR = null;
        public static final Reason INVALID_GZIP_BID_PAYLOAD = null;
        public static final Reason INVALID_IFA_STATUS = null;
        public static final Reason INVALID_INDEX_URL = null;
        public static final Reason INVALID_JSON_BID_PAYLOAD = null;
        public static final Reason INVALID_LOG_ERROR_ENDPOINT = null;
        public static final Reason INVALID_METRICS_ENDPOINT = null;
        public static final Reason INVALID_PLACEMENT_ID = null;
        public static final Reason INVALID_PLAY_PARAMETER = null;
        public static final Reason INVALID_REQUEST_BUILDER_ERROR = null;
        public static final Reason INVALID_RI_ENDPOINT = null;
        public static final Reason INVALID_TEMPLATE_URL = null;
        public static final Reason INVALID_TPAT_KEY = null;
        public static final Reason INVALID_WATERFALL_PLACEMENT_ID = null;
        public static final Reason JSON_ENCODE_ERROR = null;
        public static final Reason JSON_PARAMS_ENCODE_ERROR = null;
        public static final Reason LINK_COMMAND_OPEN_FAILED = null;
        public static final Reason MRAID_BRIDGE_ERROR = null;
        public static final Reason MRAID_DOWNLOAD_JS_ERROR = null;
        public static final Reason MRAID_ERROR = null;
        public static final Reason MRAID_JS_CALL_EMPTY = null;
        public static final Reason MRAID_JS_COPY_FAILED = null;
        public static final Reason MRAID_JS_DOES_NOT_EXIST = null;
        public static final Reason MRAID_JS_WRITE_FAILED = null;
        public static final Reason NATIVE_ASSET_ERROR = null;
        public static final Reason OMSDK_COPY_ERROR = null;
        public static final Reason OMSDK_DOWNLOAD_JS_ERROR = null;
        public static final Reason OMSDK_JS_WRITE_FAILED = null;
        public static final Reason OUT_OF_MEMORY = null;
        public static final Reason PLACEMENT_AD_TYPE_MISMATCH = null;
        public static final Reason PLACEMENT_SLEEP = null;
        public static final Reason PRIVACY_URL_ERROR = null;
        public static final Reason PROTOBUF_SERIALIZATION_ERROR = null;
        public static final Reason REACHABILITY_INITIALIZATION_FAILED = null;
        public static final Reason SDK_NOT_INITIALIZED = null;
        public static final Reason STALE_CACHED_RESPONSE = null;
        public static final Reason STORE_KIT_LOAD_ERROR = null;
        public static final Reason STORE_KIT_PRESENTATION_ERROR = null;
        public static final Reason STORE_OVERLAY_LOAD_ERROR = null;
        public static final Reason STORE_OVERLAY_PRESENTATION_ERROR = null;
        public static final Reason STORE_REGION_CODE_ERROR = null;
        public static final Reason TEMPLATE_UNZIP_ERROR = null;
        public static final Reason TPAT_ERROR = null;
        public static final Reason TPAT_RETRY_FAILED = null;
        public static final Reason UNKNOWN_ERROR = null;
        public static final Reason UNKNOWN_RADIO_ACCESS_TECHNOLOGY = null;
        public static final Reason UNRECOGNIZED = null;
        public static final Reason USER_AGENT_ERROR = null;
        public static final Reason WEB_VIEW_FAILED_NAVIGATION = null;
        public static final Reason WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE = null;
        private static final x.d<Reason> internalValueMap = null;
        private final int value;

        class a implements x.d<Reason> {
            a() {
            }

            @Override // com.google.protobuf.x.d
            public /* bridge */ /* synthetic */ x.c findValueByNumber(int r1) {
                return findValueByNumber(r1);
            }

            @Override // com.google.protobuf.x.d
            public Reason findValueByNumber(int r1) {
                return Reason.forNumber(r1);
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
                if (Reason.forNumber(r1) == null) goto L5;
                return true;
            L5:
                return false;
            }
        }

        private static /* synthetic */ Reason[] $values() {
            return new Reason[]{UNKNOWN_ERROR, INVALID_APP_ID, CURRENTLY_INITIALIZING, ALREADY_INITIALIZED, SDK_NOT_INITIALIZED, USER_AGENT_ERROR, API_REQUEST_ERROR, API_RESPONSE_DATA_ERROR, API_RESPONSE_DECODE_ERROR, API_FAILED_STATUS_CODE, INVALID_TEMPLATE_URL, INVALID_REQUEST_BUILDER_ERROR, TEMPLATE_UNZIP_ERROR, INVALID_CTA_URL, INVALID_ASSET_URL, ASSET_REQUEST_ERROR, ASSET_RESPONSE_DATA_ERROR, ASSET_WRITE_ERROR, INVALID_INDEX_URL, GZIP_ENCODE_ERROR, ASSET_FAILED_STATUS_CODE, PROTOBUF_SERIALIZATION_ERROR, JSON_ENCODE_ERROR, TPAT_ERROR, INVALID_ADS_ENDPOINT, INVALID_RI_ENDPOINT, INVALID_LOG_ERROR_ENDPOINT, INVALID_METRICS_ENDPOINT, ASSET_FAILED_INSUFFICIENT_SPACE, ASSET_FAILED_MAX_SPACE_EXCEEDED, INVALID_TPAT_KEY, EMPTY_TPAT_ERROR, MRAID_DOWNLOAD_JS_ERROR, MRAID_JS_WRITE_FAILED, OMSDK_DOWNLOAD_JS_ERROR, OMSDK_JS_WRITE_FAILED, STORE_REGION_CODE_ERROR, INVALID_CONFIG_RESPONSE, PRIVACY_URL_ERROR, TPAT_RETRY_FAILED, CONFIG_REFRESH_FAILED, INVALID_EVENT_ID_ERROR, INVALID_PLACEMENT_ID, AD_CONSUMED, AD_IS_LOADING, AD_ALREADY_LOADED, AD_IS_PLAYING, AD_ALREADY_FAILED, PLACEMENT_AD_TYPE_MISMATCH, INVALID_BID_PAYLOAD, INVALID_JSON_BID_PAYLOAD, AD_NOT_LOADED, PLACEMENT_SLEEP, INVALID_ADUNIT_BID_PAYLOAD, INVALID_GZIP_BID_PAYLOAD, AD_RESPONSE_EMPTY, AD_RESPONSE_INVALID_TEMPLATE_TYPE, AD_RESPONSE_TIMED_OUT, MRAID_JS_DOES_NOT_EXIST, MRAID_JS_COPY_FAILED, AD_RESPONSE_RETRY_AFTER, AD_LOAD_FAIL_RETRY_AFTER, INVALID_WATERFALL_PLACEMENT_ID, STALE_CACHED_RESPONSE, AD_NO_FILL, AD_LOAD_TOO_FREQUENTLY, AD_SERVER_ERROR, AD_PUBLISHER_MISMATCH, AD_INTERNAL_INTEGRATION_ERROR, MRAID_ERROR, INVALID_IFA_STATUS, AD_EXPIRED, MRAID_BRIDGE_ERROR, AD_EXPIRED_ON_PLAY, AD_WIN_NOTIFICATION_ERROR, ASSET_FAILED_TO_DELETE, AD_HTML_FAILED_TO_LOAD, MRAID_JS_CALL_EMPTY, DEEPLINK_OPEN_FAILED, EVALUATE_JAVASCRIPT_FAILED, LINK_COMMAND_OPEN_FAILED, JSON_PARAMS_ENCODE_ERROR, GENERATE_JSON_DATA_ERROR, AD_CLOSED_TEMPLATE_ERROR, AD_CLOSED_MISSING_HEARTBEAT, CONCURRENT_PLAYBACK_UNSUPPORTED, BANNER_VIEW_INVALID_SIZE, NATIVE_ASSET_ERROR, WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE, WEB_VIEW_FAILED_NAVIGATION, STORE_KIT_LOAD_ERROR, OMSDK_COPY_ERROR, STORE_OVERLAY_LOAD_ERROR, REACHABILITY_INITIALIZATION_FAILED, UNKNOWN_RADIO_ACCESS_TECHNOLOGY, STORE_KIT_PRESENTATION_ERROR, STORE_OVERLAY_PRESENTATION_ERROR, INVALID_PLAY_PARAMETER, OUT_OF_MEMORY, UNRECOGNIZED};
        }

        static {
            UNKNOWN_ERROR = new Reason("UNKNOWN_ERROR", 0, 0);
            INVALID_APP_ID = new Reason("INVALID_APP_ID", 1, 2);
            CURRENTLY_INITIALIZING = new Reason("CURRENTLY_INITIALIZING", 2, 3);
            ALREADY_INITIALIZED = new Reason("ALREADY_INITIALIZED", 3, 4);
            SDK_NOT_INITIALIZED = new Reason("SDK_NOT_INITIALIZED", 4, 6);
            USER_AGENT_ERROR = new Reason("USER_AGENT_ERROR", 5, 7);
            API_REQUEST_ERROR = new Reason("API_REQUEST_ERROR", 6, 101);
            API_RESPONSE_DATA_ERROR = new Reason("API_RESPONSE_DATA_ERROR", 7, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
            API_RESPONSE_DECODE_ERROR = new Reason("API_RESPONSE_DECODE_ERROR", 8, 103);
            API_FAILED_STATUS_CODE = new Reason("API_FAILED_STATUS_CODE", 9, LocationRequest.PRIORITY_LOW_POWER);
            INVALID_TEMPLATE_URL = new Reason("INVALID_TEMPLATE_URL", 10, LocationRequest.PRIORITY_NO_POWER);
            INVALID_REQUEST_BUILDER_ERROR = new Reason("INVALID_REQUEST_BUILDER_ERROR", 11, 106);
            TEMPLATE_UNZIP_ERROR = new Reason("TEMPLATE_UNZIP_ERROR", 12, 109);
            INVALID_CTA_URL = new Reason("INVALID_CTA_URL", 13, 110);
            INVALID_ASSET_URL = new Reason("INVALID_ASSET_URL", 14, 111);
            ASSET_REQUEST_ERROR = new Reason("ASSET_REQUEST_ERROR", 15, 112);
            ASSET_RESPONSE_DATA_ERROR = new Reason("ASSET_RESPONSE_DATA_ERROR", 16, 113);
            ASSET_WRITE_ERROR = new Reason("ASSET_WRITE_ERROR", 17, 114);
            INVALID_INDEX_URL = new Reason("INVALID_INDEX_URL", 18, 115);
            GZIP_ENCODE_ERROR = new Reason("GZIP_ENCODE_ERROR", 19, 116);
            ASSET_FAILED_STATUS_CODE = new Reason("ASSET_FAILED_STATUS_CODE", 20, 117);
            PROTOBUF_SERIALIZATION_ERROR = new Reason("PROTOBUF_SERIALIZATION_ERROR", 21, 118);
            JSON_ENCODE_ERROR = new Reason("JSON_ENCODE_ERROR", 22, 119);
            TPAT_ERROR = new Reason("TPAT_ERROR", 23, 121);
            INVALID_ADS_ENDPOINT = new Reason("INVALID_ADS_ENDPOINT", 24, 122);
            INVALID_RI_ENDPOINT = new Reason("INVALID_RI_ENDPOINT", 25, 123);
            INVALID_LOG_ERROR_ENDPOINT = new Reason("INVALID_LOG_ERROR_ENDPOINT", 26, 124);
            INVALID_METRICS_ENDPOINT = new Reason("INVALID_METRICS_ENDPOINT", 27, 125);
            ASSET_FAILED_INSUFFICIENT_SPACE = new Reason("ASSET_FAILED_INSUFFICIENT_SPACE", 28, 126);
            ASSET_FAILED_MAX_SPACE_EXCEEDED = new Reason("ASSET_FAILED_MAX_SPACE_EXCEEDED", 29, 127);
            INVALID_TPAT_KEY = new Reason("INVALID_TPAT_KEY", 30, TJ.FLAG_FORCESSE3);
            EMPTY_TPAT_ERROR = new Reason("EMPTY_TPAT_ERROR", 31, 129);
            MRAID_DOWNLOAD_JS_ERROR = new Reason("MRAID_DOWNLOAD_JS_ERROR", 32, 130);
            MRAID_JS_WRITE_FAILED = new Reason("MRAID_JS_WRITE_FAILED", 33, 131);
            OMSDK_DOWNLOAD_JS_ERROR = new Reason("OMSDK_DOWNLOAD_JS_ERROR", 34, 132);
            OMSDK_JS_WRITE_FAILED = new Reason("OMSDK_JS_WRITE_FAILED", 35, 133);
            STORE_REGION_CODE_ERROR = new Reason("STORE_REGION_CODE_ERROR", 36, 134);
            INVALID_CONFIG_RESPONSE = new Reason("INVALID_CONFIG_RESPONSE", 37, 135);
            PRIVACY_URL_ERROR = new Reason("PRIVACY_URL_ERROR", 38, 136);
            TPAT_RETRY_FAILED = new Reason("TPAT_RETRY_FAILED", 39, 137);
            CONFIG_REFRESH_FAILED = new Reason("CONFIG_REFRESH_FAILED", 40, 138);
            INVALID_EVENT_ID_ERROR = new Reason("INVALID_EVENT_ID_ERROR", 41, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
            INVALID_PLACEMENT_ID = new Reason("INVALID_PLACEMENT_ID", 42, 201);
            AD_CONSUMED = new Reason("AD_CONSUMED", 43, 202);
            AD_IS_LOADING = new Reason("AD_IS_LOADING", 44, 203);
            AD_ALREADY_LOADED = new Reason("AD_ALREADY_LOADED", 45, MaxErrorCodes.NO_FILL);
            AD_IS_PLAYING = new Reason("AD_IS_PLAYING", 46, 205);
            AD_ALREADY_FAILED = new Reason("AD_ALREADY_FAILED", 47, 206);
            PLACEMENT_AD_TYPE_MISMATCH = new Reason("PLACEMENT_AD_TYPE_MISMATCH", 48, 207);
            INVALID_BID_PAYLOAD = new Reason("INVALID_BID_PAYLOAD", 49, 208);
            INVALID_JSON_BID_PAYLOAD = new Reason("INVALID_JSON_BID_PAYLOAD", 50, 209);
            AD_NOT_LOADED = new Reason("AD_NOT_LOADED", 51, 210);
            PLACEMENT_SLEEP = new Reason("PLACEMENT_SLEEP", 52, 212);
            INVALID_ADUNIT_BID_PAYLOAD = new Reason("INVALID_ADUNIT_BID_PAYLOAD", 53, 213);
            INVALID_GZIP_BID_PAYLOAD = new Reason("INVALID_GZIP_BID_PAYLOAD", 54, 214);
            AD_RESPONSE_EMPTY = new Reason("AD_RESPONSE_EMPTY", 55, 215);
            AD_RESPONSE_INVALID_TEMPLATE_TYPE = new Reason("AD_RESPONSE_INVALID_TEMPLATE_TYPE", 56, 216);
            AD_RESPONSE_TIMED_OUT = new Reason("AD_RESPONSE_TIMED_OUT", 57, 217);
            MRAID_JS_DOES_NOT_EXIST = new Reason("MRAID_JS_DOES_NOT_EXIST", 58, 218);
            MRAID_JS_COPY_FAILED = new Reason("MRAID_JS_COPY_FAILED", 59, 219);
            AD_RESPONSE_RETRY_AFTER = new Reason("AD_RESPONSE_RETRY_AFTER", 60, 220);
            AD_LOAD_FAIL_RETRY_AFTER = new Reason("AD_LOAD_FAIL_RETRY_AFTER", 61, 221);
            INVALID_WATERFALL_PLACEMENT_ID = new Reason("INVALID_WATERFALL_PLACEMENT_ID", 62, 222);
            STALE_CACHED_RESPONSE = new Reason("STALE_CACHED_RESPONSE", 63, 223);
            AD_NO_FILL = new Reason("AD_NO_FILL", 64, 10001);
            AD_LOAD_TOO_FREQUENTLY = new Reason("AD_LOAD_TOO_FREQUENTLY", 65, 10002);
            AD_SERVER_ERROR = new Reason("AD_SERVER_ERROR", 66, 20001);
            AD_PUBLISHER_MISMATCH = new Reason("AD_PUBLISHER_MISMATCH", 67, 30001);
            AD_INTERNAL_INTEGRATION_ERROR = new Reason("AD_INTERNAL_INTEGRATION_ERROR", 68, 30002);
            MRAID_ERROR = new Reason("MRAID_ERROR", 69, 301);
            INVALID_IFA_STATUS = new Reason("INVALID_IFA_STATUS", 70, 302);
            AD_EXPIRED = new Reason("AD_EXPIRED", 71, 304);
            MRAID_BRIDGE_ERROR = new Reason("MRAID_BRIDGE_ERROR", 72, 305);
            AD_EXPIRED_ON_PLAY = new Reason("AD_EXPIRED_ON_PLAY", 73, 307);
            AD_WIN_NOTIFICATION_ERROR = new Reason("AD_WIN_NOTIFICATION_ERROR", 74, 308);
            ASSET_FAILED_TO_DELETE = new Reason("ASSET_FAILED_TO_DELETE", 75, 309);
            AD_HTML_FAILED_TO_LOAD = new Reason("AD_HTML_FAILED_TO_LOAD", 76, 310);
            MRAID_JS_CALL_EMPTY = new Reason("MRAID_JS_CALL_EMPTY", 77, 311);
            DEEPLINK_OPEN_FAILED = new Reason("DEEPLINK_OPEN_FAILED", 78, 312);
            EVALUATE_JAVASCRIPT_FAILED = new Reason("EVALUATE_JAVASCRIPT_FAILED", 79, 313);
            LINK_COMMAND_OPEN_FAILED = new Reason("LINK_COMMAND_OPEN_FAILED", 80, 314);
            JSON_PARAMS_ENCODE_ERROR = new Reason("JSON_PARAMS_ENCODE_ERROR", 81, 315);
            GENERATE_JSON_DATA_ERROR = new Reason("GENERATE_JSON_DATA_ERROR", 82, 316);
            AD_CLOSED_TEMPLATE_ERROR = new Reason("AD_CLOSED_TEMPLATE_ERROR", 83, 317);
            AD_CLOSED_MISSING_HEARTBEAT = new Reason("AD_CLOSED_MISSING_HEARTBEAT", 84, 318);
            CONCURRENT_PLAYBACK_UNSUPPORTED = new Reason("CONCURRENT_PLAYBACK_UNSUPPORTED", 85, 400);
            BANNER_VIEW_INVALID_SIZE = new Reason("BANNER_VIEW_INVALID_SIZE", 86, 500);
            NATIVE_ASSET_ERROR = new Reason("NATIVE_ASSET_ERROR", 87, 600);
            WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE = new Reason("WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE", 88, AdError.SERVER_ERROR_CODE);
            WEB_VIEW_FAILED_NAVIGATION = new Reason("WEB_VIEW_FAILED_NAVIGATION", 89, AdError.INTERNAL_ERROR_CODE);
            STORE_KIT_LOAD_ERROR = new Reason("STORE_KIT_LOAD_ERROR", 90, AdError.CACHE_ERROR_CODE);
            OMSDK_COPY_ERROR = new Reason("OMSDK_COPY_ERROR", 91, AdError.INTERNAL_ERROR_2003);
            STORE_OVERLAY_LOAD_ERROR = new Reason("STORE_OVERLAY_LOAD_ERROR", 92, AdError.INTERNAL_ERROR_2004);
            REACHABILITY_INITIALIZATION_FAILED = new Reason("REACHABILITY_INITIALIZATION_FAILED", 93, 2005);
            UNKNOWN_RADIO_ACCESS_TECHNOLOGY = new Reason("UNKNOWN_RADIO_ACCESS_TECHNOLOGY", 94, AdError.INTERNAL_ERROR_2006);
            STORE_KIT_PRESENTATION_ERROR = new Reason("STORE_KIT_PRESENTATION_ERROR", 95, 2007);
            STORE_OVERLAY_PRESENTATION_ERROR = new Reason("STORE_OVERLAY_PRESENTATION_ERROR", 96, AdError.REMOTE_ADS_SERVICE_ERROR);
            INVALID_PLAY_PARAMETER = new Reason("INVALID_PLAY_PARAMETER", 97, AdError.INTERSTITIAL_AD_TIMEOUT);
            OUT_OF_MEMORY = new Reason("OUT_OF_MEMORY", 98, AdError.MEDIATION_ERROR_CODE);
            UNRECOGNIZED = new Reason("UNRECOGNIZED", 99, -1);
            $VALUES = $values();
            internalValueMap = new a();
        }

        private Reason(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static Reason forNumber(int r1) {
            if (r1 == 0) goto L226;
            if (r1 == 2) goto L224;
            if (r1 == 3) goto L222;
            if (r1 == 4) goto L220;
            if (r1 == 6) goto L218;
            if (r1 == 7) goto L216;
            if (r1 == 301) goto L214;
            if (r1 == 302) goto L212;
            if (r1 == 304) goto L210;
            if (r1 == 305) goto L208;
            switch(r1) {
                case 0: goto L226;
                case 121: goto L206;
                case 122: goto L204;
                case 123: goto L202;
                case 124: goto L200;
                case 125: goto L198;
                case 126: goto L196;
                case 127: goto L194;
                case 128: goto L192;
                case 129: goto L190;
                case 130: goto L188;
                case 131: goto L186;
                case 132: goto L184;
                case 133: goto L182;
                case 134: goto L180;
                case 135: goto L178;
                case 136: goto L176;
                case 137: goto L174;
                case 138: goto L172;
                case 400: goto L170;
                case 500: goto L168;
                case 600: goto L166;
                case 2000: goto L164;
                case 2001: goto L162;
                case 2002: goto L160;
                case 2003: goto L158;
                case 2004: goto L156;
                case 2005: goto L154;
                case 2006: goto L152;
                case 2007: goto L150;
                case 2008: goto L148;
                case 2009: goto L146;
                case 3001: goto L144;
                case 10001: goto L142;
                case 10002: goto L140;
                case 20001: goto L138;
                case 30001: goto L136;
                case 30002: goto L134;
                default: goto L22;
            };
        L22:
            switch(r1) {
                case 101: goto L132;
                case 102: goto L130;
                case 103: goto L128;
                case 104: goto L126;
                case 105: goto L124;
                case 106: goto L122;
                default: goto L23;
            };
        L23:
            switch(r1) {
                case 109: goto L120;
                case 110: goto L118;
                case 111: goto L116;
                case 112: goto L114;
                case 113: goto L112;
                case 114: goto L110;
                case 115: goto L108;
                case 116: goto L106;
                case 117: goto L104;
                case 118: goto L102;
                case 119: goto L100;
                default: goto L24;
            };
        L24:
            switch(r1) {
                case 200: goto L98;
                case 201: goto L96;
                case 202: goto L94;
                case 203: goto L92;
                case 204: goto L90;
                case 205: goto L88;
                case 206: goto L86;
                case 207: goto L84;
                case 208: goto L82;
                case 209: goto L80;
                case 210: goto L78;
                default: goto L25;
            };
        L25:
            switch(r1) {
                case 212: goto L76;
                case 213: goto L74;
                case 214: goto L72;
                case 215: goto L70;
                case 216: goto L68;
                case 217: goto L66;
                case 218: goto L64;
                case 219: goto L62;
                case 220: goto L60;
                case 221: goto L58;
                case 222: goto L56;
                case 223: goto L54;
                default: goto L26;
            };
        L26:
            switch(r1) {
                case 307: goto L52;
                case 308: goto L50;
                case 309: goto L48;
                case 310: goto L46;
                case 311: goto L44;
                case 312: goto L42;
                case 313: goto L40;
                case 314: goto L38;
                case 315: goto L36;
                case 316: goto L34;
                case 317: goto L32;
                case 318: goto L30;
                default: goto L27;
            };
        L27:
            return null;
        L30:
            return AD_CLOSED_MISSING_HEARTBEAT;
        L32:
            return AD_CLOSED_TEMPLATE_ERROR;
        L34:
            return GENERATE_JSON_DATA_ERROR;
        L36:
            return JSON_PARAMS_ENCODE_ERROR;
        L38:
            return LINK_COMMAND_OPEN_FAILED;
        L40:
            return EVALUATE_JAVASCRIPT_FAILED;
        L42:
            return DEEPLINK_OPEN_FAILED;
        L44:
            return MRAID_JS_CALL_EMPTY;
        L46:
            return AD_HTML_FAILED_TO_LOAD;
        L48:
            return ASSET_FAILED_TO_DELETE;
        L50:
            return AD_WIN_NOTIFICATION_ERROR;
        L52:
            return AD_EXPIRED_ON_PLAY;
        L54:
            return STALE_CACHED_RESPONSE;
        L56:
            return INVALID_WATERFALL_PLACEMENT_ID;
        L58:
            return AD_LOAD_FAIL_RETRY_AFTER;
        L60:
            return AD_RESPONSE_RETRY_AFTER;
        L62:
            return MRAID_JS_COPY_FAILED;
        L64:
            return MRAID_JS_DOES_NOT_EXIST;
        L66:
            return AD_RESPONSE_TIMED_OUT;
        L68:
            return AD_RESPONSE_INVALID_TEMPLATE_TYPE;
        L70:
            return AD_RESPONSE_EMPTY;
        L72:
            return INVALID_GZIP_BID_PAYLOAD;
        L74:
            return INVALID_ADUNIT_BID_PAYLOAD;
        L76:
            return PLACEMENT_SLEEP;
        L78:
            return AD_NOT_LOADED;
        L80:
            return INVALID_JSON_BID_PAYLOAD;
        L82:
            return INVALID_BID_PAYLOAD;
        L84:
            return PLACEMENT_AD_TYPE_MISMATCH;
        L86:
            return AD_ALREADY_FAILED;
        L88:
            return AD_IS_PLAYING;
        L90:
            return AD_ALREADY_LOADED;
        L92:
            return AD_IS_LOADING;
        L94:
            return AD_CONSUMED;
        L96:
            return INVALID_PLACEMENT_ID;
        L98:
            return INVALID_EVENT_ID_ERROR;
        L100:
            return JSON_ENCODE_ERROR;
        L102:
            return PROTOBUF_SERIALIZATION_ERROR;
        L104:
            return ASSET_FAILED_STATUS_CODE;
        L106:
            return GZIP_ENCODE_ERROR;
        L108:
            return INVALID_INDEX_URL;
        L110:
            return ASSET_WRITE_ERROR;
        L112:
            return ASSET_RESPONSE_DATA_ERROR;
        L114:
            return ASSET_REQUEST_ERROR;
        L116:
            return INVALID_ASSET_URL;
        L118:
            return INVALID_CTA_URL;
        L120:
            return TEMPLATE_UNZIP_ERROR;
        L122:
            return INVALID_REQUEST_BUILDER_ERROR;
        L124:
            return INVALID_TEMPLATE_URL;
        L126:
            return API_FAILED_STATUS_CODE;
        L128:
            return API_RESPONSE_DECODE_ERROR;
        L130:
            return API_RESPONSE_DATA_ERROR;
        L132:
            return API_REQUEST_ERROR;
        L134:
            return AD_INTERNAL_INTEGRATION_ERROR;
        L136:
            return AD_PUBLISHER_MISMATCH;
        L138:
            return AD_SERVER_ERROR;
        L140:
            return AD_LOAD_TOO_FREQUENTLY;
        L142:
            return AD_NO_FILL;
        L144:
            return OUT_OF_MEMORY;
        L146:
            return INVALID_PLAY_PARAMETER;
        L148:
            return STORE_OVERLAY_PRESENTATION_ERROR;
        L150:
            return STORE_KIT_PRESENTATION_ERROR;
        L152:
            return UNKNOWN_RADIO_ACCESS_TECHNOLOGY;
        L154:
            return REACHABILITY_INITIALIZATION_FAILED;
        L156:
            return STORE_OVERLAY_LOAD_ERROR;
        L158:
            return OMSDK_COPY_ERROR;
        L160:
            return STORE_KIT_LOAD_ERROR;
        L162:
            return WEB_VIEW_FAILED_NAVIGATION;
        L164:
            return WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE;
        L166:
            return NATIVE_ASSET_ERROR;
        L168:
            return BANNER_VIEW_INVALID_SIZE;
        L170:
            return CONCURRENT_PLAYBACK_UNSUPPORTED;
        L172:
            return CONFIG_REFRESH_FAILED;
        L174:
            return TPAT_RETRY_FAILED;
        L176:
            return PRIVACY_URL_ERROR;
        L178:
            return INVALID_CONFIG_RESPONSE;
        L180:
            return STORE_REGION_CODE_ERROR;
        L182:
            return OMSDK_JS_WRITE_FAILED;
        L184:
            return OMSDK_DOWNLOAD_JS_ERROR;
        L186:
            return MRAID_JS_WRITE_FAILED;
        L188:
            return MRAID_DOWNLOAD_JS_ERROR;
        L190:
            return EMPTY_TPAT_ERROR;
        L192:
            return INVALID_TPAT_KEY;
        L194:
            return ASSET_FAILED_MAX_SPACE_EXCEEDED;
        L196:
            return ASSET_FAILED_INSUFFICIENT_SPACE;
        L198:
            return INVALID_METRICS_ENDPOINT;
        L200:
            return INVALID_LOG_ERROR_ENDPOINT;
        L202:
            return INVALID_RI_ENDPOINT;
        L204:
            return INVALID_ADS_ENDPOINT;
        L206:
            return TPAT_ERROR;
        L208:
            return MRAID_BRIDGE_ERROR;
        L210:
            return AD_EXPIRED;
        L212:
            return INVALID_IFA_STATUS;
        L214:
            return MRAID_ERROR;
        L216:
            return USER_AGENT_ERROR;
        L218:
            return SDK_NOT_INITIALIZED;
        L220:
            return ALREADY_INITIALIZED;
        L222:
            return CURRENTLY_INITIALIZING;
        L224:
            return INVALID_APP_ID;
        L226:
            return UNKNOWN_ERROR;
        }

        public static x.d<Reason> internalGetValueMap() {
            return internalValueMap;
        }

        public static x.e internalGetVerifier() {
            return b.INSTANCE;
        }

        @Deprecated
        public static Reason valueOf(int r0) {
            return forNumber(r0);
        }

        public static Reason valueOf(String r1) {
            return (Reason) Enum.valueOf(Reason.class, r1);
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.x.c
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    public static final class a extends GeneratedMessageLite.b<Sdk$SDKError, a> implements d {
        private a() {
            super(Sdk$SDKError.access$800());
        }

        /* synthetic */ a(com.vungle.ads.internal.protos.a r1) {
            this();
        }

        public a clearAt() {
            copyOnWrite();
            Sdk$SDKError.access$1000((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearConnectionType() {
            copyOnWrite();
            Sdk$SDKError.access$3300((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearConnectionTypeDetail() {
            copyOnWrite();
            Sdk$SDKError.access$3600((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearConnectionTypeDetailAndroid() {
            copyOnWrite();
            Sdk$SDKError.access$4800((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearCreativeId() {
            copyOnWrite();
            Sdk$SDKError.access$4200((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearEventId() {
            copyOnWrite();
            Sdk$SDKError.access$1800((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearMake() {
            copyOnWrite();
            Sdk$SDKError.access$2100((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearMessage() {
            copyOnWrite();
            Sdk$SDKError.access$1500((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearModel() {
            copyOnWrite();
            Sdk$SDKError.access$2400((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearOs() {
            copyOnWrite();
            Sdk$SDKError.access$2700((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearOsVersion() {
            copyOnWrite();
            Sdk$SDKError.access$3000((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearPlacementReferenceId() {
            copyOnWrite();
            Sdk$SDKError.access$3900((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearReason() {
            copyOnWrite();
            Sdk$SDKError.access$1300((Sdk$SDKError) this.instance);
            return this;
        }

        public a clearSessionId() {
            copyOnWrite();
            Sdk$SDKError.access$4500((Sdk$SDKError) this.instance);
            return this;
        }

        @Override // com.vungle.ads.internal.protos.d
        public long getAt() {
            return ((Sdk$SDKError) this.instance).getAt();
        }

        @Override // com.vungle.ads.internal.protos.d
        public String getConnectionType() {
            return ((Sdk$SDKError) this.instance).getConnectionType();
        }

        @Override // com.vungle.ads.internal.protos.d
        public ByteString getConnectionTypeBytes() {
            return ((Sdk$SDKError) this.instance).getConnectionTypeBytes();
        }

        @Override // com.vungle.ads.internal.protos.d
        public String getConnectionTypeDetail() {
            return ((Sdk$SDKError) this.instance).getConnectionTypeDetail();
        }

        @Override // com.vungle.ads.internal.protos.d
        public String getConnectionTypeDetailAndroid() {
            return ((Sdk$SDKError) this.instance).getConnectionTypeDetailAndroid();
        }

        @Override // com.vungle.ads.internal.protos.d
        public ByteString getConnectionTypeDetailAndroidBytes() {
            return ((Sdk$SDKError) this.instance).getConnectionTypeDetailAndroidBytes();
        }

        @Override // com.vungle.ads.internal.protos.d
        public ByteString getConnectionTypeDetailBytes() {
            return ((Sdk$SDKError) this.instance).getConnectionTypeDetailBytes();
        }

        @Override // com.vungle.ads.internal.protos.d
        public String getCreativeId() {
            return ((Sdk$SDKError) this.instance).getCreativeId();
        }

        @Override // com.vungle.ads.internal.protos.d
        public ByteString getCreativeIdBytes() {
            return ((Sdk$SDKError) this.instance).getCreativeIdBytes();
        }

        @Override // com.vungle.ads.internal.protos.d
        public String getEventId() {
            return ((Sdk$SDKError) this.instance).getEventId();
        }

        @Override // com.vungle.ads.internal.protos.d
        public ByteString getEventIdBytes() {
            return ((Sdk$SDKError) this.instance).getEventIdBytes();
        }

        @Override // com.vungle.ads.internal.protos.d
        public String getMake() {
            return ((Sdk$SDKError) this.instance).getMake();
        }

        @Override // com.vungle.ads.internal.protos.d
        public ByteString getMakeBytes() {
            return ((Sdk$SDKError) this.instance).getMakeBytes();
        }

        @Override // com.vungle.ads.internal.protos.d
        public String getMessage() {
            return ((Sdk$SDKError) this.instance).getMessage();
        }

        @Override // com.vungle.ads.internal.protos.d
        public ByteString getMessageBytes() {
            return ((Sdk$SDKError) this.instance).getMessageBytes();
        }

        @Override // com.vungle.ads.internal.protos.d
        public String getModel() {
            return ((Sdk$SDKError) this.instance).getModel();
        }

        @Override // com.vungle.ads.internal.protos.d
        public ByteString getModelBytes() {
            return ((Sdk$SDKError) this.instance).getModelBytes();
        }

        @Override // com.vungle.ads.internal.protos.d
        public String getOs() {
            return ((Sdk$SDKError) this.instance).getOs();
        }

        @Override // com.vungle.ads.internal.protos.d
        public ByteString getOsBytes() {
            return ((Sdk$SDKError) this.instance).getOsBytes();
        }

        @Override // com.vungle.ads.internal.protos.d
        public String getOsVersion() {
            return ((Sdk$SDKError) this.instance).getOsVersion();
        }

        @Override // com.vungle.ads.internal.protos.d
        public ByteString getOsVersionBytes() {
            return ((Sdk$SDKError) this.instance).getOsVersionBytes();
        }

        @Override // com.vungle.ads.internal.protos.d
        public String getPlacementReferenceId() {
            return ((Sdk$SDKError) this.instance).getPlacementReferenceId();
        }

        @Override // com.vungle.ads.internal.protos.d
        public ByteString getPlacementReferenceIdBytes() {
            return ((Sdk$SDKError) this.instance).getPlacementReferenceIdBytes();
        }

        @Override // com.vungle.ads.internal.protos.d
        public Reason getReason() {
            return ((Sdk$SDKError) this.instance).getReason();
        }

        @Override // com.vungle.ads.internal.protos.d
        public int getReasonValue() {
            return ((Sdk$SDKError) this.instance).getReasonValue();
        }

        @Override // com.vungle.ads.internal.protos.d
        public String getSessionId() {
            return ((Sdk$SDKError) this.instance).getSessionId();
        }

        @Override // com.vungle.ads.internal.protos.d
        public ByteString getSessionIdBytes() {
            return ((Sdk$SDKError) this.instance).getSessionIdBytes();
        }

        public a setAt(long r2) {
            copyOnWrite();
            Sdk$SDKError.access$900((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setConnectionType(String r2) {
            copyOnWrite();
            Sdk$SDKError.access$3200((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setConnectionTypeBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKError.access$3400((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setConnectionTypeDetail(String r2) {
            copyOnWrite();
            Sdk$SDKError.access$3500((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setConnectionTypeDetailAndroid(String r2) {
            copyOnWrite();
            Sdk$SDKError.access$4700((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setConnectionTypeDetailAndroidBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKError.access$4900((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setConnectionTypeDetailBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKError.access$3700((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setCreativeId(String r2) {
            copyOnWrite();
            Sdk$SDKError.access$4100((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setCreativeIdBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKError.access$4300((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setEventId(String r2) {
            copyOnWrite();
            Sdk$SDKError.access$1700((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setEventIdBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKError.access$1900((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setMake(String r2) {
            copyOnWrite();
            Sdk$SDKError.access$2000((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setMakeBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKError.access$2200((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setMessage(String r2) {
            copyOnWrite();
            Sdk$SDKError.access$1400((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setMessageBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKError.access$1600((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setModel(String r2) {
            copyOnWrite();
            Sdk$SDKError.access$2300((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setModelBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKError.access$2500((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setOs(String r2) {
            copyOnWrite();
            Sdk$SDKError.access$2600((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setOsBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKError.access$2800((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setOsVersion(String r2) {
            copyOnWrite();
            Sdk$SDKError.access$2900((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setOsVersionBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKError.access$3100((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setPlacementReferenceId(String r2) {
            copyOnWrite();
            Sdk$SDKError.access$3800((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setPlacementReferenceIdBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKError.access$4000((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setReason(Reason r2) {
            copyOnWrite();
            Sdk$SDKError.access$1200((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setReasonValue(int r2) {
            copyOnWrite();
            Sdk$SDKError.access$1100((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setSessionId(String r2) {
            copyOnWrite();
            Sdk$SDKError.access$4400((Sdk$SDKError) this.instance, r2);
            return this;
        }

        public a setSessionIdBytes(ByteString r2) {
            copyOnWrite();
            Sdk$SDKError.access$4600((Sdk$SDKError) this.instance, r2);
            return this;
        }
    }

    static {
        Sdk$SDKError r0 = new Sdk$SDKError();
        DEFAULT_INSTANCE = r0;
        GeneratedMessageLite.registerDefaultInstance(Sdk$SDKError.class, r0);
    }

    private Sdk$SDKError() {
        this.message_ = "";
        this.eventId_ = "";
        this.make_ = "";
        this.model_ = "";
        this.os_ = "";
        this.osVersion_ = "";
        this.connectionType_ = "";
        this.connectionTypeDetail_ = "";
        this.placementReferenceId_ = "";
        this.creativeId_ = "";
        this.sessionId_ = "";
        this.connectionTypeDetailAndroid_ = "";
    }

    static /* synthetic */ void access$1000(Sdk$SDKError r0) {
        r0.clearAt();
    }

    static /* synthetic */ void access$1100(Sdk$SDKError r0, int r1) {
        r0.setReasonValue(r1);
    }

    static /* synthetic */ void access$1200(Sdk$SDKError r0, Reason r1) {
        r0.setReason(r1);
    }

    static /* synthetic */ void access$1300(Sdk$SDKError r0) {
        r0.clearReason();
    }

    static /* synthetic */ void access$1400(Sdk$SDKError r0, String r1) {
        r0.setMessage(r1);
    }

    static /* synthetic */ void access$1500(Sdk$SDKError r0) {
        r0.clearMessage();
    }

    static /* synthetic */ void access$1600(Sdk$SDKError r0, ByteString r1) {
        r0.setMessageBytes(r1);
    }

    static /* synthetic */ void access$1700(Sdk$SDKError r0, String r1) {
        r0.setEventId(r1);
    }

    static /* synthetic */ void access$1800(Sdk$SDKError r0) {
        r0.clearEventId();
    }

    static /* synthetic */ void access$1900(Sdk$SDKError r0, ByteString r1) {
        r0.setEventIdBytes(r1);
    }

    static /* synthetic */ void access$2000(Sdk$SDKError r0, String r1) {
        r0.setMake(r1);
    }

    static /* synthetic */ void access$2100(Sdk$SDKError r0) {
        r0.clearMake();
    }

    static /* synthetic */ void access$2200(Sdk$SDKError r0, ByteString r1) {
        r0.setMakeBytes(r1);
    }

    static /* synthetic */ void access$2300(Sdk$SDKError r0, String r1) {
        r0.setModel(r1);
    }

    static /* synthetic */ void access$2400(Sdk$SDKError r0) {
        r0.clearModel();
    }

    static /* synthetic */ void access$2500(Sdk$SDKError r0, ByteString r1) {
        r0.setModelBytes(r1);
    }

    static /* synthetic */ void access$2600(Sdk$SDKError r0, String r1) {
        r0.setOs(r1);
    }

    static /* synthetic */ void access$2700(Sdk$SDKError r0) {
        r0.clearOs();
    }

    static /* synthetic */ void access$2800(Sdk$SDKError r0, ByteString r1) {
        r0.setOsBytes(r1);
    }

    static /* synthetic */ void access$2900(Sdk$SDKError r0, String r1) {
        r0.setOsVersion(r1);
    }

    static /* synthetic */ void access$3000(Sdk$SDKError r0) {
        r0.clearOsVersion();
    }

    static /* synthetic */ void access$3100(Sdk$SDKError r0, ByteString r1) {
        r0.setOsVersionBytes(r1);
    }

    static /* synthetic */ void access$3200(Sdk$SDKError r0, String r1) {
        r0.setConnectionType(r1);
    }

    static /* synthetic */ void access$3300(Sdk$SDKError r0) {
        r0.clearConnectionType();
    }

    static /* synthetic */ void access$3400(Sdk$SDKError r0, ByteString r1) {
        r0.setConnectionTypeBytes(r1);
    }

    static /* synthetic */ void access$3500(Sdk$SDKError r0, String r1) {
        r0.setConnectionTypeDetail(r1);
    }

    static /* synthetic */ void access$3600(Sdk$SDKError r0) {
        r0.clearConnectionTypeDetail();
    }

    static /* synthetic */ void access$3700(Sdk$SDKError r0, ByteString r1) {
        r0.setConnectionTypeDetailBytes(r1);
    }

    static /* synthetic */ void access$3800(Sdk$SDKError r0, String r1) {
        r0.setPlacementReferenceId(r1);
    }

    static /* synthetic */ void access$3900(Sdk$SDKError r0) {
        r0.clearPlacementReferenceId();
    }

    static /* synthetic */ void access$4000(Sdk$SDKError r0, ByteString r1) {
        r0.setPlacementReferenceIdBytes(r1);
    }

    static /* synthetic */ void access$4100(Sdk$SDKError r0, String r1) {
        r0.setCreativeId(r1);
    }

    static /* synthetic */ void access$4200(Sdk$SDKError r0) {
        r0.clearCreativeId();
    }

    static /* synthetic */ void access$4300(Sdk$SDKError r0, ByteString r1) {
        r0.setCreativeIdBytes(r1);
    }

    static /* synthetic */ void access$4400(Sdk$SDKError r0, String r1) {
        r0.setSessionId(r1);
    }

    static /* synthetic */ void access$4500(Sdk$SDKError r0) {
        r0.clearSessionId();
    }

    static /* synthetic */ void access$4600(Sdk$SDKError r0, ByteString r1) {
        r0.setSessionIdBytes(r1);
    }

    static /* synthetic */ void access$4700(Sdk$SDKError r0, String r1) {
        r0.setConnectionTypeDetailAndroid(r1);
    }

    static /* synthetic */ void access$4800(Sdk$SDKError r0) {
        r0.clearConnectionTypeDetailAndroid();
    }

    static /* synthetic */ void access$4900(Sdk$SDKError r0, ByteString r1) {
        r0.setConnectionTypeDetailAndroidBytes(r1);
    }

    static /* synthetic */ Sdk$SDKError access$800() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ void access$900(Sdk$SDKError r0, long r1) {
        r0.setAt(r1);
    }

    private void clearAt() {
        this.at_ = 0;
    }

    private void clearConnectionType() {
        this.connectionType_ = getDefaultInstance().getConnectionType();
    }

    private void clearConnectionTypeDetail() {
        this.connectionTypeDetail_ = getDefaultInstance().getConnectionTypeDetail();
    }

    private void clearConnectionTypeDetailAndroid() {
        this.connectionTypeDetailAndroid_ = getDefaultInstance().getConnectionTypeDetailAndroid();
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

    private void clearMessage() {
        this.message_ = getDefaultInstance().getMessage();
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

    private void clearReason() {
        this.reason_ = 0;
    }

    private void clearSessionId() {
        this.sessionId_ = getDefaultInstance().getSessionId();
    }

    public static Sdk$SDKError getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static a newBuilder(Sdk$SDKError r1) {
        return DEFAULT_INSTANCE.createBuilder(r1);
    }

    public static Sdk$SDKError parseDelimitedFrom(InputStream r1) throws IOException {
        return (Sdk$SDKError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKError parseDelimitedFrom(InputStream r1, o r2) throws IOException {
        return (Sdk$SDKError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKError parseFrom(ByteString r1) throws InvalidProtocolBufferException {
        return (Sdk$SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKError parseFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
        return (Sdk$SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKError parseFrom(i r1) throws IOException {
        return (Sdk$SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKError parseFrom(i r1, o r2) throws IOException {
        return (Sdk$SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKError parseFrom(InputStream r1) throws IOException {
        return (Sdk$SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKError parseFrom(InputStream r1, o r2) throws IOException {
        return (Sdk$SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKError parseFrom(ByteBuffer r1) throws InvalidProtocolBufferException {
        return (Sdk$SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKError parseFrom(ByteBuffer r1, o r2) throws InvalidProtocolBufferException {
        return (Sdk$SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKError parseFrom(byte[] r1) throws InvalidProtocolBufferException {
        return (Sdk$SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKError parseFrom(byte[] r1, o r2) throws InvalidProtocolBufferException {
        return (Sdk$SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static v0<Sdk$SDKError> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setAt(long r1) {
        this.at_ = r1;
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

    private void setConnectionTypeDetailAndroid(String r1) {
        r1.getClass();
        this.connectionTypeDetailAndroid_ = r1;
    }

    private void setConnectionTypeDetailAndroidBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.connectionTypeDetailAndroid_ = r1.toStringUtf8();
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

    private void setMessage(String r1) {
        r1.getClass();
        this.message_ = r1;
    }

    private void setMessageBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.message_ = r1.toStringUtf8();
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

    private void setReason(Reason r1) {
        this.reason_ = r1.getNumber();
    }

    private void setReasonValue(int r1) {
        this.reason_ = r1;
    }

    private void setSessionId(String r1) {
        r1.getClass();
        this.sessionId_ = r1;
    }

    private void setSessionIdBytes(ByteString r1) {
        com.google.protobuf.a.checkByteStringIsUtf8(r1);
        this.sessionId_ = r1.toStringUtf8();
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
        v0<Sdk$SDKError> r6 = PARSER;
        if (r6 == null) goto L12;
    L21:
        return r6;
    L12:
        monitor-enter(Sdk$SDKError.class);
        r6 = PARSER;     // Catch: Throwable -> L18
        if (r6 != null) goto L16;
        r6 = new GeneratedMessageLite.c(DEFAULT_INSTANCE);     // Catch: Throwable -> L18
        PARSER = r6;     // Catch: Throwable -> L18
    L16:
        monitor-exit(Sdk$SDKError.class);     // Catch: Throwable -> L18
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
        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0000\u0001e\u000e\u0000\u0000\u0000\u0001\u0002\u0002\f\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\fȈ\rȈeȈ", new Object[]{"at_", "reason_", "message_", "eventId_", "make_", "model_", "os_", "osVersion_", "connectionType_", "connectionTypeDetail_", "placementReferenceId_", "creativeId_", "sessionId_", "connectionTypeDetailAndroid_"});
    L27:
        return new a(r5);
    L29:
        return new Sdk$SDKError();
    }

    @Override // com.vungle.ads.internal.protos.d
    public long getAt() {
        return this.at_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public String getConnectionType() {
        return this.connectionType_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public ByteString getConnectionTypeBytes() {
        return ByteString.copyFromUtf8(this.connectionType_);
    }

    @Override // com.vungle.ads.internal.protos.d
    public String getConnectionTypeDetail() {
        return this.connectionTypeDetail_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public String getConnectionTypeDetailAndroid() {
        return this.connectionTypeDetailAndroid_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public ByteString getConnectionTypeDetailAndroidBytes() {
        return ByteString.copyFromUtf8(this.connectionTypeDetailAndroid_);
    }

    @Override // com.vungle.ads.internal.protos.d
    public ByteString getConnectionTypeDetailBytes() {
        return ByteString.copyFromUtf8(this.connectionTypeDetail_);
    }

    @Override // com.vungle.ads.internal.protos.d
    public String getCreativeId() {
        return this.creativeId_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public ByteString getCreativeIdBytes() {
        return ByteString.copyFromUtf8(this.creativeId_);
    }

    @Override // com.vungle.ads.internal.protos.d
    public String getEventId() {
        return this.eventId_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public ByteString getEventIdBytes() {
        return ByteString.copyFromUtf8(this.eventId_);
    }

    @Override // com.vungle.ads.internal.protos.d
    public String getMake() {
        return this.make_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public ByteString getMakeBytes() {
        return ByteString.copyFromUtf8(this.make_);
    }

    @Override // com.vungle.ads.internal.protos.d
    public String getMessage() {
        return this.message_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public ByteString getMessageBytes() {
        return ByteString.copyFromUtf8(this.message_);
    }

    @Override // com.vungle.ads.internal.protos.d
    public String getModel() {
        return this.model_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public ByteString getModelBytes() {
        return ByteString.copyFromUtf8(this.model_);
    }

    @Override // com.vungle.ads.internal.protos.d
    public String getOs() {
        return this.os_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public ByteString getOsBytes() {
        return ByteString.copyFromUtf8(this.os_);
    }

    @Override // com.vungle.ads.internal.protos.d
    public String getOsVersion() {
        return this.osVersion_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public ByteString getOsVersionBytes() {
        return ByteString.copyFromUtf8(this.osVersion_);
    }

    @Override // com.vungle.ads.internal.protos.d
    public String getPlacementReferenceId() {
        return this.placementReferenceId_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public ByteString getPlacementReferenceIdBytes() {
        return ByteString.copyFromUtf8(this.placementReferenceId_);
    }

    @Override // com.vungle.ads.internal.protos.d
    public Reason getReason() {
        Reason r0 = Reason.forNumber(this.reason_);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return Reason.UNRECOGNIZED;
    }

    @Override // com.vungle.ads.internal.protos.d
    public int getReasonValue() {
        return this.reason_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public String getSessionId() {
        return this.sessionId_;
    }

    @Override // com.vungle.ads.internal.protos.d
    public ByteString getSessionIdBytes() {
        return ByteString.copyFromUtf8(this.sessionId_);
    }
}
