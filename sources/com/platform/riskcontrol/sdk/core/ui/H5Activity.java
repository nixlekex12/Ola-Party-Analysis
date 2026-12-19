package com.platform.riskcontrol.sdk.core.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.appcompat.app.AppCompatActivity;
import com.live.party.R;
import com.platform.riskcontrol.sdk.core.RiskVerifyLayout;
import com.platform.riskcontrol.sdk.core.anti.c;
import com.platform.riskcontrol.sdk.core.k;

/* JADX INFO: loaded from: classes4.dex */
public class H5Activity extends AppCompatActivity {
    private RiskVerifyLayout j;
    private ResultReceiver k;
    private String l;
    private volatile boolean m;
    private long n;

    public H5Activity() {
        this.m = true;
    }

    public static /* synthetic */ void a(H5Activity r0, String r1) {
        r0.h(r1);
    }

    public static /* synthetic */ void b(H5Activity r0, k r1, int r2) {
        r0.i(r1, r2);
    }

    private void g() {
        Intent r0 = getIntent();
        this.n = System.currentTimeMillis();
        if (r0 == null) goto L6;
        this.k = (ResultReceiver) r0.getParcelableExtra(com.platform.riskcontrol.sdk.core.constant.a.a);
        this.l = r0.getStringExtra(com.platform.riskcontrol.sdk.core.constant.a.e);
        final String r1 = r0.getStringExtra(com.platform.riskcontrol.sdk.core.constant.a.g);
        c.b().execute(new a(this, r1));
        return;
    }

    private /* synthetic */ void h(String r3) {
        this.j.f(r3, new b(this));
    }

    private /* synthetic */ void i(k r7, int r8) {
        if (r8 != 0) goto L5;
        this.m = false;
        Bundle r1 = new Bundle();
        r1.putString(com.platform.riskcontrol.sdk.core.constant.a.b, r7.b());
        r1.putInt(com.platform.riskcontrol.sdk.core.constant.a.c, r8);
        r1.putString(com.platform.riskcontrol.sdk.core.constant.a.d, "challenge is success!");
        r1.putString(com.platform.riskcontrol.sdk.core.constant.a.e, this.l);
        r1.putLong(com.platform.riskcontrol.sdk.core.constant.a.f, System.currentTimeMillis() - this.n);
        this.k.send(0, r1);
        finish();
        return;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle r1) {
        super.onCreate(r1);
        setFinishOnTouchOutside(true);
        setContentView(R.layout.activity_dialog);
        this.j = (RiskVerifyLayout) findViewById(R.id.webview_verify);
        g();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.m == false) goto L6;
        Bundle r0 = new Bundle();
        r0.putString(com.platform.riskcontrol.sdk.core.constant.a.b, "");
        r0.putInt(com.platform.riskcontrol.sdk.core.constant.a.c, -2);
        r0.putString(com.platform.riskcontrol.sdk.core.constant.a.d, "user cancel challenge!");
        r0.putString(com.platform.riskcontrol.sdk.core.constant.a.e, this.l);
        r0.putLong(com.platform.riskcontrol.sdk.core.constant.a.f, System.currentTimeMillis() - this.n);
        this.k.send(-1, r0);
        return;
    }
}
