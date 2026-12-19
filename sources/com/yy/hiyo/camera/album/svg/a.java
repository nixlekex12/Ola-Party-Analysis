package com.yy.hiyo.camera.album.svg;

import android.graphics.drawable.PictureDrawable;
import android.widget.ImageView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.h;
import com.bumptech.glide.request.target.f;
import com.bumptech.glide.request.target.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements h<PictureDrawable> {
    public a() {
    }

    public boolean a(@NotNull PictureDrawable r1, @NotNull Object r2, @NotNull k<PictureDrawable> r3, @NotNull DataSource r4, boolean r5, @Nullable s r6) {
        Intrinsics.checkNotNullParameter(r1, "resource");
        Intrinsics.checkNotNullParameter(r2, "model");
        Intrinsics.checkNotNullParameter(r3, "target");
        Intrinsics.checkNotNullParameter(r4, "dataSource");
        ImageView r7 = ((f) r3).getView();
        Intrinsics.checkNotNullExpressionValue(r7, "target as ImageViewTarget<*>).view");
        r7.setLayerType(1, null);
        return false;
    }

    @Override // com.bumptech.glide.request.h
    public /* bridge */ /* synthetic */ boolean c(PictureDrawable r1, Object r2, k<PictureDrawable> r3, DataSource r4, boolean r5, s r6) {
        return a(r1, r2, r3, r4, r5, r6);
    }

    @Override // com.bumptech.glide.request.h
    public boolean f(@Nullable GlideException r1, @NotNull Object r2, @NotNull k<PictureDrawable> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "model");
        Intrinsics.checkNotNullParameter(r3, "target");
        ImageView r5 = ((f) r3).getView();
        Intrinsics.checkNotNullExpressionValue(r5, "target as ImageViewTarget<*>).view");
        r5.setLayerType(0, null);
        return false;
    }

    @Override // com.bumptech.glide.request.h
    public /* synthetic */ boolean j(PictureDrawable r1, Object r2, k<PictureDrawable> r3, DataSource r4, boolean r5) {
        return g.a(this, r1, r2, r3, r4, r5);
    }
}
