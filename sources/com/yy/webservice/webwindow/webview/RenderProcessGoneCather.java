package com.yy.webservice.webwindow.webview;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.applovin.impl.adview.f0;
import com.applovin.impl.sdk.d2;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.v1;
import com.yy.framework.core.e;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RenderProcessGoneCather {

    @NotNull
    public static final Companion Companion = null;
    private static long lastCallTime;

    @NotNull
    private static final Map<String, Long> recordMap = null;
    private int maxRetryCount;
    private int retryCount;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private final void reportRenderGoneCatchSuccess(String r4) {
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.h("perftype", "webviewRenderGoneCatchSuccess");
            r0.h("sfieldthree", r4);
            v1 r5 = v1.a;
            Context r1 = g.b;
            Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");
            PackageInfo r6 = r5.a(r1);
            if (r6 == null) goto L5;
            r0.h("sfieldfour", r6.packageName);
            r0.h("sfieldfive", r6.versionName);
        L5:
            i.M(r0);
        }

        @JvmStatic
        public final void callGetHiIdJsEvent(@Nullable String r11) {
            if (r11 != null) goto L4;
            return;
        L4:
            int r0 = h.h0(r11, "?", 0, false, 6, null);
            boolean r1 = false;
            if (r0 <= 0) goto L7;
            String r2 = r11.substring(0, r0);
            Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String…ing(startIndex, endIndex)");
        L8:
            Long r3 = (Long) RenderProcessGoneCather.access$getRecordMap$cp().get(r2);
            if (r3 == null) goto L11;
            long r4 = r3.longValue();
        L12:
            long r5 = System.currentTimeMillis();
            StringBuilder r6 = new StringBuilder();
            r6.append("callGetHiIdJsEvent reloadTimeMillis: ");
            r6.append(r4);
            r6.append(", curTimeMillis: ");
            r6.append(r5);
            r6.append(", curTimeMillis > reloadTimeMillis: ");
            if (r5 <= r4) goto L15;
            boolean r8 = true;
        L16:
            r6.append(r8);
            m.b("RenderProcessGoneCather", r6.toString(), new Object[0]);
            if (1 <= r4) goto L19;
        L21:
            if (r1 == false) goto L23;
            reportRenderGoneCatchSuccess(r11);
        L23:
            RenderProcessGoneCather.access$getRecordMap$cp().remove(r2);
            return;
        L19:
            if (r4 >= r5) goto L21;
            r1 = true;
            goto L21
        L15:
            r8 = false;
            goto L16
        L11:
            r4 = 0;
            goto L12
        L7:
            r2 = r11;
            goto L8
        }

        public final boolean hasCalledRecently() {
            long r0 = System.currentTimeMillis();
            if ((r0 - RenderProcessGoneCather.access$getLastCallTime$cp()) >= 100) goto L6;
            return true;
        L6:
            RenderProcessGoneCather.access$setLastCallTime$cp(r0);
            return false;
        }

        public final void recordData(@Nullable String r7) {
            if (r7 == null) goto L8;
            int r0 = h.h0(r7, "?", 0, false, 6, null);
            if (r0 <= 0) goto L6;
            r7 = r7.substring(0, r0);
            Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String…ing(startIndex, endIndex)");
        L6:
            RenderProcessGoneCather.access$getRecordMap$cp().put(r7, Long.valueOf(System.currentTimeMillis()));
            return;
        }
    }

    static {
        Companion = new Companion(null);
        recordMap = new LinkedHashMap();
    }

    public RenderProcessGoneCather() {
        this.maxRetryCount = d1.l("webview_renderprocess_gone_retry_count", 3);
    }

    public static /* synthetic */ void a(WebView r0, String r1) {
        onRenderProcessGone$lambda$1(r0, r1);
    }

    public static final /* synthetic */ long access$getLastCallTime$cp() {
        return lastCallTime;
    }

    public static final /* synthetic */ Map access$getRecordMap$cp() {
        return recordMap;
    }

    public static final /* synthetic */ void access$setLastCallTime$cp(long r0) {
        lastCallTime = r0;
    }

    public static /* synthetic */ void b(WebView r0, String r1) {
        onRenderProcessGone$lambda$0(r0, r1);
    }

    @JvmStatic
    public static final void callGetHiIdJsEvent(@Nullable String r1) {
        Companion.callGetHiIdJsEvent(r1);
    }

    private static final void onRenderProcessGone$lambda$0(WebView r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "$view");
        if (r1.isAttachedToWindow() == true) goto L5;
        return;
    L5:
        if (r1.getUrl() == null) goto L9;
        Companion.recordData(r2);
        r1.reload();
        return;
    }

    private static final void onRenderProcessGone$lambda$1(WebView r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "$view");
        if (r1.isAttachedToWindow() == true) goto L5;
        return;
    L5:
        if (r1.getUrl() == null) goto L9;
        Companion.recordData(r2);
        r1.reload();
        return;
    }

    private final void reportRenderGone(RenderProcessGoneDetail r4, String r5, String r6, boolean r7) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "webviewRenderGone");
        r0.h("sfieldtwo", r6);
        r0.h("sfieldthree", r5);
        v1 r8 = v1.a;
        Context r9 = g.b;
        Intrinsics.checkNotNullExpressionValue(r9, "sApplicationContext");
        PackageInfo r10 = r8.a(r9);
        if (r10 == null) goto L5;
        r0.h("sfieldfour", r10.packageName);
        r0.h("sfieldfive", r10.versionName);
    L5:
        if (r4 != null) goto L7;
    L9:
        i.M(r0);
        return;
    L7:
        if (Build.VERSION.SDK_INT < 26) goto L9;
        r0.f("ifield", f0.a(r4) ? 1 : 0);
        r0.f("ifieldtwo", d2.a(r4));
        r0.f("ifieldthree", r7 ? 1 : 0);
        r0.f("ifieldfour", Companion.hasCalledRecently() ? 1 : 0);
        goto L9
    }

    public final boolean onRenderProcessGone(@NotNull final WebView r10, @NotNull RenderProcessGoneDetail r11) {
        Intrinsics.checkNotNullParameter(r10, "view");
        Intrinsics.checkNotNullParameter(r11, "detail");
        final String r0 = r10.getUrl();
        String r1 = r10.getOriginalUrl();
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        String r12 = p1.o("webview render process is crash ,url: %s, mOriginUrl: %s", new Object[]{r10.getUrl(), r10.getOriginalUrl()});
        boolean r2 = false;
    L19:
        m.d("RenderProcessGoneCather", r12, new Object[0]);
        reportRenderGone(r11, r0, r1, r2);
        return r2;
    L5:
        if (this.retryCount < this.maxRetryCount) goto L7;
        r2 = false;
    L8:
        if (r2 == false) goto L17;
        this.retryCount++;
        if (f0.a(r11) == true) goto L12;
        y r6 = y.a(e.o);
        r6.b = 15;
        z.i().l(r6);
        u.X(new b(r10, r0), 1000);
        goto L17
    L12:
        if (com.yy.base.utils.g.e() == true) goto L15;
        u.W(new a(r10, r0));
        goto L17
    L15:
        throw new RuntimeException("webview render process is crash didCrash: " + f0.a(r11) + ", rendererPriorityAtExit:" + d2.a(r11) + " ,url: " + r0 + ", mOriginUrl: " + r1 + ", retryCount: " + this.retryCount + ", isCatchCrash: " + r2);
    L17:
        r12 = p1.o("webview render process is crash didCrash: %b, rendererPriorityAtExit:%d ,url: %s, mOriginUrl: %s, retryCount: %d, isCatchCrash: %b", new Object[]{Boolean.valueOf(f0.a(r11)), Integer.valueOf(d2.a(r11)), r10.getUrl(), r10.getOriginalUrl(), Integer.valueOf(this.retryCount), Boolean.valueOf(r2)});
        goto L19
    L7:
        r2 = d1.g("webview_renderprocess_gone_catch", true);
        goto L8
    }
}
