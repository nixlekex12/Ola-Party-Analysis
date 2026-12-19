package com.zing.zalo.zalosdk.oauth;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.zing.zalo.zalosdk.oauth.model.ErrorResponse;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class OpenAPIActivity extends Activity {
    LoginListener a;

    private class LoginListener extends OAuthCompleteListener {
        String a;
        boolean b;
        final /* synthetic */ OpenAPIActivity c;

        public LoginListener(OpenAPIActivity r1, String r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.zing.zalo.zalosdk.oauth.OAuthCompleteListener
        public void onAuthenError(ErrorResponse r5) {
            super.onAuthenError(r5);
            int r0 = r5.getErrorCode();
            String r6 = r5.getErrorMsg();
            if (OpenAPIService.getInstance().b == null) goto L7;
            ZaloPluginCallback r1 = OpenAPIService.getInstance().b.get();
            if (r1 == null) goto L7;
            r1.onResult(false, r0, r6, "");
        L7:
            this.c.finish();
        }

        @Override // com.zing.zalo.zalosdk.oauth.OAuthCompleteListener
        public void onGetOAuthComplete(OauthResponse r7) {
            super.onGetOAuthComplete(r7);
            OpenAPIService r0 = OpenAPIService.getInstance();
            WeakReference<ZaloPluginCallback> r8 = r0.b;
            if (r8 == null) goto L8;
            ZaloPluginCallback r3 = r8.get();
            Context r1 = r0.c.get();
            if (r3 == null) goto L8;
            if (r1 == null) goto L8;
            String r4 = this.a;
            r0._shareTo = r4;
            boolean r5 = this.b;
            r0._autoBack = r5;
            r0.a(r1, r0.d, r3, r4, r5);
        L8:
            this.c.finish();
        }
    }

    public OpenAPIActivity() {
    }

    @Override // android.app.Activity
    protected void onActivityResult(int r2, int r3, Intent r4) {
        super.onActivityResult(r2, r3, r4);
        ZaloSDK.Instance.onActivityResult(this, r2, r3, r4);
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r5) {
        super.onCreate(r5);
        Intent r6 = getIntent();
        boolean r0 = r6.getBooleanExtra("login_from_share_feed", false);
        String r2 = r6.getStringExtra("share_to");
        boolean r1 = r6.getBooleanExtra("autoBack", false);
        String r7 = r6.getStringExtra("code_challenge");
        if (r0 == false) goto L6;
        LoginListener r3 = new LoginListener(this, r2, r1);
        this.a = r3;
        ZaloSDK.Instance.authenticateZaloPlugin(this, r7, r3);
        return;
    }
}
