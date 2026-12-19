package com.yy.hiyo.video.base.player;

import android.view.ViewGroup;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b {

    public static final class a {
        public static /* synthetic */ void a(b r0, ViewGroup r1, f r2, com.yy.hiyo.video.base.player.a r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 2) == 0) goto L7;
            r2 = f.h.a();
        L7:
            if ((r4 & 4) == 0) goto L9;
            r3 = null;
        L9:
            r0.e(r1, r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPlay");
        }
    }

    void a();

    void b();

    void c();

    void d(@NotNull String r1, int r2);

    void destroy();

    void e(@NotNull ViewGroup r1, @NotNull f r2, @Nullable com.yy.hiyo.video.base.player.a r3);

    void f(int r1);

    @NotNull
    PlayState getState();

    void seekTo(long r1);
}
