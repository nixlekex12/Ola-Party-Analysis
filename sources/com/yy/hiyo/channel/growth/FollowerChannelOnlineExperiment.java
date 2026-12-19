package com.yy.hiyo.channel.growth;

import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.f;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.m;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.service.home.PlayTabType;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.network.g;
import com.yy.framework.core.e;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.channel.module.recommend.base.bean.h;
import com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FollowerChannelOnlineExperiment extends AbsExperiment {

    @NotNull
    public static final a r = null;
    private static boolean s;

    @Nullable
    private h l;

    @Nullable
    private WeakReference<IFollowFloatView> m;

    @Nullable
    private Runnable n;

    @Nullable
    private Runnable o;

    @Nullable
    private WeakReference<m> p;
    private boolean q;

    @GrowthExperimentCreator
    public static final class FollowerChannelOnlineExperimentCreator extends com.yy.appbase.growth.d {
        public FollowerChannelOnlineExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new FollowerChannelOnlineExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animation.AnimationListener {
        final /* synthetic */ Function0<Unit> a;

        b(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r1) {
            this.a.invoke();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r1) {
        }
    }

    public static final class c implements Animation.AnimationListener {
        final /* synthetic */ Function0<Unit> a;

        c(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r1) {
            this.a.invoke();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r1) {
        }
    }

    public static final class d implements f<h> {
        final /* synthetic */ FollowerChannelOnlineExperiment a;

        d(FollowerChannelOnlineExperiment r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            FollowerChannelOnlineExperiment.Z(this.a, null);
        }

        public void b(@Nullable h r2) {
            FollowerChannelOnlineExperiment.Y(this.a, r2);
            WeakReference r0 = FollowerChannelOnlineExperiment.V(this.a);
            if (r0 == null) goto L8;
            m r1 = (m) r0.get();
            if (r1 == null) goto L9;
            r1.u(r2);
            return;
        L9:
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(h r1) {
            b(r1);
        }
    }

    static {
        r = new a(null);
        s = true;
    }

    public FollowerChannelOnlineExperiment() {
        m("FollowerChannelOnlineExperiment");
    }

    public static /* synthetic */ void S(FollowerChannelOnlineExperiment r0) {
        j0(r0);
    }

    public static /* synthetic */ void T(FollowerChannelOnlineExperiment r0) {
        h0(r0);
    }

    public static final /* synthetic */ WeakReference U(FollowerChannelOnlineExperiment r0) {
        return r0.m;
    }

    public static final /* synthetic */ WeakReference V(FollowerChannelOnlineExperiment r0) {
        return r0.p;
    }

    public static final /* synthetic */ void W(FollowerChannelOnlineExperiment r0, View r1, Function0 r2) {
        r0.e0(r1, r2);
    }

    public static final /* synthetic */ void X(FollowerChannelOnlineExperiment r0, View r1, Function0 r2) {
        r0.f0(r1, r2);
    }

    public static final /* synthetic */ void Y(FollowerChannelOnlineExperiment r0, h r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void Z(FollowerChannelOnlineExperiment r0, Runnable r1) {
        r0.n = r1;
    }

    private final void a0(Message r3) {
        Object r4 = r3.obj;
        if ((r4 instanceof IFollowFloatView) == false) goto L7;
        this.m = new WeakReference(r4);
        L();
    L5:
        b0(d0());
        return;
    L7:
        if ((r4 instanceof m) == false) goto L15;
        this.q = true;
        this.p = new WeakReference(r4);
        L();
        h r5 = this.l;
        if (r5 == null) goto L5;
        WeakReference<m> r0 = this.p;
        if (r0 == null) goto L5;
        m r1 = r0.get();
        if (r1 == null) goto L5;
        r1.u(r5);
        goto L5
    L15:
        com.yy.base.logger.m.w("FollowerChannelOnlineExperiment", "enter fail, FollowFloatView is null", new Object[0]);
    }

    private final void b0(boolean r1) {
        if (r1 == false) goto L4;
        g0();
        boolean r2 = true;
    L5:
        i0(r2);
        return;
    L4:
        r2 = false;
        goto L5
    }

    private final void c0(Message r2) {
        if (s == false) goto L5;
        return;
    L5:
        Object r3 = r2.obj;
        if ((r3 instanceof RecyclerView) == false) goto L9;
        ((RecyclerView) r3).addOnScrollListener(new FollowerChannelOnlineExperiment$handleScroll$1(this));
        return;
    }

    private final boolean d0() {
        boolean r0 = x();
        if (r0 == false) goto L5;
        return r0;
    L5:
        if (this.q == true) goto L7;
        return r0;
    L7:
        return z();
    }

    private final void e0(View r20, Function0<Unit> r21) {
        if (e0.i() == false) goto L5;
        TranslateAnimation r0 = new TranslateAnimation(1, 0.0f, 1, -0.8f, 1, 0.0f, 1, 0.0f);
    L6:
        r0.setDuration(500);
        r0.setFillAfter(true);
        r0.setAnimationListener(new b(r21));
        r20.startAnimation(r0);
        return;
    L5:
        r0 = new TranslateAnimation(1, 0.0f, 1, 0.8f, 1, 0.0f, 1, 0.0f);
        goto L6
    }

    private final void f0(View r20, Function0<Unit> r21) {
        if (e0.i() == false) goto L5;
        TranslateAnimation r0 = new TranslateAnimation(1, -0.8f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
    L6:
        r0.setDuration(500);
        r0.setFillAfter(true);
        r0.setAnimationListener(new c(r21));
        r20.startAnimation(r0);
        return;
    L5:
        r0 = new TranslateAnimation(1, 0.8f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        goto L6
    }

    private final void g0() {
        if (this.n == null) goto L5;
        return;
    L5:
        Runnable r0 = new com.yy.hiyo.channel.growth.b(this);
        this.n = r0;
        u.X(r0, e().a().i().a());
        ((com.yy.hiyo.channel.module.recommend.base.f) ServiceManagerProxy.c().U(com.yy.hiyo.channel.module.recommend.base.f.class)).wa().b(new d(this), false);
    }

    private static final void h0(FollowerChannelOnlineExperiment r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n = null;
    }

    private final void i0(boolean r3) {
        if (r3 == true) goto L4;
        Runnable r4 = this.o;
        if (r4 == null) goto L12;
        u.Y(r4);
        this.o = null;
        return;
    L12:
        return;
    L4:
        if (this.o != null) goto L10;
        Runnable r5 = new com.yy.hiyo.channel.growth.a(this);
        this.o = r5;
        u.X(r5, e().a().i().b());
        return;
    }

    private static final void j0(FollowerChannelOnlineExperiment r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.g0();
        Runnable r0 = r3.o;
        if (r0 == null) goto L6;
        u.X(r0, r3.e().a().i().b());
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        int r0 = r3.what;
        if (r0 != com.yy.hiyo.channel.module.recommend.base.b.e) goto L6;
        a0(r3);
        return;
    L6:
        if (r0 != com.yy.hiyo.channel.module.recommend.base.b.f) goto L15;
        Object r4 = r3.obj;
        if ((r4 instanceof Boolean) == true) goto L10;
        return;
    L10:
        if (((Boolean) r4).booleanValue() == true) goto L20;
        Runnable r5 = this.n;
        if (r5 == null) goto L21;
        u.Y(r5);
        u.X(r5, e().a().i().a());
        return;
    L21:
        return;
    L20:
        return;
    L15:
        if (r0 != com.yy.hiyo.channel.module.recommend.base.b.g) goto L23;
        c0(r3);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.NOTIFICATION);
        int r5 = r4.a;
        if (r5 != e.p) goto L8;
        if (g.N(q()) == false) goto L12;
        boolean r6 = d0();
    L10:
        b0(r6);
        return;
    L12:
        return;
    L8:
        if (r5 != e.r) goto L13;
        r6 = false;
        com.yy.base.logger.m.l("FollowerChannelOnlineExperiment", "receive logout notify", new Object[0]);
        goto L10
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void H(@Nullable String r1, @Nullable String r2, @Nullable PlayTabType r3, @Nullable PlayTabType r4) {
        super.H(r1, r2, r3, r4);
        b0(d0());
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
        this.m = null;
        Runnable r1 = this.o;
        if (r1 == null) goto L5;
        u.Y(r1);
        this.o = null;
    L5:
        Runnable r2 = this.n;
        if (r2 == null) goto L8;
        u.Y(r2);
        this.n = null;
    L8:
        Q();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void J(@Nullable String r1, @Nullable String r2, @Nullable PageType r3, @Nullable PageType r4) {
        super.J(r1, r2, r3, r4);
        b0(d0());
    }
}
