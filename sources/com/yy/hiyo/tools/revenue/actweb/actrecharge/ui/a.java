package com.yy.hiyo.tools.revenue.actweb.actrecharge.ui;

import android.content.Context;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.data.o;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.tools.revenue.actweb.c;
import com.yy.hiyo.tools.revenue.actweb.f;
import com.yy.hiyo.tools.revenue.actweb.ui.BaseWebActPanel;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends BaseWebActPanel {
    public a(@NotNull Context r2, @NotNull c r3, @NotNull ViewPager.OnPageChangeListener r4, @NotNull l.f r5, boolean r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "callbacks");
        Intrinsics.checkNotNullParameter(r4, "onPageChangeListener");
        Intrinsics.checkNotNullParameter(r5, "listener");
        super(r2, r3, r4, r5, r6, r7);
        getBinding().b().setBackgroundResource(R.drawable.bg_1e1e27_10dp);
        getBinding().c.setPadding(0, 0, 0, 0);
        YYImageView r8 = getBinding().b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.expandBtn");
        k.E(r8);
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.ui.BaseWebActPanel
    public void B3() {
        super.B3();
        if ((getCurrentTab() instanceof f) == false) goto L6;
        com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        o r1 = getCurrentTab();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.actweb.ImgTitlePageEntity");
        String r2 = ((f) r1).a();
        o r3 = getCurrentTab();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.tools.revenue.actweb.ImgTitlePageEntity");
        r0.H0(r2, ((f) r3).b());
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.ui.BaseWebActPanel, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.ui.BaseWebActPanel
    public void v3() {
        setTabAdapter(new com.yy.hiyo.tools.revenue.actweb.actrecharge.b(getTabs()));
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.ui.BaseWebActPanel
    public void w3() {
        setHalfScreenH((int) (((double) w0.f()) * 0.8d));
    }
}
