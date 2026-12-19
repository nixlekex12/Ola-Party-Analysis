package com.yy.hiyo.user.profile.textedit;

import android.os.Message;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.callback.d;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.user.base.e;
import com.yy.hiyo.user.profile.k2;
import net.ihago.inform.srv.mgr.PunishType;

/* JADX INFO: loaded from: classes9.dex */
public class b extends k implements a {
    private TextEditWindow a;
    private d b;
    private boolean c;
    private boolean d;

    public b(m r1) {
        super(r1);
    }

    private void tO(String r3, String r4, int r5, Message r6, boolean r7) {
        this.c = r7;
        TextEditWindow r8 = this.a;
        if (r8 == null) goto L5;
        this.mWindowMgr.p(false, r8);
    L5:
        this.a = new TextEditWindow(this.mContext, this);
        Object r9 = r6.obj;
        if ((r9 instanceof d) == false) goto L8;
        this.b = (d) r9;
    L8:
        this.d = r6.getData().getBoolean("checkContentSync");
        this.a.Jc(r5, r3);
        if (r6.what != com.yy.appbase.a.d.p) goto L11;
        this.a.Ic(true, r5);
    L12:
        this.a.setContentHintText(r4);
        d r10 = this.b;
        if (r10 == null) goto L15;
        this.a.setContentText(r10.getText());
        this.b.d(this.a.getExtraContainer());
    L15:
        this.mWindowMgr.r(this.a, true);
        return;
    L11:
        this.a.Ic(false, r5);
        goto L12
    }

    @Override // com.yy.hiyo.user.profile.textedit.a
    public void N1() {
        if (this.b == null) goto L14;
        TextEditWindow r0 = this.a;
        if (r0 == null) goto L14;
        if (this.c == false) goto L12;
        String r1 = p1.c(this.mContext, r0.getContentText());
        if (TextUtils.isEmpty(r1) == false) goto L11;
        return;
    L11:
        k2.f("personal_edit_success");
        this.b.a(r1);
        goto L14
    L12:
        k2.f("personal_edit_success");
        this.b.a(this.a.getContentText());
    L14:
        if (this.d == true) goto L17;
        sendMessage(e.o);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r12) {
        super.handleMessage(r12);
        int r1 = r12.what;
        if (r1 != e.k) goto L9;
        String r2 = x0.k(R.string.profile_hometown);
        int r0 = R.string.profile_edit_hint_hometown;
    L5:
        String r3 = x0.k(r0);
        int r4 = 28;
    L6:
        boolean r6 = false;
    L7:
        tO(r2, r3, r4, r12, r6);
        return;
    L9:
        if (r1 != e.l) goto L12;
        r2 = x0.k(R.string.login_profile_nickname);
        r3 = x0.k(R.string.profile_edit_hint_nickname);
        r4 = 35;
        r6 = true;
        goto L7
    L12:
        if (r1 != e.m) goto L15;
        r2 = x0.k(R.string.profile_career);
        r0 = R.string.profile_edit_hint_career;
        goto L5
    L15:
        if (r1 != e.n) goto L18;
        r2 = x0.k(R.string.edit_sign);
        r3 = x0.k(R.string.profile_edit_hint_bio);
        r4 = 140;
        goto L6
    L18:
        if (r1 != e.o) goto L20;
    L31:
        this.mWindowMgr.p(true, this.a);
        return;
    L20:
        if (r1 == com.yy.framework.core.d.CLOSE_WINDOW_TEXT_EDIT) goto L31;
        if (r1 != com.yy.appbase.a.d.o) goto L26;
        tO(x0.k(R.string.title_channel_name), x0.k(R.string.title_enter_channel_name), 30, r12, true);
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_ROOM_NAME});
        return;
    L26:
        if (r1 != com.yy.appbase.a.d.p) goto L29;
        tO(x0.k(R.string.title_channel_notice), x0.k(R.string.title_enter_channel_notice), 500, r12, false);
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_ROOM_BULLETIN});
        return;
    L29:
        if (r1 != com.yy.appbase.a.d.v0) goto L36;
        r2 = x0.k(R.string.title_channel_group_my_group_nick);
        r4 = 35;
        r6 = true;
        r3 = "";
        goto L7
    }

    @Override // com.yy.hiyo.user.profile.textedit.a
    public void onBack() {
        if (this.d == false) goto L10;
        TextEditWindow r0 = this.a;
        if (r0 == null) goto L10;
        d r1 = this.b;
        if (r1 == null) goto L10;
        r1.c(r0.getContentText());
        return;
    L10:
        if (this.a == null) goto L14;
        d r2 = this.b;
        if (r2 == null) goto L14;
        r2.b();
    L14:
        sendMessage(e.o);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.a != r2) goto L6;
        this.a = null;
        this.b = null;
        return;
    }
}
