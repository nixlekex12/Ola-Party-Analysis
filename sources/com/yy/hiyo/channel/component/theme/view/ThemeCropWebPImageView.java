package com.yy.hiyo.channel.component.theme.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.hiyo.hgimage.webpanim.webpanim.decoder.k;
import com.yy.base.imageloader.view.WebPImageView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ThemeCropWebPImageView extends WebPImageView {
    private boolean q;

    @Nullable
    private a r;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ThemeCropWebPImageView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public ThemeCropWebPImageView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    public /* synthetic */ ThemeCropWebPImageView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final void q() {
        Drawable r0 = getDrawable();     // Catch: Exception -> L20
        if (r0 != null) goto L6;
        return;
    L6:
        if ((r0 instanceof k) == true) goto L8;
    L10:
        int r1 = r0.getIntrinsicWidth();     // Catch: Exception -> L20
        int r2 = r0.getIntrinsicHeight();     // Catch: Exception -> L20
        if (r1 <= 0) goto L23;
        if (r2 <= 0) goto L24;
        int r3 = (getWidth() - getPaddingLeft()) - getPaddingRight();     // Catch: Exception -> L20
        int r4 = (getHeight() - getPaddingTop()) - getPaddingBottom();     // Catch: Exception -> L20
        if (r3 <= 0) goto L25;
        if (r4 <= 0) goto L26;
        float r5 = (r3 * 1.0f) / r1;     // Catch: Exception -> L20
        Matrix r6 = new Matrix();     // Catch: Exception -> L20
        r6.setScale(r5, r5);     // Catch: Exception -> L20
        r6.postTranslate(0.0f, r4 - ((int) (r5 * r2)));     // Catch: Exception -> L20
        setImageMatrix(r6);     // Catch: Exception -> L20
        return;
    L26:
        return;
    L25:
        return;
    L24:
        return;
    L23:
        return;
    L8:
        if (((k) r0).getConstantState() != null) goto L10;
        return;
    }

    @Override // com.yy.base.imageloader.view.WebPImageView, com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (this.q == false) goto L6;
        q();
        return;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        a r0 = this.r;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        a r0 = this.r;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    public final void setCropBottom(boolean r1) {
        this.q = r1;
        if (r1 == false) goto L5;
        ImageView.ScaleType r2 = ImageView.ScaleType.MATRIX;
    L6:
        setScaleType(r2);
        return;
    L5:
        r2 = ImageView.ScaleType.CENTER_CROP;
        goto L6
    }

    public final void setOnWindowVisibleListener(@Nullable a r1) {
        this.r = r1;
    }
}
