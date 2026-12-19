package com.yy.hiyo.tools.revenue.calculator.rank;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.tools.revenue.databinding.p;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FloatGameRankPanel extends YYConstraintLayout implements d {

    @NotNull
    private final j d;

    @NotNull
    private p f;

    @NotNull
    private final String[] g;

    public FloatGameRankPanel(@NotNull final Context r7) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7);
        this.d = k.b(new FloatGameRankPanel$panel$2(r7));
        p r0 = p.c(LayoutInflater.from(r7), this, true);
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(LayoutInflater.from(context), this, true)");
        this.f = r0;
        String[] r1 = {"{[img1]}"};
        this.g = r1;
        getPanel().setShowAnim(getPanel().createBottomShowAnimation());
        getPanel().setHideAnim(getPanel().createBottomHideAnimation());
        DyResLoader r2 = DyResLoader.a;
        RecycleImageView r3 = this.f.h;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.tools.revenue.a.b;
        Intrinsics.checkNotNullExpressionValue(r4, "bg_float_game_rank_top");
        r2.f(r3, r4);
        int r5 = 0;
        SpannableStringBuilder r6 = new SpannableStringBuilder(x0.l(R.string.tips_float_game_rules_content, new Object[]{r1[0]}));
        FontUtils.d(this.f.l, FontUtils.b(FontUtils.FontType.HagoNumber));
        Resources r8 = this.f.f.getResources();
        Intrinsics.checkNotNullExpressionValue(r8, "binding.ruleContentTv.resources");
        com.yy.weight.utils.f r9 = new com.yy.weight.utils.f(r7, r8);
        int r10 = r1.length;
    L3:
        if (r5 >= r10) goto L5;
        r9.l(r1[r5], r6, R.drawable.icon_calculator_float_game);
        r5 = r5 + 1;
        goto L3
    L5:
        setOnClickListener(new g());
        this.f.f.setText(r6);
    }

    private final l getPanel() {
        return (l) this.d.getValue();
    }

    public static /* synthetic */ void r3(View r0) {
        s3(r0);
    }

    private static final void s3(View r0) {
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void Gb(@Nullable DefaultWindow r2, long r3, @Nullable String r5, boolean r6) {
        if (r2 == null) goto L5;
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-1, -2);
        r7.addRule(12);
        getPanel().setContent(this, r7);
        r2.getPanelLayer().xc(getPanel(), true);
        UserInfoKS r4 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "serviceOf<IUserInfoService>().getUserInfo(uid)");
        float r8 = 50;
        com.yy.base.imageloader.g.C(this.f.b, r4.avatar, w0.d(r8), w0.d(r8));
        this.f.d.setText(r4.nick);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void I3(@Nullable List<a> r1) {
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void bc(long r2) {
        this.f.l.setText(String.valueOf(r2));
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void e9() {
    }

    @NotNull
    /* JADX INFO: renamed from: getPanel, reason: collision with other method in class */
    public View m805getPanel() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void setPanelListener(@Nullable l.f r1) {
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.a(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void showError() {
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.d
    public void t(@Nullable DefaultWindow r3) {
        if (r3 == null) goto L7;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L8;
        r4.jc(getPanel(), true);
        return;
    L8:
        return;
    }
}
