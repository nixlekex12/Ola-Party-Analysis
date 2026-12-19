package com.yy.hiyo.bbs.bussiness.notice;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.push.tips.PushPermissionTipManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.service.o;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.base.bean.t;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import net.ihago.bbs.srv.entity.SourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f extends k implements h {

    @Nullable
    private BbsNoticeListWindow a;

    @NotNull
    private List<com.yy.appbase.data.d> b;
    private boolean c;
    private boolean d;

    @Nullable
    private String f;

    public static final class a implements j.l<BbsNoticeDBBean> {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(@Nullable ArrayList<BbsNoticeDBBean> r3) {
            if (r3 == null) goto L5;
            f r0 = this.a;
            f.vO(r0, r3, f.uO(r0));
            return;
        }
    }

    public f(@Nullable m r1) {
        super(r1);
        this.b = new ArrayList();
        this.f = "";
    }

    private final int AO(ArrayList<BbsNoticeDBBean> r18, List<com.yy.appbase.data.d> r19) {
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        Iterator r5 = r.D0(r18).iterator();
        int r7 = 0;
    L4:
        if (r5.hasNext() == false) goto L24;
        BbsNoticeDBBean r8 = (BbsNoticeDBBean) r5.next();
        if (com.yy.base.utils.r.e(r8.q()) == true) goto L15;
        String r11 = r8.q();
        Intrinsics.checkNotNullExpressionValue(r11, "bbsNoticeDBBean.likeUserUidStr");
        List r10 = kotlin.text.h.J0(r11, new String[]{","}, false, 0, 6, null);
        ArrayList<Long> r12 = new ArrayList();
        Iterator r13 = r10.iterator();
    L9:
        if (r13.hasNext() == false) goto L13;
        String r14 = (String) r13.next();
        if (com.yy.base.utils.r.e(r14) == true) goto L9;
        r12.add(Long.valueOf(Long.parseLong(r14)));
        goto L9
    L13:
        r8.j0(r12);
    L15:
        if (r8.R() == true) goto L17;
        r7 = r7 + 1;
        if (r8.d() == 2) goto L22;
        r1.add(r8);
        goto L4
    L22:
        r4.add(r8);
        goto L4
    L17:
        if (r8.d() == 2) goto L18;
        r2.add(r8);
        goto L4
    L18:
        r3.add(r8);
        goto L4
    L24:
        int r6 = r4.size();
        r4.addAll(r3);
        if (r4.isEmpty() == true) goto L40;
        if (r6 != 0) goto L28;
        ArrayList r9 = r2;
    L29:
        int r15 = r9.size();
        int r16 = 0;
    L30:
        if (r16 >= r15) goto L35;
        if (((com.yy.appbase.data.d) r9.get(r16)).getTime() <= ((BbsNoticeDBBean) r4.get(0)).H()) goto L37;
        r16 = r16 + 1;
    L37:
        if (r4.size() <= 1) goto L39;
        r9.add(r16, new com.yy.hiyo.bbs.bussiness.notice.a(r4, r6));
        goto L40
    L39:
        r9.add(r16, r4.get(0));
        goto L40
    L35:
        r16 = 0;
        goto L37
    L28:
        r9 = r1;
    L40:
        r19.clear();
        r19.addAll(r1);
        r19.addAll(r2);
        BbsNoticeListWindow r17 = this.a;
        if (r17 == null) goto L43;
        r17.setData(r19);
    L43:
        z.i().l(y.b(com.yy.appbase.notify.a.m0, r1));
        if (r7 <= 0) goto L46;
        PushPermissionTipManager.h(PushPermissionTipManager.Source.BBS, null, 2, null);
    L46:
        return r7;
    }

    private final void BO(BbsNoticeDBBean r3) {
        o r0 = (o) getServiceManager().U(o.class);
        if (r0 == null) goto L8;
        j r1 = r0.Pk(BbsNoticeDBBean.class);
        if (r1 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r1, "myBox");
        r1.U(r3, false);
        return;
    L9:
        return;
    }

    private final void Bi(String r4) {
        ((h0) getServiceManager().U(h0.class)).sw(t1.a(r4, "uid", String.valueOf(com.yy.appbase.account.b.n())), "");
    }

    private final void checkBackToSquare() {
        z.i().l(y.a(com.yy.appbase.notify.a.s0));
        if (this.d == false) goto L9;
        if (TextUtils.isEmpty(this.f) == false) goto L7;
        return;
    L7:
        com.yy.base.logger.m.l("BbsNoticeList", "click push to channel post", new Object[0]);
        ChannelDetailInfo r0 = new ChannelDetailInfo();
        r0.baseInfo.gid = this.f;
        v.r().d(com.yy.appbase.a.C0726a.c, -1000, 0, r0);
        return;
    L9:
        if (this.c == false) goto L27;
        AbstractWindow r1 = this.mWindowMgr.h(this.a);
        if (r1 != null) goto L13;
        String r2 = "";
    L14:
        com.yy.base.logger.m.l("BbsNoticeListController", "checkBackToSquare mNeedBackToSquare: %b, behindName: %s", new Object[]{Boolean.valueOf(this.c), r2});
        if (com.yy.appbase.constant.b.c(r2) == false) goto L17;
    L24:
        com.yy.hiyo.newhome.v5.d.a.d((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
        return;
    L17:
        if (Intrinsics.c("ChannelListWindow", r2) == true) goto L24;
        if (Intrinsics.c("ChannelListWindow", r2) == false) goto L22;
    L23:
        v.r().b(com.yy.appbase.a.g.j, 4);
        return;
    L22:
        if (Intrinsics.c("MixRecommendWindow", r2) == true) goto L23;
        return;
    L13:
        r2 = r1.getName();
        goto L14
    }

    public static /* synthetic */ void tO(BbsNoticeDBBean r0, f r1) {
        xO(r0, r1);
    }

    public static final /* synthetic */ List uO(f r0) {
        return r0.b;
    }

    public static final /* synthetic */ int vO(f r0, ArrayList r1, List r2) {
        return r0.AO(r1, r2);
    }

    private final void wO(final BbsNoticeDBBean r2) {
        u.q(new e(r2, this));
    }

    private static final void xO(BbsNoticeDBBean r14, f r15) {
        Intrinsics.checkNotNullParameter(r14, "$bean");
        Intrinsics.checkNotNullParameter(r15, "this$0");
        long r2 = r14.K();
        String r4 = r14.u();
        Intrinsics.checkNotNullExpressionValue(r4, "bean.nick");
        String r5 = r14.e();
        Intrinsics.checkNotNullExpressionValue(r5, "bean.avatar");
        int r6 = r14.E();
        int r7 = r14.c();
        String r8 = r14.i();
        Intrinsics.checkNotNullExpressionValue(r8, "bean.city");
        t r0 = new t(r2, r4, r5, r6, r7, r8, r14.H(), false, TJ.FLAG_FORCESSE3, null);
        List<t> r16 = r15.zO(r14.D());
        ArrayList r1 = new ArrayList();
        r1.add(r0);
        if (r16 == null) goto L5;
        r1.addAll(r16);
    L5:
        Message r17 = Message.obtain();
        r17.what = com.yy.hiyo.im.m.a;
        r17.obj = r1;
        r15.sendMessage(r17);
    }

    private final void yO() {
        o r0 = (o) getServiceManager().U(o.class);
        if (r0 == null) goto L8;
        j r1 = r0.Pk(BbsNoticeDBBean.class);
        if (r1 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r1, "myBox");
        r1.F(new a(this));
        return;
    L9:
        return;
    }

    private final List<t> zO(String r3) {
        if (p1.E(r3) == false) goto L10;
        return null;
    L10:
        return com.yy.base.utils.json.a.i(r3, t.class);
    L7:
        e = move-exception;
        com.yy.base.logger.m.e("parseFollowNoticeUser", e);
        return null;
    }

    @Override // com.yy.hiyo.bbs.bussiness.notice.listener.b
    public void R1(@NotNull BbsNoticeDBBean r11) {
        Intrinsics.checkNotNullParameter(r11, "bbsNoticeDBBean");
        int r1 = 1;
        if (r11.R() == true) goto L5;
        r11.y0(true);
        BO(r11);
        z.i().l(y.a(com.yy.appbase.notify.a.i0));
    L5:
        String r0 = r11.w();
        if (r0 != null) goto L8;
    L11:
        boolean r2 = true;
    L13:
        if (r2 == false) goto L19;
        if (r11.n() == 2) goto L19;
        Bi(r11.k());
        return;
    L19:
        if (r11.O() == false) goto L23;
        z0(r11);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followed_notice_click"));
        return;
    L23:
        if (r11.n() != 2) goto L36;
        String r3 = r11.o();
        if (r3 != null) goto L27;
    L30:
        boolean r4 = true;
    L31:
        if (r4 == true) goto L48;
        i0 r5 = (i0) getServiceManager().U(i0.class);
        if (r5 == null) goto L48;
        r5.nO(r11.o());
    L48:
        if (r11.P() == false) goto L51;
    L57:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "notice_detail_pg_click").p("send_post_uid", String.valueOf(com.yy.appbase.account.b.n())).p("post_id", r11.w()).p("other_uid", String.valueOf(r11.K())).p("subject_type", String.valueOf(r1)).p("push_source", String.valueOf(r11.C())));
        return;
    L51:
        if (r11.Q() == false) goto L53;
    L56:
        r1 = 2;
        goto L57
    L53:
        if (r11.N() == true) goto L56;
        r1 = 0;
        goto L57
    L27:
        if (kotlin.text.h.C(r3) == true) goto L30;
        r4 = false;
        goto L31
    L36:
        if (r11.n() != 1) goto L39;
        com.yy.hiyo.newhome.v5.d.a.d((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
        v.r().c(com.yy.appbase.a.g.j, 4, -1);
        this.mWindowMgr.p(true, this.a);
        goto L48
    L39:
        if (r11.J() != 0) goto L48;
        if (r11.z() == SourceType.GroupSpace.getValue()) goto L43;
        Message r6 = Message.obtain();
        r6.what = com.yy.appbase.a.C0726a.b;
        Bundle r7 = new Bundle();
        r7.putSerializable("bbs_post_detail_postid", r11.w());
        r7.putSerializable("bbs_post_detail_ppostid", r11.y());
        r7.putInt("bbs_post_detail_from", 1);
        r7.putInt("bbs_post_detail_type", r11.x());
        r7.putInt("bbs_post_detail_ptype", r11.A());
        r7.putBoolean("showSquareEntry", true);
        r6.setData(r7);
        sendMessage(r6);
        goto L48
    L43:
        if (TextUtils.isEmpty(r11.f()) == false) goto L45;
        return;
    L45:
        com.yy.base.logger.m.l("BbsNoticeList", "click to channel post: " + r11.h(), new Object[0]);
        ChannelDetailInfo r8 = new ChannelDetailInfo();
        r8.baseInfo.gid = r11.f();
        v.r().d(com.yy.appbase.a.C0726a.c, -1000, r11.h(), r8);
        goto L48
    L8:
        if (r0.length() == 0) goto L11;
        r2 = false;
        goto L13
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r12) {
        super.handleMessage(r12);
        boolean r1 = false;
        if (r12 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        String r3 = null;
        if (r2 == false) goto L29;
        BbsNoticeListWindow r4 = this.a;
        if (r4 == null) goto L13;
        this.mWindowMgr.p(false, r4);
    L13:
        Object r5 = r12.obj;
        if ((r5 instanceof List) == false) goto L16;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yy.appbase.data.IBbsNoticeListItem>");
        this.b = e0.c(r5);
    L16:
        Bundle r6 = r12.peekData();
        if (r6 == null) goto L19;
        boolean r7 = r6.getBoolean("needBackToSquare", false);
    L20:
        this.c = r7;
        Bundle r8 = r12.peekData();
        if (r8 != null) goto L23;
    L25:
        this.d = r1;
        Bundle r13 = r12.peekData();
        if (r13 == null) goto L28;
        r3 = r13.getString("needBackToChannelid", "");
    L28:
        this.f = r3;
        this.a = new BbsNoticeListWindow(this.mContext, this, null, 0, 12, null);
        yO();
        this.mWindowMgr.r(this.a, true);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "notice_detail_pg_show"));
        return;
    L23:
        if (r8.getInt("needBackToChannelPost", 0) != SourceType.GroupSpace.getValue()) goto L25;
        r1 = true;
        goto L25
    L19:
        r7 = false;
        goto L20
    L29:
        if (r12 != null) goto L31;
    L33:
        if (r1 == false) goto L37;
        this.mWindowMgr.p(true, this.a);
        this.a = null;
        return;
    L37:
        return;
    L31:
        if (r12.what != com.yy.framework.core.d.CLOSE_WINDOW_BBS_NOTICE_LIST) goto L33;
        r1 = true;
        goto L33
    L5:
        if (r12.what != com.yy.framework.core.d.OPEN_WINDOW_BBS_NOTICE_LIST) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        super.notify(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.a != com.yy.appbase.notify.a.u0) goto L9;
        com.yy.base.logger.m.l("BbsNoticeList", "update", new Object[0]);
        yO();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.notice.h
    public void onBack() {
        checkBackToSquare();
        sendMessage(com.yy.framework.core.d.CLOSE_WINDOW_BBS_NOTICE_LIST);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r2) {
        super.onWindowAttach(r2);
        z.i().p(com.yy.appbase.notify.a.u0, this);
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        checkBackToSquare();
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        this.a = null;
        this.c = false;
        this.d = false;
        z.i().t(com.yy.appbase.notify.a.u0, this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.notice.listener.b
    public void x0(@NotNull BbsNoticeDBBean r6) {
        Intrinsics.checkNotNullParameter(r6, "bbsNoticeDBBean");
        if (r6.K() != 0) goto L6;
        return;
    L6:
        if (r6.K() == 10) goto L9;
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r6.K()));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(13);
        sendMessage(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r0);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.notice.listener.b
    public void z0(@NotNull BbsNoticeDBBean r3) {
        Intrinsics.checkNotNullParameter(r3, "bbsNoticeDBBean");
        if (r3.O() == false) goto L5;
        wO(r3);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followed_agg_notice_click"));
        return;
    L5:
        Message r0 = Message.obtain();
        r0.obj = r3;
        r0.what = com.yy.appbase.a.C0726a.d;
        sendMessage(r0);
    }
}
