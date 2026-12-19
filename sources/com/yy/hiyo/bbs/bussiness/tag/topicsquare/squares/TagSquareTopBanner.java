package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagSquareTopBanner extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.bbs.databinding.i a;
    public Function2<? super Integer, ? super g0, Unit> b;

    @JvmOverloads
    public TagSquareTopBanner(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public TagSquareTopBanner(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.bbs.databinding.i r8 = com.yy.hiyo.bbs.databinding.i.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Bbs…opBannerBinding::inflate)");
        this.a = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.bbs.databinding.i.b(r9, this);
        goto L7
    }

    public /* synthetic */ TagSquareTopBanner(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(TagSquareTopBanner r0, int r1, g0 r2, View r3) {
        hc(r0, r1, r2, r3);
    }

    private static final void hc(TagSquareTopBanner r0, int r1, g0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$info");
        r0.getOnItemClick().invoke(Integer.valueOf(r1), r2);
    }

    @NotNull
    public final Function2<Integer, g0, Unit> getOnItemClick() {
        Function2 r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onItemClick");
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull List<g0> r19) {
        Intrinsics.checkNotNullParameter(r19, RemoteMessageConst.DATA);
        if (r19.isEmpty() == true) goto L31;
        int r1 = r19.size();
        if (r1 == 1) goto L9;
        if (r1 == 2) goto L8;
        int r2 = (w0.i() * 164) / 360;
    L10:
        this.a.b.removeAllViews();
        Iterator<T> r5 = r19.iterator();
        final int r7 = 0;
    L12:
        if (r5.hasNext() == false) goto L35;
        Object r8 = r5.next();
        int r9 = r7 + 1;
        if (r7 >= 0) goto L16;
        kotlin.collections.r.v();
    L16:
        final g0 r10 = (g0) r8;
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        TopBannerItemView r15 = new TopBannerItemView(r11, null, 0, 6, null);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(r2, -2);
        if (r19.size() != 1) goto L22;
        int r13 = 15;
    L19:
        int r14 = CommonExtensionsKt.d(r13).intValue();
        int r16 = 15;
    L20:
        com.yy.weight.e.c(r12, r14, 0, CommonExtensionsKt.d(r16).intValue(), 0);
    L30:
        this.a.b.addView(r15, r12);
        r15.r3(r10);
        r15.setOnClickListener(new b0(this, r7, r10));
        r7 = r9;
        goto L12
    L22:
        if (r19.size() < 2) goto L30;
        if (r7 != 0) goto L27;
        int r17 = 15;
    L25:
        r14 = CommonExtensionsKt.d(r17).intValue();
        r16 = 2;
        goto L20
    L27:
        if (r7 != (r19.size() - 1)) goto L29;
        r13 = 2;
        goto L19
    L29:
        r17 = 2;
        goto L25
    L35:
        return;
    L8:
        r2 = (w0.i() - CommonExtensionsKt.d(34).intValue()) / 2;
        goto L10
    L9:
        r2 = w0.i() - CommonExtensionsKt.d(30).intValue();
        goto L10
    }

    public final void setOnItemClick(@NotNull Function2<? super Integer, ? super g0, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
