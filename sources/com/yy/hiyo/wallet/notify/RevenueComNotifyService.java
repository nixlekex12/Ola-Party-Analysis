package com.yy.hiyo.wallet.notify;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.base.env.l;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.framework.core.m;
import com.yy.framework.core.v;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.s;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import net.ihago.money.api.comnotify.AckInfo;
import net.ihago.money.api.comnotify.AckNotifyReq;
import net.ihago.money.api.comnotify.AckNotifyRes;
import net.ihago.money.api.comnotify.ComNotifyMsg;
import net.ihago.money.api.comnotify.NotifyUri;
import net.ihago.money.api.comnotify.PopNotifyMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RevenueComNotifyService implements s {

    @NotNull
    private final m a;

    @NotNull
    private final ArrayList<PopNotifyMsg> b;
    private boolean c;

    public static final class a extends d<AckNotifyRes> {
        a() {
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }
    }

    public RevenueComNotifyService(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        this.b = new ArrayList();
        j r3 = k.b(new RevenueComNotifyService$mCommonNotify$2(this));
        r.o().B(c(r3));
    }

    public static /* synthetic */ void b(RevenueComNotifyService r0, PopNotifyMsg r1) {
        i(r0, r1);
    }

    private static final f<ComNotifyMsg> c(j<RevenueComNotifyService$mCommonNotify$2.a> r0) {
        return r0.getValue();
    }

    public static final /* synthetic */ void d(RevenueComNotifyService r0, AckInfo r1, NotifyUri r2) {
        r0.f(r1, r2);
    }

    public static final /* synthetic */ m e(RevenueComNotifyService r0) {
        return r0.a;
    }

    private final void f(AckInfo r3, NotifyUri r4) {
        AckNotifyReq r5 = new AckNotifyReq.Builder().token(r3.token).uri(r4).sname(r3.sname).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder().token(popNotif…pNotifyMsg.sname).build()");
        r.o().M(r5, new a());
    }

    private final void h(final PopNotifyMsg r4) {
        if (l.x0 == false) goto L9;
        Object r0 = v.r().i(com.yy.appbase.a.d.I0);
        if ((r0 instanceof Long) == false) goto L7;
        long r1 = ((Number) r0).longValue();
    L8:
        u.X(new com.yy.hiyo.wallet.notify.a(this, r4), r1);
        return;
    L7:
        r1 = 10000;
        goto L8
    L9:
        l(r4);
    }

    private static final void i(RevenueComNotifyService r1, PopNotifyMsg r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$popNotifyMsg");
        r1.l(r2);
    }

    private final void l(PopNotifyMsg r10) {
        if (r10.android_black_windows.contains(this.a.k2().f().getName()) == false) goto L5;
        return;
    L5:
        String r0 = r10.pop_url;
        Intrinsics.checkNotNullExpressionValue(r0, "popNotifyMsg.pop_url");
        if (h.P(r0, "hago:", false, 2, null) == false) goto L12;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L33;
        i0 r2 = (i0) r1.U(i0.class);
        if (r2 == null) goto L34;
        r2.nO(r10.pop_url);
        return;
    L34:
        return;
    L33:
        return;
    L12:
        WebEnvSettings r3 = new WebEnvSettings();
        r3.url = r10.pop_url;
        r3.isShowBackBtn = true;
        r3.isFullScreen = true;
        r3.disablePullRefresh = true;
        r3.usePageTitle = false;
        String r5 = r10.bg_color;
        if (r5 != null) goto L15;
    L18:
        boolean r6 = true;
    L19:
        int r7 = -872415232;
        if (r6 == true) goto L27;
        String r8 = r10.bg_color;
        Intrinsics.checkNotNullExpressionValue(r8, "popNotifyMsg.bg_color");
        if (h.P(r8, "0x", false, 2, null) == false) goto L25;
        String r11 = r10.bg_color;
        Intrinsics.checkNotNullExpressionValue(r11, "popNotifyMsg.bg_color");
        String r12 = h.H(r11, "0x", "#", true);
    L26:
        r7 = i.f(r12, -872415232);
        goto L27
    L25:
        r12 = '#' + r10.bg_color;
    L27:
        r3.webViewBackgroundColor = r7;
        r3.webWindowAnimator = false;
        r3.hideLastWindow = false;
        c0 r13 = ServiceManagerProxy.d();
        if (r13 == null) goto L36;
        h0 r14 = (h0) r13.U(h0.class);
        if (r14 == null) goto L37;
        r14.loadUrl(r3);
        return;
    L37:
        return;
    L36:
        return;
    L15:
        if (r5.length() == 0) goto L18;
        r6 = false;
        goto L19
    }

    @Override // com.yy.hiyo.wallet.base.s
    public void Sp() {
        this.c = false;
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        l((PopNotifyMsg) r0.next());
        goto L4
    L6:
        this.b.clear();
    }

    @Override // com.yy.hiyo.wallet.base.s
    public void Yy(@Nullable String r2, @NotNull PopNotifyMsg r3, @NotNull NotifyUri r4) {
        Intrinsics.checkNotNullParameter(r3, "popNotifyMsg");
        Intrinsics.checkNotNullParameter(r4, "uri");
        if (r2 != null) goto L5;
    L8:
        boolean r5 = true;
    L9:
        if (r5 == false) goto L11;
        return;
    L11:
        if (this.c == false) goto L13;
        this.b.add(r3);
    L14:
        Boolean r6 = r3.need_ack;
        Intrinsics.checkNotNullExpressionValue(r6, "popNotifyMsg.need_ack");
        if (r6.booleanValue() == false) goto L19;
        AckInfo r7 = r3.ack_info;
        Intrinsics.checkNotNullExpressionValue(r7, "popNotifyMsg.ack_info");
        f(r7, r4);
        return;
    L19:
        return;
    L13:
        h(r3);
        goto L14
    L5:
        if (r2.length() == 0) goto L8;
        r5 = false;
        goto L9
    }

    @Override // com.yy.hiyo.wallet.base.s
    public void ne() {
        this.b.clear();
        this.c = true;
    }
}
