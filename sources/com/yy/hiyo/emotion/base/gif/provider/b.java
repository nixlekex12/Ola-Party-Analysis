package com.yy.hiyo.emotion.base.gif.provider;

import androidx.annotation.UiThread;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface b<T> {

    public static final class a {
        @UiThread
        public static <T> void a(@NotNull b<T> r0, int r1, @Nullable String r2) {
        }
    }

    @UiThread
    void a(@Nullable T r1, @Nullable String r2);

    @UiThread
    void onFailed(int r1, @Nullable String r2);
}
