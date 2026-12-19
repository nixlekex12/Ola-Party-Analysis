package com.bytedance.sdk.component.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.webkit.internal.l;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.rCZ;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SSWebView extends FrameLayout {
    private static vG Gp;
    private Jd CvL;
    private com.bytedance.sdk.component.widget.pvs IP;
    private boolean Jd;
    private com.bytedance.sdk.component.widget.pvs.InterfaceC0222pvs Ju;
    private long Mxy;
    private float NB;
    private AttributeSet OT;
    private boolean Wyp;
    private AtomicBoolean ZhG;
    private long ae;
    private List<String> bNS;
    private float cR;
    private AtomicBoolean dX;
    private AtomicBoolean dyT;
    private long gA;
    private String icD;
    private View kj;
    private float mnm;
    private Context ny;
    private com.bytedance.sdk.component.widget.icD.pvs pvs;
    private volatile WebView qh;
    private rCZ rCZ;
    private float sUS;
    private long so;
    private icD uc;
    private float vA;
    private JSONObject vG;
    private long yiw;
    private int zM;

    public interface Jd {
    }

    public interface icD {
    }

    public static class pvs extends WebViewClient {
        public pvs() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(final WebView r3, RenderProcessGoneDetail r4) {
            if (Build.VERSION.SDK_INT < 26) goto L5;
            if (r3 == null) goto L10;
            r3.post(new AnonymousClass1(this, r3));
            return true;
        L10:
            return true;
        L5:
            return super.onRenderProcessGone(r3, r4);
        }
    }

    public interface vG {
        WebView createWebView(Context r1, AttributeSet r2, int r3);
    }

    public SSWebView(Context r2) {
        this(pvs(r2), false);
    }

    public SSWebView(Context r3, boolean r4) {
        super(pvs(r3));
        this.NB = 0.0f;
        this.sUS = 0.0f;
        this.yiw = 0;
        this.so = 0;
        this.Mxy = 0;
        this.Wyp = false;
        this.mnm = 20.0f;
        this.cR = 50.0f;
        this.ZhG = new AtomicBoolean();
        this.dyT = new AtomicBoolean();
        this.dX = new AtomicBoolean();
        this.ny = r3;
        if (r4 == false) goto L10;
        return;
    L10:
        this.qh = pvs(null, 0);     // Catch: Throwable -> L9
        icD();     // Catch: Throwable -> L9
    L7:
        icD(pvs(r3));
    }

    private void bNS() {
        if (this.qh != null) goto L8;
        return;
    L8:
        this.qh.removeJavascriptInterface("searchBoxJavaBridge_");     // Catch: Throwable -> L7
        this.qh.removeJavascriptInterface("accessibility");     // Catch: Throwable -> L7
        this.qh.removeJavascriptInterface("accessibilityTraversal");     // Catch: Throwable -> L7
        return;
    }

    private void icD(Context r1) {
        vG(r1);
        mnm();
        bNS();
    }

    private static boolean icD(View r3) {
        Class<?> r1 = r3.getClass().getClassLoader().loadClass("android.support.v4.view.ViewPager");     // Catch: Throwable -> L15
        if (r1 == null) goto L19;
        if (r1.isInstance(r3) == false) goto L19;
        return true;
    L19:
        Class<?> r2 = r3.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        if (r2.isInstance(r3) == false) goto L21;
        return true;
    L21:
        return false;
    L13:
        return false;
    L22:
        return false;
    }

    private void mnm() {
        WebSettings r0 = this.qh.getSettings();     // Catch: Throwable -> L6
        if (r0 == null) goto L9;
        r0.setSavePassword(false);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    private static Context pvs(Context r2) {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        return r2;
    L5:
        return r2.createConfigurationContext(new Configuration());
    }

    private WebView pvs(AttributeSet r3, int r4) {
        vG r0 = Gp;
        if (r0 != null) goto L5;
        if (r3 != null) goto L10;
        return new WebView(pvs(this.ny));
    L10:
        return new WebView(pvs(this.ny), r3);
    L5:
        return r0.createWebView(getContext(), r3, r4);
    }

    private void pvs(MotionEvent r10) {
        if (this.Jd == true) goto L5;
        return;
    L5:
        if (this.pvs != null) goto L7;
        return;
    L7:
        if (this.icD == null) goto L9;
    L10:
        if (r10 == null) goto L41;
        int r0 = r10.getAction();     // Catch: Throwable -> L31
        if (r0 != 0) goto L15;
        this.NB = r10.getRawX();     // Catch: Throwable -> L31
        this.sUS = r10.getRawY();     // Catch: Throwable -> L31
        this.yiw = System.currentTimeMillis();     // Catch: Throwable -> L31
        this.vG = new JSONObject();     // Catch: Throwable -> L31
        if (this.qh == null) goto L40;
        this.ae = this.yiw;     // Catch: Throwable -> L31
        return;
    L40:
        return;
    L15:
        if (r0 != 1) goto L17;
    L19:
        this.vG.put("start_x", String.valueOf(this.NB));     // Catch: Throwable -> L31
        this.vG.put("start_y", String.valueOf(this.sUS));     // Catch: Throwable -> L31
        this.vG.put("offset_x", String.valueOf(r10.getRawX() - this.NB));     // Catch: Throwable -> L31
        this.vG.put("offset_y", String.valueOf(r10.getRawY() - this.sUS));     // Catch: Throwable -> L31
        this.vG.put(RemoteMessageConst.Notification.URL, String.valueOf(getUrl()));     // Catch: Throwable -> L31
        this.vG.put(RemoteMessageConst.Notification.TAG, "");     // Catch: Throwable -> L31
        this.so = System.currentTimeMillis();     // Catch: Throwable -> L31
        if (this.qh == null) goto L22;
        this.gA = this.so;     // Catch: Throwable -> L31
    L22:
        this.vG.put("down_time", this.yiw);     // Catch: Throwable -> L31
        this.vG.put("up_time", this.so);     // Catch: Throwable -> L31
        if (com.bytedance.sdk.component.widget.pvs.pvs.pvs().icD() == null) goto L37;
        long r1 = this.Mxy;     // Catch: Throwable -> L31
        long r2 = this.yiw;     // Catch: Throwable -> L31
        if (r1 == r2) goto L38;
        this.Mxy = r2;     // Catch: Throwable -> L31
        com.bytedance.sdk.component.widget.pvs.pvs.pvs().icD().pvs(this.pvs, this.icD, "in_web_click", this.vG, this.so - this.yiw);     // Catch: Throwable -> L31
        return;
    L38:
        return;
    L37:
        return;
    L17:
        if (r0 == 3) goto L19;
        return;
    L42:
        return;
    L41:
        return;
    L9:
        if (this.vG != null) goto L10;
    }

    public static void setDataDirectorySuffix(String r2) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        l.a(r2);
        return;
    }

    private void setJavaScriptEnabled(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        WebSettings r0 = this.qh.getSettings();     // Catch: Throwable -> L14
        if (r0 != null) goto L9;
        return;
    L9:
        if (Uri.parse(r3).getScheme().equals("file") == false) goto L12;
        r0.setJavaScriptEnabled(false);     // Catch: Throwable -> L14
        return;
    L12:
        r0.setJavaScriptEnabled(true);     // Catch: Throwable -> L14
        return;
    }

    public static void setWebViewProvider(vG r0) {
        Gp = r0;
    }

    private void vA() {
        if (this.rCZ != null) goto L5;
        this.dX.set(false);
        this.rCZ = new rCZ(getContext());
    L5:
        new AnonymousClass1(this);
        this.dX.set(true);
    }

    private static void vG(Context r0) {
    }

    private static boolean vG(View r3) {
        Class<?> r1 = r3.getClass().getClassLoader().loadClass("android.support.v4.view.ScrollingView");     // Catch: Throwable -> L15
        if (r1 == null) goto L19;
        if (r1.isInstance(r3) == false) goto L19;
        return true;
    L19:
        Class<?> r2 = r3.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        if (r2.isInstance(r3) == false) goto L21;
        return true;
    L21:
        return false;
    L13:
        return false;
    L22:
        return false;
    }

    public void IP() {
        this.qh.pauseTimers();     // Catch: Throwable -> L4
        return;
    }

    public void Jd() {
        this.qh.reload();     // Catch: Throwable -> L4
        return;
    }

    public void Ju() {
        this.qh.clearView();     // Catch: Throwable -> L4
        return;
    }

    public void Mxy() {
        if (this.qh == null) goto L6;
        this.qh.onResume();
        return;
    }

    public boolean NB() {
        if (this.qh != null) goto L8;
        return false;
    L8:
        return this.qh.canGoBack();
    L7:
        return false;
    }

    public void Wyp() {
        this.qh.clearHistory();     // Catch: Throwable -> L4
        return;
    }

    public void a_(String r2) {
        setJavaScriptEnabled(r2);     // Catch: Throwable -> L4
        this.qh.loadUrl(r2);     // Catch: Throwable -> L4
        return;
    }

    public void b_(String r2) {
        this.qh.removeJavascriptInterface(r2);     // Catch: Throwable -> L4
        return;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.qh != null) goto L8;
        return;
    L8:
        this.qh.computeScroll();     // Catch: Throwable -> L7
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r1) {
        return super.dispatchTouchEvent(r1);
    }

    public void g_() {
        this.qh = pvs(this.OT, 0);     // Catch: Throwable -> L4
        icD();     // Catch: Throwable -> L4
        icD(pvs(this.ny));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Ju.pvs("SSWebView.TAG", "initWebview: " + th.getMessage());
    }

    public View getArbitrageLoadingView() {
        return this.kj;
    }

    public int getContentHeight() {
        if (this.qh != null) goto L10;
        return 0;
    L10:
        return this.qh.getContentHeight();
    L8:
        return 1;
    }

    public long getLandingPageClickBegin() {
        return this.ae;
    }

    public long getLandingPageClickEnd() {
        return this.gA;
    }

    public com.bytedance.sdk.component.widget.icD.pvs getMaterialMeta() {
        return this.pvs;
    }

    public String getOriginalUrl() {
        if (this.qh != null) goto L16;
        return null;
    L16:
        String r0 = this.qh.getOriginalUrl();     // Catch: Throwable -> L15
        if (r0 != null) goto L8;
        return r0;
    L8:
        if (r0.startsWith("data:text/html") == false) goto L19;
        String r2 = this.qh.getUrl();     // Catch: Throwable -> L15
        if (r2 == null) goto L20;
        if (r2.startsWith("file://") == true) goto L14;
        return r0;
    L14:
        return r2;
    L20:
        return r0;
    L19:
        return r0;
    L15:
        return null;
    }

    public int getProgress() {
        if (this.qh != null) goto L10;
        return 0;
    L10:
        return this.qh.getProgress();
    L8:
        return 100;
    }

    @Override // android.view.View
    public /* bridge */ /* synthetic */ Object getTag() {
        return getTag();
    }

    @Override // android.view.View
    public String getTag() {
        return this.icD;
    }

    public String getUrl() {
        if (this.qh != null) goto L8;
        return null;
    L8:
        return this.qh.getUrl();
    L7:
        return null;
    }

    public String getUserAgentString() {
        if (this.qh != null) goto L8;
        return "";
    L8:
        return this.qh.getSettings().getUserAgentString();
    L7:
        return "";
    }

    public WebView getWebView() {
        return this.qh;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public void icD() {
        if (this.qh == null) goto L11;
        removeAllViews();
        setBackground(null);
        this.qh.setId(520093704);     // Catch: Throwable -> L8
    L6:
        addView(this.qh, new FrameLayout.LayoutParams(-1, -1));
        return;
    }

    public void kj() {
        if (this.qh != null) goto L8;
        return;
    L8:
        this.qh.destroy();     // Catch: Throwable -> L7
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ZhG.set(true);
        if (this.dyT.get() == true) goto L5;
        return;
    L5:
        if (this.dX.get() == true) goto L9;
        vA();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.ZhG.set(false);
    }

    @Override // android.view.ViewGroup
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onInterceptTouchEvent(MotionEvent r4) {
        pvs(r4);     // Catch: Throwable -> L12
        boolean r0 = super.onInterceptTouchEvent(r4);     // Catch: Throwable -> L12
        if (r4.getActionMasked() == 2) goto L7;
        if (r4.getActionMasked() == 0) goto L7;
    L11:
        return r0;
    L7:
        if (this.Wyp == false) goto L11;
        ViewParent r1 = pvs(this);     // Catch: Throwable -> L12
        if (r1 == null) goto L11;
        r1.requestDisallowInterceptTouchEvent(true);     // Catch: Throwable -> L12
    L13:
        return super.onInterceptTouchEvent(r4);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r1) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected ViewParent pvs(View r3) {
        ViewParent r4 = r3.getParent();
        if ((r4 instanceof AbsListView) == false) goto L5;
        return r4;
    L5:
        if ((r4 instanceof ScrollView) == false) goto L7;
        return r4;
    L7:
        if ((r4 instanceof HorizontalScrollView) == false) goto L10;
        return r4;
    L10:
        if ((r4 instanceof View) == false) goto L20;
        View r0 = (View) r4;
        if (icD(r0) == false) goto L14;
        return r4;
    L14:
        if (vG(r0) == false) goto L17;
        return r4;
    L17:
        return pvs(r0);
    L20:
        return r4;
    }

    @SuppressLint({"JavascriptInterface"})
    public void pvs(Object r2, String r3) {
        this.qh.addJavascriptInterface(r2, r3);     // Catch: Throwable -> L4
        return;
    }

    public void pvs(String r7, String r8, String r9, String r10, String r11) {
        setJavaScriptEnabled(r7);     // Catch: Throwable -> L4
        this.qh.loadDataWithBaseURL(r7, r8, r9, r10, r11);     // Catch: Throwable -> L4
        return;
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public void pvs(String r2, Map<String, String> r3) {
        setJavaScriptEnabled(r2);     // Catch: Throwable -> L4
        this.qh.loadUrl(r2, r3);     // Catch: Throwable -> L4
        return;
    }

    public void pvs(boolean r2) {
        this.qh.clearCache(r2);     // Catch: Throwable -> L4
        return;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void pvs(boolean r7, int r8, int r9, List<Integer> r10, int r11, List<String> r12) {
        if (r7 == true) goto L4;
        return;
    L4:
        if (this.qh != null) goto L6;
        return;
    L6:
        if ((this.qh instanceof PangleWebView) == false) goto L14;
        this.IP = new com.bytedance.sdk.component.widget.pvs(this.ny, r8, r9, r10, r11);
        this.bNS = r12;
        if (TextUtils.isEmpty(this.icD) == true) goto L10;
        this.IP.pvs(this.icD);
    L10:
        ((PangleWebView) this.qh).setArbitrageTouchListener(this.IP);
        this.Ju = this.IP.pvs();
        return;
    }

    public void pvs(boolean r2, View r3) {
        if (r2 == false) goto L9;
        this.kj = r3;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.getParent() != null) goto L11;
        addView(this.kj, new FrameLayout.LayoutParams(-1, -1));
        return;
    L11:
        return;
    }

    public void qh() {
        if (this.qh != null) goto L8;
        return;
    L8:
        this.qh.onPause();     // Catch: Throwable -> L7
        return;
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        this.qh.removeAllViews();     // Catch: Throwable -> L4
        return;
    }

    public void sUS() {
        this.qh.goBack();     // Catch: Throwable -> L4
        return;
    }

    public void setAllowFileAccess(boolean r2) {
        this.qh.getSettings().setAllowFileAccess(r2);     // Catch: Throwable -> L4
        return;
    }

    @Override // android.view.View
    public void setAlpha(float r2) {
        super.setAlpha(r2);     // Catch: Throwable -> L4
        this.qh.setAlpha(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setAppCacheEnabled(boolean r2) {
        this.qh.getSettings().setAppCacheEnabled(r2);     // Catch: Throwable -> L4
        return;
    }

    @Override // android.view.View
    public void setBackgroundColor(int r2) {
        this.qh.setBackgroundColor(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setBuiltInZoomControls(boolean r2) {
        this.qh.getSettings().setBuiltInZoomControls(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setCacheMode(int r2) {
        this.qh.getSettings().setCacheMode(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setCalculationMethod(int r1) {
        this.zM = r1;
    }

    public void setDatabaseEnabled(boolean r2) {
        this.qh.getSettings().setDatabaseEnabled(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setDeepShakeValue(float r1) {
        this.vA = r1;
    }

    public void setDefaultFontSize(int r2) {
        this.qh.getSettings().setDefaultFontSize(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setDefaultTextEncodingName(String r2) {
        this.qh.getSettings().setDefaultTextEncodingName(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setDisplayZoomControls(boolean r2) {
        this.qh.getSettings().setDisplayZoomControls(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setDomStorageEnabled(boolean r2) {
        this.qh.getSettings().setDomStorageEnabled(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setDownloadListener(DownloadListener r2) {
        this.qh.setDownloadListener(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setIsPreventTouchEvent(boolean r1) {
        this.Wyp = r1;
    }

    public void setJavaScriptCanOpenWindowsAutomatically(boolean r2) {
        this.qh.getSettings().setJavaScriptCanOpenWindowsAutomatically(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setJavaScriptEnabled(boolean r2) {
        this.qh.getSettings().setJavaScriptEnabled(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setLandingPage(boolean r1) {
        this.Jd = r1;
    }

    public void setLandingPageClickBegin(long r1) {
        this.ae = r1;
    }

    public void setLandingPageClickEnd(long r1) {
        this.gA = r1;
    }

    @Override // android.view.View
    public void setLayerType(int r2, Paint r3) {
        this.qh.setLayerType(r2, r3);     // Catch: Throwable -> L4
        return;
    }

    public void setLayoutAlgorithm(WebSettings.LayoutAlgorithm r2) {
        this.qh.getSettings().setLayoutAlgorithm(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setLoadWithOverviewMode(boolean r2) {
        this.qh.getSettings().setLoadWithOverviewMode(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setMaterialMeta(com.bytedance.sdk.component.widget.icD.pvs r1) {
        this.pvs = r1;
    }

    public void setMixedContentMode(int r2) {
        this.qh.getSettings().setMixedContentMode(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setNetworkAvailable(boolean r2) {
        this.qh.setNetworkAvailable(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setOnShakeListener(icD r1) {
        this.uc = r1;
    }

    @Override // android.view.View
    public void setOverScrollMode(int r2) {
        this.qh.setOverScrollMode(r2);     // Catch: Throwable -> L4
        super.setOverScrollMode(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setRecycler(boolean r2) {
        if (this.qh != null) goto L5;
        return;
    L5:
        if ((this.qh instanceof PangleWebView) == false) goto L9;
        ((PangleWebView) this.qh).setRecycler(r2);
        return;
    }

    public void setShakeValue(float r1) {
        this.mnm = r1;
    }

    public void setSupportZoom(boolean r2) {
        this.qh.getSettings().setSupportZoom(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setTag(String r2) {
        this.icD = r2;
        com.bytedance.sdk.component.widget.pvs r0 = this.IP;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void setTouchStateListener(Jd r1) {
        this.CvL = r1;
    }

    public void setUseWideViewPort(boolean r2) {
        this.qh.getSettings().setUseWideViewPort(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setUserAgentString(String r2) {
        this.qh.getSettings().setUserAgentString(r2);     // Catch: Throwable -> L4
        return;
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
        super.setVisibility(r2);     // Catch: Throwable -> L4
        this.qh.setVisibility(r2);     // Catch: Throwable -> L4
        return;
    }

    public void setWebChromeClient(WebChromeClient r2) {
        this.qh.setWebChromeClient(r2);     // Catch: Throwable -> L4
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setWebViewClient(WebViewClient r5) {
        if ((r5 instanceof Jd) == false) goto L5;
        setTouchStateListener((Jd) r5);     // Catch: Throwable -> L10
    L6:
        if (r5 != 0) goto L8;
        r5 = new pvs();     // Catch: Throwable -> L10
    L8:
        this.qh.setWebViewClient(new com.bytedance.sdk.component.widget.vG(this.Ju, r5, this.bNS));     // Catch: Throwable -> L10
        return;
    L5:
        setTouchStateListener(null);     // Catch: Throwable -> L10
    }

    public void setWriggleValue(float r1) {
        this.cR = r1;
    }

    public void so() {
        this.qh.goForward();     // Catch: Throwable -> L4
        return;
    }

    public void vG() {
        this.qh.stopLoading();     // Catch: Throwable -> L4
        return;
    }

    public boolean yiw() {
        if (this.qh != null) goto L8;
        return false;
    L8:
        return this.qh.canGoForward();
    L7:
        return false;
    }
}
