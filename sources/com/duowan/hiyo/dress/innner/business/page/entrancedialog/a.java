package com.duowan.hiyo.dress.innner.business.page.entrancedialog;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.cbase.guide.queue.MutualTaskQueue;
import com.yy.hiyo.channel.cbase.guide.queue.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    @NotNull
    private final d a;

    @NotNull
    private final C0276a b;

    @NotNull
    private final com.yy.hiyo.channel.cbase.guide.queue.a c;

    /* JADX INFO: renamed from: com.duowan.hiyo.dress.innner.business.page.entrancedialog.a$a, reason: collision with other inner class name */
    public static final class C0276a implements com.yy.hiyo.channel.cbase.guide.queue.b {
        final /* synthetic */ a a;

        C0276a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.guide.queue.b
        public void b(@NotNull com.yy.hiyo.channel.cbase.guide.queue.a r2) {
            Intrinsics.checkNotNullParameter(r2, "task");
            if (this.a.c() == true) goto L6;
            this.a.b();
            return;
        }
    }

    public a(@NotNull MutualTaskQueue r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "taskQueue");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        this.a = r3;
        C0276a r0 = new C0276a(this);
        this.b = r0;
        this.c = r2.c(r3, r0);
    }

    public final void a() {
        this.c.cancel();
    }

    public final void b() {
        this.c.t();
    }

    public abstract boolean c();

    public abstract void d();
}
