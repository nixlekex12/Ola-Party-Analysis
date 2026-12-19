package com.zing.zalo.zalosdk.payment.direct;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

/* JADX INFO: loaded from: classes10.dex */
public class PaymentDialog extends Dialog {
    private Object tag;

    public PaymentDialog(Context r1) {
        super(r1);
    }

    public Object getTag() {
        return this.tag;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        getWindow().addFlags(6815872);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        requestWindowFeature(1);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setCancelable(false);
    }

    public void setTag(Object r1) {
        this.tag = r1;
    }
}
