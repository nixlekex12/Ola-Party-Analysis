package com.joyy.hagorpc.internal;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.joyy.hagorpc.RPCCallException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface j {

    @Metadata
    public interface a {

        /* JADX INFO: renamed from: com.joyy.hagorpc.internal.j$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0567a {
            public static boolean a(@NotNull a r0) {
                return false;
            }

            public static boolean b(@NotNull a r0) {
                return true;
            }

            public static void c(@NotNull a r0, @NotNull com.joyy.hagorpc.r r1) {
                Intrinsics.checkNotNullParameter(r1, HiAnalyticsConstant.Direction.REQUEST);
            }
        }

        long a();

        void b(@NotNull com.joyy.hagorpc.r r1);

        boolean c(@NotNull RPCCallException r1);

        boolean d();

        void e(@NotNull com.joyy.hagorpc.s r1);

        boolean needToken();
    }

    @Metadata
    public interface b {
        void a(@NotNull String r1, int r2, @NotNull String r3, boolean r4);

        void b(@NotNull String r1);

        void c(@NotNull String r1);

        void d(@NotNull String r1, @NotNull byte[] r2);

        void e(@NotNull String r1);
    }

    void b(@NotNull com.joyy.hagorpc.b0 r1, @NotNull a r2);

    void refresh(@NotNull String r1);
}
