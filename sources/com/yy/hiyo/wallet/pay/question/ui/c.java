package com.yy.hiyo.wallet.pay.question.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class c extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {
    private Context a;
    private com.yy.hiyo.wallet.pay.question.adapter.b b;
    private RecyclerView c;
    private View d;
    private YYTextView f;

    class a implements View.OnClickListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    public c(Context r2, DialogInterface.OnDismissListener r3) {
        super(r2, R.style.Dialog_Fullscreen);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        this.a = r2;
        createView();
        setOnDismissListener(r3);
    }

    private void createView() {
        View r0 = View.inflate(this.a, R.layout.layout_question_center_panel, null);
        this.d = r0;
        this.c = (RecyclerView) r0.findViewById(R.id.question_list);
        this.f = (YYTextView) this.d.findViewById(R.id.tittle);
        this.b = new com.yy.hiyo.wallet.pay.question.adapter.b(this.a);
        setContentView(this.d);
        Window r1 = getWindow();
        WindowManager.LayoutParams r2 = r1.getAttributes();
        r2.height = -2;
        r1.setGravity(80);
        r1.setAttributes(r2);
        getWindow().setWindowAnimations(R.style.DialogAnimation);
        GridLayoutManager r3 = new GridLayoutManager(this.a, 2);
        this.c.setLayoutManager(r3);
        this.c.setAdapter(this.b);
        this.d.findViewById(R.id.btnClose).setOnClickListener(new a(this));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.wallet.pay.stats.a.s();
    }

    public void p(List<com.yy.hiyo.wallet.pay.question.bean.a> r2) {
        this.b.v(r2);
    }

    public void r(com.yy.hiyo.wallet.pay.question.adapter.a r2) {
        this.b.w(r2);
    }
}
