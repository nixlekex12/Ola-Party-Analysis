package com.yy.base.imageloader.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.vectordrawable.graphics.drawable.b;
import com.hiyo.hgimage.webpanim.webpanim.decoder.k;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class WebPImageView extends RecycleImageView {

    @Nullable
    private k m;
    private int n;
    private boolean o;

    @Nullable
    private b p;

    @JvmOverloads
    public WebPImageView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.o = true;
    }

    public /* synthetic */ WebPImageView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void n(WebPImageView r0, k r1) {
        p(r0, r1);
    }

    private static final void p(WebPImageView r1, k r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$it");
        b r3 = r1.p;
        if (r3 == null) goto L6;
        r3.onAnimationStart(r2);
        return;
    }

    @Nullable
    public final b getAnimationCallback() {
        return this.p;
    }

    public final boolean getAutoStart() {
        return this.o;
    }

    public final int getLoopCount() {
        return this.n;
    }

    @Nullable
    public final k getWebpDrawable() {
        return this.m;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void o() {
        final k r0 = this.m;
        if (r0 == null) goto L6;
        r0.start();
        post(new a(this, r0));
        return;
    }

    public final void setAnimationCallback(@Nullable b r3) {
        b r0 = this.p;
        if (r0 == null) goto L7;
        k r1 = this.m;
        if (r1 == null) goto L7;
        r1.r(r0);
    L7:
        if (r3 == null) goto L11;
        k r2 = this.m;
        if (r2 == null) goto L11;
        r2.m(r3);
    L11:
        this.p = r3;
    }

    public final void setAutoStart(boolean r1) {
        this.o = r1;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable r2) {
        super.setImageDrawable(r2);
        if ((r2 instanceof k) == false) goto L5;
        k r3 = (k) r2;
    L6:
        this.m = r3;
        if (r3 == null) goto L9;
        r3.o(this.n);
    L9:
        b r4 = this.p;
        if (r4 == null) goto L18;
        k r0 = this.m;
        if (r0 == null) goto L14;
        r0.r(r4);
    L14:
        k r1 = this.m;
        if (r1 == null) goto L18;
        r1.m(r4);
    L18:
        if (this.o == false) goto L21;
        o();
        return;
    L21:
        return;
    L5:
        r3 = null;
        goto L6
    }

    public final void setLoopCount(int r2) {
        this.n = r2;
        k r0 = this.m;
        if (r0 == null) goto L6;
        r0.o(r2);
        return;
    }

    public final void setWebpDrawable(@Nullable k r1) {
        this.m = r1;
    }
}
