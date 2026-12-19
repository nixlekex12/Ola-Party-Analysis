package com.zing.zalo.zalosdk.payment.direct;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;

/* JADX INFO: loaded from: classes10.dex */
public class PaymentAlertDialog extends PaymentDialog implements View.OnClickListener {
    OnCancelListener cancelListener;
    boolean hideOkButton;
    OnOkListener listener;
    String okTitle;
    String title;

    public interface OnCancelListener {
        void onCancel();
    }

    public interface OnOkListener {
        void onOK();
    }

    public PaymentAlertDialog(Context r1) {
        super(r1);
        this.cancelListener = null;
        this.listener = null;
        this.hideOkButton = false;
    }

    public PaymentAlertDialog(Context r1, OnOkListener r2) {
        super(r1);
        this.cancelListener = null;
        this.hideOkButton = false;
        this.listener = r2;
    }

    public PaymentAlertDialog(Context r1, OnOkListener r2, OnCancelListener r3) {
        super(r1);
        this.hideOkButton = false;
        this.listener = r2;
        this.cancelListener = r3;
    }

    public void hideOkButton(boolean r1) {
        this.hideOkButton = r1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        int r3 = r2.getId();
        if (r3 != R.id.zalosdk_ok_ctl) goto L8;
        dismiss();
        OnOkListener r4 = this.listener;
        if (r4 == null) goto L13;
        r4.onOK();
        return;
    L13:
        return;
    L8:
        if (r3 != R.id.zalosdk_cancel_ctl) goto L15;
        dismiss();
        OnCancelListener r5 = this.cancelListener;
        if (r5 == null) goto L16;
        r5.onCancel();
        return;
    L16:
        return;
    }

    @Override // com.zing.zalo.zalosdk.payment.direct.PaymentDialog, android.app.Dialog
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        setContentView(R.layout.zalosdk_activity_alert);
        findViewById(R.id.zalosdk_ok_ctl).setOnClickListener(this);
        if (TextUtils.isEmpty(this.okTitle) == true) goto L6;
        ((TextView) findViewById(R.id.zalosdk_ok_ctl)).setText(this.okTitle);
    L6:
        if (this.cancelListener != null) goto L8;
        findViewById(R.id.button_devider).setVisibility(8);
        findViewById(R.id.zalosdk_cancel_ctl).setVisibility(8);
        findViewById(R.id.zalosdk_cancel_ctl).setOnClickListener(null);
        return;
    L8:
        findViewById(R.id.button_devider).setVisibility(0);
        findViewById(R.id.zalosdk_cancel_ctl).setVisibility(0);
        findViewById(R.id.zalosdk_cancel_ctl).setOnClickListener(this);
    }

    public void setOkButtonTitle(String r1) {
        this.okTitle = r1;
    }

    public void setOnOkListener(OnOkListener r1) {
        this.listener = r1;
    }

    public void setTitle(String r1) {
        this.title = r1;
    }

    public void showAlert(String r2) {
        show();
        ((TextView) findViewById(R.id.zalosdk_message_ctl)).setText(r2);
        View r3 = findViewById(R.id.zalosdk_ok_ctl);
        if (this.hideOkButton == false) goto L5;
        int r0 = 8;
    L6:
        r3.setVisibility(r0);
        setCancelable(true);
        TextView r4 = (TextView) findViewById(R.id.text_title_alert);
        if (r4 == null) goto L10;
        r4.setText(this.title);
        return;
    L10:
        return;
    L5:
        r0 = 0;
        goto L6
    }
}
