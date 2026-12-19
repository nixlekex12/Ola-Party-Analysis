package com.yy.hiyo.wallet.base.revenue.ad;

import android.content.Context;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import net.ihago.money.api.ad3d.GetMotionRes;
import net.ihago.money.api.ad3d.GetSeatRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface c extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(c r0, String r1, com.yy.appbase.push.pushhiido.a r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.cd(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMotion");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(c r0, String r1, com.yy.appbase.push.pushhiido.a r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.uy(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSeat");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void c(c r0, com.yy.hiyo.wallet.base.revenue.ad.a r1, com.yy.appbase.push.pushhiido.a r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.ze(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAd");
        }
    }

    void AD(int r1);

    @Nullable
    Seat3dExpandData E6(long r1);

    void UL(@NotNull String r1, @NotNull Seat3dExpandData r2, @NotNull IComGameCallAppCallBack r3);

    void cd(@NotNull String r1, @Nullable com.yy.appbase.push.pushhiido.a<GetMotionRes> r2);

    void destroy();

    @NotNull
    AdModuleData getData();

    void r9(@NotNull String r1, @NotNull Context r2);

    void uy(@NotNull String r1, @Nullable com.yy.appbase.push.pushhiido.a<GetSeatRes> r2);

    void ze(@NotNull com.yy.hiyo.wallet.base.revenue.ad.a r1, @Nullable com.yy.appbase.push.pushhiido.a<Boolean> r2);
}
