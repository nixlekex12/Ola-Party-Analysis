package com.yy.hiyo.cactivity;

import android.net.Uri;
import android.os.Message;
import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.BookCancelReq;
import net.ihago.channel.srv.callact.BookCancelRes;
import net.ihago.channel.srv.callact.BookReq;
import net.ihago.channel.srv.callact.BookRes;
import net.ihago.channel.srv.callact.CancelReq;
import net.ihago.channel.srv.callact.CancelRes;
import net.ihago.channel.srv.callact.GetReq;
import net.ihago.channel.srv.callact.GetRes;
import net.ihago.channel.srv.callact.ReceiveAwardReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class OperateService implements com.yy.hiyo.cactivity.base.service.h {

    @NotNull
    private final net.ihago.channel.srv.callact.a a;

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.b b;

    @Keep
    @Nullable
    private t enterReceiveAwardNotify;

    public static final class a implements h0 {
        final /* synthetic */ Function0<Unit> a;

        a(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "discover_activity_hall_calendar_disagree_click", null, 2, null);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            d1.u("key_activity_calendar_setting_open", true);
            this.a.invoke();
            com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "discover_activity_hall_calendar_OK_click", null, 2, null);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.channel.base.t.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public OperateService() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.a = (net.ihago.channel.srv.callact.a) ((l) r1);
        this.b = new com.yy.hiyo.cactivity.base.service.b();
    }

    public static final /* synthetic */ t n(OperateService r0) {
        return r0.enterReceiveAwardNotify;
    }

    public static final /* synthetic */ void o(OperateService r0, String r1, ReceiveAwardReq r2, String r3) {
        r0.s(r1, r2, r3);
    }

    public static final /* synthetic */ void p(ReceiveAwardReq r0, boolean r1) {
        t(r0, r1);
    }

    public static final /* synthetic */ void q(OperateService r0, t r1) {
        r0.enterReceiveAwardNotify = r1;
    }

    private final void r(Function0<Unit> r4) {
        if (d1.g("key_activity_calendar_setting_open", false) == false) goto L6;
        r4.invoke();
        return;
    L6:
        new com.yy.framework.core.ui.dialog.frame.h(((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().getContext()).x(new f0.e().e(x0.k(R.string.ca_calendar_permission_tip)).d(new a(r4)).a());
        com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "discover_activity_hall_calendar_pop_show", null, 2, null);
    }

    private final void s(final String r4, final ReceiveAwardReq r5, final String r6) {
        m.l("OperateService", "receiveAward cid " + r4 + ", from " + r6 + ", " + OperateServiceKt.b(r5), new Object[0]);
        this.a.w(r5).a().a(new OperateService$receiveAward$1(r5, r4, r6)).a(new OperateService$receiveAward$2(r5, r6));
    }

    private static final void t(ReceiveAwardReq r2, boolean r3) {
        JSONObject r0 = new JSONObject();
        r0.put("isSuccess", r3);
        r0.put("act_id", r2.act_id);
        ((com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class)).Ih("", com.yy.appbase.web.h.y, r0.toString());
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void a(@NotNull String r10, @Nullable com.yy.appbase.callback.b<BookCancelRes> r11) {
        Intrinsics.checkNotNullParameter(r10, "activityId");
        BookCancelReq r12 = new BookCancelReq.Builder().act_id(r10).build();
        net.ihago.channel.srv.callact.a r0 = this.a;
        Intrinsics.checkNotNullExpressionValue(r12, HiAnalyticsConstant.Direction.REQUEST);
        OperateServiceKt.a(j0.a.a(r0.d(r12), false, com.yy.hiyo.proto.d.b.a, 0, 5, null).a(), r11);
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void b(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "actId");
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(UriProvider.z(r2, r3));
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void c(@NotNull Uri r9) {
        Intrinsics.checkNotNullParameter(r9, "uri");
        m.l("OperateService", "enterRoomAndReceiveActivityAward, uri: " + r9, new Object[0]);
        String r4 = r9.getQueryParameter("cid") + "";
        String r6 = r9.getQueryParameter("act_id") + "";
        String r7 = r9.getQueryParameter("receive_location") + "";
        switch(r7.hashCode()) {
            case 49: goto L14;
            case 50: goto L10;
            case 51: goto L6;
            default: goto L17;
        };
    L17:
        FirstEntType r10 = FirstEntType.H5;
    L18:
        ServiceManagerProxy.b(new b(new OperateService$enterRoomAndReceiveActivityAward$1(EnterParam.of(r4).a0(new EntryInfo(r10, "13", "")).V(), r4, this, r6, r7)));
        return;
    L6:
        if (r7.equals("3") == false) goto L17;
        r10 = FirstEntType.DISCOVER_TAB;
        goto L18
    L10:
        if (r7.equals("2") == false) goto L17;
        r10 = FirstEntType.IM;
        goto L18
    L14:
        if (r7.equals("1") == false) goto L17;
        r10 = FirstEntType.SUB_WINDOW;
        goto L18
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void d(@NotNull String r3, @Nullable com.yy.appbase.callback.b<CancelRes> r4) {
        Intrinsics.checkNotNullParameter(r3, "activityId");
        CancelReq r5 = new CancelReq.Builder().act_id(r3).build();
        net.ihago.channel.srv.callact.a r0 = this.a;
        Intrinsics.checkNotNullExpressionValue(r5, HiAnalyticsConstant.Direction.REQUEST);
        OperateServiceKt.a(r0.e(r5).a(), r4);
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void e(@NotNull Uri r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "schema");
        String r0 = r6.getQueryParameter("aid");
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L12;
        m.d("OperateService", "gotoDetail aid is null, uri: " + r6, new Object[0]);
        return;
    L12:
        String r8 = UriProvider.z(r0, r7);
        LinkedHashMap r1 = new LinkedHashMap();
        String r4 = r6.getQueryParameter("cuid");
        if (r4 != null) goto L15;
    L17:
        String r5 = r6.getQueryParameter("stype");
        if (r5 != null) goto L20;
    L22:
        String r9 = r6.getQueryParameter("suid");
        if (r9 == null) goto L28;
        if (CommonExtensionsKt.k(r9) == false) goto L28;
        r1.put("suid", r9);
    L28:
        if ((!r1.isEmpty()) == false) goto L30;
        r8 = t1.b(r8, r1);
    L30:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r8);
        return;
    L20:
        if (CommonExtensionsKt.k(r5) == false) goto L22;
        r1.put("stype", r5);
        goto L22
    L15:
        if (CommonExtensionsKt.k(r4) == false) goto L17;
        r1.put("cuid", r4);
        goto L17
    L5:
        if (r0.length() == 0) goto L8;
        r3 = false;
        goto L9
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void f() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.b.f;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void g(@NotNull String r10, @Nullable com.yy.appbase.callback.b<BookRes> r11) {
        Intrinsics.checkNotNullParameter(r10, "activityId");
        BookReq r12 = new BookReq.Builder().act_id(r10).build();
        net.ihago.channel.srv.callact.a r0 = this.a;
        Intrinsics.checkNotNullExpressionValue(r12, HiAnalyticsConstant.Direction.REQUEST);
        OperateServiceKt.a(j0.a.a(r0.c(r12), false, com.yy.hiyo.proto.d.b.a, 0, 5, null).a(), r11);
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void h(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "cid");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        EnterParam r10 = EnterParam.obtain(r9, 185);
        r10.entryInfo = new EntryInfo(FirstEntType.DISCOVER_TAB, "13", null, 4, null);
        r0.obj = r10;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void i(@NotNull final com.yy.hiyo.cactivity.base.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, "actItem");
        r(new OperateService$addCalendarEvent$1(r2));
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void j(@NotNull final ActInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "actInfo");
        r(new OperateService$addCalendarEvent$2(r2));
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void k(@NotNull String r3, @Nullable com.yy.appbase.callback.b<GetRes> r4) {
        Intrinsics.checkNotNullParameter(r3, "activityId");
        GetReq r5 = new GetReq.Builder().act_id(r3).ret_cinfo(Boolean.TRUE).build();
        net.ihago.channel.srv.callact.a r0 = this.a;
        Intrinsics.checkNotNullExpressionValue(r5, HiAnalyticsConstant.Direction.REQUEST);
        OperateServiceKt.a(r0.h(r5).a(), r4);
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void l(@NotNull String r7, @NotNull String r8, @NotNull String r9, @NotNull String r10, long r11) {
        Intrinsics.checkNotNullParameter(r7, "cid");
        Intrinsics.checkNotNullParameter(r8, "actId");
        Intrinsics.checkNotNullParameter(r9, "name");
        Intrinsics.checkNotNullParameter(r10, "coverUrl");
        com.yy.hiyo.channel.base.service.j r12 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r7);
        if (r12 == null) goto L8;
        com.yy.hiyo.channel.base.service.p0 r0 = r12.P2();
        if (r0 == null) goto L9;
        r0.C7(r8, r9, r10, r11);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.cactivity.base.service.h
    public void m(@NotNull com.yy.hiyo.cactivity.base.param.e r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.b.e;
        r0.obj = r3;
        v.r().v(r0);
    }
}
