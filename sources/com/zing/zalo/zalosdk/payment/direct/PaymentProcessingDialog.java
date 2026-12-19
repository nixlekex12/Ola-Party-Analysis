package com.zing.zalo.zalosdk.payment.direct;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import com.live.party.R;
import com.zing.zalo.zalosdk.auth.internal.f;
import com.zing.zalo.zalosdk.core.log.Log;

/* JADX INFO: loaded from: classes10.dex */
public class PaymentProcessingDialog extends PaymentDialog implements DialogInterface.OnDismissListener {
    String LOG_TAG;
    Handler handler;
    public boolean isShow;
    boolean isTimeOut;
    OnCloseListener listener;
    Runnable runnable;
    int viewIndex;
    String zalosdk_processing;
    String zalosdk_success;
    String zalosdk_unsuccess;

    /* JADX INFO: renamed from: com.zing.zalo.zalosdk.payment.direct.PaymentProcessingDialog$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$zing$zalo$zalosdk$payment$direct$PaymentProcessingDialog$Status = null;

        static {
            int[] r0 = new int[Status.values().length];
            $SwitchMap$com$zing$zalo$zalosdk$payment$direct$PaymentProcessingDialog$Status = r0;
            r0[Status.PROCESSING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$zing$zalo$zalosdk$payment$direct$PaymentProcessingDialog$Status[Status.SUCCESS.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$zing$zalo$zalosdk$payment$direct$PaymentProcessingDialog$Status[Status.FAILED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$zing$zalo$zalosdk$payment$direct$PaymentProcessingDialog$Status[Status.TIMEOUT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public interface OnCloseListener {
        void onClose();
    }

    public static final enum Status extends Enum<Status> {
        private static final /* synthetic */ Status[] $VALUES = null;
        public static final Status FAILED = null;
        public static final Status PROCESSING = null;
        public static final Status SUCCESS = null;
        public static final Status TIMEOUT = null;

        static {
            Status r0 = new Status("PROCESSING", 0);
            PROCESSING = r0;
            Status r1 = new Status("SUCCESS", 1);
            SUCCESS = r1;
            Status r3 = new Status("FAILED", 2);
            FAILED = r3;
            Status r5 = new Status("TIMEOUT", 3);
            TIMEOUT = r5;
            $VALUES = new Status[]{r0, r1, r3, r5};
        }

        private Status(String r1, int r2) {
            super(r1, r2);
        }

        public static Status valueOf(String r1) {
            return (Status) Enum.valueOf(Status.class, r1);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    public PaymentProcessingDialog(Context r1, OnCloseListener r2) {
        super(r1);
        this.LOG_TAG = PaymentProcessingDialog.class.getSimpleName();
        this.isShow = false;
        this.isTimeOut = false;
        this.viewIndex = 0;
        this.runnable = new AnonymousClass1(this);
        this.handler = new Handler();
        this.listener = r2;
        setOnDismissListener(this);
        this.zalosdk_processing = f.a("zalosdk_processing");
        this.zalosdk_success = f.a("zalosdk_success");
        this.zalosdk_unsuccess = f.a("zalosdk_unsuccess");
    }

    private void autoClose() {
        this.handler.postDelayed(this.runnable, 3000);
    }

    private void showProcessingView() {
        Log.i("THREAD BEGIN", "PROCESSING!!");
        ((TextView) findViewById(R.id.zalosdk_message_ctl)).setText(this.zalosdk_processing);
        findViewById(R.id.zalosdk_status_ctl).setVisibility(8);
        findViewById(R.id.zalosdk_indicator_ctl).setVisibility(0);
        setCancelable(false);
        this.viewIndex = 0;
    }

    private void showSuccessView() {
        Log.i(this.LOG_TAG, "Show success dialog");
        ((TextView) findViewById(R.id.zalosdk_message_ctl)).setText(this.zalosdk_success);
        findViewById(R.id.zalosdk_indicator_ctl).setVisibility(8);
        ImageView r0 = (ImageView) findViewById(R.id.zalosdk_status_ctl);
        r0.setImageResource(R.drawable.zalosdk_ic_success);
        r0.setVisibility(0);
        setCancelable(true);
        this.viewIndex = 1;
        autoClose();
    }

    private void showTimeOutView() {
        Log.i("debuglog", "time out showview");
        findViewById(R.id.zalosdk_process_dialog_ctl).setVisibility(8);
        setCancelable(true);
        this.viewIndex = 1;
        this.handler.postDelayed(this.runnable, 1);
        this.isTimeOut = true;
    }

    private void showUnSuccessView() {
        ((TextView) findViewById(R.id.zalosdk_message_ctl)).setText(this.zalosdk_unsuccess);
        findViewById(R.id.zalosdk_indicator_ctl).setVisibility(8);
        ImageView r0 = (ImageView) findViewById(R.id.zalosdk_status_ctl);
        r0.setImageResource(R.drawable.zalosdk_ic_fail);
        r0.setVisibility(0);
        setCancelable(true);
        this.viewIndex = 1;
        autoClose();
    }

    @Override // android.app.Dialog
    public void hide() {
        Log.i(this.LOG_TAG, "hide loading!");
        super.hide();
    }

    public void hideView() {
        this.isShow = false;
        hide();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    @Override // com.zing.zalo.zalosdk.payment.direct.PaymentDialog, android.app.Dialog
    protected void onCreate(Bundle r1) {
        super.onCreate(r1);
        setContentView(R.layout.zalosdk_activity_processing);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface r2) {
        if (this.listener == null) goto L6;
        Log.i(PaymentProcessingDialog.class.getName(), "cancel");
        this.listener.onClose();
        return;
    }

    @Override // android.app.Dialog
    public void show() {
        Log.i(this.LOG_TAG, "show loading..");
        super.show();     // Catch: Exception -> L5
        return;
    L5:
        Log.i(this.LOG_TAG, "error can not show loading");
    }

    public void showView(Status r3) {
        show();
        this.isShow = true;
        int r4 = AnonymousClass2.$SwitchMap$com$zing$zalo$zalosdk$payment$direct$PaymentProcessingDialog$Status[r3.ordinal()];
        if (r4 != 1) goto L5;
        showProcessingView();
        return;
    L5:
        if (r4 != 2) goto L7;
        showSuccessView();
        return;
    L7:
        if (r4 != 3) goto L9;
        showUnSuccessView();
        return;
    L9:
        if (r4 != 4) goto L19;
        showTimeOutView();
        return;
    }

    public void updateProcessingTransactionView(String r2) {
        ((TextView) findViewById(R.id.zalosdk_message_ctl)).setText(r2);
    }
}
