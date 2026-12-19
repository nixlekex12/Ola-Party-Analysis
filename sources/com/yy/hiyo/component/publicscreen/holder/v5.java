package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.RobotSystemMsg;

/* JADX INFO: loaded from: classes5.dex */
public class v5 extends d<RobotSystemMsg> {
    private static int t;
    private static int u;
    private YYTextView r;
    private View[] s;

    static {
        t = com.yy.base.utils.w0.d(2.0f);
        u = com.yy.base.utils.w0.d(10.0f);
    }

    public v5(@NonNull View r4) {
        super(r4, false);
        this.s = new View[1];
        YYTextView r1 = (YYTextView) r4.findViewById(R.id.tv_text);
        this.r = r1;
        r1.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        this.s[0] = r4;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        e0((RobotSystemMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected View[] F() {
        return this.s;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void V(com.yy.hiyo.component.publicscreen.theme.c r3) {
        super.V(r3);
        if (r3.C2() != 1) goto L5;
        YYTextView r4 = this.r;
        int r0 = t;
        r4.setPadding(0, r0, 0, r0);
        return;
    L5:
        YYTextView r5 = this.r;
        int r1 = u;
        int r2 = t;
        r5.setPadding(r1, r2, r1, r2);
    }

    public void e0(RobotSystemMsg r1, int r2) {
        super.A(r1, r2);
        this.r.setText(r1.text);
    }
}
