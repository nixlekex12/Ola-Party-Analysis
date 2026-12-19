package com.yy.game.gamemodule.pkgame.gameresult.coin;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.coins.base.CoinActivityInfo;
import com.yy.hiyo.coins.base.GameCoinStateData;
import com.yy.hiyo.coins.base.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final List<CoinActivityInfo> b = null;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.coin.a$a, reason: collision with other inner class name */
    public static final class C0889a implements com.yy.appbase.callback.b<List<? extends CoinActivityInfo>> {
        C0889a() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends CoinActivityInfo> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            m.d(com.yy.appbase.extensions.b.a(this), "getCoinActivities error,msg:" + r4 + ", erroCode:" + r3, new Object[0]);
        }

        public void a(@Nullable List<CoinActivityInfo> r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L6;
            a.a().clear();
            a.a().addAll(r2);
            return;
        }
    }

    static {
        a = new a();
        b = new ArrayList();
    }

    private a() {
    }

    public static final /* synthetic */ List a() {
        return b;
    }

    public final void b(boolean r7, @NotNull h r8, @NotNull e r9) {
        Intrinsics.checkNotNullParameter(r8, "dialogLinkManager");
        Intrinsics.checkNotNullParameter(r9, "callback");
        if (r7 == false) goto L46;
        c0 r10 = ServiceManagerProxy.d();
        if (r10 == null) goto L12;
        g r11 = (g) r10.U(g.class);
        if (r11 == null) goto L12;
        GameCoinStateData r12 = r11.CL();
        if (r12 == null) goto L12;
        long r2 = r12.gameCoinCount;
    L14:
        if (r2 < 2000) goto L46;
        c0 r13 = ServiceManagerProxy.d();
        if (r13 == null) goto L21;
        h0 r14 = (h0) r13.U(h0.class);
        if (r14 == null) goto L21;
        String r15 = r14.je("hago_coin_visited");
    L23:
        if (r15 != null) goto L25;
    L28:
        boolean r3 = true;
    L29:
        if (r3 == false) goto L32;
        r15 = "0";
    L32:
        if (Integer.parseInt(r15) > 0) goto L46;
        long r4 = d1.m("last_show_coin_game_guide_time");
        if (r4 > 0) goto L37;
    L39:
        int r1 = d1.k("has_show_coin_game_guide_times");
        if (r1 >= 3) goto L46;
        List<CoinActivityInfo> r5 = b;
        if (r5.size() <= 0) goto L46;
        r8.x(new d(r5, r9));
        b.a.c();
        d1.x("last_show_coin_game_guide_time", System.currentTimeMillis());
        d1.w("has_show_coin_game_guide_times", r1 + 1);
        return;
    L37:
        if (s1.r(r4, System.currentTimeMillis()) == false) goto L39;
    L25:
        if (r15.length() == 0) goto L28;
        r3 = false;
    L21:
        r15 = null;
    L12:
        r2 = 0;
    L46:
        r9.a();
    }

    public final void c() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        g r1 = (g) r0.U(g.class);
        if (r1 == null) goto L9;
        r1.ae("coinGame", new C0889a());
        return;
    L9:
        return;
    }
}
