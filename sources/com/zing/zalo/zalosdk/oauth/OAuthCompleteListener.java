package com.zing.zalo.zalosdk.oauth;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.oauth.model.ErrorResponse;

/* JADX INFO: loaded from: classes10.dex */
public class OAuthCompleteListener {

    class a implements DialogInterface.OnClickListener {
        final /* synthetic */ Context a;

        a(OAuthCompleteListener r1, Context r2) {
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r1, int r2) {
            AppInfo.launchMarketApp(this.a, "com.zing.zalo");
        }
    }

    class b implements DialogInterface.OnClickListener {
        b(OAuthCompleteListener r1) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r1, int r2) {
            r1.dismiss();
        }
    }

    class c implements DialogInterface.OnClickListener {
        final /* synthetic */ Context a;

        c(OAuthCompleteListener r1, Context r2) {
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r1, int r2) {
            AppInfo.launchMarketApp(this.a, "com.zing.zalo");
        }
    }

    class d implements DialogInterface.OnClickListener {
        d(OAuthCompleteListener r1) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r1, int r2) {
            r1.dismiss();
        }
    }

    public OAuthCompleteListener() {
    }

    public void onAuthenError(ErrorResponse r1) {
    }

    public void onFinishLoading() {
    }

    public void onGetOAuthComplete(OauthResponse r1) {
    }

    public void onGetPermissionData(int r1) {
    }

    public void onProtectAccComplete(int r1, String r2, Dialog r3) {
    }

    protected void onRequestAccountProtect(int r1, String r2) {
    }

    public void onSkipProtectAcc(Dialog r1) {
    }

    public void onStartLoading() {
    }

    public void onZaloNotInstalled(Context r5) {
        AlertDialog.Builder r0 = new AlertDialog.Builder(r5);
        r0.setMessage(ZaloSDK.Instance.getLocalizedString().getZaloNotInstalledMessage()).setPositiveButton(ZaloSDK.Instance.getLocalizedString().getInstallMessage(), new c(this, r5));
        r0.setNegativeButton(ZaloSDK.Instance.getLocalizedString().getCancelMessage(), new d(this));
        r0.setCancelable(false).show();
    }

    public void onZaloOutOfDate(Context r5) {
        AlertDialog.Builder r0 = new AlertDialog.Builder(r5);
        r0.setMessage(ZaloSDK.Instance.getLocalizedString().getZaloOauthOfDateMessage()).setPositiveButton(ZaloSDK.Instance.getLocalizedString().getUpdateMessage(), new a(this, r5));
        r0.setNegativeButton(ZaloSDK.Instance.getLocalizedString().getCancelMessage(), new b(this));
        r0.setCancelable(false).show();
    }
}
