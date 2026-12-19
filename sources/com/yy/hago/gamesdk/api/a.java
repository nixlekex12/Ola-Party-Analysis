package com.yy.hago.gamesdk.api;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hago.gamesdk.interfaces.d;
import com.yy.hago.gamesdk.interfaces.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class a {

    @Nullable
    private com.yy.hago.gamesdk.api.c a;

    @NotNull
    private final Api b;

    @NotNull
    private final com.yy.hago.gamesdk.api.b c;

    @NotNull
    private final String d;

    @NotNull
    private Object e;
    private final Runnable f;

    @NotNull
    private final d g;

    /* JADX INFO: renamed from: com.yy.hago.gamesdk.api.a$a, reason: collision with other inner class name */
    @Metadata
    static final class RunnableC1003a implements Runnable {
        final /* synthetic */ a a;

        RunnableC1003a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.c(this.a);
        }
    }

    @Metadata
    public static final class b implements com.yy.hago.gamesdk.callback.c<JSONObject> {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hago.gamesdk.callback.c
        public /* bridge */ /* synthetic */ void a(JSONObject r1) {
            c(r1);
        }

        @Override // com.yy.hago.gamesdk.callback.c
        public void b(@NotNull String r3, @NotNull Exception r4) {
            Intrinsics.g(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.g(r4, "exception");
            a.a(this.a, r3 + ' ' + r4);
        }

        public void c(@NotNull JSONObject r5) {
            Intrinsics.g(r5, "result");
            com.yy.hago.gamesdk.interfaces.b r0 = this.a.e().h();
            if (r0 == null) goto L5;
            r0.b(a.b(this.a));
        L5:
            com.yy.hago.gamesdk.interfaces.b r1 = this.a.e().h();
            if (r1 == null) goto L8;
            r1.c(600000, a.b(this.a));
        L8:
            this.a.f().b(r5);
            e r6 = this.a.e().e();
            if (r6 == null) goto L12;
            r6.d(this.a.h(), "requestBatchCode success");
            return;
        }
    }

    @Metadata
    public static final class c implements com.yy.hago.gamesdk.callback.c<JSONObject> {
        final /* synthetic */ a a;
        final /* synthetic */ Ref$ObjectRef b;
        final /* synthetic */ String c;

        c(a r1, Ref$ObjectRef r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hago.gamesdk.callback.c
        public /* bridge */ /* synthetic */ void a(JSONObject r1) {
            c(r1);
        }

        @Override // com.yy.hago.gamesdk.callback.c
        public void b(@NotNull String r10, @NotNull Exception r11) {
            Intrinsics.g(r10, CrashHianalyticsData.MESSAGE);
            Intrinsics.g(r11, "exception");
            this.a.l(new com.yy.hago.gamesdk.api.c(null, null, null, null, 15, null));
            com.yy.hago.gamesdk.interfaces.a r0 = (com.yy.hago.gamesdk.interfaces.a) this.b.element;
            if (r0 == null) goto L5;
            r0.onError(-1, r10);
        L5:
            e r1 = this.a.e().e();
            if (r1 == null) goto L8;
            r1.e(this.a.h(), "hagoToken2code error " + r10 + ' ' + r11);
        L8:
            Object r12 = this.a.g();
            monitor-enter(r12);
            com.yy.hago.gamesdk.a.a().g().notifyAll();     // Catch: Throwable -> L13
            Unit r13 = Unit.a;     // Catch: Throwable -> L13
            monitor-exit(r12);
            return;
        L13:
            th = move-exception;
            throw th;
        }

        public void c(@NotNull JSONObject r6) {
            Intrinsics.g(r6, "result");
            e r0 = this.a.e().e();
            if (r0 == null) goto L5;
            r0.i(this.a.h(), "hagoToken2code success " + r6);
        L5:
            com.yy.hago.gamesdk.api.c r1 = this.a.f().g(r6);
            Object r2 = this.a.g();
            monitor-enter(r2);
            if (r1 == null) goto L15;
            this.a.l(r1);     // Catch: Throwable -> L21
            com.yy.hago.gamesdk.interfaces.a r3 = (com.yy.hago.gamesdk.interfaces.a) this.b.element;     // Catch: Throwable -> L21
            if (r3 == null) goto L14;
            com.yy.hago.gamesdk.api.c r4 = this.a.i();     // Catch: Throwable -> L21
            if (r4 != null) goto L13;
            Intrinsics.r();     // Catch: Throwable -> L21
        L13:
            r3.onSuccess(r4);     // Catch: Throwable -> L21
        L14:
            com.yy.hago.gamesdk.api.b r5 = this.a.f();     // Catch: Throwable -> L21
            String r7 = this.c;     // Catch: Throwable -> L21
            String r8 = r6.toString();     // Catch: Throwable -> L21
            Intrinsics.d(r8, "result.toString()");     // Catch: Throwable -> L21
            r5.a(r7, r8, null);     // Catch: Throwable -> L21
        L18:
            com.yy.hago.gamesdk.a.a().g().notifyAll();     // Catch: Throwable -> L21
            Unit r9 = Unit.a;     // Catch: Throwable -> L21
            monitor-exit(r2);
            return;
        L15:
            com.yy.hago.gamesdk.interfaces.a r10 = (com.yy.hago.gamesdk.interfaces.a) this.b.element;     // Catch: Throwable -> L21
            if (r10 == null) goto L18;
            r10.onError(6, "process tokendata error " + r6.toString());     // Catch: Throwable -> L21
        L21:
            th = move-exception;
            throw th;
        }
    }

    public a(@NotNull d r4) {
        Intrinsics.g(r4, "bridge");
        this.g = r4;
        this.b = new Api(r4);
        this.c = new com.yy.hago.gamesdk.api.b(r4);
        this.d = "CodeModel";
        this.e = new Object();
        RunnableC1003a r0 = new RunnableC1003a(this);
        this.f = r0;
        com.yy.hago.gamesdk.interfaces.b r5 = r4.h();
        if (r5 == null) goto L6;
        r5.c(15000, r0);
        return;
    }

    public static final /* synthetic */ void a(a r0, @NotNull String r1) {
        r0.d(r1);
    }

    @NotNull
    public static final /* synthetic */ Runnable b(a r0) {
        return r0.f;
    }

    public static final /* synthetic */ void c(a r0) {
        r0.j();
    }

    private final void d(String r5) {
        e r0 = this.g.e();
        if (r0 == null) goto L5;
        r0.e(this.d, "batchError error " + r5);
    L5:
        com.yy.hago.gamesdk.interfaces.b r6 = this.g.h();
        if (r6 == null) goto L8;
        r6.b(this.f);
    L8:
        com.yy.hago.gamesdk.interfaces.b r7 = this.g.h();
        if (r7 == null) goto L12;
        r7.c(300000, this.f);
        return;
    }

    private final void j() {
        String r0 = this.g.getToken();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        d("token is null");
        return;
    L12:
        this.b.b("/jssdk/hagoToken2codeBatch?token=" + r0 + "&version=" + this.c.f(), new b(this), "hagoToken2codeBatch");
        return;
    L5:
        if (h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    @NotNull
    public final d e() {
        return this.g;
    }

    @NotNull
    public final com.yy.hago.gamesdk.api.b f() {
        return this.c;
    }

    @NotNull
    public final Object g() {
        return this.e;
    }

    @NotNull
    public final String h() {
        return this.d;
    }

    @Nullable
    public final com.yy.hago.gamesdk.api.c i() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(@NotNull String r7, @Nullable com.yy.hago.gamesdk.interfaces.a<com.yy.hago.gamesdk.api.c> r8) {
        Intrinsics.g(r7, "gameId");
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = r8;
        String r9 = this.g.getToken();
        if (r9 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L21;
        Object r10 = this.e;
        monitor-enter(r10);
        com.yy.hago.gamesdk.a.a().e.notifyAll();     // Catch: Throwable -> L18
        Unit r11 = Unit.a;     // Catch: Throwable -> L18
        monitor-exit(r10);
        com.yy.hago.gamesdk.interfaces.a r12 = (com.yy.hago.gamesdk.interfaces.a) r0.element;
        if (r12 == null) goto L50;
        r12.onError(11, "hagoToken is null !");
        return;
    L50:
        return;
    L18:
        th = move-exception;
        throw th;
    L21:
        Object r3 = this.e;
        monitor-enter(r3);
        com.yy.hago.gamesdk.api.c r4 = this.c.c(r7);     // Catch: Throwable -> L43
        this.a = r4;     // Catch: Throwable -> L43
        if (r4 == null) goto L39;
        if (r4 != null) goto L28;
        Intrinsics.r();     // Catch: Throwable -> L43
    L28:
        if ((true ^ Intrinsics.c(r4.b(), "no_code")) == false) goto L39;
        com.yy.hago.gamesdk.a.a().e.notifyAll();     // Catch: Throwable -> L43
        com.yy.hago.gamesdk.interfaces.a r1 = (com.yy.hago.gamesdk.interfaces.a) r0.element;     // Catch: Throwable -> L43
        if (r1 == null) goto L35;
        com.yy.hago.gamesdk.api.c r5 = this.a;     // Catch: Throwable -> L43
        if (r5 != null) goto L34;
        Intrinsics.r();     // Catch: Throwable -> L43
    L34:
        r1.onSuccess(r5);     // Catch: Throwable -> L43
    L35:
        e r6 = this.g.e();     // Catch: Throwable -> L43
        if (r6 == null) goto L38;
        r6.d(this.d, "use cache " + r7);     // Catch: Throwable -> L43
    L38:
        r0.element = null;     // Catch: Throwable -> L43
    L39:
        Unit r13 = Unit.a;     // Catch: Throwable -> L43
        monitor-exit(r3);
        this.b.b("/jssdk/hagoToken2code?token=" + r9 + "&gameid=" + r7, new c(this, r0, r7), "hagoToken2code/" + r7);
        return;
    L43:
        th = move-exception;
        throw th;
    L5:
        if (h.C(r9) == true) goto L8;
        r2 = false;
        goto L9
    }

    public final void l(@Nullable com.yy.hago.gamesdk.api.c r1) {
        this.a = r1;
    }
}
