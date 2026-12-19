package com.yy.im.module.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.d0;
import com.yy.appbase.service.g0;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.emotion.base.gif.bean.Gif;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import com.yy.hiyo.game.base.streakwin.StreakWinData;
import com.yy.im.chatim.OfficialModule;
import com.yy.im.module.room.data.OfficialGamePushInfo;
import ikxd.msg.PullType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"LoopUsage"})
public class p extends e implements j, com.yy.im.module.room.callback.d {
    private Context f;
    private OfficialMessageWindow g;
    private PopupWindow h;
    private boolean i;
    private OfficialModule j;
    private int k;
    private com.yy.hiyo.login.base.b l;

    class a implements com.yy.framework.core.ui.dialog.popmenu.d {
        final /* synthetic */ com.yy.im.model.a a;
        final /* synthetic */ p b;

        /* JADX INFO: renamed from: com.yy.im.module.room.p$a$a, reason: collision with other inner class name */
        class C2617a implements com.yy.appbase.data.j.l {
            final /* synthetic */ com.yy.appbase.data.j a;
            final /* synthetic */ a b;

            C2617a(a r1, com.yy.appbase.data.j r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.appbase.data.j.l
            public void a(ArrayList r7) {
                if (r7 != null) goto L4;
                return;
            L4:
                if (r7.size() <= 0) goto L21;
                Iterator r8 = r7.iterator();
            L7:
                if (r8.hasNext() == false) goto L22;
                ImMessageDBBean r0 = (ImMessageDBBean) r8.next();
                if (r0 == null) goto L7;
                if (r0.getSendTime() != this.b.a.a.getSendTime()) goto L7;
                this.a.z(r0);
                goto L7
            L22:
                return;
            }
        }

        a(p r1, com.yy.im.model.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.d
        public void a(PopupWindow r6, int r7) {
            if (r7 == 0) goto L13;
            if (r7 == 1) goto L7;
            return;
        L7:
            if (p.MO(this.b) == null) goto L9;
            p.MO(this.b).getPager().Tc(this.a);
        L9:
            com.yy.appbase.data.j r8 = ((com.yy.appbase.service.o) this.b.getServiceManager().U(com.yy.appbase.service.o.class)).Pk(ImMessageDBBean.class);
            if (r8 != null) goto L12;
            return;
        L12:
            r8.F(new C2617a(this, r8));
            return;
        L13:
            SystemUtils.q(p.LO(this.b));
            if (this.a.a.getContentType() != 2) goto L19;
            String r9 = this.a.a.getContent();
            int[] r0 = this.a.a.getImageSize();
            if (r0 == null) goto L18;
            HashMap r1 = new HashMap();
            r1.put("width", r0[0] + "");
            r1.put("height", r0[1] + "");
            r9 = com.yy.hiyo.im.v.b(r9, r1);
        L18:
            String r10 = "[image]" + r9 + "[/image]";
        L20:
            SystemUtils.z(r10);
            return;
        L19:
            r10 = this.a.a.getContent();
            goto L20
        }
    }

    class b implements com.yy.appbase.data.j.l<ImMessageDBBean> {
        final /* synthetic */ i a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.appbase.data.j c;
        final /* synthetic */ p d;

        class a implements Runnable {
            final /* synthetic */ ArrayList a;
            final /* synthetic */ b b;

            a(b r1, ArrayList r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.size() <= 0) goto L6;
                this.b.c.V(this.a, true);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.im.module.room.p$b$b, reason: collision with other inner class name */
        class RunnableC2618b implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ b b;

            RunnableC2618b(b r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                p.PO(this.b.d, this.a);
                p.QO(this.b.d, this.a);
            }
        }

        b(p r1, i r2, String r3, com.yy.appbase.data.j r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList<ImMessageDBBean> r11) {
            if (r11 != null) goto L5;
        L37:
            this.a.r8(new ArrayList(1));
            p.NO(this.d);
            return;
        L5:
            if (r11.size() <= 0) goto L37;
            ArrayList<ImMessageDBBean> r12 = ((com.yy.hiyo.im.session.base.c) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.c.class)).hq(r11);
            ArrayList r2 = new ArrayList(r12.size());
            ArrayList r3 = new ArrayList(r12.size());
            Iterator<ImMessageDBBean> r13 = r12.iterator();
            boolean r5 = false;
            boolean r6 = false;
        L9:
            if (r13.hasNext() == false) goto L26;
            ImMessageDBBean r7 = r13.next();
            if (r7.isRead() == true) goto L14;
            r7.setRead(true);
            r5 = true;
            r6 = true;
        L14:
            if (r7.getSessionId() != null) goto L16;
        L24:
            if (r6 == false) goto L9;
            r2.add(r7);
            goto L9
        L16:
            if (r7.getSessionId().equals(this.b) == false) goto L24;
            if (r7.getStatus() != 2) goto L21;
            r7.setStatus(1);
            r6 = true;
        L21:
            if (r7.getMsgType() != 20) goto L23;
            r7.setExtObj((OfficialGamePushInfo) com.yy.base.utils.json.a.j(r7.getReserve3(), OfficialGamePushInfo.class));
        L23:
            r3.add(new com.yy.im.model.a(r7));
            p.OO(this.d, r7);
            goto L24
        L26:
            com.yy.base.taskexecutor.u.q(new a(this, r2));
            Collections.sort(r3, com.yy.im.model.a.d());     // Catch: Exception -> L29
        L31:
            this.a.r8(r3);
            com.yy.base.taskexecutor.u.q(new RunnableC2618b(this, r3));
            if (r5 == false) goto L34;
            return;
        L34:
            if (p.RO(this.d) == true) goto L47;
            com.yy.base.logger.m.l("OfficialMessageControll", "拉取自动回复", new Object[0]);
            p.NO(this.d);
            return;
        L47:
            return;
        L29:
            e = move-exception;
            com.yy.base.logger.m.e("OfficialMessageControll", e);
            goto L31
        }
    }

    class c implements com.yy.hiyo.login.base.b {
        final /* synthetic */ p a;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.m(p.LO(this.a.a), R.string.bind_fb_success, 1);
            }
        }

        class b implements Runnable {
            final /* synthetic */ c a;

            b(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.m(p.LO(this.a.a), R.string.fb_bind_cancel, 1);
            }
        }

        c(p r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.base.b
        public void a(int r1, Exception r2) {
            if (p.SO(this.a) != 0) goto L5;
            p.TO(this.a, r1);
            return;
        L5:
            p.SO(this.a);
        }

        @Override // com.yy.hiyo.login.base.b
        public void onCancel() {
            com.yy.base.taskexecutor.u.W(new b(this));
        }

        @Override // com.yy.hiyo.login.base.b
        public void onSuccess() {
            com.yy.base.taskexecutor.u.W(new a(this));
        }
    }

    class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ p a;

        d(p r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r2) {
            ToastUtils.l(p.LO(this.a), R.string.tips_im_bind_permission_success);
        }
    }

    public p(com.yy.framework.core.m r2) {
        super(r2);
        this.l = new c(this);
        this.f = r2.getContext();
        com.yy.framework.core.z.i().p(com.yy.im.msg.b.F, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.f, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.r, this);
    }

    public static /* synthetic */ void JO(p r0, int r1) {
        r0.VO(r1);
    }

    public static /* synthetic */ void KO(p r0, List r1, com.yy.appbase.service.callback.t r2) {
        r0.WO(r1, r2);
    }

    static /* synthetic */ Context LO(p r0) {
        return r0.f;
    }

    static /* synthetic */ OfficialMessageWindow MO(p r0) {
        return r0.g;
    }

    static /* synthetic */ void NO(p r0) {
        r0.XO();
    }

    static /* synthetic */ void OO(p r0, ImMessageDBBean r1) {
        r0.ZO(r1);
    }

    static /* synthetic */ void PO(p r0, List r1) {
        r0.YO(r1);
    }

    static /* synthetic */ void QO(p r0, List r1) {
        r0.aP(r1);
    }

    static /* synthetic */ boolean RO(p r0) {
        return r0.i;
    }

    static /* synthetic */ int SO(p r0) {
        return r0.k;
    }

    static /* synthetic */ void TO(p r0, int r1) {
        r0.UO(r1);
    }

    private void UO(final int r2) {
        com.yy.base.taskexecutor.u.W(new o(this, r2));
    }

    private /* synthetic */ void VO(int r3) {
        if (r3 != 20410) goto L7;
        Context r4 = this.f;
        int r1 = R.string.fb_err_no_phone_login;
    L5:
        ToastUtils.q(r4, x0.k(r1), 1);
        return;
    L7:
        if (r3 != 20413) goto L10;
        r4 = this.f;
        r1 = R.string.fb_err_account_has_bind_other_phone;
        goto L5
    L10:
        if (r3 != 20412) goto L13;
        r4 = this.f;
        r1 = R.string.fb_err_phone_has_bind_other_account;
        goto L5
    L13:
        if (r3 != 20422) goto L15;
        r4 = this.f;
        r1 = R.string.bind_fail_fb_has_been_used;
        goto L5
    L15:
        r4 = this.f;
        r1 = R.string.fb_connect_fail;
        goto L5
    }

    private /* synthetic */ void WO(List r3, com.yy.appbase.service.callback.t r4) {
        ((g0) getServiceManager().U(g0.class)).O6(r3, r4);
    }

    private void XO() {
        if (getServiceManager() != null) goto L5;
        return;
    L5:
        if (getServiceManager().U(com.yy.hiyo.im.r.class) == null) goto L9;
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).kj().b(PullType.AutoBack.getValue());
        return;
    }

    private void YO(List<com.yy.im.model.a> r6) {
        Iterator<com.yy.im.model.a> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L29;
        com.yy.im.model.a r0 = r7.next();
        if (r0 == null) goto L4;
        ImMessageDBBean r1 = r0.a;
        if (r1 == null) goto L4;
        if (r1.getMsgType() != 49) goto L15;
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "guide_goto_channel_show").p("gid", r0.a.getGameId()).p("remind_type", Integer.toString(1));
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r8);
        return;
    L15:
        if (r0.a.getMsgType() == 46) goto L17;
        return;
    L17:
        if (s1.r(com.yy.appbase.account.b.l(), System.currentTimeMillis()) == false) goto L19;
        String r9 = "1";
    L20:
        r8 = com.yy.yylite.commonbase.hiido.a.o().d("20044725").p("function_id", "hago_im_content_show").p("content_type", "1").p("user_type", r9);
        goto L13
    L19:
        r9 = "2";
        goto L20
    }

    private void ZO(ImMessageDBBean r9) {
        if (r9.getMsgType() != 38) goto L13;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20035545").p("function_id", "msg_receive");
        if (r9.getBindType() != 2) goto L8;
        String r2 = "8";
    L11:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("msg_source", r2).p("act_uid", String.valueOf(r9.getToUserId())));
        return;
    L8:
        if (r9.getBindType() != 0) goto L10;
        r2 = "4";
        goto L11
    L10:
        r2 = "5";
        goto L11
    L13:
        if (r9.getMsgType() != 39) goto L22;
        r0 = com.yy.yylite.commonbase.hiido.a.o().d("20035545").p("function_id", "msg_receive");
        if (r9.getBindType() != 2) goto L18;
        r2 = "7";
        goto L11
    L18:
        if (r9.getBindType() != 0) goto L20;
        r2 = "2";
        goto L11
    L20:
        r2 = "3";
        goto L11
    }

    private void aP(List<com.yy.im.model.a> r12) {
        if (r12 != null) goto L4;
        return;
    L4:
        ArrayList r0 = new ArrayList(r12.size());
        ArrayList r1 = new ArrayList(r12.size());
        Iterator<com.yy.im.model.a> r13 = r12.iterator();
    L6:
        if (r13.hasNext() == false) goto L40;
        com.yy.im.model.a r2 = r13.next();
        if (r2 == null) goto L6;
        ImMessageDBBean r3 = r2.a;
        if (r3 != null) goto L13;
    L22:
        ImMessageDBBean r4 = r2.a;
        if (r4 == null) goto L35;
        if (r4.getMsgType() != 1) goto L35;
        Uri r5 = Uri.parse(r2.a.getJumpUrl());     // Catch: Exception -> L33
        if (r5 == null) goto L6;
        String r9 = r5.getQueryParameter("type");     // Catch: Exception -> L33
        String r6 = r5.getQueryParameter("gameid");     // Catch: Exception -> L33
        if ("Single".equalsIgnoreCase(r9) == false) goto L35;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025737").p("function_id", "msg_show").p("page_id", "middle_page").p("gid", r6));     // Catch: Exception -> L33
    L33:
        e = move-exception;
        com.yy.base.logger.m.c("OfficialMessageControll", "reportStreakWinData", e, new Object[0]);
    L35:
        ImMessageDBBean r7 = r2.a;
        if (r7 == null) goto L6;
        if (r7.getUid() != 10) goto L6;
        r0.add(String.valueOf(r2.a.getMsgId()));
        r1.add(r2.a.getJumpUrl());
        goto L6
    L13:
        if (r3.getMsgType() != 15) goto L22;
        if (com.yy.base.utils.r.e(r2.a.getReserve1()) == true) goto L22;
        StreakWinData r8 = (StreakWinData) com.yy.base.utils.json.a.j(r2.a.getReserve1(), StreakWinData.class);     // Catch: Exception -> L20
        if (r8 == null) goto L35;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024413").p("function_id", "msg_show").p("win_times", String.valueOf(r8.getCount())));     // Catch: Exception -> L20
    L20:
        e = move-exception;
        com.yy.base.logger.m.c("OfficialMessageControll", "reportStreakWinData", e, new Object[0]);
        goto L35
    }

    private void bP() {
        OfficialMessageWindow r0 = this.g;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        ((d0) getServiceManager().U(d0.class)).ov();
        this.j = new OfficialModule(this, new com.yy.im.chatim.o(this, this.i));
        OfficialMessageWindow r1 = new OfficialMessageWindow(this.f, this, this, this, wO(), this.j.b(), this.i);
        this.g = r1;
        this.mWindowMgr.r(r1, true);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "show_offical_im").p("push_position", "1"));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035545").p("function_id", "show"));
        com.yy.framework.core.z.i().l(com.yy.framework.core.z.i().o(com.yy.appbase.notify.a.P0, Long.valueOf(wO())));
    }

    @Override // com.yy.im.module.room.e
    public void AO(ImMessageDBBean r2) {
        OfficialMessageWindow r0 = this.g;
        if (r0 == null) goto L6;
        r0.getPager().bd(r2);
        return;
    }

    @Override // com.yy.im.module.room.callback.c
    public void Aj(Long r1) {
        com.yy.im.module.room.utils.c.f(r1);
    }

    @Override // com.yy.im.module.room.callback.c
    public void Fq(String r1, String r2) {
        com.yy.im.module.room.utils.c.h(r1, r2);
    }

    @Override // com.yy.im.module.room.callback.c
    public void Gq() {
        Object r0 = sendMessageSync(com.yy.framework.core.d.MSG_GET_FACEBOOK_BIND_STATU);
        if ((r0 instanceof Boolean) == true) goto L5;
    L8:
        this.k = 0;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).W(this.l);
        return;
    L5:
        if (((Boolean) r0).booleanValue() == false) goto L8;
        ToastUtils.l(this.f, R.string.tips_im_bind_permission_done);
    }

    @Override // com.yy.im.module.room.e, com.yy.im.module.room.callback.d
    public void IF(String r1, long r2, String r4, String r5) {
        super.IF(r1, r2, r4, r5);
    }

    @Override // com.yy.im.module.room.callback.c
    public void Io(View r9, com.yy.im.model.a r10) {
        String[] r3 = {x0.k(R.string.im_copy_message), x0.k(R.string.im_delete_message)};
        PopupWindow r11 = this.mDialogLinkManager.z(r9, r3, new int[]{-16055035, -16055035}, false, new a(this, r10));
        this.h = r11;
        OfficialMessageWindow r12 = this.g;
        if (r12 == null) goto L7;
        if (r11 == null) goto L8;
        int r13 = r12.getTouchDownY();
        this.h.showAtLocation(this.g, 0, this.g.getTouchDownX() - w0.d(150.0f), r13 - w0.d(140.0f));
        return;
    L8:
        return;
    }

    @Override // com.yy.im.module.room.callback.c
    public void L9(View r3) {
        OfficialMessageWindow r4 = this.g;
        if (r4 == null) goto L6;
        this.mWindowMgr.p(true, r4);
        this.g = null;
        return;
    }

    @Override // com.yy.im.module.room.callback.c
    public void OL(String r3, i r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).Pk(ImMessageDBBean.class);
        if (r0 != null) goto L7;
        return;
    L7:
        r0.F(new b(this, r4, r3, r0));
    }

    @Override // com.yy.im.module.room.callback.c
    public void Sr() {
        if (com.yy.appbase.permission.helper.e.r((FragmentActivity) this.f) == false) goto L5;
        ToastUtils.l(this.f, R.string.tips_im_bind_permission_done);
        return;
    L5:
        com.yy.appbase.permission.helper.e.E((FragmentActivity) this.f, new d(this));
    }

    @Override // com.yy.im.module.room.callback.d
    public void Tb(GifSet r16) {
        if (r16 == null) goto L8;
        Gif r0 = r16.getNanoGif();
        Gif r1 = r16.getTinyGif();
        if (r0 == null) goto L9;
        if (r1 == null) goto L10;
        FO("", r0.getUrl(), "", wO(), "", "", r0.getWidth(), r0.getHeight(), r16.getType(), r1.getUrl(), 0);
        return;
    L10:
        return;
    L9:
        return;
    }

    @Override // com.yy.im.module.room.callback.c
    public List<com.yy.hiyo.im.base.data.c> Th() {
        OfficialMessageWindow r0 = this.g;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.getPager() != null) goto L7;
        return null;
    L7:
        return this.g.getPager().getMsgData();
    }

    @Override // com.yy.im.module.room.j
    public void UI(final List<Long> r2, final com.yy.appbase.service.callback.t r3) {
        com.yy.base.taskexecutor.u.q(new n(this, r2, r3));
    }

    @Override // com.yy.im.module.room.e, com.yy.im.module.room.callback.d
    public void Vu() {
        super.Vu();
    }

    @Override // com.yy.im.module.room.callback.c
    public void bz(View r1, com.yy.im.model.a r2) {
        com.yy.im.module.room.utils.c.c(r1, r2);
    }

    @Override // com.yy.im.module.room.callback.c
    public void c5(String r1) {
        com.yy.im.module.room.utils.c.j(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        if (r4.what != com.yy.appbase.a.m) goto L15;
        Bundle r5 = r4.getData();
        long r0 = r5.getLong("target_uid");
        if (com.yy.hiyo.im.u.c(r0) == false) goto L11;
        IO(r0);
        if (r5.containsKey("xiaolang_from_push") == false) goto L9;
        this.i = r5.getBoolean("xiaolang_from_push");
    L9:
        bP();
        return;
    L11:
        if (com.yy.base.utils.g.e() == false) goto L13;
        ToastUtils.n(com.yy.base.g.b, "非法官方号UID");
    L13:
        com.yy.base.logger.m.d("OfficialMessageControll", "非法官方号UID: %d", new Object[]{Long.valueOf(r0)});
        return;
    }

    @Override // com.yy.im.module.room.callback.c
    public void kv() {
        com.yy.im.module.room.utils.c.g();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r6) {
        super.notify(r6);
        int r0 = r6.a;
        if (r0 != com.yy.im.msg.b.F) goto L8;
        com.yy.base.logger.m.l("OfficialMessageControll", "收到官方号消息:", new Object[0]);
        OfficialMessageWindow r7 = this.g;
        if (r7 == null) goto L28;
        r7.getPager().Vc();
        return;
    L28:
        return;
    L8:
        if (r0 != com.yy.hiyo.im.q.f) goto L19;
        ImMessageDBBean r8 = (ImMessageDBBean) r6.b;
        if (r8 != null) goto L12;
        return;
    L12:
        if (this.g != null) goto L14;
        return;
    L14:
        if (r8.getSessionId() != null) goto L16;
        return;
    L16:
        if (r8.getSessionId().equals(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), wO())) == false) goto L33;
        this.g.getPager().ad(r8);
        return;
    L33:
        return;
    L19:
        if (r0 != com.yy.hiyo.im.q.r) goto L35;
        ImMessageDBBean r9 = (ImMessageDBBean) r6.b;
        if (r9 != null) goto L23;
        return;
    L23:
        if (this.g != null) goto L25;
        return;
    L25:
        if (r9.getToUserId() != wO()) goto L38;
        this.g.getPager().bd(r9);
        return;
    L38:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r1) {
        super.onWindowAttach(r1);
        OfficialModule r2 = this.j;
        if (r2 == null) goto L6;
        r2.d();
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        OfficialMessageWindow r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        PopupWindow r1 = this.h;
        if (r1 != null) goto L10;
        return false;
    L10:
        if (r1.isShowing() == false) goto L15;
        this.h.dismiss();
        return true;
    L15:
        return false;
    L5:
        if (r0.getPager().Uc() == false) goto L7;
        return true;
    }

    @Override // com.yy.im.module.room.e, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        OfficialModule r3 = this.j;
        if (r3 == null) goto L5;
        r3.e();
        this.j = null;
    L5:
        PopupWindow r4 = this.h;
        if (r4 == null) goto L9;
        r4.dismiss();
        this.h = null;
    L9:
        if (this.g == null) goto L12;
        this.g = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r4) {
        super.onWindowHidden(r4);
        OfficialModule r5 = this.j;
        if (r5 == null) goto L5;
        r5.f();
    L5:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.h, Long.valueOf(wO())));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r5) {
        super.onWindowShown(r5);
        OfficialModule r6 = this.j;
        if (r6 == null) goto L5;
        r6.g();
    L5:
        com.yy.base.logger.m.l("OfficialMessageControll", "onWindowShown", new Object[0]);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.g, Long.valueOf(wO())));
        if (getServiceManager() != null) goto L8;
    L10:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "official_show").p("target_uid", wO() + ""));
        return;
    L8:
        if (getServiceManager().U(com.yy.hiyo.im.r.class) == null) goto L10;
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).kj().b(PullType.Default.getValue());
        goto L10
    }

    @Override // com.yy.im.module.room.callback.c
    public void t9() {
        Object r0 = sendMessageSync(com.yy.framework.core.d.MSG_ZALO_BIND_ACCOUNT_STATU);
        if ((r0 instanceof Boolean) == true) goto L5;
    L8:
        this.k = 1;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).i(null);
        return;
    L5:
        if (((Boolean) r0).booleanValue() == false) goto L8;
        ToastUtils.l(this.f, R.string.tips_im_bind_permission_done);
    }

    @Override // com.yy.im.module.room.callback.c
    public void vk(@Nullable String r1) {
        com.yy.im.module.room.utils.c.d(r1);
    }

    @Override // com.yy.im.module.room.e
    public void zO(com.yy.im.model.a r2) {
        OfficialMessageWindow r0 = this.g;
        if (r0 == null) goto L6;
        r0.getPager().Yc(r2);
        return;
    }
}
