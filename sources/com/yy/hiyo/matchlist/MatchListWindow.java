package com.yy.hiyo.matchlist;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.config.j3;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.matchlist.filter.SexType;
import com.yy.hiyo.matchlistbase.card.MatchAuthTime;
import com.yy.hiyo.matchlistbase.card.MatchModuleCard;
import com.yy.hiyo.matchlistbase.matchsuccess.MatchSuccessItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MatchListWindow extends DefaultWindow {

    @NotNull
    public static final a t = null;

    @NotNull
    private final com.yy.hiyo.matchlist.h a;
    private final int b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @NotNull
    private final com.yy.hiyo.matchlistbase.b d;

    @Nullable
    private com.yy.hiyo.matchlist.f f;
    private long g;
    private long h;

    @Nullable
    private PopupWindow i;

    @NotNull
    private final Runnable j;
    private boolean k;
    private boolean l;

    @Nullable
    private z m;

    @NotNull
    private final SVGADynamicEntity n;

    @NotNull
    private List<Bitmap> o;

    @NotNull
    private final com.yy.hiyo.matchlist.databinding.c p;

    @NotNull
    private final b q;

    @NotNull
    private Runnable r;

    @NotNull
    private Runnable s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.matchlist.g {
        final /* synthetic */ MatchListWindow a;

        b(MatchListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.matchlist.g
        public void a(long r4) {
            com.yy.base.logger.m.l("MatchListWindow", "matchType:" + this.a.getMatchType() + " filterCallback onClick type:" + r4, new Object[0]);
            if (this.a.getMatchType() != 1) goto L7;
            MatchListWindow.Uc(this.a, r4);
            String r0 = "key_soul_match_sex_info";
        L5:
            d1.x(r0, r4);
        L13:
            if (r4 != 0) goto L15;
            String r5 = "2";
        L16:
            com.yy.hiyo.matchlist.report.a.a.c(String.valueOf(this.a.getMatchType()), r5);
            return;
        L15:
            r5 = String.valueOf(r4);
            goto L16
        L7:
            if (this.a.getMatchType() != 2) goto L10;
            MatchListWindow.Uc(this.a, r4);
            r0 = "key_nearby_match_sex_info";
            goto L5
        L10:
            if (this.a.getMatchType() != 3) goto L13;
            MatchListWindow.Uc(this.a, r4);
            r0 = "key_mask_match_sex_info";
            goto L5
        }
    }

    public static final class c implements com.yy.hiyo.matchlistbase.callback.b {
        final /* synthetic */ MatchListWindow a;

        c(MatchListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.matchlistbase.callback.b
        public void a(@Nullable com.yy.hiyo.matchlistbase.user.a r6) {
            if (r6 == null) goto L5;
            MatchListWindow r0 = this.a;
            com.yy.base.logger.m.l("MatchListWindow", "matchByMask match " + r6.c(), new Object[0]);
            r0.getController().tO(r6.c(), 5, r6.d());
            r0.getController().onBack();
            return;
        }

        @Override // com.yy.hiyo.matchlistbase.callback.b
        public void b(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("MatchListWindow", "matchByMask error msg:" + r3 + " code:" + r4, new Object[0]);
        }
    }

    public static final class d implements com.yy.hiyo.matchlistbase.callback.c {
        final /* synthetic */ MatchListWindow a;

        d(MatchListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.matchlistbase.callback.c
        public void a(@Nullable com.yy.hiyo.matchlistbase.user.a r6) {
            if (r6 == null) goto L5;
            MatchListWindow r0 = this.a;
            com.yy.base.logger.m.l("MatchListWindow", "matchByNearBy match " + r6.c(), new Object[0]);
            r0.getController().tO(r6.c(), 2, r6.d());
            r0.getController().onBack();
            return;
        }

        @Override // com.yy.hiyo.matchlistbase.callback.c
        public void b(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("MatchListWindow", "matchByNearBy error msg:" + r3 + " code:" + r4, new Object[0]);
        }
    }

    public static final class e implements com.yy.hiyo.matchlistbase.callback.d {
        final /* synthetic */ MatchListWindow a;

        e(MatchListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.matchlistbase.callback.d
        public void a(@Nullable com.yy.hiyo.matchlistbase.user.a r6) {
            if (r6 == null) goto L5;
            MatchListWindow r0 = this.a;
            com.yy.base.logger.m.l("MatchListWindow", "matchBySoul match " + r6.c(), new Object[0]);
            r0.getController().tO(r6.c(), 3, r6.d());
            r0.getController().onBack();
            return;
        }

        @Override // com.yy.hiyo.matchlistbase.callback.d
        public void b(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("MatchListWindow", "matchBySoul error msg:" + r3 + " code:" + r4, new Object[0]);
        }
    }

    public static final class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ MatchListWindow a;
        final /* synthetic */ com.yy.hiyo.dyres.inner.d b;

        f(MatchListWindow r1, com.yy.hiyo.dyres.inner.d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            if (MatchListWindow.Sc(this.a) == true) goto L7;
            com.yy.base.logger.m.l("MatchListWindow", "loadSvgaAvatar windowShow:false", new Object[0]);
            return;
        L7:
            if (MatchListWindow.Mc(this.a) == false) goto L11;
            com.yy.base.logger.m.l("MatchListWindow", "loadSvgaAvatar hasLoadSvgaAvatar true", new Object[0]);
            return;
        L11:
            if (MatchListWindow.Jc(this.a).n.m() == true) goto L14;
            MatchListWindow.Jc(this.a).n.A();
        L14:
            if (this.b.equals(com.yy.hiyo.matchlist.a.a) == true) goto L20;
            MatchListWindow.Jc(this.a).n.G(0, false);
            if (r4 == null) goto L22;
            MatchListWindow r0 = this.a;
            if (MatchListWindow.Tc(r0, r4) == true) goto L23;
            MatchListWindow.Yc(r0, r4);
            return;
        L23:
            return;
        L22:
            return;
        L20:
            MatchListWindow.Vc(this.a, true);
        }
    }

    public static final class g implements com.yy.base.imageloader.g.d {
        final /* synthetic */ MatchListWindow a;
        final /* synthetic */ z b;

        g(MatchListWindow r1, z r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r6) {
            if (MatchListWindow.Sc(this.a) == true) goto L6;
            com.yy.base.logger.m.l("MatchListWindow", "onResourceReady windowShow:false", new Object[0]);
            return;
        L6:
            if (r6 == null) goto L15;
            MatchListWindow r0 = this.a;
            z r3 = this.b;
            if (MatchListWindow.Sc(r0) == true) goto L11;
            com.yy.base.logger.m.l("MatchListWindow", "onResourceReady bitmap run windowShow:false", new Object[0]);
            return;
        L11:
            MatchListWindow.Ic(r0).add(r6);
            if (MatchListWindow.Fc(r0) == false) goto L16;
            MatchListWindow.Jc(r0).n.x(r3, MatchListWindow.Kc(r0));
            MatchListWindow.Jc(r0).n.A();
            return;
        L16:
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class h implements com.yy.framework.core.ui.l.e {
        final /* synthetic */ MatchListWindow a;

        h(MatchListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r8, boolean r9) {
            long r10 = SystemClock.elapsedRealtime() - MatchListWindow.Oc(this.a);
            j3.a r0 = j3.b;
            if (r10 <= r0.b()) goto L5;
            com.yy.base.taskexecutor.u.X(MatchListWindow.Nc(this.a), 500);
        L6:
            MatchListWindow.ad(this.a);
            return;
        L5:
            com.yy.base.taskexecutor.u.X(MatchListWindow.Nc(this.a), (r0.b() + 500) - r10);
            goto L6
        }

        @Override // com.yy.framework.core.ui.l.e
        public void Yd(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r1) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void t3(@Nullable com.yy.framework.core.ui.l r1) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public /* synthetic */ void w5() {
            com.yy.framework.core.ui.m.a(this);
        }
    }

    static {
        t = new a(null);
    }

    public MatchListWindow(@NotNull final Context r5, @NotNull com.yy.hiyo.matchlist.h r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "controller");
        super(r5, r6, "MatchListWindow");
        this.a = r6;
        this.b = r7;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        this.d = (com.yy.hiyo.matchlistbase.b) ServiceManagerProxy.getService(com.yy.hiyo.matchlistbase.b.class);
        this.g = SexType.BOTH.getValue();
        this.j = new p(this);
        this.n = new SVGADynamicEntity();
        this.o = new ArrayList();
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.matchlist.databinding.c r10 = com.yy.hiyo.matchlist.databinding.c.c(r2, r8, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…stWindowBinding::inflate)");
        this.p = r10;
        this.q = new b(this);
        this.h = SystemClock.elapsedRealtime();
        initView();
        gd();
        this.r = new q(this);
        this.s = new s(this, r5);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r11 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = com.yy.hiyo.matchlist.databinding.c.c(r11, r8, true);
        goto L7
    }

    public static /* synthetic */ void Ac(MatchListWindow r0, View r1) {
        qd(r0, r1);
    }

    public static /* synthetic */ void Bc(MatchListWindow r0) {
        cd(r0);
    }

    private final void Bd(z r2, String r3, String r4) {
        com.yy.base.imageloader.g.H(getContext(), r3, new g(this, r2));
    }

    public static /* synthetic */ void Cc(MatchListWindow r0) {
        Fd(r0);
    }

    private final void Cd() {
        zd();
        yd();
        com.yy.base.logger.m.l("MatchListWindow", "matchType:" + this.b + " showFilterPanel", new Object[0]);
        if (this.f != null) goto L5;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        this.f = new com.yy.hiyo.matchlist.f(r1, this.q, this.b);
    L5:
        com.yy.hiyo.matchlist.f r0 = this.f;
        if (r0 == null) goto L8;
        r0.f0(this, this.g);
    L8:
        com.yy.hiyo.matchlist.f r2 = this.f;
        if (r2 == null) goto L11;
        r2.setListener(new h(this));
    L11:
        com.yy.hiyo.matchlist.report.a.a.b(String.valueOf(this.b));
    }

    private final void Dd() {
        if (this.k == true) goto L5;
        return;
    L5:
        int r0 = this.b;
        int r1 = 3;
        if (r0 != 3) goto L9;
        return;
    L9:
        if (r0 != 1) goto L11;
        int r2 = d1.l("key_soul_match_window_show_count", 0);
    L12:
        int r3 = r2 + 1;
        if (r3 <= 2) goto L15;
    L18:
        if (r3 >= 2) goto L21;
        return;
    L21:
        if (this.b != 1) goto L23;
        boolean r4 = d1.g("key_soul_match_tip_show", false);
    L24:
        if (r4 == false) goto L26;
        return;
    L26:
        if (this.i != null) goto L28;
        View r5 = LayoutInflater.from(getContext()).inflate(R.layout.layout_pop_sex_select_tips, null, false);
        Intrinsics.checkNotNullExpressionValue(r5, "from(context).inflate(\n …, false\n                )");
        PopupWindow r6 = new PopupWindow(r5, -2, -2);
        this.i = r6;
        Intrinsics.e(r6);
        r6.setClippingEnabled(false);
        PopupWindow r7 = this.i;
        Intrinsics.e(r7);
        r7.setOutsideTouchable(true);
        PopupWindow r8 = this.i;
        Intrinsics.e(r8);
        r8.setTouchable(true);
        PopupWindow r9 = this.i;
        Intrinsics.e(r9);
        r9.setFocusable(true);
        PopupWindow r10 = this.i;
        Intrinsics.e(r10);
        r10.setBackgroundDrawable(new ColorDrawable(0));
        PopupWindow r11 = this.i;
        Intrinsics.e(r11);
        r11.setOnDismissListener(new w(this));
    L28:
        int r12 = CommonExtensionsKt.d(15).intValue();
        int r13 = StatusBarManager.INSTANCE.getStatusBarHeight(getContext()) + w0.d(63.0f);
        if (e0.i() == true) goto L32;
        r1 = 5;
    L32:
        int r14 = r1 | 48;
        PopupWindow r15 = this.i;
        if (r15 == null) goto L36;
        r15.showAtLocation(this.p.i, r14, r12, r13);
    L36:
        if (this.b != 1) goto L38;
        d1.u("key_soul_match_tip_show", true);
    L39:
        com.yy.base.taskexecutor.u.Z(this.j);
        com.yy.base.taskexecutor.u.X(this.j, 2000);
        return;
    L38:
        d1.u("key_nearby_match_tip_show", true);
        goto L39
    L23:
        r4 = d1.g("key_nearby_match_tip_show", false);
        goto L24
    L15:
        if (this.b != 1) goto L17;
        d1.w("key_soul_match_window_show_count", r3);
        goto L18
    L17:
        d1.w("key_nearby_match_window_show_count", r3);
        goto L18
    L11:
        r2 = d1.l("key_nearby_match_window_show_count", 0);
        goto L12
    }

    public static /* synthetic */ void Ec(MatchListWindow r0, Context r1) {
        dd(r0, r1);
    }

    public static final /* synthetic */ boolean Fc(MatchListWindow r0) {
        return r0.bd();
    }

    private static final void Fd(MatchListWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.base.taskexecutor.u.Z(r1.j);
    }

    private final void Gd() {
        com.yy.base.logger.m.l("MatchListWindow", "matchType:" + this.b + " startEndMatch", new Object[0]);
        com.yy.base.taskexecutor.u.Z(this.s);
        com.yy.base.taskexecutor.u.X(this.s, j3.b.a());
    }

    public static final /* synthetic */ List Ic(MatchListWindow r0) {
        return r0.o;
    }

    public static final /* synthetic */ com.yy.hiyo.matchlist.databinding.c Jc(MatchListWindow r0) {
        return r0.p;
    }

    public static final /* synthetic */ SVGADynamicEntity Kc(MatchListWindow r0) {
        return r0.n;
    }

    private final void Ld(MatchAuthTime r7) {
        int r0 = this.b;
        if (r0 == 1) goto L9;
        if (r0 == 3) goto L9;
        this.p.o.setText(x0.k(R.string.speeding_nearby_match_window_tip_text));
        this.p.y.setVisibility(8);
        this.p.t.setVisibility(0);
        this.p.s.setText(String.valueOf(r7.getPackageTimes()));
        YYTextView r8 = this.p.s;
        String r1 = "binding.nearByPacksCount";
    L16:
        Intrinsics.checkNotNullExpressionValue(r8, r1);
        com.yy.weight.extensions.k.H(r8);
        return;
    L9:
        if (vd().getAuthTime().getNextPay() == 1) goto L15;
        this.p.v.setTextColor(com.yy.base.utils.i.e("#FFEF16"));
        this.p.w.setTextColor(com.yy.base.utils.i.e("#FFEF16"));
        this.p.f.setTextColor(com.yy.base.utils.i.e("#ffffff"));
        this.p.g.setTextColor(com.yy.base.utils.i.e("#ffffff"));
        if (this.b != 1) goto L13;
        YYTextView r2 = this.p.o;
        int r3 = R.string.speeding_soul_match_window_tip_text;
    L14:
        r2.setText(x0.k(r3));
        goto L15
    L13:
        r2 = this.p.o;
        r3 = R.string.speeding_mask_match_window_tip_text;
    L15:
        this.p.y.setVisibility(0);
        this.p.t.setVisibility(8);
        this.p.g.setText(String.valueOf(r7.getFreeTime()));
        this.p.w.setText(String.valueOf(r7.getPackageTimes()));
        YYTextView r9 = this.p.g;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.freeCount");
        com.yy.weight.extensions.k.H(r9);
        r8 = this.p.w;
        r1 = "binding.packsCount";
        goto L16
    }

    public static final /* synthetic */ boolean Mc(MatchListWindow r0) {
        return r0.l;
    }

    public static final /* synthetic */ Runnable Nc(MatchListWindow r0) {
        return r0.r;
    }

    public static final /* synthetic */ long Oc(MatchListWindow r2) {
        return r2.h;
    }

    public static final /* synthetic */ boolean Sc(MatchListWindow r0) {
        return r0.k;
    }

    public static final /* synthetic */ boolean Tc(MatchListWindow r0, z r1) {
        return r0.rd(r1);
    }

    public static final /* synthetic */ void Uc(MatchListWindow r0, long r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void Vc(MatchListWindow r0, boolean r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void Yc(MatchListWindow r0, z r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void ad(MatchListWindow r0) {
        r0.Gd();
    }

    private final boolean bd() {
        if (this.o.size() < 5) goto L6;
        this.n.n(this.o.get(0), "star1");
        this.n.n(this.o.get(1), "star2");
        this.n.n(this.o.get(2), "star3");
        this.n.n(this.o.get(3), "star4");
        this.n.n(this.o.get(4), "star5");
        return true;
    L6:
        return false;
    }

    private static final void cd(MatchListWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PopupWindow r2 = r1.i;
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    private static final void dd(MatchListWindow r3, Context r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$context");
        com.yy.base.logger.m.l("MatchListWindow", "matchType:" + r3.b + " endMatchRunnable", new Object[0]);
        ToastUtils.l(r4, R.string.match_fail_toast_tip);
        r3.a.onBack();
    }

    private final void gd() {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        if (r0.sex != 0) goto L5;
        long r1 = 1;
    L6:
        com.yy.base.logger.m.l("MatchListWindow", "initData matchDefaultSex:" + r1, new Object[0]);
        this.c.d(vd());
        int r2 = this.b;
        if (r2 != 1) goto L11;
        String r3 = "key_soul_match_sex_info";
    L9:
        this.g = d1.n(r3, r1);
    L16:
        id();
        return;
    L11:
        if (r2 != 2) goto L14;
        r3 = "key_nearby_match_sex_info";
        goto L9
    L14:
        if (r2 != 3) goto L16;
        r3 = "key_mask_match_sex_info";
        goto L9
    L5:
        r1 = 0;
        goto L6
    }

    private final void hd() {
        this.d.Vr(this.g, new c(this));
    }

    private final void id() {
        if (this.d.getData().getHistoryList().isEmpty() == false) goto L5;
        this.p.l.setVisibility(8);
        return;
    L5:
        this.p.l.setVisibility(0);
        MatchSuccessItem r0 = (MatchSuccessItem) r.h0(this.d.getData().getHistoryList());
        if (r0 == null) goto L14;
        com.yy.base.imageloader.g.C(this.p.k, r0.getMatchUser().a(), 14, 14);
        com.yy.base.imageloader.g.C(this.p.c, r0.getBeMatchUser().a(), 14, 14);
        this.p.m.setText(r0.getMatchUser().b());
        this.p.d.setText(r0.getBeMatchUser().b());
        YYTextView r1 = this.p.u;
        if (r0.getUsePay() == false) goto L10;
        int r2 = R.string.match_success_info_tip_pay;
    L11:
        r1.setText(x0.k(r2));
        return;
    L10:
        r2 = R.string.match_success_info_tip_no_pay;
        goto L11
    }

    private final void initView() {
        int r0 = this.b;
        if (r0 != 1) goto L7;
        this.p.b().setBackground(x0.e(R.drawable.bg_window_soul_match));
        this.p.p.setText(x0.k(R.string.title_soul_window_title));
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.matchlist.a.c;
        Intrinsics.checkNotNullExpressionValue(r1, "ani_soul_match");
        sd(r1);
        this.p.o.setText(x0.k(R.string.soul_match_window_tip_text));
        YYTextView r2 = this.p.o;
        String r3 = "#FFBAF5";
    L5:
        r2.setTextColor(com.yy.base.utils.i.e(r3));
        YYTextView r4 = this.p.o;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.matchTip");
        com.yy.weight.extensions.k.I(r4);
    L10:
        this.p.b.setOnClickListener(new u(this));
        this.p.i.setOnClickListener(new v(this));
        return;
    L7:
        if (r0 != 3) goto L9;
        this.p.b().setBackground(x0.e(R.drawable.bg_window_mask_match));
        this.p.p.setText(x0.k(R.string.title_mask_window_title));
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.matchlist.a.a;
        Intrinsics.checkNotNullExpressionValue(r5, "ani_mask_match");
        sd(r5);
        this.p.o.setText(x0.k(R.string.mask_match_window_tip_text));
        this.p.o.setTextColor(com.yy.base.utils.i.e("#ACC8FF"));
        YYTextView r6 = this.p.o;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.matchTip");
        com.yy.weight.extensions.k.I(r6);
        this.p.i.setVisibility(8);
        goto L10
    L9:
        this.p.b().setBackground(x0.e(R.drawable.bg_window_nearby_match));
        this.p.p.setText(x0.k(R.string.title_nearby_window_title));
        com.yy.hiyo.dyres.inner.d r7 = com.yy.hiyo.matchlist.a.b;
        Intrinsics.checkNotNullExpressionValue(r7, "ani_nearby_match");
        sd(r7);
        this.p.o.setText(x0.k(R.string.nearby_match_window_tip_text));
        r2 = this.p.o;
        r3 = "#98FFF1";
        goto L5
    }

    private final void kd() {
        this.d.fJ(this.g, new d(this));
    }

    private final void od() {
        this.d.KB(this.g, new e(this));
    }

    private static final void pd(MatchListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    private static final void qd(MatchListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Cd();
    }

    private final boolean rd(z r5) {
        com.yy.base.logger.m.l("MatchListWindow", "loadAvatar", new Object[0]);
        com.yy.base.event.kvo.list.a<com.yy.hiyo.matchlistbase.user.a> r1 = vd().getMatchList();
        if (r1.isEmpty() == false) goto L6;
        com.yy.base.logger.m.l("MatchListWindow", "loadAvatar avatar isEmpty", new Object[0]);
        return false;
    L6:
        this.l = true;
        if (r1.size() <= 0) goto L10;
        Bd(r5, r1.get(0).a(), "star1");
    L10:
        if (r1.size() <= 1) goto L13;
        Bd(r5, r1.get(1).a(), "star2");
    L13:
        if (r1.size() <= 2) goto L16;
        Bd(r5, r1.get(2).a(), "star3");
    L16:
        if (r1.size() <= 3) goto L19;
        Bd(r5, r1.get(3).a(), "star4");
    L19:
        if (r1.size() <= 4) goto L21;
        Bd(r5, r1.get(4).a(), "star5");
    L21:
        return true;
    }

    private final void sd(com.yy.hiyo.dyres.inner.d r4) {
        com.yy.base.logger.m.l("MatchListWindow", "loadSvgaAvatar", new Object[0]);
        DyResLoader.a.k(this.p.n, r4, new f(this, r4));
    }

    public static /* synthetic */ void uc(MatchListWindow r0) {
        wd(r0);
    }

    private final MatchModuleCard vd() {
        int r0 = this.b;
        if (r0 != 1) goto L7;
        return this.d.getData().getSoulMatchCard();
    L7:
        if (r0 != 3) goto L11;
        return this.d.getData().getMaskMatchCard();
    L11:
        return this.d.getData().getNearbyMatchCard();
    }

    public static /* synthetic */ void wc(MatchListWindow r0, View r1) {
        pd(r0, r1);
    }

    private static final void wd(MatchListWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("MatchListWindow", "matchType:" + r3.b + " real startMatch", new Object[0]);
        r3.p.i.setVisibility(8);
        r3.ed();
        int r0 = r3.b;
        if (r0 != 1) goto L6;
        r3.od();
        return;
    L6:
        if (r0 != 2) goto L9;
        r3.kd();
        return;
    L9:
        if (r0 != 3) goto L14;
        r3.hd();
        return;
    }

    public static /* synthetic */ void xc(MatchListWindow r0) {
        xd(r0);
    }

    private static final void xd(MatchListWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Dd();
    }

    public final void Kd() {
        com.yy.base.logger.m.l("MatchListWindow", "matchType:" + this.b + " startMatch", new Object[0]);
        Gd();
        com.yy.base.taskexecutor.u.Z(this.r);
        com.yy.base.taskexecutor.u.X(this.r, j3.b.b());
    }

    public final void Md() {
        this.k = false;
        yd();
        zd();
        com.yy.base.logger.m.l("MatchListWindow", "windowRelease:" + this.b, new Object[0]);
        this.c.a();
        ed();
        if (this.p.n.m() == false) goto L6;
        this.p.n.I();
        return;
    }

    public final void ed() {
        com.yy.base.taskexecutor.u.Z(this.j);
        PopupWindow r0 = this.i;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    @NotNull
    public final com.yy.hiyo.matchlist.h getController() {
        return this.a;
    }

    public final int getMatchType() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.k = true;
        com.yy.base.taskexecutor.u.X(new t(this), 500);
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k = false;
        com.yy.base.logger.m.l("MatchListWindow", "onDetachedFromWindow matchType:" + this.b, new Object[0]);
        this.c.a();
        ed();
        if (this.p.n.m() == false) goto L5;
        this.p.n.I();
    L5:
        com.yy.appbase.tmp.a.a.a(true);
    }

    @KvoMethodAnnotation(name = "kvo_match_card_module_auth_times", sourceClass = MatchModuleCard.class)
    public final void updateAuthTimes(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Ld(vd().getAuthTime());
    }

    @KvoMethodAnnotation(name = "kvo_match_card_module_match_list", sourceClass = MatchModuleCard.class)
    public final void updateAvatar(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (this.k == true) goto L7;
        com.yy.base.logger.m.l("MatchListWindow", "loadSvgaAvatar windowShow:false", new Object[0]);
        return;
    L7:
        if (this.l == false) goto L9;
        return;
    L9:
        z r4 = this.m;
        if (r4 == null) goto L13;
        rd(r4);
        return;
    }

    public final void yd() {
        com.yy.base.taskexecutor.u.Z(this.s);
    }

    public final void zd() {
        com.yy.base.taskexecutor.u.Z(this.r);
    }
}
