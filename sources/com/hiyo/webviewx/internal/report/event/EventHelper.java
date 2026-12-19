package com.hiyo.webviewx.internal.report.event;

import android.net.Uri;
import android.os.Build;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.hiyo.webviewx.internal.interception.b;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class EventHelper {

    @NotNull
    public static final EventHelper a = null;

    @Metadata
    public static final enum EventFiled extends Enum<EventFiled> {
        private static final /* synthetic */ EventFiled[] $VALUES = null;
        public static final EventFiled DURATION = null;
        public static final EventFiled ENABLE_CACHE = null;
        public static final EventFiled ENABLE_CORS = null;
        public static final EventFiled ENABLE_HANDLE_RENDER_PROCESS_GONE = null;
        public static final EventFiled ENABLE_INTERCEPTION = null;
        public static final EventFiled ENABLE_REFRESH_WEBVIEW = null;
        public static final EventFiled ENCODING = null;
        public static final EventFiled ERROR_CODE = null;
        public static final EventFiled ERROR_DOMAIN = null;
        public static final EventFiled ERROR_REASON = null;
        public static final EventFiled INJECTSCRIPT_STATUS = null;
        public static final EventFiled IS_FOR_MAINFRAME = null;
        public static final EventFiled IS_FROM_CACHE = null;
        public static final EventFiled IS_INTERCEPTED = null;
        public static final EventFiled IS_REDIRECT = null;
        public static final EventFiled IS_REUSED_WEBVIEW = null;
        public static final EventFiled MIME_TYPE = null;
        public static final EventFiled NETWORKLIB = null;
        public static final EventFiled PAGE_URL = null;
        public static final EventFiled REQUEST_METHOD = null;
        public static final EventFiled REQUEST_TIMEOUT = null;
        public static final EventFiled REQUEST_URL = null;
        public static final EventFiled TYPE = null;
        public static final EventFiled UUID = null;

        @NotNull
        private final String value;

        private static final /* synthetic */ EventFiled[] $values() {
            return new EventFiled[]{TYPE, PAGE_URL, IS_FROM_CACHE, REQUEST_URL, REQUEST_METHOD, IS_FOR_MAINFRAME, IS_REDIRECT, MIME_TYPE, ENCODING, UUID, ENABLE_INTERCEPTION, ENABLE_CACHE, ENABLE_REFRESH_WEBVIEW, REQUEST_TIMEOUT, NETWORKLIB, DURATION, IS_INTERCEPTED, ERROR_DOMAIN, ERROR_CODE, ERROR_REASON, INJECTSCRIPT_STATUS, IS_REUSED_WEBVIEW, ENABLE_CORS, ENABLE_HANDLE_RENDER_PROCESS_GONE};
        }

        static {
            TYPE = new EventFiled("TYPE", 0, "type");
            PAGE_URL = new EventFiled("PAGE_URL", 1, "pageUrl");
            IS_FROM_CACHE = new EventFiled("IS_FROM_CACHE", 2, "isFromCache");
            REQUEST_URL = new EventFiled("REQUEST_URL", 3, "requestUrl");
            REQUEST_METHOD = new EventFiled("REQUEST_METHOD", 4, "requestMethod");
            IS_FOR_MAINFRAME = new EventFiled("IS_FOR_MAINFRAME", 5, "isForMainFrame");
            IS_REDIRECT = new EventFiled("IS_REDIRECT", 6, "isRedirect");
            MIME_TYPE = new EventFiled("MIME_TYPE", 7, "mimeType");
            ENCODING = new EventFiled("ENCODING", 8, "encoding");
            UUID = new EventFiled("UUID", 9, "uuid");
            ENABLE_INTERCEPTION = new EventFiled("ENABLE_INTERCEPTION", 10, "enableInterception");
            ENABLE_CACHE = new EventFiled("ENABLE_CACHE", 11, "enableCache");
            ENABLE_REFRESH_WEBVIEW = new EventFiled("ENABLE_REFRESH_WEBVIEW", 12, "enableRefreshWebView");
            REQUEST_TIMEOUT = new EventFiled("REQUEST_TIMEOUT", 13, "requestTimeout");
            NETWORKLIB = new EventFiled("NETWORKLIB", 14, "networkLib");
            DURATION = new EventFiled("DURATION", 15, "duration");
            IS_INTERCEPTED = new EventFiled("IS_INTERCEPTED", 16, "isIntercepted");
            ERROR_DOMAIN = new EventFiled("ERROR_DOMAIN", 17, "errorDomain");
            ERROR_CODE = new EventFiled("ERROR_CODE", 18, "errorCode");
            ERROR_REASON = new EventFiled("ERROR_REASON", 19, HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON);
            INJECTSCRIPT_STATUS = new EventFiled("INJECTSCRIPT_STATUS", 20, "injectScriptStatus");
            IS_REUSED_WEBVIEW = new EventFiled("IS_REUSED_WEBVIEW", 21, "isReusedWebView");
            ENABLE_CORS = new EventFiled("ENABLE_CORS", 22, "enableCORS");
            ENABLE_HANDLE_RENDER_PROCESS_GONE = new EventFiled("ENABLE_HANDLE_RENDER_PROCESS_GONE", 23, "enableHandleRenderProcessGone");
            $VALUES = $values();
        }

        private EventFiled(String r1, int r2, String r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static EventFiled valueOf(String r1) {
            return (EventFiled) Enum.valueOf(EventFiled.class, r1);
        }

        public static EventFiled[] values() {
            return (EventFiled[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata
    public static final enum EventType extends Enum<EventType> {
        private static final /* synthetic */ EventType[] $VALUES = null;
        public static final EventType PAGE_LOADED = null;
        public static final EventType PAGE_RESPONSIVE = null;
        public static final EventType PAGE_UNRESPONSIVE = null;
        public static final EventType RENDER_PROCESS_GONE = null;
        public static final EventType RES_ERROR = null;
        public static final EventType RES_REQ = null;

        @NotNull
        private final String type;

        private static final /* synthetic */ EventType[] $values() {
            return new EventType[]{PAGE_LOADED, RES_ERROR, RES_REQ, RENDER_PROCESS_GONE, PAGE_RESPONSIVE, PAGE_UNRESPONSIVE};
        }

        static {
            PAGE_LOADED = new EventType("PAGE_LOADED", 0, "pageLoaded");
            RES_ERROR = new EventType("RES_ERROR", 1, "resError");
            RES_REQ = new EventType("RES_REQ", 2, "resReq");
            RENDER_PROCESS_GONE = new EventType("RENDER_PROCESS_GONE", 3, "renderProcessGone");
            PAGE_RESPONSIVE = new EventType("PAGE_RESPONSIVE", 4, "pageResponsive");
            PAGE_UNRESPONSIVE = new EventType("PAGE_UNRESPONSIVE", 5, "pageUnresponsive");
            $VALUES = $values();
        }

        private EventType(String r1, int r2, String r3) {
            super(r1, r2);
            this.type = r3;
        }

        public static EventType valueOf(String r1) {
            return (EventType) Enum.valueOf(EventType.class, r1);
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        @NotNull
        public final String getType() {
            return this.type;
        }
    }

    static {
        a = new EventHelper();
    }

    private EventHelper() {
    }

    @NotNull
    public final Map<String, String> a(@NotNull WebResourceRequest r7) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        LinkedHashMap r0 = new LinkedHashMap();
        Uri r1 = r7.getUrl();
        String r2 = "";
        if (r1 == null) goto L6;
        String r3 = r1.toString();
        if (r3 == null) goto L6;
    L7:
        boolean r4 = true;
        boolean r5 = false;
        if (r3.length() <= 0) goto L10;
        boolean r6 = true;
    L11:
        if (r6 == false) goto L13;
        r0.put(EventFiled.REQUEST_URL.getValue(), r3);
    L13:
        String r8 = r7.getMethod();
        if (r8 == null) goto L18;
        r2 = r8;
    L18:
        if (r2.length() > 0) goto L21;
        r4 = false;
    L21:
        if (r4 == false) goto L24;
        r0.put(EventFiled.REQUEST_METHOD.getValue(), r2);
    L24:
        if (r7.isForMainFrame() == false) goto L27;
        r0.put(EventFiled.IS_FOR_MAINFRAME.getValue(), "true");
    L27:
        if (Build.VERSION.SDK_INT < 24) goto L29;
        r5 = b.a(r7);
    L29:
        if (r5 == false) goto L31;
        r0.put(EventFiled.IS_REDIRECT.getValue(), "true");
    L31:
        return r0;
    L10:
        r6 = false;
    L6:
        r3 = "";
        goto L7
    }

    @NotNull
    public final Map<String, String> b(@NotNull WebResourceResponse r7) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        LinkedHashMap r0 = new LinkedHashMap();
        String r1 = r7.getMimeType();
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        boolean r4 = true;
        if (r1.length() <= 0) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        r0.put(EventFiled.MIME_TYPE.getValue(), r1);
    L11:
        String r8 = r7.getEncoding();
        if (r8 == null) goto L16;
        r2 = r8;
    L16:
        if (r2.length() > 0) goto L19;
        r4 = false;
    L19:
        if (r4 == false) goto L21;
        r0.put(EventFiled.ENCODING.getValue(), r2);
    L21:
        return r0;
    L8:
        r3 = false;
        goto L9
    }

    @NotNull
    public final Map<String, String> c(@NotNull com.hiyo.webviewx.b.g.C0521b r7) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        LinkedHashMap r0 = new LinkedHashMap();
        com.hiyo.webviewx.b.g.c r1 = r7.a();
        if (r1 == null) goto L17;
        String r2 = r1.T();
        boolean r4 = true;
        if (r2.length() <= 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == false) goto L10;
        r0.put(EventFiled.MIME_TYPE.getValue(), r2);
    L10:
        String r5 = r1.encoding();
        if (r5.length() > 0) goto L14;
        r4 = false;
    L14:
        if (r4 == false) goto L17;
        r0.put(EventFiled.ENCODING.getValue(), r5);
        goto L17
    L7:
        r3 = false;
    L17:
        if (r7.e() == false) goto L19;
        r0.put(EventFiled.IS_FROM_CACHE.getValue(), "true");
    L19:
        return r0;
    }
}
