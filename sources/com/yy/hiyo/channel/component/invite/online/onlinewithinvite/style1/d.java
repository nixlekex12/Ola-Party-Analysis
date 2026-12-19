package com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Runnable {
    final /* synthetic */ OnlineView a;

    d(OnlineView r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        m.l("OnlineView", "mAnimatorRunnable run", new Object[0]);
        if (OnlineView.t3(this.a).size() > 0) goto L5;
        return;
    L5:
        if (OnlineView.s3(this.a).size() <= 4) goto L23;
        com.yy.hiyo.channel.component.invite.base.b r1 = OnlineView.u3(this.a);
        if (r1 == null) goto L24;
        OnlineView r2 = this.a;
        b r3 = OnlineView.r3(r2);
        if (r3 == null) goto L11;
        Integer r4 = Integer.valueOf(r3.getItemCount());
    L12:
        int r5 = CommonExtensionsKt.o(r4) - 1;
        if (r5 < 0) goto L25;
        OnlineView.t3(r2).remove(r5);
        b r6 = OnlineView.r3(r2);
        if (r6 == null) goto L17;
        r6.notifyItemRemoved(r5);
    L17:
        OnlineView.t3(r2).add(0, r1);
        b r7 = OnlineView.r3(r2);
        if (r7 == null) goto L20;
        r7.notifyItemInserted(0);
    L20:
        u.X(this, 10000);
        return;
    L25:
        return;
    L11:
        r4 = null;
        goto L12
    L24:
        return;
    }
}
