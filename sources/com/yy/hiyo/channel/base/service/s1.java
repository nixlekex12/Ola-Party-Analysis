package com.yy.hiyo.channel.base.service;

import com.yy.hiyo.channel.base.bean.ActionItemData;
import com.yy.hiyo.channel.base.bean.Party3dData;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface s1 {

    public static final class a {
        public static /* synthetic */ void a(s1 r0, Function0 r1, int r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = 0;
        L6:
            r0.wc(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkNeedDelayLoadCompleted");
        }
    }

    void A3(boolean r1);

    void D1(boolean r1);

    @NotNull
    List<ActionItemData> Hc();

    void I1(@Nullable Map<String, Object> r1);

    boolean If();

    @NotNull
    h J1();

    boolean K2();

    @Nullable
    Map<String, Object> L9();

    @NotNull
    Party3dData.SwitchType R1();

    int Ue();

    void V1();

    void Z2(@NotNull Party3dData.SwitchType r1);

    @NotNull
    Party3dData a();

    void b6(boolean r1);

    @NotNull
    List<ActionItemData> j8();

    boolean m1(@Nullable ActionItemData r1);

    void n5();

    void q2(int r1);

    void resetData();

    void sc();

    void v1(@NotNull ActionItemData r1, boolean r2, @Nullable com.yy.base.callback.a<Boolean> r3);

    void v9(boolean r1);

    void wc(@NotNull Function0<Unit> r1, int r2);

    boolean yb(@Nullable String r1);

    int z7();
}
