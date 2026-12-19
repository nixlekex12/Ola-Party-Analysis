package com.yy.hiyo.newhome.homgdialog.prompt;

import android.app.Dialog;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;

/* JADX INFO: loaded from: classes8.dex */
public class a implements f {
    private String a;
    private String b;
    private YYTextView c;
    private YYTextView d;
    private YYTextView f;

    /* JADX INFO: renamed from: com.yy.hiyo.newhome.homgdialog.prompt.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC2195a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a b;

        ViewOnClickListenerC2195a(a r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    public a(String r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r3) {
        r3.setContentView(R.layout.layout_recharge_warning_dialog);
        this.c = (YYTextView) r3.findViewById(R.id.tittle_tv);
        this.d = (YYTextView) r3.findViewById(R.id.content_tv);
        this.f = (YYTextView) r3.findViewById(R.id.got_it_btn);
        this.c.setText(this.a);
        this.d.setText(this.b);
        this.f.setOnClickListener(new ViewOnClickListenerC2195a(this, r3));
    }
}
