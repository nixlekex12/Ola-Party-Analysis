package com.yy.hiyo.channel.base.widget;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.yy.base.imageloader.view.WebPImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FestivalCropWebPView extends WebPImageView {

    @Nullable
    private f q;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public FestivalCropWebPView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public FestivalCropWebPView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public /* synthetic */ FestivalCropWebPView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final void q() {
        Drawable r0 = getDrawable();
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.getIntrinsicWidth();
        int r2 = r0.getIntrinsicHeight();
        if (r1 <= 0) goto L15;
        if (r2 <= 0) goto L17;
        int r3 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int r4 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        if (r3 <= 0) goto L16;
        if (r4 <= 0) goto L18;
        float r5 = (r3 * 1.0f) / r1;
        Matrix r6 = new Matrix();
        r6.setScale(r5, r5);
        setImageMatrix(r6);
        return;
    L18:
        return;
    L16:
        return;
    L17:
        return;
    }

    @Override // com.yy.base.imageloader.view.WebPImageView, com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        setScaleType(ImageView.ScaleType.MATRIX);
        q();
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        f r0 = this.q;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        f r0 = this.q;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    public final void setOnWindowVisibleListener(@Nullable f r1) {
        this.q = r1;
    }
}
