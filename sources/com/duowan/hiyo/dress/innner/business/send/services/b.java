package com.duowan.hiyo.dress.innner.business.send.services;

import biz.UserInfo;
import com.duowan.hiyo.dress.base.f;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import net.ihago.money.api.dressup.LatestRecvLog;
import net.ihago.money.api.roomnotify.GetDressUpPopRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(b r9, UserInfo r10, UserInfo r11, List r12, boolean r13, long r14, Function0 r16, int r17, Object r18) {
            if (r18 != null) goto L10;
            if ((r17 & 32) == 0) goto L6;
            Function0 r8 = null;
        L7:
            r9.vf(r10, r11, r12, r13, r14, r8);
            return;
        L6:
            r8 = r16;
            goto L7
        L10:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dealReceiveDressInfo");
        }
    }

    void B0(long r1, boolean r3, int r4, @NotNull String r5);

    void C1(@NotNull f r1);

    void E1();

    void Kf(@NotNull ShoppingCartData r1, @NotNull Function0<Unit> r2);

    boolean o1();

    void tE(@NotNull Function1<? super GetDressUpPopRes, Unit> r1);

    void vf(@NotNull UserInfo r1, @NotNull UserInfo r2, @NotNull List<LatestRecvLog> r3, boolean r4, long r5, @Nullable Function0<Unit> r7);
}
