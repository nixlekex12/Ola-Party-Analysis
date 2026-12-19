package com.yy.hiyo.share.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.live.party.R;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes9.dex */
public class a implements com.yy.framework.core.ui.dialog.frame.f, View.OnClickListener, DialogInterface.OnDismissListener {
    private Dialog a;
    private View b;
    private CardView c;
    private FrameLayout d;
    private View f;
    private View g;
    private View h;
    private DialogInterface.OnDismissListener i;
    private boolean j;

    public a() {
    }

    private void a() {
        Dialog r0 = this.a;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.isShowing() == false) goto L9;
        this.a.dismiss();
        return;
    }

    public void b(boolean r2) {
        this.j = r2;
        Dialog r0 = this.a;
        if (r0 == null) goto L6;
        r0.setCanceledOnTouchOutside(r2);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public void c(View r1) {
        this.g = r1;
    }

    public void d(DialogInterface.OnDismissListener r1) {
        this.i = r1;
    }

    public void e(View r1) {
        this.h = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.t;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        this.a = r4;
        View r0 = LayoutInflater.from(r4.getContext()).inflate(R.layout.dialog_center_share, null);
        this.b = r0;
        r0.setOnClickListener(this);
        this.c = (CardView) this.b.findViewById(R.id.cv_content);
        this.d = (FrameLayout) this.b.findViewById(R.id.share_image_container);
        View r1 = this.b.findViewById(R.id.iv_cancel);
        this.f = r1;
        r1.setOnClickListener(this);
        View r2 = this.g;
        if (r2 != null) goto L5;
    L10:
        View r3 = this.h;
        if (r3 != null) goto L13;
    L18:
        r4.setOnDismissListener(this);
        r4.setCanceledOnTouchOutside(this.j);
        r4.setContentView(this.b);
        WindowManager.LayoutParams r5 = r4.getWindow().getAttributes();
        r5.width = w0.j(r4.getContext());
        r4.getWindow().setAttributes(r5);
        return;
    L13:
        if ((r3.getParent() instanceof ViewGroup) == true) goto L15;
    L17:
        this.d.addView(this.h);
        goto L18
    L15:
        if (this.h.getParent() == this.d) goto L18;
        ((ViewGroup) this.h.getParent()).removeView(this.h);
        goto L17
    L5:
        if ((r2.getParent() instanceof ViewGroup) == true) goto L7;
    L9:
        this.c.addView(this.g);
        goto L10
    L7:
        if (this.g.getParent() == this.c) goto L10;
        ((ViewGroup) this.g.getParent()).removeView(this.g);
        goto L9
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.iv_cancel) goto L6;
    L4:
        a();
        return;
    L6:
        if (r3 == this.b) goto L8;
        return;
    L8:
        if (this.j == true) goto L4;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface r4) {
        View r0 = this.g;
        if (r0 == null) goto L5;
        this.c.removeView(r0);
        this.g = null;
    L5:
        View r1 = this.h;
        if (r1 == null) goto L8;
        this.d.removeView(r1);
        this.h = null;
    L8:
        DialogInterface.OnDismissListener r2 = this.i;
        if (r2 == null) goto L12;
        r2.onDismiss(r4);
        return;
    }
}
