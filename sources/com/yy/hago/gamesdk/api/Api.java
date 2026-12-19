package com.yy.hago.gamesdk.api;

import android.os.SystemClock;
import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hago.gamesdk.interfaces.d;
import com.yy.hago.gamesdk.interfaces.e;
import com.yy.hago.gamesdk.interfaces.f;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.o;
import kotlin.text.h;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class Api {

    @NotNull
    private final String a;

    @NotNull
    private final d b;

    @Metadata
    private static final class ApiException extends RuntimeException {
        private final int httpCode;

        public ApiException(int r1) {
            this.httpCode = r1;
        }

        public final int getHttpCode() {
            return this.httpCode;
        }
    }

    @Metadata
    public static final class a implements com.yy.hago.gamesdk.callback.c<JSONObject> {
        final /* synthetic */ com.yy.hago.gamesdk.callback.c a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;

        a(com.yy.hago.gamesdk.callback.c r1, String r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hago.gamesdk.callback.c
        public /* bridge */ /* synthetic */ void a(JSONObject r1) {
            c(r1);
        }

        @Override // com.yy.hago.gamesdk.callback.c
        public void b(@NotNull String r8, @NotNull Exception r9) {
            Intrinsics.g(r8, CrashHianalyticsData.MESSAGE);
            Intrinsics.g(r9, "exception");
            this.a.b(r8, r9);
            if ((r9 instanceof ApiException) == false) goto L7;
            String r10 = String.valueOf(((ApiException) r9).getHttpCode());
        L5:
            String r4 = r10;
            f r0 = com.yy.hago.gamesdk.a.e();
            if (r0 == null) goto L18;
            String r1 = "gamesdk_http_request/" + this.b;
            long r2 = SystemClock.elapsedRealtime() - this.c;
            String r11 = r9.getMessage();
            if (r11 != null) goto L16;
            r11 = "";
        L16:
            r0.a(r1, r2, r4, j0.e(o.a(RemoteMessageConst.MessageBody.MSG, r11)));
            return;
        L18:
            return;
        L7:
            if ((r9 instanceof IOException) == false) goto L9;
            r10 = "999";
            goto L5
        L9:
            r10 = "-1";
            goto L5
        }

        public void c(@NotNull JSONObject r10) {
            Intrinsics.g(r10, "result");
            this.a.a(r10);
            f r1 = com.yy.hago.gamesdk.a.e();
            if (r1 == null) goto L6;
            f.a.a(r1, "gamesdk_http_request/" + this.b, SystemClock.elapsedRealtime() - this.c, "0", null, 8, null);
            return;
        }
    }

    @Metadata
    public static final class b implements Callback {
        final /* synthetic */ Api a;
        final /* synthetic */ Ref$ObjectRef b;
        final /* synthetic */ com.yy.hago.gamesdk.callback.c c;

        b(Api r1, Ref$ObjectRef r2, com.yy.hago.gamesdk.callback.c r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // okhttp3.Callback
        public void onFailure(@NotNull Call r4, @NotNull IOException r5) {
            Intrinsics.g(r4, "call");
            Intrinsics.g(r5, "e");
            Log.e(this.a.c(), ((String) this.b.element) + " error", r5);
            String r6 = r5.getMessage();
            if (r6 != null) goto L5;
            r6 = "unknownIOException";
        L5:
            Api.a(this.a, (String) this.b.element, this.c, r6, r5);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // okhttp3.Callback
        public void onResponse(@NotNull Call r8, @NotNull Response r9) {
            Intrinsics.g(r8, "call");
            Intrinsics.g(r9, "response");
            if (r9.isSuccessful() == true) goto L6;
            Log.e(this.a.c(), ((String) this.b.element) + " response not successful");
            r9.close();
            Api.a(this.a, (String) this.b.element, this.c, "response not successful: " + r9.message(), new ApiException(r9.code()));
            return;
        L6:
            ResponseBody r10 = r9.body();
            if (r10 != null) goto L10;
            Api.a(this.a, (String) this.b.element, this.c, "response.body() null", new ApiException(r9.code()));
            r9.close();
            return;
        L10:
            String r11 = r10.string();
            r9.close();
            JSONObject r12 = new JSONObject(r11);     // Catch: Exception -> L16
            int r1 = r12.optInt("errcode", -5);     // Catch: Exception -> L16
            String r2 = r12.optString("errmsg", "no errmsg");     // Catch: Exception -> L16
            if (r1 != 0) goto L14;
            this.c.a(r12);     // Catch: Exception -> L16
        L19:
            return;
        L14:
            this.c.b("result exception " + r1 + ' ' + r2, new RuntimeException("result exception " + r1 + ' ' + r2));     // Catch: Exception -> L16
        L16:
            e = move-exception;
            Log.e(this.a.c(), ((String) this.b.element) + " json exception " + r11, e);
            Api.a(this.a, (String) this.b.element, this.c, "json exception: " + e.getMessage(), e);
        }
    }

    public Api(@NotNull d r2) {
        Intrinsics.g(r2, "bridge");
        this.b = r2;
        this.a = "GAMESDK-API";
    }

    public static final /* synthetic */ void a(Api r0, @NotNull String r1, @NotNull com.yy.hago.gamesdk.callback.c r2, @NotNull String r3, @NotNull Exception r4) {
        r0.e(r1, r2, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d(String r6, com.yy.hago.gamesdk.callback.c<JSONObject> r7) {
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        boolean r1 = h.N(r6, "http", true);
        T r8 = r6;
        if (r1 == true) goto L6;
        r8 = this.b.g() + r6;
    L6:
        r0.element = r8;
        Request r9 = new Request.Builder().url((String) r0.element).build();
        e r2 = this.b.e();
        if (r2 == null) goto L9;
        r2.d(this.a, "gamesdk api request " + ((String) r0.element));
    L9:
        this.b.d().newCall(r9).enqueue(new b(this, r0, r7));
    }

    private final void e(String r4, com.yy.hago.gamesdk.callback.c<JSONObject> r5, String r6, Exception r7) {
        if (h.N(r4, "https://", true) == false) goto L5;
        d(h.H(r4, "https://", "http://", true), r5);
        return;
    L5:
        r5.b(r6, r7);
    }

    public final void b(@NotNull String r4, @NotNull com.yy.hago.gamesdk.callback.c<JSONObject> r5, @NotNull String r6) {
        Intrinsics.g(r4, "uri");
        Intrinsics.g(r5, "callback");
        Intrinsics.g(r6, "reportUri");
        d(r4, new a(r5, r6, SystemClock.elapsedRealtime()));
    }

    @NotNull
    public final String c() {
        return this.a;
    }
}
