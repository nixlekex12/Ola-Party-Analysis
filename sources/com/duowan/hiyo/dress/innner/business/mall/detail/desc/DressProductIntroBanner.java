package com.duowan.hiyo.dress.innner.business.mall.detail.desc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.viewpager.widget.PagerAdapter;
import com.duowan.hiyo.dress.databinding.z0;
import com.live.party.R;
import com.yy.appbase.ui.widget.MoveSpotLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import java.util.List;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressProductIntroBanner extends YYFrameLayout {

    @NotNull
    private final z0 a;

    @NotNull
    private final c b;

    @Nullable
    private List<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a> c;

    @Nullable
    private Runnable d;
    private int f;

    @NotNull
    private final j g;

    @JvmOverloads
    public DressProductIntroBanner(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        z0 r7 = z0.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…foBannerBinding::inflate)");
        this.a = r7;
        c r0 = new c(r4);
        this.b = r0;
        this.g = k.b(new DressProductIntroBanner$onPageChangeListener$2(this));
        r7.b.setAdapter(r0);
        r7.b.addOnPageChangeListener(getOnPageChangeListener());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = z0.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void Cc(DressProductIntroBanner r0, List r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.Bc(r1, r2);
    }

    public static /* synthetic */ void gc(DressProductIntroBanner r0) {
        uc(r0);
    }

    private final DressProductIntroBanner$onPageChangeListener$2.a getOnPageChangeListener() {
        return (DressProductIntroBanner$onPageChangeListener$2.a) this.g.getValue();
    }

    public static final /* synthetic */ void hc(DressProductIntroBanner r0) {
        r0.qc();
    }

    public static final /* synthetic */ Runnable jc(DressProductIntroBanner r0) {
        return r0.d;
    }

    public static final /* synthetic */ z0 lc(DressProductIntroBanner r0) {
        return r0.a;
    }

    public static final /* synthetic */ void mc(DressProductIntroBanner r0) {
        r0.xc();
    }

    public static final /* synthetic */ void pc(DressProductIntroBanner r0, int r1) {
        r0.f = r1;
    }

    private final void qc() {
        Runnable r0 = new b(this);
        this.d = r0;
        u.X(r0, 5000);
    }

    private static final void uc(DressProductIntroBanner r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        PagerAdapter r0 = r3.a.b.getAdapter();
        if (r0 == null) goto L5;
        int r1 = r0.getCount();
    L7:
        if (r1 <= 1) goto L14;
        int r2 = r3.f;
        if (r1 <= r2) goto L15;
        int r4 = (r2 + 1) % r1;
        r3.a.b.setCurrentItem(r4, true);
        Runnable r5 = r3.d;
        if (r5 == null) goto L16;
        u.X(r5, 5000);
        return;
    L16:
        return;
    L15:
        return;
    L14:
        return;
    L5:
        r1 = 0;
        goto L7
    }

    private final void wc(boolean r2) {
        this.a.b.q(r2);
        if (r2 == false) goto L5;
        MoveSpotLayout r3 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.vpProductIntroBannerSpot");
        com.yy.weight.extensions.k.Y(r3);
        return;
    L5:
        MoveSpotLayout r4 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.vpProductIntroBannerSpot");
        com.yy.weight.extensions.k.J(r4);
    }

    private final void xc() {
        Runnable r0 = this.d;
        if (r0 == null) goto L5;
        u.Y(r0);
    L5:
        this.d = null;
    }

    public final void Ac(int r2, boolean r3) {
        this.a.b.setCurrentItem(r2, r3);
    }

    public final void Bc(@Nullable List<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a> r5, boolean r6) {
        this.c = r5;
        this.b.e(r5);
        MoveSpotLayout r0 = this.a.c;
        List<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a> r1 = this.c;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.size();
    L6:
        r0.T(r3, this.a.b.getCurrentItem());
        this.a.c.setSmoothSpotSelectRes(R.drawable.bg_dress_intro_banner_selected);
        this.a.c.setSmoothSpotNormalRes(R.drawable.bg_dress_intro_banner_unselect);
        this.f = 0;
        wc(r6);
        if (r6 == false) goto L12;
        if (r5 == null) goto L10;
        r2 = r5.size();
    L10:
        if (r2 <= 0) goto L12;
        qc();
        return;
    L12:
        xc();
        return;
    L5:
        r3 = 0;
        goto L6
    }

    public final void destroy() {
        this.a.b.removeOnPageChangeListener(getOnPageChangeListener());
        this.b.destroy();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xc();
    }
}
