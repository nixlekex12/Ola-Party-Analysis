package com.yy.hiyo.component.publicscreen.helper;

import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.component.publicscreen.msg.JoinChannelState;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private JoinChannelState a;
    private com.yy.hiyo.component.publicscreen.theme.c b;
    private YYThemeTextView c;
    private final com.yy.base.event.kvo.helper.a d;

    public c(YYThemeTextView r2) {
        this.d = new com.yy.base.event.kvo.helper.a(this);
        this.c = r2;
    }

    public void a(com.yy.hiyo.component.publicscreen.theme.c r1, JoinChannelState r2) {
        this.b = r1;
        JoinChannelState r3 = this.a;
        if (r3 == null) goto L6;
        if (r3 == r2) goto L6;
        this.d.a();
        this.a = null;
    L6:
        if (r2 == null) goto L9;
        this.a = r2;
        this.d.d(r2);
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = JoinChannelState.class, thread = 1)
    public void onJoinState(com.yy.base.event.kvo.b r6) {
        JoinChannelState r7 = this.a;
        if (r7 != null) goto L5;
        return;
    L5:
        if (this.c != null) goto L7;
        return;
    L7:
        if (this.b == null) goto L27;
        int r8 = r7.getState();
        m.l("JoinChannelStateHelper", "onJoinState : %d", new Object[]{Integer.valueOf(r8)});
        String r1 = "msg_btn_join_channel";
        if (r8 != 0) goto L13;
        this.c.setEnabled(true);
    L11:
        YYThemeTextView r9 = this.c;
        String r0 = x0.k(R.string.im_push_join);
    L12:
        r9.setText(r0);
        this.c.X1(this.b.d(r1));
        return;
    L13:
        if (r8 != 1) goto L15;
        this.c.setEnabled(false);
        goto L11
    L15:
        r1 = "msg_btn_join_refuse";
        if (r8 != 2) goto L20;
        this.c.setEnabled(false);
        r9 = this.c;
        int r2 = R.string.btn_refused;
    L18:
        r0 = x0.k(r2);
        goto L12
    L20:
        if (r8 != 3) goto L23;
        this.c.setEnabled(false);
        r9 = this.c;
        r2 = R.string.title_channel_has_joined;
        goto L18
    L23:
        if (r8 != 6) goto L29;
        this.c.setEnabled(false);
        r9 = this.c;
        r2 = R.string.btn_sended;
        goto L18
    L29:
        return;
    }
}
