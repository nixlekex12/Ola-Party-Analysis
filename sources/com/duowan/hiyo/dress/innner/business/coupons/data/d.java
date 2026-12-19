package com.duowan.hiyo.dress.innner.business.coupons.data;

import com.yy.base.event.kvo.list.KvoPageList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.money.api.dressup.CouponItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface d extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ List a(d r1, List r2, DressCouponState r3, Function1 r4, Function1 r5, int r6, Object r7) {
            if (r7 != null) goto L12;
            if ((r6 & 4) == 0) goto L7;
            r4 = null;
        L7:
            if ((r6 & 8) == 0) goto L10;
            r5 = null;
        L10:
            return r1.wz(r2, r3, r4, r5);
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCoupons");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ KvoPageList b(d r1, DressCouponState r2, KvoPageList r3, Function1 r4, Function1 r5, int r6, Object r7) {
            if (r7 != null) goto L15;
            if ((r6 & 2) == 0) goto L7;
            r3 = null;
        L7:
            if ((r6 & 4) == 0) goto L10;
            r4 = null;
        L10:
            if ((r6 & 8) == 0) goto L13;
            r5 = null;
        L13:
            return r1.BB(r2, r3, r4, r5);
        L15:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqCouponsWithState");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DressCouponsData c(d r4, boolean r5, long r6, Function1 r8, Function1 r9, Function1 r10, int r11, Object r12) {
            if (r12 != null) goto L24;
            if ((r11 & 1) == 0) goto L7;
            r5 = true;
        L7:
            if ((r11 & 2) == 0) goto L9;
            r6 = -1;
        L9:
            long r0 = r6;
            if ((r11 & 4) == 0) goto L12;
            Function1 r13 = null;
        L14:
            if ((r11 & 8) == 0) goto L16;
            Function1 r2 = null;
        L18:
            if ((r11 & 16) == 0) goto L20;
            Function1 r3 = null;
        L22:
            return r4.Yu(r5, r0, r13, r2, r3);
        L20:
            r3 = r10;
            goto L22
        L16:
            r2 = r9;
            goto L18
        L12:
            r13 = r8;
            goto L14
        L24:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqMyCoupons");
        }
    }

    @NotNull
    KvoPageList<DressCouponItem> BB(@NotNull DressCouponState r1, @Nullable KvoPageList<DressCouponItem> r2, @Nullable Function1<? super DressCouponsData, Unit> r3, @Nullable Function1<? super DressCouponsData, Unit> r4);

    @NotNull
    DressCouponsData Yu(boolean r1, long r2, @Nullable Function1<? super DressCouponsData, Unit> r4, @Nullable Function1<? super DressCouponsData, Unit> r5, @Nullable Function1<? super DressCouponsData, Unit> r6);

    @NotNull
    List<DressCouponItem> wz(@NotNull List<CouponItem> r1, @NotNull DressCouponState r2, @Nullable Function1<? super List<? extends DressCouponItem>, Unit> r3, @Nullable Function1<? super List<? extends DressCouponItem>, Unit> r4);
}
