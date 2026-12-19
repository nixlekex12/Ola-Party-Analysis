package com.yy.hiyo.coins.gamecoins.dialog;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.l0;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.j;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class i implements com.yy.framework.core.ui.dialog.frame.f {
    private YYImageView a;
    private YYTextView b;
    private YYTextView c;
    private long d;
    private l0 f;

    class a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ i b;

        a(i r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ i b;

        b(i r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
            com.yy.hiyo.coins.base.f.f(ServiceManagerProxy.d());
            if (i.a(this.b) == null) goto L6;
            i.a(this.b).onOk();
            return;
        }
    }

    public i(long r1, l0 r3) {
        this.d = r1;
        this.f = r3;
    }

    static /* synthetic */ l0 a(i r0) {
        return r0.f;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.f892J;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r6) {
        Window r0 = r6.getWindow();
        r6.setCanceledOnTouchOutside(true);
        r6.setCancelable(true);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.layout_coins_not_enough_dialog);
        this.a = (YYImageView) r0.findViewById(R.id.iv_close);
        this.b = (YYTextView) r0.findViewById(R.id.tv_tips);
        this.c = (YYTextView) r0.findViewById(R.id.tv_action);
        this.a.setOnClickListener(new a(this, r6));
        this.c.setOnClickListener(new b(this, r6));
        int r1 = 0;
        if (j.c() == false) goto L8;
    L13:
        this.b.setText(R.string.coin_guide_not_engouh_description);
        YYTextView r7 = this.c;
    L14:
        r7.setVisibility(r1);
        return;
    L8:
        if (j.e() == true) goto L13;
        if (j.h() == true) goto L13;
        this.b.setText(p1.o(x0.k(R.string.tips_not_enough_reward), new Object[]{Long.valueOf(this.d)}));
        r7 = this.c;
        r1 = 8;
        goto L14
    }
}
