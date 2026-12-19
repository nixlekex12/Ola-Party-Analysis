package com.yy.hiyo.login.growth;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.l;
import com.yy.appbase.growth.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.base.utils.d1;
import com.yy.base.utils.k1;
import com.yy.base.utils.p;
import com.yy.base.utils.t0;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.login.g0;
import com.yy.hiyo.login.phone.windows.PhoneLoginWindow;
import com.yy.hiyo.login.phone.windows.WhatsappNoticeDialog;
import com.yy.hiyo.login.request.LoginRequestManager;
import com.yy.yylite.commonbase.hiido.i;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class WhatsAppLoginExperiment extends AbsExperiment {

    @NotNull
    public static final a q = null;
    private int l;

    @Nullable
    private String m;
    private boolean n;

    @Nullable
    private WeakReference<m> o;

    @Nullable
    private View.OnClickListener p;

    @GrowthExperimentCreator
    public static final class WhatsAppLoginExperimentCreator extends com.yy.appbase.growth.d {
        public WhatsAppLoginExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new WhatsAppLoginExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return com.yy.base.env.a.c();
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return false;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            if (g() == true) goto L5;
        L8:
            return true;
        L5:
            if (com.yy.appbase.account.b.r() == true) goto L8;
            return false;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.login.request.c {
        final /* synthetic */ WhatsAppLoginExperiment a;
        final /* synthetic */ com.yy.appbase.growth.f b;

        b(WhatsAppLoginExperiment r1, com.yy.appbase.growth.f r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.login.request.c
        public void a(@NotNull String r1, @Nullable Throwable r2) {
            Intrinsics.checkNotNullParameter(r1, "errorCode");
            WhatsAppLoginExperiment.a0(this.a, false);
            com.yy.appbase.growth.f r3 = this.b;
            if (r3 == null) goto L8;
            m r4 = r3.a();
            if (r4 == null) goto L9;
            r4.u(Boolean.valueOf(WhatsAppLoginExperiment.Y(this.a)));
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.login.request.c
        public void onSuccess(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "token");
            WhatsAppLoginExperiment.b0(this.a, r3);
            WhatsAppLoginExperiment r4 = this.a;
            String r0 = WhatsAppLoginExperiment.Z(r4);
            if (r0 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            WhatsAppLoginExperiment.a0(r4, !r1);
            com.yy.appbase.growth.f r5 = this.b;
            if (r5 == null) goto L15;
            m r6 = r5.a();
            if (r6 == null) goto L16;
            r6.u(Boolean.valueOf(WhatsAppLoginExperiment.Y(this.a)));
            return;
        L16:
            return;
        L15:
            return;
        L5:
            if (r0.length() == 0) goto L8;
            r1 = false;
            goto L9
        }
    }

    public static final class c implements Animator.AnimatorListener {
        final /* synthetic */ YYTextView a;
        final /* synthetic */ SpannableStringBuilder b;

        c(YYTextView r1, SpannableStringBuilder r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            this.a.setText(this.b);
            ObjectAnimator r4 = com.yy.base.ani.g.b(this.a, "alpha", new float[]{0.1f, 1.0f});
            r4.setDuration(400);
            r4.setInterpolator(new AccelerateInterpolator());
            r4.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    public static final class d implements com.yy.hiyo.login.request.c {
        final /* synthetic */ WhatsAppLoginExperiment a;

        d(WhatsAppLoginExperiment r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.request.c
        public void a(@NotNull String r2, @Nullable Throwable r3) {
            Intrinsics.checkNotNullParameter(r2, "errorCode");
            com.yy.base.logger.m.d("WhatsAppLoginExperiment", "handleSelect errorCode: " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.login.request.c
        public void onSuccess(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "token");
            WhatsAppLoginExperiment.b0(this.a, r3);
            WeakReference r4 = WhatsAppLoginExperiment.X(this.a);
            if (r4 == null) goto L15;
            m r5 = (m) r4.get();
            if (r5 == null) goto L16;
            String r0 = WhatsAppLoginExperiment.Z(this.a);
            if (r0 != null) goto L9;
        L12:
            boolean r1 = true;
        L13:
            r5.u(Boolean.valueOf(!r1));
            return;
        L9:
            if (r0.length() == 0) goto L12;
            r1 = false;
            goto L13
        L16:
            return;
        }
    }

    public static final class e implements View.OnClickListener {
        final /* synthetic */ WhatsAppLoginExperiment a;
        final /* synthetic */ PhoneLoginWindow b;

        e(WhatsAppLoginExperiment r1, PhoneLoginWindow r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r5) {
            com.yy.framework.core.ui.dialog.frame.h r6 = this.a.t();
            if (r6 == null) goto L5;
            Context r1 = this.a.q();
            String r2 = this.b.getPhoneNumFull();
            Intrinsics.checkNotNullExpressionValue(r2, "win.phoneNumFull");
            r6.x(new WhatsappNoticeDialog(r1, r2));
        L5:
            Activity r7 = this.a.p();
            if (r7 == null) goto L8;
            a0.a(r7);
        L8:
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "wa_detail_click").p("phone_number", this.b.getPhoneNumFull()));
        }
    }

    static {
        q = new a(null);
    }

    public WhatsAppLoginExperiment() {
    }

    public static /* synthetic */ void S(WeakReference r0, WhatsAppLoginExperiment r1, com.yy.appbase.growth.f r2) {
        d0(r0, r1, r2);
    }

    public static /* synthetic */ void T(WhatsAppLoginExperiment r0, com.yy.appbase.growth.f r1) {
        e0(r0, r1);
    }

    public static /* synthetic */ void U(WhatsAppLoginExperiment r0, com.yy.appbase.growth.f r1) {
        f0(r0, r1);
    }

    public static /* synthetic */ void V(YYTextView r0, ValueAnimator r1) {
        h0(r0, r1);
    }

    public static /* synthetic */ void W(YYTextView r0, ValueAnimator r1) {
        i0(r0, r1);
    }

    public static final /* synthetic */ WeakReference X(WhatsAppLoginExperiment r0) {
        return r0.o;
    }

    public static final /* synthetic */ boolean Y(WhatsAppLoginExperiment r0) {
        return r0.n;
    }

    public static final /* synthetic */ String Z(WhatsAppLoginExperiment r0) {
        return r0.m;
    }

    public static final /* synthetic */ void a0(WhatsAppLoginExperiment r0, boolean r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void b0(WhatsAppLoginExperiment r0, String r1) {
        r0.m = r1;
    }

    private final void c0(Message r4) {
        Object r5 = r4.obj;
        g0 r1 = null;
        if ((r5 instanceof com.yy.appbase.growth.f) == false) goto L5;
        final com.yy.appbase.growth.f r6 = (com.yy.appbase.growth.f) r5;
    L6:
        if (r6 == null) goto L8;
        Object r0 = r6.b();
    L10:
        if ((r0 instanceof g0) == false) goto L12;
        r1 = (g0) r0;
    L12:
        final WeakReference r2 = new WeakReference(r1);
        if (r6 == null) goto L17;
        m r3 = r6.a();
        if (r3 == null) goto L17;
        this.o = new WeakReference(r3);
    L17:
        u.q(new com.yy.hiyo.login.growth.d(r2, this, r6));
        return;
    L8:
        r0 = null;
        goto L10
    L5:
        r6 = null;
        goto L6
    }

    private static final void d0(WeakReference r3, final WhatsAppLoginExperiment r4, final com.yy.appbase.growth.f r5) {
        Intrinsics.checkNotNullParameter(r3, "$loginControllerRef");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (d1.g("key_has_login_whatsapp", false) == false) goto L7;
        Runnable r6 = new g(r4, r5);
    L5:
        u.W(r6);
        return;
    L7:
        if (t0.d(com.yy.base.g.b, "com.whatsapp") == false) goto L13;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "wa_install"));
        g0 r7 = (g0) r3.get();
        if (r7 == null) goto L15;
        LoginRequestManager r8 = r7.IL();
        if (r8 == null) goto L16;
        r8.a(r4.m, new b(r4, r5));
        return;
    L16:
        return;
    L15:
        return;
    L13:
        r6 = new h(r4, r5);
        goto L5
    }

    private static final void e0(WhatsAppLoginExperiment r1, com.yy.appbase.growth.f r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n = true;
        if (r2 == null) goto L8;
        m r3 = r2.a();
        if (r3 == null) goto L9;
        r3.u(Boolean.valueOf(r1.n));
        return;
    L9:
        return;
    }

    private static final void f0(WhatsAppLoginExperiment r1, com.yy.appbase.growth.f r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n = false;
        if (r2 == null) goto L8;
        m r3 = r2.a();
        if (r3 == null) goto L9;
        r3.u(Boolean.valueOf(r1.n));
        return;
    L9:
        return;
    }

    private final void g0(Message r22) {
        Object r1 = r22.obj;
        if ((r1 instanceof com.yy.hiyo.login.growth.a) == false) goto L5;
        com.yy.hiyo.login.growth.a r2 = (com.yy.hiyo.login.growth.a) r1;
    L6:
        if (r2 != null) goto L8;
        return;
    L8:
        PhoneLoginWindow r3 = r2.b();
        com.yy.hiyo.login.b r4 = r3.getCurrentLoginController();
        if (r4 != null) goto L11;
    L13:
        boolean r5 = false;
    L14:
        if (r5 == false) goto L57;
        String r6 = this.m;
        if (r6 != null) goto L18;
    L21:
        boolean r7 = true;
    L22:
        long r17 = r2.a();
        if (r7 == true) goto L36;
        if (r17 <= 0) goto L32;
        if (this.l == 1) goto L58;
        this.l = 1;
        YYTextView r8 = r3.getCodeNoticeView();
        k1.c r9 = new k1.c(p.a(R.drawable.icon_login_tip));
        SpannableStringBuilder r10 = k1.a(new k1.b[]{new k1.c(r8.getContext().getString(R.string.login_attention_code_from_whatsapp), r8.getContext().getResources().getColor(R.color.login_code_tip_color)), r9});
        ObjectAnimator r11 = com.yy.base.ani.g.b(r8, "alpha", new float[]{0.0f, 1.0f});
        r11.setDuration(500);
        r11.setInterpolator(new AccelerateInterpolator());
        r11.start();
        r8.setVisibility(0);
        r8.setText(r10);
        l0(r3);
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "wa_detail_show");
        String r13 = r3.getPhoneNumFull();
        if (r13 == null) goto L41;
    L42:
        Intrinsics.checkNotNullExpressionValue(r13, "win.phoneNumFull ?: \"\"");
        String r14 = r13;
    L43:
        i.O(r12.p("phone_number", r14));
        return;
    L41:
        r14 = "";
        goto L43
    L58:
        return;
    L32:
        if (this.l == 0) goto L59;
        this.l = 0;
        final YYTextView r15 = r3.getCodeNoticeView();
        ObjectAnimator r16 = com.yy.base.ani.g.b(r15, "alpha", new float[]{1.0f, 0.0f});
        r16.setDuration(500);
        r16.setInterpolator(new AccelerateInterpolator());
        ValueAnimator.AnimatorUpdateListener r18 = new com.yy.hiyo.login.growth.e(r15);
    L34:
        r16.addUpdateListener(r18);
        r16.start();
        r15.setOnClickListener(null);
        return;
    L59:
        return;
    L36:
        if (r17 > 50000) goto L38;
        long r19 = r2.a();
        if (1 <= r19) goto L47;
    L49:
        boolean r20 = false;
    L50:
        if (r20 == false) goto L55;
        if (this.l == 2) goto L63;
        this.l = 2;
        YYTextView r21 = r3.getCodeNoticeView();
        k1.c r23 = new k1.c(p.a(R.drawable.icon_login_tip));
        SpannableStringBuilder r24 = k1.a(new k1.b[]{new k1.c(r21.getContext().getString(R.string.login_attention_not_receive_from_whatsapp), r21.getContext().getResources().getColor(R.color.login_code_tip_color)), r23});
        ObjectAnimator r25 = com.yy.base.ani.g.b(r21, "alpha", new float[]{1.0f, 0.1f});
        r25.setDuration(400);
        r25.setInterpolator(new DecelerateInterpolator());
        r25.addListener(new c(r21, r24));
        r25.start();
        r21.setVisibility(0);
        l0(r3);
        return;
    L63:
        return;
    L55:
        if (this.l == 0) goto L65;
        this.l = 0;
        r15 = r3.getCodeNoticeView();
        r16 = com.yy.base.ani.g.b(r15, "alpha", new float[]{1.0f, 0.0f});
        r16.setDuration(500);
        r16.setInterpolator(new AccelerateInterpolator());
        r18 = new f(r15);
        goto L34
    L65:
        return;
    L47:
        if (r19 >= 50001) goto L49;
        r20 = true;
        goto L50
    L38:
        if (this.l == 1) goto L61;
        this.l = 1;
        YYTextView r26 = r3.getCodeNoticeView();
        k1.c r27 = new k1.c(p.a(R.drawable.icon_login_tip));
        SpannableStringBuilder r28 = k1.a(new k1.b[]{new k1.c(r26.getContext().getString(R.string.login_attention_code_from_whatsapp), r26.getContext().getResources().getColor(R.color.login_code_tip_color)), r27});
        ObjectAnimator r29 = com.yy.base.ani.g.b(r26, "alpha", new float[]{0.0f, 1.0f});
        r29.setDuration(500);
        r29.setInterpolator(new AccelerateInterpolator());
        r29.start();
        r26.setVisibility(0);
        r26.setText(r28);
        l0(r3);
        r12 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "wa_detail_show");
        r13 = r3.getPhoneNumFull();
        if (r13 != null) goto L42;
    L61:
        return;
    L18:
        if (r6.length() == 0) goto L21;
        r7 = false;
        goto L22
    L57:
        return;
    L11:
        if (r4.zO() != 8) goto L13;
        r5 = true;
        goto L14
    L5:
        r2 = null;
        goto L6
    }

    private static final void h0(YYTextView r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r2, "animation");
        if (Intrinsics.c(r2.getAnimatedValue(), Float.valueOf(0.0f)) == false) goto L6;
        r1.setVisibility(4);
        return;
    }

    private static final void i0(YYTextView r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r2, "animation");
        if (Intrinsics.c(r2.getAnimatedValue(), Float.valueOf(0.0f)) == false) goto L6;
        r1.setVisibility(4);
        return;
    }

    private final void j0(Message r4) {
        Object r5 = r4.obj;
        if ((r5 instanceof com.yy.hiyo.login.b) == false) goto L5;
        com.yy.hiyo.login.b r6 = (com.yy.hiyo.login.b) r5;
    L6:
        boolean r1 = false;
        if (r6 != null) goto L9;
    L11:
        boolean r7 = false;
    L12:
        if (r7 == false) goto L21;
        String r8 = this.m;
        if (r8 != null) goto L16;
    L17:
        r1 = true;
    L18:
        if (r1 == true) goto L22;
        d1.u("key_has_login_whatsapp", true);
        return;
    L22:
        return;
    L16:
        if (r8.length() != 0) goto L18;
    L21:
        return;
    L9:
        if (r6.zO() != 8) goto L11;
        r7 = true;
        goto L12
    L5:
        r6 = null;
        goto L6
    }

    private final void k0(Message r3) {
        this.l = 0;
        Object r4 = r3.obj;
        if ((r4 instanceof com.yy.hiyo.login.request.a) == false) goto L5;
        com.yy.hiyo.login.request.a r5 = (com.yy.hiyo.login.request.a) r4;
    L6:
        if (r5 == null) goto L9;
        r5.a(this.m, new d(this));
        return;
    L9:
        return;
    L5:
        r5 = null;
        goto L6
    }

    private final void l0(PhoneLoginWindow r2) {
        if (this.p != null) goto L5;
        this.p = new e(this, r2);
    L5:
        r2.getCodeNoticeView().setOnClickListener(this.p);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        int r0 = r3.what;
        if (r0 != l.d) goto L6;
        c0(r3);
        return;
    L6:
        if (r0 != l.e) goto L9;
        j0(r3);
        return;
    L9:
        if (r0 != l.f) goto L12;
        k0(r3);
        return;
    L12:
        if (r0 != l.g) goto L18;
        g0(r3);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        int r3 = r2.what;
        if (r3 != l.i) goto L7;
        return this.m;
    L7:
        if (r3 == l.h) goto L9;
        return null;
    L9:
        return Boolean.valueOf(this.n);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
    }
}
