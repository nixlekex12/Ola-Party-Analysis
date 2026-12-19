package com.yy.hiyo.channel.creator;

import android.os.Message;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.creator.window.FamilyCreateWindow;
import com.yy.hiyo.channel.creator.window.family.CreateFamilyInfo;
import com.yy.hiyo.channel.creator.window.family.FamilyCreatePage;
import com.yy.hiyo.mvp.base.r;
import java.util.Iterator;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.FamilyTheme;
import net.ihago.channel.srv.mgr.FamilyThemeInfo;

/* JADX INFO: loaded from: classes7.dex */
public class d extends r implements o {
    private final com.yy.hiyo.channel.creator.a b;
    private FamilyCreateWindow c;
    private CreateFamilyInfo d;
    protected com.yy.framework.core.ui.dialog.frame.h f;
    private int g;

    @NonNull
    private com.yy.hiyo.channel.base.bean.create.a h;

    class a implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ com.yy.hiyo.channel.base.bean.create.a a;
        final /* synthetic */ d b;

        a(d r1, com.yy.hiyo.channel.base.bean.create.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(Boolean r1, Object... r2) {
            if (r1.booleanValue() == false) goto L6;
            d.yO(this.b, this.a);
            return;
        L6:
            if (r2.length <= 0) goto L12;
            Object r3 = r2[0];
            if ((r3 instanceof String) == false) goto L13;
            e0 r4 = new e0();
            r4.q((String) r3);
            r4.s(x0.k(R.string.tips_recharge_warning_got));
            r4.f();
            this.b.getDialogLinkManager().x(r4);
            return;
        L13:
            return;
        }
    }

    class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, String r5, Object... r6) {
            if (d.AO(this.a) == null) goto L6;
            d.AO(this.a).getPage().hideLoading();
        L6:
            if (r4 == ECode.FAMILY_CREATE_FROZE.getValue()) goto L8;
            return;
        L8:
            if (r6.length <= 0) goto L14;
            Object r7 = r6[0];
            if ((r7 instanceof Long) == false) goto L15;
            String r8 = s1.e(((Long) r7).longValue(), false);
            this.a.f.x(com.yy.appbase.ui.dialog.l.c().p(x0.l(R.string.tips_family_create_froze, new Object[]{r8})).m(x0.k(R.string.btn_ok)).k(true).l(true).j());
            return;
        L15:
            return;
        }

        public void a(Boolean r9, Object... r10) {
            if (r10 != null) goto L4;
        L8:
            String r11 = "";
        L10:
            if (d.AO(this.a) == null) goto L13;
            d.AO(this.a).getPage().hideLoading();
        L13:
            if (d.AO(this.a) == null) goto L15;
            d.AO(this.a).getPage().hideLoading();
            d.CO(this.a).p(true, d.AO(this.a));
            d.BO(this.a, null);
        L15:
            z.i().l(y.b(com.yy.appbase.notify.a.x0, new com.yy.appbase.notify.notifyobj.a(r11, d.zO(this.a).t)));
            return;
        L4:
            if (r10.length <= 0) goto L8;
            Object r0 = r10[0];
            if ((r0 instanceof String) == false) goto L8;
            RoomTrack.INSTANCE.reportNewChannelSuccess((String) r0, "", String.valueOf(com.yy.appbase.account.b.n()), String.valueOf(d.zO(this.a).t), String.valueOf(d.zO(this.a).C));
            r11 = (String) r10[0];
            goto L10
        }
    }

    public d(com.yy.framework.core.m r3) {
        super(r3);
        this.b = new com.yy.hiyo.channel.creator.a(getServiceManager());
        this.d = new CreateFamilyInfo();
        this.h = new com.yy.hiyo.channel.base.bean.create.a.C1206a().c();
        this.d.setWealth(1);
        this.d.setDuration(3);
        this.d.setActiveDay(3);
        this.d.setActiveMic(3);
    }

    static /* synthetic */ FamilyCreateWindow AO(d r0) {
        return r0.c;
    }

    static /* synthetic */ FamilyCreateWindow BO(d r0, FamilyCreateWindow r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ com.yy.framework.core.ui.f CO(d r0) {
        return r0.mWindowMgr;
    }

    private void DO(com.yy.hiyo.channel.base.bean.create.a r4) {
        FamilyThemeInfo r0 = this.d.getSelectedTheme();
        if (r0 != null) goto L5;
        return;
    L5:
        androidx.core.util.d<Integer, Integer> r1 = FO(r0);
        r4.C = r1.a.intValue();
        r4.D = r1.b.intValue();
        com.yy.base.logger.m.l("ChannelCreatorController", "addThemeType theme: {type: " + r0.type + ", name: " + r0.name + "}, firstType = " + r4.C + " secondType = " + r4.D, new Object[0]);
    }

    private void EO(com.yy.hiyo.channel.base.bean.create.a r3) {
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Us(new a(this, r3));
    }

    private androidx.core.util.d<Integer, Integer> FO(FamilyThemeInfo r6) {
        Iterator<FamilyTheme> r0 = ((com.yy.hiyo.channel.creator.service.c) getServiceManager().U(com.yy.hiyo.channel.creator.service.c.class)).a().getFamilyThemes().iterator();
    L4:
        if (r0.hasNext() == false) goto L17;
        FamilyTheme r1 = r0.next();
        if (r1.first_type.equals(r6) == true) goto L8;
        Iterator<FamilyThemeInfo> r2 = r1.second_types.iterator();
    L11:
        if (r2.hasNext() == false) goto L4;
        FamilyThemeInfo r3 = r2.next();
        if (r3.equals(r6) == false) goto L11;
        return new androidx.core.util.d(r1.first_type.type, r3.type);
    L8:
        return new androidx.core.util.d(r1.first_type.type, 0);
    L17:
        return new androidx.core.util.d(0, 0);
    }

    private /* synthetic */ void GO() {
        FamilyCreateWindow r0 = this.c;
        if (r0 == null) goto L6;
        r0.getPage().Mc();
        return;
    }

    private void HO(com.yy.hiyo.channel.base.bean.create.a r4) {
        this.h = r4;
        this.d = new CreateFamilyInfo();
        this.g = r4.a;
        com.yy.framework.core.ui.dialog.frame.h r0 = this.f;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.f = new com.yy.framework.core.ui.dialog.frame.h(this.mContext);
        FamilyCreateWindow r1 = this.c;
        if (r1 == null) goto L8;
        this.mWindowMgr.p(false, r1);
    L8:
        FamilyCreateWindow r2 = new FamilyCreateWindow(getActivity(), this, this.d);
        this.c = r2;
        if (r4.h == false) goto L12;
    L10:
        FamilyCreatePage r5 = r2.getPage();
    L11:
        r5.id();
    L22:
        this.c.getPage().kd();
        RoomTrack.INSTANCE.reportCreateFamilyShow();
        this.mWindowMgr.r(this.c, true);
        com.yy.base.taskexecutor.u.X(new c(this), 300);
        return;
    L12:
        int r6 = this.g;
        if (r6 != 0) goto L19;
        if (com.yy.appbase.abtest.newab.a.d.equals(com.yy.appbase.abtest.newab.d.q.getTest()) == false) goto L17;
        FamilyCreatePage r7 = this.c.getPage();
    L21:
        r7.hd();
        goto L22
    L17:
        r5 = this.c.getPage();
        goto L11
    L19:
        if (r6 != 2) goto L10;
        r7 = r2.getPage();
        goto L21
    }

    public static /* synthetic */ void xO(d r0) {
        r0.GO();
    }

    static /* synthetic */ void yO(d r0, com.yy.hiyo.channel.base.bean.create.a r1) {
        r0.HO(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.base.bean.create.a zO(d r0) {
        return r0.h;
    }

    @Override // com.yy.hiyo.channel.creator.o
    public void HH(int r2, @NonNull String r3, String r4, boolean r5) {
        if (r3.isEmpty() == false) goto L5;
        ToastUtils.l(this.mContext, R.string.toast_nick_all_white);
        return;
    L5:
        FamilyCreateWindow r0 = this.c;
        if (r0 == null) goto L8;
        r0.getPage().showLoading();
    L8:
        com.yy.hiyo.channel.base.bean.create.a r1 = this.h;
        r1.b = r3;
        r1.n = r4;
        r1.a = r2;
        r1.v = "hago.family";
        r1.s = 1;
        r1.o = new ChannelPluginData(1, "base");
        if (r5 == false) goto L11;
        this.h.w = 1;
    L12:
        DO(this.h);
        this.b.b(this.mContext, this.h, new b(this));
        return;
    L11:
        this.h.w = 2;
        goto L12
    }

    @Override // com.yy.hiyo.channel.creator.o
    public void dD(boolean r2) {
        this.d.setOpen(Boolean.valueOf(r2));
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != com.yy.appbase.a.d.G) goto L14;
        Object r4 = r3.obj;
        if ((r4 instanceof com.yy.hiyo.channel.base.bean.create.a) == false) goto L14;
        com.yy.hiyo.channel.base.bean.create.a r5 = (com.yy.hiyo.channel.base.bean.create.a) r4;
        if ("hago.family".equals(r5.v) == false) goto L9;
        EO(r5);
    L10:
        int r6 = r5.t;
        if (r6 == 0) goto L19;
        RoomTrack.INSTANCE.reportNewChannelClick(String.valueOf(r6));
        return;
    L19:
        return;
    L9:
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.D0;
        r1.obj = r5;
        sendMessage(r1);
    L14:
        if (r0 != com.yy.appbase.a.d.N) goto L21;
        FamilyCreateWindow r7 = this.c;
        if (r7 == null) goto L22;
        r7.getPage().hideLoading();
        this.mWindowMgr.p(false, this.c);
        this.c = null;
        return;
    L22:
        return;
    }

    @Override // com.yy.hiyo.channel.creator.o
    public void onBack() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.f;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        FamilyCreateWindow r1 = this.c;
        if (r1 == null) goto L9;
        r1.getPage().hideLoading();
        this.mWindowMgr.p(true, this.c);
        this.c = null;
        return;
    }

    @Override // com.yy.framework.core.b
    public boolean onWindowBackKeyEvent() {
        FamilyCreateWindow r0 = this.c;
        if (r0 == null) goto L5;
        r0.getPage().hideLoading();
    L5:
        com.yy.framework.core.ui.dialog.frame.h r1 = this.f;
        if (r1 == null) goto L9;
        r1.a();
    L9:
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        com.yy.framework.core.ui.dialog.frame.h r3 = this.f;
        if (r3 == null) goto L5;
        r3.a();
    L5:
        vO().G2().E0(Lifecycle.Event.ON_DESTROY);
    }
}
