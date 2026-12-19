package com.yy.hiyo.module.webbussiness.ui;

import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class JoinChannelJsEvent implements JsEvent {

    @NotNull
    private final String a;

    @DontProguardClass
    public static final class ChannelParam {

        @NotNull
        private String activity_id;

        @NotNull
        private String cid;
        private boolean isOpenGiftPanel;
        private boolean isSelectPropPacketTab;
        private int propId;

        @NotNull
        private String selectTab;
        private long selectedUid;

        @NotNull
        private String token;

        public ChannelParam() {
            this.cid = "";
            this.token = "";
            this.activity_id = "";
            this.selectTab = "";
        }

        @NotNull
        public final String getActivity_id() {
            return this.activity_id;
        }

        @NotNull
        public final String getCid() {
            return this.cid;
        }

        public final int getPropId() {
            return this.propId;
        }

        @NotNull
        public final String getSelectTab() {
            return this.selectTab;
        }

        public final long getSelectedUid() {
            return this.selectedUid;
        }

        @NotNull
        public final String getToken() {
            return this.token;
        }

        public final boolean isOpenGiftPanel() {
            return this.isOpenGiftPanel;
        }

        public final boolean isSelectPropPacketTab() {
            return this.isSelectPropPacketTab;
        }

        public final void setActivity_id(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.activity_id = r2;
        }

        public final void setCid(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.cid = r2;
        }

        public final void setOpenGiftPanel(boolean r1) {
            this.isOpenGiftPanel = r1;
        }

        public final void setPropId(int r1) {
            this.propId = r1;
        }

        public final void setSelectPropPacketTab(boolean r1) {
            this.isSelectPropPacketTab = r1;
        }

        public final void setSelectTab(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.selectTab = r2;
        }

        public final void setSelectedUid(long r1) {
            this.selectedUid = r1;
        }

        public final void setToken(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.token = r2;
        }
    }

    public static final class a implements EnterParam.d {
        final /* synthetic */ JoinChannelJsEvent a;
        final /* synthetic */ ChannelParam b;
        final /* synthetic */ IJsEventCallback c;

        a(JoinChannelJsEvent r1, ChannelParam r2, IJsEventCallback r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(JoinChannelJsEvent r0, ChannelParam r1) {
            b(r0, r1);
        }

        private static final void b(JoinChannelJsEvent r9, ChannelParam r10) {
            Intrinsics.checkNotNullParameter(r9, "this$0");
            com.yy.base.logger.m.l(JoinChannelJsEvent.c(r9), "openRoomGiftPanel", new Object[0]);
            JoinChannelJsEvent.d(r9, r10.getPropId(), r10.isSelectPropPacketTab(), r10.getSelectedUid(), r10.getSelectTab());
        }

        @Override // com.yy.hiyo.channel.base.EnterParam.d
        public void onError(int r2, @Nullable String r3) {
            IJsEventCallback r0 = this.c;
            if (r0 == null) goto L6;
            r0.callJs(BaseJsParam.errorParam(r2, r3));
            return;
        }

        @Override // com.yy.hiyo.channel.base.EnterParam.d
        public void onSuccess() {
            com.yy.base.logger.m.l(JoinChannelJsEvent.c(this.a), "onSuccess", new Object[0]);
            if (this.b.isOpenGiftPanel() == false) goto L5;
            final JoinChannelJsEvent r0 = this.a;
            final ChannelParam r1 = this.b;
            com.yy.base.taskexecutor.u.X(new l(r0, r1), 1000);
        L5:
            IJsEventCallback r2 = this.c;
            if (r2 == null) goto L9;
            r2.callJs(BaseJsParam.successParam("open channel successfully"));
            return;
        }
    }

    public JoinChannelJsEvent() {
        this.a = "JoinChannelJsEvent";
    }

    public static /* synthetic */ void a(JoinChannelJsEvent r0, String r1, IJsEventCallback r2, IWebBusinessHandler r3) {
        e(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(ChannelParam r0, String r1, JoinChannelJsEvent r2, IJsEventCallback r3) {
        h(r0, r1, r2, r3);
    }

    public static final /* synthetic */ String c(JoinChannelJsEvent r0) {
        return r0.a;
    }

    public static final /* synthetic */ void d(JoinChannelJsEvent r0, int r1, boolean r2, long r3, String r5) {
        r0.f(r1, r2, r3, r5);
    }

    private static final void e(JoinChannelJsEvent r1, String r2, IJsEventCallback r3, IWebBusinessHandler r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$param");
        Intrinsics.checkNotNullParameter(r4, "$webHandler");
        WebEnvSettings r5 = r4.getWebEnvSettings();
        if (r5 == null) goto L5;
        String r6 = r5.url;
    L6:
        r1.g(r2, r3, r6);
        return;
    L5:
        r6 = null;
        goto L6
    }

    private final void f(int r4, boolean r5, long r6, String r8) {
        Message r0 = new Message();
        if (com.yy.base.env.l.v0() == false) goto L5;
        int r1 = com.yy.hiyo.voice.base.roomvoice.g.j;
    L6:
        r0.what = r1;
        ShowGiftPanelParam r2 = new ShowGiftPanelParam(3);
        r2.setPropId(r4);
        r2.setSelectPropPacketTab(r5);
        r2.setSelectedUid(kotlin.collections.r.e(Long.valueOf(r6)));
        r2.setGiftTab(r8);
        r0.obj = r2;
        com.yy.framework.core.v.r().v(r0);
        return;
    L5:
        r1 = com.yy.hiyo.channel.b.y;
        goto L6
    }

    private final void g(String r5, final IJsEventCallback r6, final String r7) {
        final ChannelParam r0 = (ChannelParam) com.yy.base.utils.json.a.j(r5, ChannelParam.class);
        com.yy.base.logger.m.l(this.a, "parseJson " + r5, new Object[0]);
        if (r0 != null) goto L7;
        if (r6 == null) goto L9;
        r6.callJs(BaseJsParam.errorParam(-1, "parseJson param is null"));
        return;
    L9:
        return;
    L7:
        com.yy.base.taskexecutor.u.W(new k(r0, r7, this, r6));
    }

    private static final void h(ChannelParam r6, String r7, JoinChannelJsEvent r8, IJsEventCallback r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        EnterParam r10 = EnterParam.obtain(r6.getCid(), 6, "", r6.getToken(), new a(r8, r6, r9));
        r10.preSource = "1";
        r10.entryInfo = new EntryInfo(FirstEntType.H5, "-1", r7);
        if (TextUtils.isEmpty(r6.getActivity_id()) == true) goto L5;
        HashMap<String, Object> r11 = r10.extra;
        Intrinsics.checkNotNullExpressionValue(r11, "enterChannelParams.extra");
        r11.put("activeId", r6.getActivity_id());
    L5:
        Message r12 = Message.obtain();
        r12.what = com.yy.appbase.a.d.f;
        r12.obj = r10;
        com.yy.framework.core.v.r().v(r12);
        com.yy.hiyo.channel.base.service.j r13 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r6.isOpenGiftPanel() == false) goto L14;
        if (r13 == null) goto L9;
        String r14 = r13.e();
    L11:
        if (Intrinsics.c(r14, r6.getCid()) == false) goto L15;
        r8.f(r6.getPropId(), r6.isSelectPropPacketTab(), r6.getSelectedUid(), r6.getSelectTab());
        return;
    L15:
        return;
    L9:
        r14 = null;
        goto L11
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull final IWebBusinessHandler r2, @NotNull final String r3, @Nullable final IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r3) == false) goto L7;
        if (r4 == null) goto L9;
        r4.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L9:
        return;
    L7:
        com.yy.base.taskexecutor.u.q(new j(this, r3, r4, r2));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.v;
        Intrinsics.checkNotNullExpressionValue(r0, "joinChannel");
        return r0;
    }
}
