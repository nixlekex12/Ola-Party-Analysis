package com.yy.hiyo.wallet.base;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface p extends com.hgrouter.service.b {

    public interface a {
    }

    public interface b<T> extends a {

        public static final class a {
            public static <T> void a(@NotNull b<T> r0, @NotNull List<Long> r1, boolean r2, @NotNull com.yy.hiyo.wallet.base.revenue.privilege.c<Map<Long, T>> r3) {
                Intrinsics.checkNotNullParameter(r1, "uids");
                Intrinsics.checkNotNullParameter(r3, "callback");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void b(b r0, List r1, boolean r2, com.yy.hiyo.wallet.base.revenue.privilege.c r3, int r4, Object r5) {
                if (r5 != null) goto L12;
                if ((r4 & 2) == 0) goto L7;
                r2 = false;
            L7:
                if ((r4 & 4) == 0) goto L9;
                r3 = new com.yy.hiyo.wallet.base.revenue.privilege.b();
            L9:
                r0.b(r1, r2, r3);
                return;
            L12:
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchMultiUserPrivilege");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void c(b r0, long r1, boolean r3, com.yy.hiyo.wallet.base.revenue.privilege.c r4, int r5, Object r6) {
                if (r6 != null) goto L12;
                if ((r5 & 2) == 0) goto L7;
                r3 = false;
            L7:
                if ((r5 & 4) == 0) goto L9;
                r4 = new com.yy.hiyo.wallet.base.revenue.privilege.b();
            L9:
                r0.d(r1, r3, r4);
                return;
            L12:
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchUserPrivilege");
            }

            public static /* synthetic */ Object d(b r0, long r1, boolean r3, int r4, Object r5) {
                if (r5 != null) goto L9;
                if ((r4 & 2) == 0) goto L7;
                r3 = false;
            L7:
                return r0.a(r1, r3);
            L9:
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserPrivilegeByCache");
            }
        }

        @Nullable
        T a(long r1, boolean r3);

        void b(@NotNull List<Long> r1, boolean r2, @NotNull com.yy.hiyo.wallet.base.revenue.privilege.c<Map<Long, T>> r3);

        void d(long r1, boolean r3, @NotNull com.yy.hiyo.wallet.base.revenue.privilege.c<T> r4);
    }

    public interface c<T extends com.yy.hiyo.wallet.base.revenue.privilege.a> extends b<T> {

        public static final class a {
            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void a(c r0, com.yy.hiyo.wallet.base.revenue.privilege.c r1, int r2, Object r3) {
                if (r3 != null) goto L9;
                if ((r2 & 1) == 0) goto L6;
                r1 = new com.yy.hiyo.wallet.base.revenue.privilege.b();
            L6:
                r0.c(r1);
                return;
            L9:
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchConfigs");
            }

            public static <T extends com.yy.hiyo.wallet.base.revenue.privilege.a> void b(@NotNull c<T> r1, @NotNull List<Long> r2, boolean r3, @NotNull com.yy.hiyo.wallet.base.revenue.privilege.c<Map<Long, T>> r4) {
                Intrinsics.checkNotNullParameter(r2, "uids");
                Intrinsics.checkNotNullParameter(r4, "callback");
                b.a.a(r1, r2, r3, r4);
            }
        }

        void c(@NotNull com.yy.hiyo.wallet.base.revenue.privilege.c<List<T>> r1);
    }

    @Nullable
    <T extends a> T U(@NotNull Class<T> r1);
}
