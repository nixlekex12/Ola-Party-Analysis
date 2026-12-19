package com.yy.hiyo.wallet.prop.common.pannel;

import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftDesResponse;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import net.ihago.act.api.luckygift.GetPeriodPoolInfoRes;
import net.ihago.money.api.giftpanel.GetGiftDescriptionRes;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface x {

    public static final class a {
        public static /* synthetic */ void a(x r0, int r1, int r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = 0;
        L6:
            r0.f(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDecsVisibilityChange");
        }

        public static /* synthetic */ void b(x r0, GiftItemInfo r1, String r2, int r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = 0;
        L6:
            r0.g(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onGiftDesClick");
        }

        public static /* synthetic */ void c(x r0, GiftItemInfo r1, String r2, int r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = 0;
        L6:
            r0.e(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onGiftDesShow");
        }
    }

    void a(int r1, @Nullable com.yy.hiyo.proto.callback.k<GetGiftDescriptionRes> r2);

    void b();

    void c(int r1, @Nullable com.yy.appbase.callback.b<GiftDesResponse> r2);

    int d();

    void e(@Nullable GiftItemInfo r1, @Nullable String r2, int r3);

    void f(int r1, int r2);

    void g(@Nullable GiftItemInfo r1, @Nullable String r2, int r3);

    void h(int r1, @Nullable com.yy.hiyo.proto.callback.k<GetPeriodPoolInfoRes> r2);
}
