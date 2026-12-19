package com.yy.hiyo.coins.gamecoins;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.l0;
import com.yy.hiyo.game.base.bean.GameInfo;
import net.ihago.act.api.goldcoingame.SystemAwardInfo;

/* JADX INFO: loaded from: classes5.dex */
public class a0 {
    private static boolean a;

    class a implements Runnable {
        final /* synthetic */ e a;
        final /* synthetic */ GameInfo b;

        a(e r1, GameInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b, false);
        }
    }

    class b implements com.yy.appbase.callback.b<com.yy.hiyo.coins.base.i> {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h b;
        final /* synthetic */ e c;

        b(GameInfo r1, com.yy.framework.core.ui.dialog.frame.h r2, e r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.coins.base.i r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            a0.a(this.a, this.b, this.c);
        }

        public void a(com.yy.hiyo.coins.base.i r2, Object... r3) {
            a0.a(this.a, this.b, this.c);
        }
    }

    class c implements com.yy.hiyo.coins.gamecoins.interfaces.h {
        final /* synthetic */ w a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h c;
        final /* synthetic */ com.yy.hiyo.coins.base.d d;
        final /* synthetic */ e e;

        class a implements l0 {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.ui.dialog.l0
            public void onOk() {
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "subsidy_notenough_window_btn_click"));
            }
        }

        class b implements l0 {
            final /* synthetic */ SystemAwardInfo a;
            final /* synthetic */ c b;

            b(c r1, SystemAwardInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.appbase.ui.dialog.l0
            public void onOk() {
                c r0 = this.b;
                e r1 = r0.e;
                GameInfo r2 = r0.b;
                r1.a(r2, a0.b(r2));
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "subsidy_window_btn_click").p("subsidy_times", String.valueOf(this.a.times)));
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.coins.gamecoins.a0$c$c, reason: collision with other inner class name */
        class C1779c implements l0 {
            final /* synthetic */ c a;

            C1779c(c r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.ui.dialog.l0
            public void onOk() {
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "subsidy_notenough_window_btn_click"));
            }
        }

        c(w r1, GameInfo r2, com.yy.framework.core.ui.dialog.frame.h r3, com.yy.hiyo.coins.base.d r4, e r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.h
        public void a(SystemAwardInfo r8) {
            if (this.a.z(this.b) == true) goto L9;
            com.yy.base.featurelog.d.b("FTGameCoins", "PreEntryCoinsGameUtil onGetSystemAward resp not EnoughCoins", new Object[0]);
            if (this.c == null) goto L7;
            this.c.x(new com.yy.hiyo.coins.gamecoins.dialog.i(this.d.c(), new a(this)));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "subsidy_notenough_window_show"));
        L7:
            this.e.b(this.b);
        L11:
            a0.c(false);
            return;
        L9:
            if (this.c == null) goto L11;
            this.c.x(new com.yy.hiyo.coins.gamecoins.dialog.h(r8.coins.intValue(), r8.times + "/" + r8.total, new b(this, r8)));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "subsidy_window_show").p("subsidy_times", String.valueOf(r8.times)));
            goto L11
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.h
        public void onFailed() {
            if (this.c == null) goto L5;
            this.c.x(new com.yy.hiyo.coins.gamecoins.dialog.i(this.d.c(), new C1779c(this)));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "subsidy_notenough_window_show"));
        L5:
            this.e.b(this.b);
            a0.c(false);
        }
    }

    class d implements Runnable {
        final /* synthetic */ e a;
        final /* synthetic */ GameInfo b;

        d(e r1, GameInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            e r0 = this.a;
            GameInfo r1 = this.b;
            r0.a(r1, a0.b(r1));
        }
    }

    public interface e {
        void a(GameInfo r1, boolean r2);

        void b(GameInfo r1);
    }

    static {
    }

    static /* synthetic */ void a(GameInfo r0, com.yy.framework.core.ui.dialog.frame.h r1, e r2) {
        f(r0, r1, r2);
    }

    static /* synthetic */ boolean b(GameInfo r0) {
        return d(r0);
    }

    static /* synthetic */ boolean c(boolean r0) {
        a = r0;
        return r0;
    }

    private static boolean d(GameInfo r0) {
        if (r0 != null) goto L4;
        return false;
    L4:
        if (r0.isGoldMode() == true) goto L6;
        return false;
    L6:
        if (com.yy.hiyo.coins.base.c.b() == true) goto L12;
        return true;
    L12:
        return false;
    }

    public static void e(GameInfo r5, boolean r6, com.yy.framework.core.ui.dialog.frame.h r7, e r8) {
        if (r5 == null) goto L18;
        if (r8 == null) goto L18;
        if (r5.isGoldMode() == true) goto L10;
        com.yy.base.logger.m.o();
        com.yy.base.taskexecutor.u.W(new a(r8, r5));
        return;
    L10:
        com.yy.base.featurelog.d.b("FTGameCoins", "PreEntryCoinsGameUtil gameId: %s  refreshCoins: %s isRequest: %s", new Object[]{r5.getGid(), Boolean.valueOf(r6), Boolean.valueOf(a)});
        if (a == false) goto L13;
        return;
    L13:
        a = true;
        if (r6 == false) goto L16;
        ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).H6(new b(r5, r7, r8), true);
        return;
    L16:
        f(r5, r7, r8);
        return;
    L18:
        com.yy.base.featurelog.d.b("FTGameCoins", "PreEntryCoinsGameUtil info or coinsGameCheck is null", new Object[0]);
    }

    private static void f(GameInfo r8, com.yy.framework.core.ui.dialog.frame.h r9, e r10) {
        w r1 = (w) ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).kn();
        com.yy.hiyo.coins.base.d r6 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).wi();
        if (r1.z(r8) == true) goto L5;
        com.yy.base.featurelog.d.b("FTGameCoins", "PreEntryCoinsGameUtil realPreEntryCoinsGame not EnoughCoins, try GetSystemAward", new Object[0]);
        r1.K(new c(r1, r8, r9, r6, r10));
        return;
    L5:
        a = false;
        com.yy.base.taskexecutor.u.W(new d(r10, r8));
    }
}
