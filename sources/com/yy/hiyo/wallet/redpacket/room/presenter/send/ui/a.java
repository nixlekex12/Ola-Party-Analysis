package com.yy.hiyo.wallet.redpacket.room.presenter.send.ui;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;

/* JADX INFO: loaded from: classes9.dex */
public class a implements f {

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.redpacket.room.presenter.send.ui.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC2553a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a b;

        ViewOnClickListenerC2553a(a r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    public a() {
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
    public void init(Dialog r4) {
        r4.setCancelable(true);
        r4.setCanceledOnTouchOutside(true);
        r4.show();
        Window r0 = r4.getWindow();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.layout_packet_quest_dialog);
        r0.findViewById(R.id.packet_ok).setOnClickListener(new ViewOnClickListenerC2553a(this, r4));
        r0.setLayout(-1, -2);
    }
}
