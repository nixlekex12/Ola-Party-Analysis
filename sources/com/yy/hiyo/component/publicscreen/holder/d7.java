package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;

/* JADX INFO: loaded from: classes5.dex */
public class d7 extends d<SysTextMsg> {
    private static int s;
    private static int t;
    private YYTextView r;

    static {
        s = com.yy.base.utils.w0.d(2.0f);
        t = com.yy.base.utils.w0.d(5.0f);
    }

    public d7(@NonNull View r2) {
        super(r2, false);
        YYTextView r3 = (YYTextView) r2.findViewById(R.id.tv_text);
        this.r = r3;
        r3.setMovementMethod(com.yy.appbase.ui.utils.c.a());
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void V(com.yy.hiyo.component.publicscreen.theme.c r3) {
        super.V(r3);
        if (r3.C2() != 1) goto L5;
        YYTextView r4 = this.r;
        int r0 = s;
        r4.setPadding(0, r0, 0, r0);
        return;
    L5:
        YYTextView r5 = this.r;
        int r1 = t;
        int r2 = s;
        r5.setPadding(r1, r2, r1, r2);
    }

    @KvoMethodAnnotation(name = "sysMsg", sourceClass = SysTextMsg.class, thread = 1)
    public void onSysMsgChange(com.yy.base.event.kvo.b r2) {
        YYTextView r3 = this.r;
        if (r3 == null) goto L6;
        r3.setText(E().getSysMsg());
        return;
    }
}
