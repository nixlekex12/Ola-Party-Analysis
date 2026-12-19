package com.yy.appbase.image;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.FileDescriptor;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class d implements com.hiyo.hgimage.glide.i {
    public d() {
    }

    @Override // com.hiyo.hgimage.glide.i
    @Nullable
    public Bitmap a(@Nullable String r1, @Nullable BitmapFactory.Options r2) {
        return com.yy.base.memoryrecycle.b.j(r1, r2);
    }

    @Override // com.hiyo.hgimage.glide.i
    @Nullable
    public Bitmap b(int r2, int r3, @NotNull Bitmap.Config r4) {
        Intrinsics.checkNotNullParameter(r4, "config");
        return com.yy.base.memoryrecycle.b.a(r2, r3, r4);
    }

    @Override // com.hiyo.hgimage.glide.i
    @Nullable
    public Bitmap c(@NotNull byte[] r2, int r3, int r4, @Nullable BitmapFactory.Options r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        return com.yy.base.memoryrecycle.b.h(r2, r3, r4, r5);
    }

    @Override // com.hiyo.hgimage.glide.i
    @Nullable
    public Bitmap d(@Nullable String r1) {
        return com.yy.base.memoryrecycle.b.i(r1);
    }

    @Override // com.hiyo.hgimage.glide.i
    @Nullable
    public Bitmap e(@Nullable InputStream r1, @Nullable Rect r2, @Nullable BitmapFactory.Options r3) {
        return com.yy.base.memoryrecycle.b.o(r1, r2, r3);
    }

    @Override // com.hiyo.hgimage.glide.i
    @Nullable
    public Bitmap f(@Nullable Bitmap r1) {
        return com.yy.base.memoryrecycle.b.b(r1);
    }

    @Override // com.hiyo.hgimage.glide.i
    @Nullable
    public Bitmap g(@NotNull FileDescriptor r2, @NotNull Rect r3, @NotNull BitmapFactory.Options r4) {
        Intrinsics.checkNotNullParameter(r2, "fd");
        Intrinsics.checkNotNullParameter(r3, "outPadding");
        Intrinsics.checkNotNullParameter(r4, "opts");
        return com.yy.base.memoryrecycle.b.k(r2, r3, r4);
    }

    @Override // com.hiyo.hgimage.glide.i
    @Nullable
    public Bitmap h(@Nullable Bitmap r1, int r2, int r3, int r4, int r5, @Nullable Matrix r6, boolean r7) {
        return com.yy.base.memoryrecycle.b.d(r1, r2, r3, r4, r5, r6, r7);
    }
}
