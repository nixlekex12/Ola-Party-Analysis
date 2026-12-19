package com.facebook.appevents.cloudbridge;

import com.facebook.GraphRequest;
import com.facebook.LoggingBehavior;
import com.facebook.internal.n0;
import com.facebook.internal.z0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.o;
import kotlin.ranges.IntRange;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class AppEventsConversionsAPITransformerWebRequests {

    @NotNull
    public static final AppEventsConversionsAPITransformerWebRequests a = null;

    @NotNull
    private static final HashSet<Integer> b = null;

    @NotNull
    private static final HashSet<Integer> c = null;
    public static a d;
    public static List<Map<String, Object>> e;
    private static int f;

    @Metadata
    public static final class a {

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        @NotNull
        private final String c;

        public a(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r2, "datasetID");
            Intrinsics.checkNotNullParameter(r3, "cloudBridgeURL");
            Intrinsics.checkNotNullParameter(r4, "accessKey");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @NotNull
        public final String a() {
            return this.c;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        @NotNull
        public final String c() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloudBridgeCredentials(datasetID=" + this.a + ", cloudBridgeURL=" + this.b + ", accessKey=" + this.c + ')';
        }
    }

    static {
        a = new AppEventsConversionsAPITransformerWebRequests();
        b = s0.e(new Integer[]{Integer.valueOf(CrashConfig.DEFAULT_MAX_NO_OF_LINES), 202});
        c = s0.e(new Integer[]{503, 504, 429});
    }

    private AppEventsConversionsAPITransformerWebRequests() {
    }

    public static /* synthetic */ void a(GraphRequest r0) {
        m(r0);
    }

    public static final /* synthetic */ HashSet b() {
        return b;
    }

    @JvmStatic
    public static final void d(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "datasetID");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r7, "accessKey");
        n0.e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", new Object[]{r5, r6, r7});
        AppEventsConversionsAPITransformerWebRequests r0 = a;
        r0.i(new a(r5, r6, r7));
        r0.j(new ArrayList());
    }

    private final List<Map<String, Object>> k(GraphRequest r6) {
        JSONObject r0 = r6.q();
        if (r0 == null) goto L14;
        Map<String, ? extends Object> r1 = j0.A(z0.o(r0));
        Object r7 = r6.w();
        if (r7 == null) goto L13;
        r1.put("custom_events", r7);
        StringBuilder r8 = new StringBuilder();
        Iterator<String> r2 = r1.keySet().iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        String r3 = r2.next();
        r8.append(r3);
        r8.append(" : ");
        r8.append(r1.get(r3));
        r8.append(System.getProperty("line.separator"));
        goto L8
    L10:
        n0.e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", new Object[]{r8});
        return AppEventsConversionsAPITransformer.a.e(r1);
    L13:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
    L14:
        return null;
    }

    @JvmStatic
    public static final void l(@NotNull final GraphRequest r1) {
        Intrinsics.checkNotNullParameter(r1, "request");
        z0 r0 = z0.a;
        z0.E0(new c(r1));
    }

    private static final void m(GraphRequest r12) {
        Intrinsics.checkNotNullParameter(r12, "$request");
        String r1 = r12.r();
        if (r1 != null) goto L5;
        List r0 = null;
    L7:
        if (r0 != null) goto L9;
    L20:
        n0.e.c(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", new Object[]{r12});
        return;
    L9:
        if (r0.size() != 2) goto L20;
        AppEventsConversionsAPITransformerWebRequests r5 = a;     // Catch: UninitializedPropertyAccessException -> L17
        String r6 = r5.e().b() + "/capi/" + r5.e().c() + "/events";     // Catch: UninitializedPropertyAccessException -> L17
        List<Map<String, Object>> r2 = r5.k(r12);
        if (r2 != null) goto L15;
        return;
    L15:
        r5.c(r2);
        int r3 = Math.min(r5.f().size(), 10);
        List r7 = r.H0(r5.f(), new IntRange(0, r3 - 1));
        r5.f().subList(0, r3).clear();
        JSONArray r4 = new JSONArray(r7);
        LinkedHashMap r8 = new LinkedHashMap();
        r8.put(RemoteMessageConst.DATA, r4);
        r8.put("accessKey", r5.e().a());
        JSONObject r9 = new JSONObject(r8);
        n0.a r10 = n0.e;
        LoggingBehavior r11 = LoggingBehavior.APP_EVENTS;
        String r13 = r9.toString(2);
        Intrinsics.checkNotNullExpressionValue(r13, "jsonBodyStr.toString(2)");
        r10.c(r11, "CAPITransformerWebRequests", "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", new Object[]{r6, r12, r13});
        r5.h(r6, "POST", r9.toString(), j0.e(o.a("Content-Type", "application/json")), 60000, new AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1(r7));
        return;
    L17:
        e = move-exception;
        n0.e.c(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n Credentials not initialized Error when logging: \n%s", new Object[]{e});
        return;
    L5:
        r0 = h.J0(r1, new String[]{"/"}, false, 0, 6, null);
        goto L7
    }

    public final void c(@Nullable List<? extends Map<String, ? extends Object>> r2) {
        if (r2 == null) goto L4;
        f().addAll(r2);
    L4:
        int r3 = Math.max(0, f().size() - 1000);
        if (r3 <= 0) goto L8;
        j(e0.c(r.a0(f(), r3)));
        return;
    }

    @NotNull
    public final a e() {
        a r0 = d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("credentials");
        throw null;
    }

    @NotNull
    public final List<Map<String, Object>> f() {
        List<Map<String, Object>> r0 = e;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("transformedEvents");
        throw null;
    }

    public final void g(@Nullable Integer r2, @NotNull List<? extends Map<String, ? extends Object>> r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "processedEvents");
        if (r.Y(c, r2) == true) goto L5;
        return;
    L5:
        if (f < r4) goto L7;
        f().clear();
        f = 0;
        return;
    L7:
        f().addAll(0, r3);
        f++;
    }

    public final void h(@NotNull String r8, @NotNull String r9, @Nullable String r10, @Nullable Map<String, String> r11, int r12, @Nullable Function2<? super String, ? super Integer, Unit> r13) {
        Intrinsics.checkNotNullParameter(r8, "urlStr");
        Intrinsics.checkNotNullParameter(r9, "requestMethod");
        URLConnection r14 = new URL(r8).openConnection();     // Catch: IOException -> L41 UnknownHostException -> L43
        if (r14 == null) goto L40;
        HttpURLConnection r15 = (HttpURLConnection) r14;     // Catch: IOException -> L41 UnknownHostException -> L43
        r15.setRequestMethod(r9);     // Catch: IOException -> L41 UnknownHostException -> L43
        if (r11 == null) goto L16;
        Set<String> r16 = r11.keySet();     // Catch: IOException -> L41 UnknownHostException -> L43
        if (r16 == null) goto L16;
        Iterator<T> r17 = r16.iterator();     // Catch: IOException -> L41 UnknownHostException -> L43
    L13:
        if (r17.hasNext() == false) goto L16;
        String r5 = (String) r17.next();     // Catch: IOException -> L41 UnknownHostException -> L43
        r15.setRequestProperty(r5, r11.get(r5));     // Catch: IOException -> L41 UnknownHostException -> L43
    L16:
        if (r15.getRequestMethod().equals("POST") == false) goto L18;
    L21:
        boolean r18 = true;
    L22:
        r15.setDoOutput(r18);     // Catch: IOException -> L41 UnknownHostException -> L43
        r15.setConnectTimeout(r12);     // Catch: IOException -> L41 UnknownHostException -> L43
        BufferedOutputStream r19 = new BufferedOutputStream(r15.getOutputStream());     // Catch: IOException -> L41 UnknownHostException -> L43
        BufferedWriter r110 = new BufferedWriter(new OutputStreamWriter(r19, "UTF-8"));     // Catch: IOException -> L41 UnknownHostException -> L43
        r110.write(r10);     // Catch: IOException -> L41 UnknownHostException -> L43
        r110.flush();     // Catch: IOException -> L41 UnknownHostException -> L43
        r110.close();     // Catch: IOException -> L41 UnknownHostException -> L43
        r19.close();     // Catch: IOException -> L41 UnknownHostException -> L43
        StringBuilder r20 = new StringBuilder();     // Catch: IOException -> L41 UnknownHostException -> L43
        if (b.contains(Integer.valueOf(r15.getResponseCode())) == false) goto L36;
        BufferedReader r111 = new BufferedReader(new InputStreamReader(r15.getInputStream(), "UTF-8"));     // Catch: IOException -> L41 UnknownHostException -> L43
    L48:
        String r112 = r111.readLine();     // Catch: Throwable -> L31
        if (r112 == null) goto L28;
        r20.append(r112);     // Catch: Throwable -> L31
        goto L48
    L28:
        Unit r113 = Unit.a;     // Catch: Throwable -> L31
        kotlin.io.b.a(r111, null);     // Catch: IOException -> L41 UnknownHostException -> L43
    L31:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        kotlin.io.b.a(r111, th);     // Catch: IOException -> L41 UnknownHostException -> L43
        throw th;     // Catch: IOException -> L41 UnknownHostException -> L43
    L36:
        String r21 = r20.toString();     // Catch: IOException -> L41 UnknownHostException -> L43
        Intrinsics.checkNotNullExpressionValue(r21, "connResponseSB.toString()");     // Catch: IOException -> L41 UnknownHostException -> L43
        n0.e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "\nResponse Received: \n%s\n%s", new Object[]{r21, Integer.valueOf(r15.getResponseCode())});     // Catch: IOException -> L41 UnknownHostException -> L43
        if (r13 == null) goto L55;
        r13.invoke(r21, Integer.valueOf(r15.getResponseCode()));     // Catch: IOException -> L41 UnknownHostException -> L43
        return;
    L55:
        return;
    L18:
        if (r15.getRequestMethod().equals("PUT") == true) goto L21;
        r18 = false;
        goto L22
    L40:
        throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");     // Catch: IOException -> L41 UnknownHostException -> L43
    L43:
        e = move-exception;
        n0.e.c(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "Connection failed, retrying: \n%s", new Object[]{e.toString()});
        if (r13 == null) goto L58;
        r13.invoke(null, 503);
        return;
    L58:
        return;
    L41:
        e = move-exception;
        n0.e.c(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "Send to server failed: \n%s", new Object[]{e.toString()});
    }

    public final void i(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        d = r2;
    }

    public final void j(@NotNull List<Map<String, Object>> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        e = r2;
    }
}
