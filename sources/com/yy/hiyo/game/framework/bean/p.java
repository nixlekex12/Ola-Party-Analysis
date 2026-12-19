package com.yy.hiyo.game.framework.bean;

import androidx.annotation.NonNull;
import com.yy.appbase.data.GameResultDBBean;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.GameResultBean;
import com.yy.hiyo.game.base.GameWinDBQueryResult;
import com.yy.hiyo.game.base.GameWinLossResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public class p {

    class a implements Runnable {
        final /* synthetic */ GameResultBean a;
        final /* synthetic */ com.yy.appbase.data.j b;
        final /* synthetic */ p c;

        a(p r1, GameResultBean r2, com.yy.appbase.data.j r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            GameResultDBBean.b r0 = GameResultDBBean.newBuilder();
            r0.m(this.a.getGameID()).p(this.a.getResultTime().longValue()).q(com.yy.base.utils.json.a.o(this.a.getUsers())).o(com.yy.base.utils.json.a.o(this.a.getLosers())).n(this.a.isExitFromGame()).r(com.yy.base.utils.json.a.o(this.a.getWinners()));
            GameResultDBBean r1 = r0.l();
            this.b.u(r1);
        }
    }

    class b implements Runnable {
        final /* synthetic */ GameResultBean a;
        final /* synthetic */ p b;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                y r0 = y.a(GameNotificationDef.GAME_RESULT_INSEAT_SUCCESS);
                r0.b = this.a.a;
                z.i().l(r0);
            }
        }

        b(p r1, GameResultBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.W(new a(this));
        }
    }

    class c implements androidx.core.util.a<Throwable> {
        final /* synthetic */ p a;

        c(p r1) {
            this.a = r1;
        }

        public void a(Throwable r3) {
            com.yy.base.logger.m.l("GameResultDb", "something is wrong " + r3.getMessage(), new Object[0]);
        }

        @Override // androidx.core.util.a
        public /* bridge */ /* synthetic */ void accept(Throwable r1) {
            a(r1);
        }
    }

    class d implements androidx.core.util.a<GameWinDBQueryResult.Builder> {
        final /* synthetic */ p a;

        d(p r1) {
            this.a = r1;
        }

        public void a(GameWinDBQueryResult.Builder r2) {
            y r0 = y.a(GameNotificationDef.GAME_WIN_COUNT);
            r0.b = r2.build();
            z.i().l(r0);
        }

        @Override // androidx.core.util.a
        public /* bridge */ /* synthetic */ void accept(GameWinDBQueryResult.Builder r1) {
            a(r1);
        }
    }

    class e implements androidx.arch.core.util.a<List<Object>, GameWinDBQueryResult.Builder> {
        final /* synthetic */ GameResultBean a;
        final /* synthetic */ p b;

        e(p r1, GameResultBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.arch.core.util.a
        public /* bridge */ /* synthetic */ GameWinDBQueryResult.Builder apply(List<Object> r1) {
            return b(r1);
        }

        public GameWinDBQueryResult.Builder b(List<Object> r6) {
            GameResultDBBean r0 = GameResultDBBean.newBuilder().m(this.a.getGameID()).q(com.yy.base.utils.json.a.o(this.a.getUsers())).r(com.yy.base.utils.json.a.o(this.a.getWinners())).m(this.a.getGameID()).l();
            Iterator<Object> r7 = r6.iterator();
            int r1 = 0;
        L4:
            if (r7.hasNext() == false) goto L13;
            Object r2 = r7.next();
            if ((r2 instanceof GameResultDBBean) == false) goto L4;
            GameResultDBBean r3 = (GameResultDBBean) r2;
            if (r3.getUsers().equals(r0.getUsers()) == false) goto L4;
            if (r3.getWinners().equals(r0.getWinners()) == false) goto L4;
            r1 = r1 + 1;
            goto L4
        L13:
            GameWinDBQueryResult.Builder r8 = GameWinDBQueryResult.newBuilder();
            r8.gameWinnerCount(r1);
            r8.gameResultBean(this.a);
            return r8;
        }
    }

    class f implements androidx.core.util.a<List<Map<String, GameWinLossResult>>> {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ p b;

        f(p r1, com.yy.appbase.callback.b r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(List<Map<String, GameWinLossResult>> r5) {
            com.yy.base.logger.m.l("GameResultDb", "query win loss count success!", new Object[0]);
            this.a.O1(r5, new Object[0]);
        }

        @Override // androidx.core.util.a
        public /* bridge */ /* synthetic */ void accept(List<Map<String, GameWinLossResult>> r1) {
            a(r1);
        }
    }

    class g implements androidx.core.util.a<Throwable> {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ p b;

        g(p r1, com.yy.appbase.callback.b r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Throwable r5) {
            com.yy.base.logger.m.l("GameResultDb", "something is wrong " + r5.getMessage(), new Object[0]);
            this.a.W8(-1, r5.getMessage(), new Object[0]);
        }

        @Override // androidx.core.util.a
        public /* bridge */ /* synthetic */ void accept(Throwable r1) {
            a(r1);
        }
    }

    class h implements androidx.arch.core.util.a<List<Object>, List<Map<String, GameWinLossResult>>> {
        final /* synthetic */ List a;
        final /* synthetic */ List b;
        final /* synthetic */ p c;

        h(p r1, List r2, List r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // androidx.arch.core.util.a
        public /* bridge */ /* synthetic */ List<Map<String, GameWinLossResult>> apply(List<Object> r1) {
            return b(r1);
        }

        public List<Map<String, GameWinLossResult>> b(List<Object> r21) {
            ArrayList r1 = new ArrayList(this.a);
            Collections.sort(r1);
            String r2 = com.yy.base.utils.json.a.o(r1);
            ArrayList r3 = new ArrayList();
            ArrayList r4 = new ArrayList();
            Iterator r5 = this.b.iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            ArrayList r6 = new ArrayList((List) r5.next());
            Collections.sort(r6);
            r4.add(com.yy.base.utils.json.a.o(r6));
            r3.add(new HashMap());
            goto L4
        L6:
            Iterator<Object> r7 = r21.iterator();
        L8:
            if (r7.hasNext() == false) goto L35;
            Object r8 = r7.next();
            if ((r8 instanceof GameResultDBBean) == false) goto L8;
            GameResultDBBean r9 = (GameResultDBBean) r8;
            String r15 = r9.getGameid();
            if (r15 == null) goto L8;
            if (r9.getUsers() == null) goto L8;
            if (r9.getWinners() == null) goto L8;
            if (r9.getLoses() == null) goto L8;
            if (r9.getUsers().equals(r2) == false) goto L8;
            int r14 = 0;
        L26:
            if (r14 >= r4.size()) goto L8;
            String r10 = (String) r4.get(r14);
            Map r13 = (Map) r3.get(r14);
            boolean r11 = r9.getWinners().equals(r10);
            GameWinLossResult r12 = (GameWinLossResult) r13.get(r15);
            if (r12 != null) goto L30;
            List r16 = this.a;
            List r17 = (List) this.b.get(r14);
            int r18 = !r11 ? 1 : 0;
            boolean r19 = r9.isExitFromGame();
            Map r110 = r13;
            int r111 = r14;
            r12 = new GameWinLossResult(r15, r16, r17, 1, r11 ? 1 : 0, r18, 0, r19);
        L34:
            r110.put(r15, r12);
            r14 = r111 + 1;
            goto L26
        L30:
            r110 = r13;
            r111 = r14;
            if (r11 == false) goto L33;
            r12.setWinCount(r12.getWinCount() + 1);
            goto L34
        L33:
            r12.setLossCount(r12.getLossCount() + 1);
            goto L34
        L35:
            return r3;
        }
    }

    class i implements Runnable {
        final /* synthetic */ com.yy.appbase.data.j a;
        final /* synthetic */ GameResultBean b;
        final /* synthetic */ p c;

        class a implements com.yy.appbase.data.j.l {
            final /* synthetic */ List a;
            final /* synthetic */ i b;

            a(i r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.appbase.data.j.l
            public void a(ArrayList r7) {
                Iterator r8 = r7.iterator();
            L4:
                if (r8.hasNext() == false) goto L10;
                Object r0 = r8.next();
                if ((r0 instanceof GameResultDBBean) == false) goto L4;
                GameResultDBBean r1 = (GameResultDBBean) r0;
                if (r1.getPlayTime() > this.b.b.getResultTime().longValue()) goto L4;
                this.a.add(Long.valueOf(r1.getPlayTime()));
                goto L4
            L10:
                this.b.a.x(this.a);
            }
        }

        i(p r1, com.yy.appbase.data.j r2, GameResultBean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = new ArrayList();
            this.a.F(new a(this, r0));
        }
    }

    private static class j {
        private static final p a = null;

        static {
            a = new p(null);
        }

        static /* synthetic */ p a() {
            return a;
        }
    }

    private p() {
    }

    /* synthetic */ p(a r1) {
        this();
    }

    public static /* synthetic */ com.yy.base.taskexecutor.job.f a(com.yy.appbase.data.j r0, Unit r1) {
        return k(r0, r1);
    }

    public static /* synthetic */ void b(com.yy.appbase.data.j r0, com.yy.base.taskexecutor.job.e r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void c(com.yy.appbase.data.j r0, com.yy.base.taskexecutor.job.e r1) {
        h(r0, r1);
    }

    public static /* synthetic */ com.yy.base.taskexecutor.job.f d(com.yy.appbase.data.j r0) {
        return i(r0);
    }

    public static final p f() {
        return j.a();
    }

    private static /* synthetic */ void h(com.yy.appbase.data.j r1, com.yy.base.taskexecutor.job.e r2) {
        Objects.requireNonNull(r2);
        r1.F(new o(r2));
    }

    private static /* synthetic */ com.yy.base.taskexecutor.job.f i(final com.yy.appbase.data.j r1) {
        return new n(r1);
    }

    private static /* synthetic */ void j(com.yy.appbase.data.j r1, com.yy.base.taskexecutor.job.e r2) {
        Objects.requireNonNull(r2);
        r1.F(new o(r2));
    }

    private static /* synthetic */ com.yy.base.taskexecutor.job.f k(final com.yy.appbase.data.j r0, Unit r1) {
        return new m(r0);
    }

    public void e(GameResultBean r4, com.yy.appbase.data.j r5) {
        com.yy.base.logger.m.l("GameResultDb", "delGameWinToday", new Object[0]);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r4 != null) goto L8;
        com.yy.base.logger.m.o();
        return;
    L8:
        u.q(new i(this, r5, r4));
    }

    public void g(GameResultBean r2, com.yy.appbase.data.j r3) {
        u.t(new a(this, r2, r3), new b(this, r2));
    }

    public void l(@NonNull final com.yy.appbase.data.j r3, @NonNull List<String> r4, @NonNull List<List<String>> r5, @NonNull com.yy.appbase.callback.b<List<Map<String, GameWinLossResult>>> r6) {
        com.yy.base.taskexecutor.job.a.e(Unit.a).d(new l(r3)).j().f(new h(this, r4, r5)).i().h(new f(this, r6), new g(this, r6));
    }

    public void m(GameResultBean r5, com.yy.appbase.data.j r6) {
        com.yy.base.logger.m.l("GameResultDb", "queryGameWin", new Object[0]);
        if (r5 != null) goto L6;
        com.yy.base.logger.m.o();
        return;
    L6:
        if (r6 != null) goto L8;
        return;
    L8:
        com.yy.base.logger.m.l("GameResultDb", "winners" + r5.getWinners(), new Object[0]);
        com.yy.base.taskexecutor.job.a.e(r6).d(new k()).j().f(new e(this, r5)).i().c(new d(this)).b(new c(this)).g();
    }
}
