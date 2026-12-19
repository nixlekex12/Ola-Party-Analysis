package com.yy.hiyo.cp.base;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.n;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.cp.base.bean.CpModuleData;
import com.yy.hiyo.cp.base.bean.CpSeatData;
import com.yy.hiyo.cp.base.bean.cpmicprivilege.CpMicHeadSvga;
import com.yy.hiyo.cp.base.bean.cpmicprivilege.CpMicPrivilegeData;
import com.yy.hiyo.cp.base.bean.d;
import com.yy.hiyo.cp.base.bean.e;
import com.yy.hiyo.cp.base.bean.f;
import com.yy.hiyo.cp.base.bean.g;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.couples.GetUserCpInfoRes;
import net.ihago.money.api.micwave.CpEffect;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface a extends com.hgrouter.service.b {

    /* JADX INFO: renamed from: com.yy.hiyo.cp.base.a$a, reason: collision with other inner class name */
    public static final class C1800a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r0, com.yy.base.callback.a r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.Jq(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCpMicEffect");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(a r0, com.yy.base.callback.a r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.zN(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCpMicEffectConfig");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void c(a r6, long r7, long r9, com.yy.base.callback.a r11, int r12, Object r13) {
            if (r13 != null) goto L9;
            if ((r12 & 4) == 0) goto L6;
            r11 = null;
        L6:
            r6.FB(r7, r9, r11);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqMeCpInfo");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void d(a r0, boolean r1, com.yy.base.callback.a r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.cu(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqMeCpList");
        }
    }

    public interface b {

        /* JADX INFO: renamed from: com.yy.hiyo.cp.base.a$b$a, reason: collision with other inner class name */
        public static final class C1801a {
            public static void a(@NotNull b r0, @NotNull com.yy.hiyo.cp.base.bean.b r1) {
                Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
            }

            public static void b(@NotNull b r0, @NotNull com.yy.hiyo.cp.base.bean.cpmicprivilege.b r1) {
                Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
            }

            public static void c(@NotNull b r0, @NotNull e r1) {
                Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
            }

            public static void d(@NotNull b r0, @NotNull e r1) {
                Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
            }

            public static void e(@NotNull b r0, @NotNull d r1) {
                Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
            }
        }

        void B7(@NotNull d r1);

        void D7(@NotNull e r1);

        void c5(@NotNull com.yy.hiyo.cp.base.bean.b r1);

        void mc(@NotNull com.yy.hiyo.cp.base.bean.cpmicprivilege.b r1);

        void r4(@NotNull e r1);
    }

    void FB(long r1, long r3, @Nullable com.yy.base.callback.a<GetUserCpInfoRes> r5);

    void G();

    @NotNull
    CpModuleData Iq();

    void Jq(@Nullable com.yy.base.callback.a<CpMicPrivilegeData> r1);

    @NotNull
    CpSeatData K5(boolean r1, @Nullable com.yy.appbase.callback.b<CpSeatData> r2);

    @NotNull
    CpMicHeadSvga KC(long r1, int r3);

    void Tp();

    void XB(@NotNull e0 r1, int r2);

    void aJ(@NotNull b r1);

    void cu(boolean r1, @Nullable com.yy.base.callback.a<n<f>> r2);

    @NotNull
    CpMicPrivilegeData fB();

    boolean gg(long r1);

    void h6(@NotNull List<CpEffect> r1);

    void l5(@NotNull b r1);

    void m2(@NotNull String r1);

    void uz(long r1, int r3, @Nullable com.yy.appbase.callback.b<g> r4);

    void zN(@Nullable com.yy.base.callback.a<com.yy.hiyo.cp.base.bean.cpmicprivilege.a> r1);
}
