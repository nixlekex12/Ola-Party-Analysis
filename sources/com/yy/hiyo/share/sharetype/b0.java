package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.x0;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b0 extends g {
    private Context k;
    private c0 l;
    private int m;
    private boolean n;

    class a implements com.yy.appbase.service.callback.n {
        final /* synthetic */ b0 a;

        a(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.n
        public void b(List<GameHistoryBean> r3, int r4) {
            com.yy.base.logger.m.l("StreakWinCardModel", "get game history success:" + r3.size(), new Object[0]);
            b0.r(this.a, r3);
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            com.yy.base.logger.m.l("StreakWinCardModel", "get game history onError", new Object[0]);
            b0.r(this.a, null);
        }
    }

    class b implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ b0 b;

        b(b0 r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("StreakWinCardModel", "start load image", new Object[0]);
            b0.s(this.b, this.a);
        }
    }

    class c implements n {
        final /* synthetic */ b0 a;

        c(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.sharetype.n
        public void a(String r4) {
            com.yy.base.logger.m.l("StreakWinCardModel", "on image finish loader:" + r4, new Object[0]);
            b0 r0 = this.a;
            r0.e = r4;
            r0.p();
            b0.t(this.a, null);
        }
    }

    public b0(int r1, boolean r2, UserInfoKS r3, com.yy.appbase.service.c0 r4, com.yy.framework.core.ui.dialog.frame.h r5) {
        super(r3, r4, r5);
        this.m = r1;
        this.n = r2;
    }

    static /* synthetic */ void r(b0 r0, List r1) {
        r0.v(r1);
    }

    static /* synthetic */ void s(b0 r0, List r1) {
        r0.u(r1);
    }

    static /* synthetic */ c0 t(b0 r0, c0 r1) {
        r0.l = r1;
        return r1;
    }

    private void u(List<GameHistoryBean> r5) {
        c0 r0 = new c0(this.k);
        this.l = r0;
        r0.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.l.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        c0 r1 = this.l;
        r1.layout(0, 0, r1.getMeasuredWidth(), this.l.getMeasuredHeight());
        this.l.xc(this.m, this.b, r5, new c(this));
    }

    private void v(List<GameHistoryBean> r2) {
        com.yy.base.taskexecutor.u.W(new b(this, r2));
    }

    private void w() {
        ((g0) this.c.U(g0.class)).tt(com.yy.appbase.account.b.n(), 2, new a(this));
    }

    private String x(String r4) {
        if (r4.length() > 10) goto L5;
        return r4;
    L5:
        return r4.substring(0, 10) + "...";
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String h(boolean r2) {
        if (r2 == false) goto L7;
        return q(x0.k(R.string.subtitle_share_streak_win));
    L7:
        return x0.k(R.string.subtitle_share_streak_win);
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String i(boolean r4) {
        if (r4 == false) goto L7;
        return q(String.format(x0.k(R.string.title_share_streak_win), new Object[]{this.b.nick}));
    L7:
        return String.format(x0.k(R.string.title_share_streak_win), new Object[]{this.b.nick});
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String j() {
        com.yy.hiyo.game.service.r r1 = (com.yy.hiyo.game.service.r) ServiceManagerProxy.getService(com.yy.hiyo.game.service.r.class);
        UserInfoKS r0 = this.b;
        return r1.Ck(r0.uid, this.m, this.n, this.f, x(r0.nick));
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected void n(Context r1) {
        this.k = r1;
        w();
    }
}
