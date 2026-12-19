package com.yy.hiyo.gamelist.home.adapter.item.coingame;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.home.data.t;
import com.yy.hiyo.proto.callback.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.act.api.cointaskcenter.GetTaskFinishInfoReq;
import net.ihago.act.api.cointaskcenter.GetTaskFinishInfoRsp;
import net.ihago.act.api.goldcoingame.BaseReq;
import net.ihago.act.api.goldcoingame.ExchangeLog;
import net.ihago.act.api.goldcoingame.GetGlobalExchangeLogsReq;
import net.ihago.act.api.goldcoingame.GetGlobalExchangeLogsRsp;
import net.ihago.act.api.goldcoingame.GetMineCoinInfoReq;
import net.ihago.act.api.goldcoingame.GetMineCoinInfoRsp;
import net.ihago.rec.srv.home.GetCoinGamesReq;
import net.ihago.rec.srv.home.GetCoinGamesRes;
import net.ihago.rec.srv.home.HomeEntranceStatic;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private final List<CoinGameItemData> a;
    private final List<ExchangeLog> b;
    private List<HomeEntranceStatic> c;
    private long d;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.coingame.a$a, reason: collision with other inner class name */
    class C1882a extends k<GetTaskFinishInfoRsp> {
        final /* synthetic */ h g;
        final /* synthetic */ a h;

        C1882a(a r1, h r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetTaskFinishInfoRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            m.d("CoinGameRequest", "getTaskCompletedRate onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            h r5 = this.g;
            if (r5 == null) goto L6;
            r5.a(0, 0);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetTaskFinishInfoRsp) r1, r2, r4);
        }

        public void x(@NonNull GetTaskFinishInfoRsp r5, long r6, String r8) {
            super.w(r5, r6, r8);
            boolean r1 = true;
            m.l("CoinGameRequest", "getTaskCompletedRate onResponse code: %d, msg: %s", new Object[]{Long.valueOf(r6), r8});
            boolean r7 = q(r6);
            h r9 = this.g;
            if (r9 != null) goto L7;
            r1 = false;
        L7:
            if ((r7 & r1) == false) goto L9;
            r9.a(r5.all_times.intValue(), r5.finish_times.intValue());
            return;
        L9:
            if (r9 == null) goto L13;
            r9.a(0, 0);
            return;
        }
    }

    class b extends k<GetGlobalExchangeLogsRsp> {
        final /* synthetic */ f g;
        final /* synthetic */ a h;

        b(a r1, f r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((GetGlobalExchangeLogsRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            m.d("CoinGameRequest", "getGlobalExchangeLogs onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            f r5 = this.g;
            if (r5 == null) goto L6;
            r5.a(a.a(this.h));
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((GetGlobalExchangeLogsRsp) r1);
        }

        public void x(@Nullable GetGlobalExchangeLogsRsp r4) {
            super.v(r4);
            m.l("CoinGameRequest", "getGlobalExchangeLogs onResponse ExchangeLog.size: %d", new Object[]{Integer.valueOf(r.t(r4.logs))});
            if (this.g == null) goto L6;
            a.a(this.h).clear();
            a.a(this.h).addAll(r4.logs);
            this.g.a(a.a(this.h));
            return;
        }
    }

    class c extends k<GetMineCoinInfoRsp> {
        final /* synthetic */ i g;
        final /* synthetic */ a h;

        c(a r1, i r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((GetMineCoinInfoRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            m.d("CoinGameRequest", "getMineCoinInfo onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            i r5 = this.g;
            if (r5 == null) goto L6;
            r5.a(0);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((GetMineCoinInfoRsp) r1);
        }

        public void x(@Nullable GetMineCoinInfoRsp r4) {
            super.v(r4);
            m.l("CoinGameRequest", "getMineCoinInfo onResponse balance: %d", new Object[]{r4.info.balance});
            i r0 = this.g;
            if (r0 == null) goto L6;
            r0.a(r4.info.balance.longValue());
            return;
        }
    }

    class d extends k<GetCoinGamesRes> {
        final /* synthetic */ e g;
        final /* synthetic */ a h;

        d(a r1, e r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetCoinGamesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            m.d("CoinGameRequest", "requestCoinGameList onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetCoinGamesRes) r1, r2, r4);
        }

        public void x(@NonNull GetCoinGamesRes r4, long r5, String r7) {
            super.w(r4, r5, r7);
            m.l("CoinGameRequest", "requestCoinGameList onResponse code: %d, msg: %s, coinGameListSize: %d", new Object[]{Long.valueOf(r5), r7, Integer.valueOf(r.u(r4.games))});
            if (q(r5) == false) goto L5;
            a.c(this.h, new ArrayList());
            a.c(this.h, r4.gameLists);
            a r6 = this.h;
            a.d(r6, a.b(r6));
        L5:
            e r8 = this.g;
            if (r8 == null) goto L9;
            r8.a(a.e(this.h));
            return;
        }
    }

    public interface e {
        void a(List<CoinGameItemData> r1);
    }

    public interface f {
        void a(List<ExchangeLog> r1);
    }

    private static class g {
        private static a a;

        static {
            a = new a(null);
        }

        static /* synthetic */ a a() {
            return a;
        }
    }

    public interface h {
        void a(int r1, int r2);
    }

    public interface i {
        void a(long r1);
    }

    private a() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = 0;
    }

    /* synthetic */ a(C1882a r1) {
        this();
    }

    static /* synthetic */ List a(a r0) {
        return r0.b;
    }

    static /* synthetic */ List b(a r0) {
        return r0.c;
    }

    static /* synthetic */ List c(a r0, List r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ void d(a r0, List r1) {
        r0.k(r1);
    }

    static /* synthetic */ List e(a r0) {
        return r0.a;
    }

    private long f() {
        long r0 = this.d;
        this.d = 1 + r0;
        return r0;
    }

    public static a h() {
        return g.a();
    }

    private void k(List<HomeEntranceStatic> r3) {
        if (ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class) != null) goto L5;
        return;
    L5:
        this.a.clear();
        Iterator<HomeEntranceStatic> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L15;
        CoinGameItemData r0 = l(t.b(r4.next()));
        if (r0 == null) goto L7;
        GameInfo r1 = r0.gameInfo;
        if (r1 == null) goto L7;
        if (r1.isHide() == true) goto L7;
        this.a.add(r0);
        goto L7
    }

    private CoinGameItemData l(t r4) {
        CoinGameItemData r0 = new CoinGameItemData();
        t.s(r0, r4);
        r0.gameInfo = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r4.f());
        return r0;
    }

    public void g(f r6) {
        m.l("CoinGameRequest", "getGlobalExchangeLogs", new Object[0]);
        GetGlobalExchangeLogsReq r0 = new GetGlobalExchangeLogsReq.Builder().base(new BaseReq.Builder().sequence(Long.valueOf(f())).build()).offset(0).is_ludo_challenge_open(Boolean.FALSE).build();
        com.yy.hiyo.proto.r.o().M(r0, new b(this, r6));
    }

    public void i(i r5) {
        m.l("CoinGameRequest", "getMineCoinInfo", new Object[0]);
        GetMineCoinInfoReq r0 = new GetMineCoinInfoReq.Builder().base(new BaseReq.Builder().sequence(Long.valueOf(f())).build()).init_user(Boolean.FALSE).build();
        com.yy.hiyo.proto.r.o().M(r0, new c(this, r5));
    }

    public void j(h r4) {
        m.l("CoinGameRequest", "getTaskCompletedRate", new Object[0]);
        GetTaskFinishInfoReq r0 = new GetTaskFinishInfoReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new C1882a(this, r4));
    }

    public void m(e r4) {
        m.l("CoinGameRequest", "requestCoinGameList", new Object[0]);
        if (this.a.size() <= 0) goto L6;
        if (r4 == null) goto L6;
        r4.a(this.a);
    L6:
        GetCoinGamesReq r0 = new GetCoinGamesReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new d(this, r4));
    }
}
