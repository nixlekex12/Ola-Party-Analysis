package com.yy.hago.gamesdk.remotedebug;

import android.os.Handler;
import android.util.Log;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.ConnectionPool;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class RemoteGameDebugService {
    private static final String d = null;
    private static OkHttpClient e;
    private static boolean f;
    private static ConcurrentLinkedQueue<String> g;
    private static String h;
    private static String i;
    private static String j;
    public static final a k = null;
    private final Handler a;
    private final Function0<Unit> b;
    private com.yy.hago.gamesdk.remotedebug.b c;

    @Metadata
    public static final class a {

        /* JADX INFO: renamed from: com.yy.hago.gamesdk.remotedebug.RemoteGameDebugService$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C1005a implements Callback {
            C1005a() {
            }

            @Override // okhttp3.Callback
            public void onFailure(@NotNull Call r2, @NotNull IOException r3) {
                Intrinsics.g(r2, "call");
                Intrinsics.g(r3, "e");
                RemoteGameDebugService.p(false);
                a.a(RemoteGameDebugService.k);
            }

            @Override // okhttp3.Callback
            public void onResponse(@NotNull Call r2, @NotNull Response r3) {
                Intrinsics.g(r2, "call");
                Intrinsics.g(r3, "response");
                RemoteGameDebugService.p(false);
                ResponseBody r4 = r3.body();
                if (r4 != null) goto L5;
                Intrinsics.r();
            L5:
                r4.close();
                a.a(RemoteGameDebugService.k);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(a r0) {
            r0.d();
        }

        private final String c(String r6, String r7) {
            String r8 = "http://" + RemoteGameDebugService.g() + ":3001/" + r7 + '/' + RemoteGameDebugService.h();
            String r0 = ".zip";
            if (h.y(r6, ".zip", false, 2, null) == false) goto L6;
            StringBuilder r9 = new StringBuilder();
        L5:
            r9.append(r8);
            r9.append(r0);
            return r9.toString();
        L6:
            r0 = ".pkg";
            if (h.y(r6, ".pkg", false, 2, null) == false) goto L9;
            r9 = new StringBuilder();
            goto L5
        L9:
            Log.e(RemoteGameDebugService.l(), "downloadUrl ext error " + r6);
            return r8;
        }

        private final void d() {
            if (RemoteGameDebugService.k() == true) goto L15;
            ConcurrentLinkedQueue r0 = RemoteGameDebugService.e();
            Call r1 = null;
            if (r0 == null) goto L7;
            String r2 = (String) r0.poll();
        L8:
            if (r2 == null) goto L16;
            RemoteGameDebugService.p(true);
            Request r3 = new Request.Builder().url("http://" + RemoteGameDebugService.g() + ":3001/consoleLog").method("POST", new FormBody.Builder().add("log", r2).build()).build();
            OkHttpClient r4 = RemoteGameDebugService.d();
            if (r4 == null) goto L12;
            r1 = r4.newCall(r3);
        L12:
            if (r1 == null) goto L17;
            r1.enqueue(new C1005a());
            return;
        L17:
            return;
        L16:
            return;
        L7:
            r2 = null;
            goto L8
        }

        public final boolean b(@Nullable String r3) {
            boolean r4 = f(r3);
            StringBuilder r0 = new StringBuilder();
            r0.append("checkMD5");
            if (r4 == true) goto L5;
            String r1 = "1";
        L6:
            r0.append(r1);
            Log.i("RemoteGameDebugger", r0.toString());
            return !r4;
        L5:
            r1 = "0";
            goto L6
        }

        @Nullable
        public final String e(@Nullable String r2, @Nullable String r3) {
            if (r2 != null) goto L6;
            return null;
        L6:
            if (f(r3) == true) goto L8;
            return r2;
        L8:
            return c(r2, r3);
        }

        public final boolean f(@Nullable String r2) {
            if (r2 != null) goto L4;
        L6:
            return false;
        L4:
            if (Intrinsics.c(r2, RemoteGameDebugService.f()) == false) goto L6;
            return true;
        }

        public final void g(@NotNull String r4) {
            Intrinsics.g(r4, "log");
            if (RemoteGameDebugService.d() == null) goto L21;
            String r0 = RemoteGameDebugService.g();
            boolean r1 = false;
            if (r0 != null) goto L7;
        L10:
            boolean r2 = true;
        L11:
            if (r2 == false) goto L13;
            return;
        L13:
            if (r4.length() <= 0) goto L15;
            r1 = true;
        L15:
            if (r1 == false) goto L23;
            String r5 = new SimpleDateFormat("HH:mm:ss.SSS").format(new Date()) + ' ' + r4;
            ConcurrentLinkedQueue r3 = RemoteGameDebugService.e();
            if (r3 == null) goto L19;
            r3.add(r5);
        L19:
            d();
            return;
        L23:
            return;
        L7:
            if (r0.length() == 0) goto L10;
            r2 = false;
            goto L11
        }
    }

    @Metadata
    static final class b implements Runnable {
        final /* synthetic */ RemoteGameDebugService a;

        @Metadata
        static final class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (RemoteGameDebugService.f() == null) goto L16;
                com.yy.hago.gamesdk.remotedebug.b r0 = RemoteGameDebugService.j(this.a.a);
                if (r0 == null) goto L16;
                String r1 = RemoteGameDebugService.f();
                if (r1 != null) goto L9;
                Intrinsics.r();
            L9:
                String r2 = RemoteGameDebugService.h();
                if (r2 != null) goto L12;
                Intrinsics.r();
            L12:
                String r3 = RemoteGameDebugService.g();
                if (r3 != null) goto L15;
                Intrinsics.r();
            L15:
                r0.bb(r1, r2, r3, 2);
            L16:
                RemoteGameDebugService.a(this.a.a);
            }
        }

        b(RemoteGameDebugService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (RemoteGameDebugService.f() == null) goto L5;
            RemoteGameDebugService.n("127.0.0.1");
            com.yy.hago.gamesdk.remotedebug.b r0 = RemoteGameDebugService.j(this.a);
            if (r0 != null) goto L19;
        L16:
            RemoteGameDebugService.a(this.a);
            return;
        L19:
            String r1 = RemoteGameDebugService.f();
            if (r1 != null) goto L22;
            Intrinsics.r();
        L22:
            String r3 = RemoteGameDebugService.h();
            if (r3 != null) goto L25;
            Intrinsics.r();
        L25:
            String r4 = RemoteGameDebugService.g();
            if (r4 != null) goto L28;
            Intrinsics.r();
        L28:
            r0.bb(r1, r3, r4, 1);
            goto L16
        L5:
            if ((!Intrinsics.c("127.0.0.1", RemoteGameDebugService.g())) == false) goto L16;
            if ((!Intrinsics.c("localhost", RemoteGameDebugService.g())) == false) goto L16;
            if ((!Intrinsics.c("", RemoteGameDebugService.g())) == false) goto L16;
            if (RemoteGameDebugService.g() == null) goto L16;
            RemoteGameDebugService r2 = this.a;
            String r5 = RemoteGameDebugService.g();
            if (r5 != null) goto L15;
            Intrinsics.r();
        L15:
            RemoteGameDebugService.c(r2, r5, new a(this));
        }
    }

    @Metadata
    public static final class c implements Callback {
        final /* synthetic */ RemoteGameDebugService a;
        final /* synthetic */ Runnable b;

        @Metadata
        static final class a implements Runnable {
            final /* synthetic */ c a;
            final /* synthetic */ String b;

            a(c r1, String r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject r0 = new JSONObject(this.b);     // Catch: Exception -> L5
                RemoteGameDebugService.o(r0.getString("md5"));     // Catch: Exception -> L5
                RemoteGameDebugService.m(r0.getString("gameId"));     // Catch: Exception -> L5
            L3:
                this.a.b.run();
            }
        }

        c(RemoteGameDebugService r1, Runnable r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // okhttp3.Callback
        public void onFailure(@NotNull Call r2, @NotNull IOException r3) {
            Intrinsics.g(r2, "call");
            Intrinsics.g(r3, "e");
            RemoteGameDebugService.o(null);
            RemoteGameDebugService.m(null);
            this.b.run();
        }

        @Override // okhttp3.Callback
        public void onResponse(@NotNull Call r2, @NotNull Response r3) throws IOException {
            Intrinsics.g(r2, "call");
            Intrinsics.g(r3, "response");
            ResponseBody r4 = r3.body();
            if (r4 != null) goto L5;
            Intrinsics.r();
        L5:
            String r5 = r4.string();
            RemoteGameDebugService.i(this.a).post(new a(this, r5));
        }
    }

    static {
        k = new a(null);
        d = RemoteGameDebugService.class.getSimpleName();
    }

    public RemoteGameDebugService(@NotNull com.yy.hago.gamesdk.remotedebug.b r2) {
        Intrinsics.g(r2, "callback");
        this.a = new Handler();
        this.b = new RemoteGameDebugService$checkTask$1(this);
        this.c = r2;
    }

    public static final /* synthetic */ void a(RemoteGameDebugService r0) {
        r0.q();
    }

    public static final /* synthetic */ void b(RemoteGameDebugService r0) {
        r0.s();
    }

    public static final /* synthetic */ void c(RemoteGameDebugService r0, @NotNull String r1, @NotNull Runnable r2) {
        r0.u(r1, r2);
    }

    @Nullable
    public static final /* synthetic */ OkHttpClient d() {
        return e;
    }

    @Nullable
    public static final /* synthetic */ ConcurrentLinkedQueue e() {
        return g;
    }

    @Nullable
    public static final /* synthetic */ String f() {
        return j;
    }

    @Nullable
    public static final /* synthetic */ String g() {
        return h;
    }

    @Nullable
    public static final /* synthetic */ String h() {
        return i;
    }

    @NotNull
    public static final /* synthetic */ Handler i(RemoteGameDebugService r0) {
        return r0.a;
    }

    @Nullable
    public static final /* synthetic */ com.yy.hago.gamesdk.remotedebug.b j(RemoteGameDebugService r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean k() {
        return f;
    }

    public static final /* synthetic */ String l() {
        return d;
    }

    public static final /* synthetic */ void m(@Nullable String r0) {
        j = r0;
    }

    public static final /* synthetic */ void n(@Nullable String r0) {
        h = r0;
    }

    public static final /* synthetic */ void o(@Nullable String r0) {
        i = r0;
    }

    public static final /* synthetic */ void p(boolean r0) {
        f = r0;
    }

    private final void q() {
        Handler r0 = this.a;
        Function0<Unit> r1 = this.b;
        Object r2 = r1;
        if (r1 == null) goto L5;
        r2 = new com.yy.hago.gamesdk.remotedebug.c(r1);
    L5:
        r0.removeCallbacks((Runnable) r2);
        Handler r3 = this.a;
        Function0<Unit> r4 = this.b;
        Object r5 = r4;
        if (r4 == null) goto L8;
        r5 = new com.yy.hago.gamesdk.remotedebug.c(r4);
    L8:
        r3.postDelayed((Runnable) r5, 1000);
    }

    private final void s() {
        j = null;
        u("127.0.0.1", new b(this));
    }

    private final void t() {
        if (e != null) goto L6;
        g = new ConcurrentLinkedQueue();
        e = new OkHttpClient.Builder().connectionPool(new ConnectionPool(1, 15000, TimeUnit.MILLISECONDS)).build();
        Thread.setDefaultUncaughtExceptionHandler(new d());
        q();
        return;
    }

    private final void u(String r3, Runnable r4) {
        Request.Builder r0 = new Request.Builder();
        Request r5 = r0.url(("http://" + r3 + ":3001/") + "packageInfo").build();
        OkHttpClient r1 = e;
        if (r1 == null) goto L8;
        Call r6 = r1.newCall(r5);
        if (r6 == null) goto L9;
        r6.enqueue(new c(this, r4));
        return;
    L9:
        return;
    }

    public final void r() {
        e = null;
        h = null;
        g = null;
        Handler r1 = this.a;
        Function0<Unit> r2 = this.b;
        Object r3 = r2;
        if (r2 == null) goto L5;
        r3 = new com.yy.hago.gamesdk.remotedebug.c(r2);
    L5:
        r1.removeCallbacks((Runnable) r3);
        this.c = null;
    }

    public final void v(@NotNull String r2) {
        Intrinsics.g(r2, "host");
        h = r2;
        t();
    }
}
