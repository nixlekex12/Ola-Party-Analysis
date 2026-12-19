package com.yy.hiyo.coins.gamecoins;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hiyo.grace.v1;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.coins.base.CoinActivityInfo;
import com.yy.hiyo.coins.base.GameCoinStateData;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import net.ihago.act.api.goldcoingame.ActivityInfo;
import net.ihago.act.api.goldcoingame.BaseReq;
import net.ihago.act.api.goldcoingame.BatchGetUserCoinInfoReq;
import net.ihago.act.api.goldcoingame.BatchGetUserCoinInfoRsp;
import net.ihago.act.api.goldcoingame.DoubleProcessState;
import net.ihago.act.api.goldcoingame.GameType;
import net.ihago.act.api.goldcoingame.GetActivityReq;
import net.ihago.act.api.goldcoingame.GetActivityRsp;
import net.ihago.act.api.goldcoingame.GetDoubleProcessStatusReq;
import net.ihago.act.api.goldcoingame.GetDoubleProcessStatusRsp;
import net.ihago.act.api.goldcoingame.GetGoldCoinWorthReq;
import net.ihago.act.api.goldcoingame.GetGoldCoinWorthRes;
import net.ihago.act.api.goldcoingame.GetMineCoinInfoReq;
import net.ihago.act.api.goldcoingame.GetMineCoinInfoRsp;
import net.ihago.act.api.goldcoingame.GetMoreCoinReq;
import net.ihago.act.api.goldcoingame.GetMoreCoinRsp;
import net.ihago.act.api.goldcoingame.GetNewTagReq;
import net.ihago.act.api.goldcoingame.GetNewTagRsp;
import net.ihago.act.api.goldcoingame.GetUserResultCoinInfoReq;
import net.ihago.act.api.goldcoingame.GetUserResultCoinInfoRsp;
import net.ihago.act.api.goldcoingame.GoldCoinDoubleVersion;
import net.ihago.act.api.goldcoingame.GuestStrategy;
import net.ihago.act.api.goldcoingame.ReportLoginCode;
import net.ihago.act.api.goldcoingame.ReportNormalQuitReq;
import net.ihago.act.api.goldcoingame.ReportNormalQuitRsp;
import net.ihago.act.api.goldcoingame.ReportUserLoginReq;
import net.ihago.act.api.goldcoingame.ReportUserLoginRsp;
import net.ihago.act.api.goldcoingame.RetCode;
import net.ihago.act.api.goldcoingame.StartDoubleProcessReq;
import net.ihago.act.api.goldcoingame.StartDoubleProcessRsp;
import net.ihago.act.api.goldcoingame.SystemAwardInfo;
import net.ihago.act.api.goldcoingame.TryGetGuestAwardReq;
import net.ihago.act.api.goldcoingame.TryGetGuestAwardRsp;
import net.ihago.act.api.goldcoingame.TryGetSystemAwardReq;
import net.ihago.act.api.goldcoingame.TryGetSystemAwardRsp;
import net.ihago.act.api.goldcoingame.UpdateDoubleProcessStatusReq;
import net.ihago.act.api.goldcoingame.UpdateDoubleProcessStatusRsp;

/* JADX INFO: loaded from: classes5.dex */
public class w {
    private int a;
    private com.yy.hiyo.coins.base.d b;
    private final net.ihago.act.api.goldcoingame.a c;
    private long d;

    class a extends com.yy.hiyo.proto.callback.d<GetNewTagRsp> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ w f;

        a(w r1, com.yy.appbase.callback.b r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetNewTagRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            return this.f.i(this.d, r3, r4);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            return this.f.j(this.d);
        }

        public void m(@Nullable GetNewTagRsp r3) {
            com.yy.appbase.callback.b r0 = this.d;
            if (r0 == null) goto L6;
            r0.O1(r3, new Object[0]);
            return;
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<ReportNormalQuitRsp> {
        final /* synthetic */ w d;

        b(w r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((ReportNormalQuitRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        public void m(@Nullable ReportNormalQuitRsp r3) {
            com.yy.base.logger.m.l("FTGameCoins", "requestNormalQuit", new Object[0]);
        }
    }

    class c implements Runnable {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ w d;

        c(w r1, com.yy.appbase.callback.b r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.callback.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.W8(this.b, this.c, new Object[0]);
            return;
        }
    }

    class d extends com.yy.hiyo.proto.callback.d<TryGetGuestAwardRsp> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ w f;

        d(w r1, com.yy.appbase.callback.b r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((TryGetGuestAwardRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.logger.m.l("FTGameCoins", "requestGuestRegisterAwardCoins retryWhenError, can retry:%b, reason:%s, code:%d !!!", new Object[]{Boolean.valueOf(r4), r5, Integer.valueOf(r6)});
            com.yy.appbase.callback.b r7 = this.d;
            if (r7 == null) goto L5;
            r7.W8(r6, r5, new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("FTGameCoins", "requestGuestRegisterAwardCoins retryWhenTimeout ,can retry:%b!!!", new Object[]{Boolean.valueOf(r5)});
            com.yy.appbase.callback.b r6 = this.d;
            if (r6 == null) goto L5;
            r6.W8(-1, "retryWhenTimeout", new Object[0]);
        L5:
            return false;
        }

        public void m(@Nullable TryGetGuestAwardRsp r8) {
            super.e(r8);
            int r0 = GuestStrategy.StrategyNone.getValue();
            if (r8 == null) goto L5;
            int r1 = r8.guest_register_coins.intValue();
            int r9 = r8.guest_strategy.getValue();
            com.yy.base.logger.m.l("FTGameCoins", "requestGuestRegisterAwardCoins onResponse, coins:%d, strategy:%d", new Object[]{Integer.valueOf(r1), Integer.valueOf(r9)});
        L7:
            if (this.d != null) goto L9;
            return;
        L9:
            if (r1 > 0) goto L11;
        L13:
            this.d.O1(Boolean.FALSE, new Object[]{Integer.valueOf(r1), Integer.valueOf(r9)});
            return;
        L11:
            if (r9 != GuestStrategy.StrategyA.getValue()) goto L13;
            this.d.O1(Boolean.TRUE, new Object[]{Integer.valueOf(r1), Integer.valueOf(r9)});
            return;
        L5:
            com.yy.base.logger.m.l("FTGameCoins", "requestGuestRegisterAwardCoins onResponse null!!!", new Object[0]);
            r9 = r0;
            r1 = 0;
            goto L7
        }
    }

    class e extends com.yy.hiyo.proto.callback.d<GetActivityRsp> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ GameCoinStateData f;
        final /* synthetic */ w g;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.W8(-1, "retryWhenTimeout", new Object[0]);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ e c;

            b(e r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.d.W8(this.a, this.b, new Object[0]);
            }
        }

        class c implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ GetActivityRsp b;
            final /* synthetic */ e c;

            c(e r1, long r2, GetActivityRsp r4) {
                this.c = r1;
                this.a = r2;
                this.b = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.yy.hiyo.proto.r.u(this.a) == false) goto L13;
                ArrayList r0 = new ArrayList();
                List<ActivityInfo> r2 = this.b.activity;
                if (r2 == null) goto L10;
                Iterator<ActivityInfo> r3 = r2.iterator();
            L8:
                if (r3.hasNext() == false) goto L10;
                ActivityInfo r4 = r3.next();
                r0.add(new CoinActivityInfo(r4.game_id, r4.activity_name, r4.icon_url, r4.jump_url));
            L10:
                this.c.f.setCoinActivityInfos(r0);
                com.yy.appbase.callback.b r5 = this.c.d;
                if (r5 == null) goto L19;
                r5.O1(r0, new Object[0]);
                return;
            L19:
                return;
            L13:
                com.yy.appbase.callback.b r1 = this.c.d;
                if (r1 == null) goto L16;
                r1.W8((int) this.a, "", new Object[0]);
            L16:
                com.yy.base.logger.m.d("FTGameCoins", "getActivities request error.code:" + this.a + ",message:" + this.b, new Object[0]);
            }
        }

        class d implements Runnable {
            final /* synthetic */ GetActivityRsp a;
            final /* synthetic */ e b;

            d(e r1, GetActivityRsp r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == null) goto L13;
                ArrayList r0 = new ArrayList();
                List<ActivityInfo> r2 = this.a.activity;
                if (r2 == null) goto L10;
                Iterator<ActivityInfo> r3 = r2.iterator();
            L8:
                if (r3.hasNext() == false) goto L10;
                ActivityInfo r4 = r3.next();
                r0.add(new CoinActivityInfo(r4.game_id, r4.activity_name, r4.icon_url, r4.jump_url));
            L10:
                this.b.f.setCoinActivityInfos(r0);
                com.yy.appbase.callback.b r5 = this.b.d;
                if (r5 == null) goto L19;
                r5.O1(r0, new Object[0]);
                return;
            L19:
                return;
            L13:
                com.yy.appbase.callback.b r1 = this.b.d;
                if (r1 == null) goto L16;
                r1.W8(-1, "no message", new Object[0]);
            L16:
                com.yy.base.logger.m.d("FTGameCoins", "getActivities request error.message is null", new Object[0]);
            }
        }

        e(w r1, com.yy.appbase.callback.b r2, GameCoinStateData r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetActivityRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.logger.m.l("FTGameCoins", "getActivities retryWhenError, can retry:%b, reason:%s, code:%d !!!", new Object[]{Boolean.valueOf(r4), r5, Integer.valueOf(r6)});
            if (this.d == null) goto L5;
            com.yy.base.taskexecutor.u.W(new b(this, r6, r5));
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("FTGameCoins", "getActivities retryWhenTimeout ,can retry:%b!!!", new Object[]{Boolean.valueOf(r4)});
            if (this.d == null) goto L5;
            com.yy.base.taskexecutor.u.W(new a(this));
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetActivityRsp r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        public void m(@Nullable GetActivityRsp r4) {
            super.e(r4);
            com.yy.base.logger.m.d("FTGameCoins", "getActivity,onResponse", new Object[0]);
            com.yy.base.taskexecutor.u.W(new d(this, r4));
        }

        public void n(@NonNull GetActivityRsp r1, long r2, String r4) {
            super.l(r1, r2, r4);
            com.yy.base.taskexecutor.u.W(new c(this, r2, r1));
        }
    }

    class f extends com.yy.hiyo.proto.callback.d<GetMoreCoinRsp> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ GameCoinStateData f;
        final /* synthetic */ w g;

        class a implements Runnable {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.W8(-1, "retryWhenTimeout", new Object[0]);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ f c;

            b(f r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.d.W8(this.a, this.b, new Object[0]);
            }
        }

        class c implements Runnable {
            final /* synthetic */ GetMoreCoinRsp a;
            final /* synthetic */ f b;

            c(f r1, GetMoreCoinRsp r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == null) goto L7;
                com.yy.base.logger.m.d("FTGameCoins", "getMoreCoins,onResponse :" + this.a.play_game_coins_need_get, new Object[0]);
                this.b.f.setPlayGameCoinsNeedGet(this.a.play_game_coins_need_get.longValue());
                com.yy.appbase.callback.b r0 = this.b.d;
                if (r0 == null) goto L12;
                r0.O1(this.a.play_game_coins_need_get, new Object[0]);
                return;
            L12:
                return;
            L7:
                com.yy.appbase.callback.b r1 = this.b.d;
                if (r1 == null) goto L10;
                r1.W8(-1, "no message", new Object[0]);
            L10:
                com.yy.base.logger.m.d("FTGameCoins", "getActivities request error.message is null", new Object[0]);
            }
        }

        f(w r1, com.yy.appbase.callback.b r2, GameCoinStateData r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetMoreCoinRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.logger.m.l("FTGameCoins", "getMoreCoins retryWhenError, can retry:%b, reason:%s, code:%d !!!", new Object[]{Boolean.valueOf(r4), r5, Integer.valueOf(r6)});
            if (this.d == null) goto L5;
            com.yy.base.taskexecutor.u.W(new b(this, r6, r5));
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("FTGameCoins", "getMoreCoins retryWhenTimeout ,can retry:%b!!!", new Object[]{Boolean.valueOf(r4)});
            if (this.d == null) goto L5;
            com.yy.base.taskexecutor.u.W(new a(this));
        L5:
            return false;
        }

        public void m(@Nullable GetMoreCoinRsp r2) {
            super.e(r2);
            com.yy.base.taskexecutor.u.W(new c(this, r2));
        }
    }

    class g extends com.yy.hiyo.proto.callback.d<ReportUserLoginRsp> {
        final /* synthetic */ boolean d;
        final /* synthetic */ com.yy.hiyo.coins.gamecoins.interfaces.g f;
        final /* synthetic */ w g;

        g(w r1, boolean r2, com.yy.hiyo.coins.gamecoins.interfaces.g r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((ReportUserLoginRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, String r4, int r5) {
            com.yy.base.featurelog.d.a("FTGameCoins", "GameCoinsDataModel reportUserLogin retryWhenError canRetry: %s  reason: %s  code: %s", new Object[]{Boolean.valueOf(r3), r4, Integer.valueOf(r5)});
            if (w.e(this.g) <= 0) goto L5;
            com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsDataModel need retry reportUserLogin!!!!", new Object[0]);
            w.f(this.g);
            this.g.E(this.d, this.f);
        L8:
            return false;
        L5:
            com.yy.hiyo.coins.gamecoins.interfaces.g r6 = this.f;
            if (r6 == null) goto L8;
            r6.onFailed();
            goto L8
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.a("FTGameCoins", "GameCoinsDataModel reportUserLogin retryWhenTimeout canRetry: %s", new Object[]{Boolean.valueOf(r4)});
            if (w.e(this.g) <= 0) goto L5;
            w.f(this.g);
            this.g.E(this.d, this.f);
        L8:
            return false;
        L5:
            com.yy.hiyo.coins.gamecoins.interfaces.g r5 = this.f;
            if (r5 == null) goto L8;
            r5.onFailed();
            goto L8
        }

        public void m(@Nullable ReportUserLoginRsp r8) {
            if (r8 == null) goto L30;
            ReportLoginCode r2 = r8.login_code;
            if (r2 == null) goto L30;
            w.g(this.g).a = r8.has_played_coingame.booleanValue();
            w.g(this.g).b = r8.unit_coins;
            w.g(this.g).c = r8.ticket_coins;
            this.g.I(r8.balance.longValue());
            w.g(this.g).e = r8.login_award_coins.intValue();
            w.g(this.g).f = r8.system_award_coins.intValue();
            w.g(this.g).j = r8.guest_register_coins.intValue();
            com.yy.hiyo.coins.base.d r3 = w.g(this.g);
            if (r8.guest_strategy.getValue() != GuestStrategy.StrategyA.getValue()) goto L10;
            boolean r4 = true;
        L11:
            r3.k = r4;
            w.g(this.g).d = new com.yy.hiyo.coins.base.h(r8.coins.intValue(), r2.getValue());
            com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsDataModel reportUserLogin  uid: %s mLoginCoinsInfo: %s  mGameCoins: %s  mTomorrowAwardCoins: %s  mGetSysAwardCoins: %s  hasPlayCoinsGame: %s mGameLeastBetCoins: %s  mGameLeastQualification: %s, isGuestRewardTestUser:%b, guestRewardCoins:%d, isGuest:%b", new Object[]{Long.valueOf(com.yy.appbase.account.b.n()), w.g(this.g).d, Long.valueOf(this.g.r()), Integer.valueOf(w.g(this.g).e), Integer.valueOf(w.g(this.g).f), Boolean.valueOf(w.g(this.g).a), w.g(this.g).b, w.g(this.g).c, Boolean.valueOf(w.g(this.g).k), Integer.valueOf(w.g(this.g).j), Boolean.valueOf(com.yy.appbase.account.b.r())});
            if (com.yy.hiyo.coins.base.c.e(com.yy.appbase.account.b.n()) == true) goto L15;
            com.yy.hiyo.coins.base.c.g(w.g(this.g).a, com.yy.appbase.account.b.n());
        L15:
            if (com.yy.appbase.account.b.r() == false) goto L20;
            if (w.g(this.g).k == false) goto L20;
            com.yy.hiyo.coins.base.c.f(com.yy.appbase.account.b.n());
        L20:
            if (com.yy.appbase.account.b.r() == true) goto L22;
        L26:
            com.yy.hiyo.coins.gamecoins.interfaces.g r0 = this.f;
            if (r0 == null) goto L34;
            r0.a(r8);
            return;
        L34:
            return;
        L22:
            if (w.g(this.g).k == false) goto L24;
            String r1 = "A";
        L25:
            com.yy.yylite.commonbase.hiido.i.E("guest_register_coin_reward", r1);
            goto L26
        L24:
            r1 = "B";
            goto L25
        L10:
            r4 = false;
        L30:
            com.yy.base.featurelog.d.a("FTGameCoins", "GameCoinsDataModel reportUserLogin reportLoginCode is null", new Object[0]);
            if (w.e(this.g) <= 0) goto L35;
            w.f(this.g);
            this.g.E(this.d, this.f);
            return;
        }
    }

    class h extends com.yy.hiyo.proto.callback.d<TryGetSystemAwardRsp> {
        final /* synthetic */ com.yy.hiyo.coins.gamecoins.interfaces.h d;
        final /* synthetic */ w f;

        class a implements Runnable {
            final /* synthetic */ TryGetSystemAwardRsp a;
            final /* synthetic */ h b;

            a(h r1, TryGetSystemAwardRsp r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                TryGetSystemAwardRsp r0 = this.a;
                if (r0 != null) goto L5;
            L13:
                com.yy.base.featurelog.d.a("FTGameCoins", "GameCoinsDataModel tryGetSystemAward error resp", new Object[0]);
                this.b.d.onFailed();
                return;
            L5:
                if (r0.award.__isDefaultInstance() == true) goto L13;
                if (this.a.award.done.booleanValue() == true) goto L11;
                com.yy.base.featurelog.d.a("FTGameCoins", "GameCoinsDataModel tryGetSystemAward is not done", new Object[0]);
                this.b.d.onFailed();
                return;
            L11:
                SystemAwardInfo r1 = this.a.award;
                com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsDataModel tryGetSystemAward done: %s  times: %s  total: %s coins: %s", new Object[]{r1.done, r1.times, r1.total, r1.coins});
                long r3 = this.b.f.r() + ((long) r1.coins.intValue());
                com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsDataModel tryGetSystemAward update newCoins: %s  oldCoins: %s", new Object[]{Long.valueOf(r3), Long.valueOf(this.b.f.r())});
                this.b.f.I(r3);
                this.b.d.a(r1);
            }
        }

        class b implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ h b;

            b(h r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.featurelog.d.a("FTGameCoins", "GameCoinsDataModel tryGetSystemAward retryWhenTimeout canRetry: %s", new Object[]{Boolean.valueOf(this.a)});
                this.b.d.onFailed();
            }
        }

        class c implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ String b;
            final /* synthetic */ int c;
            final /* synthetic */ h d;

            c(h r1, boolean r2, String r3, int r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.featurelog.d.a("FTGameCoins", "GameCoinsDataModel tryGetSystemAward retryWhenError canRetry: %s  reason: %s  code: %s", new Object[]{Boolean.valueOf(this.a), this.b, Integer.valueOf(this.c)});
                this.d.d.onFailed();
            }
        }

        h(w r1, com.yy.hiyo.coins.gamecoins.interfaces.h r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((TryGetSystemAwardRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.taskexecutor.u.W(new c(this, r2, r3, r4));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            com.yy.base.taskexecutor.u.W(new b(this, r2));
            return false;
        }

        public void m(@Nullable TryGetSystemAwardRsp r2) {
            com.yy.base.taskexecutor.u.W(new a(this, r2));
        }
    }

    class i extends com.yy.hiyo.proto.callback.d<BatchGetUserCoinInfoRsp> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ w f;

        class a implements Runnable {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("FTGameCoins", "getBatchUserCoinInfo retryWhenTimeout", new Object[0]);
                com.yy.appbase.callback.b r1 = this.a.d;
                if (r1 == null) goto L6;
                r1.W8(0, "retryWhenTimeout", new Object[0]);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ i c;

            b(i r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r0 = p1.p("getBatchUserCoinInfo retryWhenError, error:%s,code:%d", new Object[]{this.a, Integer.valueOf(this.b)});
                com.yy.base.logger.m.d("FTGameCoins", r0, new Object[0]);
                com.yy.appbase.callback.b r1 = this.c.d;
                if (r1 == null) goto L6;
                r1.W8(1, r0, new Object[0]);
                return;
            }
        }

        i(w r1, com.yy.appbase.callback.b r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((BatchGetUserCoinInfoRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            com.yy.base.taskexecutor.u.W(new b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            com.yy.base.taskexecutor.u.W(new a(this));
            return false;
        }

        public void m(@Nullable BatchGetUserCoinInfoRsp r5) {
            if (r5 != null) goto L4;
        L6:
            com.yy.appbase.callback.b r0 = this.d;
            if (r0 == null) goto L10;
            r0.O1(r5, new Object[0]);
            return;
        L10:
            return;
        L4:
            if (r5.infos.containsKey(Long.valueOf(com.yy.appbase.account.b.n())) == false) goto L6;
            this.f.I(r5.infos.get(Long.valueOf(com.yy.appbase.account.b.n())).balance.longValue());
            goto L6
        }
    }

    class j implements Runnable {
        final /* synthetic */ com.yy.hiyo.coins.gamecoins.interfaces.f a;
        final /* synthetic */ w b;

        j(w r1, com.yy.hiyo.coins.gamecoins.interfaces.f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onError(-1, "illegal params");
        }
    }

    class k implements INetRespCallback<Map<Long, Map<String, GameHistoryBean>>> {
        final /* synthetic */ com.yy.hiyo.coins.gamecoins.interfaces.f a;
        final /* synthetic */ long[] b;
        final /* synthetic */ String c;
        final /* synthetic */ w d;

        k(w r1, com.yy.hiyo.coins.gamecoins.interfaces.f r2, long[] r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public static /* synthetic */ void a(com.yy.hiyo.coins.gamecoins.interfaces.f r0, int r1, Exception r2) {
            b(r0, r1, r2);
        }

        private static /* synthetic */ void b(com.yy.hiyo.coins.gamecoins.interfaces.f r0, int r1, Exception r2) {
            r0.onError(r1, r2.toString());
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r3, final Exception r4, final int r5) {
            com.yy.base.logger.m.l("FTGameCoins", "get game history onError" + r4, new Object[0]);
            final com.yy.hiyo.coins.gamecoins.interfaces.f r6 = this.a;
            com.yy.base.taskexecutor.u.W(new x(r6, r5, r4));
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r6, BaseResponseBean<Map<Long, Map<String, GameHistoryBean>>> r7, int r8) {
            int r0 = 0;
            com.yy.base.logger.m.l("FTGameCoins", "get game history success! response=%s", new Object[]{r6});
            HashMap r9 = new HashMap();
            long[] r10 = this.b;
            int r1 = r10.length;
        L3:
            if (r0 >= r1) goto L10;
            Long r2 = Long.valueOf(r10[r0]);
            if (r7.data.get(r2) == null) goto L9;
            if (r7.data.get(r2).get(this.c) == null) goto L9;
            r9.put(r2, r7.data.get(r2).get(this.c));
        L9:
            r0 = r0 + 1;
            goto L3
        L10:
            com.yy.hiyo.coins.gamecoins.interfaces.f r11 = this.a;
            if (r11 == null) goto L18;
            r11.a(r9);
            return;
        }
    }

    class l extends com.yy.hiyo.proto.callback.d<StartDoubleProcessRsp> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ w f;

        class a implements Runnable {
            final /* synthetic */ l a;

            a(l r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("FTGameCoins", "startDoubleProcess retryWhenTimeout", new Object[0]);
                com.yy.appbase.callback.b r1 = this.a.d;
                if (r1 == null) goto L6;
                r1.W8(0, "retryWhenTimeout", new Object[0]);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ l c;

            b(l r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r0 = p1.p("startDoubleProcess retryWhenError, error:%s,code:%d", new Object[]{this.a, Integer.valueOf(this.b)});
                com.yy.base.logger.m.d("FTGameCoins", r0, new Object[0]);
                com.yy.appbase.callback.b r1 = this.c.d;
                if (r1 == null) goto L6;
                r1.W8(1, r0, new Object[0]);
                return;
            }
        }

        l(w r1, com.yy.appbase.callback.b r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((StartDoubleProcessRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            com.yy.base.taskexecutor.u.W(new b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            com.yy.base.taskexecutor.u.W(new a(this));
            return false;
        }

        public void m(@Nullable StartDoubleProcessRsp r3) {
            com.yy.appbase.callback.b r0 = this.d;
            if (r0 == null) goto L6;
            r0.O1(r3, new Object[0]);
            return;
        }
    }

    class m extends com.yy.hiyo.proto.callback.d<UpdateDoubleProcessStatusRsp> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ w f;

        class a implements Runnable {
            final /* synthetic */ m a;

            a(m r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("FTGameCoins", "updateDoubleProcessState retryWhenTimeout", new Object[0]);
                com.yy.appbase.callback.b r1 = this.a.d;
                if (r1 == null) goto L6;
                r1.W8(0, "retryWhenTimeout", new Object[0]);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ m c;

            b(m r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r0 = p1.p("updateDoubleProcessState retryWhenError, error:%s,code:%d", new Object[]{this.a, Integer.valueOf(this.b)});
                com.yy.base.logger.m.d("FTGameCoins", r0, new Object[0]);
                com.yy.appbase.callback.b r1 = this.c.d;
                if (r1 == null) goto L6;
                r1.W8(1, r0, new Object[0]);
                return;
            }
        }

        m(w r1, com.yy.appbase.callback.b r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((UpdateDoubleProcessStatusRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            com.yy.base.taskexecutor.u.W(new b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            com.yy.base.taskexecutor.u.W(new a(this));
            return false;
        }

        public void m(@Nullable UpdateDoubleProcessStatusRsp r3) {
            com.yy.appbase.callback.b r0 = this.d;
            if (r0 == null) goto L6;
            r0.O1(r3, new Object[0]);
            return;
        }
    }

    class n extends com.yy.hiyo.proto.callback.d<GetDoubleProcessStatusRsp> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ w f;

        class a implements Runnable {
            final /* synthetic */ n a;

            a(n r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("FTGameCoins", "getDoubleProcessState retryWhenTimeout", new Object[0]);
                com.yy.appbase.callback.b r1 = this.a.d;
                if (r1 == null) goto L6;
                r1.W8(0, "retryWhenTimeout", new Object[0]);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ n c;

            b(n r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r0 = p1.p("getDoubleProcessState retryWhenError, error:%s,code:%d", new Object[]{this.a, Integer.valueOf(this.b)});
                com.yy.base.logger.m.d("FTGameCoins", r0, new Object[0]);
                com.yy.appbase.callback.b r1 = this.c.d;
                if (r1 == null) goto L6;
                r1.W8(1, r0, new Object[0]);
                return;
            }
        }

        n(w r1, com.yy.appbase.callback.b r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetDoubleProcessStatusRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            com.yy.base.taskexecutor.u.W(new b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            com.yy.base.taskexecutor.u.W(new a(this));
            return false;
        }

        public void m(@Nullable GetDoubleProcessStatusRsp r3) {
            com.yy.appbase.callback.b r0 = this.d;
            if (r0 == null) goto L6;
            r0.O1(r3, new Object[0]);
            return;
        }
    }

    class o extends com.yy.hiyo.proto.callback.d<GetUserResultCoinInfoRsp> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ w f;

        class a implements Runnable {
            final /* synthetic */ o a;

            a(o r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("FTGameCoins", "getUserResultCoinInfo retryWhenTimeout", new Object[0]);
                com.yy.appbase.callback.b r1 = this.a.d;
                if (r1 == null) goto L6;
                r1.W8(0, "retryWhenTimeout", new Object[0]);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ o c;

            b(o r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r0 = p1.p("getUserResultCoinInfo retryWhenError, error:%s,code:%d", new Object[]{this.a, Integer.valueOf(this.b)});
                com.yy.base.logger.m.d("FTGameCoins", r0, new Object[0]);
                com.yy.appbase.callback.b r1 = this.c.d;
                if (r1 == null) goto L6;
                r1.W8(1, r0, new Object[0]);
                return;
            }
        }

        o(w r1, com.yy.appbase.callback.b r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetUserResultCoinInfoRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            com.yy.base.taskexecutor.u.W(new b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            com.yy.base.taskexecutor.u.W(new a(this));
            return false;
        }

        public void m(@Nullable GetUserResultCoinInfoRsp r9) {
            if (r9 != null) goto L5;
        L15:
            com.yy.appbase.callback.b r1 = this.d;
            if (r1 == null) goto L19;
            r1.O1(r9, new Object[0]);
            return;
        L19:
            return;
        L5:
            if (r9.base.__isDefaultInstance() == true) goto L15;
            if (r9.base.code != RetCode.kRetCodeOk) goto L15;
            long r2 = r9.balance.longValue();
            if (r9.award.__isDefaultInstance() == false) goto L11;
        L13:
            int r3 = 0;
        L14:
            w.g(this.f).a = true;
            long r4 = r2 + ((long) r3);
            com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsDataModel getUserResultCoinInfo oldCoins:%s  balance: %s  award:%s  newCoins: %s， firstcoingame:%b", new Object[]{Long.valueOf(this.f.r()), Long.valueOf(r2), Integer.valueOf(r3), Long.valueOf(r4), r9.is_first_coingame});
            this.f.I(r4);
            goto L15
        L11:
            if (r9.award.done.booleanValue() == false) goto L13;
            r3 = r9.award.coins.intValue();
            goto L14
        }
    }

    public w() {
        this.a = 1;
        this.b = new com.yy.hiyo.coins.base.d();
        this.c = (net.ihago.act.api.goldcoingame.a) p0.a(net.ihago.act.api.goldcoingame.a.class);
    }

    private static /* synthetic */ Unit A(com.yy.hiyo.coins.gamecoins.interfaces.e r3, GetGoldCoinWorthRes r4) {
        com.yy.base.logger.m.l("FTGameCoins", "getCoinWorth, success ", new Object[0]);
        com.yy.hiyo.coins.base.a r0 = new com.yy.hiyo.coins.base.a();
        r0.d(r4.show.booleanValue());
        r0.f(r4.exchange.symbol);
        r0.e(p1.U(r4.exchange.exchange_rate));
        if (r3 == null) goto L7;
        r3.a(r0);
        return null;
    L7:
        return null;
    }

    private static /* synthetic */ Unit B(com.yy.hiyo.coins.gamecoins.interfaces.e r2, GetGoldCoinWorthRes r3, Long r4, String r5) {
        com.yy.base.logger.m.l("FTGameCoins", "getCoinWorth, error %s, %s", new Object[]{r4, r5});
        if (r2 == null) goto L7;
        r2.onError(r4.intValue(), r5);
        return null;
    L7:
        return null;
    }

    private /* synthetic */ Unit C(GameCoinStateData r8, com.yy.appbase.callback.b r9, GetMineCoinInfoRsp r10) {
        long r0 = r10.info.balance.longValue();
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsDataModel getMyCoinInfo update newCoins: %s  oldCoins: %s isInit: %s isLoginToday: %s", new Object[]{Long.valueOf(r0), Long.valueOf(r()), r10.is_init, r10.is_login_today});
        I(r0);
        r8.setIsGotLoginAward(r10.is_login_today.booleanValue());
        r8.setIsInit(r10.is_init.booleanValue());
        if (r9 == null) goto L7;
        r9.O1(r10, new Object[0]);
        return null;
    L7:
        return null;
    }

    private static /* synthetic */ Unit D(com.yy.appbase.callback.b r2, GetMineCoinInfoRsp r3, Long r4, String r5) {
        com.yy.base.logger.m.d("FTGameCoins", "GameCoinsDataModel getMyCoinInfo fail %s, %s ", new Object[]{r4, r5});
        if (r2 == null) goto L7;
        r2.W8(r4.intValue(), "fail", new Object[0]);
        return null;
    L7:
        return null;
    }

    public static /* synthetic */ Unit a(w r0, GameCoinStateData r1, com.yy.appbase.callback.b r2, GetMineCoinInfoRsp r3) {
        return r0.C(r1, r2, r3);
    }

    public static /* synthetic */ Unit b(com.yy.appbase.callback.b r0, GetMineCoinInfoRsp r1, Long r2, String r3) {
        return D(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit c(com.yy.hiyo.coins.gamecoins.interfaces.e r0, GetGoldCoinWorthRes r1, Long r2, String r3) {
        return B(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit d(com.yy.hiyo.coins.gamecoins.interfaces.e r0, GetGoldCoinWorthRes r1) {
        return A(r0, r1);
    }

    static /* synthetic */ int e(w r0) {
        return r0.a;
    }

    static /* synthetic */ int f(w r2) {
        int r0 = r2.a;
        r2.a = r0 - 1;
        return r0;
    }

    static /* synthetic */ com.yy.hiyo.coins.base.d g(w r0) {
        return r0.b;
    }

    private long k() {
        long r0 = this.d;
        this.d = 1 + r0;
        return r0;
    }

    private GoldCoinDoubleVersion y(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = 1;
    L6:
        return GoldCoinDoubleVersion.fromValue(r2);
    L4:
        r2 = 0;
        goto L6
    }

    public void E(boolean r5, com.yy.hiyo.coins.gamecoins.interfaces.g r6) {
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsDataModel start reportUserLogin", new Object[0]);
        ReportUserLoginReq r0 = new ReportUserLoginReq.Builder().is_not_award(Boolean.valueOf(r5)).base(new BaseReq.Builder().sequence(Long.valueOf(k())).build()).build();
        com.yy.hiyo.proto.r.o().H(r0, new g(this, r5, r6));
    }

    public void F(com.yy.appbase.callback.b<Boolean> r5) {
        com.yy.base.logger.m.l("FTGameCoins", "requestGuestRegisterAwardCoins start", new Object[0]);
        TryGetGuestAwardReq r0 = new TryGetGuestAwardReq.Builder().base(new BaseReq.Builder().sequence(Long.valueOf(k())).build()).build();
        com.yy.hiyo.proto.r.o().M(r0, new d(this, r5));
    }

    public void G(String r5) {
        ReportNormalQuitReq.Builder r0 = new ReportNormalQuitReq.Builder().base(new BaseReq.Builder().sequence(Long.valueOf(k())).build());
        if (com.yy.base.utils.r.e(r5) == false) goto L5;
        r5 = "";
    L5:
        ReportNormalQuitReq r6 = r0.roomid(r5).build();
        com.yy.hiyo.proto.r.o().M(r6, new b(this));
    }

    public void H() {
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsDataModel resetData", new Object[0]);
        this.a = 1;
        this.b.f();
    }

    public void I(long r3) {
        ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).CL().saveGameCoinCount(r3);
    }

    public void J(List<Long> r7, boolean r8, com.yy.appbase.callback.b<StartDoubleProcessRsp> r9) {
        com.yy.base.logger.m.d("FTGameCoins", "startDoubleProcess ，uids:%s", new Object[]{r7});
        if (com.yy.appbase.account.b.n() > 0) goto L7;
        if (r9 == null) goto L9;
        r9.W8(-1, "not logined!!!!", new Object[0]);
        return;
    L9:
        return;
    L7:
        com.yy.hiyo.proto.r.o().N(this.b.g, new StartDoubleProcessReq.Builder().uids(r7).version(y(r8)).base(new BaseReq.Builder().sequence(Long.valueOf(k())).build()).build(), new l(this, r9));
    }

    public void K(@NonNull com.yy.hiyo.coins.gamecoins.interfaces.h r6) {
        if (com.yy.appbase.account.b.n() > 0) goto L7;
        if (r6 == null) goto L9;
        r6.onFailed();
        return;
    L9:
        return;
    L7:
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsDataModel tryGetSystemAward", new Object[0]);
        TryGetSystemAwardReq r0 = new TryGetSystemAwardReq.Builder().base(new BaseReq.Builder().sequence(Long.valueOf(k())).build()).build();
        com.yy.hiyo.proto.r.o().H(r0, new h(this, r6));
    }

    public void L(boolean r6, boolean r7, int r8, int r9, int r10, int r11, int r12, long r13, com.yy.appbase.callback.b<UpdateDoubleProcessStatusRsp> r15) {
        if (com.yy.appbase.account.b.n() > 0) goto L7;
        if (r15 == null) goto L9;
        r15.W8(-1, "not logined!!!!", new Object[0]);
        return;
    L9:
        return;
    L7:
        UpdateDoubleProcessStatusReq r14 = new UpdateDoubleProcessStatusReq.Builder().is_double(Boolean.valueOf(r7)).base(new BaseReq.Builder().sequence(Long.valueOf(r13)).build()).sequence(Long.valueOf(r13)).version(y(r6)).ratio(Integer.valueOf(r11)).round(Integer.valueOf(r9)).step(Integer.valueOf(r10)).state(DoubleProcessState.fromValue(r12)).type(GameType.fromValue(r8)).build();
        com.yy.hiyo.proto.r.o().N(this.b.g, r14, new m(this, r15));
    }

    public boolean h(com.yy.appbase.callback.b<?> r2, int r3, String r4, boolean r5) {
        com.yy.base.taskexecutor.u.W(new c(this, r2, r3, r4));
        return r5;
    }

    public boolean i(com.yy.appbase.callback.b<?> r4, String r5, int r6) {
        String r7 = p1.p("%s retryWhenError, error:%s,code:%d", new Object[]{r4.getClass(), r5, Integer.valueOf(r6)});
        com.yy.base.logger.m.d("FTGameCoins", r7, new Object[0]);
        return h(r4, 1, r7, false);
    }

    public boolean j(com.yy.appbase.callback.b<?> r5) {
        com.yy.base.logger.m.d("FTGameCoins", "%s retryWhenTimeout", new Object[]{r5.getClass()});
        return h(r5, 0, "retryWhenTimeout", false);
    }

    public void l(String r9, com.yy.appbase.callback.b<List<CoinActivityInfo>> r10) {
        GameCoinStateData r0 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).CL();
        if (r0.isGoldCountry == true) goto L8;
        if (r10 == null) goto L14;
        r10.W8(-1, "not coin user!!!!", new Object[0]);
        return;
    L14:
        return;
    L8:
        if (com.yy.appbase.account.b.n() > 0) goto L12;
        if (r10 == null) goto L15;
        r10.W8(-1, "not logined!!!!", new Object[0]);
        return;
    L15:
        return;
    L12:
        GetActivityReq r11 = new GetActivityReq.Builder().base(new BaseReq.Builder().sequence(Long.valueOf(k())).build()).app_entry(r9).build();
        com.yy.hiyo.proto.r.o().M(r11, new e(this, r10, r0));
    }

    public void m(List<Long> r7, com.yy.appbase.callback.b<BatchGetUserCoinInfoRsp> r8) {
        com.yy.base.logger.m.d("FTGameCoins", "getBatchUserCoinInfo,uids:%s", new Object[]{r7});
        if (com.yy.appbase.account.b.n() > 0) goto L7;
        if (r8 == null) goto L9;
        r8.W8(-1, "not logined!!!!", new Object[0]);
        return;
    L9:
        return;
    L7:
        com.yy.hiyo.proto.r.o().N(this.b.g, new BatchGetUserCoinInfoReq.Builder().uids(r7).base(new BaseReq.Builder().sequence(Long.valueOf(k())).build()).build(), new i(this, r8));
    }

    public void n(final com.yy.hiyo.coins.gamecoins.interfaces.e r5) {
        GetGoldCoinWorthReq r0 = new GetGoldCoinWorthReq.Builder().base(new BaseReq.Builder().sequence(Long.valueOf(k())).build()).build();
        this.c.a(r0).a().a(new u(r5)).a(new v(r5));
    }

    public void o(com.yy.appbase.callback.b<GetNewTagRsp> r8) {
        if (com.yy.appbase.account.b.n() > 0) goto L8;
        if (r8 == null) goto L22;
        r8.W8(-1, "not logined!!!!", new Object[0]);
        return;
    L22:
        return;
    L8:
        if (ServiceManagerProxy.d() != null) goto L10;
    L19:
        if (r8 == null) goto L24;
        r8.W8(-1, "object null!!!", new Object[0]);
        return;
    L24:
        return;
    L10:
        if (ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class) == null) goto L19;
        if (((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).CL().isGoldCountry == true) goto L17;
        if (r8 == null) goto L23;
        r8.W8(-1, "not coin user!!!", new Object[0]);
        return;
    L23:
        return;
    L17:
        GetNewTagReq r0 = new GetNewTagReq.Builder().base(new BaseReq.Builder().sequence(Long.valueOf(k())).build()).build();
        com.yy.hiyo.proto.r.o().M(r0, new a(this, r8));
    }

    public void p(boolean r6, com.yy.appbase.callback.b<GetDoubleProcessStatusRsp> r7) {
        if (com.yy.appbase.account.b.n() > 0) goto L7;
        if (r7 == null) goto L9;
        r7.W8(-1, "not logined!!!!", new Object[0]);
        return;
    L9:
        return;
    L7:
        GetDoubleProcessStatusReq r8 = new GetDoubleProcessStatusReq.Builder().version(y(r6)).base(new BaseReq.Builder().sequence(Long.valueOf(k())).build()).build();
        com.yy.hiyo.proto.r.o().N(this.b.g, r8, new n(this, r7));
    }

    public int q(GameInfo r5) {
        if (r5 != null) goto L5;
    L21:
        return 0;
    L5:
        if (r5.getGameMode() == 1) goto L10;
        if (r5.getGameMode() != 4) goto L21;
    L10:
        if (com.yy.base.utils.r.g(this.b.c) == false) goto L13;
        return 0;
    L13:
        if (r5.getGameMode() != 1) goto L15;
        GameType r6 = GameType.k1V1;
    L16:
        Integer r7 = Integer.valueOf(r6.getValue());
        Integer r8 = this.b.c.get(r7);
        if (r8 != null) goto L20;
        return 0;
    L20:
        return r8.intValue();
    L15:
        r6 = GameType.kMP;
        goto L16
    }

    public long r() {
        return ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).CL().gameCoinCount;
    }

    public com.yy.hiyo.coins.base.d s() {
        return this.b;
    }

    public void t(long[] r9, String r10, com.yy.hiyo.coins.gamecoins.interfaces.f r11) {
        if (r11 != null) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.i(r9) == false) goto L7;
    L8:
        com.yy.base.taskexecutor.u.W(new j(this, r11));
    L9:
        HashMap r0 = new HashMap();
        StringBuilder r1 = new StringBuilder("");
        int r3 = 0;
    L11:
        if (r3 >= r9.length) goto L16;
        r1.append(r9[r3] + "");
        if (r3 == (r9.length + 1)) goto L15;
        r1.append(",");
    L15:
        r3 = r3 + 1;
        goto L11
    L16:
        r0.put("uids", r1.toString());
        r0.put("gids", r10);
        HttpUtil.httpReq(UriProvider.U, r0, 1, new k(this, r11, r9, r10));
        return;
    L7:
        if (TextUtils.isEmpty(r10) == false) goto L9;
        goto L8
    }

    public int u(GameInfo r7) {
        if (r7 != null) goto L5;
    L27:
        return 0;
    L5:
        if (r7.getGameMode() == 1) goto L10;
        if (r7.getGameMode() != 4) goto L27;
    L10:
        if (com.yy.base.utils.r.g(this.b.b) == true) goto L27;
        if (com.yy.base.utils.r.g(this.b.c) == true) goto L27;
        if (r7.getGameMode() != 1) goto L17;
        GameType r8 = GameType.k1V1;
    L18:
        Integer r9 = Integer.valueOf(r8.getValue());
        Integer r1 = this.b.b.get(r9);
        Integer r3 = this.b.c.get(r9);
        if (r1 == null) goto L27;
        if (r3 == null) goto L27;
        if (r9.intValue() != GameType.kMP.getValue()) goto L25;
        r1 = Integer.valueOf(r1.intValue() / 3);
    L25:
        int r10 = r1.intValue() + r3.intValue();
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsDataModel getLeastNeedCoins: %s  %s  %s", new Object[]{r1, r3, Integer.valueOf(r10)});
        return r10;
    L17:
        r8 = GameType.kMP;
        goto L18
    }

    public void v(com.yy.appbase.callback.b<Long> r9) {
        GameCoinStateData r0 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).CL();
        if (r0.isGoldCountry == true) goto L8;
        if (r9 == null) goto L14;
        r9.W8(-1, "not coin user!!!!", new Object[0]);
        return;
    L14:
        return;
    L8:
        if (com.yy.appbase.account.b.n() > 0) goto L12;
        if (r9 == null) goto L15;
        r9.W8(-1, "not logined!!!!", new Object[0]);
        return;
    L15:
        return;
    L12:
        GetMoreCoinReq r1 = new GetMoreCoinReq.Builder().base(new BaseReq.Builder().sequence(Long.valueOf(k())).build()).build();
        com.yy.hiyo.proto.r.o().M(r1, new f(this, r9, r0));
    }

    public void w(@Nullable final com.yy.appbase.callback.b<GetMineCoinInfoRsp> r9, boolean r10) {
        final GameCoinStateData r0 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).CL();
        if (r0.isGoldCountry == true) goto L8;
        if (r9 == null) goto L14;
        r9.W8(-1, "not coin user!!!!", new Object[0]);
        return;
    L14:
        return;
    L8:
        if (com.yy.appbase.account.b.n() > 0) goto L12;
        if (r9 == null) goto L15;
        r9.W8(-1, "not logined!!!!", new Object[0]);
        return;
    L15:
        return;
    L12:
        GetMineCoinInfoReq r11 = new GetMineCoinInfoReq.Builder().init_user(Boolean.valueOf(r10)).base(new BaseReq.Builder().sequence(Long.valueOf(k())).build()).build();
        this.c.b(r11).a().a(new s(this, r0, r9)).a(new t(r9));
    }

    public void x(String r7, boolean r8, String r9, com.yy.appbase.callback.b<GetUserResultCoinInfoRsp> r10) {
        if (com.yy.appbase.account.b.n() > 0) goto L7;
        if (r10 == null) goto L9;
        r10.W8(-1, "not logined!!!!", new Object[0]);
        return;
    L9:
        return;
    L7:
        com.yy.base.logger.m.l("FTGameCoins", "getUserResultCoinInfo ,roomid:%s, isQuitFormAiGame:%b", new Object[]{r7, Boolean.valueOf(r8)});
        com.yy.hiyo.proto.r.o().M(new GetUserResultCoinInfoReq.Builder().roomid(r7).is_quit(Boolean.valueOf(r8)).game_id(r9).base(new BaseReq.Builder().sequence(Long.valueOf(k())).build()).build(), new o(this, r10));
    }

    public boolean z(GameInfo r6) {
        if (r6 != null) goto L7;
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsDataModel info is null or isGameCoinsUser = false", new Object[0]);
        return false;
    L7:
        if (r() < u(r6)) goto L10;
        return true;
    L10:
        return false;
    }
}
