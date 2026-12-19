package com.yy.hiyo.camera.album.subscaleview;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a<T> implements b<T> {

    @NotNull
    private final Class<? extends T> a;

    @Nullable
    private final Bitmap.Config b;

    public a(@NotNull Class<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        this(r2, null);
    }

    public a(@NotNull Class<? extends T> r2, @Nullable Bitmap.Config r3) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.yy.hiyo.camera.album.subscaleview.b
    public T a() {
        if (this.b != null) goto L6;
        return this.a.newInstance();
    L6:
        return this.a.getConstructor(new Class[]{Bitmap.Config.class}).newInstance(new Object[]{this.b});
    }
}
