package com.yy.hiyo.module.floatwindow;

import android.content.Context;
import android.os.Message;
import android.os.PowerManager;
import com.hgrouter.HgRouter;
import com.yy.appbase.push.NotificationManager;
import com.yy.appbase.push.t;
import com.yy.appbase.screen.c;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.d;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.im.base.o;

/* JADX INFO: loaded from: classes8.dex */
public class a extends k {
    private c a;
    private o b;
    private String c;

    /* JADX INFO: renamed from: com.yy.hiyo.module.floatwindow.a$a, reason: collision with other inner class name */
    class C2112a implements c {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.module.floatwindow.a$a$a, reason: collision with other inner class name */
        class RunnableC2113a implements Runnable {
            final /* synthetic */ C2112a a;

            RunnableC2113a(C2112a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.uO(this.a.a);
            }
        }

        C2112a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.screen.c
        public void a(Context r1) {
        }

        @Override // com.yy.appbase.screen.c
        public void b(Context r3) {
            a.tO(this.a);
            u.X(new RunnableC2113a(this), 2000);
        }

        @Override // com.yy.appbase.screen.c
        public void c(Context r1) {
        }
    }

    public a(m r1) {
        super(r1);
    }

    static /* synthetic */ void tO(a r0) {
        r0.zO();
    }

    static /* synthetic */ void uO(a r0) {
        r0.vO();
    }

    private void vO() {
        if (this.b != null) goto L6;
        com.yy.base.logger.m.l("FloatWindowController", "error! MsgItem is null", new Object[0]);
        return;
    L6:
        t r0 = new t();
        r0.i(this.b.j());
        r0.e("256");
        r0.j(this.c);
        r0.h(this.b.h());
        r0.l(this.b.i());
        r0.c(this.b.g());
        r0.b(this.b.a());
        r0.m(this.b.b());
        NotificationManager.Instance.showNotification(this.mContext, r0);
    }

    private c wO() {
        if (this.a != null) goto L6;
        this.a = new C2112a(this);
    L6:
        return this.a;
    }

    private boolean xO(Context r2) {
        return ((PowerManager) r2.getSystemService("power")).isScreenOn();
    }

    private void yO() {
        com.yy.base.logger.m.l("FloatWindowController", "registerScreenBroadcastReceiver", new Object[0]);
        ((com.yy.appbase.screen.a) HgRouter.g(com.yy.appbase.screen.a.class)).n3(wO());
    }

    private void zO() {
        com.yy.base.logger.m.l("FloatWindowController", "unRegisterScreenBroadcastReceiver", new Object[0]);
        if (this.a == null) goto L6;
        ((com.yy.appbase.screen.a) HgRouter.g(com.yy.appbase.screen.a.class)).Gj(this.a);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        if (r3.what != d.ADD_FLOAT_WINDOW) goto L14;
        Object r0 = r3.obj;
        if ((r0 instanceof o) == false) goto L14;
        this.b = (o) r0;
        if (r3.getData() == null) goto L10;
        this.c = r3.getData().getString("type");
    L10:
        if (xO(this.mContext) == false) goto L12;
        vO();
        goto L14
    L12:
        yO();
    L14:
        if (r3.what != d.REMOVE_FLOAT_WINDOW) goto L17;
        this.b = null;
        return;
    }
}
