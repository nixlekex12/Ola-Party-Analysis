package com.yy.hiyo.wallet.pay;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public class k extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {
    private final Context a;
    private View b;
    private YYTextView c;
    private YYTextView d;
    private l f;

    class a implements View.OnClickListener {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (k.p(this.a) == null) goto L6;
            k.p(this.a).a();
            this.a.dismiss();
            return;
        }
    }

    public k(@NonNull Context r2, l r3) {
        super(r2, R.style.Dialog_Fullscreen);
        setCancelable(true);
        this.f = r3;
        this.a = r2;
        setCanceledOnTouchOutside(true);
        createView();
    }

    private void createView() {
        View r0 = View.inflate(this.a, R.layout.layout_recharge_result_prompt, null);
        this.b = r0;
        this.c = (YYTextView) r0.findViewById(R.id.payment_btn);
        this.d = (YYTextView) this.b.findViewById(R.id.tis_desc);
        getWindow().setWindowAnimations(R.style.DialogAnimation);
        setContentView(this.b);
        Window r1 = getWindow();
        WindowManager.LayoutParams r2 = r1.getAttributes();
        r2.height = -2;
        r1.setGravity(80);
        r1.setAttributes(r2);
        this.c.setOnClickListener(new a(this));
    }

    static /* synthetic */ l p(k r0) {
        return r0.f;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l r0 = this.f;
        if (r0 == null) goto L6;
        r0.onDismiss();
        return;
    }

    public void r(String r2) {
        YYTextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }
}
