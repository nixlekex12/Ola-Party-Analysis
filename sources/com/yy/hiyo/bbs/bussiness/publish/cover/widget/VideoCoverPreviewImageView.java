package com.yy.hiyo.bbs.bussiness.publish.cover.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class VideoCoverPreviewImageView extends RecycleImageView {

    @NotNull
    private final Paint m;

    @NotNull
    private final Paint n;

    @NotNull
    private final PorterDuffXfermode o;

    public VideoCoverPreviewImageView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public VideoCoverPreviewImageView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        Paint r5 = new Paint(1);
        this.m = r5;
        Paint r6 = new Paint(1);
        this.n = r6;
        this.o = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        r5.setColor(getResources().getColor(R.color.color_black_70));
        r6.setColor(-1);
        r6.setStyle(Paint.Style.STROKE);
        r6.setStrokeWidth(getResources().getDimension(R.dimen.dist_1dp));
    }

    private final RectF n(Bitmap r6) {
        float r0 = r6.getHeight() / r6.getWidth();
        if (r0 <= (getHeight() / getWidth())) goto L5;
        int r7 = getHeight();
        int r1 = (int) (r7 / r0);
    L7:
        if (r0 <= 1.0f) goto L10;
        int r8 = Math.min((int) (r1 * 1.25f), getHeight());
        int r2 = (int) (r8 / 1.25f);
    L16:
        float r3 = (getWidth() - r2) / 2.0f;
        float r4 = (getHeight() - r8) / 2.0f;
        return new RectF(r3, r4, r2 + r3, r8 + r4);
    L10:
        if (r0 != 1.0f) goto L12;
        boolean r5 = true;
    L13:
        if (r5 == false) goto L15;
        r2 = Math.min(getHeight(), getWidth());
        r8 = Math.min(getHeight(), getWidth());
        goto L16
    L15:
        int r9 = Math.min((int) (r7 / 0.75f), getWidth());
        r2 = r9;
        r8 = (int) (r9 * 0.75f);
        goto L16
    L12:
        r5 = false;
        goto L13
    L5:
        r1 = getWidth();
        r7 = (int) (getWidth() * r0);
        goto L7
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, android.widget.ImageView, android.view.View
    protected void onDraw(@NotNull Canvas r9) {
        Intrinsics.checkNotNullParameter(r9, "canvas");
        super.onDraw(r9);
        int r0 = r9.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        Drawable r1 = getDrawable();
        if (r1 != null) goto L5;
    L11:
        r9.restoreToCount(r0);
        return;
    L5:
        if ((r1 instanceof BitmapDrawable) == false) goto L11;
        BitmapDrawable r2 = (BitmapDrawable) r1;
        if (r2.getBitmap() == null) goto L11;
        if (r2.getBitmap().isRecycled() == true) goto L11;
        this.m.setXfermode(null);
        r9.drawColor(this.m.getColor());
        this.m.setXfermode(this.o);
        Bitmap r3 = r2.getBitmap();
        Intrinsics.checkNotNullExpressionValue(r3, "d.bitmap");
        RectF r4 = n(r3);
        r9.drawRect(r4, this.m);
        r9.drawRect(r4, this.n);
        goto L11
    }
}
