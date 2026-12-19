package com.yy.hiyo.wallet.js;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SendGiftJsEvent implements JsEvent {

    @NotNull
    public static final a d = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b {

        @SerializedName("propsId")
        private int a;

        @SerializedName("count")
        private int b;

        @SerializedName("receiverUids")
        @NotNull
        private List<Long> c;

        @SerializedName(RemoteMessageConst.FROM)
        private int d;

        @SerializedName("actId")
        @NotNull
        private String e;

        @NotNull
        public final String a() {
            return this.e;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.d;
        }

        public final int d() {
            return this.a;
        }

        @NotNull
        public final List<Long> e() {
            return this.c;
        }
    }

    public static final class c implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ SendGiftJsEvent a;
        final /* synthetic */ b b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ String d;

        c(SendGiftJsEvent r1, b r2, IJsEventCallback r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public void a(@Nullable GiftItemInfo r5) {
            if (r5 != null) goto L5;
            m.l("SendGiftJsEvent", "sendGift, giftInfo=null", new Object[0]);
            return;
        L5:
            SendGiftJsEvent.a(this.a, this.b, r5, this.c, this.d);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            m.l("SendGiftJsEvent", "sendGift, onFailed code " + r2, new Object[0]);
        }
    }

    public static final class d implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> {
        final /* synthetic */ IJsEventCallback a;

        d(IJsEventCallback r1) {
            this.a = r1;
        }

        public void a(@Nullable com.yy.hiyo.wallet.base.revenue.prop.bean.d r2) {
            if (this.a == null) goto L6;
            BaseJsParam r3 = BaseJsParam.successParam("send gift successfully");
            this.a.callJs(r3);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            if (this.a == null) goto L6;
            BaseJsParam r4 = BaseJsParam.errorParam(r2, r3);
            this.a.callJs(r4);
            return;
        }
    }

    static {
        d = new a(null);
    }

    public SendGiftJsEvent() {
        this.a = kotlin.k.a(LazyThreadSafetyMode.NONE, SendGiftJsEvent$giftService$2.INSTANCE);
        this.b = kotlin.k.b(SendGiftJsEvent$channelService$2.INSTANCE);
        this.c = kotlin.k.b(SendGiftJsEvent$userInfoService$2.INSTANCE);
    }

    public static final /* synthetic */ void a(SendGiftJsEvent r0, b r1, GiftItemInfo r2, IJsEventCallback r3, String r4) {
        r0.e(r1, r2, r3, r4);
    }

    private final l b() {
        return (l) this.b.getValue();
    }

    private final com.yy.hiyo.wallet.base.k c() {
        return (com.yy.hiyo.wallet.base.k) this.a.getValue();
    }

    private final g0 d() {
        return (g0) this.c.getValue();
    }

    private final void e(b r10, GiftItemInfo r11, IJsEventCallback r12, String r13) {
        ArrayList r1 = new ArrayList();
        Iterator<T> r0 = r10.e().iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        r.v();
    L8:
        long r5 = ((Number) r3).longValue();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r6 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        r6.n(d().u3(r5));
        r6.j(r2);
        r1.add(r6);
        r2 = r4;
        goto L4
    L9:
        int r7 = r10.c();
        if (r7 > 0) goto L12;
        int r8 = 103;
    L13:
        com.yy.hiyo.wallet.base.revenue.prop.bean.e r9 = new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r1, r11, r8, r10.b(), false, "", new d(r12));
        if (TextUtils.isEmpty(r10.a()) == true) goto L16;
        r9.o(r10.a());
    L16:
        com.yy.hiyo.wallet.base.k r14 = c();
        if (r14 == null) goto L25;
        com.yy.hiyo.wallet.base.revenue.prop.e r15 = r14.qm(r13);
        if (r15 == null) goto L26;
        r15.c(r9);
        return;
    L26:
        return;
    L25:
        return;
    L12:
        r8 = r7;
        goto L13
    }

    private final void f(b r5, IJsEventCallback r6) {
        l r0 = b();
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L7;
        String r2 = r1.e();
    L8:
        com.yy.hiyo.wallet.base.k r3 = c();
        if (r3 == null) goto L12;
        r3.K6(r5.d(), new c(this, r5, r6, r2));
        return;
    L12:
        return;
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull String r4, @Nullable IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r4) == false) goto L8;
        if (r5 == null) goto L24;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is empty"));
        return;
    L24:
        return;
    L8:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L22;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        if (r5 == null) goto L25;
        r5.callJs(BaseJsParam.errorParam(0, "network unavailable"));
        return;
    L25:
        return;
    L22:
        b r6 = (b) com.yy.base.utils.json.a.j(r4, b.class);     // Catch: Exception -> L17
        if (r6 == null) goto L26;
        f(r6, r5);     // Catch: Exception -> L17
        return;
    L26:
        return;
    L17:
        e = move-exception;
        StringBuilder r7 = new StringBuilder();
        r7.append("e: ");
        e.printStackTrace();
        r7.append(Unit.a);
        m.d("SendGiftJsEvent", r7.toString(), new Object[0]);
        BaseJsParam r8 = BaseJsParam.errorParam(0, "");
        if (r5 == null) goto L27;
        r5.callJs(r8);
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.i.f;
        Intrinsics.checkNotNullExpressionValue(r0, "sendGift");
        return r0;
    }
}
