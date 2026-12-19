package me.drakeet.multitype;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes10.dex */
public interface l {
    @NonNull
    d<?, ?> a(int r1);

    boolean b(@NonNull Class<?> r1);

    <T> void c(@NonNull Class<? extends T> r1, @NonNull d<T, ?> r2, @NonNull e<T> r3);

    int d(@NonNull Class<?> r1);

    @NonNull
    e<?> e(int r1);
}
