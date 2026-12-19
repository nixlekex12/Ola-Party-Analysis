package com.yy.framework.core.ui.svga;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface e {

    @NotNull
    public static final a a = null;

    public static final class a {
        static final /* synthetic */ a a = null;

        static {
            a = new a();
        }

        private a() {
        }

        public final int a(@Nullable Throwable r1) {
            return com.yy.base.utils.network.g.s(r1);
        }
    }

    static {
        a = a.a;
    }

    void a(@NotNull String r1, int r2);

    void b(@NotNull String r1, boolean r2, long r3, int r5, int r6, boolean r7);
}
