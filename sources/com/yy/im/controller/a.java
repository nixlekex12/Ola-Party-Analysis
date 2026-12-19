package com.yy.im.controller;

import android.os.Bundle;
import android.os.Message;
import androidx.annotation.NonNull;
import com.yy.appbase.data.OutOfLineBean;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.o;
import com.yy.appbase.ui.panel.IPanelView;
import com.yy.base.utils.d1;
import com.yy.framework.core.d;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.bean.CInterregion;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.im.base.b;
import com.yy.hiyo.im.j;
import com.yy.hiyo.im.l;
import com.yy.hiyo.im.r;
import com.yy.hiyo.im.session.base.data.g;
import com.yy.hiyo.im.session.base.data.h;
import com.yy.hiyo.im.t;
import com.yy.hiyo.im.v;
import com.yy.im.chatim.MsgReceiveService;
import com.yy.im.chatim.MsgSendServiceDelegate;
import com.yy.im.cim.CIMProxy;
import com.yy.im.cim.CimPullMsgRespItem;
import com.yy.im.cim.CimPullParamsItem;
import com.yy.im.cim.s;
import com.yy.webservice.event.JsEvent;
import com.yy.yylite.commonbase.hiido.i;
import ikxd.msg.PullType;

/* JADX INFO: loaded from: classes9.dex */
public class a extends k implements r {
    private l a;
    private com.yy.hiyo.im.k b;
    private long c;
    private boolean d;

    public a(m r2) {
        super(r2);
        this.a = new MsgSendServiceDelegate();
        this.b = new MsgReceiveService(this.mContext);
    }

    private void tO(String r2) {
        if (d1.e(r2) == false) goto L6;
        d1.t(r2);
        return;
    }

    @Override // com.yy.hiyo.im.r
    public t Gb(Object r4) {
        if ((r4 instanceof g) == false) goto L6;
        t r0 = new t();
        g r5 = (g) r4;
        r0.a = r5.a();
        r0.b = r5.b();
        r0.c = r5.c();
        return r0;
    L6:
        if ((r4 instanceof Long) == false) goto L10;
        t r1 = new t();
        long r2 = ((Long) r4).longValue();
    L8:
        r1.b = r2;
        return r1;
    L10:
        if ((r4 instanceof h) == false) goto L12;
        r1 = new t();
        h r6 = (h) r4;
        r1.a = r6.c;
        r2 = r6.a.i();
        goto L8
    L12:
        return null;
    }

    @Override // com.yy.hiyo.im.r
    public b Gz(String r10) {
        CimPullParamsItem r11 = (CimPullParamsItem) com.yy.base.utils.json.a.j(r10, CimPullParamsItem.class);
        v0.h r0 = null;
        if (r11 == null) goto L9;
        CIMProxy.n r1 = r11.getAnthor();
        if (r1 == null) goto L7;
        r0 = new v0.h(r1.n(), r1.o(), r1);
    L7:
        b r8 = new b(r11.getNum(), r11.getOffset(), r11.getSnap());
        r8.d(r11.getAllowCache());
        r8.e(r0);
        r8.f(r11.getNextFromColdData());
        r8.g(r11.getTotal());
        return r8;
    L9:
        return null;
    }

    @Override // com.yy.hiyo.im.r
    public void J3() {
        if (this.d == false) goto L5;
        return;
    L5:
        JsEvent[] r0 = new com.yy.im.web.a(getEnvironment()).tO();
        if (com.yy.base.utils.r.j(r0) == false) goto L8;
        return;
    L8:
        int r1 = r0.length;
        int r3 = 0;
    L9:
        if (r3 >= r1) goto L11;
        JsEvent r4 = r0[r3];
        ((h0) getServiceManager().U(h0.class)).Ai(r4);
        r3 = r3 + 1;
        goto L9
    L11:
        this.d = true;
        com.yy.base.logger.m.l("IMController", "addImJsEvent", new Object[0]);
    }

    @Override // com.yy.hiyo.im.r
    public void Qv() {
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        ImOufOfLineManager.INSTANCE.setDbBox(((o) getServiceManager().U(o.class)).Pk(OutOfLineBean.class));
        return;
    }

    @Override // com.yy.hiyo.im.r
    public void Rz(String r1, String r2, BaseImMsg r3, j r4) {
        com.yy.im.cim.h.d(r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.im.r
    public long Sh() {
        return this.c;
    }

    @Override // com.yy.hiyo.im.r
    public void Wi(boolean r5) {
        if (r5 == true) goto L4;
        return;
    L4:
        if (com.yy.appbase.account.b.n() <= 0) goto L8;
        com.yy.base.logger.m.l("App", "N_FOREGROUND_CHANGE", new Object[0]);
        this.b.b(PullType.Default.getValue());
        return;
    }

    @Override // com.yy.hiyo.im.r
    public boolean Xn() {
        return false;
    }

    @Override // com.yy.hiyo.im.r
    public void b2(String r1, CInterregion r2, v0.h r3, int r4, boolean r5, v0.d r6) {
        com.yy.im.cim.h.e(r1, r2, r3, r4, r5, r6);
    }

    @Override // com.yy.hiyo.im.r
    public void cJ(com.yy.appbase.im.b r8) {
        long r0 = r8.b();
        Message r2 = Message.obtain();
        if (10 != r0) goto L5;
    L19:
        r2.what = com.yy.appbase.a.m;
        Bundle r9 = new Bundle();
        r9.putLong("target_uid", r0);
        r9.putString("im_room_id", v.e(com.yy.appbase.account.b.n(), r0));
        r9.putBoolean("xiaolang_from_push", false);
        r2.setData(r9);
        sendMessage(r2);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20044725").p("function_id", "hago_im_click"));
        return;
    L5:
        if (14 == r0) goto L19;
        if (15 == r0) goto L19;
        if (16 == r0) goto L19;
        if (19 == r0) goto L19;
        if (17 == r0) goto L19;
        if (13 != r0) goto L18;
        r2.what = com.yy.appbase.a.n;
        Bundle r10 = new Bundle();
        r10.putLong("target_uid", r0);
        r2.setData(r10);
        sendMessage(r2);
        return;
    L18:
        r2.what = d.IM_ROOM_SHOW;
        Bundle r4 = new Bundle();
        r4.putLong("target_uid", r0);
        r4.putInt("im_page_source", r8.a());
        r2.setData(r4);
        sendMessageSync(r2);
    }

    @Override // com.yy.hiyo.im.r
    public String ek(com.yy.hiyo.im.base.a r4) {
        if (r4 != null) goto L5;
        return "";
    L5:
        v0.h r0 = r4.c();
        if (r0 != null) goto L8;
    L10:
        CimPullMsgRespItem r1 = new CimPullMsgRespItem(r4.a(), null, r4.b());
    L12:
        return com.yy.base.utils.json.a.o(r1);
    L8:
        if ((r0.a() instanceof CIMProxy.n) == false) goto L10;
        r1 = new CimPullMsgRespItem(r4.a(), (CIMProxy.n) r0.a(), r4.b());
        goto L12
    }

    @Override // com.yy.hiyo.im.r
    @NonNull
    public com.yy.hiyo.im.k kj() {
        if (this.b != null) goto L6;
        this.b = new MsgReceiveService(this.mContext);
    L6:
        return this.b;
    }

    @Override // com.yy.hiyo.im.r
    public void kr(long r1) {
        this.c = r1;
    }

    @Override // com.yy.hiyo.im.r
    public IPanelView pj(long r5, com.yy.appbase.ui.panel.b r7) {
        if (10 != r5) goto L5;
        return null;
    L5:
        if (14 != r5) goto L7;
        return null;
    L7:
        if (15 != r5) goto L9;
        return null;
    L9:
        if (16 != r5) goto L11;
        return null;
    L11:
        if (19 != r5) goto L13;
        return null;
    L13:
        if (17 != r5) goto L15;
        return null;
    L15:
        if (13 == r5) goto L28;
        Message r1 = Message.obtain();
        r1.what = com.yy.im.msg.a.P;
        Bundle r2 = new Bundle();
        r2.putLong("target_uid", r5);
        r2.putInt("im_page_source", 22);
        r1.setData(r2);
        r1.obj = r7;
        Object r6 = sendMessageSync(r1);
        if (r6 != null) goto L21;
        return null;
    L21:
        return (IPanelView) r6;
    L28:
        return null;
    }

    @Override // com.yy.hiyo.im.r
    public com.yy.hiyo.channel.base.bean.unreadmsg.b ve() {
        return new s();
    }

    @Override // com.yy.hiyo.im.r
    public void w() {
        this.b.w();
        Qv();
    }

    @Override // com.yy.hiyo.im.r
    @NonNull
    public l wx() {
        if (this.a != null) goto L6;
        this.a = new MsgSendServiceDelegate();
    L6:
        return this.a;
    }

    @Override // com.yy.hiyo.im.r
    public <T> void xn(int r14, long r15, int r17, @NonNull com.yy.appbase.data.j.l<T> r18) {
        tO(v.e(com.yy.appbase.account.b.n(), r15));
        if (r14 > 0) goto L5;
    L10:
        r18.a(null);
        return;
    L5:
        if (r15 <= 0) goto L10;
        if (r17 != 1) goto L9;
        com.yy.im.module.room.utils.a.c(getServiceManager(), r15, v.e(com.yy.appbase.account.b.n(), r15), r14, r18);
        return;
    L9:
        com.yy.im.module.room.utils.a.a(getServiceManager(), 0, v.e(com.yy.appbase.account.b.n(), r15), r14, r18);
    }
}
