package com.duowan.hiyo.dress.base;

import android.content.Context;
import com.duowan.hiyo.dress.base.bean.DressCustomizationOperationInfo;
import com.duowan.hiyo.dress.base.bean.DressResourceInfo;
import com.duowan.hiyo.dress.base.bean.DressUpInfo;
import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.duowan.hiyo.dress.base.bean.g;
import com.duowan.hiyo.dress.base.bean.j;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import commodity.CommodityType;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ void a(b r0, String r1, List r2, boolean r3, n r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 4) == 0) goto L6;
            r3 = true;
        L6:
            r0.Xz(r1, r2, r3, r4);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserDressing");
        }

        public static void b(@NotNull b r1, long r2, @NotNull com.yy.base.callback.a<j> r4) {
            Intrinsics.checkNotNullParameter(r4, "callback");
            r1.PN(r2, CommodityType.CommodityTypeMount.getValue(), r4);
        }
    }

    void Bp(@NotNull List<DressUpItem> r1, @NotNull Function1<? super Map<DressUpItem, CommodityItem>, Unit> r2);

    void FF(int r1, @NotNull String r2, @NotNull String r3);

    void Fx(long r1, @NotNull com.yy.base.callback.a<Long> r3);

    void Iy(@NotNull Function1<? super DressUpListInfo, Unit> r1);

    void PN(long r1, int r3, @NotNull com.yy.base.callback.a<j> r4);

    void QN();

    @NotNull
    DressResourceInfo X7(@NotNull String r1);

    void Xz(@NotNull String r1, @NotNull List<Long> r2, boolean r3, @NotNull n<? super Integer, ? super String, ? super List<DressUpListInfo>, Unit> r4);

    boolean Yc();

    void aD(@NotNull String r1, @Nullable Function2<? super Integer, ? super Integer, Unit> r2);

    void bc(@Nullable Function2<? super Integer, ? super String, Unit> r1);

    void c2(@NotNull com.duowan.hiyo.dress.base.bean.b r1, @NotNull n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.bean.c, Unit> r2);

    void e1(@Nullable DressCustomizationOperationInfo r1);

    void gw(@NotNull g r1);

    void ht(long r1, @NotNull com.yy.base.callback.a<j> r3);

    void hw(@NotNull String r1);

    @NotNull
    List<DressResourceInfo> l2(@NotNull List<String> r1);

    void nh(@NotNull Function1<? super DressUpListInfo, Unit> r1);

    @NotNull
    com.duowan.hiyo.dress.base.dresspage.c rd(@NotNull com.duowan.hiyo.dress.base.dresspage.a r1, @NotNull com.duowan.hiyo.dress.base.dresspage.b r2);

    void rr(@NotNull List<? extends com.duowan.hiyo.virtualmall.resource.a> r1, @NotNull n<? super Integer, ? super String, ? super List<DressUpInfo>, Unit> r2);

    boolean s0(@NotNull g r1);

    @NotNull
    com.duowan.hiyo.dress.base.bean.e sN();

    @NotNull
    com.duowan.hiyo.dress.base.bean.d ud();

    void uf();

    void va(@NotNull Context r1, @NotNull String r2, @NotNull String r3, @NotNull Function1<? super Integer, Unit> r4);

    void y0();

    void yv(@NotNull String r1, @NotNull com.duowan.hiyo.dress.base.bean.e r2);
}
