package com.duowan.hiyo.virtualscene.core;

import androidx.lifecycle.d0;
import com.yy.hiyo.mvp.base.e;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public interface a extends h {

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.core.a$a, reason: collision with other inner class name */
    public static final class C0284a {
        @NotNull
        public static <P extends d0> P a(@NotNull a r1, @NotNull Class<P> r2) {
            Intrinsics.checkNotNullParameter(r2, "clazz");
            return (P) h.a.a(r1, r2);
        }

        public static boolean b(@NotNull a r1, @NotNull Class<? extends e> r2) {
            Intrinsics.checkNotNullParameter(r2, "clazz");
            return h.a.b(r1, r2);
        }
    }
}
