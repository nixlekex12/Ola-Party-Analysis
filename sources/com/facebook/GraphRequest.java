package com.facebook;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.facebook.internal.a1;
import com.facebook.internal.t0;
import com.facebook.internal.z0;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class GraphRequest {

    @NotNull
    public static final c n = null;

    @JvmField
    public static final String o = null;

    @NotNull
    private static final String p = null;

    @Nullable
    private static String q;
    private static final Pattern r = null;

    @Nullable
    private static volatile String s;

    @Nullable
    private AccessToken a;

    @Nullable
    private String b;

    @Nullable
    private JSONObject c;

    @Nullable
    private String d;

    @Nullable
    private String e;
    private boolean f;

    @NotNull
    private Bundle g;

    @Nullable
    private Object h;

    @Nullable
    private String i;

    @Nullable
    private b j;

    @Nullable
    private HttpMethod k;
    private boolean l;

    @Nullable
    private String m;

    @Metadata
    public static final class ParcelableResourceWithMimeType<RESOURCE extends Parcelable> implements Parcelable {

        @JvmField
        @NotNull
        public static final Parcelable.Creator<ParcelableResourceWithMimeType<?>> CREATOR = null;

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final String mimeType;

        @Nullable
        private final RESOURCE resource;

        @Metadata
        public static final class a implements Parcelable.Creator<ParcelableResourceWithMimeType<?>> {
            a() {
            }

            @NotNull
            public ParcelableResourceWithMimeType<?> a(@NotNull Parcel r3) {
                Intrinsics.checkNotNullParameter(r3, "source");
                return new ParcelableResourceWithMimeType(r3, null);
            }

            @NotNull
            public ParcelableResourceWithMimeType<?>[] b(int r1) {
                return new ParcelableResourceWithMimeType[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ ParcelableResourceWithMimeType<?> createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ ParcelableResourceWithMimeType<?>[] newArray(int r1) {
                return b(r1);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new b(null);
            CREATOR = new a();
        }

        private ParcelableResourceWithMimeType(Parcel r2) {
            this.mimeType = r2.readString();
            this.resource = (RESOURCE) r2.readParcelable(w.l().getClassLoader());
        }

        public /* synthetic */ ParcelableResourceWithMimeType(Parcel r1, DefaultConstructorMarker r2) {
            this(r1);
        }

        public ParcelableResourceWithMimeType(RESOURCE r1, @Nullable String r2) {
            this.mimeType = r2;
            this.resource = r1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        @Nullable
        public final String getMimeType() {
            return this.mimeType;
        }

        @Nullable
        public final RESOURCE getResource() {
            return this.resource;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "out");
            r2.writeString(this.mimeType);
            r2.writeParcelable(this.resource, r3);
        }
    }

    @Metadata
    private static final class a {

        @NotNull
        private final GraphRequest a;

        @Nullable
        private final Object b;

        public a(@NotNull GraphRequest r2, @Nullable Object r3) {
            Intrinsics.checkNotNullParameter(r2, "request");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final GraphRequest a() {
            return this.a;
        }

        @Nullable
        public final Object b() {
            return this.b;
        }
    }

    @Metadata
    public interface b {
        void a(@NotNull GraphResponse r1);
    }

    @Metadata
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        private final String C(Object r4) {
            if ((r4 instanceof String) == false) goto L7;
            return (String) r4;
        L7:
            if ((r4 instanceof Boolean) == true) goto L18;
            if ((r4 instanceof Number) == true) goto L18;
            if ((r4 instanceof Date) == false) goto L16;
            String r5 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) r4);
            Intrinsics.checkNotNullExpressionValue(r5, "iso8601DateFormat.format(value)");
            return r5;
        L16:
            throw new IllegalArgumentException("Unsupported parameter type.");
        L18:
            return r4.toString();
        }

        private final void D(JSONObject r10, String r11, e r12) {
            if (u(r11) == false) goto L10;
            int r0 = kotlin.text.h.h0(r11, ":", 0, false, 6, null);
            int r13 = kotlin.text.h.h0(r11, "?", 0, false, 6, null);
            if (r0 <= 3) goto L10;
            if (r13 == (-1)) goto L9;
            if (r0 >= r13) goto L10;
        L9:
            boolean r14 = true;
        L11:
            Iterator<String> r1 = r10.keys();
        L13:
            if (r1.hasNext() == false) goto L21;
            String r3 = r1.next();
            Object r4 = r10.opt(r3);
            if (r14 == true) goto L17;
        L19:
            boolean r5 = false;
        L20:
            Intrinsics.checkNotNullExpressionValue(r3, "key");
            Intrinsics.checkNotNullExpressionValue(r4, "value");
            E(r3, r4, r12, r5);
            goto L13
        L17:
            if (kotlin.text.h.z(r3, "image", true) == false) goto L19;
            r5 = true;
            goto L20
        L21:
            return;
        L10:
            r14 = false;
            goto L11
        }

        private final void E(String r10, Object r11, e r12, boolean r13) {
            Class<?> r0 = r11.getClass();
            if (JSONObject.class.isAssignableFrom(r0) == false) goto L21;
            JSONObject r14 = (JSONObject) r11;
            if (r13 == false) goto L11;
            Iterator<String> r1 = r14.keys();
        L8:
            if (r1.hasNext() == false) goto L54;
            String r2 = r1.next();
            kotlin.jvm.internal.d0 r5 = kotlin.jvm.internal.d0.a;
            String r6 = String.format("%s[%s]", Arrays.copyOf(new Object[]{r10, r2}, 2));
            Intrinsics.checkNotNullExpressionValue(r6, "java.lang.String.format(format, *args)");
            Object r3 = r14.opt(r2);
            Intrinsics.checkNotNullExpressionValue(r3, "jsonObject.opt(propertyName)");
            E(r6, r3, r12, r13);
            goto L8
        L54:
            return;
        L11:
            if (r14.has("id") == false) goto L15;
            String r15 = r14.optString("id");
            String r4 = "jsonObject.optString(\"id\")";
        L13:
            Intrinsics.checkNotNullExpressionValue(r15, r4);
            E(r10, r15, r12, r13);
            return;
        L15:
            if (r14.has(RemoteMessageConst.Notification.URL) == false) goto L18;
            r15 = r14.optString(RemoteMessageConst.Notification.URL);
            r4 = "jsonObject.optString(\"url\")";
            goto L13
        L18:
            if (r14.has("fbsdk:create_object") == false) goto L51;
            r15 = r14.toString();
            r4 = "jsonObject.toString()";
            goto L13
        L51:
            return;
        L21:
            if (JSONArray.class.isAssignableFrom(r0) == false) goto L31;
            JSONArray r16 = (JSONArray) r11;
            int r7 = r16.length();
            if (r7 <= 0) goto L52;
            int r8 = 0;
        L25:
            int r9 = r8 + 1;
            kotlin.jvm.internal.d0 r17 = kotlin.jvm.internal.d0.a;
            String r18 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{r10, Integer.valueOf(r8)}, 2));
            Intrinsics.checkNotNullExpressionValue(r18, "java.lang.String.format(locale, format, *args)");
            Object r19 = r16.opt(r8);
            Intrinsics.checkNotNullExpressionValue(r19, "jsonArray.opt(i)");
            E(r18, r19, r12, r13);     // Catch: Throwable -> L44
            if (r9 >= r7) goto L55;
            r8 = r9;
            goto L25
        L55:
            return;
        L44:
            th = move-exception;
            throw th;
        L52:
            return;
        L31:
            if (String.class.isAssignableFrom(r0) == false) goto L33;
        L41:
            String r110 = r11.toString();
        L42:
            r12.a(r10, r110);
            return;
        L33:
            if (Number.class.isAssignableFrom(r0) == true) goto L41;
            if (Boolean.class.isAssignableFrom(r0) == true) goto L41;
            if (Date.class.isAssignableFrom(r0) == false) goto L40;
            r110 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) r11);
            Intrinsics.checkNotNullExpressionValue(r110, "iso8601DateFormat.format(date)");
            goto L42
        L40:
            z0 r111 = z0.a;
            z0.l0(GraphRequest.o, "The type of property " + r10 + " in the graph object is unknown. It won't be sent in the request.");
        }

        private final void F(b0 r5, com.facebook.internal.n0 r6, int r7, URL r8, OutputStream r9, boolean r10) {
            g r0 = new g(r9, r6, r10);
            boolean r11 = false;
            if (r7 != 1) goto L20;
            GraphRequest r12 = r5.i(0);
            HashMap r13 = new HashMap();
            Iterator<String> r14 = r12.u().keySet().iterator();
        L6:
            if (r14.hasNext() == false) goto L10;
            String r1 = r14.next();
            Object r2 = r12.u().get(r1);
            if (v(r2) == false) goto L6;
            Intrinsics.checkNotNullExpressionValue(r1, "key");
            r13.put(r1, new a(r12, r2));
            goto L6
        L10:
            if (r6 == null) goto L13;
            r6.b("  Parameters:\n");
        L13:
            J(r12.u(), r0, r12);
            if (r6 == null) goto L17;
            r6.b("  Attachments:\n");
        L17:
            I(r13, r0);
            JSONObject r15 = r12.q();
            if (r15 == null) goto L37;
            String r16 = r8.getPath();
            Intrinsics.checkNotNullExpressionValue(r16, "url.path");
            D(r15, r16, r0);
            return;
        L37:
            return;
        L20:
            String r17 = p(r5);
            if (r17.length() != 0) goto L23;
            r11 = true;
        L23:
            if (r11 == true) goto L31;
            r0.a("batch_app_id", r17);
            HashMap r18 = new HashMap();
            K(r0, r5, r18);
            if (r6 == null) goto L28;
            r6.b("  Attachments:\n");
        L28:
            I(r18, r0);
            return;
        L31:
            throw new FacebookException("App ID was not specified at the request or Settings.");
        }

        private static final void H(ArrayList r3, b0 r4) {
            Intrinsics.checkNotNullParameter(r3, "$callbacks");
            Intrinsics.checkNotNullParameter(r4, "$requests");
            Iterator r5 = r3.iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            Pair r0 = (Pair) r5.next();
            b r1 = (b) r0.first;
            Object r2 = r0.second;
            Intrinsics.checkNotNullExpressionValue(r2, "pair.second");
            r1.a((GraphResponse) r2);
            goto L4
        L6:
            Iterator<b0.a> r6 = r4.l().iterator();
        L8:
            if (r6.hasNext() == false) goto L10;
            r6.next().a(r4);
            goto L8
        }

        private final void I(Map<String, a> r4, g r5) {
            Iterator<Map.Entry<String, a>> r6 = r4.entrySet().iterator();
        L4:
            if (r6.hasNext() == false) goto L8;
            Map.Entry<String, a> r0 = r6.next();
            if (GraphRequest.n.v(r0.getValue().b()) == false) goto L4;
            r5.j(r0.getKey(), r0.getValue().b(), r0.getValue().a());
            goto L4
        }

        private final void J(Bundle r5, g r6, GraphRequest r7) {
            Iterator<String> r0 = r5.keySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            String r1 = r0.next();
            Object r2 = r5.get(r1);
            if (w(r2) == false) goto L4;
            Intrinsics.checkNotNullExpressionValue(r1, "key");
            r6.j(r1, r2, r7);
            goto L4
        }

        private final void K(g r4, Collection<GraphRequest> r5, Map<String, a> r6) {
            JSONArray r0 = new JSONArray();
            Iterator<GraphRequest> r1 = r5.iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            GraphRequest.g(r1.next(), r0, r6);
            goto L4
        L6:
            r4.l("batch", r0, r5);
        }

        private final void M(HttpURLConnection r2, boolean r3) {
            if (r3 == false) goto L5;
            r2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            r2.setRequestProperty("Content-Encoding", "gzip");
            return;
        L5:
            r2.setRequestProperty("Content-Type", q());
        }

        public static /* synthetic */ void a(ArrayList r0, b0 r1) {
            H(r0, r1);
        }

        public static /* synthetic */ void b(d r0, GraphResponse r1) {
            z(r0, r1);
        }

        public static final /* synthetic */ boolean c(c r0, Object r1) {
            return r0.v(r1);
        }

        public static final /* synthetic */ boolean d(c r0, Object r1) {
            return r0.w(r1);
        }

        public static final /* synthetic */ String e(c r0, Object r1) {
            return r0.C(r1);
        }

        public static final /* synthetic */ void f(c r0, JSONObject r1, String r2, e r3) {
            r0.D(r1, r2, r3);
        }

        private final HttpURLConnection g(URL r3) throws IOException {
            URLConnection r4 = r3.openConnection();
            if (r4 == null) goto L7;
            HttpURLConnection r5 = (HttpURLConnection) r4;
            r5.setRequestProperty("User-Agent", r());
            r5.setRequestProperty("Accept-Language", Locale.getDefault().toString());
            r5.setChunkedStreamingMode(0);
            return r5;
        L7:
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }

        private final String p(b0 r4) {
            String r0 = r4.j();
            boolean r1 = true;
            if (r0 != null) goto L5;
        L7:
            Iterator<GraphRequest> r5 = r4.iterator();
        L9:
            if (r5.hasNext() == false) goto L14;
            AccessToken r2 = r5.next().m();
            if (r2 == null) goto L9;
            return r2.getApplicationId();
        L14:
            String r6 = GraphRequest.c();
            if (r6 == null) goto L23;
            if (r6.length() > 0) goto L20;
            r1 = false;
        L20:
            if (r1 == false) goto L23;
            return r6;
        L23:
            return w.m();
        L5:
            if ((!r4.isEmpty()) == false) goto L7;
            return r0;
        }

        private final String q() {
            kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
            String r1 = String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{GraphRequest.d()}, 1));
            Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
            return r1;
        }

        private final String r() {
            if (GraphRequest.e() != null) goto L8;
            kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
            String r1 = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "17.0.1"}, 2));
            Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
            GraphRequest.h(r1);
            String r2 = com.facebook.internal.k0.a();
            if (z0.e0(r2) == true) goto L8;
            String r3 = String.format(Locale.ROOT, "%s/%s", Arrays.copyOf(new Object[]{GraphRequest.e(), r2}, 2));
            Intrinsics.checkNotNullExpressionValue(r3, "java.lang.String.format(locale, format, *args)");
            GraphRequest.h(r3);
        L8:
            return GraphRequest.e();
        }

        private final boolean s(b0 r4) {
            Iterator<b0.a> r0 = r4.l().iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            if ((r0.next() instanceof b0.c) == false) goto L4;
            return true;
        L8:
            Iterator<GraphRequest> r5 = r4.iterator();
        L10:
            if (r5.hasNext() == false) goto L14;
            if ((r5.next().o() instanceof f) == false) goto L10;
            return true;
        L14:
            return false;
        }

        private final boolean t(b0 r5) {
            Iterator<GraphRequest> r6 = r5.iterator();
        L4:
            if (r6.hasNext() == false) goto L12;
            GraphRequest r0 = r6.next();
            Iterator<String> r1 = r0.u().keySet().iterator();
        L7:
            if (r1.hasNext() == false) goto L4;
            String r2 = r1.next();
            if (v(r0.u().get(r2)) == false) goto L7;
            return false;
        L12:
            return true;
        }

        private final boolean u(String r6) {
            Matcher r0 = GraphRequest.f().matcher(r6);
            if (r0.matches() == false) goto L6;
            r6 = r0.group(1);
            Intrinsics.checkNotNullExpressionValue(r6, "matcher.group(1)");
        L6:
            if (kotlin.text.h.P(r6, "me/", false, 2, null) == false) goto L8;
            return true;
        L8:
            if (kotlin.text.h.P(r6, "/me/", false, 2, null) == true) goto L13;
            return false;
        L13:
            return true;
        }

        private final boolean v(Object r2) {
            if ((r2 instanceof Bitmap) == false) goto L5;
        L14:
            return true;
        L5:
            if ((r2 instanceof byte[]) == true) goto L14;
            if ((r2 instanceof Uri) == true) goto L14;
            if ((r2 instanceof ParcelFileDescriptor) == true) goto L14;
            if ((r2 instanceof ParcelableResourceWithMimeType) == true) goto L14;
            return false;
        }

        private final boolean w(Object r2) {
            if ((r2 instanceof String) == false) goto L5;
        L12:
            return true;
        L5:
            if ((r2 instanceof Boolean) == true) goto L12;
            if ((r2 instanceof Number) == true) goto L12;
            if ((r2 instanceof Date) == true) goto L12;
            return false;
        }

        private static final void z(d r1, GraphResponse r2) {
            Intrinsics.checkNotNullParameter(r2, "response");
            if (r1 == null) goto L7;
            r1.a(r2.c(), r2);
            return;
        }

        @JvmStatic
        @NotNull
        public final GraphRequest A(@Nullable AccessToken r11, @Nullable String r12, @Nullable JSONObject r13, @Nullable b r14) {
            Bundle r3 = null;
            GraphRequest r9 = new GraphRequest(r11, r12, r3, HttpMethod.POST, r14, null, 32, null);
            r9.H(r13);
            return r9;
        }

        @JvmStatic
        @NotNull
        public final GraphRequest B(@Nullable AccessToken r11, @Nullable String r12, @Nullable Bundle r13, @Nullable b r14) {
            return new GraphRequest(r11, r12, r13, HttpMethod.POST, r14, null, 32, null);
        }

        @JvmStatic
        public final void G(@NotNull final b0 r7, @NotNull List<GraphResponse> r8) {
            Intrinsics.checkNotNullParameter(r7, "requests");
            Intrinsics.checkNotNullParameter(r8, "responses");
            int r0 = r7.size();
            final ArrayList r1 = new ArrayList();
            if (r0 <= 0) goto L12;
            int r2 = 0;
        L5:
            int r3 = r2 + 1;
            GraphRequest r4 = r7.i(r2);
            if (r4.o() == null) goto L8;
            r1.add(new Pair(r4.o(), r8.get(r2)));
        L8:
            if (r3 >= r0) goto L12;
            r2 = r3;
        L12:
            if (r1.size() <= 0) goto L21;
            Runnable r9 = new y(r1, r7);
            Handler r10 = r7.k();
            if (r10 != null) goto L16;
            Boolean r11 = null;
        L17:
            if (r11 != null) goto L22;
            r9.run();
            return;
        L22:
            return;
        L16:
            r11 = Boolean.valueOf(r10.post(r9));
            goto L17
        }

        @JvmStatic
        public final void L(@NotNull b0 r14, @NotNull HttpURLConnection r15) throws IOException, JSONException {
            Intrinsics.checkNotNullParameter(r14, "requests");
            Intrinsics.checkNotNullParameter(r15, "connection");
            com.facebook.internal.n0 r0 = new com.facebook.internal.n0(LoggingBehavior.REQUESTS, "Request");
            int r10 = r14.size();
            boolean r11 = t(r14);
            boolean r1 = false;
            OutputStream r2 = null;
            if (r10 != 1) goto L5;
            HttpMethod r4 = r14.i(0).t();
        L6:
            if (r4 != null) goto L8;
            r4 = HttpMethod.POST;
        L8:
            r15.setRequestMethod(r4.name());
            M(r15, r11);
            URL r12 = r15.getURL();
            r0.b("Request:\n");
            r0.d("Id", r14.m());
            Intrinsics.checkNotNullExpressionValue(r12, RemoteMessageConst.Notification.URL);
            r0.d("URL", r12);
            Object r5 = r15.getRequestMethod();
            Intrinsics.checkNotNullExpressionValue(r5, "connection.requestMethod");
            r0.d("Method", r5);
            Object r6 = r15.getRequestProperty("User-Agent");
            Intrinsics.checkNotNullExpressionValue(r6, "connection.getRequestProperty(\"User-Agent\")");
            r0.d("User-Agent", r6);
            Object r7 = r15.getRequestProperty("Content-Type");
            Intrinsics.checkNotNullExpressionValue(r7, "connection.getRequestProperty(\"Content-Type\")");
            r0.d("Content-Type", r7);
            r15.setConnectTimeout(r14.p());
            r15.setReadTimeout(r14.p());
            if (r4 != HttpMethod.POST) goto L11;
            r1 = true;
        L11:
            if (r1 == true) goto L14;
            r0.e();
            return;
        L14:
            r15.setDoOutput(true);
            OutputStream r3 = new BufferedOutputStream(r15.getOutputStream());     // Catch: Throwable -> L30
            if (r11 == true) goto L37;
            OutputStream r16 = r3;
        L35:
        L28:
            th = th;
            r2 = r16;
        L31:
            if (r2 == null) goto L34;
            r2.close();
        L34:
            throw th;
        L23:
            if (s(r14) == false) goto L25;
            g0 r8 = new g0(r14.k());     // Catch: Throwable -> L28
            F(r14, null, r10, r12, r8, r11);     // Catch: Throwable -> L28
            OutputStream r9 = r16;
            r16 = new i0(r9, r14, r8.d(), r8.c());     // Catch: Throwable -> L28
        L25:
            F(r14, r0, r10, r12, r16, r11);     // Catch: Throwable -> L28
            r16.close();
            r0.e();
            return;
        L37:
            r16 = new GZIPOutputStream(r3);     // Catch: Throwable -> L19
        L19:
            th = th;
            r2 = r3;
        L30:
            th = th;
            goto L31
        L5:
            r4 = null;
            goto L6
        }

        @JvmStatic
        @NotNull
        public final HttpURLConnection N(@NotNull b0 r4) {
            Intrinsics.checkNotNullParameter(r4, "requests");
            O(r4);
        L16:
            e = move-exception;
            throw new FacebookException("could not construct URL for request", e);
        L4:
            if (r4.size() != 1) goto L6;
            URL r2 = new URL(r4.i(0).x());     // Catch: MalformedURLException -> L16
        L7:
            HttpURLConnection r1 = null;
            r1 = g(r2);     // Catch: JSONException -> L10 IOException -> L13
            L(r4, r1);     // Catch: JSONException -> L10 IOException -> L13
            return r1;
        L13:
            e = move-exception;
            z0.r(r1);
            throw new FacebookException("could not construct request body", e);
        L10:
            e = move-exception;
            z0.r(r1);
            throw new FacebookException("could not construct request body", e);
        L6:
            r2 = new URL(t0.h());     // Catch: MalformedURLException -> L16
            goto L7
        }

        @JvmStatic
        public final void O(@NotNull b0 r7) {
            Intrinsics.checkNotNullParameter(r7, "requests");
            Iterator<GraphRequest> r8 = r7.iterator();
        L4:
            if (r8.hasNext() == false) goto L13;
            GraphRequest r0 = r8.next();
            if (HttpMethod.GET != r0.t()) goto L4;
            z0 r1 = z0.a;
            if (z0.e0(r0.u().getString("fields")) == false) goto L4;
            com.facebook.internal.n0.a r2 = com.facebook.internal.n0.e;
            LoggingBehavior r3 = LoggingBehavior.DEVELOPER_ERRORS;
            StringBuilder r4 = new StringBuilder();
            r4.append("GET requests for /");
            String r5 = r0.r();
            if (r5 != null) goto L12;
            r5 = "";
        L12:
            r4.append(r5);
            r4.append(" should contain an explicit \"fields\" parameter.");
            r2.a(r3, 5, "Request", r4.toString());
            goto L4
        }

        @JvmStatic
        @NotNull
        public final GraphResponse h(@NotNull GraphRequest r4) {
            Intrinsics.checkNotNullParameter(r4, "request");
            List<GraphResponse> r5 = k(new GraphRequest[]{r4});
            if (r5.size() != 1) goto L7;
            return r5.get(0);
        L7:
            throw new FacebookException("invalid state: expected a single response");
        }

        @JvmStatic
        @NotNull
        public final List<GraphResponse> i(@NotNull b0 r7) {
            Intrinsics.checkNotNullParameter(r7, "requests");
            a1.l(r7, "requests");
            HttpURLConnection r0 = null;
            HttpURLConnection r1 = N(r7);     // Catch: Throwable -> L5 Exception -> L7
            Exception r2 = null;
        L19:
            if (r1 == null) goto L11;
            List<GraphResponse> r8 = o(r1, r7);     // Catch: Throwable -> L15
        L13:
            z0.r(r1);
            return r8;
        L11:
            List<GraphResponse> r3 = GraphResponse.i.a(r7.n(), null, new FacebookException(r2));     // Catch: Throwable -> L15
            G(r7, r3);     // Catch: Throwable -> L15
            r8 = r3;
        L15:
            th = th;
            r0 = r1;
        L17:
            z0.r(r0);
            throw th;
        L7:
            e = move-exception;
            r2 = e;
            r1 = null;
        L5:
            th = th;
            goto L17
        }

        @JvmStatic
        @NotNull
        public final List<GraphResponse> j(@NotNull Collection<GraphRequest> r2) {
            Intrinsics.checkNotNullParameter(r2, "requests");
            return i(new b0(r2));
        }

        @JvmStatic
        @NotNull
        public final List<GraphResponse> k(@NotNull GraphRequest... r2) {
            Intrinsics.checkNotNullParameter(r2, "requests");
            return j(kotlin.collections.j.h0(r2));
        }

        @JvmStatic
        @NotNull
        public final a0 l(@NotNull b0 r3) {
            Intrinsics.checkNotNullParameter(r3, "requests");
            a1.l(r3, "requests");
            a0 r0 = new a0(r3);
            r0.executeOnExecutor(w.u(), new Void[0]);
            return r0;
        }

        @JvmStatic
        @NotNull
        public final a0 m(@NotNull Collection<GraphRequest> r2) {
            Intrinsics.checkNotNullParameter(r2, "requests");
            return l(new b0(r2));
        }

        @JvmStatic
        @NotNull
        public final a0 n(@NotNull GraphRequest... r2) {
            Intrinsics.checkNotNullParameter(r2, "requests");
            return m(kotlin.collections.j.h0(r2));
        }

        @JvmStatic
        @NotNull
        public final List<GraphResponse> o(@NotNull HttpURLConnection r6, @NotNull b0 r7) {
            Intrinsics.checkNotNullParameter(r6, "connection");
            Intrinsics.checkNotNullParameter(r7, "requests");
            List<GraphResponse> r0 = GraphResponse.i.f(r6, r7);
            z0.r(r6);
            int r8 = r7.size();
            if (r8 != r0.size()) goto L6;
            G(r7, r0);
            com.facebook.f.f.e().h();
            return r0;
        L6:
            kotlin.jvm.internal.d0 r1 = kotlin.jvm.internal.d0.a;
            String r9 = String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(r0.size()), Integer.valueOf(r8)}, 2));
            Intrinsics.checkNotNullExpressionValue(r9, "java.lang.String.format(locale, format, *args)");
            throw new FacebookException(r9);
        }

        @JvmStatic
        @NotNull
        public final GraphRequest x(@Nullable AccessToken r11, @Nullable String r12, @Nullable b r13) {
            return new GraphRequest(r11, r12, null, null, r13, null, 32, null);
        }

        @JvmStatic
        @NotNull
        public final GraphRequest y(@Nullable AccessToken r10, @Nullable final d r11) {
            String r2 = "me";
            Bundle r3 = null;
            HttpMethod r4 = null;
            return new GraphRequest(r10, r2, r3, r4, new z(r11), null, 32, null);
        }
    }

    @Metadata
    public interface d {
        void a(@Nullable JSONObject r1, @Nullable GraphResponse r2);
    }

    @Metadata
    private interface e {
        void a(@NotNull String r1, @NotNull String r2);
    }

    @Metadata
    public interface f extends b {
        void b(long r1, long r3);
    }

    @Metadata
    private static final class g implements e {

        @NotNull
        private final OutputStream a;

        @Nullable
        private final com.facebook.internal.n0 b;
        private boolean c;
        private final boolean d;

        public g(@NotNull OutputStream r2, @Nullable com.facebook.internal.n0 r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "outputStream");
            this.a = r2;
            this.b = r3;
            this.c = true;
            this.d = r4;
        }

        private final RuntimeException b() {
            return new IllegalArgumentException("value is not a supported type.");
        }

        @Override // com.facebook.GraphRequest.e
        public void a(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "key");
            Intrinsics.checkNotNullParameter(r4, "value");
            f(r3, null, null);
            i("%s", new Object[]{r4});
            k();
            com.facebook.internal.n0 r0 = this.b;
            if (r0 == null) goto L7;
            r0.d(Intrinsics.o("    ", r3), r4);
            return;
        }

        public final void c(@NotNull String r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r6, "format");
            Intrinsics.checkNotNullParameter(r7, "args");
            if (this.d == false) goto L5;
            OutputStream r0 = this.a;
            kotlin.jvm.internal.d0 r2 = kotlin.jvm.internal.d0.a;
            Locale r3 = Locale.US;
            Object[] r8 = Arrays.copyOf(r7, r7.length);
            String r9 = String.format(r3, r6, Arrays.copyOf(r8, r8.length));
            Intrinsics.checkNotNullExpressionValue(r9, "java.lang.String.format(locale, format, *args)");
            String r10 = URLEncoder.encode(r9, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(r10, "encode(String.format(Locale.US, format, *args), \"UTF-8\")");
            byte[] r11 = r10.getBytes(kotlin.text.b.b);
            Intrinsics.checkNotNullExpressionValue(r11, "(this as java.lang.String).getBytes(charset)");
            r0.write(r11);
            return;
        L5:
            if (this.c == false) goto L11;
            OutputStream r1 = this.a;
            Charset r4 = kotlin.text.b.b;
            byte[] r5 = "--".getBytes(r4);
            Intrinsics.checkNotNullExpressionValue(r5, "(this as java.lang.String).getBytes(charset)");
            r1.write(r5);
            OutputStream r12 = this.a;
            String r13 = GraphRequest.d();
            if (r13 == null) goto L10;
            byte[] r14 = r13.getBytes(r4);
            Intrinsics.checkNotNullExpressionValue(r14, "(this as java.lang.String).getBytes(charset)");
            r12.write(r14);
            OutputStream r15 = this.a;
            byte[] r16 = "\r\n".getBytes(r4);
            Intrinsics.checkNotNullExpressionValue(r16, "(this as java.lang.String).getBytes(charset)");
            r15.write(r16);
            this.c = false;
            goto L11
        L10:
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        L11:
            OutputStream r17 = this.a;
            kotlin.jvm.internal.d0 r18 = kotlin.jvm.internal.d0.a;
            Object[] r19 = Arrays.copyOf(r7, r7.length);
            String r20 = String.format(r6, Arrays.copyOf(r19, r19.length));
            Intrinsics.checkNotNullExpressionValue(r20, "java.lang.String.format(format, *args)");
            Charset r21 = kotlin.text.b.b;
            if (r20 == null) goto L15;
            byte[] r22 = r20.getBytes(r21);
            Intrinsics.checkNotNullExpressionValue(r22, "(this as java.lang.String).getBytes(charset)");
            r17.write(r22);
            return;
        L15:
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }

        public final void d(@NotNull String r4, @NotNull Bitmap r5) {
            Intrinsics.checkNotNullParameter(r4, "key");
            Intrinsics.checkNotNullParameter(r5, "bitmap");
            f(r4, r4, "image/png");
            r5.compress(Bitmap.CompressFormat.PNG, 100, this.a);
            i("", new Object[0]);
            k();
            com.facebook.internal.n0 r6 = this.b;
            if (r6 == null) goto L7;
            r6.d(Intrinsics.o("    ", r4), "<Image>");
            return;
        }

        public final void e(@NotNull String r6, @NotNull byte[] r7) {
            Intrinsics.checkNotNullParameter(r6, "key");
            Intrinsics.checkNotNullParameter(r7, "bytes");
            f(r6, r6, "content/unknown");
            this.a.write(r7);
            i("", new Object[0]);
            k();
            com.facebook.internal.n0 r1 = this.b;
            if (r1 == null) goto L7;
            String r8 = Intrinsics.o("    ", r6);
            kotlin.jvm.internal.d0 r2 = kotlin.jvm.internal.d0.a;
            String r9 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(r7.length)}, 1));
            Intrinsics.checkNotNullExpressionValue(r9, "java.lang.String.format(locale, format, *args)");
            r1.d(r8, r9);
            return;
        }

        public final void f(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
            if (this.d == true) goto L11;
            c("Content-Disposition: form-data; name=\"%s\"", new Object[]{r4});
            if (r5 == null) goto L7;
            c("; filename=\"%s\"", new Object[]{r5});
        L7:
            i("", new Object[0]);
            if (r6 == null) goto L10;
            i("%s: %s", new Object[]{"Content-Type", r6});
        L10:
            i("", new Object[0]);
            return;
        L11:
            OutputStream r7 = this.a;
            kotlin.jvm.internal.d0 r8 = kotlin.jvm.internal.d0.a;
            String r9 = String.format("%s=", Arrays.copyOf(new Object[]{r4}, 1));
            Intrinsics.checkNotNullExpressionValue(r9, "java.lang.String.format(format, *args)");
            Charset r10 = kotlin.text.b.b;
            if (r9 == null) goto L16;
            byte[] r11 = r9.getBytes(r10);
            Intrinsics.checkNotNullExpressionValue(r11, "(this as java.lang.String).getBytes(charset)");
            r7.write(r11);
            return;
        L16:
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }

        public final void g(@NotNull String r5, @NotNull Uri r6, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r5, "key");
            Intrinsics.checkNotNullParameter(r6, "contentUri");
            if (r7 != null) goto L5;
            r7 = "content/unknown";
        L5:
            f(r5, r5, r7);
            if ((this.a instanceof g0) == false) goto L8;
            ((g0) this.a).b(z0.A(r6));
            int r8 = 0;
        L9:
            i("", new Object[0]);
            k();
            com.facebook.internal.n0 r9 = this.b;
            if (r9 == null) goto L14;
            String r10 = Intrinsics.o("    ", r5);
            kotlin.jvm.internal.d0 r1 = kotlin.jvm.internal.d0.a;
            String r11 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(r8)}, 1));
            Intrinsics.checkNotNullExpressionValue(r11, "java.lang.String.format(locale, format, *args)");
            r9.d(r10, r11);
            return;
        L14:
            return;
        L8:
            InputStream r12 = w.l().getContentResolver().openInputStream(r6);
            z0 r13 = z0.a;
            r8 = z0.q(r12, this.a) + 0;
            goto L9
        }

        public final void h(@NotNull String r5, @NotNull ParcelFileDescriptor r6, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r5, "key");
            Intrinsics.checkNotNullParameter(r6, "descriptor");
            if (r7 != null) goto L5;
            r7 = "content/unknown";
        L5:
            f(r5, r5, r7);
            OutputStream r8 = this.a;
            if ((r8 instanceof g0) == false) goto L8;
            ((g0) r8).b(r6.getStatSize());
            int r9 = 0;
        L9:
            i("", new Object[0]);
            k();
            com.facebook.internal.n0 r10 = this.b;
            if (r10 == null) goto L14;
            String r11 = Intrinsics.o("    ", r5);
            kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
            String r12 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(r9)}, 1));
            Intrinsics.checkNotNullExpressionValue(r12, "java.lang.String.format(locale, format, *args)");
            r10.d(r11, r12);
            return;
        L14:
            return;
        L8:
            ParcelFileDescriptor.AutoCloseInputStream r13 = new ParcelFileDescriptor.AutoCloseInputStream(r6);
            z0 r14 = z0.a;
            r9 = z0.q(r13, this.a) + 0;
            goto L9
        }

        public final void i(@NotNull String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, "format");
            Intrinsics.checkNotNullParameter(r3, "args");
            c(r2, Arrays.copyOf(r3, r3.length));
            if (this.d == true) goto L6;
            c("\r\n", new Object[0]);
            return;
        }

        public final void j(@NotNull String r3, @Nullable Object r4, @Nullable GraphRequest r5) {
            Intrinsics.checkNotNullParameter(r3, "key");
            Closeable r0 = this.a;
            if ((r0 instanceof j0) == false) goto L5;
            ((j0) r0).a(r5);
        L5:
            c r6 = GraphRequest.n;
            if (c.d(r6, r4) == false) goto L9;
            a(r3, c.e(r6, r4));
            return;
        L9:
            if ((r4 instanceof Bitmap) == false) goto L12;
            d(r3, (Bitmap) r4);
            return;
        L12:
            if ((r4 instanceof byte[]) == false) goto L15;
            e(r3, (byte[]) r4);
            return;
        L15:
            if ((r4 instanceof Uri) == false) goto L18;
            g(r3, (Uri) r4, null);
            return;
        L18:
            if ((r4 instanceof ParcelFileDescriptor) == false) goto L21;
            h(r3, (ParcelFileDescriptor) r4, null);
            return;
        L21:
            if ((r4 instanceof ParcelableResourceWithMimeType) == false) goto L32;
            ParcelableResourceWithMimeType r7 = (ParcelableResourceWithMimeType) r4;
            Parcelable r8 = r7.getResource();
            String r9 = r7.getMimeType();
            if ((r8 instanceof ParcelFileDescriptor) == false) goto L26;
            h(r3, (ParcelFileDescriptor) r8, r9);
            return;
        L26:
            if ((r8 instanceof Uri) == false) goto L30;
            g(r3, (Uri) r8, r9);
            return;
        L30:
            throw b();
        L32:
            throw b();
        }

        public final void k() {
            if (this.d == true) goto L5;
            i("--%s", new Object[]{GraphRequest.d()});
            return;
        L5:
            OutputStream r0 = this.a;
            byte[] r1 = ContainerUtils.FIELD_DELIMITER.getBytes(kotlin.text.b.b);
            Intrinsics.checkNotNullExpressionValue(r1, "(this as java.lang.String).getBytes(charset)");
            r0.write(r1);
        }

        public final void l(@NotNull String r8, @NotNull JSONArray r9, @NotNull Collection<GraphRequest> r10) {
            Intrinsics.checkNotNullParameter(r8, "key");
            Intrinsics.checkNotNullParameter(r9, "requestJsonArray");
            Intrinsics.checkNotNullParameter(r10, "requests");
            Closeable r0 = this.a;
            if ((r0 instanceof j0) == true) goto L6;
            String r11 = r9.toString();
            Intrinsics.checkNotNullExpressionValue(r11, "requestJsonArray.toString()");
            a(r8, r11);
            return;
        L6:
            j0 r1 = (j0) r0;
            f(r8, null, null);
            c("[", new Object[0]);
            Iterator<GraphRequest> r12 = r10.iterator();
            int r3 = 0;
        L8:
            if (r12.hasNext() == false) goto L14;
            int r4 = r3 + 1;
            GraphRequest r5 = r12.next();
            JSONObject r6 = r9.getJSONObject(r3);
            r1.a(r5);
            if (r3 <= 0) goto L12;
            c(",%s", new Object[]{r6.toString()});
        L13:
            r3 = r4;
            goto L8
        L12:
            c("%s", new Object[]{r6.toString()});
            goto L13
        L14:
            c("]", new Object[0]);
            com.facebook.internal.n0 r13 = this.b;
            if (r13 == null) goto L22;
            String r14 = Intrinsics.o("    ", r8);
            String r15 = r9.toString();
            Intrinsics.checkNotNullExpressionValue(r15, "requestJsonArray.toString()");
            r13.d(r14, r15);
            return;
        }
    }

    @Metadata
    public static final class h implements e {
        final /* synthetic */ ArrayList<String> a;

        h(ArrayList<String> r1) {
            this.a = r1;
        }

        @Override // com.facebook.GraphRequest.e
        public void a(@NotNull String r6, @NotNull String r7) throws IOException {
            Intrinsics.checkNotNullParameter(r6, "key");
            Intrinsics.checkNotNullParameter(r7, "value");
            ArrayList<String> r0 = this.a;
            kotlin.jvm.internal.d0 r1 = kotlin.jvm.internal.d0.a;
            String r8 = String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{r6, URLEncoder.encode(r7, "UTF-8")}, 2));
            Intrinsics.checkNotNullExpressionValue(r8, "java.lang.String.format(locale, format, *args)");
            r0.add(r8);
        }
    }

    static {
        n = new c(null);
        o = GraphRequest.class.getSimpleName();
        char[] r0 = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        Intrinsics.checkNotNullExpressionValue(r0, "(this as java.lang.String).toCharArray()");
        StringBuilder r1 = new StringBuilder();
        SecureRandom r2 = new SecureRandom();
        int r3 = r2.nextInt(11) + 30;
        if (r3 <= 0) goto L7;
        int r4 = 0;
    L5:
        r4 = r4 + 1;
        r1.append(r0[r2.nextInt(r0.length)]);
        if (r4 < r3) goto L5;
    L7:
        String r5 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r5, "buffer.toString()");
        p = r5;
        r = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    @JvmOverloads
    public GraphRequest() {
        this(null, null, null, null, null, null, 63, null);
    }

    @JvmOverloads
    public GraphRequest(@Nullable AccessToken r2, @Nullable String r3, @Nullable Bundle r4, @Nullable HttpMethod r5, @Nullable b r6, @Nullable String r7) {
        this.f = true;
        this.a = r2;
        this.b = r3;
        this.i = r7;
        F(r6);
        I(r5);
        if (r4 == null) goto L5;
        Bundle r8 = new Bundle(r4);
    L6:
        this.g = r8;
        if (this.i != null) goto L10;
        this.i = w.x();
        return;
    L10:
        return;
    L5:
        r8 = new Bundle();
        goto L6
    }

    public /* synthetic */ GraphRequest(AccessToken r6, String r7, Bundle r8, HttpMethod r9, b r10, String r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        AccessToken r14 = null;
    L7:
        if ((r12 & 2) == 0) goto L9;
        String r1 = null;
    L11:
        if ((r12 & 4) == 0) goto L13;
        Bundle r2 = null;
    L15:
        if ((r12 & 8) == 0) goto L17;
        HttpMethod r3 = null;
    L19:
        if ((r12 & 16) == 0) goto L21;
        b r4 = null;
    L23:
        if ((r12 & 32) == 0) goto L25;
        String r15 = null;
    L26:
        this(r14, r1, r2, r3, r4, r15);
        return;
    L25:
        r15 = r11;
        goto L26
    L21:
        r4 = r10;
        goto L23
    L17:
        r3 = r9;
        goto L19
    L13:
        r2 = r8;
        goto L15
    L9:
        r1 = r7;
        goto L11
    L5:
        r14 = r6;
        goto L7
    }

    private final boolean A() {
        if (Intrinsics.c(w.y(), "instagram.com") == true) goto L6;
        return true;
    L6:
        return !z();
    }

    @JvmStatic
    @NotNull
    public static final GraphRequest B(@Nullable AccessToken r1, @Nullable String r2, @Nullable b r3) {
        return n.x(r1, r2, r3);
    }

    @JvmStatic
    @NotNull
    public static final GraphRequest C(@Nullable AccessToken r1, @Nullable d r2) {
        return n.y(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final GraphRequest D(@Nullable AccessToken r1, @Nullable String r2, @Nullable JSONObject r3, @Nullable b r4) {
        return n.A(r1, r2, r3, r4);
    }

    private final void E(JSONArray r11, Map<String, a> r12) throws JSONException, IOException {
        JSONObject r0 = new JSONObject();
        String r1 = this.d;
        if (r1 == null) goto L5;
        r0.put("name", r1);
        r0.put("omit_response_on_success", this.f);
    L5:
        String r2 = this.e;
        if (r2 == null) goto L8;
        r0.put("depends_on", r2);
    L8:
        String r3 = v();
        r0.put("relative_url", r3);
        r0.put("method", this.k);
        AccessToken r4 = this.a;
        if (r4 == null) goto L11;
        com.facebook.internal.n0.e.d(r4.getToken());
    L11:
        ArrayList r5 = new ArrayList();
        Iterator<String> r6 = this.g.keySet().iterator();
    L13:
        if (r6.hasNext() == false) goto L18;
        Object r7 = this.g.get(r6.next());
        if (c.c(n, r7) == false) goto L13;
        kotlin.jvm.internal.d0 r8 = kotlin.jvm.internal.d0.a;
        String r9 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(r12.size())}, 2));
        Intrinsics.checkNotNullExpressionValue(r9, "java.lang.String.format(locale, format, *args)");
        r5.add(r9);
        r12.put(r9, new a(this, r7));
        goto L13
    L18:
        if (r5.isEmpty() == true) goto L20;
        r0.put("attached_files", TextUtils.join(",", r5));
    L20:
        JSONObject r13 = this.c;
        if (r13 == null) goto L23;
        ArrayList r10 = new ArrayList();
        c.f(n, r13, r3, new h(r10));
        r0.put("body", TextUtils.join(ContainerUtils.FIELD_DELIMITER, r10));
    L23:
        r11.put(r0);
    }

    private final boolean L() {
        String r0 = n();
        if (r0 != null) goto L5;
        boolean r4 = false;
    L7:
        if (r0 != null) goto L9;
    L12:
        boolean r1 = false;
    L13:
        if (r1 == false) goto L18;
        if (z() == false) goto L18;
        return true;
    L18:
        if (A() == true) goto L21;
        if (r4 == true) goto L21;
        return true;
    L21:
        return false;
    L9:
        if (kotlin.text.h.P(r0, "IG", false, 2, null) == false) goto L12;
        if (r4 == true) goto L12;
        r1 = true;
        goto L13
    L5:
        r4 = kotlin.text.h.U(r0, HiAnalyticsConstant.REPORT_VAL_SEPARATOR, false, 2, null);
        goto L7
    }

    public static /* synthetic */ void a(b r0, GraphResponse r1) {
        b(r0, r1);
    }

    private static final void b(b r9, GraphResponse r10) {
        Intrinsics.checkNotNullParameter(r10, "response");
        JSONObject r0 = r10.c();
        if (r0 != null) goto L5;
        JSONObject r1 = null;
    L6:
        if (r1 != null) goto L8;
        JSONArray r2 = null;
    L9:
        if (r2 == null) goto L34;
        int r3 = 0;
        int r4 = r2.length();
        if (r4 <= 0) goto L34;
    L12:
        int r5 = r3 + 1;
        JSONObject r6 = r2.optJSONObject(r3);
        if (r6 != null) goto L15;
        String r7 = null;
    L16:
        if (r6 != null) goto L18;
        String r8 = null;
    L19:
        if (r6 != null) goto L21;
        String r11 = null;
    L22:
        if (r7 == null) goto L31;
        if (r8 == null) goto L31;
        LoggingBehavior r12 = LoggingBehavior.GRAPH_API_DEBUG_INFO;
        if (Intrinsics.c(r8, "warning") == false) goto L28;
        r12 = LoggingBehavior.GRAPH_API_DEBUG_WARNING;
    L28:
        if (z0.e0(r11) == true) goto L30;
        r7 = r7 + " Link: " + r11;
    L30:
        com.facebook.internal.n0.a r13 = com.facebook.internal.n0.e;
        String r14 = o;
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.b(r12, r14, r7);
    L31:
        if (r5 >= r4) goto L34;
        r3 = r5;
        goto L12
    L21:
        r11 = r6.optString("link");
        goto L22
    L18:
        r8 = r6.optString("type");
        goto L19
    L15:
        r7 = r6.optString(CrashHianalyticsData.MESSAGE);
    L34:
        if (r9 == null) goto L39;
        r9.a(r10);
        return;
    L39:
        return;
    L8:
        r2 = r1.optJSONArray("messages");
        goto L9
    L5:
        r1 = r0.optJSONObject("__debug__");
        goto L6
    }

    public static final /* synthetic */ String c() {
        return q;
    }

    public static final /* synthetic */ String d() {
        return p;
    }

    public static final /* synthetic */ String e() {
        return s;
    }

    public static final /* synthetic */ Pattern f() {
        return r;
    }

    public static final /* synthetic */ void g(GraphRequest r0, JSONArray r1, Map r2) {
        r0.E(r1, r2);
    }

    public static final /* synthetic */ void h(String r0) {
        s = r0;
    }

    private final void i() {
        Bundle r0 = this.g;
        if (L() == false) goto L6;
        String r1 = p();
    L5:
        r0.putString("access_token", r1);
    L10:
        if (r0.containsKey("access_token") == true) goto L14;
        z0 r2 = z0.a;
        if (z0.e0(w.s()) == false) goto L14;
        Log.w(o, "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.");
    L14:
        r0.putString("sdk", "android");
        r0.putString("format", "json");
        w r3 = w.a;
        if (w.J(LoggingBehavior.GRAPH_API_DEBUG_INFO) == false) goto L19;
        String r4 = "info";
    L17:
        r0.putString("debug", r4);
        return;
    L19:
        if (w.J(LoggingBehavior.GRAPH_API_DEBUG_WARNING) == false) goto L22;
        r4 = "warning";
        goto L17
    L22:
        return;
    L6:
        r1 = n();
        if (r1 == null) goto L10;
        goto L5
    }

    private final String j(String r5, boolean r6) {
        if (r6 == false) goto L4;
    L6:
        Uri.Builder r7 = Uri.parse(r5).buildUpon();
        Iterator<String> r8 = this.g.keySet().iterator();
    L8:
        if (r8.hasNext() == false) goto L20;
        String r0 = r8.next();
        Object r1 = this.g.get(r0);
        if (r1 != null) goto L12;
        r1 = "";
    L12:
        c r2 = n;
        if (c.d(r2, r1) == true) goto L14;
        if (this.k == HttpMethod.GET) goto L8;
        kotlin.jvm.internal.d0 r9 = kotlin.jvm.internal.d0.a;
        String r10 = String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{r1.getClass().getSimpleName()}, 1));
        Intrinsics.checkNotNullExpressionValue(r10, "java.lang.String.format(locale, format, *args)");
        throw new IllegalArgumentException(r10);
    L14:
        r7.appendQueryParameter(r0, c.e(r2, r1).toString());
        goto L8
    L20:
        String r11 = r7.toString();
        Intrinsics.checkNotNullExpressionValue(r11, "uriBuilder.toString()");
        return r11;
    L4:
        if (this.k != HttpMethod.POST) goto L6;
        return r5;
    }

    private final String n() {
        AccessToken r0 = this.a;
        if (r0 == null) goto L9;
        if (this.g.containsKey("access_token") == true) goto L13;
        String r1 = r0.getToken();
        com.facebook.internal.n0.e.d(r1);
        return r1;
    L13:
        return this.g.getString("access_token");
    L9:
        if (this.g.containsKey("access_token") == true) goto L13;
        return p();
    }

    private final String p() {
        String r0 = w.m();
        String r1 = w.s();
        boolean r3 = true;
        if (r0.length() <= 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L8;
    L13:
        z0 r4 = z0.a;
        z0.l0(o, "Warning: Request without access token missing application ID or client token.");
        return null;
    L8:
        if (r1.length() > 0) goto L11;
        r3 = false;
    L11:
        if (r3 == false) goto L13;
        return r0 + '|' + r1;
    L5:
        r2 = false;
        goto L6
    }

    private final String s() {
        if (r.matcher(this.b).matches() == true) goto L7;
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = String.format("%s/%s", Arrays.copyOf(new Object[]{this.i, this.b}, 2));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        return r1;
    L7:
        return this.b;
    }

    private final String y(String r4) {
        if (A() == true) goto L5;
        r4 = t0.f();
    L5:
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r5 = String.format("%s/%s", Arrays.copyOf(new Object[]{r4, s()}, 2));
        Intrinsics.checkNotNullExpressionValue(r5, "java.lang.String.format(format, *args)");
        return r5;
    }

    private final boolean z() {
        if (this.b != null) goto L5;
        return false;
    L5:
        String r0 = "^/?" + w.m() + "/?.*";
        if (this.l == false) goto L8;
    L11:
        return true;
    L8:
        if (Pattern.matches(r0, this.b) == true) goto L11;
        if (Pattern.matches("^/?app/?.*", this.b) == true) goto L11;
        return false;
    }

    public final void F(@Nullable final b r2) {
        w r0 = w.a;
        if (w.J(LoggingBehavior.GRAPH_API_DEBUG_INFO) == false) goto L5;
    L8:
        this.j = new x(r2);
        return;
    L5:
        if (w.J(LoggingBehavior.GRAPH_API_DEBUG_WARNING) == true) goto L8;
        this.j = r2;
    }

    public final void G(boolean r1) {
        this.l = r1;
    }

    public final void H(@Nullable JSONObject r1) {
        this.c = r1;
    }

    public final void I(@Nullable HttpMethod r2) {
        if (this.m != null) goto L5;
    L9:
        if (r2 != null) goto L11;
        r2 = HttpMethod.GET;
    L11:
        this.k = r2;
        return;
    L5:
        if (r2 == HttpMethod.GET) goto L9;
        throw new FacebookException("Can't change HTTP method on request with overridden URL.");
    }

    public final void J(@NotNull Bundle r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void K(@Nullable Object r1) {
        this.h = r1;
    }

    @NotNull
    public final GraphResponse k() {
        return n.h(this);
    }

    @NotNull
    public final a0 l() {
        return n.n(new GraphRequest[]{this});
    }

    @Nullable
    public final AccessToken m() {
        return this.a;
    }

    @Nullable
    public final b o() {
        return this.j;
    }

    @Nullable
    public final JSONObject q() {
        return this.c;
    }

    @Nullable
    public final String r() {
        return this.b;
    }

    @Nullable
    public final HttpMethod t() {
        return this.k;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("{Request: ");
        r0.append(" accessToken: ");
        Object r1 = this.a;
        if (r1 != null) goto L5;
        r1 = "null";
    L5:
        r0.append(r1);
        r0.append(", graphPath: ");
        r0.append(this.b);
        r0.append(", graphObject: ");
        r0.append(this.c);
        r0.append(", httpMethod: ");
        r0.append(this.k);
        r0.append(", parameters: ");
        r0.append(this.g);
        r0.append("}");
        String r2 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "StringBuilder()\n        .append(\"{Request: \")\n        .append(\" accessToken: \")\n        .append(if (accessToken == null) \"null\" else accessToken)\n        .append(\", graphPath: \")\n        .append(graphPath)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", httpMethod: \")\n        .append(httpMethod)\n        .append(\", parameters: \")\n        .append(parameters)\n        .append(\"}\")\n        .toString()");
        return r2;
    }

    @NotNull
    public final Bundle u() {
        return this.g;
    }

    @NotNull
    public final String v() {
        if (this.m != null) goto L7;
        String r0 = y(t0.h());
        i();
        Uri r1 = Uri.parse(j(r0, true));
        kotlin.jvm.internal.d0 r2 = kotlin.jvm.internal.d0.a;
        String r3 = String.format("%s?%s", Arrays.copyOf(new Object[]{r1.getPath(), r1.getQuery()}, 2));
        Intrinsics.checkNotNullExpressionValue(r3, "java.lang.String.format(format, *args)");
        return r3;
    L7:
        throw new FacebookException("Can't override URL for a batch request");
    }

    @Nullable
    public final Object w() {
        return this.h;
    }

    @NotNull
    public final String x() {
        String r0 = this.m;
        if (r0 != null) goto L5;
        String r1 = this.b;
        if (this.k != HttpMethod.POST) goto L12;
        if (r1 == null) goto L12;
        if (kotlin.text.h.y(r1, "/videos", false, 2, null) == false) goto L12;
        String r2 = t0.j();
    L13:
        String r3 = y(r2);
        i();
        return j(r3, false);
    L12:
        t0 r4 = t0.a;
        r2 = t0.i(w.y());
        goto L13
    L5:
        return String.valueOf(r0);
    }
}
