package com.yy.hiyo.login.guest;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Message;
import com.yy.framework.core.k;
import com.yy.hiyo.login.base.e;
import com.yy.hiyo.login.base.g;
import com.yy.hiyo.login.base.h;
import com.yy.hiyo.login.base.m;
import com.yy.hiyo.login.s0;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class d extends k {
    private static String h = "LoginGuideDialogController";
    private String a;
    protected boolean b;
    private int c;
    private m d;
    private b f;

    @SuppressLint({"WrongConstant"})
    private c g;

    class a implements c.b {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.guest.c.b
        public void a() {
            com.yy.base.logger.m.l(d.tO(), "onLoginOther", new Object[0]);
            this.a.GO();
            this.a.EO();
            d.zO(this.a, "other_way");
            Message r0 = Message.obtain();
            r0.what = s0.a;
            r0.obj = d.yO(this.a);
            r0.setData(d.vO(this.a));
            this.a.sendMessage(r0);
        }

        @Override // com.yy.hiyo.login.guest.c.b
        public void b() {
            com.yy.base.logger.m.l(d.tO(), "onLoginFacebook", new Object[0]);
            this.a.EO();
            if (d.uO(this.a) == null) goto L6;
            d.uO(this.a).onCancel();
            return;
        }

        @Override // com.yy.hiyo.login.guest.c.b
        public void c(int r6) {
            this.a.EO();
            Message r0 = Message.obtain();
            Bundle r1 = d.vO(this.a);
            r1.putInt("key_login_type", r6);
            if (d.wO(this.a) != 5) goto L5;
        L6:
            r1.putString("gid", d.xO(this.a));
        L7:
            r0.what = com.yy.framework.core.d.MSG_GUEST_LOGIN_WITH_TYPE;
            r0.obj = d.yO(this.a);
            r0.arg1 = 4;
            r0.arg2 = r6;
            r0.setData(r1);
            this.a.sendMessage(r0);
            d.zO(this.a, com.yy.appbase.account.c.a(r6) + "_login");
            return;
        L5:
            if (d.wO(this.a) != 4) goto L7;
            goto L6
        }
    }

    private class b implements h, e {
        final /* synthetic */ d a;

        private b(d r1) {
            this.a = r1;
        }

        /* synthetic */ b(d r1, a r2) {
            this(r1);
        }

        @Override // com.yy.hiyo.login.base.h
        public void a() {
        }

        @Override // com.yy.hiyo.login.base.h
        public void b() {
            com.yy.base.logger.m.l(d.tO(), "onLoginWindowClosed", new Object[0]);
            this.a.FO();
            if (d.uO(this.a) == null) goto L6;
            d.uO(this.a).onCancel();
            return;
        }

        @Override // com.yy.hiyo.login.base.h
        public /* synthetic */ void c() {
            g.b(this);
        }

        @Override // com.yy.hiyo.login.base.h
        public void f2() {
            com.yy.base.logger.m.l(d.tO(), "onLoginSuccess onSuccess", new Object[0]);
            this.a.FO();
            d.AO(this.a);
        }

        @Override // com.yy.hiyo.login.base.e
        public void onSuccess() {
            com.yy.base.logger.m.l(d.tO(), "mGuestLoginChangedCallback onSuccess", new Object[0]);
            d.AO(this.a);
            d.zO(this.a, "facebook_login_success");
            if (d.uO(this.a) == null) goto L6;
            d.uO(this.a).onSuccess();
            return;
        }
    }

    static {
    }

    public d(com.yy.framework.core.m r2) {
        super(r2);
        this.c = 6;
        this.g = new c(new a(this));
        registerMessage(com.yy.framework.core.d.MSG_HIDE_LOGIN_GUIDE_DIALOG);
        this.f = new b(this, null);
    }

    static /* synthetic */ void AO(d r0) {
        r0.CO();
    }

    private boolean BO() {
        int r0 = this.c;
        if (r0 == 5) goto L7;
        if (r0 == 4) goto L7;
        return false;
    L7:
        if (this.d == null) goto L12;
        return true;
    L12:
        return false;
    }

    private void CO() {
        int r0 = this.c;
        if (r0 == 2) goto L13;
        if (r0 != 0) goto L9;
        int r1 = com.yy.framework.core.d.CLOSE_WINDOW_PROFILE;
    L7:
        sendMessage(r1);
        return;
    L9:
        if (r0 != 8) goto L12;
        r1 = com.yy.framework.core.d.IM_ROOM_HIDE;
        goto L7
    L12:
        return;
    }

    private Bundle DO() {
        Bundle r0 = new Bundle();
        r0.putInt("key_login_source", 1);
        r0.putInt("key_guest_window_type", this.c);
        return r0;
    }

    private void HO(String r6) {
        int r0 = this.c;
        if (r0 != 1) goto L7;
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20025097").p("function_id", r6);
        String r1 = "3";
    L5:
        i.O(r7.p("login_location", r1));
        return;
    L7:
        if (r0 != 2) goto L9;
        r7 = com.yy.yylite.commonbase.hiido.a.o().d("20025097").p("function_id", r6);
        r1 = "2";
        goto L5
    L9:
        if (r0 != 0) goto L12;
        r7 = com.yy.yylite.commonbase.hiido.a.o().d("20025097").p("function_id", r6);
        r1 = "1";
        goto L5
    }

    private void JO(boolean r2) {
        this.b = r2;
        if (BO() == false) goto L6;
        this.d.c(this.b);
        return;
    }

    static /* synthetic */ String tO() {
        return h;
    }

    static /* synthetic */ m uO(d r0) {
        return r0.d;
    }

    static /* synthetic */ Bundle vO(d r0) {
        return r0.DO();
    }

    static /* synthetic */ int wO(d r0) {
        return r0.c;
    }

    static /* synthetic */ String xO(d r0) {
        return r0.a;
    }

    static /* synthetic */ b yO(d r0) {
        return r0.f;
    }

    static /* synthetic */ void zO(d r0, String r1) {
        r0.HO(r1);
    }

    protected void EO() {
        JO(false);
        this.mDialogLinkManager.a();
    }

    protected void FO() {
        JO(false);
        if (BO() == false) goto L6;
        this.d.a();
        return;
    }

    protected void GO() {
        if (BO() == false) goto L6;
        this.d.b();
        return;
    }

    protected void IO() {
        JO(true);
        this.mDialogLinkManager.x(this.g);
        HO("show");
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        super.handleMessage(r4);
        int r0 = r4.what;
        if (r0 != com.yy.framework.core.d.MSG_SHOW_LOGIN_GUIDE_DIALOG) goto L22;
        Object r1 = r4.obj;
        if ((r1 instanceof m) == false) goto L8;
        this.d = (m) r1;
    L8:
        if (r4.getData() == null) goto L20;
        Bundle r5 = r4.getData();
        if (r5.containsKey("gid") == false) goto L13;
        this.a = r5.getString("gid");
    L13:
        if (r5.containsKey("type_from_key") == false) goto L16;
        int r6 = r5.getInt("type_from_key");
        this.c = r6;
        this.g.c(r6);
        goto L20
    L16:
        if (r5.containsKey("login_tips") == false) goto L20;
        if (r5.containsKey("login_icon_url") == false) goto L20;
        this.g.d(r5.getString("login_tips"), r5.getString("login_icon_url"));
    L20:
        IO();
        return;
    L22:
        if (r0 != com.yy.framework.core.d.MSG_HIDE_LOGIN_GUIDE_DIALOG) goto L26;
        EO();
        return;
    }
}
