package com.zing.zalo.zalosdk.oauth;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.s;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.zing.zalo.zalosdk.auth.internal.c;
import com.zing.zalo.zalosdk.auth.internal.d;
import com.zing.zalo.zalosdk.auth.internal.e;
import com.zing.zalo.zalosdk.core.helper.Utils;
import com.zing.zalo.zalosdk.core.log.Log;
import com.zing.zalo.zalosdk.oauth.model.LoginResponse;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class WebLoginActivity extends FragmentActivity implements c.a, View.OnClickListener {
    d a;
    e b;
    int c;
    TextView d;
    ImageView e;
    boolean f;
    String g;
    String h;
    String i;

    public WebLoginActivity() {
    }

    public static Intent a(Context r2, boolean r3, String r4, String r5, String r6) {
        Intent r0 = new Intent(r2, WebLoginActivity.class);
        r0.putExtra("registerOnly", r3);
        r0.putExtra("codeChallenge", r4);
        r0.putExtra("appExtInfo", r5);
        r0.putExtra("state", r6);
        return r0;
    }

    private void b() {
        Window r0 = getWindow();
        r0.clearFlags(67108864);
        r0.addFlags(Integer.MIN_VALUE);
        r0.setStatusBarColor(ContextCompat.getColor(this, R.color.zing_pressed));
    }

    private void c() {
        this.a = d.a(this.g, this.h, this.i);
        s r0 = getSupportFragmentManager().beginTransaction();
        r0.q(this.c, this.a, "login-fragment");
        r0.i();
    }

    @Override // com.zing.zalo.zalosdk.auth.internal.c.a
    public void a() {
        ImageView r0 = this.e;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        return;
    }

    @Override // com.zing.zalo.zalosdk.auth.internal.c.a
    public void a(LoginResponse r8) {
        Intent r1 = new Intent();
        r1.putExtra("error", r8.getError());
        r1.putExtra("uid", r8.getUid());
        r1.putExtra("code", r8.getOauth());
        r1.putExtra("isRegister", r8.isRegister());
        JSONObject r2 = new JSONObject();
        JSONObject r3 = new JSONObject();
        if (TextUtils.isEmpty(r8.getExtInfo()) == true) goto L21;
        r3.put("ext_info", new JSONObject(r8.getExtInfo()));     // Catch: JSONException -> L20
    L21:
        r3.put("viewer", r8.getViewer());     // Catch: JSONException -> L16
        r3.put("state", r8.getState());     // Catch: JSONException -> L16
        r3.put("display_name", r8.getName());     // Catch: JSONException -> L16
        r3.put("zprotect", r8.getZprotect());     // Catch: JSONException -> L16
        r2.put(RemoteMessageConst.DATA, r3);     // Catch: JSONException -> L16
    L18:
        r1.putExtra(RemoteMessageConst.DATA, r2.toString());
        r1.putExtra("isWebview", true);
        setResult(-1, r1);
        finish();
        return;
    L16:
        e = move-exception;
        Log.w("onLoginCompleted", new Object[]{e});
        goto L18
    }

    @Override // com.zing.zalo.zalosdk.auth.internal.c.a
    public void a(String r2) {
        TextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    @Override // com.zing.zalo.zalosdk.auth.internal.c.a
    public void b(LoginResponse r7) {
        Intent r1 = new Intent();
        r1.putExtra("error", r7.getError());
        JSONObject r2 = new JSONObject();
        JSONObject r3 = new JSONObject();
        r3.put("errorMsg", r7.getErrorMsg());     // Catch: JSONException -> L11
        r3.put("error_description", r7.getErrorDescription());     // Catch: JSONException -> L11
        r3.put("error_reason", r7.getErrorReason());     // Catch: JSONException -> L11
        r3.put("from_source", r7.getFromSource());     // Catch: JSONException -> L11
        r2.put(RemoteMessageConst.DATA, r3);     // Catch: JSONException -> L11
    L13:
        r1.putExtra(RemoteMessageConst.DATA, r2.toString());
        setResult(-1, r1);
        finish();
        return;
    L11:
        e = move-exception;
        Log.e("onLoginFailed", e);
        goto L13
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int r2, int r3, Intent r4) {
        super.onActivityResult(r2, r3, r4);
        ZaloSDK.Instance.onActivityResult(this, r2, r3, r4);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ImageView r0 = this.e;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVisibility() != 0) goto L9;
        super.onBackPressed();
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2 != this.e) goto L6;
        Utils.hideSoftKeyboard(this);
        onBackPressed();
        return;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle r4) {
        super.onCreate(r4);
        b();
        this.f = getIntent().getBooleanExtra("registerOnly", false);
        this.g = getIntent().getStringExtra("codeChallenge");
        this.h = getIntent().getStringExtra("state");
        this.i = getIntent().getStringExtra("appExtInfo");
        setContentView(Utils.getResourceId(this, "zalosdk_activity_zalo_web_login", "layout"));
        int r0 = Utils.getResourceId(this, "zalosdk_weblogin_container", "id");
        this.c = r0;
        FrameLayout r1 = (FrameLayout) findViewById(r0);
        this.d = (TextView) findViewById(Utils.getResourceId(this, "zalosdk_txt_title", "id"));
        ImageView r2 = (ImageView) findViewById(Utils.getResourceId(this, "zalosdk_back_control", "id"));
        this.e = r2;
        r2.setOnClickListener(this);
        if (r4 == null) goto L5;
        return;
    L5:
        if (this.f == false) goto L7;
        this.b = e.b();
        s r5 = getSupportFragmentManager().beginTransaction();
        r5.q(this.c, this.b, "register-fragment");
        r5.h();
        return;
    L7:
        c();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
