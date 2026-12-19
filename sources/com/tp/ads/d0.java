package com.tp.ads;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import com.tp.adx.sdk.common.GlobalInner;
import com.tp.adx.sdk.ui.InnerActivity;
import com.tp.adx.sdk.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public class d0 extends Dialog {
    public Context a;
    public d b;

    public class a implements View.OnClickListener {
        public final /* synthetic */ d0 a;

        public a(d0 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            d r4 = this.a.b;
            if (r4 == null) goto L5;
            p r5 = (p) r4;
            InnerActivity r0 = r5.a;
            int r1 = InnerActivity.b0;
            r0.q();
            h0.a().h(r5.a.c);
        L5:
            this.a.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ d0 a;

        public b(d0 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            d r2 = this.a.b;
            if (r2 == null) goto L5;
            ((p) r2).a();
        L5:
            this.a.dismiss();
        }
    }

    public class c implements DialogInterface.OnCancelListener {
        public final /* synthetic */ d0 a;

        public c(d0 r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            d r2 = this.a.b;
            if (r2 == null) goto L5;
            ((p) r2).a();
        L5:
            this.a.dismiss();
        }
    }

    public interface d {
    }

    public d0(Context r1, d r2) {
        super(r1);
        this.a = r1;
        this.b = r2;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle r6) {
        super.onCreate(r6);
        setContentView(ResourceUtils.getLayoutIdByName(this.a, "tp_inner_dialog_skip"));
        getWindow().setBackgroundDrawableResource(R.color.transparent);
        DisplayMetrics r7 = new DisplayMetrics();
        Activity r0 = GlobalInner.getInstance().getActivity();
        if (r0 != null) goto L5;
        int r8 = 1080;
    L6:
        WindowManager.LayoutParams r1 = getWindow().getAttributes();
        r1.width = (int) (((double) r8) * 0.8d);
        r1.dimAmount = 0.5f;
        getWindow().setAttributes(r1);
        findViewById(ResourceUtils.getViewIdByName(this.a, "btn_closevideo")).setOnClickListener(new a(this));
        findViewById(ResourceUtils.getViewIdByName(this.a, "btn_keepplay")).setOnClickListener(new b(this));
        setOnCancelListener(new c(this));
        return;
    L5:
        r0.getWindowManager().getDefaultDisplay().getMetrics(r7);
        r8 = r7.widthPixels;
        goto L6
    }
}
