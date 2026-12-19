package com.duowan.hiyo.dress.innner.business.mall.detail.banner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.duowan.hiyo.dress.databinding.y0;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.weight.extensions.k;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.BannerItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class MallProductBannerAdapter extends PagerAdapter {

    @NotNull
    private final Context h;

    @NotNull
    private final Function1<BannerItem, Unit> i;

    @Nullable
    private List<BannerItem> j;

    @NotNull
    private final Map<BannerItem, y0> k;

    /* JADX WARN: Multi-variable type inference failed */
    public MallProductBannerAdapter(@NotNull Context r2, @NotNull Function1<? super BannerItem, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.h = r2;
        this.i = r3;
        this.k = new LinkedHashMap();
    }

    public static final /* synthetic */ Function1 b(MallProductBannerAdapter r0) {
        return r0.i;
    }

    private final y0 d(BannerItem r5) {
        if (r5 != null) goto L5;
        y0 r6 = y0.c(LayoutInflater.from(this.h), null, false);
        Intrinsics.checkNotNullExpressionValue(r6, "{\n            LayoutDres…e\n            )\n        }");
        return r6;
    L5:
        Map<BannerItem, y0> r2 = this.k;
        y0 r3 = r2.get(r5);
        if (r3 != null) goto L9;
        r3 = y0.c(LayoutInflater.from(this.h), null, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n               …, false\n                )");
        r2.put(r5, r3);
    L9:
        return r3;
    }

    static /* synthetic */ y0 e(MallProductBannerAdapter r0, BannerItem r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = null;
    L6:
        return r0.d(r1);
    }

    @Nullable
    public final BannerItem c(int r2) {
        List<BannerItem> r0 = this.j;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        if (r0.size() <= r2) goto L10;
        List<BannerItem> r1 = this.j;
        Intrinsics.e(r1);
        return r1.get(r2);
    L10:
        return null;
    L8:
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "object");
    }

    public final void f(@Nullable List<BannerItem> r1) {
        this.j = r1;
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<BannerItem> r0 = this.j;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r12, int r13) {
        Intrinsics.checkNotNullParameter(r12, "container");
        List<BannerItem> r0 = this.j;
        Integer r1 = null;
        if (r0 != null) goto L6;
        YYLinearLayout r14 = e(this, null, 1, null).b();
        Intrinsics.checkNotNullExpressionValue(r14, "getItemHolder().root");
        return r14;
    L6:
        Intrinsics.e(r0);
        final BannerItem r15 = r0.get(r13);
        y0 r2 = d(r15);
        YYLinearLayout r3 = r2.b();
        Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.root");
        r2.c.setText(r15.title);
        g.C(r2.b, r15.pic_url, 330, 110);
        StringBuilder r4 = new StringBuilder();
        r4.append("instantiateItem ");
        List<BannerItem> r5 = this.j;
        if (r5 == null) goto L9;
        r1 = Integer.valueOf(r5.size());
    L9:
        r4.append(r1);
        r4.append(", ");
        r4.append(r15);
        m.b("FTDress.MallProductBannerAdapter", r4.toString(), new Object[0]);
        k.k(r2.b, 0, new AnonymousClass1(this, r15), 1, null);
        if (r3.getParent() != null) goto L12;
    L20:
        r12.addView(r3);
        return r3;
    L12:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L20;
        ViewParent r16 = r3.getParent();     // Catch: Exception -> L15
        Intrinsics.f(r16, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L15
        ((ViewGroup) r16).removeView(r3);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L20;
        throw e;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "target");
        return Intrinsics.c(r2, r3);
    }
}
