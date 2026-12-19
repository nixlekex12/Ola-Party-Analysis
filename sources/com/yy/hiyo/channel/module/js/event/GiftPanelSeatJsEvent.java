package com.yy.hiyo.channel.module.js.event;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.DontProguardClass;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class GiftPanelSeatJsEvent implements JsEvent {

    @NotNull
    public static final a a = null;

    @DontProguardClass
    public static final class GiftPanelSeatInfo {

        @NotNull
        private String cid;
        private long propId;

        @NotNull
        private List<Long> seats;

        @NotNull
        private List<Long> selectedUids;

        public GiftPanelSeatInfo() {
            this.seats = new ArrayList();
            this.cid = "";
            this.selectedUids = new ArrayList();
        }

        @NotNull
        public final String getCid() {
            return this.cid;
        }

        public final long getPropId() {
            return this.propId;
        }

        @NotNull
        public final List<Long> getSeats() {
            return this.seats;
        }

        @NotNull
        public final List<Long> getSelectedUids() {
            return this.selectedUids;
        }

        public final void setCid(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.cid = r2;
        }

        public final void setPropId(long r1) {
            this.propId = r1;
        }

        public final void setSeats(@NotNull List<Long> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.seats = r2;
        }

        public final void setSelectedUids(@NotNull List<Long> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.selectedUids = r2;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.wallet.base.revenue.gift.f {
        final /* synthetic */ GiftPanelSeatInfo a;
        final /* synthetic */ IJsEventCallback b;

        b(GiftPanelSeatInfo r1, IJsEventCallback r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void b(GiftPanelSeatInfo r0, IJsEventCallback r1) {
            e(r0, r1);
        }

        public static /* synthetic */ void c(com.yy.hiyo.wallet.base.revenue.gift.a r0, GiftPanelSeatInfo r1, IJsEventCallback r2) {
            g(r0, r1, r2);
        }

        public static /* synthetic */ String d(String r0) {
            return f(r0);
        }

        private static final void e(GiftPanelSeatInfo r1, IJsEventCallback r2) {
            Intrinsics.checkNotNullParameter(r1, "$giftPanelSeatInfo");
            final String r3 = com.yy.base.utils.json.a.o(r1);
            if (r2 == null) goto L6;
            r2.callJs(new e0(r3));
            return;
        }

        private static final String f(String r0) {
            return r0;
        }

        private static final void g(com.yy.hiyo.wallet.base.revenue.gift.a r2, GiftPanelSeatInfo r3, IJsEventCallback r4) {
            Intrinsics.checkNotNullParameter(r3, "$giftPanelSeatInfo");
            if (r2 == null) goto L7;
            List<Long> r0 = r2.b();
            if (r0 == null) goto L7;
            r3.getSelectedUids().addAll(r0);
        L7:
            if (r2 == null) goto L9;
            r3.setPropId(r2.a());
        L9:
            String r5 = com.yy.base.utils.json.a.o(r3);
            com.yy.base.logger.m.l("GiftPanelSeatJsEvent", "jsonString:" + r5, new Object[0]);
            if (r4 == null) goto L13;
            r4.callJs(BaseJsParam.dataParam(r5));
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.f
        public void a(@Nullable final com.yy.hiyo.wallet.base.revenue.gift.a r4) {
            final GiftPanelSeatInfo r0 = this.a;
            final IJsEventCallback r1 = this.b;
            com.yy.base.taskexecutor.u.q(new d0(r4, r0, r1));
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.f
        public void onError() {
            final GiftPanelSeatInfo r0 = this.a;
            final IJsEventCallback r1 = this.b;
            com.yy.base.taskexecutor.u.q(new c0(r0, r1));
        }
    }

    static {
        a = new a(null);
    }

    public GiftPanelSeatJsEvent() {
    }

    public static /* synthetic */ void a(GiftPanelSeatJsEvent r0, String r1, IJsEventCallback r2) {
        b(r0, r1, r2);
    }

    private static final void b(GiftPanelSeatJsEvent r1, String r2, IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$param");
        r1.c(r2, r3);
    }

    private final void c(String r4, IJsEventCallback r5) {
        GiftPanelSeatInfo r6 = new GiftPanelSeatInfo();
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 != null) goto L8;
        BaseJsParam r7 = BaseJsParam.errorParam(0, "not in channel now");
        if (r5 == null) goto L10;
        r5.callJs(r7);
        return;
    L10:
        return;
    L8:
        String r1 = r0.e();
        Intrinsics.checkNotNullExpressionValue(r1, "currentChannel.channelId");
        r6.setCid(r1);
        r6.getSeats().addAll(r0.T2().d6());
        Message r2 = new Message();
        r2.what = com.yy.hiyo.channel.cbase.d.h;
        r2.obj = new b(r6, r5);
        com.yy.framework.core.v.r().v(r2);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull final String r3, @Nullable final IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.taskexecutor.u.q(new b0(this, r3, r4));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.j;
        Intrinsics.checkNotNullExpressionValue(r0, "getGiftPanelSeatInfo");
        return r0;
    }
}
