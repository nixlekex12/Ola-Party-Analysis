package com.yy.hiyo.channel.module.secretcall.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.ani.g;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.secretcall.AcceptInfo;
import com.yy.hiyo.channel.secretcall.SecretCallData;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.secretcall.InviteType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a y = null;

    @Nullable
    private final j a;

    @Nullable
    private Dialog b;

    @Nullable
    private View c;

    @Nullable
    private RecycleImageView d;

    @Nullable
    private RecycleImageView f;

    @Nullable
    private RoundImageView g;

    @Nullable
    private RoundImageView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private YYSvgaImageView j;

    @Nullable
    private YYTextView k;

    @Nullable
    private YYTextView l;

    @Nullable
    private YYImageView m;

    @Nullable
    private RecycleImageView n;

    @Nullable
    private AnimatorSet o;
    private boolean p;
    private long q;
    private boolean r;

    @NotNull
    private String s;

    @Nullable
    private com.yy.hiyo.channel.secretcall.b t;

    @Nullable
    private UserInfoKS u;

    @NotNull
    private final com.yy.hiyo.channel.secretcall.a v;

    @NotNull
    private final com.yy.base.event.kvo.helper.a w;

    @NotNull
    private final Runnable x;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements t {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            m.l("SecretCallMatchNotifyDialog", "onUISuccess", new Object[0]);
            if ((!r5.isEmpty()) == false) goto L6;
            this.a.u(r5.get(0));
            return;
        }
    }

    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            if (f.f(this.a) == true) goto L6;
            f.g(this.a);
            return;
        }
    }

    static {
        y = new a(null);
    }

    public f(@Nullable j r2) {
        this.a = r2;
        this.s = "";
        com.hgrouter.service.b r3 = ServiceManagerProxy.getService(com.yy.hiyo.channel.secretcall.a.class);
        Intrinsics.checkNotNullExpressionValue(r3, "getService(ISecretCallService::class.java)");
        this.v = (com.yy.hiyo.channel.secretcall.a) r3;
        this.w = new com.yy.base.event.kvo.helper.a(this);
        this.x = new com.yy.hiyo.channel.module.secretcall.ui.b(this);
    }

    private final void A() {
        YYTextView r0 = this.l;
        if (r0 == null) goto L5;
        int r1 = r0.getMeasuredWidth();
    L6:
        float r2 = r1;
        RecycleImageView r3 = this.n;
        if (r3 == null) goto L9;
        int r4 = r3.getMeasuredWidth();
    L10:
        ObjectAnimator r5 = g.b(this.n, "translationX", new float[]{w0.d(10.0f), r2 - (r4 * 0.8f)});
        r5.setDuration(1400);
        ObjectAnimator r6 = g.b(this.n, "alpha", new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f});
        r6.setDuration(1400);
        if (this.o != null) goto L15;
        AnimatorSet r7 = com.yy.base.ani.f.a();
        this.o = r7;
        com.yy.base.ani.a.c(r7, this.c, "");
        AnimatorSet r8 = this.o;
        if (r8 == null) goto L15;
        r8.addListener(new c(this));
    L15:
        AnimatorSet r9 = this.o;
        if (r9 == null) goto L18;
        r9.playTogether(new Animator[]{r5, r6});
    L18:
        AnimatorSet r10 = this.o;
        if (r10 == null) goto L22;
        r10.start();
        return;
    L22:
        return;
    L9:
        r4 = w0.d(70.0f);
        goto L10
    L5:
        r1 = w0.d(320.0f);
        goto L6
    }

    private static final void B(f r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.z();
    }

    public static /* synthetic */ void a(f r0) {
        y(r0);
    }

    public static /* synthetic */ void b(f r0, View r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void c(View r0, f r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void d(f r0, View r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void e(f r0) {
        B(r0);
    }

    public static final /* synthetic */ boolean f(f r0) {
        return r0.p;
    }

    public static final /* synthetic */ void g(f r0) {
        r0.A();
    }

    private final void k() {
        YYImageView r0 = this.m;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new com.yy.hiyo.channel.module.secretcall.ui.c(this));
    L5:
        YYTextView r1 = this.l;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new d(this));
        return;
    }

    private static final void l(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.b;
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    private static final void m(f r8, View r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        com.yy.hiyo.channel.secretcall.a r0 = r8.v;
        com.yy.hiyo.channel.secretcall.b r10 = r8.t;
        String r7 = null;
        if (r10 == null) goto L5;
        String r1 = r10.a();
    L6:
        com.yy.hiyo.channel.secretcall.b r11 = r8.t;
        if (r11 == null) goto L9;
        String r2 = r11.c();
    L10:
        com.yy.hiyo.channel.secretcall.b r12 = r8.t;
        if (r12 == null) goto L13;
        Long r3 = Long.valueOf(r12.d());
    L14:
        j r13 = r8.a;
        if (r13 == null) goto L17;
        String r4 = r13.e();
    L18:
        com.yy.hiyo.channel.secretcall.b r14 = r8.t;
        if (r14 == null) goto L21;
        Integer r5 = Integer.valueOf(r14.b());
    L22:
        r0.bx(r1, r2, r3, r4, r5, 0);
        com.yy.hiyo.channel.module.secretcall.d r15 = com.yy.hiyo.channel.module.secretcall.d.a;
        com.yy.hiyo.channel.secretcall.b r6 = r8.t;
        if (r6 == null) goto L25;
        long r16 = r6.d();
    L26:
        j r17 = r8.a;
        if (r17 == null) goto L29;
        r7 = r17.e();
    L29:
        r15.a(r16, "2", r7);
        return;
    L25:
        r16 = 0;
        goto L26
    L21:
        r5 = null;
        goto L22
    L17:
        r4 = null;
        goto L18
    L13:
        r3 = null;
        goto L14
    L9:
        r2 = null;
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    private final void n() {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        com.yy.base.imageloader.g.Q(this.g, r0.avatar + x1.s(75));
        YYTextView r1 = this.i;
        if (r1 == null) goto L6;
        r1.setText(String.valueOf(com.yy.base.utils.m.e(r0.birthday)));
    L6:
        Drawable r2 = x0.e(R.drawable.ico_male_secret_call_age);
        if (r0.sex != 1) goto L12;
        com.yy.base.imageloader.g.P(this.d, R.drawable.bg_secret_call_light_ring_male);
        YYTextView r3 = this.i;
        if (r3 == null) goto L17;
        r3.setBackground(x0.e(R.drawable.bg_6386ff_9dp));
    L17:
        com.yy.weight.e.b(this.i, r2, null, null, null);
        YYTextView r4 = this.i;
        if (r4 == null) goto L22;
        r4.setCompoundDrawablePadding(w0.d(2.0f));
        return;
    L22:
        return;
    L12:
        com.yy.base.imageloader.g.P(this.d, R.drawable.bg_secret_call_light_ring_female);
        YYTextView r5 = this.i;
        if (r5 == null) goto L16;
        r5.setBackground(x0.e(R.drawable.bg_fe6dce_9dp));
    L16:
        r2 = x0.e(R.drawable.ico_female_secret_call_age);
        goto L17
    }

    private final void o() {
        YYSvgaImageView r0 = this.j;
        boolean r2 = false;
        if (r0 != null) goto L5;
    L7:
        if (r2 == false) goto L10;
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r3 = this.j;
        com.yy.hiyo.dyres.inner.d r4 = x2.U;
        Intrinsics.checkNotNullExpressionValue(r4, "secret_call_dialog_heart");
        r1.m(r3, r4, true);
        return;
    L10:
        return;
    L5:
        if (r0.m() == true) goto L7;
        r2 = true;
        goto L7
    }

    private final void p() {
        this.q = SystemClock.elapsedRealtime() + 10000;
        m.l("SecretCallMatchNotifyDialog", "start time down", new Object[0]);
        z();
    }

    private final void q() {
        m.l("SecretCallMatchNotifyDialog", "initView", new Object[0]);
        View r0 = this.c;
        RecycleImageView r1 = null;
        if (r0 == null) goto L5;
        RecycleImageView r2 = (RecycleImageView) r0.findViewById(R.id.ringLightMe);
    L6:
        this.d = r2;
        View r3 = this.c;
        if (r3 == null) goto L9;
        RecycleImageView r4 = (RecycleImageView) r3.findViewById(R.id.ringLightOther);
    L10:
        this.f = r4;
        View r5 = this.c;
        if (r5 == null) goto L13;
        RoundImageView r6 = (RoundImageView) r5.findViewById(R.id.avatarMe);
    L14:
        this.g = r6;
        View r7 = this.c;
        if (r7 == null) goto L17;
        RoundImageView r8 = (RoundImageView) r7.findViewById(R.id.avatarOther);
    L18:
        this.h = r8;
        View r9 = this.c;
        if (r9 == null) goto L21;
        YYTextView r10 = (YYTextView) r9.findViewById(R.id.meLabel);
    L22:
        this.i = r10;
        View r11 = this.c;
        if (r11 == null) goto L25;
        YYSvgaImageView r12 = (YYSvgaImageView) r11.findViewById(R.id.heartSvga);
    L26:
        this.j = r12;
        View r13 = this.c;
        if (r13 == null) goto L29;
        YYTextView r14 = (YYTextView) r13.findViewById(R.id.dialogContent);
    L30:
        this.k = r14;
        View r15 = this.c;
        if (r15 == null) goto L33;
        YYTextView r16 = (YYTextView) r15.findViewById(R.id.secretCallBtn);
    L34:
        this.l = r16;
        View r17 = this.c;
        if (r17 == null) goto L37;
        YYImageView r18 = (YYImageView) r17.findViewById(R.id.closeIv);
    L38:
        this.m = r18;
        View r19 = this.c;
        if (r19 == null) goto L41;
        r1 = (RecycleImageView) r19.findViewById(R.id.floatLight);
    L41:
        this.n = r1;
        return;
    L37:
        r18 = null;
        goto L38
    L33:
        r16 = null;
        goto L34
    L29:
        r14 = null;
        goto L30
    L25:
        r12 = null;
        goto L26
    L21:
        r10 = null;
        goto L22
    L17:
        r8 = null;
        goto L18
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private final void r(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L9;
        r1.gravity = 80;
        r1.width = -1;
        Window r4 = r3.getWindow();
        Intrinsics.e(r4);
        r4.setAttributes(r1);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void s(long r5) {
        YYTextView r0 = this.l;
        if (r0 == null) goto L7;
        r0.setText(x0.l(R.string.channel_secret_call_dialog_btn, new Object[]{Long.valueOf(r5)}));
        return;
    }

    private final void t(long r8) {
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r8);
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…        .getUserInfo(uid)");
        if (r1.ver <= 0) goto L5;
        u(r1);
        return;
    L5:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r8, new b(this));
    }

    private final void w(final View r2) {
        this.p = false;
        u.W(new com.yy.hiyo.channel.module.secretcall.ui.a(r2, this));
    }

    private static final void x(View r2, final f r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r2 == null) goto L23;
        RecycleImageView r0 = r3.n;
        if (r0 == null) goto L26;
        if (r0 == null) goto L9;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L10:
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r4 = (ConstraintLayout.LayoutParams) r1;
        r4.setMarginEnd(r2.getMeasuredWidth() - (w0.d(30.0f) * 2));
        RecycleImageView r5 = r3.n;
        if (r5 == null) goto L14;
        r5.setLayoutParams(r4);
    L14:
        RecycleImageView r6 = r3.n;
        if (r6 == null) goto L24;
        if (r6 == null) goto L19;
        r6.setVisibility(0);
    L19:
        RecycleImageView r7 = r3.n;
        if (r7 == null) goto L25;
        r7.post(new e(r3));
        return;
    L25:
        return;
    L24:
        return;
    L9:
        r1 = null;
        goto L10
    L26:
        return;
    }

    private static final void y(f r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.A();
    }

    private final void z() {
        long r0 = this.q - SystemClock.elapsedRealtime();
        if (r0 <= 500) goto L6;
        u.X(this.x, 500);
        s((r0 / ((long) 1000)) + 1);
        return;
    L6:
        if (r0 <= 0) goto L8;
        u.X(this.x, r0);
        s(0);
        return;
    L8:
        m.l("SecretCallMatchNotifyDialog", "time down end", new Object[0]);
        s(0);
        Dialog r1 = this.b;
        if (r1 == null) goto L14;
        r1.dismiss();
        return;
    }

    public final void C(@NotNull com.yy.hiyo.channel.secretcall.b r4) {
        Intrinsics.checkNotNullParameter(r4, "inviteInfo");
        StringBuilder r0 = new StringBuilder();
        r0.append(r4.b());
        r0.append(' ');
        r0.append(r4.d());
        m.l("SecretCallMatchNotifyDialog", r0.toString(), new Object[0]);
        this.t = r4;
        t(r4.d());
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.W0;
    }

    public final void h() {
        m.l("SecretCallMatchNotifyDialog", "destroy", new Object[0]);
        u.Z(this.x);
        YYSvgaImageView r1 = this.j;
        if (r1 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L12;
        YYSvgaImageView r3 = this.j;
        if (r3 == null) goto L12;
        r3.I();
    L12:
        RecycleImageView r4 = this.n;
        if (r4 == null) goto L17;
        Animation r5 = r4.getAnimation();
        if (r5 == null) goto L17;
        r5.cancel();
    L17:
        RecycleImageView r6 = this.n;
        if (r6 == null) goto L21;
        r6.setVisibility(8);
    L21:
        this.p = true;
        AnimatorSet r7 = this.o;
        if (r7 == null) goto L24;
        r7.cancel();
    L24:
        this.w.a();
        this.v.a().setAcceptInfo(new AcceptInfo());
        this.s = "";
        this.r = false;
        this.u = null;
        return;
    L5:
        if (r1.m() != true) goto L7;
        r2 = true;
        goto L8
    }

    public final boolean i() {
        return this.r;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        this.b = r4;
        if (r4 == null) goto L6;
        r(r4);
        View r0 = LayoutInflater.from(r4.getContext()).inflate(R.layout.layout_secret_call_notify_dialog, null);
        this.c = r0;
        Intrinsics.e(r0);
        r4.setContentView(r0);
        q();
        k();
        return;
    }

    @NotNull
    public final String j() {
        return this.s;
    }

    @KvoMethodAnnotation(name = "kvo_secret_call_accept_info", sourceClass = SecretCallData.class)
    public final void notifyAcceptResult(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "eventIntent");
        long r2 = 0;
        if (this.v.a().getAcceptInfo().getCode() != 0) goto L8;
        this.r = true;
        Dialog r9 = this.b;
        if (r9 == null) goto L47;
    L6:
        r9.dismiss();
        return;
    L47:
        return;
    L8:
        if (this.v.a().getAcceptInfo().getCode() != 1002) goto L49;
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.p.b;
        v.r().v(r0);
        UserInfoKS r1 = this.u;
        if (r1 != null) goto L12;
    L14:
        boolean r4 = false;
    L15:
        if (r4 == false) goto L18;
        Context r3 = com.yy.base.g.b;
        int r5 = R.string.channel_secret_call_dialog_toast_male;
    L17:
        ToastUtils.m(r3, r5, 0);
    L25:
        Integer r6 = this.v.a().getAcceptInfo().getInviteType();
        int r7 = InviteType.INVITE_PARTY.getValue();
        String r10 = null;
        if (r6 != null) goto L29;
    L37:
        com.yy.hiyo.channel.module.secretcall.d r11 = com.yy.hiyo.channel.module.secretcall.d.a;
        com.yy.hiyo.channel.secretcall.b r12 = this.t;
        if (r12 == null) goto L40;
        r2 = r12.d();
    L40:
        j r13 = this.a;
        if (r13 == null) goto L43;
        r10 = r13.e();
    L43:
        String r14 = "1";
    L44:
        r11.h(r2, r14, r10);
        this.r = true;
        r9 = this.b;
        if (r9 != null) goto L6;
        return;
    L29:
        if (r6.intValue() != r7) goto L37;
        r11 = com.yy.hiyo.channel.module.secretcall.d.a;
        com.yy.hiyo.channel.secretcall.b r15 = this.t;
        if (r15 == null) goto L33;
        r2 = r15.d();
    L33:
        j r16 = this.a;
        if (r16 == null) goto L36;
        r10 = r16.e();
    L36:
        r14 = "2";
        goto L44
    L18:
        if (r1 != null) goto L20;
    L22:
        boolean r17 = false;
    L23:
        if (r17 == false) goto L25;
        r3 = com.yy.base.g.b;
        r5 = R.string.channel_secret_call_dialog_toast_female;
        goto L17
    L20:
        if (r1.sex != 0) goto L22;
        r17 = true;
        goto L23
    L12:
        if (r1.sex != 1) goto L14;
        r4 = true;
        goto L15
    }

    public final void u(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "userInfoKS");
        this.u = r4;
        com.yy.base.imageloader.g.M(this.h, r4.avatar + x1.s(75), -1);
        if (r4.sex != 1) goto L5;
        RecycleImageView r5 = this.f;
        int r0 = R.drawable.bg_secret_call_light_ring_male;
    L6:
        com.yy.base.imageloader.g.P(r5, r0);
        return;
    L5:
        r5 = this.f;
        r0 = R.drawable.bg_secret_call_light_ring_female;
        goto L6
    }

    public final void v() {
        this.w.d(this.v.a());
        Dialog r0 = this.b;
        if (r0 == null) goto L5;
        r0.show();
    L5:
        p();
        o();
        n();
        w(this.l);
    }
}
