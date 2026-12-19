package com.yy.hiyo.channel.module.recommend.friendbroadcast;

import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import biz.SourceEntry;
import biz.UserInfo;
import com.google.gson.annotations.SerializedName;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.n0;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.report.base.ReportParamBean;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FriendBroadcastListMorePresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements com.yy.appbase.common.event.b {

    @NotNull
    public static final a d = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final com.yy.appbase.common.event.b b;

    @NotNull
    private final Runnable c;

    @DontProguardClass
    private final class ReportData {

        @SerializedName("session_id")
        @Nullable
        private String sessionId;
        final /* synthetic */ FriendBroadcastListMorePresenter this$0;

        public ReportData(FriendBroadcastListMorePresenter r1) {
            this.this$0 = r1;
        }

        @Nullable
        public final String getSessionId() {
            return this.sessionId;
        }

        public final void setSessionId(@Nullable String r1) {
            this.sessionId = r1;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.report.base.c {
        final /* synthetic */ FriendBroadcastListMorePresenter a;

        public static final class a extends com.google.gson.reflect.a<BaseResponseBean<ReportData>> {
            a() {
            }
        }

        b(FriendBroadcastListMorePresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(FriendBroadcastListMorePresenter r0) {
            m(r0);
        }

        public static /* synthetic */ void c(FriendBroadcastListMorePresenter r0) {
            j(r0);
        }

        public static /* synthetic */ void d(FriendBroadcastListMorePresenter r0) {
            n(r0);
        }

        public static /* synthetic */ void e(FriendBroadcastListMorePresenter r0) {
            o(r0);
        }

        public static /* synthetic */ void f(FriendBroadcastListMorePresenter r0) {
            l(r0);
        }

        public static /* synthetic */ void g(FriendBroadcastListMorePresenter r0) {
            i(r0);
        }

        public static /* synthetic */ void h(String r0, FriendBroadcastListMorePresenter r1) {
            k(r0, r1);
        }

        private static final void i(FriendBroadcastListMorePresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ToastUtils.l(r1.getMvpContext().getContext(), R.string.tips_post_report_fail);
        }

        private static final void j(FriendBroadcastListMorePresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ToastUtils.l(r1.getMvpContext().getContext(), R.string.tips_post_report_fail);
        }

        private static final void k(String r3, final FriendBroadcastListMorePresenter r4) {
            Intrinsics.checkNotNullParameter(r3, "$response");
            Intrinsics.checkNotNullParameter(r4, "this$0");
            BaseResponseBean r5 = (BaseResponseBean) com.yy.base.utils.json.a.l(r3, new a().getType());
            if (r5 != null) goto L7;
            com.yy.base.taskexecutor.u.W(new t(r4));
            com.yy.base.logger.m.l("FriendBroadcastListMorePresenter", "send report parseData null", new Object[0]);
            return;
        L7:
            if (r5.isSuccess() == false) goto L9;
            com.yy.base.taskexecutor.u.W(new u(r4));
            return;
        L9:
            com.yy.base.taskexecutor.u.W(new v(r4));
            com.yy.base.logger.m.l("FriendBroadcastListMorePresenter", "send report error，code:%s, message:%s", new Object[]{Integer.valueOf(r5.code), r5.message});
        }

        private static final void l(FriendBroadcastListMorePresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ToastUtils.l(r1.getMvpContext().getContext(), R.string.tips_post_report_fail);
        }

        private static final void m(FriendBroadcastListMorePresenter r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            n0 r0 = new n0(R.drawable.img_im_report_success);
            new com.yy.framework.core.ui.dialog.frame.h(r2.getMvpContext().getContext()).y(r0);
        }

        private static final void n(FriendBroadcastListMorePresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ToastUtils.l(r1.getMvpContext().getContext(), R.string.tips_post_report_fail);
        }

        private static final void o(FriendBroadcastListMorePresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ToastUtils.l(r1.getMvpContext().getContext(), R.string.tips_post_report_fail);
        }

        @Override // com.yy.hiyo.report.base.c
        public void a(int r2, @NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            com.yy.base.logger.m.l("FriendBroadcastListMorePresenter", "reportPost fail code: " + r2, new Object[0]);
            final FriendBroadcastListMorePresenter r4 = this.a;
            com.yy.base.taskexecutor.u.W(new p(r4));
        }

        @Override // com.yy.hiyo.report.base.c
        public void onSuccess(@NotNull final String r6) {
            Intrinsics.checkNotNullParameter(r6, "response");
            com.yy.base.logger.m.l("FriendBroadcastListMorePresenter", "reportPost success response: " + r6, new Object[0]);
            if (r6.length() != 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L14;
            final FriendBroadcastListMorePresenter r7 = this.a;
            com.yy.base.taskexecutor.u.W(new q(r7));
            return;
        L14:
            final FriendBroadcastListMorePresenter r1 = this.a;     // Catch: Exception -> L11
            com.yy.base.taskexecutor.u.q(new r(r6, r1));     // Catch: Exception -> L11
            return;
        L11:
            e = move-exception;
            com.yy.base.logger.m.l("FriendBroadcastListMorePresenter", "parse json error:%s", new Object[]{e.toString()});
            final FriendBroadcastListMorePresenter r8 = this.a;
            com.yy.base.taskexecutor.u.W(new s(r8));
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    static {
        d = new a(null);
    }

    public FriendBroadcastListMorePresenter() {
        this.a = kotlin.k.b(FriendBroadcastListMorePresenter$currDataRepository$2.INSTANCE);
        this.b = this;
        this.c = new m(this);
    }

    public static /* synthetic */ void Xe(ReportParamBean r0, FriendBroadcastListMorePresenter r1) {
        gf(r0, r1);
    }

    public static /* synthetic */ void Ye(FriendBroadcastListMorePresenter r0, com.yy.appbase.common.event.a r1) {
        ef(r0, r1);
    }

    public static /* synthetic */ void Ze(FriendBroadcastListMorePresenter r0) {
        df(r0);
    }

    private final com.yy.hiyo.channel.module.recommend.friendbroadcast.data.a af() {
        return (com.yy.hiyo.channel.module.recommend.friendbroadcast.data.a) this.a.getValue();
    }

    private static final void df(FriendBroadcastListMorePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.hf();
    }

    private static final void ef(FriendBroadcastListMorePresenter r4, com.yy.appbase.common.event.a r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$event");
        com.yy.hiyo.channel.module.recommend.v2.common.p r6 = (com.yy.hiyo.channel.module.recommend.v2.common.p) r5;
        String r0 = r6.a().publish_id;
        UserInfo r1 = r6.a().uinfo;
        String r2 = null;
        if (r1 == null) goto L5;
        Long r3 = r1.uid;
    L6:
        UserInfo r7 = r6.a().uinfo;
        if (r7 == null) goto L9;
        String r8 = r7.nick;
    L10:
        UserInfo r9 = r6.a().uinfo;
        if (r9 == null) goto L13;
        r2 = r9.avatar;
    L13:
        r4.ff(r0, r3, r8, r2);
        return;
    L9:
        r8 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    private final void ff(String r5, Long r6, String r7, String r8) {
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(\n            …nfo(AccountUtil.getUid())");
        final ReportParamBean r1 = new ReportParamBean();
        r1.type = 50;
        r1.reportUserName = r0.nick;
        if (r6 == null) goto L5;
        long r2 = r6.longValue();
    L6:
        r1.reportedUid = r2;
        r1.reportedUserName = r7;
        r1.reportedAvatarUrl = r8;
        r1.friendBcstId = r5;
        r1.ip = com.yy.base.utils.network.g.u();
        r1.mac = com.yy.base.utils.network.g.w(com.yy.base.g.b);
        r1.makeSign();
        com.yy.base.taskexecutor.u.q(new o(r1, this));
        return;
    L5:
        r2 = 0;
        goto L6
    }

    private static final void gf(ReportParamBean r2, FriendBroadcastListMorePresenter r3) {
        Intrinsics.checkNotNullParameter(r2, "$bean");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r4 = com.yy.base.utils.json.a.o(r2);
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.report.base.d r1 = (com.yy.hiyo.report.base.d) r0.U(com.yy.hiyo.report.base.d.class);
        if (r1 == null) goto L9;
        r1.hO(r4, new b(r3));
        return;
    L9:
        return;
    }

    private final void hf() {
        bf().j();
        com.yy.base.taskexecutor.u.r(this.c, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.friendbroadcast.data.a bf() {
        return af();
    }

    @NotNull
    public final com.yy.appbase.common.event.b cf() {
        return this.b;
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull final com.yy.appbase.common.event.a r7, @Nullable Map<String, ? extends Object> r8) {
        Intrinsics.checkNotNullParameter(r7, "event");
        if (isDestroyed() == false) goto L6;
        com.yy.base.logger.m.d("FriendBroadcastListMorePresenter", "receive " + r7 + ", but isDestroyed", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("FriendBroadcastListMorePresenter", "onEvent " + r7, new Object[0]);
        if ((r7 instanceof com.yy.hiyo.channel.module.recommend.v2.common.o) == false) goto L10;
        c0 r9 = c0.a;
        com.yy.hiyo.channel.module.recommend.v2.common.o r10 = (com.yy.hiyo.channel.module.recommend.v2.common.o) r7;
        Long r0 = r10.b().uinfo.uid;
        Intrinsics.checkNotNullExpressionValue(r0, "event.publishedItem.uinfo.uid");
        r9.c("tracing_broadcast_click", r0.longValue());
        EnterParam r11 = EnterParam.obtain(r10.b().cid, SourceEntry.SE_FRIEND_BROADCAST.getValue());
        r11.brctPublishId = r10.b().publish_id;
        r11.entryInfo = new EntryInfo(FirstEntType.OTHER_ROOM_LIST, "8", null, 4, null);
        Message r12 = Message.obtain();
        r12.what = com.yy.appbase.a.d.f;
        r12.obj = r11;
        com.yy.framework.core.v.r().v(r12);
        return;
    L10:
        if ((r7 instanceof com.yy.hiyo.channel.module.recommend.v2.common.b0) == false) goto L13;
        RoomTrack.INSTANCE.reportContentShowRoom(com.yy.hiyo.channel.module.recommend.v2.main.z.a.b((com.yy.hiyo.channel.module.recommend.v2.common.b0) r7));
        return;
    L13:
        if ((r7 instanceof com.yy.hiyo.channel.module.recommend.v2.common.p) == false) goto L18;
        com.yy.base.logger.m.l("FriendBroadcastListMorePresenter", "report " + ((com.yy.hiyo.channel.module.recommend.v2.common.p) r7).a().publish_id, new Object[0]);
        ArrayList r13 = new ArrayList();
        r13.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.short_tips_report), new n(this, r7)));
        new com.yy.framework.core.ui.dialog.frame.h(getMvpContext().getContext()).v(r13, true, true);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.taskexecutor.u.Z(this.c);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onPageHide() {
        com.yy.base.taskexecutor.u.Z(this.c);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onPageShow() {
        com.yy.base.taskexecutor.u.Z(this.c);
        com.yy.base.taskexecutor.u.r(this.c, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }
}
