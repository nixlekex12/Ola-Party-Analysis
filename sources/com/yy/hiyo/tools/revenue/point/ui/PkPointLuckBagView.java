package com.yy.hiyo.tools.revenue.point.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.mvp.base.x;
import com.yy.hiyo.tools.revenue.point.GrabReward;
import com.yy.hiyo.tools.revenue.point.PkLuckBagDefend;
import com.yy.hiyo.tools.revenue.point.PkLuckBagVipUser;
import com.yy.hiyo.tools.revenue.point.PkPointContext;
import com.yy.hiyo.tools.revenue.report.ReportTrack;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PkPointLuckBagView extends YYFrameLayout {

    @NotNull
    private final RecycleImageView a;

    @NotNull
    private final RecycleImageView b;

    @NotNull
    private final YYPlaceHolderView c;

    @NotNull
    private final YYTextView d;
    public View f;

    @JvmOverloads
    public PkPointLuckBagView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkPointLuckBagView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View.inflate(r2, R.layout.pk_point_luck_bag, this);
        View r5 = findViewById(R.id.vipAvatar);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.vipAvatar)");
        this.a = (RecycleImageView) r5;
        View r6 = findViewById(R.id.avatarAnimBg);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.avatarAnimBg)");
        RecycleImageView r7 = (RecycleImageView) r6;
        this.b = r7;
        View r8 = findViewById(R.id.snowHolder);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.snowHolder)");
        this.c = (YYPlaceHolderView) r8;
        View r9 = findViewById(R.id.vipName);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.vipName)");
        this.d = (YYTextView) r9;
        setOnClickListener(new e());
        DyResLoader r10 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r11 = com.yy.hiyo.tools.revenue.a.w;
        Intrinsics.checkNotNullExpressionValue(r11, "pk_point_vip_avatar_anim");
        r10.f(r7, r11);
    }

    public /* synthetic */ PkPointLuckBagView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void Ac() {
        com.yy.base.logger.m.l("PkPointLuckBagView", "stopLuckBag", new Object[0]);
        ViewCompat.e(this).b(0.0f).r(new f(this)).o();
        this.b.clearAnimation();
    }

    private static final void Bc(PkPointLuckBagView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.getParent() != null) goto L5;
        return;
    L5:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    public static /* synthetic */ void gc(PkPointLuckBagView r0, com.yy.hiyo.tools.revenue.point.f r1, com.yy.hiyo.tools.revenue.point.c r2, View r3) {
        wc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void hc(PkPointLuckBagSnowFallView r0, PkPointLuckBagView r1, com.yy.hiyo.tools.revenue.point.f r2, Map r3) {
        xc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void jc(View r0) {
        mc(r0);
    }

    public static /* synthetic */ void lc(PkPointLuckBagView r0) {
        Bc(r0);
    }

    private static final void mc(View r0) {
    }

    public static final /* synthetic */ void pc(PkPointLuckBagView r0) {
        r0.Ac();
    }

    private static final void wc(PkPointLuckBagView r6, com.yy.hiyo.tools.revenue.point.f r7, com.yy.hiyo.tools.revenue.point.c r8, View r9) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$viewModel");
        Intrinsics.checkNotNullParameter(r8, "$collector");
        r6.Ac();
        com.yy.hiyo.mvp.base.h r10 = r7.getMvpContext();
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.point.PkPointContext");
        com.yy.hiyo.tools.revenue.point.a r11 = ((PkPointContext) r10).h();
        ReportTrack r0 = ReportTrack.a;
        if ((r8.X0() instanceof PkLuckBagDefend) == false) goto L5;
        String r12 = "2";
    L6:
        r0.c(r12, r11.c(), r11.b(), r11.a());
        return;
    L5:
        r12 = "1";
        goto L6
    }

    private static final void xc(PkPointLuckBagSnowFallView r4, PkPointLuckBagView r5, com.yy.hiyo.tools.revenue.point.f r6, Map r7) {
        Intrinsics.checkNotNullParameter(r4, "$snowFall");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$viewModel");
        com.yy.base.logger.m.l("PkPointLuckBagView", "collectResult " + r7.values(), new Object[0]);
        r4.stop();
        if (r4.getParent() == null) goto L14;
        if ((r4.getParent() instanceof ViewGroup) == false) goto L14;
        ViewParent r0 = r4.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r4);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L14;
        throw e;
    L14:
        if (r7.isEmpty() == false) goto L16;
        com.yy.base.logger.m.w("PkPointLuckBagView", "collectResult reward empty", new Object[0]);
        r5.Ac();
        return;
    L16:
        Intrinsics.checkNotNullExpressionValue(r7, "it");
        r5.qc(r6, r7);
    }

    @NotNull
    public final View getGiftIcon() {
        View r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("giftIcon");
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void qc(@NotNull final com.yy.hiyo.tools.revenue.point.f r12, @NotNull final Map<String, ? extends List<GrabReward>> r13) {
        Intrinsics.checkNotNullParameter(r12, "viewModel");
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.DATA);
        com.yy.base.logger.m.l("PkPointLuckBagView", "showLuckBagGrabResult " + kotlin.collections.r.r0(r13.values(), null, null, null, 0, null, null, 63, null), new Object[0]);
        View r0 = findViewById(R.id.grabTips);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById<View>(R.id.grabTips)");
        com.yy.weight.extensions.k.E(r0);
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        PkPointGiftResultView r1 = new PkPointGiftResultView(r3, null, 0, 6, null);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, -1);
        r2.topMargin = w0.d(78);
        r2.gravity = 17;
        addView(r1, r2);
        PkPointGiftResultView.jc(r1, r12, getGiftIcon(), r13, null, new PkPointLuckBagView$showLuckBagGrabResult$1(this, r13, r12), 8, null);
    }

    public final void setGiftIcon(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void setVipUser(@NotNull PkLuckBagVipUser r11) {
        Intrinsics.checkNotNullParameter(r11, "vipUser");
        com.yy.weight.extensions.k.t(this.a, r11.getAvatar(), R.drawable.icon_avatar_default_male);
        RotateAnimation r0 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        r0.setDuration(8000);
        r0.setRepeatCount(-1);
        r0.setFillAfter(true);
        this.b.startAnimation(r0);
        ((TextView) findViewById(R.id.grabTips)).setText(x0.l(R.string.short_tips_pk_point_grab_luck_bag, new Object[]{r11.getName()}));
    }

    public final void uc(@NotNull final com.yy.hiyo.tools.revenue.point.f r10, int r11, @NotNull final com.yy.hiyo.tools.revenue.point.c r12) {
        Intrinsics.checkNotNullParameter(r10, "viewModel");
        Intrinsics.checkNotNullParameter(r12, "collector");
        com.yy.base.logger.m.l("PkPointLuckBagView", "startLuckBagAnim", new Object[0]);
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        final PkPointLuckBagSnowFallView r0 = new PkPointLuckBagSnowFallView(r4, null, 0, 6, null);
        this.c.c(r0);
        findViewById(R.id.closeBtn).setOnClickListener(new g(this, r10, r12));
        x r1 = x.c.a(this);
        r1.E0(Lifecycle.Event.ON_RESUME);
        r12.Z0().j(r1, new h(r0, this, r10));
        r0.qc(r11, new PkPointLuckBagView$startLuckBagAnim$3(r12, r1));
    }
}
