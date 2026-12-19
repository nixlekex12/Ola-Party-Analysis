package com.yy.hiyo.bbs.bussiness.family;

import android.app.Dialog;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.service.d1;
import net.ihago.channel.srv.mgr.JoinApplyRes;

/* JADX INFO: loaded from: classes6.dex */
public class c extends Dialog {
    private String a;

    class a implements d1.k {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void a(String r1, int r2, String r3, Exception r4) {
            this.a.dismiss();
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void b(String r1, int r2) {
            this.a.dismiss();
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void c(String r1) {
            this.a.dismiss();
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void k(String r1, String r2, ChannelUser r3) {
            this.a.dismiss();
            Message r4 = Message.obtain();
            r4.what = com.yy.appbase.a.d.u;
            com.yy.framework.core.v.r().v(r4);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void l(String r1) {
            this.a.dismiss();
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void m(String r1) {
            this.a.dismiss();
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void n(String r1, String r2) {
            this.a.dismiss();
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void o(String r1) {
            this.a.dismiss();
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void p(String r1, JoinApplyRes r2) {
            this.a.dismiss();
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void q(String r1) {
            this.a.dismiss();
        }
    }

    public c(@NonNull Context r1, String r2) {
        super(r1);
        this.a = r2;
        c();
    }

    public static /* synthetic */ void a(c r0, View r1) {
        r0.e(r1);
    }

    public static /* synthetic */ void b(c r0, View r1) {
        r0.d(r1);
    }

    private void c() {
        setCancelable(true);
        setCanceledOnTouchOutside(false);
        Window r0 = getWindow();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setGravity(17);
        setContentView(R.layout.dialog_my_family_apply);
        findViewById(R.id.dla_close).setOnClickListener(new com.yy.hiyo.bbs.bussiness.family.a(this));
        findViewById(R.id.dla_ok).setOnClickListener(new b(this));
    }

    private /* synthetic */ void d(View r1) {
        dismiss();
    }

    private /* synthetic */ void e(View r3) {
        com.yy.hiyo.channel.base.l r4 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r4 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.service.j r5 = r4.tm(this.a);
        if (r5 != null) goto L8;
        return;
    L8:
        d1 r6 = r5.t3();
        if (r6 != null) goto L11;
        return;
    L11:
        r6.kg("0", new a(this));
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }
}
