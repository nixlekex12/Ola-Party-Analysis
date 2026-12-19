package com.yy.hiyo.game.framework.wight;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b extends l {

    @NotNull
    private final com.yy.hiyo.game.framework.databinding.f a;

    @NotNull
    private final View b;

    @Nullable
    private i c;

    public static final class a implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
            i r4 = b.U(this.a);
            if (r4 == null) goto L6;
            r4.d(r2);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@Nullable SeekBar r1) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@Nullable SeekBar r1) {
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.wight.b$b, reason: collision with other inner class name */
    public static final class C1868b implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ b a;

        C1868b(b r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
            i r4 = b.U(this.a);
            if (r4 == null) goto L6;
            r4.c(r2);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@Nullable SeekBar r1) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@Nullable SeekBar r1) {
        }
    }

    public b(@NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6);
        ViewGroup.LayoutParams r2 = null;
        LayoutInflater r3 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.game.framework.databinding.f r7 = com.yy.hiyo.game.framework.databinding.f.c(r3, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …tyPannelBinding::inflate)");
        this.a = r7;
        View r0 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.b = r0;
        setContent(r0);
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r4 = (RelativeLayout.LayoutParams) r1;
        r4.width = -1;
        r4.height = w0.d(130.0f);
        r4.addRule(12);
        r0.setLayoutParams(r4);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        InheritedSeekBar r5 = r7.d;
        if (r5 == null) goto L10;
        r5.setOnSeekBarChangeListener(new a(this));
    L10:
        InheritedSeekBar r8 = r7.f;
        if (r8 == null) goto L14;
        r8.setOnSeekBarChangeListener(new C1868b(this));
    L14:
        if (Build.VERSION.SDK_INT > 22) goto L36;
        InheritedSeekBar r9 = r7.d;
        if (r9 == null) goto L18;
        ViewGroup.LayoutParams r10 = r9.getLayoutParams();
    L20:
        if (r10 == null) goto L25;
        r10.height = -2;
        InheritedSeekBar r11 = r7.d;
        if (r11 == null) goto L25;
        r11.setLayoutParams(r10);
    L25:
        InheritedSeekBar r12 = r7.f;
        if (r12 == null) goto L28;
        r2 = r12.getLayoutParams();
    L28:
        if (r2 == null) goto L37;
        r2.height = -2;
        InheritedSeekBar r13 = r7.f;
        if (r13 == null) goto L38;
        r13.setLayoutParams(r2);
        return;
    L38:
        return;
    L37:
        return;
    L18:
        r10 = null;
        goto L20
    L36:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r14 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r7 = com.yy.hiyo.game.framework.databinding.f.c(r14, null, false);
        goto L7
    }

    public static final /* synthetic */ i U(b r0) {
        return r0.c;
    }

    public final void V(int r2, int r3) {
        InheritedSeekBar r0 = this.a.d;
        if (r0 == null) goto L6;
        r0.setMax(r2);
        r0.setProgress(r3);
        return;
    }

    public final void W(int r2, int r3) {
        InheritedSeekBar r0 = this.a.f;
        if (r0 == null) goto L6;
        r0.setMax(r2);
        r0.setProgress(r3);
        return;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i r0 = this.c;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i r0 = this.c;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public final void setOnBeautyConfigChangeListener(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.c = r2;
    }
}
