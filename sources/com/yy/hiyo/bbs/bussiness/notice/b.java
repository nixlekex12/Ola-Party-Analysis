package com.yy.hiyo.bbs.bussiness.notice;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.service.o;
import com.yy.base.utils.t1;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import net.ihago.bbs.srv.entity.SourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b extends k implements h {

    @NotNull
    private final String a;

    @Nullable
    private BbsNoticeListWindow b;

    @NotNull
    private List<BbsNoticeDBBean> c;

    @Nullable
    private String d;

    public b(@Nullable m r1) {
        super(r1);
        this.a = "BbsAtAllNoticeListController";
        this.c = new ArrayList();
        this.d = "";
    }

    private final void Bi(String r4) {
        ((h0) getServiceManager().U(h0.class)).sw(t1.a(r4, "uid", String.valueOf(com.yy.appbase.account.b.n())), "");
    }

    private final void tO(BbsNoticeDBBean r3) {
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

    @Override // com.yy.hiyo.bbs.bussiness.notice.listener.b
    public void R1(@NotNull BbsNoticeDBBean r11) {
        Intrinsics.checkNotNullParameter(r11, "bbsNoticeDBBean");
        int r1 = 1;
        if (r11.R() == true) goto L5;
        r11.y0(true);
        tO(r11);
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
        this.mWindowMgr.p(true, this.b);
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
        com.yy.base.logger.m.l(this.a, "click to channel post: " + r11.h(), new Object[0]);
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
        List r3 = null;
        if (r2 == false) goto L19;
        Object r13 = r12.obj;
        if ((r13 instanceof List) == true) goto L13;
        return;
    L13:
        if (e0.n(r13) == false) goto L15;
        r3 = (List) r13;
    L15:
        if (r3 == null) goto L27;
        BbsNoticeListWindow r14 = new BbsNoticeListWindow(this.mContext, this, null, 2, 4, null);
        this.b = r14;
        this.mWindowMgr.r(r14, true);
        ArrayList r15 = new ArrayList();
        r15.addAll(r3);
        BbsNoticeListWindow r0 = this.b;
        if (r0 == null) goto L28;
        r0.setData(r15);
        return;
    L28:
        return;
    L27:
        return;
    L19:
        if (r12 != null) goto L21;
    L23:
        if (r1 == false) goto L30;
        this.mWindowMgr.p(true, this.b);
        this.b = null;
        return;
    L30:
        return;
    L21:
        if (r12.what != com.yy.framework.core.d.CLOSE_WINDOW_BBS_AT_ALL_NOTICE_LIST) goto L23;
        r1 = true;
        goto L23
    L5:
        if (r12.what != com.yy.framework.core.d.OPEN_WINDOW_BBS_AT_ALL_NOTICE_LIST) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.notice.h
    public void onBack() {
        sendMessage(com.yy.framework.core.d.CLOSE_WINDOW_BBS_AT_ALL_NOTICE_LIST);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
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
    public void z0(@NotNull BbsNoticeDBBean r2) {
        Intrinsics.checkNotNullParameter(r2, "bbsNoticeDBBean");
    }
}
