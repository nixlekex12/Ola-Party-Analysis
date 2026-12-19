package com.yy.hiyo.game.framework.download.version;

import com.yy.appbase.data.GamePlayRecordBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.env.l;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i {
    private volatile boolean a;
    private boolean b;

    @NotNull
    private final b c;

    @SourceDebugExtension
    public static final class a implements j.l<GamePlayRecordBean> {
        a() {
        }

        @Override // com.yy.appbase.data.j.l
        public void a(@Nullable ArrayList<GamePlayRecordBean> r5) {
            if (r5 == null) goto L7;
            Iterator<T> r6 = r5.iterator();
        L5:
            if (r6.hasNext() == false) goto L9;
            GamePlayRecordBean r0 = (GamePlayRecordBean) r6.next();
            GameVersion r1 = GameVersion.a;
            String r2 = r0.b();
            Intrinsics.checkNotNullExpressionValue(r2, "record.gid");
            r1.Y(r2, r0.d());
            goto L5
        L9:
            return;
        }
    }

    public static final class b extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(@Nullable com.yy.hiyo.game.service.bean.j r1, int r2) {
            super.onGameExited(r1, r2);
            this.a.b();
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(@Nullable com.yy.hiyo.game.service.bean.j r1, int r2, @Nullable DefaultWindow r3) {
            super.onLoadGameFinish(r1, r2, r3);
            if (r1 == null) goto L7;
            if (r2 != 0) goto L8;
            GameVersion r4 = GameVersion.a;
            String r5 = r1.getGameInfo().gid;
            Intrinsics.checkNotNullExpressionValue(r5, "it.gameInfo.gid");
            r4.X(r5);
            return;
        L8:
            return;
        }
    }

    public i() {
        this.a = true;
        b r0 = new b(this);
        this.c = r0;
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        e(false);
    L6:
        if (com.yy.base.g.o == false) goto L13;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L14;
        com.yy.hiyo.game.service.f r2 = (com.yy.hiyo.game.service.f) r1.U(com.yy.hiyo.game.service.f.class);
        if (r2 == null) goto L15;
        r2.registerGameLifecycle(r0);
        return;
    L15:
        return;
    L14:
        return;
    }

    public static /* synthetic */ void a(GameInfoSource r0, List r1) {
        g(r0, r1);
    }

    private final void f() {
        if (ServiceManagerProxy.e() == true) goto L5;
        return;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L12;
        this.a = false;
        r1.addGameInfoListener(new h(), true);
        return;
    L12:
        return;
    }

    private static final void g(GameInfoSource r2, List r3) {
        GameVersion r0 = GameVersion.a;
        Intrinsics.checkNotNullExpressionValue(r2, "type");
        Intrinsics.checkNotNullExpressionValue(r3, "list");
        r0.U(r2, r3);
    }

    private final boolean h() {
        if (p1.E(l.z()) == true) goto L6;
        return false;
    L6:
        if (ServiceManagerProxy.e() == true) goto L8;
        return false;
    L8:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.hiyo.game.service.f r1 = (com.yy.hiyo.game.service.f) r0.U(com.yy.hiyo.game.service.f.class);
    L12:
        if (r1 != null) goto L14;
        return true;
    L14:
        if (r1.HJ() == false) goto L16;
    L19:
        return false;
    L16:
        if (r1.isPlaying() == true) goto L19;
        if (r1.vq() == true) goto L19;
        return true;
    L11:
        r1 = null;
        goto L12
    }

    public final void b() {
        if (this.b == false) goto L5;
        return;
    L5:
        if (h() == false) goto L10;
        this.b = true;
        GameVersion.a.o();
        return;
    }

    public final void c() {
        if (ServiceManagerProxy.e() == true) goto L5;
        return;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        o r1 = (o) r0.U(o.class);
        if (r1 == null) goto L10;
        j r2 = r1.Pk(GamePlayRecordBean.class);
    L11:
        if (r2 == null) goto L14;
        r2.F(new a());
        return;
    L14:
        return;
    L10:
        r2 = null;
        goto L11
    }

    public final void d() {
        if (com.yy.appbase.account.b.n() <= 0) goto L5;
        e(false);
    L5:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.hiyo.game.service.f r1 = (com.yy.hiyo.game.service.f) r0.U(com.yy.hiyo.game.service.f.class);
        if (r1 == null) goto L12;
        r1.registerGameLifecycle(this.c);
        return;
    L12:
        return;
    }

    public final void e(boolean r2) {
        GameVersion.a.L(r2);
        f();
    }
}
