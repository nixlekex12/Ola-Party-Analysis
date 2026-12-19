package com.duowan.hiyo.dress.innner.business.mall.detail.desc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.a1;
import com.duowan.hiyo.dress.innner.business.hiido.e;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressProductIntroView extends YYConstraintLayout {

    @NotNull
    private final a1 d;

    @NotNull
    private final List<YYImageView> f;

    @NotNull
    private List<com.duowan.hiyo.dress.innner.business.mall.detail.desc.bean.a> g;
    private int h;

    @JvmOverloads
    public DressProductIntroView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        a1 r7 = a1.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…InfoViewBinding::inflate)");
        this.d = r7;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = -1;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = a1.b(r8, this);
        goto L7
    }

    public static final /* synthetic */ void r3(DressProductIntroView r0, int r1) {
        r0.t3(r1);
    }

    private final void s3(CommodityItem r14) {
        int r0 = com.yy.base.utils.a1.f().j() - w0.d(30.0f);
        this.g.addAll(a.a.a(r14, r0, (int) ((r0 * 17) / 33)));
        YYImageView r15 = this.d.d;
        List<YYImageView> r1 = this.f;
        Intrinsics.checkNotNullExpressionValue(r15, "it");
        r1.add(r15);
        k.k(r15, 0, new DressProductIntroView$initTab$1$1(this), 1, null);
        r15.setImageResource(this.g.get(0).e());
        YYImageView r16 = this.d.f;
        List<YYImageView> r2 = this.f;
        Intrinsics.checkNotNullExpressionValue(r16, "it");
        r2.add(r16);
        k.k(r16, 0, new DressProductIntroView$initTab$2$1(this), 1, null);
        r16.setImageResource(this.g.get(1).e());
        YYImageView r17 = this.d.g;
        List<YYImageView> r3 = this.f;
        Intrinsics.checkNotNullExpressionValue(r17, "it");
        r3.add(r17);
        k.k(r17, 0, new DressProductIntroView$initTab$3$1(this), 1, null);
        r17.setImageResource(this.g.get(2).e());
        YYImageView r18 = this.d.h;
        List<YYImageView> r4 = this.f;
        Intrinsics.checkNotNullExpressionValue(r18, "it");
        r4.add(r18);
        k.k(r18, 0, new DressProductIntroView$initTab$4$1(this), 1, null);
        r18.setImageResource(this.g.get(3).e());
        YYImageView r19 = this.d.i;
        List<YYImageView> r5 = this.f;
        Intrinsics.checkNotNullExpressionValue(r19, "it");
        r5.add(r19);
        k.k(r19, 0, new DressProductIntroView$initTab$5$1(this), 1, null);
        r19.setImageResource(this.g.get(4).e());
        DressProductIntroBanner r110 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r110, "vb.productIntroBanner");
        DressProductIntroBanner.Cc(r110, this.g, false, 2, null);
    }

    private final void t3(int r4) {
        if (r4 != this.h) goto L5;
        return;
    L5:
        this.f.get(r4).setImageResource(this.g.get(r4).f());
        int r0 = this.h;
        if (r0 == (-1)) goto L8;
        this.f.get(r0).setImageResource(this.g.get(this.h).e());
    L8:
        this.h = r4;
        this.d.c.Ac(r4, false);
        e.a.V(r4);
    }

    public final void destroy() {
        this.d.c.destroy();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void u3(@NotNull String r2, @Nullable CommodityItem r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
        s3(r3);
        t3(0);
    }
}
