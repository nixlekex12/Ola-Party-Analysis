package com.yy.hago.gamesdk.remotedebug;

import android.os.Handler;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.hago.gamesdk.interfaces.e;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.ConnectionPool;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class a {
    private JSONArray a;
    private OkHttpClient b;
    private String c;
    private Handler d;
    private Runnable e;

    /* JADX INFO: renamed from: com.yy.hago.gamesdk.remotedebug.a$a, reason: collision with other inner class name */
    @Metadata
    static final class RunnableC1006a implements Runnable {
        final /* synthetic */ a a;
        final /* synthetic */ String b;

        RunnableC1006a(a r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.a(this.a).put(this.b);
        }
    }

    @Metadata
    public static final class b implements Callback {
        b() {
        }

        @Override // okhttp3.Callback
        public void onFailure(@NotNull Call r2, @NotNull IOException r3) {
            Intrinsics.g(r2, "call");
            Intrinsics.g(r3, "e");
        }

        @Override // okhttp3.Callback
        public void onResponse(@NotNull Call r2, @NotNull Response r3) throws IOException {
            Intrinsics.g(r2, "call");
            Intrinsics.g(r3, "response");
            ResponseBody r4 = r3.body();
            if (r4 != null) goto L5;
            Intrinsics.r();
        L5:
            r4.close();
        }
    }

    @Metadata
    static final class c implements Runnable {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.b(this.a);
        }
    }

    public a() {
        this.a = new JSONArray();
        this.c = "";
        this.d = new Handler();
        this.e = new c(this);
    }

    @NotNull
    public static final /* synthetic */ JSONArray a(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ void b(a r0) {
        r0.f();
    }

    private final void d() {
        if (this.b != null) goto L6;
        this.b = new OkHttpClient.Builder().connectionPool(new ConnectionPool(1, 15000, TimeUnit.MILLISECONDS)).build();
        return;
    }

    private final void f() {
        e r0 = com.yy.hago.gamesdk.a.d();
        if (r0 == null) goto L5;
        r0.v("fileSequence", "fileLoadSequence:" + this.a);
    L5:
        FormBody r1 = new FormBody.Builder().add("files", this.a.toString()).build();
        e r2 = com.yy.hago.gamesdk.a.d();
        if (r2 == null) goto L8;
        r2.v("fileSequence", "remoteHost:" + this.c);
    L8:
        Request r3 = new Request.Builder().url(this.c + "/fileLoadSequence").method("POST", r1).build();
        OkHttpClient r4 = this.b;
        if (r4 != null) goto L11;
        Intrinsics.r();
    L11:
        r4.newCall(r3).enqueue(new b());
    }

    public final void c(@NotNull String r4) {
        Intrinsics.g(r4, "gameResourceHost");
        d();
        this.c = r4;
        this.a = new JSONArray();
        this.d.removeCallbacks(this.e);
        this.d.postDelayed(this.e, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }

    public final void e(@NotNull String r3) {
        Intrinsics.g(r3, "relativePath");
        this.d.post(new RunnableC1006a(this, r3));
    }
}
