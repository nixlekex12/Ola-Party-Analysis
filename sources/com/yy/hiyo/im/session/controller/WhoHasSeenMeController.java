package com.yy.hiyo.im.session.controller;

import android.content.Context;
import android.os.Message;
import androidx.lifecycle.LiveData;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.data.AccessRecordDbBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.session.whohasseenme.WhoHasSeenMeListWindow;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.api.accessrecords.AccessInfo;
import net.ihago.base.api.accessrecords.AccessNotify;
import net.ihago.base.api.accessrecords.EAccessNotifyUri;
import net.ihago.base.api.accessrecords.GetUserHomePageAccessRecordsReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class WhoHasSeenMeController extends k {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private Page c;
    private long d;

    @NotNull
    private final j f;

    @Nullable
    private WhoHasSeenMeListWindow g;

    @NotNull
    private List<AccessRecordDbBean> h;

    @NotNull
    private final a i;

    public static final class a implements com.yy.hiyo.proto.callback.f<AccessNotify> {
        final /* synthetic */ WhoHasSeenMeController a;

        a(WhoHasSeenMeController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull AccessNotify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            if (r4.uri != EAccessNotifyUri.kUriAccessUserHomePage) goto L6;
            m.l(WhoHasSeenMeController.zO(this.a), "AccessInfo notify:" + r4, new Object[0]);
            WhoHasSeenMeController.wO(this.a);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.base.api.accessrecords";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((AccessNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public WhoHasSeenMeController(@NotNull com.yy.framework.core.m r5) {
        Intrinsics.checkNotNullParameter(r5, "env");
        super(r5);
        this.a = "WhoHasSeenMeController";
        this.b = "key_last_request_start_time";
        this.c = new Page(0L, 0L, 50L, 0L);
        this.d = d1.n("key_last_request_start_time" + com.yy.appbase.account.b.n(), 1);
        this.f = kotlin.k.b(WhoHasSeenMeController$box$2.INSTANCE);
        this.h = new ArrayList();
        this.i = new a(this);
    }

    public static final /* synthetic */ void AO(WhoHasSeenMeController r0, List r1) {
        r0.MO(r1);
    }

    public static final /* synthetic */ void BO(WhoHasSeenMeController r0, Page r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void CO(WhoHasSeenMeController r0, long r1) {
        r0.NO(r1);
    }

    private final void DO() {
        m.l(this.a, "start getAccessRecords", new Object[0]);
        GetUserHomePageAccessRecordsReq r0 = new GetUserHomePageAccessRecordsReq.Builder().page(this.c).start_time(Long.valueOf(this.d)).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.base.api.accessrecords.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.base.api.accessrecords.a) ((l) r2)).a(r0).a().a(new WhoHasSeenMeController$getAccessRecords$1(this)).a(new WhoHasSeenMeController$getAccessRecords$2(this));
    }

    private final com.yy.appbase.data.j<?> EO() {
        return (com.yy.appbase.data.j) this.f.getValue();
    }

    private final boolean FO() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        m.l(this.a, "hideEntrance config:" + r0, new Object[0]);
        if ((r0 instanceof h5) == false) goto L12;
        h5 r1 = (h5) r0;
        if (r1.a().w().b() == false) goto L9;
        m.l(this.a, "hideEntrance:true, by switch.", new Object[0]);
        return true;
    L9:
        if (r1.a().w().a().contains(Long.valueOf(com.yy.appbase.account.b.n())) == false) goto L12;
        m.l(this.a, "hideEntrance: true, by blacklist.", new Object[0]);
        return true;
    L12:
        return false;
    }

    private final void GO() {
        if (EO() != null) goto L6;
        m.d(this.a, "DBService is not available.", new Object[0]);
        return;
    L6:
        EO().F(new g(this));
    }

    private static final void HO(WhoHasSeenMeController r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L6;
        r1.h.clear();
        r1.h.addAll(r2);
        r.z(r1.h, new h());
        r1.JO();
        return;
    }

    private static final int IO(AccessRecordDbBean r2, AccessRecordDbBean r3) {
        return (int) (r3.b() - r2.b());
    }

    private final void JO() {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.h.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(Long.valueOf(((AccessRecordDbBean) r1.next()).i()));
        goto L4
    L6:
        boolean r2 = true;
        if (r0.size() <= 0) goto L13;
        g0 r3 = (g0) ServiceManagerProxy.c().U(g0.class);
        if (r3 == null) goto L13;
        LiveData<Map<Long, UserOnlineDBBean>> r4 = r3.r5(r0, true);
        if (r4 == null) goto L13;
        final Function1<Map<Long, ? extends UserOnlineDBBean>, Unit> r5 = new WhoHasSeenMeController$putOnlineStatus$2(this);
        r4.k(new i(r5));
    L13:
        z r6 = z.i();
        int r7 = com.yy.hiyo.im.session.constant.b.j;
        List<AccessRecordDbBean> r8 = this.h;
        if (r8 != null) goto L16;
    L19:
        if (r2 == false) goto L21;
        long r9 = System.currentTimeMillis();
    L22:
        r6.l(y.b(r7, Long.valueOf(r9)));
        return;
    L21:
        r9 = ((AccessRecordDbBean) r.h0(this.h)).b() * ((long) 1000);
        goto L22
    L16:
        if (r8.isEmpty() == true) goto L19;
        r2 = false;
        goto L19
    }

    private static final void KO(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private final void LO() {
        DO();
        com.yy.hiyo.proto.r.o().B(this.i);
    }

    private final void MO(List<AccessInfo> r17) {
        if (EO() != null) goto L6;
        m.d(this.a, "DBService is not available.", new Object[0]);
        return;
    L6:
        ArrayList r1 = new ArrayList(r17.size());
        Iterator<T> r2 = r17.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        AccessInfo r3 = (AccessInfo) r2.next();
        Long r4 = r3.user.uid;
        Intrinsics.checkNotNullExpressionValue(r4, "it.user.uid");
        long r5 = r4.longValue();
        int r7 = r3.getPageValue();
        Long r6 = r3.access_time;
        Intrinsics.checkNotNullExpressionValue(r6, "it.access_time");
        long r8 = r6.longValue();
        UserInfo r9 = r3.user;
        String r10 = r9.nick;
        String r11 = r9.avatar;
        String r12 = r9.birthday;
        Long r13 = r9.sex;
        Intrinsics.checkNotNullExpressionValue(r13, "it.user.sex");
        r1.add(new AccessRecordDbBean(r5, r7, r8, r10, r11, r12, r13.longValue(), r3.user.hometown));
        goto L8
    L10:
        EO().V(r.U0(r1), true);
        GO();
    }

    private final void NO(long r4) {
        this.d = r4;
        d1.x(this.b + com.yy.appbase.account.b.n(), r4);
    }

    private final void showWindow() {
        m.l(this.a, "showWindow", new Object[0]);
        if (this.g != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.g = new WhoHasSeenMeListWindow(r1, this, this.h, new AnonymousClass1(this));
    L5:
        this.mWindowMgr.r(this.g, true);
        WhoHasSeenMeListWindow r0 = this.g;
        if (r0 == null) goto L8;
        r0.Fc();
    L8:
        com.yy.hiyo.im.session.base.report.a.a.k(this.h.size());
    }

    public static /* synthetic */ void tO(Function1 r0, Object r1) {
        KO(r0, r1);
    }

    public static /* synthetic */ void uO(WhoHasSeenMeController r0, ArrayList r1) {
        HO(r0, r1);
    }

    public static /* synthetic */ int vO(AccessRecordDbBean r0, AccessRecordDbBean r1) {
        return IO(r0, r1);
    }

    public static final /* synthetic */ void wO(WhoHasSeenMeController r0) {
        r0.DO();
    }

    public static final /* synthetic */ List xO(WhoHasSeenMeController r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f yO(WhoHasSeenMeController r0) {
        return r0.mWindowMgr;
    }

    public static final /* synthetic */ String zO(WhoHasSeenMeController r0) {
        return r0.a;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r3);
        if (FO() == false) goto L7;
        m.l(this.a, "handleMessage return by hideEntrance.", new Object[0]);
        return;
    L7:
        if (r3.what != com.yy.framework.core.d.OPEN_WHO_HAS_SEEN_ME_LIST) goto L10;
        showWindow();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        super.notify(r3);
        if (r3.a == com.yy.framework.core.e.l) goto L5;
        return;
    L5:
        if (FO() == false) goto L8;
        m.l(this.a, "return by hideEntrance.", new Object[0]);
        return;
    L8:
        LO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.g, r2) == false) goto L6;
        this.g = null;
        return;
    }
}
