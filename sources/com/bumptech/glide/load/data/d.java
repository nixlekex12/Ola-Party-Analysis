package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes.dex */
public interface d<T> {

    public interface a<T> {
        void d(@Nullable T r1);

        void onLoadFailed(@NonNull Exception r1);
    }

    @NonNull
    Class<T> a();

    void b();

    void c(@NonNull Priority r1, @NonNull a<? super T> r2);

    void cancel();

    @NonNull
    DataSource getDataSource();
}
