package com.yy.hiyo.videorecord.video;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.env.l;
import com.yy.base.utils.r;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.videorecord.p;
import com.yy.hiyo.videorecord.s;

/* JADX INFO: loaded from: classes9.dex */
public class e extends k implements c, h.c {
    private PreVideoViewWindow a;
    private com.yy.hiyo.videorecord.base.a b;
    private String c;
    private p d;

    public e(m r1) {
        super(r1);
        this.c = "";
    }

    private void showWindow() {
        if (this.a == null) goto L5;
    L9:
        this.mWindowMgr.q(this.a, false);
        return;
    L5:
        if (this.d != null) goto L7;
        PreVideoViewWindow r0 = new PreVideoViewWindow(this.mContext, this, new d(this), "PreVideoWindow", this.b, this);
    L8:
        this.a = r0;
        goto L9
    L7:
        r0 = new PreVideoViewWindow(this.mContext, this, new d(this), "PreVideoWindow", this.b, this, this.d);
        goto L8
    }

    @Override // com.yy.hiyo.videorecord.video.c
    public void D4() {
        if (TextUtils.isEmpty(this.c) == true) goto L6;
        this.mWindowMgr.p(false, this.a);
        ((i0) getServiceManager().U(i0.class)).nO(this.c + "&openGameSource=20");
        return;
    }

    @Override // com.yy.hiyo.videorecord.video.h.c
    public void exit() {
        this.mWindowMgr.p(false, this.a);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r22) {
        super.handleMessage(r22);
        int r2 = r22.what;
        if (r2 != com.yy.appbase.a.A) goto L11;
        Bundle r1 = (Bundle) r22.obj;
        String r18 = r1.getString(RemoteMessageConst.Notification.URL);
        float r3 = r1.getFloat("width");
        float r4 = r1.getFloat("height");
        String r14 = r1.getString("cover_url");
        this.c = r1.getString("jump_link");
        int r15 = (int) r3;
        int r5 = (int) r4;
        this.b = new com.yy.hiyo.videorecord.base.a(r14, r15, r5, 0, r18, r1.getInt("dataSource", 100), this.c);
        if (r1.getBoolean("close_channel", true) == true) goto L7;
    L9:
        showWindow();
        return;
    L7:
        if (r.e(l.z()) == true) goto L9;
    L8:
        sendMessage(com.yy.appbase.a.d.g);
        goto L9
    L11:
        if (r2 != com.yy.appbase.a.B) goto L14;
        com.yy.hiyo.videorecord.video.common.impl.c.x().L(true);
        return;
    L14:
        if (r2 != com.yy.appbase.a.C) goto L21;
        Bundle r6 = r22.getData();
        this.d = (p) r22.obj;
        String r19 = r6.getString(RemoteMessageConst.Notification.URL);
        float r7 = r6.getFloat("width");
        float r8 = r6.getFloat("height");
        String r16 = r6.getString("cover_url");
        this.c = r6.getString("jump_link");
        int r17 = (int) r7;
        int r9 = (int) r8;
        this.b = new com.yy.hiyo.videorecord.base.a(r16, r17, r9, 0, r19, r6.getInt("dataSource", 100), this.c);
        if (r6.getBoolean("close_channel", true) == false) goto L9;
        if (r.e(l.z()) == true) goto L9;
    L21:
        if (r2 != com.yy.appbase.a.D) goto L30;
        com.yy.hiyo.videorecord.base.a r10 = this.b;
        if (r10 != null) goto L25;
        return;
    L25:
        if (r.k(r10.e, (String) r22.obj) == false) goto L32;
        exit();
        return;
    L32:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r4) {
        super.onWindowAttach(r4);
        p r5 = this.d;
        if (r5 != null) goto L5;
        h r6 = this.a.uc(this.mContext, this.b);
    L6:
        r6.mc();
        return;
    L5:
        r6 = this.a.wc(this.mContext, this.b, r5);
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        PreVideoViewWindow r4 = this.a;
        if (r4 == null) goto L5;
        r4.uc(this.mContext, this.b).removeAllViews();
        this.a = null;
    L5:
        ((s) ServiceManagerProxy.c().U(s.class)).BH(false);
    }
}
