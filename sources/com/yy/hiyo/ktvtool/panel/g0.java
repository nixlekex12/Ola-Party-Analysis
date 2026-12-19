package com.yy.hiyo.ktvtool.panel;

import android.graphics.Point;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 {

    @NotNull
    private final com.yy.hiyo.channel.cbase.module.ktv.room.b a;

    @Nullable
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> b;
    private long c;

    @Nullable
    private Runnable d;

    @Nullable
    private Runnable e;

    @Nullable
    private Point f;

    public static final class a implements com.yy.appbase.permission.helper.a {
        a() {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            com.yy.base.featurelog.d.a("FTVoice", "enablePublishMic but permission denied!", new Object[0]);
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.channel.service.media.a.a.a()));
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.channel.service.media.a.a.a()));
        }
    }

    public g0(@NotNull com.yy.hiyo.channel.cbase.module.ktv.room.b r2, @Nullable com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r2, "ktvRoomServices");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void a(g0 r0) {
        m(r0);
    }

    public static /* synthetic */ void b(g0 r0, KTVRoomSongInfo r1) {
        p(r0, r1);
    }

    private final void c() {
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r0 = this.b;
        if (r0 == null) goto L6;
        com.yy.appbase.permission.helper.e.J(r0.getContext(), new a());
        return;
    }

    private final boolean f(long r2) {
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r0 = this.b;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.getChannel().T2().Fa(r2);
    }

    private final void i() {
        Runnable r0 = this.e;
        if (r0 == null) goto L6;
        com.yy.base.taskexecutor.u.Y(r0);
        this.e = null;
        return;
    }

    private final void j() {
        Runnable r0 = this.d;
        if (r0 == null) goto L6;
        com.yy.base.taskexecutor.u.Y(r0);
        this.d = null;
        return;
    }

    private static final void m(g0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d();
        r1.e = null;
    }

    private static final void p(g0 r1, KTVRoomSongInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$songInfo");
        r1.e(r2);
        r1.d = null;
    }

    public final void d() {
        k();
        if (this.a.hasWhiteRoomConfig() == true) goto L5;
        return;
    L5:
        if (this.c == 0) goto L17;
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r0 = this.b;
        if (r0 == null) goto L14;
        long r4 = com.yy.appbase.account.b.n();
        long r6 = this.c;
        if (r4 == r6) goto L11;
    L13:
        r0.getChannel().T2().g6().setOtherSeatListChanged(null);
        q(null);
        goto L14
    L11:
        if (f(r6) == true) goto L13;
        t0 r5 = r0.getChannel().D3();
        Intrinsics.checkNotNullExpressionValue(r5, "it.channel.mediaService");
        t0.a.a(r5, 2, null, 2, null);
    L14:
        com.yy.base.featurelog.d.b("FTKTVPanel", "checkCloseVirtualSeat:" + this.c, new Object[0]);
        this.c = 0;
        return;
    }

    public final void e(@NotNull KTVRoomSongInfo r9) {
        Intrinsics.checkNotNullParameter(r9, "songInfo");
        com.yy.base.featurelog.d.b("FTKTVPanel", "checkOpenVirtualSeat prepare:" + r9.getUid(), new Object[0]);
        k();
        if (this.a.hasWhiteRoomConfig() == true) goto L5;
        return;
    L5:
        if (this.c == r9.getUid()) goto L23;
        d();
        if (f(r9.getUid()) == true) goto L24;
        this.c = r9.getUid();
        StringBuilder r0 = new StringBuilder();
        r0.append("checkOpenVirtualSeat:");
        r0.append(this.c);
        r0.append(", ");
        if (this.b == null) goto L11;
        boolean r2 = true;
    L12:
        r0.append(r2);
        com.yy.base.featurelog.d.b("FTKTVPanel", r0.toString(), new Object[0]);
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r1 = this.b;
        if (r1 == null) goto L15;
        ArrayList r3 = new ArrayList();
        r3.add(Long.valueOf(r9.getUid()));
        r1.getChannel().T2().g6().setOtherSeatListChanged(r3);
    L15:
        Point r4 = this.f;
        if (r4 == null) goto L19;
        q(r4);
    L19:
        if (r9.isSinger() == false) goto L25;
        c();
        return;
    L25:
        return;
    L11:
        r2 = false;
        goto L12
    L24:
        return;
    }

    public final boolean g(long r4) {
        if (this.a.hasWhiteRoomConfig() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.c != r4) goto L7;
        return true;
    }

    public final void h() {
        k();
        d();
        this.f = null;
    }

    public final void k() {
        j();
        i();
    }

    public final void l() {
        i();
        Runnable r0 = new e0(this);
        this.e = r0;
        com.yy.base.taskexecutor.u.X(r0, 2000);
    }

    public final void n() {
        if (this.d == null) goto L8;
        com.yy.base.featurelog.d.b("FTKTVPanel", "startCheckOpenVirtualSeat", new Object[0]);
        Runnable r0 = this.d;
        if (r0 == null) goto L9;
        r0.run();
        return;
    L9:
        return;
    }

    public final void o(@NotNull final KTVRoomSongInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "songInfo");
        j();
        Runnable r0 = new f0(this, r4);
        this.d = r0;
        com.yy.base.taskexecutor.u.X(r0, 2000);
    }

    public final void q(@Nullable Point r6) {
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isDestroy() == true) goto L16;
        this.f = r6;
        long r1 = this.c;
        if (r1 > 0) goto L11;
        return;
    L11:
        if (f(r1) == true) goto L15;
        com.yy.base.featurelog.d.b("FTKTVPanel", "updateSingerPoint:" + r6, new Object[0]);
        ((IRevenueToolsModulePresenter) this.b.getPresenter(IRevenueToolsModulePresenter.class)).Qf(this.c, r6);
        return;
    L15:
        return;
    }
}
