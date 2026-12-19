package com.yy.hiyo.tools.revenue.calculator.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes9.dex */
public class e extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {
    private View a;
    private Context b;

    class a implements View.OnClickListener {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    public e(@NonNull Context r2) {
        super(r2, R.style.normal_yydialog);
        this.b = r2;
        p();
    }

    private void p() {
        this.a = View.inflate(this.b, R.layout.dialog_calculator_level_up, null);
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams((w0.j(this.b) * 5) / 6, -2);
        setContentView(this.a, r0);
        this.a.findViewById(R.id.btn_ok).setOnClickListener(new a(this));
    }
}
