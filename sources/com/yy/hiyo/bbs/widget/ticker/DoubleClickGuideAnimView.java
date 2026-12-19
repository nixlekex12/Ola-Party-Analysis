package com.yy.hiyo.bbs.widget.ticker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.bbs.databinding.x2;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DoubleClickGuideAnimView extends YYRelativeLayout {
    private boolean a;

    @NotNull
    private final x2 b;

    public static final class a implements com.opensource.svgaplayer.e {
        final /* synthetic */ DoubleClickGuideAnimView a;

        a(DoubleClickGuideAnimView r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            this.a.setMIsAnimFinish(true);
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    @JvmOverloads
    public DoubleClickGuideAnimView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        x2 r7 = x2.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…uideAnimBinding::inflate)");
        this.b = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = x2.c(r8, this, true);
        goto L7
    }

    public final boolean S() {
        YYSvgaImageView r0 = this.b.b;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.m() != true) goto L7;
        return true;
    }

    public final void T() {
        setVisibility(0);
        this.a = false;
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.b.b;
        com.yy.hiyo.dyres.inner.d r3 = e1.k;
        Intrinsics.checkNotNullExpressionValue(r3, "give_like_guild");
        r1.m(r2, r3, true);
        this.b.b.setLoops(0);
        this.b.b.setCallback(new a(this));
    }

    public final void U() {
        setVisibility(8);
    }

    @NotNull
    public final x2 getBinding() {
        return this.b;
    }

    public final boolean getMIsAnimFinish() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void setMIsAnimFinish(boolean r1) {
        this.a = r1;
    }
}
