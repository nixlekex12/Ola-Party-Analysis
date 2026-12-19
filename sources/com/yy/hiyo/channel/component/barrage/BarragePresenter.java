package com.yy.hiyo.channel.component.barrage;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.appbase.unifyconfig.config.ra;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.k;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import java.util.Comparator;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.nobleprize.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BarragePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements h {

    @NotNull
    public static final a q = null;
    private boolean h;

    @Nullable
    private YYFrameLayout i;

    @NotNull
    private final Comparator<com.yy.hiyo.channel.base.bean.barrage.a> j;
    private boolean k;

    @Nullable
    private f l;

    @NotNull
    private final j m;

    @NotNull
    private final PriorityBlockingQueue<com.yy.hiyo.channel.base.bean.barrage.a> n;

    @NotNull
    private final Runnable o;

    @NotNull
    private final b p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements k.a {
        final /* synthetic */ BarragePresenter a;

        b(BarragePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.k.a
        public void a(@Nullable com.yy.hiyo.channel.base.bean.barrage.a r2) {
            this.a.rf(r2);
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Long> {
        final /* synthetic */ BarragePresenter a;

        c(BarragePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Long r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Long r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            boolean r0 = false;
            if (r4 != null) goto L5;
        L7:
            boolean r1 = false;
        L8:
            if (r1 == false) goto L10;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.short_tips_barrage_error), 0);
            return;
        L10:
            if (r4 != null) goto L12;
        L14:
            if (r0 == false) goto L18;
            this.a.getChannel().u().e(null, true);
            return;
        L18:
            return;
        L12:
            if (((int) r4.longValue()) != ECode.CODE_SHOUT_NO_AUTH.getValue()) goto L14;
            r0 = true;
            goto L14
        L5:
            if (((int) r4.longValue()) != ECode.CODE_SHOUT_MSG_INVALID.getValue()) goto L7;
            r1 = true;
            goto L8
        }
    }

    static {
        q = new a(null);
    }

    public BarragePresenter() {
        this.j = new d();
        this.k = true;
        this.m = kotlin.k.b(new BarragePresenter$sceneOptLimiter$2(this));
        this.n = new PriorityBlockingQueue(15);
        this.o = new e(this);
        this.p = new b(this);
    }

    public static /* synthetic */ void jf(BarragePresenter r0) {
        wf(r0);
    }

    public static /* synthetic */ int kf(com.yy.hiyo.channel.base.bean.barrage.a r0, com.yy.hiyo.channel.base.bean.barrage.a r1) {
        return sf(r0, r1);
    }

    public static final /* synthetic */ Comparator lf(BarragePresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ PriorityBlockingQueue mf(BarragePresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ void nf(BarragePresenter r0) {
        r0.vf();
    }

    public static final /* synthetic */ void pf(BarragePresenter r0, com.yy.hiyo.channel.base.bean.barrage.a r1) {
        r0.xf(r1);
    }

    public static final /* synthetic */ void qf(BarragePresenter r0, boolean r1) {
        r0.k = r1;
    }

    private static final int sf(com.yy.hiyo.channel.base.bean.barrage.a r5, com.yy.hiyo.channel.base.bean.barrage.a r6) {
        Intrinsics.checkNotNullParameter(r5, "o1");
        Intrinsics.checkNotNullParameter(r6, "o2");
        if (r5.c() != com.yy.appbase.account.b.n()) goto L8;
        if (r6.c() == com.yy.appbase.account.b.n()) goto L8;
        return 1;
    L8:
        if (r5.c() == com.yy.appbase.account.b.n()) goto L13;
        if (r6.c() != com.yy.appbase.account.b.n()) goto L13;
        return -1;
    L13:
        return r5.a(r6);
    }

    private final ViewGroup tf() {
        if (this.i != null) goto L5;
        this.i = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -1);
        ef().getExtLayer().addView(this.i, 0, r0);
    L5:
        YYFrameLayout r1 = this.i;
        Intrinsics.e(r1);
        return r1;
    }

    private final com.yy.appbase.degrade.b<com.yy.hiyo.channel.base.bean.barrage.a> uf() {
        return (com.yy.appbase.degrade.b) this.m.getValue();
    }

    private final void vf() {
        if (this.h == false) goto L6;
        return;
    L6:
        if (this.k == true) goto L10;
        m.l("BarragePresenter", "next size: %d", new Object[]{Integer.valueOf(this.n.size())});
        return;
    L10:
        if (this.n.isEmpty() == true) goto L15;
        com.yy.hiyo.channel.base.bean.barrage.a r0 = this.n.poll();
        if (r0 == null) goto L16;
        zf(r0);
        return;
    L16:
        return;
    }

    private static final void wf(BarragePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h = false;
        r1.vf();
    }

    private final void xf(com.yy.hiyo.channel.base.bean.barrage.a r2) {
        if (this.k == true) goto L5;
    L9:
        this.n.offer(r2);
        vf();
        return;
    L5:
        if (this.n.isEmpty() == false) goto L9;
        if (this.h == true) goto L9;
        zf(r2);
    }

    private final void zf(com.yy.hiyo.channel.base.bean.barrage.a r4) {
        this.h = true;
        g r0 = g.a;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        com.yy.hiyo.channel.component.barrage.ui.a<com.yy.hiyo.channel.base.bean.barrage.a> r2 = r0.a(r1, r4, tf(), this);
        if (r2 == null) goto L6;
        r2.setData(r4);
        u.X(this.o, r2.r3());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L25;
        com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r4 instanceof q2) == false) goto L7;
        q2 r5 = (q2) r4;
    L9:
        if (r5 == null) goto L13;
        r2 r6 = r5.a();
        if (r6 == null) goto L13;
        int r7 = r6.R1;
    L14:
        if (r7 != 0) goto L17;
        m.l("BarragePresenter", "onPageAttach return state is 0", new Object[0]);
        return;
    L17:
        getChannel().u().a();
        getChannel().u().e(null, true);
        getChannel().u().b(this.p);
        if (ra.a("barrage") == true) goto L20;
    L23:
        tf();
        return;
    L20:
        if (this.l != null) goto L22;
        this.l = new f();
    L22:
        f r8 = this.l;
        Intrinsics.e(r8);
        r8.c(this.p);
    L13:
        r7 = 0;
        goto L14
    L7:
        r5 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.barrage.h
    public int getMarginTop() {
        if (getChannel().R2().yf().isVideoMode() == false) goto L6;
        return com.yy.appbase.f.k;
    L6:
        return (int) (((double) a1.f().m()) * 0.3d);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        uf().destroy();
        f r0 = this.l;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        getChannel().u().onDestroy();
        getChannel().u().c(this.p);
        u.Z(this.o);
        this.n.clear();
        YYFrameLayout r1 = this.i;
        if (r1 == null) goto L9;
        ef().getExtLayer().removeView(r1);
        this.i = null;
        return;
    }

    public final void rf(@Nullable com.yy.hiyo.channel.base.bean.barrage.a r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        m.l("BarragePresenter", "onBarrageReceived", new Object[0]);
        uf().a(r4, this.n.size());
    }

    @Override // com.yy.hiyo.channel.component.barrage.h
    @Nullable
    public k u() {
        return getChannel().u();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void yf(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        k r0 = getChannel().u();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.barrageService");
        t r1 = k.b.a(r0, null, false, 3, null);
        boolean r2 = true;
        if (r1 == null) goto L9;
        com.yy.hiyo.channel.base.bean.video.a r3 = (com.yy.hiyo.channel.base.bean.video.a) r1.f();
        if (r3 == null) goto L9;
        if (r3.a() != true) goto L9;
    L10:
        if (r2 == false) goto L12;
        getChannel().u().d(e(), r5, new c(this));
        return;
    L12:
        m.l("BarragePresenter", "sendMsg error has is false", new Object[0]);
        return;
    L9:
        r2 = false;
        goto L10
    }
}
