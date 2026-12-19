package com.yy.hiyo.bbs.bussiness.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.voice.base.mediav1.bean.From;
import com.yy.mediaservice.o0;
import com.yy.mediaservice.w0;
import com.yy.weight.BiasPlayerContainer;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class LiveRoomStreamCardView extends YYConstraintLayout {
    static final /* synthetic */ kotlin.reflect.l<Object>[] u = null;

    @NotNull
    private final com.yy.appbase.util.w d;
    private boolean f;

    @NotNull
    private final RecycleImageView g;

    @NotNull
    private final RecycleImageView h;

    @NotNull
    private final View i;

    @NotNull
    private final SVGAImageView j;

    @NotNull
    private final View k;

    @NotNull
    private final BiasPlayerContainer l;

    @NotNull
    private final View m;

    @NotNull
    private final View n;

    @NotNull
    private final List<View> o;

    @NotNull
    private final List<View> p;

    @NotNull
    private final kotlin.j q;

    @NotNull
    private final b r;

    @NotNull
    private final com.yy.framework.core.t s;

    @Nullable
    private com.yy.hiyo.bbs.base.bean.f0 t;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ LiveRoomStreamCardView a;

        a(LiveRoomStreamCardView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r1) {
            LiveRoomStreamCardView.v3(this.a).A();
        }
    }

    public static final class b extends w0 {
        final /* synthetic */ LiveRoomStreamCardView a;

        b(LiveRoomStreamCardView r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            super.J3(r2, r3, r4);
            BiasPlayerContainer r5 = LiveRoomStreamCardView.t3(this.a);
            if (r5 == null) goto L10;
            ViewPropertyAnimator r6 = r5.animate();
            if (r6 == null) goto L11;
            ViewPropertyAnimator r7 = r6.alpha(1.0f);
            if (r7 == null) goto L12;
            r7.start();
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    public static final class c implements com.yy.appbase.service.callback.t {
        final /* synthetic */ LiveRoomStreamCardView a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;

        c(LiveRoomStreamCardView r1, String r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            UserInfoKS r6 = (UserInfoKS) kotlin.collections.r.j0(r5);
            if (r6 == null) goto L5;
            String r7 = r6.avatar;
        L6:
            if (r7 != null) goto L8;
            return;
        L8:
            com.yy.base.imageloader.g.R(LiveRoomStreamCardView.s3(this.a), r7, R.drawable.icon_avatar_default_female);
            if (this.b.length() != 0) goto L11;
            boolean r0 = true;
        L12:
            if (r0 == true) goto L14;
            return;
        L14:
            if (Intrinsics.c(LiveRoomStreamCardView.u3(this.a).getTag(R.id.vh_req_user_info), Long.valueOf(this.c)) == false) goto L18;
            com.yy.base.imageloader.g.M(LiveRoomStreamCardView.u3(this.a), r7, 0);
            return;
        L18:
            return;
        L11:
            r0 = false;
            goto L12
        L5:
            r7 = null;
            goto L6
        }
    }

    static {
        u = new kotlin.reflect.l[]{kotlin.jvm.internal.z.i(new PropertyReference1Impl(LiveRoomStreamCardView.class, "userInfoService", "getUserInfoService()Lcom/yy/appbase/service/IUserInfoService;", 0))};
    }

    @JvmOverloads
    public LiveRoomStreamCardView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public LiveRoomStreamCardView(@NotNull Context r7, @Nullable AttributeSet r8, int r9) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8, r9);
        View.inflate(r7, R.layout.item_channel_share_live_stream, this);
        this.d = new com.yy.appbase.util.w(com.yy.appbase.service.g0.class);
        View r10 = findViewById(R.id.live_stream_cover);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.live_stream_cover)");
        RecycleImageView r11 = (RecycleImageView) r10;
        this.g = r11;
        View r12 = findViewById(R.id.live_stream_cover_bg);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.live_stream_cover_bg)");
        RecycleImageView r13 = (RecycleImageView) r12;
        this.h = r13;
        View r14 = findViewById(R.id.live_stream_cover_bg_shade);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.live_stream_cover_bg_shade)");
        this.i = r14;
        View r0 = findViewById(R.id.live_stream_icon);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.live_stream_icon)");
        SVGAImageView r1 = (SVGAImageView) r0;
        this.j = r1;
        View r2 = findViewById(R.id.live_stream_enter_room_tip1);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.live_stream_enter_room_tip1)");
        this.k = r2;
        View r3 = findViewById(R.id.live_stream_player_container);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.live_stream_player_container)");
        this.l = (BiasPlayerContainer) r3;
        View r4 = findViewById(R.id.live_stream_player);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.live_stream_player)");
        this.m = r4;
        View r5 = findViewById(R.id.live_stream_invalid);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.live_stream_invalid)");
        this.n = r5;
        this.o = kotlin.collections.r.p(new View[]{r11, r13, r1, r4, r14, r2});
        this.p = kotlin.collections.r.e(r5);
        this.q = kotlin.k.b(LiveRoomStreamCardView$streamPreviewer$2.INSTANCE);
        this.r = new b(this);
        this.s = new x(this);
        r13.setRecycleWhenDetach(false);
        r13.setCanRecycleWhenWindowInvisible(false);
    }

    public /* synthetic */ LiveRoomStreamCardView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final com.yy.mediaservice.u getStreamPreviewer() {
        return (com.yy.mediaservice.u) this.q.getValue();
    }

    private final com.yy.appbase.service.g0 getUserInfoService() {
        return (com.yy.appbase.service.g0) this.d.a(this, u[0]);
    }

    private final void onHide() {
        z3(false);
        w3(false);
    }

    private final void onShow() {
        z3(true);
        w3(true);
    }

    public static /* synthetic */ void r3(LiveRoomStreamCardView r0, com.yy.framework.core.y r1) {
        y3(r0, r1);
    }

    public static final /* synthetic */ RecycleImageView s3(LiveRoomStreamCardView r0) {
        return r0.g;
    }

    public static final /* synthetic */ BiasPlayerContainer t3(LiveRoomStreamCardView r0) {
        return r0.l;
    }

    public static final /* synthetic */ RecycleImageView u3(LiveRoomStreamCardView r0) {
        return r0.h;
    }

    public static final /* synthetic */ SVGAImageView v3(LiveRoomStreamCardView r0) {
        return r0.j;
    }

    private final void w3(boolean r4) {
        if (r4 == false) goto L5;
        this.j.setImageResource(R.drawable.icon_bbs_recommend_live);
        DyResLoader r5 = DyResLoader.a;
        SVGAImageView r0 = this.j;
        com.yy.hiyo.dyres.inner.d r1 = e1.l;
        Intrinsics.checkNotNullExpressionValue(r1, "icon_bbs_recommend_live");
        r5.k(r0, r1, new a(this));
        return;
    L5:
        this.j.setImageResource(R.drawable.icon_bbs_recommend_live);
        this.j.I();
    }

    private static final void y3(LiveRoomStreamCardView r0, com.yy.framework.core.y r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.z3(false);
    }

    private final void z3(boolean r6) {
        com.yy.base.logger.m.l("LiveRoomStreamCardView", "live " + r6, new Object[0]);
        if (r6 == false) goto L24;
        com.yy.hiyo.bbs.base.bean.f0 r7 = this.t;
        if (r7 != null) goto L8;
        return;
    L8:
        if (r7.g().length() != 0) goto L10;
        boolean r0 = true;
    L11:
        if (r0 == false) goto L13;
        return;
    L13:
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L20;
        com.yy.hiyo.channel.base.l r2 = (com.yy.hiyo.channel.base.l) r1.U(com.yy.hiyo.channel.base.l.class);
        if (r2 == null) goto L20;
        if (r2.T0() == null) goto L20;
        return;
    L20:
        com.yy.base.logger.m.l("LiveRoomStreamCardView", "show live", new Object[0]);
        if (getStreamPreviewer().a() == false) goto L23;
        return;
    L23:
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.H, this.s);
        this.l.setAlpha(0.0f);
        this.l.removeAllViews();
        getStreamPreviewer().c(this.r);
        getStreamPreviewer().b(new o0.a(r7.b()).e(r7.g()).f(true).c(From.EXT_LIST_PREVIEW).a(), this.l);
        return;
    L10:
        r0 = false;
        goto L11
    L24:
        com.yy.base.logger.m.l("LiveRoomStreamCardView", "hide live", new Object[0]);
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.H, this.s);
        getStreamPreviewer().c(null);
        getStreamPreviewer().stop();
        this.l.removeAllViews();
    }

    public final void B3(boolean r2) {
        if (r2 == this.f) goto L9;
        this.f = r2;
        if (r2 == false) goto L7;
        onShow();
        return;
    L7:
        onHide();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void set(@NotNull com.yy.hiyo.bbs.base.bean.f0 r14) {
        Intrinsics.checkNotNullParameter(r14, "liveRoomPostBean");
        boolean r0 = false;
        z3(false);
        this.t = r14;
        if (r14.i() == false) goto L13;
        Iterator<T> r15 = this.o.iterator();
    L6:
        if (r15.hasNext() == false) goto L8;
        ((View) r15.next()).setVisibility(8);
        goto L6
    L8:
        Iterator<T> r16 = this.p.iterator();
    L10:
        if (r16.hasNext() == false) goto L12;
        ((View) r16.next()).setVisibility(0);
        goto L10
    L12:
        return;
    L13:
        Iterator<T> r1 = this.o.iterator();
    L15:
        if (r1.hasNext() == false) goto L17;
        ((View) r1.next()).setVisibility(0);
        goto L15
    L17:
        Iterator<T> r2 = this.p.iterator();
    L19:
        if (r2.hasNext() == false) goto L21;
        ((View) r2.next()).setVisibility(8);
        goto L19
    L21:
        com.yy.hiyo.bbs.base.bean.f0 r3 = this.t;
        if (r3 != null) goto L24;
    L26:
        boolean r4 = false;
    L27:
        if (r4 == false) goto L29;
        long r5 = r14.d();
    L30:
        this.g.setTag(R.id.vh_req_user_info, null);
        com.yy.appbase.service.g0 r6 = getUserInfoService();
        if (r6 == null) goto L38;
        UserInfoKS r7 = r6.u3(r5);
        if (r7 == null) goto L38;
        String r8 = r7.avatar;
        if (r8 == null) goto L38;
        String r9 = CommonExtensionsKt.C(r8, 140, 0, false, 6, null);
        if (r9 == null) goto L38;
    L39:
        com.yy.base.imageloader.g.R(this.g, r9, R.drawable.icon_avatar_default_female);
        if (r14.e().length() != 0) goto L42;
        boolean r10 = true;
    L43:
        if (r10 == false) goto L45;
        String r11 = r9;
    L46:
        String r17 = CommonExtensionsKt.C(r11, 140, 0, false, 6, null);
        this.h.setTag(R.id.vh_req_user_info, null);
        com.yy.base.imageloader.g.M(this.h, r17, 0);
        if (r9.length() != 0) goto L49;
        boolean r12 = true;
    L50:
        if (r12 == false) goto L64;
        this.g.setTag(R.id.vh_req_user_info, Long.valueOf(r5));
        if (r17.length() != 0) goto L54;
        r0 = true;
    L54:
        if (r0 == false) goto L56;
        this.h.setTag(R.id.vh_req_user_info, Long.valueOf(r5));
    L56:
        com.yy.appbase.service.g0 r13 = getUserInfoService();
        if (r13 == null) goto L65;
        r13.EB(r5, new c(this, r17, r5));
        return;
    L65:
        return;
    L64:
        return;
    L49:
        r12 = false;
        goto L50
    L45:
        r11 = r14.e();
        goto L46
    L42:
        r10 = false;
    L38:
        r9 = "";
        goto L39
    L29:
        r5 = r14.f();
        goto L30
    L24:
        if (r3.h() != true) goto L26;
        r4 = true;
        goto L27
    }
}
