package com.zing.zalo.zalosdk.oauth;

import android.R;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.OrientationEventListener;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.zing.zalo.zalosdk.auth.internal.b;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public class WebDialog extends Dialog {
    private static final Pattern WZUIN = null;
    private String code;
    private FrameLayout contentFrameLayout;
    CookieManager cookieManager;
    CookieSyncManager cookieSyncManager;
    private ImageView crossImageView;
    private boolean isDetached;
    private boolean isDismissed;
    private boolean listenerCalled;
    OrientationEventListener myOrientationEventListener;
    int oldWidth;
    private OnCompleteListener onCompleteListener;
    private String query;
    private String queryBody;
    private b spinner;
    private String url;
    private WebView webView;
    ZaloPluginCallback zFeedCallback;

    public static class Builder extends BuilderBase<Builder> {
        public Builder(Context r1, String r2) {
            super(r1, r2);
        }

        public Builder(Context r1, String r2, Bundle r3) {
            super(r1, r2, r3);
        }

        public Builder(Context r1, String r2, String r3, Bundle r4) {
            super(r1, r2, r3, r4);
        }

        @Override // com.zing.zalo.zalosdk.oauth.WebDialog.BuilderBase
        public /* bridge */ /* synthetic */ WebDialog build() {
            return super.build();
        }

        @Override // com.zing.zalo.zalosdk.oauth.WebDialog.BuilderBase
        public /* bridge */ /* synthetic */ BuilderBase setOnCompleteListener(OnCompleteListener r1) {
            return super.setOnCompleteListener(r1);
        }

        @Override // com.zing.zalo.zalosdk.oauth.WebDialog.BuilderBase
        public /* bridge */ /* synthetic */ BuilderBase setTheme(int r1) {
            return super.setTheme(r1);
        }
    }

    private static class BuilderBase<CONCRETE extends BuilderBase<?>> {
        private String action;
        private String applicationId;
        private Context context;
        private OnCompleteListener listener;
        private Bundle parameters;
        private int theme;

        protected BuilderBase(Context r2, String r3) {
            this.theme = R.style.Theme.Translucent.NoTitleBar;
            finishInit(r2, r3, null);
        }

        protected BuilderBase(Context r2, String r3, Bundle r4) {
            this.theme = R.style.Theme.Translucent.NoTitleBar;
            finishInit(r2, r3, r4);
        }

        protected BuilderBase(Context r1, String r2, String r3, Bundle r4) {
            this.theme = R.style.Theme.Translucent.NoTitleBar;
            finishInit(r1, r3, r4);
        }

        private void finishInit(Context r1, String r2, Bundle r3) {
            this.context = r1;
            this.action = r2;
            if (r3 == null) goto L5;
            this.parameters = r3;
            return;
        L5:
            this.parameters = new Bundle();
        }

        public WebDialog build() {
            return new WebDialog(this.context, this.action, this.parameters, this.theme, this.listener);
        }

        protected String getApplicationId() {
            return this.applicationId;
        }

        protected Context getContext() {
            return this.context;
        }

        protected OnCompleteListener getListener() {
            return this.listener;
        }

        protected Bundle getParameters() {
            return this.parameters;
        }

        protected int getTheme() {
            return this.theme;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CONCRETE setOnCompleteListener(OnCompleteListener r1) {
            this.listener = r1;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CONCRETE setTheme(int r1) {
            this.theme = r1;
            return this;
        }
    }

    private class DialogWebViewClient extends WebViewClient {
        final /* synthetic */ WebDialog this$0;

        private DialogWebViewClient(WebDialog r1) {
            this.this$0 = r1;
        }

        /* synthetic */ DialogWebViewClient(WebDialog r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r1, String r2) {
            super.onPageFinished(r1, r2);
            if (WebDialog.access$200(this.this$0) == true) goto L5;
            WebDialog.access$300(this.this$0).dismiss();
        L5:
            WebDialog.access$400(this.this$0).setBackgroundColor(0);
            WebDialog.access$500(this.this$0).setVisibility(0);
            WebDialog.access$600(this.this$0).setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r3, String r4, Bitmap r5) {
            super.onPageStarted(r3, r4, r5);
            if (WebDialog.access$200(this.this$0) == true) goto L6;
            WebDialog.access$300(this.this$0).show();
        L6:
            if (r4.contains("plugin.zaloapp.com/webview/callback") == false) goto L21;
            r3.stopLoading();
            if (this.this$0.zFeedCallback == null) goto L22;
            Bundle r6 = parseUrlQueryString(Uri.parse(r4).getQuery());
            String r7 = r6.getString("error_code");
            boolean r0 = false;
            if (TextUtils.isEmpty(r7) == false) goto L19;
        L14:
            int r8 = 0;
        L15:
            if (r8 != 0) goto L17;
            r0 = true;
        L17:
            String r9 = r6.getString("error_message");
            String r10 = r6.getString("result_data");
            this.this$0.zFeedCallback.onResult(r0, r8, r9, r10);
            return;
        L19:
            r8 = Integer.parseInt(r7);     // Catch: Exception -> L13
        L22:
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r1, int r2, String r3, String r4) {
            super.onReceivedError(r1, r2, r3, r4);
            this.this$0.sendErrorToListener(null);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView r1, SslErrorHandler r2, SslError r3) {
            super.onReceivedSslError(r1, r2, r3);
            r2.cancel();
            this.this$0.sendErrorToListener(null);
        }

        public Bundle parseUrlQueryString(String r10) {
            Bundle r0 = new Bundle();
            if (TextUtils.isEmpty(r10) == true) goto L15;
            String[] r11 = r10.split(ContainerUtils.FIELD_DELIMITER);
            int r1 = r11.length;
            int r3 = 0;
        L5:
            if (r3 >= r1) goto L15;
            String[] r4 = r11[r3].split(ContainerUtils.KEY_VALUE_DELIMITER);
            if (r4.length != 2) goto L12;
            r0.putString(URLDecoder.decode(r4[0], "UTF-8"), URLDecoder.decode(r4[1], "UTF-8"));     // Catch: UnsupportedEncodingException -> L16
            goto L14
        L12:
            if (r4.length != 1) goto L14;
            r0.putString(URLDecoder.decode(r4[0], "UTF-8"), "");     // Catch: UnsupportedEncodingException -> L16
        L14:
            r3 = r3 + 1;
        L15:
            return r0;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r1, String r2) {
            return super.shouldOverrideUrlLoading(r1, r2);
        }
    }

    public static class FeedDialogBuilder extends BuilderBase<FeedDialogBuilder> {
        public FeedDialogBuilder(Context r2) {
            super(r2, "feed");
        }

        public FeedDialogBuilder(Context r2, Bundle r3) {
            super(r2, "feed", r3);
        }

        public FeedDialogBuilder(Context r2, String r3, Bundle r4) {
            super(r2, r3, "feed", r4);
        }

        @Override // com.zing.zalo.zalosdk.oauth.WebDialog.BuilderBase
        public /* bridge */ /* synthetic */ WebDialog build() {
            return super.build();
        }

        public FeedDialogBuilder setCaption(String r3) {
            getParameters().putString("caption", r3);
            return this;
        }

        public FeedDialogBuilder setDescription(String r3) {
            getParameters().putString("description", r3);
            return this;
        }

        public FeedDialogBuilder setFrom(String r3) {
            getParameters().putString(RemoteMessageConst.FROM, r3);
            return this;
        }

        public FeedDialogBuilder setLink(String r3) {
            getParameters().putString("link", r3);
            return this;
        }

        public FeedDialogBuilder setName(String r3) {
            getParameters().putString("name", r3);
            return this;
        }

        @Override // com.zing.zalo.zalosdk.oauth.WebDialog.BuilderBase
        public /* bridge */ /* synthetic */ BuilderBase setOnCompleteListener(OnCompleteListener r1) {
            return super.setOnCompleteListener(r1);
        }

        public FeedDialogBuilder setPicture(String r3) {
            getParameters().putString("picture", r3);
            return this;
        }

        public FeedDialogBuilder setSource(String r3) {
            getParameters().putString("source", r3);
            return this;
        }

        @Override // com.zing.zalo.zalosdk.oauth.WebDialog.BuilderBase
        public /* bridge */ /* synthetic */ BuilderBase setTheme(int r1) {
            return super.setTheme(r1);
        }

        public FeedDialogBuilder setTo(String r3) {
            getParameters().putString(RemoteMessageConst.TO, r3);
            return this;
        }
    }

    public interface OnCompleteListener {
        void onComplete(Bundle r1);
    }

    public static class RequestsDialogBuilder extends BuilderBase<RequestsDialogBuilder> {
        public RequestsDialogBuilder(Context r2) {
            super(r2, "apprequests");
        }

        public RequestsDialogBuilder(Context r2, String r3, Bundle r4) {
            super(r2, r3, "apprequests", r4);
        }

        @Override // com.zing.zalo.zalosdk.oauth.WebDialog.BuilderBase
        public /* bridge */ /* synthetic */ WebDialog build() {
            return super.build();
        }

        public RequestsDialogBuilder setData(String r3) {
            getParameters().putString(RemoteMessageConst.DATA, r3);
            return this;
        }

        public RequestsDialogBuilder setMessage(String r3) {
            getParameters().putString(CrashHianalyticsData.MESSAGE, r3);
            return this;
        }

        @Override // com.zing.zalo.zalosdk.oauth.WebDialog.BuilderBase
        public /* bridge */ /* synthetic */ BuilderBase setOnCompleteListener(OnCompleteListener r1) {
            return super.setOnCompleteListener(r1);
        }

        @Override // com.zing.zalo.zalosdk.oauth.WebDialog.BuilderBase
        public /* bridge */ /* synthetic */ BuilderBase setTheme(int r1) {
            return super.setTheme(r1);
        }

        public RequestsDialogBuilder setTitle(String r3) {
            getParameters().putString("title", r3);
            return this;
        }

        public RequestsDialogBuilder setTo(String r3) {
            getParameters().putString(RemoteMessageConst.TO, r3);
            return this;
        }
    }

    static {
        WZUIN = Pattern.compile("(wzuin=[\\d\\w]*)");
    }

    public WebDialog(Context r2, String r3) {
        this(r2, r3, R.style.Theme.Translucent.NoTitleBar);
    }

    public WebDialog(Context r1, String r2, int r3) {
        super(r1, r3);
        this.listenerCalled = false;
        this.isDetached = false;
        this.isDismissed = false;
        this.oldWidth = 0;
        this.url = r2;
    }

    public WebDialog(Context r1, String r2, Bundle r3, int r4, OnCompleteListener r5) {
        super(r1, r4);
        this.listenerCalled = false;
        this.isDetached = false;
        this.isDismissed = false;
        this.oldWidth = 0;
        if (r3 != null) goto L5;
        r3 = new Bundle();
    L5:
        this.query = r3.getString("querystring");
        this.queryBody = r3.getString("bodyrequest");
        String r6 = this.query;
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        this.query = r6;
        this.code = r3.getString("oauthCodeaa");
        this.url = "https://plugin.zaloapp.com/mobile-sharing?" + this.query;
        this.onCompleteListener = r5;
    }

    static /* synthetic */ void access$000(WebDialog r0) {
        r0.updateLayout();
    }

    static /* synthetic */ boolean access$200(WebDialog r0) {
        return r0.isDetached;
    }

    static /* synthetic */ b access$300(WebDialog r0) {
        return r0.spinner;
    }

    static /* synthetic */ FrameLayout access$400(WebDialog r0) {
        return r0.contentFrameLayout;
    }

    static /* synthetic */ WebView access$500(WebDialog r0) {
        return r0.webView;
    }

    static /* synthetic */ ImageView access$600(WebDialog r0) {
        return r0.crossImageView;
    }

    private void calculateSize() {
        Display r0 = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        DisplayMetrics r1 = new DisplayMetrics();
        r0.getMetrics(r1);
        int r2 = r1.widthPixels;
        int r3 = r1.heightPixels;
        if (Utilities.isTablet(getContext()) == false) goto L20;
        int r4 = (r3 * 2) / 3;
        int r5 = 300;
        int r6 = 400;
        if (Utilities.isPortait(getContext()) == false) goto L12;
        int r7 = (r2 * 2) / 3;
        if (r7 < 300) goto L10;
        r5 = r7;
    L10:
        if (r4 >= 400) goto L19;
        r4 = 400;
    L19:
        getWindow().setLayout(r5, r4);
        return;
    L12:
        int r8 = (r2 * 1) / 2;
        if (r8 < 400) goto L16;
        r6 = r8;
    L16:
        if (r4 >= 300) goto L18;
        r5 = r6;
        r4 = 300;
        goto L19
    L18:
        r5 = r6;
        goto L19
    L20:
        getWindow().setLayout(r2, r3 - 80);
    }

    public static int convertDpToPixel(float r1, Context r2) {
        return (int) (r1 * (r2.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    private void createCrossImage() {
        ImageView r0 = new ImageView(getContext());
        this.crossImageView = r0;
        r0.setOnClickListener(new AnonymousClass5(this));
        Drawable r1 = getContext().getResources().getDrawable(com.live.party.R.drawable.ic_close_web);
        this.crossImageView.setImageDrawable(r1);
        this.crossImageView.setVisibility(4);
        this.crossImageView.setPadding(convertDpToPixel(7.0f, getContext()), convertDpToPixel(7.0f, getContext()), 0, 0);
    }

    private int getScaledSize(int r5, float r6, int r7, int r8) {
        int r9 = (int) (r5 / r6);
        double r0 = 0.5d;
        if (r9 > r7) goto L5;
        r0 = 1.0d;
    L9:
        return (int) (((double) r5) * r0);
    L5:
        if (r9 >= r8) goto L9;
        r0 = 0.5d + ((((double) (r8 - r9)) / ((double) (r8 - r7))) * 0.5d);
        goto L9
    }

    private int getScreenWidth() {
        Display r0 = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        DisplayMetrics r1 = new DisplayMetrics();
        r0.getMetrics(r1);
        return r1.widthPixels;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void setUpWebView(int r7) {
        LinearLayout r0 = new LinearLayout(getContext());
        final Context r2 = getContext();
        WebView r1 = new AnonymousClass6(this, r2);
        this.webView = r1;
        r1.setVerticalScrollBarEnabled(false);
        this.webView.setHorizontalScrollBarEnabled(false);
        this.webView.setWebViewClient(new DialogWebViewClient(this, null));
        this.webView.getSettings().setJavaScriptEnabled(true);
        setupCookie();
        this.webView.postUrl(this.url, this.queryBody.getBytes());
        this.webView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.webView.setVisibility(4);
        this.webView.getSettings().setSavePassword(false);
        this.webView.getSettings().setSaveFormData(false);
        this.webView.getSettings().setDomStorageEnabled(true);
        this.webView.getSettings().setDatabaseEnabled(true);
        r0.setPadding(r7, r7, r7, r7);
        r0.addView(this.webView);
        r0.setBackgroundColor(16777215);
        this.contentFrameLayout.addView(r0);
    }

    private void setupCookie() {
        this.cookieSyncManager = CookieSyncManager.createInstance(getContext());
        CookieManager r0 = CookieManager.getInstance();
        this.cookieManager = r0;
        r0.setAcceptThirdPartyCookies(this.webView, true);
        Log.i("debuglog", "cookie: " + this.cookieManager.getCookie("https://plugin.zaloapp.com"));
        this.cookieManager.removeAllCookie();
        this.cookieManager.setCookie("https://plugin.zaloapp.com", "code=" + this.code);
        this.cookieManager.flush();
        Log.i("debuglog", "set cookie: code=" + this.code);
        Log.i("debuglog", "cookies: " + this.cookieManager.getCookie("https://plugin.zaloapp.com"));
    }

    private void updateLayout() {
        if (this.oldWidth == getScreenWidth()) goto L6;
        calculateSize();
        this.oldWidth = getScreenWidth();
        return;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.isDismissed == false) goto L5;
        return;
    L5:
        this.isDismissed = true;
        OrientationEventListener r0 = this.myOrientationEventListener;
        if (r0 == null) goto L9;
        r0.disable();
    L9:
        if (this.listenerCalled == true) goto L11;
        sendCancelToListener();
    L11:
        WebView r1 = this.webView;
        if (r1 == null) goto L15;
        r1.stopLoading();
    L15:
        if (this.isDetached == false) goto L17;
        return;
    L17:
        if (this.spinner.isShowing() == false) goto L19;
        this.spinner.dismiss();
    L19:
        super.dismiss();
    }

    public OnCompleteListener getOnCompleteListener() {
        return this.onCompleteListener;
    }

    protected WebView getWebView() {
        return this.webView;
    }

    protected boolean isListenerCalled() {
        return this.listenerCalled;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        this.isDetached = false;
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        b r4 = new b(getContext(), new AnonymousClass1(this));
        this.spinner = r4;
        r4.requestWindowFeature(1);
        this.spinner.setOnCancelListener(new AnonymousClass2(this));
        requestWindowFeature(1);
        this.contentFrameLayout = new FrameLayout(getContext());
        calculateSize();
        getWindow().setGravity(17);
        getWindow().setSoftInputMode(16);
        createCrossImage();
        this.crossImageView.getDrawable().getIntrinsicWidth();
        setUpWebView(0);
        ViewGroup.LayoutParams r5 = new ViewGroup.LayoutParams(-2, -2);
        this.contentFrameLayout.addView(this.crossImageView, r5);
        setContentView(this.contentFrameLayout);
        this.crossImageView.bringToFront();
        final Context r0 = getContext();
        final int r1 = 3;
        OrientationEventListener r6 = new AnonymousClass3(this, r0, r1);
        this.myOrientationEventListener = r6;
        if (r6.canDetectOrientation() == false) goto L5;
        this.myOrientationEventListener.enable();
    L6:
        setOnCancelListener(new AnonymousClass4(this));
        getWindow().addFlags(2);
        getWindow().getAttributes().dimAmount = 0.7f;
        return;
    L5:
        this.myOrientationEventListener = null;
        goto L6
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.isDetached = true;
        super.onDetachedFromWindow();
    }

    protected void sendCancelToListener() {
        sendErrorToListener(null);
    }

    protected void sendErrorToListener(Throwable r2) {
        OnCompleteListener r3 = this.onCompleteListener;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.listenerCalled == true) goto L9;
        this.listenerCalled = true;
        r3.onComplete(null);
        dismiss();
        return;
    }

    protected void sendSuccessToListener(Bundle r3) {
        OnCompleteListener r0 = this.onCompleteListener;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.listenerCalled == true) goto L9;
        this.listenerCalled = true;
        r0.onComplete(r3);
        dismiss();
        return;
    }

    public void setFeedCallBackListener(ZaloPluginCallback r1) {
        this.zFeedCallback = r1;
    }
}
