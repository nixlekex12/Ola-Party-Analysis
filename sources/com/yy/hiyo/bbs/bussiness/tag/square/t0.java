package com.yy.hiyo.bbs.bussiness.tag.square;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.jb;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.bbs.bussiness.tag.square.v3.SquareTabViewV3;
import com.yy.hiyo.bbs.bussiness.tag.square.v3.SquareTopicTypeView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.TopicMarkType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class t0 extends com.yy.framework.core.k {

    public static final class a implements com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.e.a {
        final /* synthetic */ DefaultWindow a;
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.e b;
        final /* synthetic */ Message c;
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.w d;

        a(DefaultWindow r1, com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.e r2, Message r3, com.yy.hiyo.bbs.bussiness.tag.bean.w r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.e.a
        public void c() {
            DefaultWindow r0 = this.a;
            if (r0 == null) goto L8;
            com.yy.framework.core.ui.e0 r1 = r0.getPanelLayer();
            if (r1 == null) goto L9;
            r1.jc(this.b, true);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.e.a
        public void g() {
            com.yy.hiyo.bbs.base.g.a.b(false);
            com.yy.hiyo.bbs.b1.a.t0();
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.e.a
        public void h() {
            com.yy.hiyo.bbs.base.g.a.b(true);
            com.yy.hiyo.bbs.b1.a.u0();
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.e.a
        public void i() {
            com.yy.framework.core.v r0 = com.yy.framework.core.v.r();
            Message r1 = Message.obtain();
            Message r2 = this.c;
            com.yy.hiyo.bbs.bussiness.tag.bean.w r3 = this.d;
            r1.what = com.yy.appbase.a.v;
            r1.arg1 = r2.arg1;
            r1.obj = kotlin.collections.j0.k(new Pair[]{kotlin.o.a(RemoteMessageConst.Notification.TAG, r3.a()), kotlin.o.a("enableChangeTag", Boolean.FALSE)});
            r0.v(r1);
            DefaultWindow r4 = this.a;
            if (r4 == null) goto L7;
            com.yy.framework.core.ui.e0 r5 = r4.getPanelLayer();
            if (r5 == null) goto L7;
            r5.jc(this.b, true);
        L7:
            com.yy.hiyo.bbs.base.a.v(com.yy.hiyo.bbs.base.a.a, "11", null, 2, null);
        }
    }

    public t0(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final com.yy.hiyo.bbs.base.n tO(com.yy.hiyo.bbs.base.bean.x r3) {
        return new NewSquareTabView(r3.b(), new s0());
    }

    private final com.yy.hiyo.bbs.base.m uO() {
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        return new SquarePage(r1);
    }

    private final com.yy.hiyo.bbs.base.n vO(com.yy.hiyo.bbs.base.bean.x r5) {
        if (r5.a() != com.yy.hiyo.bbs.base.bean.u0.a.a()) goto L7;
        n1 r0 = new n1(TopicMarkType.TOPIC_MARK_TYPE_HOT, false);
        return new SquareTabViewV3(r5.b(), new SquareTopicTypeView(r5.b(), r0), r0, new s0());
    L7:
        return new com.yy.hiyo.bbs.bussiness.tag.square.v2.h(r5.b());
    }

    private final void wO(Message r6) {
        AbstractWindow r0 = this.mWindowMgr.f();
        com.yy.hiyo.bbs.bussiness.tag.bean.w r2 = null;
        if ((r0 instanceof DefaultWindow) == false) goto L5;
        DefaultWindow r1 = (DefaultWindow) r0;
    L6:
        Object r3 = r6.obj;
        if ((r3 instanceof com.yy.hiyo.bbs.bussiness.tag.bean.w) == false) goto L9;
        r2 = (com.yy.hiyo.bbs.bussiness.tag.bean.w) r3;
    L9:
        if (r2 == null) goto L16;
        com.yy.framework.core.v.r().a(com.yy.appbase.a.C0726a.f);
        Context r4 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.e r5 = new com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.e(r4);
        r5.setStatusListener(new a(r1, r5, r6, r2));
        if (r1 == null) goto L17;
        com.yy.framework.core.ui.e0 r7 = r1.getPanelLayer();
        if (r7 == null) goto L18;
        r7.xc(r5, true);
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        if (r3 == null) goto L4;
        Integer r0 = Integer.valueOf(r3.what);
    L5:
        int r1 = com.yy.appbase.a.s.p;
        if (r0 != null) goto L9;
    L11:
        super.handleMessage(r3);
        return;
    L9:
        if (r0.intValue() != r1) goto L11;
        wO(r3);
        return;
    L4:
        r0 = null;
        goto L5
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@Nullable Message r8) {
        jb r0 = null;
        if (r8 == null) goto L45;
        int r1 = r8.what;
        if (r1 != com.yy.appbase.a.s.c) goto L8;
        return uO();
    L8:
        if (r1 != com.yy.appbase.a.s.d) goto L45;
        Object r2 = r8.obj;
        r8.obj = null;
        if ((r2 instanceof com.yy.hiyo.bbs.base.bean.x) == false) goto L47;
        com.yy.hiyo.bbs.base.bean.x r3 = (com.yy.hiyo.bbs.base.bean.x) r2;
        if (r3.a() != com.yy.hiyo.bbs.base.bean.u0.a.a()) goto L49;
        com.yy.appbase.unifyconfig.config.a r9 = UnifyConfig.INSTANCE.getConfigData(BssCode.SHOW_SQUARE_NEARBY_CONFIG);
        if ((r9 instanceof jb) == false) goto L16;
        r0 = (jb) r9;
    L16:
        boolean r10 = true;
        if (r0 != null) goto L19;
    L21:
        boolean r4 = false;
    L22:
        UserInfoKS r5 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r5, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        int r6 = com.yy.base.utils.m.e(r5.birthday);
        if (Intrinsics.c("US", r5.country) == false) goto L25;
    L30:
        boolean r7 = true;
    L31:
        if (r7 == true) goto L33;
    L34:
        if (r7 == false) goto L36;
    L38:
        r10 = false;
    L39:
        com.yy.base.logger.m.l("SquareController", "showNearBy: " + r4 + ", isAgeLegal: " + r10, new Object[0]);
        if (r4 == false) goto L49;
        if (r10 == false) goto L49;
        return tO(r3);
    L36:
        if (r6 < 16) goto L38;
    L33:
        if (r6 >= 18) goto L39;
    L25:
        if (Intrinsics.c("BR", r5.country) == true) goto L30;
        if (Intrinsics.c("ES", r5.country) == true) goto L30;
        r7 = false;
        goto L31
    L19:
        if (r0.a() != true) goto L21;
        r4 = true;
    L49:
        return vO(r3);
    L47:
        return null;
    L45:
        return super.handleMessageSync(r8);
    }
}
