package com.yy.hiyo.channel.module.main.enter;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.facebook.ads.AdError;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ec;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.framework.core.a0;
import com.yy.framework.core.v;
import com.yy.hiyo.apm.basicPerf.PerfData;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.bean.ScreenLiveData;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.o1;
import com.yy.hiyo.channel.base.service.p1;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.base.service.z;
import com.yy.hiyo.channel.module.main.game.FloatPanelView;
import com.yy.mediaservice.x;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FloatWinPresenter {

    @NotNull
    public static final a i = null;

    @Nullable
    private com.yy.hiyo.channel.module.main.game.k a;

    @Nullable
    private FloatPanelView b;
    private long c;

    @NotNull
    private final j1 d;

    @NotNull
    private final c e;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final com.yy.hiyo.channel.module.main.game.j g;

    @NotNull
    private final kotlin.j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.channel.module.main.game.j {
        final /* synthetic */ FloatWinPresenter a;

        b(FloatWinPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.game.j
        public void a(@NotNull com.yy.hiyo.channel.module.main.game.k r3) {
            Intrinsics.checkNotNullParameter(r3, "gameFloatWinView");
            FloatWinPresenter.m(this.a);
            com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "ball_click");
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r0 == null) goto L7;
            com.yy.hiyo.channel.base.service.j r1 = r0.T0();
            if (r1 == null) goto L7;
            String r2 = r1.e();
        L8:
            com.yy.yylite.commonbase.hiido.i.O(r4.p("room_id", r2));
            return;
        L7:
            r2 = null;
            goto L8
        }
    }

    public static final class c implements y.b {
        final /* synthetic */ FloatWinPresenter a;

        c(FloatWinPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public void Hc(@Nullable String r1, long r2) {
            com.yy.hiyo.channel.module.main.game.k r3 = FloatWinPresenter.f(this.a);
            if (r3 == null) goto L6;
            r3.setOnlineNum(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void aa(String r1, String r2) {
            z.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void e4(String r1, List r2) {
            z.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g5(String r1, ChannelDetailInfo r2) {
            z.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g9(String r1, com.yy.hiyo.channel.base.bean.p r2, List r3, List r4, ThemeItemBean r5) {
            z.e(this, r1, r2, r3, r4, r5);
        }
    }

    @SourceDebugExtension
    public static final class d implements FloatPanelView.b {
        final /* synthetic */ FloatWinPresenter a;

        d(FloatWinPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.game.FloatPanelView.b
        public void W1() {
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r0 == null) goto L7;
            com.yy.hiyo.channel.base.service.j r1 = r0.T0();
            if (r1 == null) goto L7;
            com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "floatingball_feedback_click").p("room_id", r1.e()).p("gid", r1.R2().yf().getPluginId()).p("User_role", String.valueOf(r1.t3().d4()));
            Intrinsics.checkNotNullExpressionValue(r2, "obtain()\n               …e.myRoleCache.toString())");
            com.yy.appbase.extensions.e.b(r2);
        L7:
            this.a.r();
            this.a.w();
            FloatWinPresenter.V(this.a, false, 1, null);
        }

        @Override // com.yy.hiyo.channel.module.main.game.FloatPanelView.b
        public void X1(int r7) {
            String r2 = null;
            if (r7 != 1) goto L5;
            FloatWinPresenter.i(this.a);
            com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "stop_click");
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r0 == null) goto L17;
            com.yy.hiyo.channel.base.service.j r1 = r0.T0();
            if (r1 == null) goto L17;
        L16:
            r2 = r1.e();
        L17:
            com.yy.yylite.commonbase.hiido.i.O(r8.p("room_id", r2));
            return;
        L5:
            if (r7 != 2) goto L19;
            FloatWinPresenter.e(this.a);
            r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "continue_click");
            com.yy.hiyo.channel.base.l r3 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r3 == null) goto L17;
            r1 = r3.T0();
            if (r1 == null) goto L17;
        }

        @Override // com.yy.hiyo.channel.module.main.game.FloatPanelView.b
        public void Y1() {
            v.r().a(com.yy.appbase.a.d.O0);
            FloatWinPresenter.j(this.a);
            FloatWinPresenter.V(this.a, false, 1, null);
        }

        @Override // com.yy.hiyo.channel.module.main.game.FloatPanelView.b
        public void Z1(boolean r2) {
            this.a.C(r2);
            d1.u("key_last_float_win_sound_state", r2);
        }

        @Override // com.yy.hiyo.channel.module.main.game.FloatPanelView.b
        public void a2() {
            String r2 = null;
            if (FloatWinPresenter.g(this.a) == false) goto L12;
            FloatWinPresenter.k(this.a);
            FloatWinPresenter.l(this.a, false);
            com.yy.hiyo.channel.module.main.game.k r1 = FloatWinPresenter.f(this.a);
            if (r1 == null) goto L7;
            r1.s3();
        L7:
            com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "end_message_click");
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r0 == null) goto L17;
            com.yy.hiyo.channel.base.service.j r4 = r0.T0();
            if (r4 == null) goto L17;
        L16:
            r2 = r4.e();
        L17:
            com.yy.yylite.commonbase.hiido.i.O(r3.p("room_id", r2));
            return;
        L12:
            FloatWinPresenter.h(this.a);
            FloatWinPresenter.l(this.a, true);
            r3 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "start_message_click");
            com.yy.hiyo.channel.base.l r5 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r5 == null) goto L17;
            r4 = r5.T0();
            if (r4 == null) goto L17;
            goto L16
        }

        @Override // com.yy.hiyo.channel.module.main.game.FloatPanelView.b
        public void b2() {
            this.a.r();
            FloatWinPresenter.n(this.a, false);
        }

        @Override // com.yy.hiyo.channel.module.main.game.FloatPanelView.b
        public void c2(boolean r2) {
            this.a.t(r2);
        }

        @Override // com.yy.hiyo.channel.module.main.game.FloatPanelView.b
        public void onClose() {
            FloatWinPresenter.n(this.a, false);
            this.a.I();
        }

        @Override // com.yy.hiyo.channel.module.main.game.FloatPanelView.b
        public void onDismiss() {
            FloatWinPresenter.j(this.a);
            FloatWinPresenter.V(this.a, false, 1, null);
        }
    }

    static {
        i = new a(null);
    }

    public FloatWinPresenter() {
        this.d = new j(this);
        this.e = new c(this);
        this.f = kotlin.k.b(new FloatWinPresenter$kvoBinder$2(this));
        this.g = new b(this);
        this.h = kotlin.k.a(LazyThreadSafetyMode.NONE, FloatWinPresenter$reportGamePerfTask$2.INSTANCE);
    }

    private final boolean A() {
        return d1.g("key_last_float_ball_open_publicscreen", true);
    }

    private static final void B(FloatWinPresenter r0, List r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.D();
    }

    private final void D() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L12;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.T2().Fa(com.yy.appbase.account.b.n()) == false) goto L9;
        long r2 = r1.T2().H(com.yy.appbase.account.b.n());
    L10:
        E(r2);
        return;
    L9:
        r2 = -1;
        goto L10
    }

    private final void E(long r4) {
        com.yy.base.logger.m.l("FloatWinPresenter", "notifyMicStatusChange micStatus:" + r4, new Object[0]);
        new Intent(com.yy.base.g.b, ChannelKeepAliveService.class);
        this.c = r4;
        FloatPanelView r0 = this.b;
        if (r0 == null) goto L5;
        r0.setMicStatus(r4);
    L5:
        com.yy.hiyo.channel.module.main.game.k r5 = this.a;
        if (r5 == null) goto L9;
        r5.setMicStatus(this.c);
        return;
    }

    private final void F() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L14;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L15;
        p1 r2 = r1.s3();
        if (r2 == null) goto L16;
        o1 r3 = r2.Wd();
        if (r3 == null) goto L17;
        ScreenLiveData r4 = r3.a();
        if (r4 == null) goto L18;
        com.yy.base.event.kvo.a.a(r4, this, "liveStatusChange");
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    }

    private final void G() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L9;
        p1 r2 = r1.s3();
        if (r2 == null) goto L9;
        o1 r3 = r2.Wd();
    L10:
        if (r3 == null) goto L12;
        r3.f();
    L12:
        if (r3 == null) goto L20;
        ScreenLiveData r4 = r3.a();
        if (r4 == null) goto L21;
        com.yy.hiyo.channel.module.main.game.k r5 = this.a;
        if (r5 == null) goto L18;
        r5.r3(r4.getMsgList());
    L18:
        com.yy.base.event.kvo.a.a(r4, this, "msgListChange");
        return;
    L21:
        return;
    L20:
        return;
    L9:
        r3 = null;
        goto L10
    }

    private final void H() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L12;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L13;
        p1 r2 = r1.s3();
        if (r2 == null) goto L14;
        o1 r3 = r2.Wd();
        if (r3 == null) goto L15;
        r3.b();
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private final void J() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L14;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L15;
        p1 r2 = r1.s3();
        if (r2 == null) goto L16;
        o1 r3 = r2.Wd();
        if (r3 == null) goto L17;
        ScreenLiveData r4 = r3.a();
        if (r4 == null) goto L18;
        com.yy.base.event.kvo.a.h(r4, this, "liveStatusChange");
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    }

    private final void K() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L11;
        y r2 = r1.x();
        if (r2 == null) goto L12;
        r2.U3(this.e);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void L() {
        Object r0 = com.yy.base.g.b.getSystemService("window");
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager r1 = (WindowManager) r0;
        FloatPanelView r2 = this.b;     // Catch: Exception -> L7
        if (r2 == null) goto L9;
        r1.removeView(r2);     // Catch: Exception -> L7
    L9:
        this.b = null;
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }

    private final void M() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L9;
        p1 r2 = r1.s3();
        if (r2 == null) goto L9;
        o1 r3 = r2.Wd();
    L10:
        if (r3 == null) goto L12;
        r3.e();
    L12:
        if (r3 == null) goto L17;
        ScreenLiveData r4 = r3.a();
        if (r4 == null) goto L18;
        com.yy.base.event.kvo.a.h(r4, this, "msgListChange");
        return;
    L18:
        return;
    L17:
        return;
    L9:
        r3 = null;
        goto L10
    }

    private final void O() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L14;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.R2() != null) goto L9;
        return;
    L9:
        if (r1.R2().yf() != null) goto L11;
        return;
    L11:
        if (r1.t3() == null) goto L18;
        com.yy.hiyo.channel.base.hiido.a.a.m(r1.e(), r1.R2().yf().getPluginId(), r1.t3().d4() + "");
        return;
    L18:
        return;
    }

    private final void P() {
        com.yy.hiyo.channel.module.main.game.k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0.getLayoutParams() instanceof WindowManager.LayoutParams) == false) goto L9;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        int r3 = w0.d(5.0f);
        ((WindowManager.LayoutParams) r1).x = r3;
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        ((WindowManager.LayoutParams) r2).y = 100;
        Object r4 = r0.getContext().getSystemService("window");
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) r4).updateViewLayout(r0, r0.getLayoutParams());
        return;
    }

    private final void Q(boolean r2) {
        if (r2 == false) goto L5;
        boolean r3 = true;
    L6:
        d1.u("key_last_float_ball_open_publicscreen", r3);
        return;
    L5:
        r3 = false;
        goto L6
    }

    private final void R() {
        com.yy.hiyo.channel.module.main.game.k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0.getLayoutParams() instanceof WindowManager.LayoutParams) == false) goto L31;
        com.yy.hiyo.channel.module.main.game.k r1 = this.a;
        Intrinsics.e(r1);
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        d1.w("key_game_float_win_pos_x", ((WindowManager.LayoutParams) r2).x);
        com.yy.hiyo.channel.module.main.game.k r3 = this.a;
        Intrinsics.e(r3);
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        d1.w("key_game_float_win_pos_Y", ((WindowManager.LayoutParams) r4).y);
        P();
        if (this.b != null) goto L9;
        Context r5 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r5, "sApplicationContext");
        this.b = new FloatPanelView(r5, null, 0, 6, null);
    L9:
        FloatPanelView r6 = this.b;
        Intrinsics.e(r6);
        r6.setMicStatus(this.c);
        if (z() == false) goto L12;
        FloatPanelView r7 = this.b;
        Intrinsics.e(r7);
        r7.setLiveStatus(u());
        FloatPanelView r8 = this.b;
        Intrinsics.e(r8);
        r8.setPublicScreen(A());
    L12:
        FloatPanelView r9 = this.b;
        Intrinsics.e(r9);
        r9.Nc();
        FloatPanelView r10 = this.b;
        Intrinsics.e(r10);
        r10.Mc(r0);
        FloatPanelView r11 = this.b;
        Intrinsics.e(r11);
        r11.setClickListener(new d(this));
        WindowManager.LayoutParams r12 = new WindowManager.LayoutParams();
        if (Build.VERSION.SDK_INT < 26) goto L15;
        int r13 = 2038;
    L16:
        r12.type = r13;
        r12.format = 1;
        r12.flags = 40;
        r12.gravity = 51;
        r12.width = -1;
        r12.height = -1;
        Object r14 = com.yy.base.g.b.getSystemService("window");
        Intrinsics.f(r14, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager r15 = (WindowManager) r14;
        r15.addView(this.b, r12);     // Catch: Exception -> L25
        com.yy.yylite.commonbase.hiido.a r16 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "ball_board_show");     // Catch: Exception -> L25
        com.yy.hiyo.channel.base.l r17 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);     // Catch: Exception -> L25
        if (r17 == null) goto L22;
        com.yy.hiyo.channel.base.service.j r18 = r17.T0();     // Catch: Exception -> L25
        if (r18 == null) goto L22;
        String r19 = r18.e();     // Catch: Exception -> L25
    L23:
        com.yy.yylite.commonbase.hiido.i.O(r16.p("room_id", r19));     // Catch: Exception -> L25
        return;
    L22:
        r19 = null;
    L25:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("FloatWinPresenter", "添加悬浮窗异常", new Object[0]);
        return;
    L15:
        r13 = AdError.CACHE_ERROR_CODE;
        goto L16
    }

    private static final void T(FloatWinPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.module.main.game.k r2 = r1.a;
        if (r2 == null) goto L6;
        r2.w3();
        return;
    }

    private final void U(boolean r6) {
        com.yy.hiyo.channel.module.main.game.k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0.getLayoutParams() instanceof WindowManager.LayoutParams) == false) goto L11;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        int r3 = d1.l("key_game_float_win_pos_x", w0.d(5.0f));
        ((WindowManager.LayoutParams) r1).x = r3;
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        int r4 = d1.l("key_game_float_win_pos_Y", 150);
        ((WindowManager.LayoutParams) r2).y = r4;
        if (r6 == false) goto L12;
        Object r7 = r0.getContext().getSystemService("window");
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) r7).updateViewLayout(r0, r0.getLayoutParams());
        return;
    L12:
        return;
    }

    static /* synthetic */ void V(FloatWinPresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.U(r1);
    }

    public static /* synthetic */ void a(FloatWinPresenter r0, List r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void b(String r0) {
        y(r0);
    }

    public static /* synthetic */ void c() {
        x();
    }

    public static /* synthetic */ void d(FloatWinPresenter r0) {
        T(r0);
    }

    public static final /* synthetic */ void e(FloatWinPresenter r0) {
        r0.s();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.main.game.k f(FloatWinPresenter r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean g(FloatWinPresenter r0) {
        return r0.A();
    }

    public static final /* synthetic */ void h(FloatWinPresenter r0) {
        r0.G();
    }

    public static final /* synthetic */ void i(FloatWinPresenter r0) {
        r0.H();
    }

    public static final /* synthetic */ void j(FloatWinPresenter r0) {
        r0.L();
    }

    public static final /* synthetic */ void k(FloatWinPresenter r0) {
        r0.M();
    }

    public static final /* synthetic */ void l(FloatWinPresenter r0, boolean r1) {
        r0.Q(r1);
    }

    public static final /* synthetic */ void m(FloatWinPresenter r0) {
        r0.R();
    }

    public static final /* synthetic */ void n(FloatWinPresenter r0, boolean r1) {
        r0.U(r1);
    }

    private final void o() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L11;
        y r2 = r1.x();
        if (r2 == null) goto L12;
        r2.c5(this.e);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void q() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.T0() == null) goto L15;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        Intrinsics.e(r1);
        com.yy.hiyo.channel.base.service.plugin.a r2 = r1.R2();
        if (r2 != null) goto L9;
        return;
    L9:
        if (r2.yf() == null) goto L17;
        com.yy.hiyo.channel.base.service.j r3 = r0.T0();
        Intrinsics.e(r3);
        if (r3.t3() == null) goto L18;
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "floatingball_click");
        com.yy.hiyo.channel.base.service.j r5 = r0.T0();
        Intrinsics.e(r5);
        com.yy.yylite.commonbase.hiido.a r6 = r4.p("room_id", r5.e()).p("gid", r2.yf().getPluginId());
        StringBuilder r7 = new StringBuilder();
        com.yy.hiyo.channel.base.service.j r8 = r0.T0();
        Intrinsics.e(r8);
        r7.append(r8.t3().d4());
        r7.append("");
        com.yy.yylite.commonbase.hiido.a r9 = r6.p("user_role", r7.toString());
        StringBuilder r10 = new StringBuilder();
        com.yy.hiyo.channel.base.service.j r11 = r0.T0();
        Intrinsics.e(r11);
        r10.append(r11.T2().Af().size());
        r10.append("");
        com.yy.yylite.commonbase.hiido.i.O(r9.p("mic_num", r10.toString()));
        return;
    L18:
        return;
    L17:
        return;
    }

    private final void s() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L12;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L13;
        p1 r2 = r1.s3();
        if (r2 == null) goto L14;
        o1 r3 = r2.Wd();
        if (r3 == null) goto L15;
        r3.c();
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private final int u() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L13;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L13;
        p1 r2 = r1.s3();
        if (r2 == null) goto L13;
        o1 r3 = r2.Wd();
        if (r3 == null) goto L13;
        ScreenLiveData r4 = r3.a();
        if (r4 == null) goto L13;
        return r4.getLiveStatus();
    L13:
        return 0;
    }

    private final Runnable v() {
        return (Runnable) this.h.getValue();
    }

    private static final void x() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        String r1 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.base.service.j r2 = r0.T0();
    L6:
        if (r2 == null) goto L12;
        com.yy.hiyo.channel.base.service.plugin.a r3 = r2.R2();
        if (r3 == null) goto L12;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L12;
        r1 = r4.getId();
    L12:
        if (r1 != null) goto L15;
        r1 = "";
    L15:
        if (r2 == null) goto L34;
        h1 r5 = r2.T2();
        if (r5 == null) goto L34;
        List<m1> r6 = r5.E();
        if (r6 == null) goto L34;
        if (r6.isEmpty() == true) goto L34;
        Iterator<T> r7 = r6.iterator();
        int r8 = 0;
    L25:
        if (r7.hasNext() == false) goto L35;
        if (((m1) r7.next()).b == 0) goto L29;
        boolean r9 = true;
    L30:
        if (r9 == false) goto L25;
        r8 = r8 + 1;
        if (r8 >= 0) goto L25;
        kotlin.collections.r.u();
        goto L25
    L29:
        r9 = false;
    L35:
        PerfData r10 = com.yy.hiyo.apm.basicPerf.e.a.a(r1, r8);
        final String r11 = com.yy.base.utils.filestorage.b.l().h() + File.separator + "perf.json";
        u.W(new l(r11));
        String r12 = new com.google.gson.e().u(r10);
        com.yy.hiyo.channel.module.main.game.l r13 = com.yy.hiyo.channel.module.main.game.l.a;
        Intrinsics.checkNotNullExpressionValue(r12, "json");
        r13.a(r12, 0);
        w1.G0(r12, r11);
        return;
    L34:
        r8 = 0;
        goto L35
    L5:
        r2 = null;
        goto L6
    }

    private static final void y(String r3) {
        Intrinsics.checkNotNullParameter(r3, "$path");
        Intent r0 = new Intent();
        r0.setClassName(com.yy.base.g.b, "com.yy.hiyo.MainActivity");
        r0.addFlags(268435456);
        r0.putExtra("intent_back_to_feedback", true);
        r0.putExtra("intent_key_feedback_type", 11);
        r0.putExtra("intent_key_feedback_perf_path", r3);
        com.yy.base.g.b.startActivity(r0);
    }

    private final boolean z() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L11;
        p1 r2 = r1.s3();
        if (r2 == null) goto L11;
        o1 r3 = r2.Wd();
        if (r3 == null) goto L11;
        return r3.g();
    L11:
        return false;
    }

    public final void C(boolean r6) {
        com.yy.base.logger.m.l("FloatWinPresenter", "mutedAllRemoteAudioStream:" + r6, new Object[0]);
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L16;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L17;
        String r2 = r1.e();
        if (r2 == null) goto L18;
        x r3 = (x) ServiceManagerProxy.getService(x.class);
        if (r3 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue(r3, "getService(IMediaComponent::class.java)");
        com.yy.mediaservice.room.a r4 = x.a.a(r3, r2, false, 2, null);
        if (r4 == null) goto L20;
        if (r6 == false) goto L14;
        r4.i0();
        return;
    L14:
        r4.L();
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    }

    public final void I() {
        com.yy.base.logger.m.l("FloatWinPresenter", "removeFloatWin", new Object[0]);
        u.Z(v());
        if (this.a == null) goto L10;
        C(false);
        Object r1 = com.yy.base.g.b.getSystemService("window");
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager r2 = (WindowManager) r1;
        r2.removeView(this.a);     // Catch: Exception -> L7
    L9:
        this.a = null;
        N();
        K();
        J();
        M();
    L7:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("FloatWinPresenter", "移除悬浮窗异常", new Object[0]);
    L10:
        L();
    }

    public final void N() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L11;
        h1 r2 = r1.T2();
        if (r2 == null) goto L12;
        r2.Q6(this.d);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void S() {
        com.yy.base.logger.m.l("FloatWinPresenter", "startFloatWin", new Object[0]);
        Object r1 = com.yy.base.g.b.getSystemService("window");
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager r2 = (WindowManager) r1;
        Long r3 = Long.valueOf(ec.c.i());
        long r7 = 0;
        if (r3.longValue() <= 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == true) goto L9;
        r3 = null;
    L9:
        if (r3 == null) goto L12;
        long r5 = r3.longValue();
        u.r(v(), r5);
    L12:
        if (this.a != null) goto L14;
        Context r6 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r6, "sApplicationContext");
        this.a = new com.yy.hiyo.channel.module.main.game.k(r6, this.g);
    L14:
        com.yy.hiyo.channel.module.main.game.k r8 = this.a;
        Intrinsics.e(r8);
        r8.setVisibility(0);
        com.yy.hiyo.channel.module.main.game.k r9 = this.a;
        Intrinsics.e(r9);
        r9.setMicStatus(this.c);
        if (z() == false) goto L30;
        com.yy.hiyo.channel.base.l r10 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r10 == null) goto L27;
        com.yy.hiyo.channel.base.service.j r11 = r10.T0();
        if (r11 == null) goto L27;
        y r12 = r11.x();
        if (r12 == null) goto L27;
        ChannelDetailInfo r13 = r12.a1();
        if (r13 == null) goto L27;
        ChannelDynamicInfo r14 = r13.dynamicInfo;
        if (r14 == null) goto L27;
        r7 = r14.onlines;
    L27:
        com.yy.hiyo.channel.module.main.game.k r15 = this.a;
        Intrinsics.e(r15);
        r15.setOnlineNum(r7);
        o();
        F();
        if (A() == false) goto L30;
        G();
    L30:
        WindowManager.LayoutParams r16 = new WindowManager.LayoutParams();
        if (Build.VERSION.SDK_INT < 26) goto L33;
        int r17 = 2038;
    L34:
        r16.type = r17;
        r16.format = 1;
        r16.flags = 40;
        r16.gravity = 51;
        r16.width = -2;
        r16.height = -2;
        r16.x = d1.l("key_game_float_win_pos_x", 0);
        r16.y = d1.l("key_game_float_win_pos_Y", 150);
        r2.addView(this.a, r16);     // Catch: Exception -> L40
        com.yy.hiyo.channel.module.main.game.k r18 = this.a;     // Catch: Exception -> L40
        if (r18 == null) goto L38;
        r18.post(new i(this));     // Catch: Exception -> L40
    L38:
        boolean r19 = FloatPanelView.i.a();     // Catch: Exception -> L40
        C(r19);     // Catch: Exception -> L40
        d1.u("key_last_float_win_sound_state", r19);     // Catch: Exception -> L40
        D();     // Catch: Exception -> L40
        p();     // Catch: Exception -> L40
        O();     // Catch: Exception -> L40
        return;
    L40:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("FloatWinPresenter", "添加悬浮窗异常", new Object[0]);
        return;
    L33:
        r17 = AdError.CACHE_ERROR_CODE;
        goto L34
    L5:
        r4 = false;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_live_status", sourceClass = ScreenLiveData.class)
    public final void liveStatusChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (r3.i() == false) goto L5;
        return;
    L5:
        FloatPanelView r0 = this.b;
        if (r0 == null) goto L9;
        Object r4 = r3.n(0);
        Intrinsics.checkNotNullExpressionValue(r4, "intent.caseNewValue(0)");
        r0.setLiveStatus(((Number) r4).intValue());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_bubble_msg_list", sourceClass = ScreenLiveData.class)
    public final void msgListChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        com.yy.hiyo.channel.module.main.game.k r0 = this.a;
        if (r0 == null) goto L6;
        r0.v3(r2);
        return;
    }

    public final void p() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L11;
        h1 r2 = r1.T2();
        if (r2 == null) goto L12;
        r2.o2(this.d);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void r() {
        Intent r0 = new Intent();
        r0.setClassName(com.yy.base.g.b, "com.yy.hiyo.MainActivity");
        r0.addFlags(268435456);
        r0.putExtra("notification_intent_back_to_channel", true);
        com.yy.base.g.b.startActivity(r0);
        q();
    }

    public final void t(boolean r6) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L13;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.D3() != null) goto L9;
        return;
    L9:
        if (r6 == false) goto L11;
        t0 r7 = r1.D3();
        Intrinsics.checkNotNullExpressionValue(r7, "channel.mediaService");
        t0.a.b(r7, 1, null, 2, null);
        return;
    L11:
        t0 r8 = r1.D3();
        Intrinsics.checkNotNullExpressionValue(r8, "channel.mediaService");
        t0.a.a(r8, 1, null, 2, null);
        return;
    }

    public final void w() {
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(a0.s0));
        if (ec.c.k() == false) goto L5;
        u.q(new k());
        return;
    L5:
        Intent r0 = new Intent();
        r0.setClassName(com.yy.base.g.b, "com.yy.hiyo.MainActivity");
        r0.addFlags(268435456);
        r0.putExtra("intent_back_to_feedback", true);
        r0.putExtra("intent_key_feedback_type", 11);
        com.yy.base.g.b.startActivity(r0);
    }
}
