package com.yy.hiyo.bbs.bussiness.share;

import android.content.Context;
import android.widget.RelativeLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.u;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class d {
    private com.yy.hiyo.bbs.bussiness.share.c a;
    private RelativeLayout.LayoutParams b;
    private l c;
    private e0 d;
    private com.yy.hiyo.bbs.bussiness.share.a e;
    private com.yy.hiyo.bbs.bussiness.share.b f;

    class a implements u.a {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.u.a
        public void a(List<com.yy.appbase.invite.a> r1) {
        }

        @Override // com.yy.appbase.service.u.a
        public void b() {
        }
    }

    class b implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r1, Exception r2) {
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(ArrayList<MyJoinChannelItem> r1) {
        }
    }

    class c extends l.f {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(l r1, boolean r2) {
        }
    }

    public d(e0 r1) {
        this.d = r1;
    }

    private void a(Context r3) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        this.b = r0;
        r0.addRule(12);
        l r1 = new l(r3);
        this.c = r1;
        r1.setShowAnim(r1.createBottomShowAnimation());
        l r4 = this.c;
        r4.setHideAnim(r4.createBottomHideAnimation());
        this.c.setListener(new c(this));
    }

    public void b(Context r5) {
        if (this.a != null) goto L5;
        this.a = new com.yy.hiyo.bbs.bussiness.share.c(r5);
    L5:
        this.e = new com.yy.hiyo.bbs.bussiness.share.a(r5);
        this.f = new com.yy.hiyo.bbs.bussiness.share.b(r5);
        ArrayList r0 = new ArrayList();
        r0.add(new f(this.f, "Friend"));
        r0.add(new f(this.e, "Channel"));
        this.a.setTabItemList(r0);
        a(r5);
        this.c.setContent(this.a, this.b);
        this.d.xc(this.c, true);
        ((u) ServiceManagerProxy.d().U(u.class)).c9(new a(this), "");
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).s7(new b(this), false);
    }
}
