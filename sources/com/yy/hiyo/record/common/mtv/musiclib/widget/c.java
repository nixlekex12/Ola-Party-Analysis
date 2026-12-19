package com.yy.hiyo.record.common.mtv.musiclib.widget;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;

/* JADX INFO: loaded from: classes9.dex */
public class c implements f {
    private boolean a;
    private boolean b;

    class a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ c b;

        a(c r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    public c() {
        this(true, true);
    }

    public c(boolean r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.K;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r3) {
        if (r3 == null) goto L5;
        r3.setCancelable(this.a);
        r3.setCanceledOnTouchOutside(this.b);
        Window r0 = r3.getWindow();
        r0.setContentView(R.layout.layout_dialog_instruction_musiclib);
        r0.setDimAmount(0.5f);
        ((YYTextView) r0.findViewById(R.id.tv_btn_ok)).setOnClickListener(new a(this, r3));
        return;
    }
}
