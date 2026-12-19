package com.duowan.hiyo.dress.innner.business.mall.detail.desc;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.globalmetadata.Resource;
import net.ihago.money.api.globalmetadata.ResourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c extends PagerAdapter {

    @NotNull
    private final Context h;

    @Nullable
    private List<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a> i;

    @NotNull
    private final Map<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a, YYFrameLayout> j;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ResourceType.values().length];
            r0[ResourceType.ResourceTypeSvga.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[ResourceType.ResourceTypeMp4.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[ResourceType.ResourceTypeWebp.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[ResourceType.ResourceTypePng.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[ResourceType.ResourceTypeJpg.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.h = r2;
        this.j = new LinkedHashMap();
    }

    private final YYFrameLayout b(com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a r4) {
        if (r4 == null) goto L9;
        Map<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a, YYFrameLayout> r0 = this.j;
        YYFrameLayout r1 = r0.get(r4);
        if (r1 != null) goto L8;
        r1 = new YYFrameLayout(this.h);
        r0.put(r4, r1);
    L8:
        return r1;
    L9:
        return new YYFrameLayout(this.h);
    }

    static /* synthetic */ YYFrameLayout c(c r0, com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = null;
    L6:
        return r0.b(r1);
    }

    private final void d(DressProductIntroMountView r4, Resource r5, int r6, int r7) {
        if (r5 != null) goto L4;
    L25:
        k.E(r4);
        return;
    L4:
        if (TextUtils.isEmpty(r5.resource_url) == true) goto L25;
        ResourceType r0 = r5.resource_type;
        if (r0 != null) goto L9;
        int r1 = -1;
    L11:
        if (r1 != 1) goto L13;
        String r8 = r5.resource_url;
        Intrinsics.checkNotNullExpressionValue(r8, "res.resource_url");
        r4.mc(r8);
        return;
    L13:
        if (r1 != 2) goto L15;
        String r9 = r5.resource_url;
        Intrinsics.checkNotNullExpressionValue(r9, "res.resource_url");
        r4.pc(r9);
        return;
    L15:
        if (r1 != 3) goto L17;
    L21:
        String r10 = r5.resource_url;
        Intrinsics.checkNotNullExpressionValue(r10, "res.resource_url");
        r4.lc(r10, r6, r7);
        return;
    L17:
        if (r1 == 4) goto L21;
        if (r1 == 5) goto L21;
        m.d("FTDress.DressProductIntroBannerAdapter", "setAnimResource error!", new Object[0]);
        return;
    L9:
        r1 = a.a[r0.ordinal()];
        goto L11
    }

    private final void f(com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a r10, YYFrameLayout r11) {
        RecycleImageView r1 = (RecycleImageView) r11.findViewById(R.id.iv_dress_product_intro_bg);
        if (r1 != null) goto L5;
        r1 = new RecycleImageView(this.h);
        r1.setId(R.id.iv_dress_product_intro_bg);
        r1.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r11.addView(r1);
    L5:
        DyResLoader.a.f(r1, r10.a());
        YYTextView r2 = (YYTextView) r11.findViewById(R.id.tv_dress_product_intro_mount_title);
        TextView r3 = r2;
        if (r2 != null) goto L8;
        TextView r4 = new YYTextView(this.h);
        r4.setId(R.id.tv_dress_product_intro_mount_title);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -2);
        r0.topMargin = CommonExtensionsKt.d(1).intValue();
        r0.gravity = 1;
        r4.setLayoutParams(r0);
        r4.setTextSize(12.0f);
        r4.setGravity(17);
        r4.setBackgroundResource(R.drawable.bg_dress_intro_tab_title);
        r4.setTextColor(x0.b(R.color.white));
        r4.setPadding(CommonExtensionsKt.d(20).intValue(), CommonExtensionsKt.d(3).intValue(), CommonExtensionsKt.d(20).intValue(), CommonExtensionsKt.d(3).intValue());
        r11.addView(r4);
        r3 = r4;
    L8:
        r3.setText(r10.j());
        DressProductIntroMountView r5 = (DressProductIntroMountView) r11.findViewById(R.id.v_dress_product_intro_mount);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(r10.h(), r10.g());
        r6.setMarginStart(r10.c());
        r6.topMargin = r10.d();
        if (r5 != null) goto L11;
        AttributeSet r8 = null;
        r5 = new DressProductIntroMountView(this.h, r8, 2, false ? 1 : 0);
        r5.setId(R.id.v_dress_product_intro_mount);
        r5.setLayoutParams(r6);
        r11.addView(r5);
    L12:
        d(r5, r10.i(), r10.h(), r10.g());
        YYTextView r7 = (YYTextView) r11.findViewById(R.id.tv_dress_product_intro_mount_content);
        TextView r9 = r7;
        if (r7 != null) goto L15;
        TextView r12 = new YYTextView(this.h);
        r12.setId(R.id.tv_dress_product_intro_mount_content);
        FrameLayout.LayoutParams r13 = new FrameLayout.LayoutParams(-2, -2);
        r13.topMargin = CommonExtensionsKt.d(31).intValue();
        r13.gravity = 1;
        r12.setLayoutParams(r13);
        r12.setTextSize(11.0f);
        r12.setBackgroundResource(R.drawable.bg_dress_mount_banner_text);
        r12.setTextColor(x0.b(R.color.white));
        r12.setPadding(CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(5).intValue(), CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(5).intValue());
        r11.addView(r12);
        r9 = r12;
    L15:
        r9.setText(r10.b());
        if (TextUtils.isEmpty(r10.b()) == true) goto L18;
        k.Y(r9);
        return;
    L18:
        k.E(r9);
        return;
    L11:
        r5.setLayoutParams(r6);
        goto L12
    }

    public final void destroy() {
        Iterator<T> r0 = this.j.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        DressProductIntroMountView r1 = (DressProductIntroMountView) ((YYFrameLayout) r0.next()).findViewById(R.id.v_dress_product_intro_mount);
        if (r1 == null) goto L4;
        r1.destroy();
        goto L4
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "object");
    }

    public final void e(@Nullable List<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a> r1) {
        this.i = r1;
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a> r0 = this.i;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "container");
        List<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a> r0 = this.i;
        Integer r1 = null;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a r6 = r0.get(r5);
        StringBuilder r2 = new StringBuilder();
        r2.append("instantiateItem ");
        List<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a> r3 = this.i;
        if (r3 == null) goto L9;
        r1 = Integer.valueOf(r3.size());
    L9:
        r2.append(r1);
        r2.append(", ");
        r2.append(r6);
        m.b("FTDress.DressProductIntroBannerAdapter", r2.toString(), new Object[0]);
        YYFrameLayout r7 = b(r6);
        f(r6, r7);
        if (r7.getParent() != null) goto L12;
    L20:
        r4.addView(r7);
        return r7;
    L12:
        if ((r7.getParent() instanceof ViewGroup) == false) goto L20;
        ViewParent r8 = r7.getParent();     // Catch: Exception -> L15
        Intrinsics.f(r8, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L15
        ((ViewGroup) r8).removeView(r7);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L20;
        throw e;
    L5:
        return c(this, null, 1, null);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "target");
        return Intrinsics.c(r2, r3);
    }
}
