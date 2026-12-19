package com.yy.hiyo.wallet.floatplay.game.gametop;

import android.app.Activity;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.web.e;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.i;
import com.yy.base.utils.t1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelTag;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.c;
import com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a implements com.yy.base.callback.a<ActivityActionList> {

    @NotNull
    public static final C2476a h = null;

    @NotNull
    private final String a;
    private boolean b;

    @Nullable
    private YYFrameLayout c;

    @Nullable
    private WebView d;

    @Nullable
    private com.yy.appbase.service.web.a f;

    @NotNull
    private final com.yy.appbase.service.web.b g;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.floatplay.game.gametop.a$a, reason: collision with other inner class name */
    public static final class C2476a {
        private C2476a() {
        }

        public /* synthetic */ C2476a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends e {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.web.e, com.yy.appbase.service.web.b
        public void a() {
            super.a();
            this.a.e();
        }

        @Override // com.yy.appbase.service.web.e, com.yy.appbase.service.web.b
        public int from() {
            return 2;
        }

        @Override // com.yy.appbase.service.web.b
        @Nullable
        public Activity getActivity() {
            YYFrameLayout r0 = a.a(this.a);
            Intrinsics.e(r0);
            Context r1 = r0.getContext();
            Intrinsics.checkNotNullExpressionValue(r1, "layer!!.context");
            if ((r1 instanceof ContextThemeWrapper) == false) goto L12;
            Context r2 = ((ContextThemeWrapper) r1).getBaseContext();
            if ((r2 instanceof Activity) == false) goto L9;
            return (Activity) r2;
        L9:
            if ((r1 instanceof Activity) == true) goto L11;
            return null;
        L11:
            return (Activity) r1;
        L12:
            return null;
        }
    }

    static {
        h = new C2476a(null);
    }

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        this.a = r2;
        this.g = new b(this);
    }

    public static final /* synthetic */ YYFrameLayout a(a r0) {
        return r0.c;
    }

    private final String b(String r4) {
        HashMap r0 = new HashMap(3);
        r0.put("gid", this.a);
        return t1.b(r4, r0);
    }

    private final c c() {
        j r0 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        String r1 = null;
        if (r0 == null) goto L13;
        y r2 = r0.x();
        if (r2 == null) goto L13;
        ChannelDetailInfo r3 = r2.a1();
        if (r3 == null) goto L13;
        ChannelInfo r4 = r3.baseInfo;
        if (r4 == null) goto L13;
        ChannelTag r5 = r4.tag;
        if (r5 == null) goto L13;
        ChannelTagItem r6 = r5.getFirstTag();
    L14:
        StringBuilder r7 = new StringBuilder();
        r7.append("");
        if (r6 == null) goto L17;
        String r8 = r6.getTagId();
    L18:
        r7.append(r8);
        String r9 = r7.toString();
        if (r6 == null) goto L21;
        r1 = r6.getName();
    L21:
        c r10 = new c(r9, r1, -1);
        if (r0 != null) goto L25;
        return r10;
    L25:
        if (r0.t3().S1() == false) goto L27;
    L30:
        boolean r11 = true;
    L31:
        this.b = r11;
        r10.m(r0.R2().yf().getMode());
        r10.k(r0.R2().yf().getPluginId());
        ChannelPluginData r12 = r0.R2().yf();
        Intrinsics.checkNotNullExpressionValue(r12, "channel.pluginService.curPluginData");
        r10.l(com.yy.hiyo.channel.base.bean.plugins.a.a(r12));
        r10.j(r0.t3().d4());
        r10.k = this.a;
        return r10;
    L27:
        if (r0.t3().N() == true) goto L30;
        r11 = false;
        goto L31
    L17:
        r8 = null;
    L13:
        r6 = null;
        goto L14
    }

    private final com.yy.appbase.service.web.a d() {
        if (this.f != null) goto L6;
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        this.f = ((h0) r0.U(h0.class)).ku(this.g, this.d);
    L6:
        return this.f;
    }

    private final void g() {
        c r2 = c();
        j r0 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r0 == null) goto L5;
        String r1 = r0.e();
    L6:
        if (r1 != null) goto L8;
        r1 = "";
    L8:
        String r3 = r1;
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).v4(r3, r2, 32, this, true);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void e() {
        com.yy.appbase.service.web.a r0 = this.f;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        YYFrameLayout r1 = this.c;
        if (r1 == null) goto L8;
        r1.removeAllViews();
    L8:
        this.c = null;
        this.f = null;
        this.d = null;
    }

    public void f(@Nullable ActivityActionList r6) {
        if (r6 == null) goto L7;
        List<ActivityAction> r7 = r6.list;
        if (r7 == null) goto L7;
        ActivityAction r8 = r7.get(0);
    L9:
        if (this.c == null) goto L47;
        if (r8 == null) goto L47;
        String r1 = r8.iconUrl;
        if (r1 != null) goto L14;
    L17:
        boolean r2 = true;
    L18:
        if (r2 == true) goto L47;
        if (r8.windowScale <= 0.0f) goto L49;
        float r3 = a1.f().m() / r8.windowScale;
        m.l("GameTopWebManager", "onResponse updateLayoutParams h=" + r3 + "  windowScale = " + r8.windowScale, new Object[0]);
        YYFrameLayout r4 = this.c;
        if (r4 == null) goto L49;
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        if (r5 == null) goto L28;
        r5.height = (int) r3;
        r4.setLayoutParams(r5);
        goto L49
    L28:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L49:
        YYFrameLayout r9 = this.c;     // Catch: Exception -> L44
        Intrinsics.e(r9);     // Catch: Exception -> L44
        Context r10 = r9.getContext();     // Catch: Exception -> L44
        Intrinsics.checkNotNullExpressionValue(r10, "layer!!.context");     // Catch: Exception -> L44
        WebView r11 = WebViewXReuseProxy.obtainWebView(r10);     // Catch: Exception -> L44
        this.d = r11;     // Catch: Exception -> L44
        if (r11 == null) goto L33;
        r11.setBackgroundColor(0);     // Catch: Exception -> L44
    L33:
        if (g.f == false) goto L37;
        WebView r12 = this.d;     // Catch: Exception -> L44
        if (r12 == null) goto L37;
        r12.setBackgroundColor(i.e("#66ff0000"));     // Catch: Exception -> L44
    L37:
        ViewGroup.LayoutParams r13 = new ViewGroup.LayoutParams(-1, -1);     // Catch: Exception -> L44
        YYFrameLayout r14 = this.c;     // Catch: Exception -> L44
        if (r14 == null) goto L40;
        r14.addView(this.d, r13);     // Catch: Exception -> L44
    L40:
        String r15 = r8.iconUrl;     // Catch: Exception -> L44
        Intrinsics.checkNotNullExpressionValue(r15, "action.iconUrl");     // Catch: Exception -> L44
        String r16 = b(r15);     // Catch: Exception -> L44
        m.l("GameTopWebManager", "load url=" + r16, new Object[0]);     // Catch: Exception -> L44
        com.yy.appbase.service.web.a r0 = d();     // Catch: Exception -> L44
        if (r0 == null) goto L51;
        r0.loadUrl(r16);     // Catch: Exception -> L44
        return;
    L51:
        return;
    L44:
        e = move-exception;
        m.e("GameTopWebManager", e);
        return;
    L14:
        if (r1.length() == 0) goto L17;
        r2 = false;
    L47:
        m.l("GameTopWebManager", "onResponse return", new Object[0]);
        return;
    L7:
        r8 = null;
        goto L9
    }

    public final void h(@NotNull YYFrameLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        this.c = r2;
        g();
    }

    @Override // com.yy.base.callback.a
    public /* bridge */ /* synthetic */ void onResponse(ActivityActionList r1) {
        f(r1);
    }
}
