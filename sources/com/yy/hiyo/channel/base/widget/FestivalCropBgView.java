package com.yy.hiyo.channel.base.widget;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FestivalCropBgView extends YYSvgaImageView {

    @NotNull
    public static final a I = null;
    private final int H;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        I = new a(null);
    }

    @JvmOverloads
    public FestivalCropBgView(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, 0, 6, null);
    }

    @JvmOverloads
    public FestivalCropBgView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public FestivalCropBgView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.H = x0.d(R.dimen.festival_room_screen_margin_top);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public /* synthetic */ FestivalCropBgView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void W() {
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

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        setScaleType(ImageView.ScaleType.MATRIX);
        W();
    }
}
