package com.hiyo.networkokhttp;

import com.hiyo.grace.Grace;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class o implements Runnable {

    @NotNull
    public static final a d = null;

    @NotNull
    private final String a;

    @NotNull
    private final c b;

    @NotNull
    private final com.hiyo.netlibbase.g c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements com.hiyo.netlibbase.g {
        final /* synthetic */ o a;
        final /* synthetic */ com.hiyo.netlibbase.g b;

        b(o r1, com.hiyo.netlibbase.g r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.netlibbase.g
        public void a(@NotNull Throwable r4) {
            Intrinsics.checkNotNullParameter(r4, "t");
            Grace r0 = o.a(this.a).e();
            if (r0.P() == false) goto L7;
            com.hago.kmmbase.g r1 = r0.r();
            if (r1 == null) goto L7;
            r1.e("OkHttpPreConnectRun", "callConnectFailed() called with: callback = [" + this.b + "], url = [" + o.b(this.a) + ']', r4);
        L7:
            com.hiyo.netlibbase.g r2 = this.b;
            if (r2 == null) goto L11;
            r2.a(r4);
            return;
        }

        @Override // com.hiyo.netlibbase.g
        public void b(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
            Grace r0 = o.a(this.a).e();
            if (r0.P() == false) goto L7;
            com.hago.kmmbase.g r1 = r0.r();
            if (r1 == null) goto L7;
            r1.d("OkHttpPreConnectRun", "callConnectCompleted() called with: callback = [" + this.b + "], url = [" + r4 + ']');
        L7:
            com.hiyo.netlibbase.g r2 = this.b;
            if (r2 == null) goto L11;
            r2.b(r4);
            return;
        }
    }

    static {
        d = new a(null);
    }

    public o(@NotNull c r2, @NotNull String r3, @Nullable com.hiyo.netlibbase.g r4) {
        Intrinsics.checkNotNullParameter(r2, "network");
        Intrinsics.checkNotNullParameter(r3, "mUrl");
        this.a = r3;
        this.b = r2;
        this.c = new b(this, r4);
    }

    public static final /* synthetic */ c a(o r0) {
        return r0.b;
    }

    public static final /* synthetic */ String b(o r0) {
        return r0.a;
    }

    private final void c() {
        Response r0 = this.b.d().newCall(new Request.Builder().url(this.a).method("HEAD", null).build()).execute();     // Catch: Throwable -> L9
        if (this.b.e().P() == false) goto L7;
        com.hago.kmmbase.g r1 = this.b.e().r();     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.d("OkHttpPreConnectRun", "pre connect run response: " + r0.code() + ", message: " + r0.message());     // Catch: Throwable -> L9
    L7:
        this.c.b(this.a);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        this.c.a(th);
    }

    @Override // java.lang.Runnable
    public void run() {
        String r0 = Thread.currentThread().getName();
        Thread.currentThread().setName(com.yy.base.taskexecutor.hook.f.f("pre-connect-" + this.a, "\u200bcom.hiyo.networkokhttp.PreConnectRunnable"));
        c();
        Thread.currentThread().setName(com.yy.base.taskexecutor.hook.f.f(r0, "\u200bcom.hiyo.networkokhttp.PreConnectRunnable"));
    }
}
