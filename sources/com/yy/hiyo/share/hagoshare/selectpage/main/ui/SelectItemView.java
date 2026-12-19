package com.yy.hiyo.share.hagoshare.selectpage.main.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x1;
import com.yy.hiyo.share.databinding.i;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SelectItemView extends YYConstraintLayout {

    @Nullable
    private Drawable d;

    @Nullable
    private String f;

    @Nullable
    private Drawable g;

    @NotNull
    private final i h;

    @JvmOverloads
    public SelectItemView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public SelectItemView(@NotNull Context r4, @Nullable AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        i r8 = i.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…lectItemBinding::inflate)");
        this.h = r8;
        TypedArray r9 = r4.obtainStyledAttributes(r5, new int[]{R.attr.arrow, R.attr.avatar, R.attr.select_text});
        Intrinsics.checkNotNullExpressionValue(r9, "context.obtainStyledAttr…styleable.SelectItemView)");
        this.d = r9.getDrawable(1);
        this.f = r9.getString(2);
        this.g = r9.getDrawable(0);
        r9.recycle();
        r3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = i.b(r10, this);
        goto L7
    }

    public /* synthetic */ SelectItemView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void r3() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, (int) TypedValue.applyDimension(1, 76.0f, getResources().getDisplayMetrics())));
        Drawable r0 = this.d;
        if (r0 == null) goto L5;
        this.h.d.setImageDrawable(r0);
    L5:
        String r1 = this.f;
        if (r1 == null) goto L9;
        this.h.g.setText(r1);
    L9:
        if (this.g == null) goto L12;
        RecycleImageView r2 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.arrowView");
        k.Y(r2);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3(@NotNull com.yy.hiyo.share.hagoshare.selectpage.main.data.a r6) {
        Intrinsics.checkNotNullParameter(r6, "item");
        int r0 = r6.e();
        if (r0 != 0) goto L5;
        CircleImageView r1 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.circleView");
        k.Y(r1);
        RoundConerImageView r2 = this.h.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.roundView");
        k.E(r2);
        com.yy.base.imageloader.g.Q(this.h.d, r6.a() + x1.j(48));
    L9:
        this.h.g.setText(r6.d());
        return;
    L5:
        if (r0 != 1) goto L9;
        CircleImageView r3 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.circleView");
        k.E(r3);
        RoundConerImageView r4 = this.h.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.roundView");
        k.Y(r4);
        com.yy.base.imageloader.g.R(this.h.f, r6.b() + x1.s(48), R.drawable.ico_default_channel_cover);
        goto L9
    }
}
