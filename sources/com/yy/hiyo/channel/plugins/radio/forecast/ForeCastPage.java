package com.yy.hiyo.channel.plugins.radio.forecast;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.yy.appbase.ui.utils.b;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x1;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.plugins.radio.databinding.h;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ForeCastPage extends YYFrameLayout {

    @Nullable
    private Bitmap a;

    @NotNull
    private final h b;

    @JvmOverloads
    public ForeCastPage(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ForeCastPage(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        h r8 = h.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…LivePageBinding::inflate)");
        this.b = r8;
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = h.b(r9, this);
        goto L7
    }

    public /* synthetic */ ForeCastPage(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final void gc(@Nullable String r4, int r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        g.R(this.b.b, r4 + x1.t(75, true), b.a(r5));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void hc(@NotNull Drawable r2) {
        Intrinsics.checkNotNullParameter(r2, "bitmapToSet");
        this.b.c.setImageDrawable(r2);
        RecycleImageView r3 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.forecastAnchorBgIv");
        k.Y(r3);
        RecycleImageView r4 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.forecastAnchorBgShadowIv");
        k.Y(r4);
    }

    public final void jc(@Nullable Bitmap r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getWidth() > 0) goto L6;
    L9:
        m.d("ForeCastPage", "showSnapshotView error", new Object[0]);
        return;
    L6:
        if (r3.getHeight() <= 0) goto L9;
        RecycleImageView r0 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.forecastAnchorBgShadowIv");
        k.E(r0);
        this.a = r3;
        this.b.c.setImageBitmap(r3);
        RecycleImageView r4 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.forecastAnchorBgIv");
        k.Y(r4);
    }

    public final void lc() {
        Bitmap r0 = this.a;
        if (r0 == null) goto L5;
        this.b.c.setImageBitmap(null);
        r0.recycle();
    L5:
        this.a = null;
        RecycleImageView r1 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.forecastAnchorBgIv");
        k.E(r1);
        RecycleImageView r2 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.forecastAnchorBgShadowIv");
        k.E(r2);
        k.E(this);
    }
}
