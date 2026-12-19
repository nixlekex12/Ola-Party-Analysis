package com.yy.mediaservice;

import android.view.ViewGroup;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface w {

    public static final class a {
        public static /* synthetic */ void a(w r7, ViewGroup r8, com.yy.hiyo.voice.base.mediav1.bean.c r9, m0 r10, int r11, Object r12) {
            if (r12 != null) goto L9;
            if ((r11 & 4) == 0) goto L6;
            r10 = new m0(false, null, 0, null, 15, null);
        L6:
            r7.c(r8, r9, r10);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: play");
        }
    }

    void a(@NotNull b0 r1);

    void b(@NotNull b0 r1);

    void c(@NotNull ViewGroup r1, @NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull m0 r3);

    int getVideoHeight();

    int getVideoWidth();

    void stop();
}
