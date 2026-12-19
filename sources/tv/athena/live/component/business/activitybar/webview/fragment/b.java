package tv.athena.live.component.business.activitybar.webview.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;
import tv.athena.live.api.activitybar.bean.ActivityBarConfig;
import tv.athena.live.api.activitybar.bean.EntryData;
import tv.athena.live.api.activitybar.service.IJsApiModule;
import tv.athena.live.api.activitybar.service.IJsSupportWebApi;
import tv.athena.live.api.activitybar.service.IWebViewUIClient;
import tv.athena.live.utils.u;

/* JADX INFO: loaded from: classes12.dex */
public class b extends androidx.fragment.app.c implements IJsSupportWebApi {
    private h h;
    private DialogInterface.OnDismissListener i;
    private IWebViewUIClient j;
    protected String k;
    private long l;
    private long m;
    private String n;
    private c o;
    private Activity p;
    private ActivityBarConfig q;
    private int r;
    private int s;
    private int t;
    private String u;
    private boolean v;
    private boolean w;
    private View.OnClickListener x;

    class a extends Dialog {
        final /* synthetic */ b a;

        a(b r1, Context r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            tv.athena.live.utils.a.f("WebViewDialogFragment", "onBackPressed");
            if (b.b(this.a) == true) goto L6;
            super.onBackPressed();
            return;
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.component.business.activitybar.webview.fragment.b$b, reason: collision with other inner class name */
    class C2852b implements ValueCallback<String> {
        final /* synthetic */ b a;

        C2852b(b r1) {
            this.a = r1;
        }

        public void a(String r3) {
            tv.athena.live.utils.a.a("WebViewDialogFragment", "onReceiveValue: " + r3);
        }

        @Override // android.webkit.ValueCallback
        public /* bridge */ /* synthetic */ void onReceiveValue(String r1) {
            a(r1);
        }
    }

    public interface c {
        Dialog a();
    }

    public b() {
        this.r = -2;
        this.s = -1;
        this.t = -1;
        this.x = new tv.athena.live.component.business.activitybar.webview.fragment.a(this);
    }

    public static /* synthetic */ void a(b r0, View r1) {
        r0.d(r1);
    }

    static /* synthetic */ boolean b(b r0) {
        return r0.f();
    }

    private void c() {
        FrameLayout r0 = this.h.p();
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.w == false) goto L19;
        ActivityBarConfig r1 = this.q;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.getIConfigNavigation() == null) goto L22;
        View r2 = this.q.getIConfigNavigation().getTitleView();
        if (r2 == null) goto L14;
        r0.addView(r2, new FrameLayout.LayoutParams(-1, -1));
        r0.setVisibility(0);
    L14:
        View r3 = this.q.getIConfigNavigation().getBackView();
        if (r3 != null) goto L17;
        return;
    L17:
        if (r3.hasOnClickListeners() == true) goto L24;
        r3.setOnClickListener(this.x);
        return;
    L24:
        return;
    L22:
        return;
    L19:
        r0.setVisibility(8);
    }

    private /* synthetic */ void d(View r2) {
        tv.athena.live.utils.a.f("WebViewDialogFragment", "finishActivityListener clicked");
        if (f() == true) goto L6;
        dismissAllowingStateLoss();
        return;
    }

    public static b e(String r3, int r4, String r5) {
        b r0 = new b();
        Bundle r1 = new Bundle();
        r1.putString(RemoteMessageConst.Notification.URL, tv.athena.live.component.business.activitybar.webview.util.a.a(r3));
        r1.putInt("feature", r4);
        r1.putString("configUI", r5);
        r0.setArguments(r1);
        return r0;
    }

    private boolean f() {
        tv.athena.live.utils.a.f("WebViewDialogFragment", "站点默认回退方式  mPageDefBackStyle:" + this.k);
        if (tv.athena.util.c.a(this.k) == false) goto L5;
        this.k = "history";
    L5:
        String r0 = this.k;
        if (r0 != null) goto L8;
    L14:
        return false;
    L8:
        if (r0.equals("history") == false) goto L14;
        h r1 = this.h;
        if (r1 == null) goto L14;
        if (r1.getWebView().canGoBack() == false) goto L14;
        this.h.getWebView().goBack();
        return true;
    }

    private void g(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L24;
        return;
    L24:
        JSONObject r0 = new JSONObject(r6);     // Catch: JSONException -> L21
        this.v = r0.optBoolean("isFullScreen", false);     // Catch: JSONException -> L21
        this.w = r0.optBoolean("isShowTitle", false);     // Catch: JSONException -> L21
        int r7 = r0.optInt("width", -2);     // Catch: JSONException -> L21
        int r2 = u.b(this.p);     // Catch: JSONException -> L21
        if (r7 <= (-2)) goto L10;
        if (r7 > r2) goto L10;
        this.t = r7;     // Catch: JSONException -> L21
    L11:
        int r8 = r0.optInt("height", -2);     // Catch: JSONException -> L21
        int r3 = u.a(this.p);     // Catch: JSONException -> L21
        if (this.v == false) goto L14;
        this.s = -1;     // Catch: JSONException -> L21
    L19:
        this.r = r0.optInt("style");     // Catch: JSONException -> L21
        this.u = r0.optString("gravity");     // Catch: JSONException -> L21
        return;
    L14:
        if (r8 <= (-2)) goto L18;
        if (r8 > r3) goto L18;
        this.s = r8;     // Catch: JSONException -> L21
    L18:
        this.s = r3 / 2;     // Catch: JSONException -> L21
    L10:
        this.t = -1;     // Catch: JSONException -> L21
    L21:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
    public void closePopupWebView() {
        dismissAllowingStateLoss();
    }

    @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
    public void configNavigation(String r2, IJsApiModule.IJSCallback r3) {
        ActivityBarConfig r0 = this.q;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getIConfigNavigation() == null) goto L9;
        this.q.getIConfigNavigation().configNavigation(r2, r3);
        return;
    }

    @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
    @Nullable
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
    public String getBroadcastData() {
        return null;
    }

    @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
    public EntryData getEntryData() {
        return null;
    }

    @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
    public String getOwnerName() {
        return this.n;
    }

    @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
    public long getOwnerUid() {
        return this.l;
    }

    @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
    public long getSid() {
        return this.m;
    }

    public void h(ActivityBarConfig r1) {
        this.q = r1;
    }

    @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
    public void hideProgressDialog() {
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.hideLoading();
        return;
    }

    public void i(String r1) {
        this.n = r1;
    }

    public void j(long r1) {
        this.l = r1;
    }

    public void k(long r1) {
        this.m = r1;
    }

    @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
    public void loadJavascript(String r3) {
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.loadJavaScript(r3, new C2852b(this));
        return;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle r2) {
        super.onActivityCreated(r2);
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.onActivityCreated(r2);
        return;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int r2, int r3, Intent r4) {
        super.onActivityResult(r2, r3, r4);
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.onActivityResult(r2, r3, r4);
        return;
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onAttach(Context r6) {
        super.onAttach(r6);
        this.p = getActivity();
        if (this.h != null) goto L9;
        Bundle r0 = getArguments();
        int r1 = 0;
        String r2 = "";
        if (r0 == null) goto L7;
        String r3 = r0.getString(RemoteMessageConst.Notification.URL, "");
        int r4 = r0.getInt("feature");
        g(r0.getString("configUI", ""));
        r2 = r3;
        r1 = r4;
    L7:
        h r5 = h.B(getActivity(), r2, r1);
        this.h = r5;
        r5.E(this.q);
        this.h.onAttach(r6);
        this.h.setWebViewUIClient(this.j);
        return;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r2) {
        super.onConfigurationChanged(r2);
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.onConfigurationChanged(r2);
        return;
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle r2) {
        super.onCreate(r2);
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.setIJsSupportWebApi(this);
        this.h.onCreate(r2);
        return;
    }

    @Override // androidx.fragment.app.c
    @NonNull
    public Dialog onCreateDialog(Bundle r4) {
        c r5 = this.o;
        if (r5 != null) goto L5;
        int r0 = 80;
        if (TextUtils.isEmpty(this.u) == true) goto L15;
        String r6 = this.u;
        r6.hashCode();
        if (r6.equals("TOP") == false) goto L11;
        r0 = 48;
        goto L15
    L11:
        if (r6.equals("CENTER") == false) goto L15;
        r0 = 17;
    L15:
        a r7 = new a(this, getActivity());
        r7.requestWindowFeature(1);
        r7.setCanceledOnTouchOutside(true);
        Window r1 = r7.getWindow();
        r1.setDimAmount(0.2f);
        WindowManager.LayoutParams r2 = r1.getAttributes();
        r2.gravity = r0;
        r2.width = -1;
        r1.setAttributes(r2);
        return r7;
    L5:
        return r5.a();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, @Nullable Bundle r4) {
        View r5 = this.h.onCreateView(r2, r3, r4);
        c();
        return r5;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.onDestroy();
        return;
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.onDestroyView();
        return;
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.setIJsSupportWebApi(null);
        this.h.onDetach();
        this.h.setWebViewUIClient(null);
        this.h = null;
        return;
    }

    @Override // androidx.fragment.app.c, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface r2) {
        super.onDismiss(r2);
        DialogInterface.OnDismissListener r0 = this.i;
        if (r0 == null) goto L6;
        r0.onDismiss(r2);
        return;
    }

    @Override // androidx.fragment.app.Fragment
    public void onInflate(Context r2, AttributeSet r3, Bundle r4) {
        super.onInflate(r2, r3, r4);
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.onInflate(r2, r3, r4);
        return;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ViewGroup.LayoutParams r0 = getView().getLayoutParams();
        r0.height = this.s;
        r0.width = this.t;
        getView().setLayoutParams(r0);
        h r1 = this.h;
        if (r1 == null) goto L6;
        r1.onResume();
        return;
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.onStart();
        return;
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.onStop();
        return;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View r2, @Nullable Bundle r3) {
        this.h.onViewCreated(r2, r3);
    }

    @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
    public void showPopupWebView(String r1, String r2) {
    }

    @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
    public void showProgressDialog(String r1, boolean r2, int r3) {
        h r4 = this.h;
        if (r4 == null) goto L6;
        r4.showLoading();
        return;
    }
}
