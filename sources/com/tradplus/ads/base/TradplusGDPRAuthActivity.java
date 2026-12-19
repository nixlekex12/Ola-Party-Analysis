package com.tradplus.ads.base;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.util.PrivacyDataInfo;

/* JADX INFO: loaded from: classes4.dex */
public class TradplusGDPRAuthActivity extends Activity {
    public static ATGDPRAuthCallback mCallback;
    String mCurrentUrl;
    PrivacyPolicyView mPrivacyPolicyView;

    static {
    }

    public TradplusGDPRAuthActivity() {
    }

    static /* synthetic */ String access$000() {
        return "TradplusGDPRAuthActivity";
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        String r4 = getIntent().getStringExtra("gdpr_url");     // Catch: Exception -> L13
        if (TextUtils.isEmpty(r4) == true) goto L6;
    L5:
        this.mCurrentUrl = r4;     // Catch: Exception -> L13
        if (PrivacyDataInfo.getInstance().getOrientationInt() != 2) goto L10;
        setRequestedOrientation(6);     // Catch: Exception -> L13
    L11:
        Log.i("TradplusGDPRAuthActivity", "onCreate: ");     // Catch: Exception -> L13
        PrivacyPolicyView r0 = new PrivacyPolicyView(this);     // Catch: Exception -> L13
        this.mPrivacyPolicyView = r0;     // Catch: Exception -> L13
        r0.setClickCallbackListener(new AnonymousClass1(this));     // Catch: Exception -> L13
        Log.i("TradplusGDPRAuthActivity", "onCreate mPrivacyPolicyView: " + this.mPrivacyPolicyView);     // Catch: Exception -> L13
        setContentView(this.mPrivacyPolicyView);     // Catch: Exception -> L13
        this.mPrivacyPolicyView.loadPolicyUrl(this.mCurrentUrl);     // Catch: Exception -> L13
        return;
    L10:
        setRequestedOrientation(7);     // Catch: Exception -> L13
        goto L11
    L6:
        Log.i("PrivacyPolicyView", "currentUrl is null");     // Catch: Exception -> L13
        r4 = "file:////android_asset/privacy_policy_setting";
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        PrivacyPolicyView r0 = this.mPrivacyPolicyView;
        if (r0 == null) goto L5;
        r0.destory();
    L5:
        mCallback = null;
        super.onDestroy();
    }
}
