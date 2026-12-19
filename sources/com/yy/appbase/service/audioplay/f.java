package com.yy.appbase.service.audioplay;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface f {

    public static final class a {
        public static void a(@NotNull f r0, @Nullable byte[] r1) {
        }
    }

    void onDataCapture(@Nullable byte[] r1);

    void onDurationChanged(int r1);

    void onPlayComplete();

    void onProgressChanged(int r1);

    void onStateChanged(int r1);
}
