package com.yy.hiyo.coins.gamecoins.view;

import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements Runnable {
    final /* synthetic */ CoinGradeMultipleView a;

    m(CoinGradeMultipleView r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (CoinGradeMultipleView.u(this.a) < 0) goto L9;
        com.yy.base.logger.m.l("CoinGradeMultipleView", "counting down", new Object[0]);
        YYTextView r0 = CoinGradeMultipleView.B(this.a);
        if (r0 == null) goto L8;
        r0.setText(x0.k(R.string.btn_no_double) + '(' + CoinGradeMultipleView.u(this.a) + "s)");
    L8:
        CoinGradeMultipleView r1 = this.a;
        CoinGradeMultipleView.C(r1, CoinGradeMultipleView.u(r1) - 1);
        com.yy.base.taskexecutor.u.Y(this);
        com.yy.base.taskexecutor.u.X(this, 1000);
        return;
    L9:
        com.yy.base.logger.m.l("CoinGradeMultipleView", "counting down time out, no double", new Object[0]);
        com.yy.hiyo.coins.gamecoins.interfaces.c r2 = this.a.getCallback();
        if (r2 == null) goto L14;
        r2.d(1);
        return;
    }
}
