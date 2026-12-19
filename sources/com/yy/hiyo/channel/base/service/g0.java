package com.yy.hiyo.channel.base.service;

import com.yy.hiyo.channel.base.bean.FamilyData;
import com.yy.hiyo.channel.base.bean.FamilyGateInfo;
import java.util.List;
import net.ihago.channel.srv.mgr.GetFamilyConditionRes;
import net.ihago.channel.srv.mgr.GetFamilyModifyLimitRes;
import net.ihago.money.api.family.FamilyLvConf;
import net.ihago.money.api.family.GetFamilyProfileRes;
import net.ihago.money.api.family.IsAlmostDisbandRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface g0 {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(g0 r0, String r1, String r2, com.yy.appbase.common.e r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = null;
        L6:
            r0.W6(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callJoinInFamily");
        }
    }

    void Ab(@Nullable com.yy.appbase.callback.b<Boolean> r1);

    void B9(@NotNull String r1, long r2, @Nullable com.yy.appbase.common.e<GetFamilyConditionRes> r4);

    void Ea(@Nullable v1 r1);

    void F5(@NotNull String r1, @Nullable com.yy.appbase.callback.b<List<com.yy.hiyo.channel.base.bean.f1>> r2);

    void Gc(@NotNull String r1, @Nullable com.yy.appbase.common.e<GetFamilyModifyLimitRes> r2);

    @Nullable
    com.yy.hiyo.channel.base.bean.y Qd();

    void W6(@NotNull String r1, @NotNull String r2, @Nullable com.yy.appbase.common.e<Boolean> r3);

    void f(@NotNull FamilyGateInfo r1, @NotNull y.k r2);

    void gd(@NotNull String r1, @Nullable i0 r2);

    void h5(@Nullable h0 r1);

    void j9(@NotNull String r1, @Nullable com.yy.appbase.common.e<IsAlmostDisbandRes> r2);

    void ja(@NotNull com.yy.hiyo.channel.base.bean.family.a r1, @NotNull com.yy.appbase.common.e<Long> r2);

    @NotNull
    FamilyData k0();

    void s8(@NotNull l0 r1);

    void t6(long r1, @Nullable com.yy.appbase.callback.b<com.yy.hiyo.channel.base.bean.z> r3);

    void u0(@NotNull GetFamilyProfileRes r1);

    @NotNull
    androidx.lifecycle.t<FamilyLvConf> wf(int r1);

    @Nullable
    com.yy.hiyo.channel.base.bean.z y6();
}
