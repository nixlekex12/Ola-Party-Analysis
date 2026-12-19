package com.yy.hiyo.tools.revenue.calculator.rank;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.tools.revenue.databinding.a0;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class CalculatorRankPanelNew extends YYConstraintLayout implements d {

    @Nullable
    private c d;

    @Nullable
    private l.f f;

    @NotNull
    private final j g;
    private final boolean h;

    @NotNull
    private final j i;
    private long j;
    private boolean k;

    @Nullable
    private com.yy.hiyo.tools.revenue.calculator.rank.help.a l;

    @NotNull
    private final a0 m;

    public CalculatorRankPanelNew(@NotNull final Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6);
        this.g = k.b(new CalculatorRankPanelNew$mCalculatorRankPanel$2(r6));
        this.i = k.b(new CalculatorRankPanelNew$mAdapter$2(r6));
        a0 r0 = a0.c(LayoutInflater.from(r6), this, true);
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(LayoutInflater.from(context), this, true)");
        this.m = r0;
        getMCalculatorRankPanel().setShowAnim(getMCalculatorRankPanel().createBottomShowAnimation());
        getMCalculatorRankPanel().setHideAnim(getMCalculatorRankPanel().createBottomHideAnimation());
        getMCalculatorRankPanel().setListener(this.f);
        r0.g.setOnClickListener(new e(this, r6));
        FontUtils.d(r0.n, FontUtils.b(FontUtils.FontType.HagoNumber));
        r0.h.setLayoutManager(new LinearLayoutManager(r6, 1, false));
        r0.h.setAdapter(getMAdapter());
        DyResLoader r7 = DyResLoader.a;
        RecycleImageView r1 = r0.j;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.tools.revenue.a.a;
        Intrinsics.checkNotNullExpressionValue(r2, "bg_calculator_top");
        r7.f(r1, r2);
    }

    private final h getMAdapter() {
        return (h) this.i.getValue();
    }

    private final l getMCalculatorRankPanel() {
        return (l) this.g.getValue();
    }

    public static /* synthetic */ void r3(CalculatorRankPanelNew r0, Context r1, View r2) {
        s3(r0, r1, r2);
    }

    private static final void s3(CalculatorRankPanelNew r2, Context r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$context");
        com.yy.base.featurelog.d.b("FTCalculator", "CalculatorRankPanel 点击help", new Object[0]);
        if (r2.l != null) goto L5;
        r2.l = new com.yy.hiyo.tools.revenue.calculator.rank.help.a(r3, r2.h, r2.k ? 1 : 0);
    L5:
        com.yy.hiyo.tools.revenue.calculator.rank.help.a r5 = r2.l;
        if (r5 != null) goto L8;
    L18:
        r2.addView(r2.l, new ConstraintLayout.LayoutParams(-1, r2.getHeight()));
        c r6 = r2.d;
        if (r6 == null) goto L24;
        RoomTrack r7 = RoomTrack.INSTANCE;
        Intrinsics.e(r6);
        r7.calculatorRankHelpClick(r6.getRoomId());
        return;
    L24:
        return;
    L8:
        if (r5.getParent() == null) goto L18;
        if ((r5.getParent() instanceof ViewGroup) == false) goto L18;
        ViewParent r8 = r5.getParent();     // Catch: Exception -> L13
        Intrinsics.f(r8, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L13
        ((ViewGroup) r8).removeView(r5);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void Gb(@Nullable DefaultWindow r3, long r4, @Nullable String r6, boolean r7) {
        com.yy.base.featurelog.d.b("FTVoiceRoom", "CalculatorRankPanel show", new Object[0]);
        this.k = r7;
        if (r3 == null) goto L9;
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -2);
        r8.addRule(12);
        getMCalculatorRankPanel().setContent(this, r8);
        r3.getPanelLayer().xc(getMCalculatorRankPanel(), true);
        UserInfoKS r5 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "serviceOf<IUserInfoService>().getUserInfo(uid)");
        float r9 = 50;
        com.yy.base.imageloader.g.C(this.m.b, r5.avatar, w0.d(r9), w0.d(r9));
        this.m.d.setText(r5.nick);
        if (r7 == false) goto L7;
        DyResLoader r10 = DyResLoader.a;
        RecycleImageView r11 = this.m.j;
        com.yy.hiyo.dyres.inner.d r12 = com.yy.hiyo.tools.revenue.a.c;
        Intrinsics.checkNotNullExpressionValue(r12, "bg_people_top");
        r10.f(r11, r12);
        this.m.l.setImageResource(R.drawable.icon_calculator_send_num);
        this.m.m.setText(x0.k(R.string.tips_total_send_people_num));
        return;
    L7:
        this.m.l.setImageResource(R.drawable.ic_charm_value);
        this.m.m.setText(x0.k(R.string.tips_total_calculator_num));
        DyResLoader r13 = DyResLoader.a;
        RecycleImageView r14 = this.m.j;
        com.yy.hiyo.dyres.inner.d r15 = com.yy.hiyo.tools.revenue.a.a;
        Intrinsics.checkNotNullExpressionValue(r15, "bg_calculator_top");
        r13.f(r14, r15);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void I3(@Nullable List<? extends a> r4) {
        com.yy.base.featurelog.d.b("FTCalculator", "CalculatorRankPanel showList", new Object[0]);
        this.m.i.hideAllStatus();
        getMAdapter().setData(r4);
        YYTextView r5 = this.m.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.peopleNumTv");
        com.yy.weight.extensions.k.Y(r5);
        c r6 = this.d;
        if (r6 == null) goto L6;
        RoomTrack r0 = RoomTrack.INSTANCE;
        Intrinsics.e(r6);
        r0.calculatorRankShow(r6.getRoomId(), "1", String.valueOf(this.j));
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void bc(long r2) {
        this.j = r2;
        this.m.n.setText(String.valueOf(r2));
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void e9() {
        com.yy.base.featurelog.d.b("FTCalculator", "CalculatorRankPanel showEmpty", new Object[0]);
        this.m.i.showNoData(R.drawable.icon_default_no_data, new SpannableString(x0.k(R.string.tips_calculator_rank_empty)));
        YYTextView r0 = this.m.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.peopleNumTv");
        com.yy.weight.extensions.k.E(r0);
        c r1 = this.d;
        if (r1 == null) goto L6;
        RoomTrack r2 = RoomTrack.INSTANCE;
        Intrinsics.e(r1);
        r2.calculatorRankShow(r1.getRoomId(), "0", String.valueOf(this.j));
        return;
    }

    @NotNull
    public View getPanel() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void setPanelListener(@NotNull l.f r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.f = r2;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((c) r1);
    }

    public void setPresenter(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.d = r2;
        getMAdapter().t(r2);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void showError() {
        com.yy.base.featurelog.d.b("FTCalculator", "CalculatorRankPanel showError", new Object[0]);
        this.m.i.showError(0, x0.k(R.string.tips_loading_fail));
        YYTextView r0 = this.m.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.peopleNumTv");
        com.yy.weight.extensions.k.E(r0);
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void t(@NotNull DefaultWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "window");
        r3.getPanelLayer().jc(getMCalculatorRankPanel(), true);
        com.yy.hiyo.tools.revenue.calculator.rank.help.a r4 = this.l;
        if (r4 == null) goto L6;
        r4.destroy();
        return;
    }
}
