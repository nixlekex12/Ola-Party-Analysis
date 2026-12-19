package com.yy.hiyo.channel.component.profile.headFrame;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.t;
import com.yy.base.env.l;
import com.yy.base.featurelog.d;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.mvp.base.j;

/* JADX INFO: loaded from: classes6.dex */
public class HeadFramePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {
    private j.a<q> h;

    class a implements j.a<q> {
        final /* synthetic */ HeadFramePresenter a;

        a(HeadFramePresenter r1) {
            this.a = r1;
        }

        public void a(q r5) {
            if (r5 != null) goto L7;
            d.b("FTHeadFrame", "onHandleNotify notify null", new Object[0]);
            return;
        L7:
            if (p1.k(this.a.getChannel().e(), r5.a) == true) goto L14;
            d.b("FTHeadFrame", "onHandleNotify roomId not right, currentRoomId:%s, service roomId:%s", new Object[]{this.a.getChannel().e(), r5.a});
            if (l.F() == true) goto L12;
            return;
        L12:
            throw new RuntimeException("onHandleNotify roomId not right, notifyRoomId " + r5.a + ",\n roomData" + this.a.getChannel().toString());
        L14:
            if (r5.b != q.b.e) goto L17;
            HeadFramePresenter.jf(this.a, r5.c.a);
            HeadFramePresenter.kf(this.a, r5.c.a);
            return;
        }

        @Override // com.yy.hiyo.mvp.base.j.a
        public /* bridge */ /* synthetic */ void h0(q r1) {
            a(r1);
        }
    }

    public HeadFramePresenter() {
        this.h = new a(this);
    }

    static /* synthetic */ void jf(HeadFramePresenter r0, NotifyDataDefine.JoinNotify r1) {
        r0.lf(r1);
    }

    static /* synthetic */ void kf(HeadFramePresenter r0, NotifyDataDefine.JoinNotify r1) {
        r0.mf(r1);
    }

    private void lf(NotifyDataDefine.JoinNotify r10) {
        if (r10 != null) goto L5;
    L15:
        d.a("FTHeadFrame", "checkHeadFrame notify null", new Object[0]);
        return;
    L5:
        if (r10.user < 0) goto L15;
        if (r10.iconframeID <= 0) goto L15;
        ((t) ServiceManagerProxy.d().U(t.class)).JA(r10.user, (int) r10.iconframeID);
        if (r10.iconframeID != 0) goto L12;
        return;
    L12:
        if (((t) ServiceManagerProxy.d().U(t.class)).hE((int) r10.iconframeID) == true) goto L18;
        ((t) ServiceManagerProxy.d().U(t.class)).Pw();
        return;
    }

    private void mf(NotifyDataDefine.JoinNotify r4) {
        if (r4 != null) goto L6;
        d.b("FTHeadFrame", "handleEnterRoom notify null", new Object[0]);
        return;
    L6:
        t r5 = (t) ServiceManagerProxy.d().U(t.class);
        if (r5.pM() == true) goto L10;
        d.b("FTHeadFrame", "voice room cache null, requestConfig", new Object[0]);
        r5.Pw();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(c r3, boolean r4) {
        super.Fc(r3, r4);
        d.b("FTHeadFrame", "onPageAttach", new Object[0]);
        d.b("FTHeadFrame", "NotifyDispatcher addHandler", new Object[0]);
        if (L2() == null) goto L6;
        L2().a(this.h);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (L2() == null) goto L6;
        d.b("FTHeadFrame", "onDestroy removeHandler", new Object[0]);
        L2().b(this.h);
        return;
    }
}
