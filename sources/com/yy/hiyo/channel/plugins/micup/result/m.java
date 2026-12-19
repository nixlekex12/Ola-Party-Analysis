package com.yy.hiyo.channel.plugins.micup.result;

import android.os.Bundle;
import android.os.Message;
import com.yy.base.utils.r;
import com.yy.framework.core.ui.AbstractWindow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class m extends com.yy.framework.core.l implements g {
    private MicUpResultWindow a;
    private a b;

    public interface a {
        void a(boolean r1);
    }

    public m(com.yy.framework.core.m r1) {
        super(r1);
    }

    private boolean tO(@NotNull Message r2) {
        Bundle r3 = r2.getData();
        if (r3.containsKey("room_id") == true) goto L5;
    L9:
        return false;
    L5:
        if (r3.containsKey("term") == false) goto L9;
        if (r3.containsKey("is_audience") == false) goto L9;
        return true;
    }

    private void uO(boolean r3) {
        MicUpResultWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(r3, r0);
        this.a = null;
        return;
    }

    private void vO(Message r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Bundle r5 = r4.getData();
        boolean r0 = true;
        if (r5 == null) goto L8;
        r0 = r5.getBoolean("with_anim", true);
    L8:
        String r1 = null;
        if (r5 == null) goto L13;
        r1 = r5.getString("room_id", null);
    L13:
        if (r.e(r1) == false) goto L15;
    L14:
        uO(r0);
        return;
    L15:
        MicUpResultWindow r6 = this.a;
        if (r6 != null) goto L18;
        return;
    L18:
        if (r.k(r1, r6.getRoomId()) == true) goto L14;
    }

    private void wO(Message r8) {
        if (tO(r8) == true) goto L5;
        com.yy.base.featurelog.d.a("FTMicUpResult", "show result page but parameter incomplete", new Object[0]);
        return;
    L5:
        if (this.a == null) goto L7;
        uO(true);
    L7:
        Bundle r0 = r8.getData();
        boolean r2 = r0.getBoolean("is_audience");
        String r3 = r0.getString("room_id");
        int r4 = r0.getInt("term");
        int r1 = r0.getInt("role_type", 9);
        Object r9 = r8.obj;
        if ((r9 instanceof a) == false) goto L10;
        this.b = (a) r9;
    L10:
        MicUpResultWindow r10 = new MicUpResultWindow(this.mContext, this, "MicUpResultWindow", r2);
        this.a = r10;
        r10.Nc(r3, r4, r1);
        this.a.Sc(getServiceManager(), this.mDialogLinkManager);
        this.mWindowMgr.r(this.a, true);
    }

    private void xO(String r3) {
        ((com.yy.hiyo.game.service.e) getServiceManager().U(com.yy.hiyo.game.service.e.class)).play(r3);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.result.g
    public void J7(boolean r2) {
        uO(true);
        a r0 = this.b;
        if (r0 == null) goto L5;
        r0.a(r2);
    L5:
        this.b = null;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != com.yy.hiyo.channel.plugins.micup.common.a.a) goto L6;
        wO(r3);
        return;
    L6:
        if (r0 != com.yy.hiyo.channel.plugins.micup.common.a.b) goto L8;
        vO(r3);
        return;
    L8:
        com.yy.base.featurelog.d.a("FTMicUpResult", "cannot handle this message.", new Object[0]);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r1) {
        super.onWindowAttach(r1);
        xO("micUpResultShow");
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        J7(false);
        return true;
    }
}
