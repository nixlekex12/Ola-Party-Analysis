package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class WebViewXSdkConfigData {

    @NotNull
    public static final a Companion = null;
    private final boolean enable;
    private final boolean enableHandleRenderProcessGone;
    private final boolean enableReportRenderProcessUnresponsive;
    private final boolean enableReuse;

    @Nullable
    private final WebViewXSdkInterceptionConfigData interception;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final WebViewXSdkConfigData a() {
            String r0 = com.yy.base.utils.d1.p("key_webviewx_config", "");
            Intrinsics.checkNotNullExpressionValue(r0, "configDataStr");
            if (r0.length() <= 0) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L8;
            WebViewXSdkConfigData r2 = (WebViewXSdkConfigData) com.yy.base.utils.json.a.j(r0, WebViewXSdkConfigData.class);
        L9:
            if (r2 != null) goto L12;
            WebViewXSdkInterceptionConfigData r19 = new WebViewXSdkInterceptionConfigData(false, null, null, false, false, 0, null, 0, false, null, null, false, 4095, null);
            return new WebViewXSdkConfigData(false, r19, false, false, false, 28, null);
        L12:
            return r2;
        L8:
            r2 = null;
            goto L9
        L5:
            r1 = false;
            goto L6
        }
    }

    static {
        Companion = new a(null);
    }

    public WebViewXSdkConfigData(boolean r1, @Nullable WebViewXSdkInterceptionConfigData r2, boolean r3, boolean r4, boolean r5) {
        this.enable = r1;
        this.interception = r2;
        this.enableHandleRenderProcessGone = r3;
        this.enableReuse = r4;
        this.enableReportRenderProcessUnresponsive = r5;
    }

    public /* synthetic */ WebViewXSdkConfigData(boolean r8, WebViewXSdkInterceptionConfigData r9, boolean r10, boolean r11, boolean r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 4) == 0) goto L5;
        boolean r4 = false;
    L7:
        if ((r13 & 8) == 0) goto L9;
        boolean r5 = false;
    L11:
        if ((r13 & 16) == 0) goto L13;
        boolean r6 = false;
    L14:
        this(r8, r9, r4, r5, r6);
        return;
    L13:
        r6 = r12;
        goto L14
    L9:
        r5 = r11;
        goto L11
    L5:
        r4 = r10;
        goto L7
    }

    public static /* synthetic */ WebViewXSdkConfigData copy$default(WebViewXSdkConfigData r3, boolean r4, WebViewXSdkInterceptionConfigData r5, boolean r6, boolean r7, boolean r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.enable;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = r3.interception;
    L8:
        WebViewXSdkInterceptionConfigData r11 = r5;
        if ((r9 & 4) == 0) goto L11;
        r6 = r3.enableHandleRenderProcessGone;
    L11:
        boolean r0 = r6;
        if ((r9 & 8) == 0) goto L14;
        r7 = r3.enableReuse;
    L14:
        boolean r1 = r7;
        if ((r9 & 16) == 0) goto L17;
        r8 = r3.enableReportRenderProcessUnresponsive;
    L17:
        boolean r12 = r4;
        return r3.copy(r12, r11, r0, r1, r8);
    }

    @JvmStatic
    @NotNull
    public static final WebViewXSdkConfigData loadFromCache() {
        return Companion.a();
    }

    public final boolean component1() {
        return this.enable;
    }

    @Nullable
    public final WebViewXSdkInterceptionConfigData component2() {
        return this.interception;
    }

    public final boolean component3() {
        return this.enableHandleRenderProcessGone;
    }

    public final boolean component4() {
        return this.enableReuse;
    }

    public final boolean component5() {
        return this.enableReportRenderProcessUnresponsive;
    }

    @NotNull
    public final WebViewXSdkConfigData copy(boolean r8, @Nullable WebViewXSdkInterceptionConfigData r9, boolean r10, boolean r11, boolean r12) {
        return new WebViewXSdkConfigData(r8, r9, r10, r11, r12);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof WebViewXSdkConfigData) == true) goto L8;
        return false;
    L8:
        WebViewXSdkConfigData r6 = (WebViewXSdkConfigData) r5;
        if (this.enable == r6.enable) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.interception, r6.interception) == true) goto L15;
        return false;
    L15:
        if (this.enableHandleRenderProcessGone == r6.enableHandleRenderProcessGone) goto L18;
        return false;
    L18:
        if (this.enableReuse == r6.enableReuse) goto L21;
        return false;
    L21:
        if (this.enableReportRenderProcessUnresponsive == r6.enableReportRenderProcessUnresponsive) goto L23;
        return false;
    L23:
        return true;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableHandleRenderProcessGone() {
        return this.enableHandleRenderProcessGone;
    }

    public final boolean getEnableReportRenderProcessUnresponsive() {
        return this.enableReportRenderProcessUnresponsive;
    }

    public final boolean getEnableReuse() {
        return this.enableReuse;
    }

    @Nullable
    public final WebViewXSdkInterceptionConfigData getInterception() {
        return this.interception;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        boolean r0 = this.enable;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        WebViewXSdkInterceptionConfigData r4 = this.interception;
        if (r4 != null) goto L8;
        int r5 = 0;
    L9:
        int r6 = (r3 + r5) * 31;
        boolean r7 = this.enableHandleRenderProcessGone;
        ?? r8 = r7;
        if (r7 == false) goto L12;
        r8 = 1;
    L12:
        int r9 = (r6 + r8) * 31;
        boolean r10 = this.enableReuse;
        ?? r11 = r10;
        if (r10 == false) goto L15;
        r11 = 1;
    L15:
        int r12 = (r9 + r11) * 31;
        boolean r13 = this.enableReportRenderProcessUnresponsive;
        if (r13 == true) goto L20;
        r1 = r13;
    L20:
        return r12 + r1;
    L8:
        r5 = r4.hashCode();
        goto L9
    }

    @NotNull
    public String toString() {
        return "WebViewXSdkConfigData(enable=" + this.enable + ", interception=" + this.interception + ", enableHandleRenderProcessGone=" + this.enableHandleRenderProcessGone + ", enableReuse=" + this.enableReuse + ", enableReportRenderProcessUnresponsive=" + this.enableReportRenderProcessUnresponsive + ')';
    }
}
