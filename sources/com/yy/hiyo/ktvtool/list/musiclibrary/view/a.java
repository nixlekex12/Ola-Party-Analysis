package com.yy.hiyo.ktvtool.list.musiclibrary.view;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;

/* JADX INFO: loaded from: classes8.dex */
public class a implements f {
    private boolean a;
    private boolean b;

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.list.musiclibrary.view.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC1991a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a b;

        ViewOnClickListenerC1991a(a r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    public a() {
        this(true, true);
    }

    public a(boolean r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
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
        r0.setContentView(R.layout.layout_dialog_instruction_channel);
        r0.setDimAmount(0.5f);
        ((YYTextView) r0.findViewById(R.id.tv_btn_ok)).setOnClickListener(new ViewOnClickListenerC1991a(this, r3));
        return;
    }
}
