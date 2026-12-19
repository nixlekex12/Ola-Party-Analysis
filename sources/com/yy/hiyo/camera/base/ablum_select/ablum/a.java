package com.yy.hiyo.camera.base.ablum_select.ablum;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.f;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view.SelectViewMain;

/* JADX INFO: loaded from: classes6.dex */
public class a extends com.yy.framework.core.b {
    private SelectViewMain a;

    public a(m r1) {
        super(r1);
    }

    private void tO() {
        this.a = null;
    }

    private void uO() {
        SelectViewMain r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        tO();
    }

    private void vO(com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a r3) {
        if (this.a != null) goto L5;
        this.a = new SelectViewMain(getEnvironment().getContext(), this, r3);
    L5:
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r7) {
        super.handleMessage(r7);
        int r0 = com.yy.hiyo.camera.base.ablum_select.a.a;
        int r1 = r7.what;
        if (r0 != r1) goto L13;
        if ((r7.obj instanceof com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c) == false) goto L19;
        boolean r2 = r7.getData().getBoolean("disable_channel_mini", false);
        int r3 = r7.getData().getInt("Media_Mode", 0);
        int r4 = r7.getData().getInt("Show_Type", 0);
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a r5 = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a();
        r5.d = (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c) r7.obj;
        r5.c = r2;
        r5.b = r4;
        r5.a = r3;
        r5.e = r7.getData().getInt(RemoteMessageConst.FROM, 0);
        if (r7.getData().containsKey("config") == false) goto L11;
        AlbumConfig r8 = (AlbumConfig) r7.getData().getSerializable("config");
        if (r8 == null) goto L11;
        r5.f = r8.videoDisable;
        r5.g = r8.groupVideoPermissionDays;
    L11:
        vO(r5);
        return;
    L19:
        return;
    L13:
        if (com.yy.hiyo.camera.base.ablum_select.a.b == r1) goto L15;
        return;
    L15:
        if (r7.arg1 != 1001) goto L17;
        sendMessage(f.h);
    L17:
        uO();
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r3) {
        if (com.yy.hiyo.camera.base.ablum_select.a.c != r3.what) goto L9;
        SelectViewMain r0 = this.a;
        if (r0 == null) goto L9;
        r0.F4();
        return null;
    L9:
        return super.handleMessageSync(r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r1) {
        super.notify(r1);
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        sendMessage(f.h);
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        tO();
    }
}
