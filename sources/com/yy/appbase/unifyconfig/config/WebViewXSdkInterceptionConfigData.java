package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class WebViewXSdkInterceptionConfigData {

    @NotNull
    private final List<String> blackList;
    private final boolean enable;
    private final boolean enableCORS;
    private final boolean enableCache;
    private final boolean enableRefreshWebView;
    private final int hostErrorThreshold;
    private final boolean injectScript;

    @NotNull
    private final String networkLib;

    @NotNull
    private final List<String> pageUrlBlackList;

    @NotNull
    private final List<String> pageUrlWhiteList;
    private final long requestTimeout;

    @NotNull
    private final List<String> whiteList;

    public WebViewXSdkInterceptionConfigData() {
        this(false, null, null, false, false, 0, null, 0, false, null, null, false, 4095, null);
    }

    public WebViewXSdkInterceptionConfigData(boolean r2, @NotNull List<String> r3, @NotNull List<String> r4, boolean r5, boolean r6, long r7, @NotNull String r9, int r10, boolean r11, @NotNull List<String> r12, @NotNull List<String> r13, boolean r14) {
        Intrinsics.checkNotNullParameter(r3, "whiteList");
        Intrinsics.checkNotNullParameter(r4, "blackList");
        Intrinsics.checkNotNullParameter(r9, "networkLib");
        Intrinsics.checkNotNullParameter(r12, "pageUrlWhiteList");
        Intrinsics.checkNotNullParameter(r13, "pageUrlBlackList");
        this.enable = r2;
        this.whiteList = r3;
        this.blackList = r4;
        this.enableCache = r5;
        this.enableRefreshWebView = r6;
        this.requestTimeout = r7;
        this.networkLib = r9;
        this.hostErrorThreshold = r10;
        this.injectScript = r11;
        this.pageUrlWhiteList = r12;
        this.pageUrlBlackList = r13;
        this.enableCORS = r14;
    }

    public /* synthetic */ WebViewXSdkInterceptionConfigData(boolean r15, List r16, List r17, boolean r18, boolean r19, long r20, String r22, int r23, boolean r24, List r25, List r26, boolean r27, int r28, DefaultConstructorMarker r29) {
        boolean r2 = false;
        if ((r28 & 1) == 0) goto L5;
        boolean r1 = false;
    L7:
        if ((r28 & 2) == 0) goto L9;
        List r3 = kotlin.collections.r.m();
    L11:
        if ((r28 & 4) == 0) goto L13;
        List r4 = kotlin.collections.r.m();
    L14:
        boolean r6 = true;
        if ((r28 & 8) == 0) goto L17;
        boolean r5 = true;
    L19:
        if ((r28 & 16) == 0) goto L21;
        boolean r7 = true;
    L23:
        if ((r28 & 32) == 0) goto L25;
        long r8 = -1;
    L27:
        if ((r28 & 64) == 0) goto L29;
        String r10 = "";
    L31:
        if ((r28 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r11 = 10;
    L35:
        if ((r28 & 256) != 0) goto L39;
        r6 = r24;
    L39:
        if ((r28 & 512) == 0) goto L41;
        List r12 = kotlin.collections.r.m();
    L43:
        if ((r28 & Segment.SHARE_MINIMUM) == 0) goto L45;
        List r13 = kotlin.collections.r.m();
    L47:
        if ((r28 & 2048) != 0) goto L50;
        r2 = r27;
    L50:
        this(r1, r3, r4, r5, r7, r8, r10, r11, r6, r12, r13, r2);
        return;
    L45:
        r13 = r26;
        goto L47
    L41:
        r12 = r25;
        goto L43
    L33:
        r11 = r23;
        goto L35
    L29:
        r10 = r22;
        goto L31
    L25:
        r8 = r20;
        goto L27
    L21:
        r7 = r19;
        goto L23
    L17:
        r5 = r18;
        goto L19
    L13:
        r4 = r17;
        goto L14
    L9:
        r3 = r16;
        goto L11
    L5:
        r1 = r15;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebViewXSdkInterceptionConfigData copy$default(WebViewXSdkInterceptionConfigData r14, boolean r15, List r16, List r17, boolean r18, boolean r19, long r20, String r22, int r23, boolean r24, List r25, List r26, boolean r27, int r28, Object r29) {
        if ((r28 & 1) == 0) goto L5;
        boolean r2 = r14.enable;
    L7:
        if ((r28 & 2) == 0) goto L9;
        List r3 = r14.whiteList;
    L11:
        if ((r28 & 4) == 0) goto L13;
        List r4 = r14.blackList;
    L15:
        if ((r28 & 8) == 0) goto L17;
        boolean r5 = r14.enableCache;
    L19:
        if ((r28 & 16) == 0) goto L21;
        boolean r6 = r14.enableRefreshWebView;
    L23:
        if ((r28 & 32) == 0) goto L25;
        long r7 = r14.requestTimeout;
    L27:
        if ((r28 & 64) == 0) goto L29;
        String r9 = r14.networkLib;
    L31:
        if ((r28 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r10 = r14.hostErrorThreshold;
    L35:
        if ((r28 & 256) == 0) goto L37;
        boolean r11 = r14.injectScript;
    L39:
        if ((r28 & 512) == 0) goto L41;
        List r12 = r14.pageUrlWhiteList;
    L43:
        if ((r28 & Segment.SHARE_MINIMUM) == 0) goto L45;
        List r13 = r14.pageUrlBlackList;
    L47:
        if ((r28 & 2048) == 0) goto L49;
        boolean r1 = r14.enableCORS;
    L51:
        return r14.copy(r2, r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r1);
    L49:
        r1 = r27;
        goto L51
    L45:
        r13 = r26;
        goto L47
    L41:
        r12 = r25;
        goto L43
    L37:
        r11 = r24;
        goto L39
    L33:
        r10 = r23;
        goto L35
    L29:
        r9 = r22;
        goto L31
    L25:
        r7 = r20;
        goto L27
    L21:
        r6 = r19;
        goto L23
    L17:
        r5 = r18;
        goto L19
    L13:
        r4 = r17;
        goto L15
    L9:
        r3 = r16;
        goto L11
    L5:
        r2 = r15;
        goto L7
    }

    public final boolean component1() {
        return this.enable;
    }

    @NotNull
    public final List<String> component10() {
        return this.pageUrlWhiteList;
    }

    @NotNull
    public final List<String> component11() {
        return this.pageUrlBlackList;
    }

    public final boolean component12() {
        return this.enableCORS;
    }

    @NotNull
    public final List<String> component2() {
        return this.whiteList;
    }

    @NotNull
    public final List<String> component3() {
        return this.blackList;
    }

    public final boolean component4() {
        return this.enableCache;
    }

    public final boolean component5() {
        return this.enableRefreshWebView;
    }

    public final long component6() {
        return this.requestTimeout;
    }

    @NotNull
    public final String component7() {
        return this.networkLib;
    }

    public final int component8() {
        return this.hostErrorThreshold;
    }

    public final boolean component9() {
        return this.injectScript;
    }

    @NotNull
    public final WebViewXSdkInterceptionConfigData copy(boolean r16, @NotNull List<String> r17, @NotNull List<String> r18, boolean r19, boolean r20, long r21, @NotNull String r23, int r24, boolean r25, @NotNull List<String> r26, @NotNull List<String> r27, boolean r28) {
        Intrinsics.checkNotNullParameter(r17, "whiteList");
        Intrinsics.checkNotNullParameter(r18, "blackList");
        Intrinsics.checkNotNullParameter(r23, "networkLib");
        Intrinsics.checkNotNullParameter(r26, "pageUrlWhiteList");
        Intrinsics.checkNotNullParameter(r27, "pageUrlBlackList");
        return new WebViewXSdkInterceptionConfigData(r16, r17, r18, r19, r20, r21, r23, r24, r25, r26, r27, r28);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof WebViewXSdkInterceptionConfigData) == true) goto L8;
        return false;
    L8:
        WebViewXSdkInterceptionConfigData r9 = (WebViewXSdkInterceptionConfigData) r8;
        if (this.enable == r9.enable) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.whiteList, r9.whiteList) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.blackList, r9.blackList) == true) goto L18;
        return false;
    L18:
        if (this.enableCache == r9.enableCache) goto L21;
        return false;
    L21:
        if (this.enableRefreshWebView == r9.enableRefreshWebView) goto L24;
        return false;
    L24:
        if (this.requestTimeout == r9.requestTimeout) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.networkLib, r9.networkLib) == true) goto L30;
        return false;
    L30:
        if (this.hostErrorThreshold == r9.hostErrorThreshold) goto L33;
        return false;
    L33:
        if (this.injectScript == r9.injectScript) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.pageUrlWhiteList, r9.pageUrlWhiteList) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.pageUrlBlackList, r9.pageUrlBlackList) == true) goto L42;
        return false;
    L42:
        if (this.enableCORS == r9.enableCORS) goto L44;
        return false;
    L44:
        return true;
    }

    @NotNull
    public final List<String> getBlackList() {
        return this.blackList;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableCORS() {
        return this.enableCORS;
    }

    public final boolean getEnableCache() {
        return this.enableCache;
    }

    public final boolean getEnableRefreshWebView() {
        return this.enableRefreshWebView;
    }

    public final int getHostErrorThreshold() {
        return this.hostErrorThreshold;
    }

    public final boolean getInjectScript() {
        return this.injectScript;
    }

    @NotNull
    public final String getNetworkLib() {
        return this.networkLib;
    }

    @NotNull
    public final List<String> getPageUrlBlackList() {
        return this.pageUrlBlackList;
    }

    @NotNull
    public final List<String> getPageUrlWhiteList() {
        return this.pageUrlWhiteList;
    }

    public final long getRequestTimeout() {
        return this.requestTimeout;
    }

    @NotNull
    public final List<String> getWhiteList() {
        return this.whiteList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    public int hashCode() {
        boolean r0 = this.enable;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = ((((r2 * 31) + this.whiteList.hashCode()) * 31) + this.blackList.hashCode()) * 31;
        boolean r4 = this.enableCache;
        ?? r5 = r4;
        if (r4 == false) goto L8;
        r5 = 1;
    L8:
        int r6 = (r3 + r5) * 31;
        boolean r7 = this.enableRefreshWebView;
        ?? r8 = r7;
        if (r7 == false) goto L11;
        r8 = 1;
    L11:
        int r9 = (((((((r6 + r8) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.requestTimeout)) * 31) + this.networkLib.hashCode()) * 31) + this.hostErrorThreshold) * 31;
        boolean r10 = this.injectScript;
        ?? r11 = r10;
        if (r10 == false) goto L14;
        r11 = 1;
    L14:
        int r12 = (((((r9 + r11) * 31) + this.pageUrlWhiteList.hashCode()) * 31) + this.pageUrlBlackList.hashCode()) * 31;
        boolean r13 = this.enableCORS;
        if (r13 == true) goto L19;
        r1 = r13;
    L19:
        return r12 + r1;
    }

    @NotNull
    public String toString() {
        return "WebViewXSdkInterceptionConfigData(enable=" + this.enable + ", whiteList=" + this.whiteList + ", blackList=" + this.blackList + ", enableCache=" + this.enableCache + ", enableRefreshWebView=" + this.enableRefreshWebView + ", requestTimeout=" + this.requestTimeout + ", networkLib=" + this.networkLib + ", hostErrorThreshold=" + this.hostErrorThreshold + ", injectScript=" + this.injectScript + ", pageUrlWhiteList=" + this.pageUrlWhiteList + ", pageUrlBlackList=" + this.pageUrlBlackList + ", enableCORS=" + this.enableCORS + ')';
    }
}
