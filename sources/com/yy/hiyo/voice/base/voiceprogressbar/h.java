package com.yy.hiyo.voice.base.voiceprogressbar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class h extends YYConstraintLayout {

    @NotNull
    private final b d;
    private final int f;

    @Nullable
    private com.yy.hiyo.voice.base.voiceprogressbar.a g;

    @NotNull
    private final com.yy.hiyo.voice.base.databinding.a h;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            if (r2 == null) goto L5;
            com.opensource.svgaplayer.h r0 = new com.opensource.svgaplayer.h(r2);
            h.s3(this.a).d.setImageDrawable(r0);
            h.s3(this.a).d.A();
            return;
        }
    }

    public h(@NotNull Context r3, @NotNull b r4, int r5, @Nullable View.OnClickListener r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "progressBarService");
        super(r3);
        this.d = r4;
        this.f = r5;
        LayoutInflater r7 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.voice.base.databinding.a r8 = com.yy.hiyo.voice.base.databinding.a.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(context, …gressBarBinding::inflate)");
        this.h = r8;
        r8.b.setSelected(true);
        DyResLoader r9 = DyResLoader.a;
        YYSvgaImageView r10 = r8.d;
        com.yy.hiyo.dyres.inner.d r11 = com.yy.hiyo.voice.base.a.a;
        Intrinsics.checkNotNullExpressionValue(r11, "music_progress");
        r9.k(r10, r11, new a(this));
        if (r6 == null) goto L10;
        setOnClickListener(r6);
    L10:
        t3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r12 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r8 = com.yy.hiyo.voice.base.databinding.a.c(r12, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(h r0, View r1) {
        u3(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.voice.base.databinding.a s3(h r0) {
        return r0.h;
    }

    private final void t3() {
        this.h.c.setOnClickListener(new g(this));
    }

    private static final void u3(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ((com.yy.appbase.service.audioplay.g) ServiceManagerProxy.getService(com.yy.appbase.service.audioplay.g.class)).release();
        r0.d.close();
        r0.setVisibility(8);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.hiyo.voice.base.voiceprogressbar.a r0 = this.g;
        if (r0 == null) goto L6;
        r0.c(this, this.f);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.voice.base.voiceprogressbar.a r0 = this.g;
        if (r0 == null) goto L6;
        r0.b(this, this.f);
        return;
    }

    public final void setCallback(@Nullable com.yy.hiyo.voice.base.voiceprogressbar.a r1) {
        this.g = r1;
    }
}
