package com.facebook;

import android.util.Log;
import com.facebook.internal.z0;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class GraphResponse {

    @NotNull
    public static final a i = null;

    @Nullable
    private static final String j = null;

    @NotNull
    private final GraphRequest a;

    @Nullable
    private final HttpURLConnection b;

    @Nullable
    private final String c;

    @Nullable
    private final JSONObject d;

    @Nullable
    private final JSONArray e;

    @Nullable
    private final FacebookRequestError f;

    @Nullable
    private final JSONObject g;

    @Nullable
    private final JSONArray h;

    @Metadata
    public static final enum PagingDirection extends Enum<PagingDirection> {
        private static final /* synthetic */ PagingDirection[] $VALUES = null;
        public static final PagingDirection NEXT = null;
        public static final PagingDirection PREVIOUS = null;

        private static final /* synthetic */ PagingDirection[] $values() {
            return new PagingDirection[]{NEXT, PREVIOUS};
        }

        static {
            NEXT = new PagingDirection("NEXT", 0);
            PREVIOUS = new PagingDirection("PREVIOUS", 1);
            $VALUES = $values();
        }

        private PagingDirection(String r1, int r2) {
            super(r1, r2);
        }

        public static PagingDirection valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (PagingDirection) Enum.valueOf(PagingDirection.class, r1);
        }

        public static PagingDirection[] values() {
            PagingDirection[] r0 = $VALUES;
            return (PagingDirection[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final GraphResponse b(GraphRequest r3, HttpURLConnection r4, Object r5, Object r6) throws JSONException {
            Boolean r1 = null;
            if ((r5 instanceof JSONObject) == false) goto L32;
            JSONObject r7 = (JSONObject) r5;
            FacebookRequestError r8 = FacebookRequestError.Companion.a(r7, r6, r4);
            if (r8 == null) goto L22;
            Log.e(GraphResponse.a(), r8.toString());
            if (r8.getErrorCode() != 190) goto L21;
            z0 r9 = z0.a;
            if (z0.a0(r3.m()) == false) goto L21;
            if (r8.getSubErrorCode() == 493) goto L13;
            AccessToken.Companion.p(null);
            goto L21
        L13:
            AccessToken.d r10 = AccessToken.Companion;
            AccessToken r0 = r10.i();
            if (r0 == null) goto L18;
            r1 = Boolean.valueOf(r0.isExpired());
        L18:
            if (Intrinsics.c(r1, Boolean.FALSE) == false) goto L21;
            r10.h();
        L21:
            return new GraphResponse(r3, r4, r8);
        L22:
            Object r11 = z0.P(r7, "body", "FACEBOOK_NON_JSON_RESULT");
            if ((r11 instanceof JSONObject) == false) goto L27;
            JSONObject r12 = (JSONObject) r11;
            return new GraphResponse(r3, r4, r12.toString(), r12);
        L27:
            if ((r11 instanceof JSONArray) == false) goto L30;
            JSONArray r13 = (JSONArray) r11;
            return new GraphResponse(r3, r4, r13.toString(), r13);
        L30:
            r5 = JSONObject.NULL;
            Intrinsics.checkNotNullExpressionValue(r5, "NULL");
        L32:
            if (r5 != JSONObject.NULL) goto L36;
            return new GraphResponse(r3, r4, r5.toString(), null);
        L36:
            throw new FacebookException(Intrinsics.o("Got unexpected object type in response, class: ", r5.getClass().getSimpleName()));
        }

        private final List<GraphResponse> c(HttpURLConnection r9, List<GraphRequest> r10, Object r11) throws FacebookException, JSONException {
            int r0 = r10.size();
            ArrayList r1 = new ArrayList(r0);
            int r2 = 0;
            if (r0 != 1) goto L16;
            GraphRequest r3 = r10.get(0);
            JSONObject r4 = new JSONObject();     // Catch: IOException -> L11 JSONException -> L13
            r4.put("body", r11);     // Catch: IOException -> L11 JSONException -> L13
            if (r9 != null) goto L8;
            int r5 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        L9:
            r4.put("code", r5);     // Catch: IOException -> L11 JSONException -> L13
            JSONArray r6 = new JSONArray();     // Catch: IOException -> L11 JSONException -> L13
            r6.put(r4);     // Catch: IOException -> L11 JSONException -> L13
            Object r7 = r6;
        L18:
            if ((r7 instanceof JSONArray) == false) goto L36;
            JSONArray r8 = (JSONArray) r7;
            if (r8.length() != r0) goto L36;
            int r12 = r8.length();
            if (r12 <= 0) goto L34;
        L23:
            int r13 = r2 + 1;
            GraphRequest r14 = r10.get(r2);
            Object r15 = ((JSONArray) r7).get(r2);     // Catch: FacebookException -> L26 JSONException -> L28
            Intrinsics.checkNotNullExpressionValue(r15, "obj");     // Catch: FacebookException -> L26 JSONException -> L28
            r1.add(b(r14, r9, r15, r11));     // Catch: FacebookException -> L26 JSONException -> L28
        L31:
            if (r13 >= r12) goto L34;
            r2 = r13;
            goto L23
        L26:
            e = move-exception;
            GraphResponse r16 = new GraphResponse(r14, r9, new FacebookRequestError(r9, e));
        L30:
            r1.add(r16);
        L28:
            e = move-exception;
            r16 = new GraphResponse(r14, r9, new FacebookRequestError(r9, e));
        L34:
            return r1;
        L36:
            throw new FacebookException("Unexpected number of results");
        L8:
            r5 = r9.getResponseCode();     // Catch: IOException -> L11 JSONException -> L13
        L11:
            e = move-exception;
            GraphResponse r17 = new GraphResponse(r3, r9, new FacebookRequestError(r9, e));
        L15:
            r1.add(r17);
        L13:
            e = move-exception;
            r17 = new GraphResponse(r3, r9, new FacebookRequestError(r9, e));
        L16:
            r7 = r11;
            goto L18
        }

        @JvmStatic
        @NotNull
        public final List<GraphResponse> a(@NotNull List<GraphRequest> r5, @Nullable HttpURLConnection r6, @Nullable FacebookException r7) {
            Intrinsics.checkNotNullParameter(r5, "requests");
            ArrayList r0 = new ArrayList(kotlin.collections.r.w(r5, 10));
            Iterator<T> r8 = r5.iterator();
        L4:
            if (r8.hasNext() == false) goto L6;
            r0.add(new GraphResponse((GraphRequest) r8.next(), r6, new FacebookRequestError(r6, r7)));
            goto L4
        L6:
            return r0;
        }

        @JvmStatic
        @NotNull
        public final List<GraphResponse> d(@Nullable InputStream r6, @Nullable HttpURLConnection r7, @NotNull b0 r8) throws FacebookException, JSONException, IOException {
            Intrinsics.checkNotNullParameter(r8, "requests");
            String r9 = z0.v0(r6);
            com.facebook.internal.n0.e.c(LoggingBehavior.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", new Object[]{Integer.valueOf(r9.length()), r9});
            return e(r9, r7, r8);
        }

        @JvmStatic
        @NotNull
        public final List<GraphResponse> e(@NotNull String r5, @Nullable HttpURLConnection r6, @NotNull b0 r7) throws FacebookException, JSONException, IOException {
            Intrinsics.checkNotNullParameter(r5, "responseString");
            Intrinsics.checkNotNullParameter(r7, "requests");
            Object r0 = new JSONTokener(r5).nextValue();
            Intrinsics.checkNotNullExpressionValue(r0, "resultObject");
            List<GraphResponse> r8 = c(r6, r7, r0);
            com.facebook.internal.n0.e.c(LoggingBehavior.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", new Object[]{r7.m(), Integer.valueOf(r5.length()), r8});
            return r8;
        }

        @JvmStatic
        @NotNull
        public final List<GraphResponse> f(@NotNull HttpURLConnection r9, @NotNull b0 r10) {
            Intrinsics.checkNotNullParameter(r9, "connection");
            Intrinsics.checkNotNullParameter(r10, "requests");
            InputStream r4 = null;
        L13:
            th = move-exception;
            z0.j(null);
            throw th;
        L17:
            e = move-exception;
            com.facebook.internal.n0.e.c(LoggingBehavior.REQUESTS, "Response", "Response <Error>: %s", new Object[]{e});     // Catch: Throwable -> L13
            List<GraphResponse> r11 = a(r10, r9, e);     // Catch: Throwable -> L13
        L10:
            z0.j(r4);
            return r11;
        L15:
            e = move-exception;
            com.facebook.internal.n0.e.c(LoggingBehavior.REQUESTS, "Response", "Response <Error>: %s", new Object[]{e});     // Catch: Throwable -> L13
            r11 = a(r10, r9, new FacebookException(e));     // Catch: Throwable -> L13
            goto L10
        L4:
            if (w.G() == true) goto L6;
            Log.e(GraphResponse.a(), "GraphRequest can't be used when Facebook SDK isn't fully initialized");     // Catch: Throwable -> L13 Exception -> L15 FacebookException -> L17
            throw new FacebookException("GraphRequest can't be used when Facebook SDK isn't fully initialized");     // Catch: Throwable -> L13 Exception -> L15 FacebookException -> L17
        L6:
            if (r9.getResponseCode() < 400) goto L8;
            r4 = r9.getErrorStream();     // Catch: Throwable -> L13 Exception -> L15 FacebookException -> L17
        L9:
            r11 = d(r4, r9, r10);     // Catch: Throwable -> L13 Exception -> L15 FacebookException -> L17
            goto L10
        L8:
            r4 = r9.getInputStream();     // Catch: Throwable -> L13 Exception -> L15 FacebookException -> L17
            goto L9
        }
    }

    static {
        i = new a(null);
        j = GraphResponse.class.getCanonicalName();
    }

    public GraphResponse(@NotNull GraphRequest r9, @Nullable HttpURLConnection r10, @NotNull FacebookRequestError r11) {
        Intrinsics.checkNotNullParameter(r9, "request");
        Intrinsics.checkNotNullParameter(r11, "error");
        this(r9, r10, null, null, null, r11);
    }

    public GraphResponse(@NotNull GraphRequest r9, @Nullable HttpURLConnection r10, @NotNull String r11, @NotNull JSONArray r12) {
        Intrinsics.checkNotNullParameter(r9, "request");
        Intrinsics.checkNotNullParameter(r11, "rawResponse");
        Intrinsics.checkNotNullParameter(r12, "graphObjects");
        this(r9, r10, r11, null, r12, null);
    }

    public GraphResponse(@NotNull GraphRequest r9, @Nullable HttpURLConnection r10, @NotNull String r11, @Nullable JSONObject r12) {
        Intrinsics.checkNotNullParameter(r9, "request");
        Intrinsics.checkNotNullParameter(r11, "rawResponse");
        this(r9, r10, r11, r12, null, null);
    }

    public GraphResponse(@NotNull GraphRequest r2, @Nullable HttpURLConnection r3, @Nullable String r4, @Nullable JSONObject r5, @Nullable JSONArray r6, @Nullable FacebookRequestError r7) {
        Intrinsics.checkNotNullParameter(r2, "request");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r5;
        this.h = r6;
    }

    public static final /* synthetic */ String a() {
        return j;
    }

    @Nullable
    public final FacebookRequestError b() {
        return this.f;
    }

    @Nullable
    public final JSONObject c() {
        return this.d;
    }

    @Nullable
    public final JSONObject d() {
        return this.g;
    }

    @NotNull
    public String toString() {
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;     // Catch: IOException -> L8
        Locale r1 = Locale.US;     // Catch: IOException -> L8
        Object[] r3 = new Object[1];     // Catch: IOException -> L8
        HttpURLConnection r5 = this.b;     // Catch: IOException -> L8
        if (r5 != null) goto L5;
        int r6 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L6:
        r3[0] = Integer.valueOf(r6);     // Catch: IOException -> L8
        String r2 = String.format(r1, "%d", Arrays.copyOf(r3, 1));     // Catch: IOException -> L8
        Intrinsics.checkNotNullExpressionValue(r2, "java.lang.String.format(locale, format, *args)");     // Catch: IOException -> L8
    L9:
        String r4 = "{Response:  responseCode: " + r2 + ", graphObject: " + this.d + ", error: " + this.f + "}";
        Intrinsics.checkNotNullExpressionValue(r4, "StringBuilder()\n        .append(\"{Response: \")\n        .append(\" responseCode: \")\n        .append(responseCode)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", error: \")\n        .append(error)\n        .append(\"}\")\n        .toString()");
        return r4;
    L5:
        r6 = r5.getResponseCode();     // Catch: IOException -> L8
    L8:
        r2 = "unknown";
        goto L9
    }
}
