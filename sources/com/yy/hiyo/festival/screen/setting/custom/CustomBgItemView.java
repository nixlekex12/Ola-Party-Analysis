package com.yy.hiyo.festival.screen.setting.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import com.yy.weight.image.NiceImageView;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CustomBgItemView extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.festival.databinding.b a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @Nullable
    private Function0<Unit> c;

    @Nullable
    private Function0<Unit> d;

    @JvmOverloads
    public CustomBgItemView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.festival.databinding.b r7 = com.yy.hiyo.channel.plugins.festival.databinding.b.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ItemViewBinding::inflate)");
        this.a = r7;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        r7.i.setOnClickListener(new a(this));
        r7.h.setOnClickListener(new b(this));
        YYTextView r8 = r7.h;
        if (e0.i() == false) goto L10;
        int r9 = R.drawable.fes_delete_bg_rtl;
    L11:
        r8.setBackgroundResource(r9);
        setPadding(CommonExtensionsKt.d(15).intValue(), 0, CommonExtensionsKt.d(15).intValue(), 0);
        return;
    L10:
        r9 = R.drawable.fes_delete_bg;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r10 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.festival.databinding.b.b(r10, this);
        goto L7
    }

    public /* synthetic */ CustomBgItemView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void gc(CustomBgItemView r0, View r1) {
        lc(r0, r1);
    }

    public static /* synthetic */ void hc(CustomBgItemView r0, View r1) {
        jc(r0, r1);
    }

    private static final void jc(CustomBgItemView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.c;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void lc(CustomBgItemView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.d;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    @Nullable
    public final Function0<Unit> getOnDeleteListener() {
        return this.d;
    }

    @Nullable
    public final Function0<Unit> getOnReUploadListener() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_is_selected", sourceClass = CustomBgBean.class)
    public final void onSelectedChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "kvoEvent");
        Object r0 = r6.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r0, "kvoEvent.caseNewValue(false)");
        boolean r1 = ((Boolean) r0).booleanValue();
        boolean r2 = true;
        if (((CustomBgBean) r6.t()).getStatus() != 2) goto L5;
        boolean r7 = true;
    L6:
        NiceImageView r3 = this.a.b;
        if (r1 == false) goto L10;
        if (r7 == false) goto L10;
        float r4 = 1.5f;
    L11:
        r3.setBorderWidth(r4);
        YYImageView r5 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ivSelected");
        if (r1 == false) goto L15;
        if (r7 == false) goto L15;
        boolean r8 = true;
    L16:
        if (r8 == false) goto L18;
        int r9 = 0;
    L19:
        r5.setVisibility(r9);
        YYImageView r10 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.ivSelected");
        if (r10.getVisibility() == 0) goto L23;
        r2 = false;
    L23:
        ViewGroup.LayoutParams r11 = this.a.h.getLayoutParams();
        Intrinsics.f(r11, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r12 = (ViewGroup.MarginLayoutParams) r11;
        if (r2 == false) goto L26;
        r12.setMarginStart(CommonExtensionsKt.d(Double.valueOf(1.5d)).intValue());
        r12.topMargin = CommonExtensionsKt.d(Double.valueOf(1.5d)).intValue();
    L27:
        this.a.h.setLayoutParams(r12);
        return;
    L26:
        r12.setMarginStart(0);
        r12.topMargin = 0;
        goto L27
    L18:
        r9 = 8;
    L15:
        r8 = false;
    L10:
        r4 = 0.0f;
        goto L11
    L5:
        r7 = false;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_status", sourceClass = CustomBgBean.class)
    public final void onStatusChange(@NotNull com.yy.base.event.kvo.b r9) {
        Intrinsics.checkNotNullParameter(r9, "kvoEvent");
        int r0 = 0;
        Object r10 = r9.n(0);
        Intrinsics.checkNotNullExpressionValue(r10, "kvoEvent.caseNewValue(Cu…BgBean.STATUS_NOT_UPLOAD)");
        int r11 = ((Number) r10).intValue();
        YYConstraintLayout r1 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.notUploadLayout");
        boolean r2 = true;
        if (r11 != 0) goto L5;
        boolean r3 = true;
    L7:
        if (r3 == false) goto L9;
        int r4 = 0;
    L10:
        r1.setVisibility(r4);
        YYConstraintLayout r5 = this.a.l;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.uploadedLayout");
        if (r11 == 0) goto L13;
        boolean r6 = true;
    L14:
        if (r6 == false) goto L16;
        int r7 = 0;
    L17:
        r5.setVisibility(r7);
        if (r11 == 1) goto L21;
        if (r11 == 3) goto L21;
        YYTextView r12 = this.a.j;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvStatus");
        k.E(r12);
        NiceImageView r13 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.ivMask");
        k.E(r13);
        YYTextView r14 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.tvReUpload");
        k.Y(r14);
        return;
    L21:
        YYTextView r8 = this.a.j;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvStatus");
        k.Y(r8);
        YYTextView r15 = this.a.j;
        if (r11 != 1) goto L24;
        int r16 = R.string.fes_status_reviewing;
    L25:
        r15.setText(x0.k(r16));
        NiceImageView r17 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.ivMask");
        k.Y(r17);
        YYTextView r18 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.tvReUpload");
        if (r11 == 3) goto L29;
        r2 = false;
    L29:
        if (r2 == true) goto L32;
        r0 = 8;
    L32:
        r18.setVisibility(r0);
        return;
    L24:
        r16 = R.string.fes_status_review_unpass;
        goto L25
    L16:
        r7 = 8;
        goto L17
    L13:
        r6 = false;
        goto L14
    L9:
        r4 = 8;
        goto L10
    L5:
        r3 = false;
        goto L7
    }

    @KvoMethodAnnotation(name = "kvo_bg_url", sourceClass = CustomBgBean.class)
    public final void onUrlChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "kvoEvent");
        Object r5 = r4.n("");
        Intrinsics.checkNotNullExpressionValue(r5, "kvoEvent.caseNewValue(\"\")");
        NiceImageView r0 = this.a.b;
        g.C(r0, (String) r5, 100, 50);
    }

    public final void setData(@NotNull CustomBgBean r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        this.b.d(r2);
    }

    public final void setOnDeleteListener(@Nullable Function0<Unit> r1) {
        this.d = r1;
    }

    public final void setOnReUploadListener(@Nullable Function0<Unit> r1) {
        this.c = r1;
    }
}
