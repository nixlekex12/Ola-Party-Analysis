package com.yy.hiyo.module.handlefileIntent;

import android.os.Message;
import android.view.KeyEvent;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.module.handlefileIntent.view.SelectFriendWindow;

/* JADX INFO: loaded from: classes8.dex */
public class e extends com.yy.framework.core.k {
    private n a;
    private SelectFriendWindow b;
    private boolean c;

    public e(com.yy.framework.core.m r1) {
        super(r1);
        this.c = true;
    }

    private void close() {
        if (this.b == null) goto L9;
        n r0 = this.a;
        if (r0 == null) goto L7;
        r0.l();
    L7:
        this.mWindowMgr.p(!this.c, this.b);
        this.b = null;
        this.a = null;
        return;
    }

    public static /* synthetic */ void tO(e r0) {
        r0.close();
    }

    private void uO() {
        com.yy.hiyo.camera.base.c.a.g();
        if (this.c == false) goto L5;
        getEnvironment().getActivity().moveTaskToBack(true);
    L5:
        Runnable r0 = new d(this);
        if (this.c == false) goto L8;
        long r1 = 500;
    L9:
        u.X(r0, r1);
        return;
    L8:
        r1 = 0;
        goto L9
    }

    private void vO() {
        n r0 = this.a;
        if (r0 == null) goto L5;
        r0.m();
    L5:
        this.b = null;
        this.a = null;
    }

    private void wO(p r4) {
        close();
        this.b = null;
        this.a = null;
        SelectFriendWindow r0 = new SelectFriendWindow(getEnvironment().getContext(), this, "SelectFriendWindow");
        this.b = r0;
        n r1 = new n(r0, r4);
        this.a = r1;
        this.b.setPresenter(r1);
        this.a.t();
        this.mWindowMgr.r(this.b, false);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r6) {
        int r0 = r6.what;
        com.yy.hiyo.app.handleintent.b r1 = com.yy.hiyo.app.handleintent.b.a;
        boolean r3 = false;
        if (r0 != r1.a()) goto L8;
        Object r7 = r6.obj;
        if ((r7 instanceof Object[]) == false) goto L23;
        Object[] r8 = (Object[]) r7;
        this.c = !((Boolean) r8[0]).booleanValue();
        wO(new g((String) r8[1]));
        com.yy.hiyo.camera.base.c.a.f();
        return;
    L23:
        return;
    L8:
        if (r6.what != r1.b()) goto L13;
        Object r9 = r6.obj;
        if ((r9 instanceof Object[]) == false) goto L25;
        Object[] r10 = (Object[]) r9;
        this.c = !((Boolean) r10[0]).booleanValue();
        wO(new q((String) r10[1]));
        com.yy.hiyo.camera.base.c.a.h();
        return;
    L25:
        return;
    L13:
        if (f.b != r6.what) goto L27;
        Object r11 = r6.obj;
        if ((r11 instanceof Boolean) == true) goto L17;
    L19:
        if (r3 == false) goto L21;
        uO();
        return;
    L21:
        close();
        return;
    L17:
        if (((Boolean) r11).booleanValue() == false) goto L19;
        r3 = true;
        goto L19
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        vO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r3, KeyEvent r4) {
        if (r3 == 4) goto L5;
    L7:
        return true;
    L5:
        if (r4.getAction() != 1) goto L7;
        uO();
        goto L7
    }
}
