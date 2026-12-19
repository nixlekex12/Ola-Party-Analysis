package com.yy.hiyo.camera.base.ablum_select.ablum;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.c;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view.SelectPreviewMain;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes6.dex */
public class b extends com.yy.framework.core.b {
    private SelectPreviewMain a;

    public b(m r1) {
        super(r1);
    }

    private void tO() {
        this.a = null;
    }

    private void uO() {
        SelectPreviewMain r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        tO();
    }

    private void vO(Bundle r10, c r11, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r12, Boolean r13, int r14) {
        if (this.a != null) goto L5;
        this.a = new SelectPreviewMain(getEnvironment().getContext(), this, r10, r11, r12, r13, r14);
    L5:
        this.mWindowMgr.r(this.a, true);
        if ((r12 instanceof com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.InterfaceC1194b) == false) goto L11;
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.InterfaceC1194b r15 = (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.InterfaceC1194b) r12;
        if (r15.ga() == null) goto L12;
        i.O(r15.ga().p("function_id", "picture_preview_click"));
        return;
    L12:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r10) {
        super.handleMessage(r10);
        int r0 = com.yy.hiyo.camera.base.ablum_select.a.e;
        int r1 = r10.what;
        if (r0 != r1) goto L8;
        Object r2 = r10.obj;
        if ((r2 instanceof Object[]) == false) goto L11;
        Object[] r3 = (Object[]) r2;
        vO((Bundle) r3[0], (c) r3[1], (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c) r3[2], Boolean.valueOf(r10.getData().getBoolean("disable_channel_mini", false)), r10.getData().getInt(RemoteMessageConst.FROM, 0));
        return;
    L11:
        return;
    L8:
        if (com.yy.hiyo.camera.base.ablum_select.a.f != r1) goto L13;
        uO();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        tO();
    }
}
