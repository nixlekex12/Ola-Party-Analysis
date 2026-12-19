package com.yy.hiyo.channel.component.barrage.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.f;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.i0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.UserTagSource;
import com.yy.hiyo.channel.base.service.k;
import com.yy.hiyo.channel.base.widget.NinePatchImageView;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.hiyo.channel.component.barrage.h;
import com.yy.hiyo.channel.databinding.k1;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.weight.image.CircleImageView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends com.yy.hiyo.channel.component.barrage.ui.a<com.yy.hiyo.channel.base.bean.barrage.c> implements View.OnClickListener {

    @NotNull
    public static final a l = null;

    @NotNull
    private final k1 h;
    private long i;
    private int j;
    private final int k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            c r4 = this.a;
            if (r4.getParent() != null) goto L5;
            return;
        L5:
            if ((r4.getParent() instanceof ViewGroup) == false) goto L16;
            ViewParent r0 = r4.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r4);     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (g.f == false) goto L18;
            throw e;
        L18:
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.barrage.ui.c$c, reason: collision with other inner class name */
    public static final class C1250c implements t {
        final /* synthetic */ c a;

        C1250c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            if ((!r3.isEmpty()) == false) goto L6;
            c.s3(this.a, r3.get(0));
            return;
        }
    }

    static {
        l = new a(null);
    }

    public c(@NotNull Context r4, @NotNull ViewGroup r5, @NotNull h r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "layer");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        k1 r9 = k1.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…OldStyleBinding::inflate)");
        this.h = r9;
        this.i = 1200;
        this.k = a1.f().m();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = k1.c(r10, this, true);
        goto L7
    }

    private final ObjectAnimator getStartEnterAnim() {
        float r0 = this.j;
        float r1 = this.k;
        if (e0.i() == false) goto L5;
        r0 = -this.j;
        r1 = -this.k;
    L5:
        ObjectAnimator r2 = ObjectAnimator.ofPropertyValuesHolder(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{r1, -r0})});
        Intrinsics.checkNotNullExpressionValue(r2, "ofPropertyValuesHolder(\n… start, -trans)\n        )");
        r2.setInterpolator(new LinearInterpolator());
        r2.setDuration(((long) (this.k + this.j)) * 3);
        r2.addListener(new b(this));
        return r2;
    }

    public static final /* synthetic */ void s3(c r0, UserInfoKS r1) {
        r0.t3(r1);
    }

    private final void t3(UserInfoKS r3) {
        this.h.g.setText(r3.nick);
        com.yy.base.imageloader.g.Q(this.h.b, r3.avatar);
    }

    @Override // com.yy.hiyo.channel.component.barrage.ui.a, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r5) {
        k r6 = getMCallback().u();
        Boolean r0 = null;
        if (r6 == null) goto L9;
        androidx.lifecycle.t<com.yy.hiyo.channel.base.bean.video.a> r7 = r6.e(null, false);
        if (r7 == null) goto L9;
        com.yy.hiyo.channel.base.bean.video.a r8 = r7.f();
        if (r8 == null) goto L9;
        r0 = Boolean.valueOf(r8.a());
    L9:
        Boolean r9 = Boolean.TRUE;
        if (Intrinsics.c(r0, r9) == true) goto L20;
        com.yy.hiyo.channel.base.bean.barrage.c r1 = getMData();
        if (r1 == null) goto L20;
        String r2 = r1.g();
        if (r2 == null) goto L20;
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L20;
        i0 r4 = (i0) r3.U(i0.class);
        if (r4 == null) goto L20;
        r4.nO(r2);
    L20:
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("60070400").p("event", "send_barrage_click");
        if (Intrinsics.c(r0, r9) == false) goto L23;
        String r11 = "1";
    L24:
        i.O(r10.p("is_noble", r11));
        return;
    L23:
        r11 = "2";
        goto L24
    }

    @Override // com.yy.hiyo.channel.component.barrage.ui.a
    public long r3() {
        getMLayer().addView(this);
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 == null) goto L10;
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        r1.topMargin = getMCallback().getMarginTop();
        setLayoutParams(r1);
        ObjectAnimator r2 = getStartEnterAnim();
        if (r2 == null) goto L8;
        r2.start();
    L8:
        return this.i;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    @Override // com.yy.hiyo.channel.component.barrage.ui.a
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.base.bean.barrage.a r1) {
        setData((com.yy.hiyo.channel.base.bean.barrage.c) r1);
    }

    public void setData(@NotNull com.yy.hiyo.channel.base.bean.barrage.c r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        super.setData(r11);
        int r0 = (int) ((this.h.f.getPaint().measureText(String.valueOf(r11.i())) + f.k) + (r11.o().size() * w0.d(64)));
        setLayoutParams(new ViewGroup.LayoutParams(r0, -2));
        int r3 = 0;
        if (r11.h().length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        this.h.f.setTextColor(com.yy.base.utils.i.f(r11.h(), -1));
        this.h.g.setTextColor(com.yy.base.utils.i.f(r11.h(), -1315861));
        this.h.d.setTextColor(com.yy.base.utils.i.f(r11.h(), -1315861));
    L9:
        if (r11.f().length() <= 0) goto L11;
        boolean r2 = true;
    L12:
        if (r2 == false) goto L22;
        NinePatchImageView r4 = this.h.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.barrageBgImg");
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        if (r5 == null) goto L21;
        ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) r5;
        ((ViewGroup.MarginLayoutParams) r6).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) r6).bottomMargin = 0;
        r4.setLayoutParams(r6);
        CircleImageView r7 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.avatar");
        ViewGroup.LayoutParams r8 = r7.getLayoutParams();
        if (r8 == null) goto L19;
        ConstraintLayout.LayoutParams r9 = (ConstraintLayout.LayoutParams) r8;
        r9.setMarginStart(f.r);
        r7.setLayoutParams(r9);
        this.h.c.q(r11.f(), R.drawable.bg_66000000_15);
        goto L22
    L19:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L21:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L22:
        UserTagsLayout r10 = this.h.h;
        r10.setClickSource(UserTagSource.DAN_MU);
        if ((!r11.o().isEmpty()) == true) goto L26;
        r3 = 8;
    L26:
        r10.setVisibility(r3);
        r10.t(r11.o(), UserTagLocation.LOCATION_NONE.getLocation(), r11.c(), w0.d(18));
        this.h.f.setText(EmojiManager.INSTANCE.getExpressionString(String.valueOf(r11.i())));
        int r12 = Math.max(r0, this.k);
        this.j = r12;
        this.i = (((long) r12) * 3) + ((long) 500);
        this.h.b.setOnClickListener(this);
        this.h.f.setOnClickListener(this);
        this.h.g.setOnClickListener(this);
        g0 r13 = (g0) ServiceManagerProxy.getService(g0.class);
        UserInfoKS r14 = r13.u3(r11.c());
        Intrinsics.checkNotNullExpressionValue(r14, "service.getUserInfo(data.sender)");
        t3(r14);
        r13.EB(r11.c(), new C1250c(this));
        return;
    L11:
        r2 = false;
        goto L12
    L5:
        r1 = false;
        goto L6
    }
}
