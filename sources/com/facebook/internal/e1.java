package com.facebook.internal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.VisibleForTesting;
import com.facebook.AccessToken;
import com.facebook.FacebookDialogException;
import com.facebook.FacebookException;
import com.facebook.FacebookGraphResponseException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.login.LoginTargetApp;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public class e1 extends Dialog {

    @NotNull
    public static final b n = null;
    private static final int o = 0;
    private static volatile int p;

    @Nullable
    private static d q;

    @Nullable
    private String a;

    @NotNull
    private String b;

    @Nullable
    private e c;

    @Nullable
    private WebView d;

    @Nullable
    private ProgressDialog f;

    @Nullable
    private ImageView g;

    @Nullable
    private FrameLayout h;

    @Nullable
    private f i;
    private boolean j;
    private boolean k;
    private boolean l;

    @Nullable
    private WindowManager.LayoutParams m;

    @Metadata
    public static class a {

        @Nullable
        private Context a;

        @Nullable
        private String b;

        @Nullable
        private String c;
        private int d;

        @Nullable
        private e e;

        @Nullable
        private Bundle f;

        @Nullable
        private AccessToken g;

        public a(@NotNull Context r3, @NotNull String r4, @Nullable Bundle r5) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, "action");
            AccessToken.d r0 = AccessToken.Companion;
            this.g = r0.i();
            if (r0.k() == true) goto L9;
            String r1 = z0.K(r3);
            if (r1 == null) goto L8;
            this.b = r1;
            goto L9
        L8:
            throw new FacebookException("Attempted to create a builder without a valid access token or a valid default Application ID.");
        L9:
            b(r3, r4, r5);
        }

        public a(@NotNull Context r2, @Nullable String r3, @NotNull String r4, @Nullable Bundle r5) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r4, "action");
            if (r3 != null) goto L5;
            r3 = z0.K(r2);
        L5:
            this.b = a1.n(r3, "applicationId");
            b(r2, r4, r5);
        }

        private final void b(Context r1, String r2, Bundle r3) {
            this.a = r1;
            this.c = r2;
            if (r3 == null) goto L5;
            this.f = r3;
            return;
        L5:
            this.f = new Bundle();
        }

        @Nullable
        public e1 a() {
            AccessToken r0 = this.g;
            if (r0 == null) goto L19;
            Bundle r2 = this.f;
            String r3 = null;
            if (r2 == null) goto L11;
            if (r0 != null) goto L9;
            String r1 = null;
        L10:
            r2.putString(HiAnalyticsConstant.BI_KEY_APP_ID, r1);
            goto L11
        L9:
            r1 = r0.getApplicationId();
        L11:
            Bundle r4 = this.f;
            if (r4 == null) goto L23;
            AccessToken r5 = this.g;
            if (r5 == null) goto L18;
            r3 = r5.getToken();
        L18:
            r4.putString("access_token", r3);
        L23:
            b r6 = e1.n;
            Context r7 = this.a;
            if (r7 == null) goto L28;
            return r6.c(r7, this.c, this.f, this.d, this.e);
        L28:
            throw new IllegalStateException("Required value was null.".toString());
        L19:
            Bundle r8 = this.f;
            if (r8 == null) goto L23;
            r8.putString(HiAnalyticsConstant.BI_KEY_APP_ID, this.b);
            goto L23
        }

        @Nullable
        public final String c() {
            return this.b;
        }

        @Nullable
        public final Context d() {
            return this.a;
        }

        @Nullable
        public final e e() {
            return this.e;
        }

        @Nullable
        public final Bundle f() {
            return this.f;
        }

        public final int g() {
            return this.d;
        }

        @NotNull
        public final a h(@Nullable e r1) {
            this.e = r1;
            return this;
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final int a() {
            a1.o();
            return e1.i();
        }

        @JvmStatic
        protected final void b(@Nullable Context r3) {
            if (r3 != null) goto L15;
            return;
        L15:
            ApplicationInfo r4 = r3.getPackageManager().getApplicationInfo(r3.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L14
            if (r4 != null) goto L7;
            Bundle r0 = null;
        L8:
            if (r0 != null) goto L11;
            return;
        L11:
            if (e1.i() != 0) goto L17;
            e(r4.metaData.getInt("com.facebook.sdk.WebDialogTheme"));
            return;
        L17:
            return;
        L7:
            r0 = r4.metaData;
        }

        @JvmStatic
        @NotNull
        public final e1 c(@NotNull Context r10, @Nullable String r11, @Nullable Bundle r12, int r13, @Nullable e r14) {
            Intrinsics.checkNotNullParameter(r10, "context");
            e1.s(r10);
            return new e1(r10, r11, r12, r13, LoginTargetApp.FACEBOOK, r14, null);
        }

        @JvmStatic
        @NotNull
        public final e1 d(@NotNull Context r10, @Nullable String r11, @Nullable Bundle r12, int r13, @NotNull LoginTargetApp r14, @Nullable e r15) {
            Intrinsics.checkNotNullParameter(r10, "context");
            Intrinsics.checkNotNullParameter(r14, "targetApp");
            e1.s(r10);
            return new e1(r10, r11, r12, r13, r14, r15, null);
        }

        @JvmStatic
        public final void e(int r1) {
            if (r1 != 0) goto L5;
            r1 = e1.f();
        L5:
            e1.n(r1);
        }
    }

    @Metadata
    private final class c extends WebViewClient {
        final /* synthetic */ e1 a;

        public c(e1 r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.a = r2;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(@NotNull WebView r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
            super.onPageFinished(r2, r3);
            if (e1.j(this.a) == true) goto L8;
            ProgressDialog r4 = e1.h(this.a);
            if (r4 == null) goto L8;
            r4.dismiss();
        L8:
            FrameLayout r5 = e1.d(this.a);
            if (r5 == null) goto L12;
            r5.setBackgroundColor(0);
        L12:
            WebView r6 = this.a.r();
            if (r6 == null) goto L16;
            r6.setVisibility(0);
        L16:
            ImageView r7 = e1.e(this.a);
            if (r7 == null) goto L20;
            r7.setVisibility(0);
        L20:
            e1.k(this.a, true);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(@NotNull WebView r3, @NotNull String r4, @Nullable Bitmap r5) {
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
            z0 r0 = z0.a;
            z0.l0("FacebookSDK.WebDialog", Intrinsics.o("Webview loading URL: ", r4));
            super.onPageStarted(r3, r4, r5);
            if (e1.j(this.a) == true) goto L9;
            ProgressDialog r6 = e1.h(this.a);
            if (r6 == null) goto L10;
            r6.show();
            return;
        L10:
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(@NotNull WebView r2, int r3, @NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r4, "description");
            Intrinsics.checkNotNullParameter(r5, "failingUrl");
            super.onReceivedError(r2, r3, r4, r5);
            this.a.y(new FacebookDialogException(r4, r3, r5));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(@NotNull WebView r2, @NotNull SslErrorHandler r3, @NotNull SslError r4) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "handler");
            Intrinsics.checkNotNullParameter(r4, "error");
            super.onReceivedSslError(r2, r3, r4);
            r3.cancel();
            this.a.y(new FacebookDialogException(null, -11, null));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@NotNull WebView r6, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r6, "view");
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
            z0 r8 = z0.a;
            z0.l0("FacebookSDK.WebDialog", Intrinsics.o("Redirect URL: ", r7));
            Uri r9 = Uri.parse(r7);
            if (r9.getPath() != null) goto L5;
        L7:
            boolean r10 = false;
        L9:
            if (kotlin.text.h.P(r7, e1.g(this.a), false, 2, null) == false) goto L44;
            Bundle r11 = this.a.w(r7);
            String r12 = r11.getString("error");
            if (r12 != null) goto L13;
            r12 = r11.getString("error_type");
        L13:
            String r0 = r11.getString("error_msg");
            if (r0 != null) goto L16;
            r0 = r11.getString("error_message");
        L16:
            if (r0 != null) goto L18;
            r0 = r11.getString("error_description");
        L18:
            String r2 = r11.getString("error_code");
            if (r2 != null) goto L21;
        L25:
            int r3 = -1;
        L27:
            if (z0.e0(r12) == true) goto L29;
        L32:
            if (r12 == null) goto L39;
            if (Intrinsics.c(r12, "access_denied") == false) goto L36;
        L40:
            this.a.cancel();
        L42:
            return true;
        L36:
            if (Intrinsics.c(r12, "OAuthAccessDeniedException") == true) goto L40;
        L39:
            if (r3 == 4201) goto L40;
            FacebookRequestError r13 = new FacebookRequestError(r3, r12, r0);
            this.a.y(new FacebookServiceException(r13, r0));
            goto L42
        L29:
            if (z0.e0(r0) == false) goto L32;
            if (r3 != (-1)) goto L32;
            this.a.z(r11);
            goto L42
        L21:
            if (z0.e0(r2) == true) goto L25;
            r3 = Integer.parseInt(r2);     // Catch: NumberFormatException -> L24
        L44:
            if (kotlin.text.h.P(r7, "fbconnect://cancel", false, 2, null) == false) goto L47;
            this.a.cancel();
            return true;
        L47:
            if (r10 == false) goto L49;
        L55:
            return false;
        L49:
            if (kotlin.text.h.U(r7, "touch", false, 2, null) == true) goto L55;
            this.a.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(r7)));     // Catch: ActivityNotFoundException -> L53
            return true;
        L53:
            return false;
        L5:
            if (Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", r9.getPath()) == false) goto L7;
            r10 = true;
            goto L9
        }
    }

    @Metadata
    public interface d {
        void a(@Nullable WebView r1);
    }

    @Metadata
    public interface e {
        void a(@Nullable Bundle r1, @Nullable FacebookException r2);
    }

    @Metadata
    private final class f extends AsyncTask<Void, Void, String[]> {

        @NotNull
        private final String a;

        @NotNull
        private final Bundle b;

        @NotNull
        private Exception[] c;
        final /* synthetic */ e1 d;

        public f(@NotNull e1 r2, @NotNull String r3, Bundle r4) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "action");
            Intrinsics.checkNotNullParameter(r4, "parameters");
            this.d = r2;
            this.a = r3;
            this.b = r4;
            this.c = new Exception[0];
        }

        public static /* synthetic */ void a(String[] r0, int r1, f r2, CountDownLatch r3, GraphResponse r4) {
            c(r0, r1, r2, r3, r4);
        }

        private static final void c(String[] r2, int r3, f r4, CountDownLatch r5, GraphResponse r6) {
            Intrinsics.checkNotNullParameter(r2, "$results");
            Intrinsics.checkNotNullParameter(r4, "this$0");
            Intrinsics.checkNotNullParameter(r5, "$latch");
            Intrinsics.checkNotNullParameter(r6, "response");
            FacebookRequestError r0 = r6.b();     // Catch: Exception -> L21
            String r1 = "Error staging photo.";
            if (r0 == null) goto L12;
            String r7 = r0.getErrorMessage();     // Catch: Exception -> L21
            if (r7 == null) goto L11;
            r1 = r7;
        L11:
            throw new FacebookGraphResponseException(r6, r1);     // Catch: Exception -> L21
        L12:
            JSONObject r8 = r6.c();     // Catch: Exception -> L21
            if (r8 == null) goto L20;
            String r9 = r8.optString("uri");     // Catch: Exception -> L21
            if (r9 == null) goto L18;
            r2[r3] = r9;     // Catch: Exception -> L21
        L23:
            r5.countDown();
            return;
        L18:
            throw new FacebookException("Error staging photo.");     // Catch: Exception -> L21
        L20:
            throw new FacebookException("Error staging photo.");     // Catch: Exception -> L21
        L21:
            e = move-exception;
            r4.c[r3] = e;
            goto L23
        }

        @Nullable
        protected String[] b(@NotNull Void... r12) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L44;
            return null;
        L44:
        L40:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return null;
        L6:
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L43;
            return null;
        L43:
            Intrinsics.checkNotNullParameter(r12, "p0");     // Catch: Throwable -> L37
            String[] r13 = this.b.getStringArray("media");     // Catch: Throwable -> L37
            if (r13 != null) goto L11;
            return null;
        L11:
            final String[] r0 = new String[r13.length];     // Catch: Throwable -> L37
            this.c = new Exception[r13.length];     // Catch: Throwable -> L37
            final CountDownLatch r2 = new CountDownLatch(r13.length);     // Catch: Throwable -> L37
            ConcurrentLinkedQueue r3 = new ConcurrentLinkedQueue();     // Catch: Throwable -> L37
            AccessToken r4 = AccessToken.Companion.i();     // Catch: Throwable -> L37
            final int r5 = 0;
            int r7 = r13.length - 1;     // Catch: Exception -> L31 Throwable -> L37
            if (r7 < 0) goto L29;
        L15:
            int r8 = r5 + 1;     // Catch: Exception -> L31 Throwable -> L37
            if (isCancelled() == true) goto L17;
            Uri r9 = Uri.parse(r13[r5]);     // Catch: Exception -> L31 Throwable -> L37
            if (z0.g0(r9) == false) goto L25;
            r0[r5] = r9.toString();     // Catch: Exception -> L31 Throwable -> L37
            r2.countDown();     // Catch: Exception -> L31 Throwable -> L37
        L26:
            if (r8 > r7) goto L29;
            r5 = r8;
            goto L15
        L25:
            GraphRequest.b r10 = new f1(r0, r5, this, r2);     // Catch: Exception -> L31 Throwable -> L37
            com.facebook.share.internal.h r6 = com.facebook.share.internal.h.a;     // Catch: Exception -> L31 Throwable -> L37
            Intrinsics.checkNotNullExpressionValue(r9, "uri");     // Catch: Exception -> L31 Throwable -> L37
            r3.add(com.facebook.share.internal.h.u(r4, r9, r10).l());     // Catch: Exception -> L31 Throwable -> L37
            goto L26
        L17:
            Iterator r14 = r3.iterator();     // Catch: Exception -> L31 Throwable -> L37
        L19:
            if (r14.hasNext() == false) goto L21;
            ((com.facebook.a0) r14.next()).cancel(true);     // Catch: Exception -> L31 Throwable -> L37
            goto L19
        L21:
            return null;
        L29:
            r2.await();     // Catch: Exception -> L31 Throwable -> L37
            return r0;
        L31:
            Iterator r15 = r3.iterator();     // Catch: Throwable -> L37
        L33:
            if (r15.hasNext() == false) goto L36;
            ((com.facebook.a0) r15.next()).cancel(true);     // Catch: Throwable -> L37
            goto L33
        L36:
            return null;
        L37:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L40
            return null;
        }

        protected void d(@Nullable String[] r5) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L39;
            return;
        L39:
        L35:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return;
        L6:
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L38;
            return;
        L38:
            ProgressDialog r0 = e1.h(this.d);     // Catch: Throwable -> L32
            if (r0 == null) goto L12;
            r0.dismiss();     // Catch: Throwable -> L32
        L12:
            Exception[] r1 = this.c;     // Catch: Throwable -> L32
            int r2 = 0;
            int r3 = r1.length;     // Catch: Throwable -> L32
        L13:
            if (r2 >= r3) goto L19;
            Exception r4 = r1[r2];     // Catch: Throwable -> L32
            r2 = r2 + 1;     // Catch: Throwable -> L32
            if (r4 == null) goto L13;
            this.d.y(r4);     // Catch: Throwable -> L32
            return;
        L19:
            if (r5 != null) goto L22;
            this.d.y(new FacebookException("Failed to stage photos for web dialog"));     // Catch: Throwable -> L32
            return;
        L22:
            List r6 = kotlin.collections.j.d(r5);     // Catch: Throwable -> L32
            if (r6.contains(null) == false) goto L26;
            this.d.y(new FacebookException("Failed to stage photos for web dialog"));     // Catch: Throwable -> L32
            return;
        L26:
            z0 r7 = z0.a;     // Catch: Throwable -> L32
            z0.r0(this.b, "media", new JSONArray(r6));     // Catch: Throwable -> L32
            e1.m(this.d, z0.g(t0.b(), com.facebook.w.x() + "/dialog/" + this.a, this.b).toString());     // Catch: Throwable -> L32
            ImageView r8 = e1.e(this.d);     // Catch: Throwable -> L32
            if (r8 == null) goto L31;
            e1.l(this.d, (r8.getDrawable().getIntrinsicWidth() / 2) + 1);     // Catch: Throwable -> L32
            return;
        L31:
            throw new IllegalStateException("Required value was null.".toString());     // Catch: Throwable -> L32
        L32:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L35
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ String[] doInBackground(Void[] r3) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
            return null;
        L18:
        L13:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return null;
        L6:
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
            return null;
        L16:
            return b(r3);
        L10:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L13
            return null;
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ void onPostExecute(String[] r2) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
            return;
        L18:
        L13:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return;
        L6:
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
            return;
        L16:
            d(r2);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L13
        }
    }

    @Metadata
    public /* synthetic */ class g {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LoginTargetApp.values().length];
            r0[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
            a = r0;
        }
    }

    @Metadata
    public static final class h extends WebView {
        h(Context r1) {
            super(r1);
        }

        @Override // android.webkit.WebView, android.view.View
        public void onWindowFocusChanged(boolean r1) {
            super.onWindowFocusChanged(r1);     // Catch: NullPointerException -> L4
            return;
        }
    }

    static {
        n = new b(null);
        o = R.style.com_facebook_activity_theme;
    }

    protected e1(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        this(r2, r3, n.a());
    }

    private e1(Context r1, String r2, int r3) {
        if (r3 != 0) goto L4;
        r3 = n.a();
    L4:
        super(r1, r3);
        this.b = "fbconnect://success";
        this.a = r2;
    }

    private e1(Context r4, String r5, Bundle r6, int r7, LoginTargetApp r8, e r9) {
        if (r7 != 0) goto L4;
        r7 = n.a();
    L4:
        super(r4, r7);
        String r10 = "fbconnect://success";
        this.b = "fbconnect://success";
        if (r6 != null) goto L8;
        r6 = new Bundle();
    L8:
        if (z0.Y(r4) == false) goto L10;
        r10 = "fbconnect://chrome_os_success";
    L10:
        this.b = r10;
        r6.putString("redirect_uri", r10);
        r6.putString("display", "touch");
        r6.putString("client_id", com.facebook.w.m());
        kotlin.jvm.internal.d0 r11 = kotlin.jvm.internal.d0.a;
        String r12 = String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{com.facebook.w.C()}, 1));
        Intrinsics.checkNotNullExpressionValue(r12, "java.lang.String.format(locale, format, *args)");
        r6.putString("sdk", r12);
        this.c = r9;
        if (Intrinsics.c(r5, "share") == false) goto L16;
        if (r6.containsKey("media") == false) goto L16;
        this.i = new f(this, r5, r6);
        return;
    L16:
        if (g.a[r8.ordinal()] != 1) goto L18;
        String r13 = t0.k();
        String r14 = "oauth/authorize";
    L19:
        this.a = z0.g(r13, r14, r6).toString();
        return;
    L18:
        r13 = t0.b();
        r14 = com.facebook.w.x() + "/dialog/" + r5;
        goto L19
    }

    public /* synthetic */ e1(Context r1, String r2, Bundle r3, int r4, LoginTargetApp r5, e r6, DefaultConstructorMarker r7) {
        this(r1, r2, r3, r4, r5, r6);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void C(int r8) {
        LinearLayout r0 = new LinearLayout(getContext());
        this.d = new h(getContext());
        d r1 = q;
        if (r1 == null) goto L6;
        r1.a(r());
    L6:
        WebView r2 = this.d;
        if (r2 == null) goto L10;
        r2.setVerticalScrollBarEnabled(false);
    L10:
        WebView r3 = this.d;
        if (r3 == null) goto L14;
        r3.setHorizontalScrollBarEnabled(false);
    L14:
        WebView r4 = this.d;
        if (r4 == null) goto L18;
        r4.setWebViewClient(new c(this));
    L18:
        WebView r5 = this.d;
        WebSettings r6 = null;
        if (r5 != null) goto L21;
        WebSettings r7 = null;
    L23:
        if (r7 == null) goto L26;
        r7.setJavaScriptEnabled(true);
    L26:
        WebView r9 = this.d;
        if (r9 == null) goto L32;
        String r10 = this.a;
        if (r10 == null) goto L72;
        r9.loadUrl(r10);
        goto L32
    L72:
        throw new IllegalStateException("Required value was null.".toString());
    L32:
        WebView r11 = this.d;
        if (r11 == null) goto L36;
        r11.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    L36:
        WebView r12 = this.d;
        if (r12 == null) goto L40;
        r12.setVisibility(4);
    L40:
        WebView r13 = this.d;
        if (r13 != null) goto L43;
        WebSettings r14 = null;
    L44:
        if (r14 == null) goto L47;
        r14.setSavePassword(false);
    L47:
        WebView r15 = this.d;
        if (r15 == null) goto L51;
        r6 = r15.getSettings();
    L51:
        if (r6 == null) goto L54;
        r6.setSaveFormData(false);
    L54:
        WebView r16 = this.d;
        if (r16 == null) goto L58;
        r16.setFocusable(true);
    L58:
        WebView r17 = this.d;
        if (r17 == null) goto L62;
        r17.setFocusableInTouchMode(true);
    L62:
        WebView r18 = this.d;
        if (r18 == null) goto L66;
        r18.setOnTouchListener(new c1());
    L66:
        r0.setPadding(r8, r8, r8, r8);
        r0.addView(this.d);
        r0.setBackgroundColor(-872415232);
        FrameLayout r19 = this.h;
        if (r19 == null) goto L73;
        r19.addView(r0);
        return;
    L73:
        return;
    L43:
        r14 = r13.getSettings();
        goto L44
    L21:
        r7 = r5.getSettings();
        goto L23
    }

    private static final boolean D(View r0, MotionEvent r1) {
        if (r0.hasFocus() == true) goto L7;
        r0.requestFocus();
        return false;
    L7:
        return false;
    }

    public static /* synthetic */ void a(e1 r0, View r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void b(e1 r0, DialogInterface r1) {
        v(r0, r1);
    }

    public static /* synthetic */ boolean c(View r0, MotionEvent r1) {
        return D(r0, r1);
    }

    public static final /* synthetic */ FrameLayout d(e1 r0) {
        return r0.h;
    }

    public static final /* synthetic */ ImageView e(e1 r0) {
        return r0.g;
    }

    public static final /* synthetic */ int f() {
        return o;
    }

    public static final /* synthetic */ String g(e1 r0) {
        return r0.b;
    }

    public static final /* synthetic */ ProgressDialog h(e1 r0) {
        return r0.f;
    }

    public static final /* synthetic */ int i() {
        return p;
    }

    public static final /* synthetic */ boolean j(e1 r0) {
        return r0.k;
    }

    public static final /* synthetic */ void k(e1 r0, boolean r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void l(e1 r0, int r1) {
        r0.C(r1);
    }

    public static final /* synthetic */ void m(e1 r0, String r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void n(int r0) {
        p = r0;
    }

    private final void o() {
        ImageView r0 = new ImageView(getContext());
        this.g = r0;
        r0.setOnClickListener(new d1(this));
        Drawable r1 = getContext().getResources().getDrawable(R.drawable.com_facebook_close);
        ImageView r2 = this.g;
        if (r2 == null) goto L6;
        r2.setImageDrawable(r1);
    L6:
        ImageView r3 = this.g;
        if (r3 == null) goto L11;
        r3.setVisibility(4);
        return;
    }

    private static final void p(e1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.cancel();
    }

    private final int q(int r5, float r6, int r7, int r8) {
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

    @JvmStatic
    protected static final void s(@Nullable Context r1) {
        n.b(r1);
    }

    private static final void v(e1 r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.cancel();
    }

    protected final void A(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "expectedRedirectUrl");
        this.b = r2;
    }

    public final void B(@Nullable e r1) {
        this.c = r1;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.c != null) goto L5;
        return;
    L5:
        if (this.j == true) goto L9;
        y(new FacebookOperationCanceledException());
        return;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        WebView r0 = this.d;
        if (r0 == null) goto L7;
        r0.stopLoading();
    L7:
        if (this.k == true) goto L14;
        ProgressDialog r1 = this.f;
        if (r1 == null) goto L14;
        if (r1.isShowing() == false) goto L14;
        r1.dismiss();
    L14:
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        this.k = false;
        z0 r0 = z0.a;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        if (z0.p0(r1) == false) goto L29;
        WindowManager.LayoutParams r2 = this.m;
        if (r2 == null) goto L29;
        IBinder r3 = null;
        if (r2 != null) goto L9;
        IBinder r4 = null;
    L10:
        if (r4 != null) goto L29;
        if (r2 == null) goto L24;
        Activity r5 = getOwnerActivity();
        if (r5 != null) goto L16;
        Window r6 = null;
    L17:
        if (r6 != null) goto L19;
    L18:
        IBinder r7 = null;
    L23:
        r2.token = r7;
        goto L24
    L19:
        WindowManager.LayoutParams r8 = r6.getAttributes();
        if (r8 == null) goto L18;
        r7 = r8.token;
        goto L23
    L16:
        r6 = r5.getWindow();
    L24:
        WindowManager.LayoutParams r9 = this.m;
        if (r9 == null) goto L28;
        r3 = r9.token;
    L28:
        z0.l0("FacebookSDK.WebDialog", Intrinsics.o("Set token on onAttachedToWindow(): ", r3));
        goto L29
    L9:
        r4 = r2.token;
    L29:
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    protected void onCreate(@Nullable Bundle r5) {
        super.onCreate(r5);
        ProgressDialog r6 = new ProgressDialog(getContext());
        this.f = r6;
        r6.requestWindowFeature(1);
        ProgressDialog r7 = this.f;
        if (r7 == null) goto L6;
        r7.setMessage(getContext().getString(R.string.com_facebook_loading));
    L6:
        ProgressDialog r8 = this.f;
        if (r8 == null) goto L10;
        r8.setCanceledOnTouchOutside(false);
    L10:
        ProgressDialog r9 = this.f;
        if (r9 == null) goto L14;
        r9.setOnCancelListener(new b1(this));
    L14:
        requestWindowFeature(1);
        this.h = new FrameLayout(getContext());
        x();
        Window r10 = getWindow();
        if (r10 == null) goto L18;
        r10.setGravity(17);
    L18:
        Window r11 = getWindow();
        if (r11 == null) goto L22;
        r11.setSoftInputMode(16);
    L22:
        o();
        if (this.a == null) goto L29;
        ImageView r12 = this.g;
        if (r12 == null) goto L28;
        C((r12.getDrawable().getIntrinsicWidth() / 2) + 1);
        goto L29
    L28:
        throw new IllegalStateException("Required value was null.".toString());
    L29:
        FrameLayout r13 = this.h;
        if (r13 == null) goto L33;
        r13.addView(this.g, new ViewGroup.LayoutParams(-2, -2));
    L33:
        FrameLayout r14 = this.h;
        if (r14 == null) goto L38;
        setContentView(r14);
        return;
    L38:
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.k = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r3, @NotNull KeyEvent r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (r3 != 4) goto L19;
        WebView r0 = this.d;
        if (r0 == null) goto L17;
        if (r0 != null) goto L8;
        Boolean r1 = null;
    L10:
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L17;
        WebView r5 = this.d;
        if (r5 == null) goto L20;
        r5.goBack();
        return true;
    L20:
        return true;
    L8:
        r1 = Boolean.valueOf(r0.canGoBack());
    L17:
        cancel();
    L19:
        return super.onKeyDown(r3, r4);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        f r0 = this.i;
        if (r0 == null) goto L17;
        if (r0 != null) goto L6;
        AsyncTask.Status r1 = null;
    L8:
        if (r1 != AsyncTask.Status.PENDING) goto L17;
        f r2 = this.i;
        if (r2 == null) goto L13;
        r2.execute(new Void[0]);
    L13:
        ProgressDialog r3 = this.f;
        if (r3 == null) goto L20;
        r3.show();
        return;
    L20:
        return;
    L6:
        r1 = r0.getStatus();
    L17:
        x();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        f r0 = this.i;
        if (r0 == null) goto L9;
        r0.cancel(true);
        ProgressDialog r1 = this.f;
        if (r1 == null) goto L9;
        r1.dismiss();
    L9:
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowAttributesChanged(@NotNull WindowManager.LayoutParams r2) {
        Intrinsics.checkNotNullParameter(r2, "params");
        if (r2.token != null) goto L5;
        this.m = r2;
    L5:
        super.onWindowAttributesChanged(r2);
    }

    @Nullable
    protected final WebView r() {
        return this.d;
    }

    protected final boolean t() {
        return this.j;
    }

    protected final boolean u() {
        return this.l;
    }

    @VisibleForTesting
    @NotNull
    public Bundle w(@Nullable String r2) {
        Uri r3 = Uri.parse(r2);
        z0 r0 = z0.a;
        Bundle r1 = z0.q0(r3.getQuery());
        r1.putAll(z0.q0(r3.getFragment()));
        return r1;
    }

    public final void x() {
        Object r0 = getContext().getSystemService("window");
        if (r0 == null) goto L16;
        Display r1 = ((WindowManager) r0).getDefaultDisplay();
        DisplayMetrics r2 = new DisplayMetrics();
        r1.getMetrics(r2);
        int r3 = r2.widthPixels;
        int r4 = r2.heightPixels;
        if (r3 >= r4) goto L7;
        int r5 = r3;
    L8:
        if (r3 >= r4) goto L10;
        r3 = r4;
    L10:
        int r6 = Math.min(q(r5, r2.density, 480, 800), r2.widthPixels);
        int r7 = Math.min(q(r3, r2.density, 800, 1280), r2.heightPixels);
        Window r8 = getWindow();
        if (r8 == null) goto L17;
        r8.setLayout(r6, r7);
        return;
    L17:
        return;
    L7:
        r5 = r4;
        goto L8
    L16:
        throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
    }

    protected final void y(@Nullable Throwable r3) {
        if (this.c != null) goto L5;
        return;
    L5:
        if (this.j == true) goto L17;
        this.j = true;
        if ((r3 instanceof FacebookException) == false) goto L9;
        FacebookException r4 = (FacebookException) r3;
    L10:
        e r0 = this.c;
        if (r0 == null) goto L14;
        r0.a(null, r4);
    L14:
        dismiss();
        return;
    L9:
        r4 = new FacebookException(r3);
        goto L10
    }

    protected final void z(@Nullable Bundle r3) {
        e r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.j == true) goto L13;
        this.j = true;
        if (r0 == null) goto L10;
        r0.a(r3, null);
    L10:
        dismiss();
        return;
    }
}
