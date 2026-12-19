package com.platform.riskcontrol.sdk.core;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.UiThread;
import androidx.appcompat.app.AppCompatActivity;
import com.applovin.impl.adview.g0;
import com.applovin.impl.adview.h0;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RiskVerifyLayout extends FrameLayout {

    @NotNull
    public static final a g = null;

    @NotNull
    private final WebView a;

    @Nullable
    private com.platform.riskcontrol.sdk.core.d<k> b;

    @Nullable
    private com.platform.riskcontrol.sdk.core.b c;
    private long d;

    @NotNull
    private volatile String f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    private final class b {
        final /* synthetic */ RiskVerifyLayout a;

        public b(RiskVerifyLayout r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.a = r2;
        }

        public static /* synthetic */ void a(String r0, RiskVerifyLayout r1) {
            b(r0, r1);
        }

        private static final void b(String r1, RiskVerifyLayout r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1 != null) goto L5;
        L8:
            boolean r0 = true;
        L9:
            if (r0 == true) goto L12;
            new c().c(r2.getContext(), r1);
            return;
        L12:
            return;
        L5:
            if (r1.length() == 0) goto L8;
            r0 = false;
            goto L9
        }

        @JavascriptInterface
        public final void invoke(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable String r4) {
        }

        @JavascriptInterface
        public final void reportEventFunc(@Nullable String r2, @Nullable String r3) {
            if (r2 != null) goto L4;
        L7:
            boolean r0 = true;
        L8:
            if (r0 == false) goto L10;
            return;
        L10:
            com.platform.riskcontrol.sdk.core.b r1 = this.a.getReportEvent();
            if (r1 == null) goto L17;
            if (r3 != null) goto L15;
            r3 = "";
        L15:
            r1.a(r2, r3);
            return;
        L17:
            return;
        L4:
            if (r2.length() == 0) goto L7;
            r0 = false;
            goto L8
        }

        @JavascriptInterface
        public final void showDialogFunc(@Nullable final String r3) {
            com.platform.riskcontrol.sdk.core.utils.d.d("Risk.RiskVerifyLayout", Intrinsics.o("showDialogFunc: msg = ", r3));
            final RiskVerifyLayout r0 = this.a;
            r0.post(new i(r3, r0));
        }

        @JavascriptInterface
        public final void verifyCallback(@Nullable String r4, int r5, @Nullable String r6) {
            com.platform.riskcontrol.sdk.core.utils.d.d("Risk.RiskVerifyLayout", "verifyCallback: verifycode = " + r4 + ", respCode = " + r5);
            RiskVerifyLayout r7 = this.a;
            if (r4 != null) goto L5;
            String r1 = "";
        L6:
            RiskVerifyLayout.d(r7, r1);
            if (r4 != null) goto L9;
        L12:
            boolean r2 = true;
        L13:
            if (r2 == true) goto L22;
            com.platform.riskcontrol.sdk.core.d r3 = RiskVerifyLayout.b(this.a);
            if (r3 != null) goto L18;
            return;
        L18:
            if (r6 != null) goto L20;
            r6 = "";
        L20:
            r3.a(new k(r4, r6), 0);
            return;
        L22:
            return;
        L9:
            if (r4.length() == 0) goto L12;
            r2 = false;
            goto L13
        L5:
            r1 = r4;
            goto L6
        }
    }

    @Metadata
    public static final class c extends androidx.appcompat.app.h {

        @NotNull
        private static final a j = null;

        @Nullable
        private TextView h;

        @NotNull
        private String i;

        @Metadata
        private static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            j = new a(null);
        }

        public c() {
            this.i = "";
        }

        public static /* synthetic */ void a(c r0, View r1) {
            b(r0, r1);
        }

        private static final void b(c r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.dismissAllowingStateLoss();     // Catch: Exception -> L5
            return;
        }

        private final void d(String r2) {
            this.i = r2;
            TextView r0 = this.h;
            if (r0 == null) goto L7;
            r0.setText(r2);
            return;
        }

        @UiThread
        public final void c(@Nullable Context r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            d(r3);
            if ((r2 instanceof AppCompatActivity) == false) goto L8;
            AppCompatActivity r4 = (AppCompatActivity) r2;
            if ((r4.getSupportFragmentManager().findFragmentByTag("MsgDialog") instanceof c) == false) goto L7;
            return;
        L7:
            show(r4.getSupportFragmentManager(), "MsgDialog");
            return;
        L8:
            com.platform.riskcontrol.sdk.core.utils.d.e("MsgDialog", "showDialog failed: context not is AppCompatActivity");
        }

        @Override // androidx.appcompat.app.h, androidx.fragment.app.c
        @NotNull
        public Dialog onCreateDialog(@Nullable Bundle r4) {
            Dialog r5 = super.onCreateDialog(r4);
            Intrinsics.checkNotNullExpressionValue(r5, "super.onCreateDialog(savedInstanceState)");
            Window r0 = r5.getWindow();
            if (r0 == null) goto L6;
            r0.setBackgroundDrawable(new ColorDrawable(0));
        L6:
            return r5;
        }

        @Override // androidx.fragment.app.Fragment
        @Nullable
        public View onCreateView(@NotNull LayoutInflater r2, @Nullable ViewGroup r3, @Nullable Bundle r4) {
            Intrinsics.checkNotNullParameter(r2, "inflater");
            View r5 = r2.inflate(R.layout.dialog_msg, r3, false);
            TextView r6 = (TextView) r5.findViewById(R.id.text_msg);
            this.h = r6;
            if (r6 == null) goto L6;
            r6.setText(this.i);
        L6:
            r5.findViewById(R.id.btn_ok).setOnClickListener(new j(this));
            return r5;
        }
    }

    @Metadata
    public static final class d extends WebViewClient {
        private long a;

        @Nullable
        private Integer b;
        final /* synthetic */ RiskVerifyLayout c;

        d(RiskVerifyLayout r1) {
            this.c = r1;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(@Nullable WebView r8, @Nullable String r9) {
            super.onPageFinished(r8, r9);
            com.platform.riskcontrol.sdk.core.utils.d.d("Risk.RiskVerifyLayout", "onPageFinished: pageLoadTime = " + (System.currentTimeMillis() - this.a) + "ms");
            com.platform.riskcontrol.sdk.core.anti.a r0 = ChallengeHelper.INSTANCE.getAntiFraud();
            long r2 = RiskVerifyLayout.c(this.c);
            Integer r10 = this.b;
            if (r10 != null) goto L5;
            int r4 = 1;
        L7:
            if (this.b != null) goto L9;
            boolean r6 = true;
        L10:
            r0.q("verify_js_monitor", r2, r4, "", r6);
            return;
        L9:
            r6 = false;
            goto L10
        L5:
            r4 = r10.intValue() + HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
            goto L7
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(@Nullable WebView r1, @Nullable String r2, @Nullable Bitmap r3) {
            super.onPageStarted(r1, r2, r3);
            com.platform.riskcontrol.sdk.core.utils.d.d("Risk.RiskVerifyLayout", "onPageStarted");
            this.a = System.currentTimeMillis();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(@Nullable WebView r2, int r3, @Nullable String r4, @Nullable String r5) {
            super.onReceivedError(r2, r3, r4, r5);
            com.platform.riskcontrol.sdk.core.utils.d.e("Risk.RiskVerifyLayout", "onReceivedError: errorCode = " + r3 + ", description = " + r4 + ", failingUrl = " + r5);
            this.b = Integer.valueOf(r3);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(@Nullable WebView r3, @Nullable WebResourceRequest r4, @Nullable WebResourceError r5) {
            super.onReceivedError(r3, r4, r5);
            if (Build.VERSION.SDK_INT < 23) goto L17;
            StringBuilder r6 = new StringBuilder();
            r6.append("onReceivedError: url = ");
            CharSequence r1 = null;
            if (r4 != null) goto L7;
            Uri r7 = null;
        L8:
            r6.append(r7);
            r6.append(", errorCode = ");
            if (r5 != null) goto L11;
            Integer r8 = null;
        L12:
            r6.append(r8);
            r6.append(", description = ");
            if (r5 == null) goto L16;
            r1 = h0.a(r5);
        L16:
            r6.append(r1);
        L18:
            com.platform.riskcontrol.sdk.core.utils.d.e("Risk.RiskVerifyLayout", r6.toString());
            return;
        L11:
            r8 = Integer.valueOf(g0.a(r5));
            goto L12
        L7:
            r7 = r4.getUrl();
            goto L8
        L17:
            r6 = new StringBuilder();
            r6.append("onReceivedError: request = ");
            r6.append(r4);
            r6.append(", error = ");
            r6.append(r5);
            goto L18
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(@Nullable WebView r2, @Nullable WebResourceRequest r3, @Nullable WebResourceResponse r4) {
            super.onReceivedHttpError(r2, r3, r4);
            StringBuilder r5 = new StringBuilder();
            r5.append("onReceivedHttpError: url = ");
            Integer r0 = null;
            if (r3 != null) goto L5;
            Uri r6 = null;
        L6:
            r5.append(r6);
            r5.append(", statusCode = ");
            if (r4 == null) goto L10;
            r0 = Integer.valueOf(r4.getStatusCode());
        L10:
            r5.append(r0);
            com.platform.riskcontrol.sdk.core.utils.d.e("Risk.RiskVerifyLayout", r5.toString());
            return;
        L5:
            r6 = r3.getUrl();
            goto L6
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(@Nullable WebView r1, @Nullable SslErrorHandler r2, @Nullable SslError r3) {
            super.onReceivedSslError(r1, r2, r3);
            com.platform.riskcontrol.sdk.core.utils.d.e("Risk.RiskVerifyLayout", Intrinsics.o("onReceivedSslError: error = ", r3));
        }
    }

    static {
        g = new a(null);
    }

    public RiskVerifyLayout(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public RiskVerifyLayout(@NotNull Context r2, @Nullable AttributeSet r3, @AttrRes int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = new WebView(r2, r3, r4);
        setLayerType(1, null);
        setBackgroundColor(0);
        e();
        this.f = "";
    }

    public static /* synthetic */ void a(RiskVerifyLayout r0, String r1) {
        g(r0, r1);
    }

    public static final /* synthetic */ com.platform.riskcontrol.sdk.core.d b(RiskVerifyLayout r0) {
        return r0.b;
    }

    public static final /* synthetic */ long c(RiskVerifyLayout r2) {
        return r2.d;
    }

    public static final /* synthetic */ void d(RiskVerifyLayout r0, String r1) {
        r0.f = r1;
    }

    @SuppressLint({"SetJavaScriptEnabled,JavascriptInterface", "AddJavascriptInterface"})
    private final void e() {
        this.a.setBackgroundColor(0);
        this.a.setWebViewClient(new d(this));
        WebSettings r0 = this.a.getSettings();
        if (r0 == null) goto L6;
        r0.setJavaScriptEnabled(true);
    L6:
        WebSettings r1 = this.a.getSettings();
        if (r1 == null) goto L10;
        r1.setBuiltInZoomControls(false);
    L10:
        WebSettings r2 = this.a.getSettings();
        if (r2 == null) goto L14;
        r2.setUseWideViewPort(true);
    L14:
        WebSettings r3 = this.a.getSettings();
        if (r3 == null) goto L18;
        r3.setDomStorageEnabled(true);
    L18:
        this.a.addJavascriptInterface(new b(this), "jsi");
        addView(this.a);
    }

    private static final void g(RiskVerifyLayout r7, String r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$html");
        r7.a.loadDataWithBaseURL(null, r8, "text/html; charset=UTF-8", "utf-8", null);
    }

    public final void f(@NotNull String r23, @NotNull com.platform.riskcontrol.sdk.core.d<k> r24) {
        Intrinsics.checkNotNullParameter(r23, "infoString");
        Intrinsics.checkNotNullParameter(r24, "callback");
        com.platform.riskcontrol.sdk.core.utils.d.d("Risk.RiskVerifyLayout", "showVerifyInfo");
        ChallengeHelper r4 = ChallengeHelper.INSTANCE;
        com.platform.riskcontrol.sdk.core.bean.a r0 = r4.parseChallengeJsonInfo(r23);
        if (r0 != null) goto L44;
        r24.a(new k(null, null, 3, null), -1);
        com.platform.riskcontrol.sdk.core.utils.d.e("Risk.RiskVerifyLayout", "showVerifyInfo failed: challenge is null");
        return;
    L44:
        InputStream r7 = getResources().getAssets().open("yy_risk_web_validation.html");     // Catch: IOException -> L41
        Intrinsics.checkNotNullExpressionValue(r7, "it");     // Catch: Throwable -> L34
        Reader r9 = new InputStreamReader(r7, kotlin.text.b.b);     // Catch: Throwable -> L34
        if ((r9 instanceof BufferedReader) == false) goto L11;
        BufferedReader r10 = (BufferedReader) r9;     // Catch: Throwable -> L34
    L12:
        String r11 = TextStreamsKt.f(r10);     // Catch: Throwable -> L34
        String r12 = r0.b;     // Catch: Throwable -> L34
        Intrinsics.checkNotNullExpressionValue(r12, "challenge.h5modeval");     // Catch: Throwable -> L34
        final String r8 = kotlin.text.h.J(r11, "%s", r12, false, 4, null);     // Catch: Throwable -> L34
        e r13 = g.i().b();     // Catch: Throwable -> L34
        if (r13 != null) goto L15;
    L14:
        String r18 = null;
    L19:
        if (r18 != null) goto L21;
    L24:
        boolean r14 = true;
    L25:
        if (r14 == true) goto L27;
        kotlin.text.h.J(r8, "%ticket", r18, false, 4, null);     // Catch: Throwable -> L34
    L27:
        this.b = r24;     // Catch: Throwable -> L34
        com.platform.riskcontrol.sdk.core.bean.b r1 = r4.getRiskMethodMap().get(r0.a());     // Catch: Throwable -> L34
        if (r1 != null) goto L30;
        long r15 = 0;
    L31:
        this.d = r15;     // Catch: Throwable -> L34
        this.a.post(new h(this, r8));     // Catch: Throwable -> L34
        kotlin.io.b.a(r7, null);     // Catch: IOException -> L41
        return;
    L30:
        r15 = r1.a;     // Catch: Throwable -> L34
        goto L31
    L21:
        if (r18.length() == 0) goto L24;
        r14 = false;
        goto L25
    L15:
        com.platform.riskcontrol.sdk.core.utils.c r16 = r13.u();     // Catch: Throwable -> L34
        if (r16 == null) goto L14;
        r18 = r16.a();     // Catch: Throwable -> L34
        goto L19
    L11:
        r10 = new BufferedReader(r9, Segment.SIZE);     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        throw th;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        kotlin.io.b.a(r7, th);     // Catch: IOException -> L41
        throw th;     // Catch: IOException -> L41
    L41:
        e = move-exception;
        com.platform.riskcontrol.sdk.core.utils.d.c("Risk.RiskVerifyLayout", Intrinsics.o("showVerifyInfo failed: ", e.getMessage()), new Object[0]);
    }

    @Nullable
    public final com.platform.riskcontrol.sdk.core.b getReportEvent() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L12;
        com.platform.riskcontrol.sdk.core.d<k> r1 = this.b;
        if (r1 == null) goto L13;
        r1.a(new k(null, null, 3, null), -1);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void setReportEvent(@Nullable com.platform.riskcontrol.sdk.core.b r1) {
        this.c = r1;
    }
}
