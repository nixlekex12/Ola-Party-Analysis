package com.yy.game.module.streakwin;

import android.content.DialogInterface;
import android.os.Message;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.streakwin.StreakWinData;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes5.dex */
public class c extends k implements e.h {
    private e a;
    private com.yy.game.module.streakwin.ui.a b;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ c b;

        /* JADX INFO: renamed from: com.yy.game.module.streakwin.c$a$a, reason: collision with other inner class name */
        class RunnableC0989a implements Runnable {
            final /* synthetic */ StreakWinData a;
            final /* synthetic */ a b;

            RunnableC0989a(a r1, StreakWinData r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.tO(this.b.b, this.a);
                i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024413").p("function_id", "msg_click").p("win_times", String.valueOf(this.a.getCount())));
            }
        }

        a(c r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.W(new RunnableC0989a(this, (StreakWinData) com.yy.base.utils.json.a.j(this.a, StreakWinData.class)));
        }
    }

    class b implements DialogInterface.OnDismissListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r2) {
            c.uO(this.a, null);
        }
    }

    public c(m r1) {
        super(r1);
    }

    static /* synthetic */ void tO(c r0, StreakWinData r1) {
        r0.wO(r1);
    }

    static /* synthetic */ com.yy.game.module.streakwin.ui.a uO(c r0, com.yy.game.module.streakwin.ui.a r1) {
        r0.b = r1;
        return r1;
    }

    private void vO(Message r2) {
        if (r2.getData() == null) goto L6;
        u.q(new a(this, r2.getData().getString("winning_streak_data")));
        return;
    }

    private void wO(StreakWinData r7) {
        if (this.b != null) goto L5;
        e r1 = new e((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class));
        this.a = r1;
        r1.k(this);
        this.b = new com.yy.game.module.streakwin.ui.a(this.mContext, this.a);
    L5:
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).yN(this.b, new b(this));
        UserInfoKS r0 = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r0 != null) goto L8;
    L10:
        if (r7 == null) goto L13;
        this.b.lc(r7);
        return;
    L13:
        return;
    L8:
        if (r0.ver <= 0) goto L10;
        this.b.jc(r0);
        goto L10
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        if (r3.what != com.yy.framework.core.d.SHOW_WINNING_STREAK_DIALOG) goto L6;
        vO(r3);
        return;
    }

    @Override // com.yy.game.module.streakwin.e.h
    public void onFailed() {
    }

    @Override // com.yy.game.module.streakwin.e.h
    public void onSuccess() {
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).FA();
    }
}
