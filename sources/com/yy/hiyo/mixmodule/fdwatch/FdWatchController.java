package com.yy.hiyo.mixmodule.fdwatch;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.live.party.R;
import com.yy.base.fdutils.j;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class FdWatchController extends k {

    @NotNull
    private final String a;
    private boolean b;
    private int c;

    @NotNull
    private volatile String d;

    @NotNull
    private final com.yy.hiyo.game.service.protocol.a f;

    @NotNull
    private Runnable g;

    @Nullable
    private FDView h;

    public static final class FDView extends YYFrameLayout {

        @Nullable
        private YYTextView a;

        public FDView(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            initView();
        }

        public FDView(@NotNull Context r2, @NotNull AttributeSet r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "attrs");
            super(r2, r3);
            initView();
        }

        public FDView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "attrs");
            super(r2, r3, r4);
            initView();
        }

        @Nullable
        public final YYTextView getMTvNumbwer() {
            return this.a;
        }

        @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
        public /* bridge */ /* synthetic */ String getWindowName() {
            return com.yy.base.memoryrecycle.views.e.b(this);
        }

        public final void initView() {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_fd_watch, this, true);
            this.a = (YYTextView) findViewById(R.id.tv_fd_count);
        }

        public final void setMTvNumbwer(@Nullable YYTextView r1) {
            this.a = r1;
        }

        public final void setNumber(int r4) {
            YYTextView r0 = this.a;
            if (r0 == null) goto L7;
            r0.setText("fd count :" + r4);
            return;
        }
    }

    public static final class a implements Runnable {
        final /* synthetic */ FdWatchController a;

        a(FdWatchController r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(HashMap r0) {
            g(r0);
        }

        public static /* synthetic */ void b(FdWatchController r0, a r1, Integer r2) {
            d(r0, r1, r2);
        }

        public static /* synthetic */ void c(FdWatchController r0, Integer r1) {
            f(r0, r1);
        }

        private static final void d(FdWatchController r3, a r4, Integer r5) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            Intrinsics.checkNotNullParameter(r4, "this$1");
            m.l("fdsWatch", "fd number=%s", new Object[]{r5});
            Intrinsics.checkNotNullExpressionValue(r5, "it");
            FdWatchController.yO(r3, r5.intValue());
            if (r5.intValue() <= FdWatchController.wO(r3)) goto L9;
            r4.e();
            if (com.yy.appbase.extensions.a.b() == true) goto L8;
            return;
        L8:
            throw new RuntimeException("fd over flowed!");
        L9:
            r3.HO();
        }

        private final void e() {
            final FdWatchController r0 = this.a;
            j.i(new g(r0));
        }

        private static final void f(FdWatchController r2, Integer r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            m.d("fdsWatch", "fd file count = %s", new Object[]{r3});
            j.g(new h());     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            m.e(FdWatchController.xO(r2), e);
        }

        private static final void g(HashMap r4) {
            Iterator r5 = r4.entrySet().iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            Map.Entry r0 = (Map.Entry) r5.next();
            m.d("fdsWatch", "fdname = %s , fdcount = %d", new Object[]{r0.getKey(), r0.getValue()});
            goto L4
        }

        @Override // java.lang.Runnable
        public void run() {
            final FdWatchController r0 = this.a;
            j.i(new f(r0, this));
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ FdWatchController a;

        b(FdWatchController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(@Nullable com.yy.hiyo.game.service.bean.j r1, int r2) {
            super.onGameExited(r1, r2);
            this.a.zO("退出游戏");
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPreloadGame(@Nullable com.yy.hiyo.game.service.bean.j r4) {
            super.onPreloadGame(r4);
            if (r4 == null) goto L9;
            GameInfo r5 = r4.getGameInfo();
            if (r5 == null) goto L9;
            String r6 = r5.gid;
            if (r6 == null) goto L9;
            this.a.BO(r6 + "进入游戏");
        L9:
            this.a.zO("进入游戏");
        }
    }

    public FdWatchController(@Nullable com.yy.framework.core.m r2) {
        super(r2);
        this.a = "FdWatch";
        this.c = 1000;
        this.d = "";
        boolean r3 = d1.g("fd_watch", false);
        if (com.yy.appbase.extensions.a.b() == false) goto L7;
        if (r3 == false) goto L7;
        this.b = true;
    L7:
        if (com.yy.appbase.extensions.a.b() == false) goto L9;
        this.c = 600;
    L9:
        z.i().p(com.yy.framework.core.e.l, this);
        this.f = new b(this);
        this.g = new a(this);
    }

    private static final void AO(FdWatchController r1, String r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$logTag");
        m.l(r1.a, r2 + ",当前句柄数" + r3, new Object[0]);
    }

    private static final void CO(FdWatchController r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        String r0 = j.s();
        Intrinsics.checkNotNullExpressionValue(r0, "readLimitsFile()");
        r2.d = r0;
    }

    private final void GO() {
        if (this.h != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.h = new FDView(r1);
    L5:
        FDView r0 = this.h;
        if (r0 == null) goto L8;
        FO(r0);
    L8:
        this.mWindowMgr.a(this.h);
    }

    private final void IO(final int r2) {
        u.W(new e(this, r2));
    }

    private static final void JO(FdWatchController r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        FDView r3 = r1.h;
        if (r3 == null) goto L6;
        r3.setNumber(r2);
        return;
    }

    public static /* synthetic */ void tO(FdWatchController r0) {
        CO(r0);
    }

    public static /* synthetic */ void uO(FdWatchController r0, String r1, Integer r2) {
        AO(r0, r1, r2);
    }

    public static /* synthetic */ void vO(FdWatchController r0, int r1) {
        JO(r0, r1);
    }

    public static final /* synthetic */ int wO(FdWatchController r0) {
        return r0.c;
    }

    public static final /* synthetic */ String xO(FdWatchController r0) {
        return r0.a;
    }

    public static final /* synthetic */ void yO(FdWatchController r0, int r1) {
        r0.IO(r1);
    }

    public final void BO(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "logTag");
    L7:
        e = move-exception;
        m.e(this.a, e);
        return;
    L4:
        if (p1.G(this.d) == false) goto L12;
        m.l(this.a, r3 + "，当前系统limits:\n " + this.d, new Object[0]);     // Catch: Exception -> L7
        return;
    }

    public final void DO() {
        BO("进入语音房");
        zO("进入语音房");
    }

    public final void EO() {
        zO("退出语音房");
    }

    public final boolean FO(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (r3.getParent() != null) goto L5;
        return false;
    L5:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L10;
        ViewParent r0 = r3.getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r0).removeView(r3);
        return true;
    L10:
        return false;
    }

    public final void HO() {
        u.r(this.g, 2000);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        super.notify(r5);
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L13;
        u.q(new d(this));
        if (this.b == false) goto L12;
        GO();
        HO();
    L12:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.f);
        z.i().p(com.yy.appbase.notify.a.H, this);
        z.i().p(com.yy.appbase.notify.a.I, this);
        return;
    L13:
        if (r5 != null) goto L15;
    L17:
        boolean r3 = false;
    L18:
        if (r3 == false) goto L20;
        DO();
        return;
    L20:
        if (r5 != null) goto L22;
    L24:
        r0 = false;
    L25:
        if (r0 == false) goto L30;
        EO();
        return;
    L30:
        return;
    L22:
        if (r5.a != com.yy.appbase.notify.a.I) goto L24;
    L15:
        if (r5.a != com.yy.appbase.notify.a.H) goto L17;
        r3 = true;
        goto L18
    L5:
        if (r5.a != com.yy.framework.core.e.k) goto L7;
        r2 = true;
        goto L8
    }

    public final void zO(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "logTag");
        j.i(new c(this, r2));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.e(this.a, e);
    }
}
