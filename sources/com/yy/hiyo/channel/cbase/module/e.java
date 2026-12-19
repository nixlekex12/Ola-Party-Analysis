package com.yy.hiyo.channel.cbase.module;

import androidx.lifecycle.d0;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface e {

    public static final class a {
        @NotNull
        public static Map<Class<? extends d0>, Class<? extends d0>> a(@NotNull e r0, @NotNull AbsPlugin<?, ?> r1) {
            Intrinsics.checkNotNullParameter(r1, "plugin");
            return j0.h();
        }

        public static void b(@NotNull e r0, @NotNull AbsPlugin<?, ?> r1) {
            Intrinsics.checkNotNullParameter(r1, "plugin");
        }

        public static <PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> void c(@NotNull e r0, @NotNull AbsPlugin<?, ?> r1, @NotNull PAGE r2, @NotNull CONTEXT r3) {
            Intrinsics.checkNotNullParameter(r1, "plugin");
            Intrinsics.checkNotNullParameter(r2, "page");
            Intrinsics.checkNotNullParameter(r3, "mvpContext");
        }

        public static void d(@NotNull e r0, @NotNull AbsPlugin<?, ?> r1) {
            Intrinsics.checkNotNullParameter(r1, "plugin");
        }
    }

    <PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> void b(@NotNull AbsPlugin<?, ?> r1, @NotNull PAGE r2, @NotNull CONTEXT r3);

    void c(@NotNull AbsPlugin<?, ?> r1);

    void e(@NotNull AbsPlugin<?, ?> r1);

    @NotNull
    Map<Class<? extends d0>, Class<? extends d0>> i(@NotNull AbsPlugin<?, ?> r1);
}
