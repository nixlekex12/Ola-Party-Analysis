package com.yy.hiyo.wallet.pay.question.ui;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes9.dex */
public class a extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {
    private Context a;
    private View b;
    private YYTextView c;
    private com.yy.hiyo.wallet.pay.question.a d;
    private int f;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.pay.question.ui.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC2497a implements View.OnClickListener {
        final /* synthetic */ a a;

        ViewOnClickListenerC2497a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (a.p(this.a) == null) goto L6;
            a.p(this.a).a(a.r(this.a), "");
            return;
        }
    }

    public a(Context r2, com.yy.hiyo.wallet.pay.question.a r3) {
        super(r2, R.style.Dialog_Fullscreen);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        this.a = r2;
        this.d = r3;
        createView();
    }

    private void createView() {
        View r0 = View.inflate(this.a, R.layout.layout_feedback_success, null);
        this.b = r0;
        this.c = (YYTextView) r0.findViewById(R.id.faq_btn);
        getWindow().setWindowAnimations(R.style.DialogAnimation);
        setContentView(this.b);
        Window r1 = getWindow();
        WindowManager.LayoutParams r2 = r1.getAttributes();
        r2.height = -2;
        r1.setGravity(80);
        r1.setAttributes(r2);
        this.c.setOnClickListener(new ViewOnClickListenerC2497a(this));
    }

    static /* synthetic */ com.yy.hiyo.wallet.pay.question.a p(a r0) {
        return r0.d;
    }

    static /* synthetic */ int r(a r0) {
        return r0.f;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.wallet.pay.question.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.onDismiss();
        return;
    }

    public void s() {
        this.c.setVisibility(8);
    }

    public void v(int r2) {
        this.f = r2;
        if (r2 != 0) goto L7;
        YYTextView r3 = this.c;
        int r0 = R.string.short_tip_sim_recharge;
    L5:
        r3.setText(x0.k(r0));
    L9:
        this.c.setVisibility(0);
        return;
    L7:
        if (r2 != 5) goto L9;
        r3 = this.c;
        r0 = R.string.short_tip_bind_creit;
        goto L5
    }
}
