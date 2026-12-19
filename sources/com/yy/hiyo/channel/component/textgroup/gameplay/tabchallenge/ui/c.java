package com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.f;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.z;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeLv;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeResultMsg;
import com.yy.hiyo.channel.databinding.e;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends YYConstraintLayout {

    @NotNull
    private final e d;

    public c(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        e r7 = e.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = e.c(r8, this, true);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r3(@NotNull ChallengeResultMsg r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        ViewGroup.LayoutParams r0 = getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0;
        r1.topMargin = f.o;
        setLayoutParams(r1);
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, this, "");
        ChallengeLv r3 = r9.getChallengeLv();
        if (r3 == null) goto L5;
        this.d.c.setBackgroundResource(r3.getBannerTopIcon());
        this.d.d.setImageResource(r3.getBannerIcon());
    L5:
        UserInfoKS r10 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r9.getWinnerUid());
        Intrinsics.checkNotNullExpressionValue(r10, "serviceOf<IUserInfoService>().getUserInfo(it)");
        YYTextView r4 = this.d.f;
        String r5 = null;
        if (r4 == null) goto L13;
        Object[] r6 = new Object[1];
        if (r10 == null) goto L11;
        String r7 = r10.nick;
    L12:
        r6[0] = z.a(r7);
        r4.setText(x0.l(R.string.short_tips_clg_banner, r6));
        goto L13
    L11:
        r7 = null;
    L13:
        CircleImageView r8 = this.d.b;
        StringBuilder r11 = new StringBuilder();
        if (r10 == null) goto L16;
        r5 = r10.avatar;
    L16:
        r11.append(r5);
        r11.append(x1.s(75));
        g.S(r8, r11.toString(), R.drawable.icon_default_photo, R.drawable.icon_default_photo);
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        ObjectAnimator r12 = com.yy.base.ani.g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{0.0f, 1.0f}), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{0.0f, -f.e})});
        Intrinsics.checkNotNullExpressionValue(r12, "ofPropertyValuesHolder(t…OLUTION_40_DP.toFloat()))");
        ObjectAnimator r13 = com.yy.base.ani.g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r13, "ofPropertyValuesHolder(t…loat(View.ALPHA, 0f, 1f))");
        ObjectAnimator r14 = com.yy.base.ani.g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f})});
        Intrinsics.checkNotNullExpressionValue(r14, "ofPropertyValuesHolder(t…loat(View.ALPHA, 1f, 0f))");
        r13.setDuration(1000);
        r14.setDuration(1000);
        r14.setStartDelay(1000);
        r12.setDuration(1000);
        r2.play(r13).with(r12).before(r14);
        r2.start();
        setVisibility(0);
    }
}
