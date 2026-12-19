package com.hiyo.grace;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class DefaultNetLibDisasterMonitor implements q0 {

    @NotNull
    public static final a e = null;

    @NotNull
    private static final kotlinx.atomicfu.d f = null;
    private final int a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    private interface b {
        void a(@NotNull a0 r1, @NotNull c r2);

        void b(@NotNull a0 r1, @NotNull c r2);
    }

    @Metadata
    private static final class c implements Runnable {

        @NotNull
        private final a0 a;

        @NotNull
        private final String b;

        @NotNull
        private final String c;

        @Nullable
        private final Runnable d;

        @NotNull
        private final b f;

        @NotNull
        private final kotlinx.atomicfu.a g;

        public c(@NotNull a0 r2, @NotNull String r3, @NotNull String r4, @Nullable Runnable r5, @NotNull b r6) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r4, "netLib");
            Intrinsics.checkNotNullParameter(r6, "callback");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = kotlinx.atomicfu.b.a(false);
        }

        public final void a() {
            if (this.g.a(false, true) == false) goto L6;
            this.f.b(this.a, this);
            return;
        }

        @NotNull
        public final String b() {
            return this.c;
        }

        @NotNull
        public final String c() {
            return this.b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.g.a(false, true) == false) goto L8;
            this.f.a(this.a, this);
            Runnable r0 = this.d;
            if (r0 == null) goto L9;
            r0.run();
            return;
        L9:
            return;
        }
    }

    static {
        e = new a(null);
        f = kotlinx.atomicfu.b.e(0);
    }

    public DefaultNetLibDisasterMonitor(@NotNull a0 r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this.a = r4;
        this.b = kotlin.k.b(DefaultNetLibDisasterMonitor$mFailureMap$2.INSTANCE);
        this.c = kotlin.k.b(DefaultNetLibDisasterMonitor$mTaskMap$2.INSTANCE);
        this.d = kotlin.k.b(new DefaultNetLibDisasterMonitor$mCallback$2(this));
        com.hago.kmmbase.g r5 = r3.logger();
        if (r5 == null) goto L6;
        r5.d("DefaultNetLibDisaster", "new instance failure max: " + r4);
        return;
    }

    public static final /* synthetic */ void f(DefaultNetLibDisasterMonitor r0, a0 r1, c r2, boolean r3) {
        r0.j(r1, r2, r3);
    }

    private final DefaultNetLibDisasterMonitor$mCallback$2.a g() {
        return (DefaultNetLibDisasterMonitor$mCallback$2.a) this.d.getValue();
    }

    private final ConcurrentHashMap<String, kotlinx.atomicfu.c> h() {
        return (ConcurrentHashMap) this.b.getValue();
    }

    private final ConcurrentHashMap<String, c> i() {
        return (ConcurrentHashMap) this.c.getValue();
    }

    private final void j(a0 r6, c r7, boolean r8) {
        i().remove(r7.c());
        kotlinx.atomicfu.c r0 = h().get(r7.b());
        if (r0 != null) goto L5;
        r0 = kotlinx.atomicfu.b.c(0);
        h().put(r7.b(), r0);
    L5:
        int r2 = r0.e();
        if (r8 == false) goto L8;
        int r3 = 0;
    L10:
        if (r0.a(r2, r3) == false) goto L5;
        if (r8 == true) goto L17;
        com.hago.kmmbase.g r9 = r6.logger();
        if (r9 == null) goto L27;
        r9.e("DefaultNetLibDisaster", "net lib " + r7.b() + " no callback of " + r7.c() + ", cur failure: " + r0.e(), null);
        return;
    L27:
        return;
    L17:
        boolean r10 = r6.isDebuggable();
        com.hago.kmmbase.g r11 = r6.logger();
        if (r10 == false) goto L21;
        if (r11 == null) goto L29;
        r11.i("DefaultNetLibDisaster", "net lib " + r7.b() + " have callback of " + r7.c() + ", cur failure: " + r0.e());
        return;
    L29:
        return;
    L21:
        if (r11 == null) goto L31;
        r11.d("DefaultNetLibDisaster", "net lib " + r7.b() + " have callback of " + r7.c() + ", cur failure: " + r0.e());
        return;
    L31:
        return;
    L8:
        r3 = r2 + 1;
        goto L10
    }

    @Override // com.hiyo.grace.q0
    public boolean a(@NotNull a0 r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "netLib");
        kotlinx.atomicfu.c r4 = h().get(r3);
        if (r4 == null) goto L5;
        int r5 = r4.e();
    L7:
        if (r5 < this.a) goto L10;
        return true;
    L10:
        return false;
    L5:
        r5 = 0;
        goto L7
    }

    @Override // com.hiyo.grace.q0
    @NotNull
    public String b(@NotNull a0 r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        StringBuilder r5 = new StringBuilder();
        Object r6 = r4;
        if (r4 != null) goto L5;
        r6 = Long.valueOf(com.hago.kmmbase.c.a.a());
    L5:
        r5.append(r6);
        r5.append('_');
        r5.append(f.c());
        return r5.toString();
    }

    @Override // com.hiyo.grace.q0
    public void c(@NotNull a0 r2, @Nullable String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "netLib");
        if (r2.isDebuggable() == false) goto L7;
        com.hago.kmmbase.g r5 = r2.logger();
        if (r5 == null) goto L7;
        r5.d("DefaultNetLibDisaster", "finish monitor of " + r3);
    L7:
        if (r3 != null) goto L9;
        return;
    L9:
        c r6 = i().remove(r3);
        if (r6 == null) goto L13;
        r6.a();
        return;
    }

    @Override // com.hiyo.grace.q0
    public void d(@NotNull a0 r10, @Nullable String r11, @NotNull String r12, long r13, @Nullable Runnable r15) {
        Intrinsics.checkNotNullParameter(r10, "context");
        Intrinsics.checkNotNullParameter(r12, "netLib");
        if (r10.isDebuggable() == false) goto L7;
        com.hago.kmmbase.g r0 = r10.logger();
        if (r0 == null) goto L7;
        r0.d("DefaultNetLibDisaster", "begin monitor of " + r11 + ", timeout: " + r13);
    L7:
        if (r11 != null) goto L9;
        return;
    L9:
        c r1 = new c(r10, r11, r12, r15, g());
        i().put(r11, r1);
        if (r13 > 0) goto L12;
        r13 = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
    L12:
        c0 r14 = r10.queue();
        if (r14 == null) goto L16;
        r14.execute(r13 + ((long) 3000), r1);
        return;
    }

    @Override // com.hiyo.grace.q0
    public int e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof DefaultNetLibDisasterMonitor) == true) goto L9;
        return false;
    L9:
        if (this.a == ((DefaultNetLibDisasterMonitor) r4).a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a;
    }
}
