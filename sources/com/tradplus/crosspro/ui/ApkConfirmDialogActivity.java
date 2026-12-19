package com.tradplus.crosspro.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.common.util.ResourceUtils;
import com.tradplus.ads.pushcenter.event.EventSendMessageUtil;
import com.tradplus.crosspro.manager.CPAdManager;

/* JADX INFO: loaded from: classes4.dex */
public class ApkConfirmDialogActivity extends Activity {
    public static String adSourceId;
    public static CPAdResponse cpAd;
    public static String requestId;
    public static String url;
    private AlertDialog alertDialog;

    class a implements View.OnClickListener {
        final /* synthetic */ ApkConfirmDialogActivity a;

        a(ApkConfirmDialogActivity r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r7) {
            EventSendMessageUtil.getInstance().sendDownloadApkConfirm(this.a, ApkConfirmDialogActivity.cpAd.getCampaign_id(), ApkConfirmDialogActivity.cpAd.getAd_id(), "1", ApkConfirmDialogActivity.adSourceId);
            ApkConfirmDialogActivity.access$000(this.a).dismiss();
            this.a.finish();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ ApkConfirmDialogActivity a;

        b(ApkConfirmDialogActivity r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r7) {
            EventSendMessageUtil.getInstance().sendDownloadApkConfirm(this.a, ApkConfirmDialogActivity.cpAd.getCampaign_id(), ApkConfirmDialogActivity.cpAd.getAd_id(), "2", ApkConfirmDialogActivity.adSourceId);
            CPAdManager.getInstance(this.a.getApplicationContext()).realStartDownloadApp(ApkConfirmDialogActivity.adSourceId, ApkConfirmDialogActivity.cpAd, ApkConfirmDialogActivity.url);
            this.a.finish();
        }
    }

    public ApkConfirmDialogActivity() {
    }

    static /* synthetic */ AlertDialog access$000(ApkConfirmDialogActivity r0) {
        return r0.alertDialog;
    }

    public static void start(Context r0, String r1, CPAdResponse r2, String r3, String r4) {
        requestId = r1;
        cpAd = r2;
        url = r3;
        adSourceId = r4;
        Intent r5 = new Intent(r0, ApkConfirmDialogActivity.class);
        r5.addFlags(268435456);
        r0.startActivity(r5);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle r7) {
        super.onCreate(r7);
        View r8 = View.inflate(this, ResourceUtils.getLayoutIdByName(this, "cp_alert_dialog_view"), null);
        AlertDialog r0 = new AlertDialog.Builder(this).create();
        this.alertDialog = r0;
        r0.setView(r8);
        Window r1 = this.alertDialog.getWindow();
        Display r2 = getWindowManager().getDefaultDisplay();
        r1.setGravity(17);
        r1.setFlags(8, 8);
        this.alertDialog.show();
        int r3 = PrivacyDataInfo.getInstance().getOrientationInt();
        int r4 = r2.getWidth();
        if (r3 != 1) goto L5;
        double r5 = r4;
        double r6 = 0.8d;
    L6:
        r1.setLayout((int) (r5 * r6), -2);
        Button r9 = (Button) r8.findViewById(ResourceUtils.getViewIdByName(this, "btn_cancel"));
        Button r10 = (Button) r8.findViewById(ResourceUtils.getViewIdByName(this, "btn_login"));
        r9.setOnClickListener(new a(this));
        r10.setOnClickListener(new b(this));
        return;
    L5:
        r5 = r4;
        r6 = 0.5d;
        goto L6
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        requestId = null;
        cpAd = null;
        url = null;
        adSourceId = null;
        AlertDialog r0 = this.alertDialog;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r3, KeyEvent r4) {
        Log.i("confirm dialog", "onKeyDown: ");
        if (4 != r3) goto L7;
        return true;
    L7:
        return super.onKeyDown(r3, r4);
    }
}
