package com.yy.hiyo.app.web.grace;

import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.webkit.WebResourceRequest;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GrowthConfig;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.webservice.client.IWebBusinessCallBack;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class WebDispatchController extends k implements IWebBusinessCallBack {

    @NotNull
    public static final a h = null;

    @Nullable
    private Boolean a;
    private boolean b;

    @Nullable
    private List<String> c;

    @Nullable
    private List<String> d;

    @NotNull
    private final List<com.yy.hiyo.app.web.grace.a> f;

    @NotNull
    private final j g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {
        public b() {
        }
    }

    static {
        h = new a(null);
    }

    public WebDispatchController(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        super(r3);
        this.f = r.g(new com.yy.hiyo.app.web.grace.a[]{new c(), new e(), new AJaxResGetter(), new d()});
        this.g = kotlin.k.b(new WebDispatchController$mBusinessHandlerCallback$2(this));
    }

    private final boolean AO(WebResourceRequest r7) {
        if (r7 != null) goto L6;
        return false;
    L6:
        if (Build.VERSION.SDK_INT >= 24) goto L8;
    L44:
        return false;
    L8:
        if (com.hiyo.webviewx.internal.interception.b.a(r7) == false) goto L10;
        return false;
    L10:
        Uri r1 = r7.getUrl();
        String r2 = "";
        if (r1 == null) goto L14;
        String r3 = r1.getHost();
        if (r3 == null) goto L14;
    L15:
        Uri r4 = r7.getUrl();
        if (r4 == null) goto L21;
        String r5 = r4.getPath();
        if (r5 == null) goto L21;
        r2 = r5;
    L21:
        String r6 = r3 + r2;
        List<String> r8 = this.c;
        if (r8 != null) goto L24;
        r8 = r.m();
    L24:
        Iterator<String> r9 = r8.iterator();
    L26:
        if (r9.hasNext() == false) goto L30;
        if (h.P(r6, r9.next(), false, 2, null) == false) goto L26;
        return false;
    L30:
        Uri r10 = r7.getUrl();
        if (r10 == null) goto L33;
        String r11 = r10.toString();
    L35:
        if (p1.n("GET", r7.getMethod()) == false) goto L44;
        if (r11 != null) goto L39;
    L41:
        boolean r12 = false;
    L42:
        if (r12 == false) goto L44;
        return true;
    L39:
        if (h.P(r11, "http", false, 2, null) != true) goto L41;
        r12 = true;
        goto L42
    L33:
        r11 = null;
    L14:
        r3 = "";
        goto L15
    }

    private final boolean BO() {
        if (this.a != null) goto L25;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH);
        List<String> r2 = null;
        if ((r0 instanceof GrowthConfig) == false) goto L7;
        GrowthConfig r1 = (GrowthConfig) r0;
    L8:
        if (r1 == null) goto L12;
        GrowthConfig.a r3 = r1.a;
        if (r3 == null) goto L12;
        Boolean r4 = Boolean.valueOf(r3.a);
    L13:
        this.a = r4;
        if (r1 == null) goto L18;
        GrowthConfig.a r5 = r1.a;
        if (r5 == null) goto L18;
        List<String> r6 = r5.c;
    L19:
        this.c = r6;
        if (r1 == null) goto L24;
        GrowthConfig.a r7 = r1.a;
        if (r7 == null) goto L24;
        r2 = r7.e;
    L24:
        this.d = r2;
    L18:
        r6 = null;
    L12:
        r4 = null;
        goto L13
    L7:
        r1 = null;
    L25:
        Boolean r8 = this.a;
        if (r8 != null) goto L30;
        return false;
    L30:
        return r8.booleanValue();
    }

    private final void CO(IWebBusinessHandler r2) {
        r2.removeWebViewListener(xO());
    }

    public static final /* synthetic */ List tO(WebDispatchController r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean uO(WebDispatchController r0, String r1) {
        return r0.zO(r1);
    }

    public static final /* synthetic */ boolean vO(WebDispatchController r0, WebResourceRequest r1) {
        return r0.AO(r1);
    }

    private final void wO(IWebBusinessHandler r2) {
        r2.addWebViewListener(xO());
    }

    private final WebBusinessHandlerCallback xO() {
        return (WebBusinessHandlerCallback) this.g.getValue();
    }

    private final boolean zO(String r8) {
        Object r3 = null;
        if (h.y(r8, ".mp4", false, 2, null) == false) goto L5;
        return true;
    L5:
        List<String> r0 = this.d;
        if (r0 == null) goto L14;
        Iterator<T> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L13;
        Object r5 = r1.next();
        if (h.y(r8, (String) r5, false, 2, null) == false) goto L9;
        r3 = r5;
    L13:
        r3 = (String) r3;
    L14:
        if (r3 == null) goto L20;
        return true;
    L20:
        return false;
    }

    @Override // com.yy.framework.core.b
    @NotNull
    public Object handleMessageSync(@Nullable Message r3) {
        if (r3 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        if (r4 == false) goto L14;
        if (Build.VERSION.SDK_INT < 24) goto L12;
        yO();
        goto L14
    L12:
        com.yy.base.logger.m.l("WebDispatchController", "init ignore, version is lower than lollipop", new Object[0]);
    L14:
        return Boolean.valueOf(this.b);
    L5:
        if (r3.what != com.yy.hiyo.main.msg.a.P) goto L7;
        r4 = true;
        goto L8
    }

    @Override // com.yy.webservice.client.IWebBusinessCallBack
    public void onWebBusinessCreated(@Nullable IWebBusinessHandler r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onWebBusinessCreated class: ");
        if (r4 == null) goto L5;
        String r1 = r4.getClass().getSimpleName();
    L6:
        r0.append(r1);
        com.yy.base.logger.m.b("WebDispatchController", r0.toString(), new Object[0]);
        if (r4 == null) goto L10;
        wO(r4);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.webservice.client.IWebBusinessCallBack
    public void onWebBusinessDestroyed(@Nullable IWebBusinessHandler r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onWebBusinessDestroyed class: ");
        if (r4 == null) goto L5;
        String r1 = r4.getClass().getSimpleName();
    L6:
        r0.append(r1);
        com.yy.base.logger.m.b("WebDispatchController", r0.toString(), new Object[0]);
        if (r4 == null) goto L10;
        CO(r4);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void yO() {
        if (BO() == true) goto L7;
        com.yy.base.logger.m.l("WebDispatchController", "initIfNeed ignore, is not switch on", new Object[0]);
        return;
    L7:
        if (this.b == false) goto L10;
        com.yy.base.logger.m.l("WebDispatchController", "initIfNeed ignore, has inited", new Object[0]);
        return;
    L10:
        this.b = true;
        h0 r0 = (h0) getServiceManager().U(h0.class);
        if (r0 != null) goto L13;
        return;
    L13:
        r0.Ze(this);
        com.yy.base.logger.m.l("WebDispatchController", "initIfNeed register web business", new Object[0]);
    }
}
