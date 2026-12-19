package com.yy.hiyo.wallet.gold.goldpresent;

import androidx.annotation.NonNull;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.r;
import net.ihago.money.api.gamecoin.GetGiveCoinReq;
import net.ihago.money.api.gamecoin.GetGiveCoinRes;
import net.ihago.money.api.gamecoin.GetJoinCoinReq;
import net.ihago.money.api.gamecoin.GetJoinCoinRes;

/* JADX INFO: loaded from: classes9.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.gold.goldpresent.a$a, reason: collision with other inner class name */
    class C2481a extends com.yy.hiyo.proto.callback.d<GetJoinCoinRes> {
        final /* synthetic */ d d;
        final /* synthetic */ a f;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.gold.goldpresent.a$a$a, reason: collision with other inner class name */
        class RunnableC2482a implements Runnable {
            final /* synthetic */ C2481a a;

            RunnableC2482a(C2481a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.a();
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.gold.goldpresent.a$a$b */
        class b implements Runnable {
            final /* synthetic */ C2481a a;

            b(C2481a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.a();
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.gold.goldpresent.a$a$c */
        class c implements Runnable {
            final /* synthetic */ GetJoinCoinRes a;
            final /* synthetic */ C2481a b;

            c(C2481a r1, GetJoinCoinRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.b.d == null) goto L6;
                com.yy.base.featurelog.d.b("GameGoldPresentationModel", "get join coins success,new coins:%s", new Object[]{this.a.game_coin});
                this.b.d.b(this.a.game_coin.longValue(), this.a.add_coin.longValue(), this.a.join_id.longValue());
                return;
            }
        }

        C2481a(a r1, d r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.featurelog.d.b("GameGoldPresentationModel", "get join coins 结果:%s", new Object[]{Integer.valueOf(r4)});
            u.W(new b(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("GameGoldPresentationModel", "get join coins 结果: timeout", new Object[0]);
            u.W(new RunnableC2482a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetJoinCoinRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetJoinCoinRes r3, long r4, String r6) {
            super.l(r3, r4, r6);
            com.yy.base.featurelog.d.b("GameGoldPresentationModel", "get join coins 结果:%s", new Object[]{Long.valueOf(r4)});
            if (r.u(r4) == false) goto L6;
            this.d.a();
            return;
        L6:
            u.W(new c(this, r3));
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<GetGiveCoinRes> {
        final /* synthetic */ c d;
        final /* synthetic */ a f;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.gold.goldpresent.a$b$a, reason: collision with other inner class name */
        class RunnableC2483a implements Runnable {
            final /* synthetic */ b a;

            RunnableC2483a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.a();
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.gold.goldpresent.a$b$b, reason: collision with other inner class name */
        class RunnableC2484b implements Runnable {
            final /* synthetic */ b a;

            RunnableC2484b(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.a();
            }
        }

        class c implements Runnable {
            final /* synthetic */ GetGiveCoinRes a;
            final /* synthetic */ b b;

            c(b r1, GetGiveCoinRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.b.d == null) goto L6;
                com.yy.base.featurelog.d.b("GameGoldPresentationModel", "get give coins success,new coins:%s", new Object[]{this.a.game_coin});
                this.b.d.b(this.a.game_coin.longValue(), this.a.add_coin.longValue());
                return;
            }
        }

        b(a r1, c r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.featurelog.d.b("GameGoldPresentationModel", "get give coins 结果:%s", new Object[]{Integer.valueOf(r4)});
            u.W(new RunnableC2484b(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("GameGoldPresentationModel", "get give coins 结果: timeout", new Object[0]);
            u.W(new RunnableC2483a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetGiveCoinRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetGiveCoinRes r1, long r2, String r4) {
            super.l(r1, r2, r4);
            u.W(new c(this, r1));
        }
    }

    interface c {
        void a();

        void b(long r1, long r3);
    }

    interface d {
        void a();

        void b(long r1, long r3, long r5);
    }

    public a() {
    }

    public void a(c r4, long r5) {
        GetGiveCoinReq r6 = new GetGiveCoinReq.Builder().sequence(Long.valueOf(System.currentTimeMillis())).id(Long.valueOf(r5)).build();
        r.o().M(r6, new b(this, r4));
    }

    public void b(d r2, long r3, String r5) {
        GetJoinCoinReq r4 = new GetJoinCoinReq.Builder().game_id(r5).id(Long.valueOf(r3)).sequence(Long.valueOf(System.currentTimeMillis())).build();
        r.o().M(r4, new C2481a(this, r2));
    }
}
