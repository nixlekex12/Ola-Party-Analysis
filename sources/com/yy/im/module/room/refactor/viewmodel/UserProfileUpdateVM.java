package com.yy.im.module.room.refactor.viewmodel;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import biz.EUserType;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.hiyo.im.base.data.ListDataState;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import common.Page;
import java.util.Collections;
import java.util.List;
import kotlin.Pair;
import net.ihago.bbs.srv.mgr.GetUserPostInfoRes;
import net.ihago.room.srv.follow.GetRelationReq;
import net.ihago.room.srv.follow.GetRelationRes;
import net.ihago.room.srv.follow.Relation;

/* JADX INFO: loaded from: classes9.dex */
public class UserProfileUpdateVM extends IMViewModel implements com.yy.framework.core.t {
    private static final long f = 0;
    private static final long g = 0;

    class a extends com.yy.hiyo.proto.callback.k<GetRelationRes> {
        final /* synthetic */ boolean g;
        final /* synthetic */ UserProfileUpdateVM h;

        a(UserProfileUpdateVM r1, boolean r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((GetRelationRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.d("UserProfileUpdateVM", "requestRelation error: " + r3 + ", code: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((GetRelationRes) r1);
        }

        public void x(GetRelationRes r4) {
            super.v(r4);
            if (r4 != null) goto L5;
            return;
        L5:
            if (com.yy.base.utils.r.f(r4.relations) == true) goto L13;
            Relation r5 = r4.relations.get(0);
            com.yy.base.logger.m.l("UserProfileUpdateVM", "requestRelation relation: " + r5, new Object[0]);
            if (r5.relation.intValue() == 3) goto L12;
            UserProfileUpdateVM.cf(this.h, this.g);
            return;
        L12:
            return;
        }
    }

    class b implements com.yy.appbase.callback.b<GetUserPostInfoRes> {
        final /* synthetic */ boolean a;
        final /* synthetic */ UserProfileUpdateVM b;

        b(UserProfileUpdateVM r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetUserPostInfoRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            com.yy.base.logger.m.d("UserProfileUpdateVM", "requestUserInfo error: " + r3 + ", code: " + r2, new Object[0]);
        }

        public void a(GetUserPostInfoRes r4, Object... r5) {
            long r6 = r4.page.total.longValue();
            com.yy.base.logger.m.l("UserProfileUpdateVM", "requestUserInfo total: " + r6, new Object[0]);
            UserProfileUpdateVM r7 = this.b;
            if (r6 > 0) goto L5;
            UserProfileUpdateVM.df(r7, 2, this.a);
            return;
        L5:
            UserProfileUpdateVM.ef(r7, this.a);
        }
    }

    static {
        if (com.yy.base.utils.g.e() == false) goto L5;
        long r0 = 15000;
    L6:
        f = r0;
        if (com.yy.base.utils.g.e() == false) goto L9;
        long r1 = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
    L10:
        g = r1;
        return;
    L9:
        r1 = 604800000;
        goto L10
    L5:
        r0 = 259200000;
        goto L6
    }

    public UserProfileUpdateVM() {
    }

    public static /* synthetic */ void bf(UserProfileUpdateVM r0, com.yy.hiyo.im.base.data.e r1) {
        r0.ff(r1);
    }

    static /* synthetic */ void cf(UserProfileUpdateVM r0, boolean r1) {
        r0.jf(r1);
    }

    static /* synthetic */ void df(UserProfileUpdateVM r0, int r1, boolean r2) {
        r0.kf(r1, r2);
    }

    static /* synthetic */ void ef(UserProfileUpdateVM r0, boolean r1) {
        r0.hf(r1);
    }

    private /* synthetic */ void ff(com.yy.hiyo.im.base.data.e r2) {
        getMvpContext().A().Df(r2);
    }

    private void hf(boolean r1) {
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private void m823if(boolean r4) {
        GetRelationReq r0 = new GetRelationReq.Builder().uids(Collections.singletonList(Long.valueOf(Ye()))).build();
        com.yy.hiyo.proto.r.o().M(r0, new a(this, r4));
    }

    private void jf(boolean r10) {
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        com.yy.base.logger.m.l("UserProfileUpdateVM", "requestUserInfo avatar: " + r0.avatar, new Object[0]);
        if (r0.userType != EUserType.USER_AI_CHAT.getValue()) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r0.avatar) == false) goto L8;
    L12:
        kf(1, r10);
        return;
    L8:
        if (r0.avatar.contains("guest") == true) goto L12;
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).HB(com.yy.appbase.account.b.n(), null, new Page.Builder().offset(0L).limit(1L).snap(0L).build(), new b(this, r10));
    }

    private void kf(int r7, boolean r8) {
        if (r8 == false) goto L4;
        d1.x("avatar_edit_close_count_" + com.yy.appbase.account.b.n(), 0);
    L4:
        long r0 = System.currentTimeMillis();
        ImMessageDBBean r9 = new ImMessageDBBean();
        r9.setMsgType(77);
        r9.setSessionId(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), Ye()));
        r9.setUid(Ye());
        r9.setToUserId(com.yy.appbase.account.b.n());
        r9.setTag(String.valueOf(r7));
        r9.setSource(getMvpContext().q.n());
        r9.setStatus(0);
        r9.setSendByMe(false);
        r9.setClientSendTime(r0);
        r9.setSendTime(r0);
        com.yy.im.model.a r1 = new com.yy.im.model.a(r9);
        getMvpContext().A().qf(r9);
        final com.yy.hiyo.im.base.data.e r10 = new com.yy.hiyo.im.base.data.e(Collections.singletonList(r1), ListDataState.ADD);
        com.yy.base.taskexecutor.u.W(new t0(this, r10));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "profile_complete_show").p("profile_complete_type", String.valueOf(r7)));
    }

    public void gf(@NonNull IMContext r2) {
        super.onInit(r2);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.Q0, this);
    }

    @Override // com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r14) {
        Pair r15 = (Pair) r14.b;
        List r0 = (List) r15.getSecond();
        ListDataState r16 = (ListDataState) r15.getFirst();
        StringBuilder r1 = new StringBuilder();
        r1.append("notify state: ");
        r1.append(r16);
        r1.append(", list: ");
        if (com.yy.base.utils.r.f(r0) == false) goto L5;
        int r2 = 0;
    L6:
        r1.append(r2);
        com.yy.base.logger.m.l("UserProfileUpdateVM", r1.toString(), new Object[0]);
        if (com.yy.base.utils.r.f(r0) == false) goto L9;
        return;
    L9:
        if (r16 != ListDataState.ADD) goto L11;
    L13:
        boolean r3 = true;
        int r17 = r0.size() - 1;
        boolean r4 = false;
        boolean r5 = false;
    L14:
        if (r17 < 0) goto L29;
        ImMessageDBBean r6 = ((com.yy.hiyo.im.base.data.c) r0.get(r17)).a();
        if (r6 != null) goto L18;
        com.yy.base.logger.m.d("UserProfileUpdateVM", "notify imMessageDBBean null", new Object[0]);
    L28:
        r17 = r17 - 1;
        goto L14
    L18:
        int r7 = r6.getMsgType();
        com.yy.base.logger.m.l("UserProfileUpdateVM", "notify msgType: " + r7, new Object[0]);
        if (r7 == 77) goto L20;
        if (r7 != 0) goto L28;
        boolean r8 = r6.isSendByMe();
        com.yy.base.logger.m.l("UserProfileUpdateVM", "notify sendByMe: " + r8, new Object[0]);
        if (r8 == false) goto L20;
        if (r4 == true) goto L20;
        r4 = true;
        r5 = true;
    L20:
        r5 = false;
    L29:
        com.yy.base.logger.m.l("UserProfileUpdateVM", "notify canShow: " + r5, new Object[0]);
        if (r5 == false) goto L50;
        long r9 = d1.n("avatar_edit_click_" + com.yy.appbase.account.b.n(), 0);
        com.yy.base.logger.m.l("UserProfileUpdateVM", "notify editTime: " + r9, new Object[0]);
        if ((System.currentTimeMillis() - r9) >= f) goto L34;
        return;
    L34:
        long r10 = d1.n("avatar_edit_close_count_" + com.yy.appbase.account.b.n(), 0);
        long r11 = d1.n("avatar_edit_close_time_" + com.yy.appbase.account.b.n(), 0);
        long r12 = System.currentTimeMillis();
        com.yy.base.logger.m.l("UserProfileUpdateVM", "notify closeCount: " + r10 + ", closeTime: " + r11 + ", current: " + r12, new Object[0]);
        if (r10 >= 3) goto L37;
        r3 = false;
    L40:
        com.yy.base.logger.m.l("UserProfileUpdateVM", "notify resetCloseCount: " + r3, new Object[0]);
        m823if(r3);
        return;
    L37:
        if ((r12 - r11) >= g) goto L40;
        return;
    L50:
        return;
    L11:
        if (r16 == ListDataState.INSERT) goto L13;
        return;
    L5:
        r2 = r0.size();
        goto L6
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(@NonNull com.yy.hiyo.mvp.base.h r1) {
        gf((IMContext) r1);
    }
}
