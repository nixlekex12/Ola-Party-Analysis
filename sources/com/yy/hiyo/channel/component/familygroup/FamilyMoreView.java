package com.yy.hiyo.channel.component.familygroup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.databinding.h3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyMoreView extends YYConstraintLayout {

    @NotNull
    private final h3 d;

    @Nullable
    private Integer f;

    @Nullable
    private Integer g;
    private boolean h;

    public FamilyMoreView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        h3 r7 = h3.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…lyTopBarBinding::inflate)");
        this.d = r7;
        this.g = Integer.valueOf(R.drawable.icon_family_top);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = h3.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(ImageView r0, int r1) {
        v3(r0, r1);
    }

    private final void setMCurLeftIconRes(Integer r4) {
        if (Intrinsics.c(this.f, r4) == true) goto L7;
        if (r4 == null) goto L8;
        int r0 = r4.intValue();
        YYImageView r1 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.leftIcon");
        u3(r0, r1);
        this.f = r4;
        return;
    L8:
        return;
    }

    private final void setMCurMoreIconRes(Integer r4) {
        if (Intrinsics.c(this.g, r4) == true) goto L7;
        if (r4 == null) goto L8;
        int r0 = r4.intValue();
        RecycleImageView r1 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.ivMore");
        u3(r0, r1);
        this.g = r4;
        return;
    L8:
        return;
    }

    private final void u3(final int r4, final ImageView r5) {
        r5.animate().alpha(0.0f).setDuration(400).withEndAction(new j(r5, r4)).start();
    }

    private static final void v3(ImageView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "$view");
        r2.setImageResource(r3);
        r2.animate().alpha(1.0f).setDuration(400).start();
    }

    public final void N1(int r1) {
        setMCurMoreIconRes(Integer.valueOf(r1));
    }

    public final void Y9(boolean r5) {
        this.h = r5;
        if (r5 == false) goto L5;
        YYImageView r6 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.bgImg");
        com.yy.weight.extensions.k.Y(r6);
        YYImageView r7 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.leftIcon");
        com.yy.weight.extensions.k.Y(r7);
        YYTextView r8 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.familyTv");
        com.yy.weight.extensions.k.Y(r8);
        RecycleImageView r9 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.ivMore");
        com.yy.weight.extensions.k.E(r9);
        return;
    L5:
        YYImageView r10 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.bgImg");
        com.yy.weight.extensions.k.E(r10);
        YYImageView r11 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.leftIcon");
        com.yy.weight.extensions.k.E(r11);
        YYTextView r12 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.familyTv");
        com.yy.weight.extensions.k.E(r12);
        RecycleImageView r13 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.ivMore");
        com.yy.weight.extensions.k.Y(r13);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final boolean s3() {
        return this.h;
    }

    public final void setFamilyStyle(boolean r1) {
        this.h = r1;
    }

    public final void t3(int r1) {
        setMCurLeftIconRes(Integer.valueOf(r1));
    }

    public final void w3(int r4, int r5) {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 == null) goto L11;
        r0.height = r5;
        setLayoutParams(r0);
        RecycleImageView r1 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.ivMore");
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if (r2 == null) goto L9;
        r2.width = r4;
        r2.height = r5;
        r1.setLayoutParams(r2);
        return;
    L9:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L11:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
