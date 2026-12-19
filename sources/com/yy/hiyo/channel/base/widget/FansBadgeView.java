package com.yy.hiyo.channel.base.widget;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FansBadgeView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @JvmOverloads
    public FansBadgeView(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, 0, 6, null);
    }

    @JvmOverloads
    public FansBadgeView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public FansBadgeView(@NotNull Context r9, @Nullable AttributeSet r10, int r11) {
        Intrinsics.checkNotNullParameter(r9, "context");
        super(r9, r10, r11);
        Context r12 = getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "context");
        LayoutInflater r13 = LayoutInflater.from(r12);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.base.databinding.j r14 = com.yy.hiyo.channel.base.databinding.j.b(r13, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r14, "bindingInflate(this, Lay…adgeViewBinding::inflate)");
        this.d = r14;
        LazyThreadSafetyMode r15 = LazyThreadSafetyMode.NONE;
        this.f = kotlin.k.a(r15, FansBadgeView$fansService$2.INSTANCE);
        this.g = kotlin.k.a(r15, FansBadgeView$defaultColors$2.INSTANCE);
        this.h = kotlin.k.a(r15, FansBadgeView$dp3$2.INSTANCE);
        r14.c.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, a1.f().b(10), -1, com.yy.base.utils.i.e("#ffffa2"), Shader.TileMode.CLAMP));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r12, e);
        LayoutInflater r16 = LayoutInflater.from(r12);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r14 = com.yy.hiyo.channel.base.databinding.j.b(r16, this);
        goto L7
    }

    public /* synthetic */ FansBadgeView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final int[] getDefaultColors() {
        return (int[]) this.g.getValue();
    }

    private final float getDp3() {
        return ((Number) this.h.getValue()).floatValue();
    }

    private final com.yy.hiyo.channel.anchorfansclub.b getFansService() {
        return (com.yy.hiyo.channel.anchorfansclub.b) this.f.getValue();
    }

    private final GradientDrawable r3(int[] r3, float r4) {
        GradientDrawable r0 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, r3);     // Catch: Exception -> L4
        r0.setCornerRadius(r4);     // Catch: Exception -> L4
        return r0;
    L4:
        GradientDrawable r1 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, getDefaultColors());
        r1.setCornerRadius(r4);
        return r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3(@Nullable FansBadgeBean r9) {
        if (r9 != null) goto L5;
        com.yy.base.imageloader.g.P(this.d.d, R.drawable.icon_fans_club_default);
        this.d.f.setVisibility(8);
        this.d.c.setVisibility(8);
        return;
    L5:
        String r4 = "#333333";
        String r6 = null;
        if (r9.d() != FansBadgeBean.Type.STAR_BADGE) goto L21;
        com.yy.hiyo.channel.base.bean.fansgroup.d r2 = getFansService().Do(r9.c());
        this.d.f.setVisibility(8);
        YYTextView r1 = this.d.c;
        r1.setVisibility(0);
        r1.setText(r9.b());
        if (r2 == null) goto L13;
        String r10 = r2.b();
        if (r10 == null) goto L13;
        r4 = r10;
    L13:
        r1.setTextColor(com.yy.base.utils.i.e(r4));
        r1.setBackground(null);
        RecycleImageView r11 = this.d.b;
        r11.setVisibility(0);
        if (r2 == null) goto L16;
        String r3 = r2.a();
    L17:
        com.yy.base.imageloader.g.U(r11, r3, null);
        RecycleImageView r12 = this.d.d;
        if (r2 == null) goto L20;
        r6 = r2.c();
    L20:
        com.yy.base.imageloader.g.R(r12, r6, R.drawable.icon_fans_club_default);
        return;
    L16:
        r3 = null;
        goto L17
    L21:
        com.yy.hiyo.channel.base.bean.fansgroup.b r5 = getFansService().so(r9.c());
        YYTextView r7 = this.d.f;
        r7.setVisibility(0);
        r7.setText(String.valueOf(r9.c()));
        if (r5 == null) goto L25;
        String r8 = r5.c();
        if (r8 == null) goto L25;
    L26:
        r7.setTextColor(com.yy.base.utils.i.e(r8));
        YYTextView r13 = this.d.c;
        r13.setVisibility(0);
        r13.setText(r9.b());
        if (r5 == null) goto L32;
        String r14 = r5.c();
        if (r14 == null) goto L32;
        r4 = r14;
    L32:
        r13.setTextColor(com.yy.base.utils.i.e(r4));
        if (r5 == null) goto L36;
        int[] r15 = r5.a();
        if (r15 == null) goto L36;
    L37:
        r13.setBackground(r3(r15, getDp3()));
        this.d.b.setVisibility(8);
        r12 = this.d.d;
        if (r5 == null) goto L20;
        r6 = r5.b();
    L36:
        r15 = getDefaultColors();
    L25:
        r8 = "#333333";
        goto L26
    }
}
