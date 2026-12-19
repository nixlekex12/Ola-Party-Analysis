package com.yy.hiyo.channel.plugins.party3d;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.s1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.party3d.bottombar.Party3dBottomPresenter;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3dGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements t {

    @NotNull
    public static final a y = null;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;

    @Nullable
    private com.yy.hiyo.channel.guide.callback.c p;

    @NotNull
    private final com.yy.base.event.kvo.helper.a q;

    @Nullable
    private com.yy.weight.bubble.g r;

    @Nullable
    private View s;

    @NotNull
    private final j1 t;
    private boolean u;

    @NotNull
    private final Runnable v;

    @NotNull
    private final Runnable w;

    @NotNull
    private final Runnable x;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.plugins.party3d.threedguide.b {
        final /* synthetic */ Party3dGuidePresenter a;

        b(Party3dGuidePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.threedguide.b
        public void a() {
            com.yy.base.logger.m.l("Party3dGuidePresenter", "mDressMallGuideTask handleClick dismiss", new Object[0]);
            Party3dGuidePresenter.zf(this.a, false);
            Party3dGuidePresenter.Cf(this.a, false);
            ((Party3dBottomPresenter) this.a.getPresenter(Party3dBottomPresenter.class)).oj();
            com.yy.hiyo.channel.guide.callback.c r0 = Party3dGuidePresenter.tf(this.a);
            if (r0 == null) goto L5;
            r0.b();
        L5:
            Party3dGuidePresenter.yf(this.a, null);
        }
    }

    public static final class c implements com.yy.hiyo.channel.plugins.party3d.threedguide.d {
        final /* synthetic */ Party3dGuidePresenter a;

        c(Party3dGuidePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.threedguide.d
        public void close() {
            Party3dGuidePresenter.Af(this.a, false);
            Party3dGuidePresenter.Df(this.a, false);
            boolean r0 = this.a.getChannel().T2().W8();
            com.yy.base.logger.m.l("Party3dGuidePresenter", "mEnterRoomGuideTask dismiss isMeInSeat: " + r0, new Object[0]);
            Party3dGuidePresenter.rf(this.a);
            if (r0 == false) goto L7;
            boolean r1 = Party3dGuidePresenter.wf(this.a);
            com.yy.base.logger.m.l("Party3dGuidePresenter", "mEnterRoomGuideTask dismiss hasShowDressMallGuide: " + r1, new Object[0]);
            if (r1 == true) goto L12;
            Party3dGuidePresenter.Ff(this.a);
            Party3dGuidePresenter.Cf(this.a, true);
            Runnable r2 = Party3dGuidePresenter.uf(this.a);
        L10:
            u.X(r2, 1000);
            return;
        L12:
            return;
        L7:
            boolean r3 = d1.g("has_3d_mic_guide_show_" + com.yy.appbase.account.b.n(), false);
            com.yy.base.logger.m.l("Party3dGuidePresenter", "mEnterRoomGuideTask dismiss hasShowMic: " + r3, new Object[0]);
            if (r3 == true) goto L13;
            Party3dGuidePresenter.Ff(this.a);
            Party3dGuidePresenter.Ef(this.a, true);
            r2 = Party3dGuidePresenter.vf(this.a);
            goto L10
        }
    }

    public static final class d implements com.yy.hiyo.channel.plugins.party3d.threedguide.i {
        final /* synthetic */ Party3dGuidePresenter a;

        d(Party3dGuidePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.threedguide.i
        public void a() {
            com.yy.base.logger.m.l("Party3dGuidePresenter", "mMicGuideTask handleClick dismiss", new Object[0]);
            Party3dGuidePresenter.Ef(this.a, false);
            Party3dGuidePresenter.Bf(this.a, false);
            ((Party3dBottomPresenter) this.a.getPresenter(Party3dBottomPresenter.class)).Rg();
        }
    }

    public static final class e implements com.yy.hiyo.channel.guide.composequeue.b {
        final /* synthetic */ Party3dGuidePresenter a;

        e(Party3dGuidePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public long a() {
            return 2000;
        }

        @Override // com.yy.hiyo.channel.cbase.guide.queue.b
        public void b(@NotNull com.yy.hiyo.channel.cbase.guide.queue.a r3) {
            Intrinsics.checkNotNullParameter(r3, "task");
            if (Party3dGuidePresenter.wf(this.a) == false) goto L8;
            com.yy.hiyo.channel.guide.callback.c r4 = Party3dGuidePresenter.tf(this.a);
            if (r4 == null) goto L7;
            r4.b();
        L7:
            Party3dGuidePresenter.yf(this.a, null);
            return;
        L8:
            u.X(Party3dGuidePresenter.uf(this.a), 2000);
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public void c() {
            com.yy.weight.bubble.g r0 = Party3dGuidePresenter.sf(this.a);
            if (r0 == null) goto L6;
            r0.dismiss();
            return;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        @NotNull
        public String getId() {
            return com.yy.hiyo.channel.guide.manager.c.a.d();
        }
    }

    static {
        y = new a(null);
    }

    public Party3dGuidePresenter() {
        this.q = new com.yy.base.event.kvo.helper.a(this);
        this.t = new com.yy.hiyo.channel.plugins.party3d.d(this);
        this.v = new com.yy.hiyo.channel.plugins.party3d.e(this);
        this.w = new f(this);
        this.x = new g(this);
    }

    public static final /* synthetic */ void Af(Party3dGuidePresenter r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void Bf(Party3dGuidePresenter r0, boolean r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void Cf(Party3dGuidePresenter r0, boolean r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void Df(Party3dGuidePresenter r0, boolean r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void Ef(Party3dGuidePresenter r0, boolean r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void Ff(Party3dGuidePresenter r0) {
        r0.Sf();
    }

    private final void Gf() {
        com.yy.base.logger.m.l("Party3dGuidePresenter", "dismissEmpty mIsEmptyDialogShow: " + this.l, new Object[0]);
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("Party3dGuidePresenter", "dismissEmpty error: " + Log.getStackTraceString(e), new Object[0]);
    L17:
        this.l = false;
        return;
    L4:
        if (this.l == false) goto L17;
        com.yy.hiyo.channel.cbase.c r0 = bf();     // Catch: Exception -> L15
        ViewGroup r2 = null;
        if (r0 == null) goto L8;
        View r1 = r0.o();     // Catch: Exception -> L15
    L10:
        if ((r1 instanceof ViewGroup) == false) goto L12;
        r2 = (ViewGroup) r1;     // Catch: Exception -> L15
    L12:
        if (r2 == null) goto L17;
        r2.removeView(this.s);     // Catch: Exception -> L15
        goto L17
    L8:
        r1 = null;
        goto L10
    }

    private final boolean Hf() {
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).z1() == false) goto L6;
        return false;
    L6:
        return d1.g("has_3d_dress_mall_guide_show_" + com.yy.appbase.account.b.n(), false);
    }

    private final void Jf() {
        boolean r0 = getChannel().T2().W8();
        com.yy.base.logger.m.l("Party3dGuidePresenter", "handleLoadCompleted isMeInSeat: " + r0, new Object[0]);
        boolean r1 = d1.g("has_3d_enter_room_guide_show_" + com.yy.appbase.account.b.n(), false);
        com.yy.base.logger.m.l("Party3dGuidePresenter", "handleLoadCompleted hasShowEnterRoom: " + r1, new Object[0]);
        boolean r3 = Hf();
        com.yy.base.logger.m.l("Party3dGuidePresenter", "handleLoadCompleted hasShowDressMallGuide: " + r3, new Object[0]);
        if (r0 == false) goto L5;
        d1.u("has_3d_mic_guide_show_" + com.yy.appbase.account.b.n(), true);
    L5:
        if (r1 == true) goto L13;
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).fu() == true) goto L13;
        this.m = true;
        com.yy.base.thread.c.b(1, this.v);
        if (r0 == true) goto L22;
        if (r3 == true) goto L23;
    L18:
        getChannel().T2().o2(this.t);
        return;
    L23:
        return;
    L22:
        return;
    L13:
        if (r0 == true) goto L19;
        boolean r2 = d1.g("has_3d_mic_guide_show_" + com.yy.appbase.account.b.n(), false);
        com.yy.base.logger.m.l("Party3dGuidePresenter", "handleLoadCompleted hasShowMic: " + r2, new Object[0]);
        if (r2 == true) goto L17;
        Sf();
        this.n = true;
        u.X(this.x, 1000);
    L17:
        if (r3 == false) goto L18;
        return;
    L19:
        if (r3 == true) goto L26;
        Sf();
        this.o = true;
        u.X(this.w, 1000);
        return;
    }

    private static final void Kf(Party3dGuidePresenter r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r6.isDestroyed() == true) goto L26;
        com.yy.hiyo.channel.guide.callback.c r0 = r6.p;
        if (r0 != null) goto L7;
    L9:
        boolean r1 = false;
    L10:
        if (r1 == true) goto L26;
        com.yy.base.logger.m.l("Party3dGuidePresenter", "mDressMallGuideTask show", new Object[0]);
        r6.Gf();
        boolean r2 = r6.Hf();
        com.yy.base.logger.m.l("Party3dGuidePresenter", "mDressMallGuideTask hasShowDressMallGuide: " + r2, new Object[0]);
        if (r2 == false) goto L19;
        com.yy.hiyo.channel.guide.callback.c r3 = r6.p;
        if (r3 == null) goto L17;
        r3.b();
    L17:
        r6.p = null;
        return;
    L19:
        r6.k = true;
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).fu() == false) goto L22;
        r6.Pf();
        return;
    L22:
        com.yy.framework.core.ui.dialog.frame.h r4 = r6.h;
        if (r4 == null) goto L29;
        r4.y(new com.yy.hiyo.channel.plugins.party3d.threedguide.a(r6.e(), r6.cf(), new b(r6)));
        return;
    L29:
        return;
    L7:
        if (r0.a() != true) goto L9;
        r1 = true;
    L26:
        com.yy.base.logger.m.d("Party3dGuidePresenter", "mDressMallGuideTask destroyed", new Object[0]);
    }

    private static final void Lf(Party3dGuidePresenter r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.isDestroyed() == false) goto L6;
        com.yy.base.logger.m.d("Party3dGuidePresenter", "mEnterRoomGuideTask destroyed", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("Party3dGuidePresenter", "mEnterRoomGuideTask show", new Object[0]);
        r5.Sf();
        r5.i = true;
        com.yy.framework.core.ui.dialog.frame.h r0 = r5.h;
        if (r0 == null) goto L10;
        r0.y(new com.yy.hiyo.channel.plugins.party3d.threedguide.c(r5.e(), r5.cf(), new c(r5)));
        return;
    }

    private static final void Mf(Party3dGuidePresenter r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.isDestroyed() == false) goto L6;
        com.yy.base.logger.m.d("Party3dGuidePresenter", "mMicGuideTask destroyed", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("Party3dGuidePresenter", "mMicGuideTask show", new Object[0]);
        r5.Gf();
        boolean r0 = r5.getChannel().T2().W8();
        com.yy.base.logger.m.l("Party3dGuidePresenter", "mMicGuideTask isMeInSeat: " + r0, new Object[0]);
        if (r0 == false) goto L9;
        return;
    L9:
        boolean r1 = d1.g("has_3d_mic_guide_show_" + com.yy.appbase.account.b.n(), false);
        com.yy.base.logger.m.l("Party3dGuidePresenter", "mMicGuideTask hasShowMic: " + r1, new Object[0]);
        if (r1 == false) goto L12;
        return;
    L12:
        r5.j = true;
        com.yy.framework.core.ui.dialog.frame.h r2 = r5.h;
        if (r2 == null) goto L16;
        r2.y(new com.yy.hiyo.channel.plugins.party3d.threedguide.h(r5.e(), r5.cf(), new d(r5)));
        return;
    }

    private static final void Nf(Party3dGuidePresenter r6, List r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        boolean r8 = r6.getChannel().T2().W8();
        com.yy.base.logger.m.l("Party3dGuidePresenter", "mSeatUpdateListener isMeInSeat: " + r8, new Object[0]);
        if (r8 == false) goto L14;
        d1.u("has_3d_mic_guide_show_" + com.yy.appbase.account.b.n(), true);
        boolean r9 = r6.Hf();
        com.yy.base.logger.m.l("Party3dGuidePresenter", "ISeatUpdateListener hasShowDressMallGuide: " + r9, new Object[0]);
        com.yy.base.logger.m.l("Party3dGuidePresenter", "ISeatUpdateListener mIsEnterRoomDialogShow: " + r6.i + ", mIsMicGuideDialogShow: " + r6.j + ", mIsDressMallDialogShow: " + r6.k, new Object[0]);
        if (r9 == false) goto L7;
        return;
    L7:
        if (r6.i == false) goto L9;
        return;
    L9:
        if (r6.j == false) goto L11;
        return;
    L11:
        if (r6.k == true) goto L18;
        r6.Sf();
        r6.o = true;
        u.X(r6.w, 1000);
        return;
    L18:
        return;
    }

    private static final void Of(View r2) {
        com.yy.base.logger.m.l("Party3dGuidePresenter", "on empty click", new Object[0]);
    }

    private final void Pf() {
        View r0 = View.inflate(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.layout.layout_common_close_pop, null);
        YYTextView r1 = (YYTextView) r0.findViewById(R.id.tv_tips);
        RecycleImageView r2 = (RecycleImageView) r0.findViewById(R.id.iv_icon);
        BubbleLinearLayout r3 = (BubbleLinearLayout) r0.findViewById(R.id.bubbleContainer);
        r1.setText(x0.k(R.string.party3d_pretend_shop_guide_text));
        r3.setFillColor(x0.b(R.color.color_E6FFFFFF));
        r1.setTextColor(x0.b(R.color.black));
        r3.setCornerRadius(w0.d(5.0f));
        com.yy.weight.bubble.g r4 = new com.yy.weight.bubble.g(r0, r3);
        this.r = r4;
        r4.setFocusable(false);
        com.yy.weight.bubble.g r5 = this.r;
        if (r5 == null) goto L5;
        r5.m(true);
    L5:
        com.yy.weight.bubble.g r6 = this.r;
        if (r6 == null) goto L8;
        r6.k(5000);
    L8:
        com.yy.weight.bubble.g r7 = this.r;
        if (r7 == null) goto L11;
        r7.setOnDismissListener(new h(this));
    L11:
        r2.setOnClickListener(new i(this));
        View r8 = ((Party3dBottomPresenter) getPresenter(Party3dBottomPresenter.class)).kj();
        if (r8 == null) goto L18;
        d1.u("has_3d_dress_mall_guide_show_" + com.yy.appbase.account.b.n(), true);
        com.yy.weight.bubble.g r9 = this.r;
        if (r9 == null) goto L16;
        r9.r(r8, BubbleStyle.ArrowDirection.Down, 0);
    L16:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mall_tips_expose").p("room_id", e()).p("game_id", cf()));
        return;
    }

    private static final void Qf(Party3dGuidePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.k = false;
        r1.o = false;
        com.yy.hiyo.channel.guide.callback.c r0 = r1.p;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        r1.p = null;
    }

    private static final void Rf(Party3dGuidePresenter r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mall_tips_click").p("room_id", r2.e()).p("game_id", r2.cf()));
        com.yy.weight.bubble.g r4 = r2.r;
        if (r4 == null) goto L6;
        r4.dismiss();
        return;
    }

    private final void Sf() {
        com.yy.base.logger.m.l("Party3dGuidePresenter", "showEmpty mIsEmptyDialogShow: " + this.l, new Object[0]);
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).fu() == false) goto L20;
        return;
    L20:
    L17:
        e = move-exception;
        this.l = false;
        com.yy.base.logger.m.d("Party3dGuidePresenter", "showEmpty error: " + Log.getStackTraceString(e), new Object[0]);
        return;
    L6:
        if (this.l == true) goto L22;
        this.l = true;     // Catch: Exception -> L17
        com.yy.hiyo.channel.cbase.c r0 = bf();     // Catch: Exception -> L17
        ViewGroup r2 = null;
        if (r0 == null) goto L10;
        View r1 = r0.o();     // Catch: Exception -> L17
    L12:
        if ((r1 instanceof ViewGroup) == false) goto L14;
        r2 = (ViewGroup) r1;     // Catch: Exception -> L17
    L14:
        if (r2 == null) goto L23;
        r2.addView(this.s, new ViewGroup.LayoutParams(-1, -1));     // Catch: Exception -> L17
        return;
    L23:
        return;
    L10:
        r1 = null;
        goto L12
    }

    private final void Tf() {
        Gf();
        this.q.a();
        getChannel().T2().Q6(this.t);
    }

    public static /* synthetic */ void jf(Party3dGuidePresenter r0) {
        Mf(r0);
    }

    public static /* synthetic */ void kf(Party3dGuidePresenter r0, View r1) {
        Rf(r0, r1);
    }

    public static /* synthetic */ void lf(Party3dGuidePresenter r0, List r1) {
        Nf(r0, r1);
    }

    public static /* synthetic */ void mf(View r0) {
        Of(r0);
    }

    public static /* synthetic */ void nf(Party3dGuidePresenter r0) {
        Kf(r0);
    }

    public static /* synthetic */ void pf(Party3dGuidePresenter r0) {
        Qf(r0);
    }

    public static /* synthetic */ void qf(Party3dGuidePresenter r0) {
        Lf(r0);
    }

    public static final /* synthetic */ void rf(Party3dGuidePresenter r0) {
        r0.Gf();
    }

    public static final /* synthetic */ com.yy.weight.bubble.g sf(Party3dGuidePresenter r0) {
        return r0.r;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.guide.callback.c tf(Party3dGuidePresenter r0) {
        return r0.p;
    }

    public static final /* synthetic */ Runnable uf(Party3dGuidePresenter r0) {
        return r0.w;
    }

    public static final /* synthetic */ Runnable vf(Party3dGuidePresenter r0) {
        return r0.x;
    }

    public static final /* synthetic */ boolean wf(Party3dGuidePresenter r0) {
        return r0.Hf();
    }

    public static final /* synthetic */ void xf(Party3dGuidePresenter r0) {
        r0.Jf();
    }

    public static final /* synthetic */ void yf(Party3dGuidePresenter r0, com.yy.hiyo.channel.guide.callback.c r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void zf(Party3dGuidePresenter r0, boolean r1) {
        r0.k = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        com.yy.base.logger.m.l("Party3dGuidePresenter", "onPageAttach isReAttach: " + r4, new Object[0]);
        if (r4 == true) goto L5;
        this.p = ((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).e2(new e(this));
    L5:
        this.q.d(getChannel().M2().a());
    }

    public final boolean If() {
        if (this.l == false) goto L5;
    L18:
        return true;
    L5:
        if (this.j == true) goto L18;
        if (this.k == true) goto L18;
        if (this.i == true) goto L18;
        if (this.o == true) goto L18;
        if (this.n == true) goto L18;
        if (this.m == true) goto L18;
        return false;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        Object r6 = r5.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r6, "eventIntent.caseNewValue(false)");
        boolean r7 = ((Boolean) r6).booleanValue();
        com.yy.base.logger.m.l("Party3dGuidePresenter", "handleLoadCompleted : " + r7, new Object[0]);
        if (r7 == true) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("Party3dGuidePresenter", "handleLoadCompleted isAgreementShow: " + com.yy.hiyo.channel.module.main.enter.agreement.l.i, new Object[0]);
        if (com.yy.hiyo.channel.module.main.enter.agreement.l.i == false) goto L8;
        this.u = true;
        return;
    L8:
        s1 r8 = getChannel().M2();
        Intrinsics.checkNotNullExpressionValue(r8, "channel.virtualGameService");
        s1.a.a(r8, new AnonymousClass1(this), 0, 2, null);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.mo751if(r4);
        com.yy.base.logger.m.l("Party3dGuidePresenter", "onInit", new Object[0]);
        z.i().p(com.yy.appbase.notify.a.Z0, this);
        this.h = new com.yy.framework.core.ui.dialog.frame.h(r4.getContext());
        View r0 = new View(r4.getContext());
        r0.setOnClickListener(new com.yy.hiyo.channel.plugins.party3d.c());
        this.s = r0;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r3) {
        super.la(r3);
        com.yy.base.logger.m.l("Party3dGuidePresenter", "onPageDetach", new Object[0]);
        Tf();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.a != com.yy.appbase.notify.a.Z0) goto L18;
        com.yy.base.logger.m.l("Party3dGuidePresenter", "notify mIsWaitingAgreement: " + this.u, new Object[0]);
        com.yy.hiyo.channel.guide.callback.c r6 = this.p;
        boolean r1 = true;
        if (r6 != null) goto L8;
    L10:
        r1 = false;
    L11:
        if (r1 == false) goto L14;
        return;
    L14:
        if (this.u == false) goto L19;
        this.u = false;
        s1 r7 = getChannel().M2();
        Intrinsics.checkNotNullExpressionValue(r7, "channel.virtualGameService");
        s1.a.a(r7, new Party3dGuidePresenter$notify$1$1(this), 0, 2, null);
        return;
    L19:
        return;
    L8:
        if (r6.a() != true) goto L10;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("Party3dGuidePresenter", "onDestroy", new Object[0]);
        Tf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
