package com.yy.hiyo.channel.component.profile.entranceshow;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class x {

    @NotNull
    private final com.yy.hiyo.channel.component.profile.entranceshow.listener.a a;

    @NotNull
    private final String b;
    private int c;

    @NotNull
    private final long[] d;

    @NotNull
    private final a e;

    public static final class a implements Runnable {
        final /* synthetic */ x a;

        a(x r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.c().a(x.a(this.a));
            com.yy.base.taskexecutor.u.X(this, 5000);
        }
    }

    public x(@NotNull com.yy.hiyo.channel.component.profile.entranceshow.listener.a r4) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        this.a = r4;
        this.b = "EntranceShowTest";
        this.d = new long[]{com.yy.appbase.account.b.n(), 101276652, 101379065, 101293217, 101293222};
        this.e = new a(this);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.profile.entranceshow.data.a a(x r0) {
        return r0.b();
    }

    private final com.yy.hiyo.channel.component.profile.entranceshow.data.a b() {
        long r1 = this.d[(int) (Math.random() * ((double) this.d.length))];
        com.yy.hiyo.channel.component.profile.entranceshow.data.a r0 = new com.yy.hiyo.channel.component.profile.entranceshow.data.a();
        r0.a = r1;
        if (r1 != com.yy.appbase.account.b.n()) goto L5;
        int r2 = 13901;
    L6:
        r0.d = r2;
        StringBuilder r3 = new StringBuilder();
        r3.append(this.c);
        r3.append(':');
        r3.append(r0.a);
        r0.b = r3.toString();
        return r0;
    L5:
        r2 = 10002;
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.channel.component.profile.entranceshow.listener.a c() {
        return this.a;
    }

    public final void d() {
        com.yy.base.taskexecutor.u.Z(this.e);
    }

    public final void e() {
        com.yy.base.taskexecutor.u.X(this.e, 5000);
    }
}
