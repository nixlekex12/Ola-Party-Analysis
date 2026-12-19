package com.yy.hiyo.channel.plugins.micup.result;

import androidx.annotation.NonNull;
import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.yy.appbase.service.ServiceManagerProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends d0 implements com.yy.hiyo.share.base.f {
    private final c a;
    private t<Boolean> b;
    private t<com.yy.hiyo.channel.plugins.micup.bean.d> c;
    private t<List<com.yy.hiyo.channel.plugins.micup.bean.d>> d;
    private t<List<com.yy.hiyo.channel.plugins.micup.bean.d>> f;
    private t<List<com.yy.hiyo.channel.plugins.micup.bean.d>> g;
    private t<List<com.yy.hiyo.share.base.a>> h;

    class a implements c.b {
        final /* synthetic */ n a;

        a(n r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.micup.result.c.b
        public void a() {
            com.yy.base.featurelog.d.a("FTMicUpResult", "fetch result error", new Object[0]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.channel.plugins.micup.result.c.b
        public void onSuccess(List<com.yy.hiyo.channel.plugins.micup.bean.d> r8) {
            int r1 = 0;
            com.yy.base.featurelog.d.b("FTMicUpResult", "fetch data on success: %s", new Object[]{r8});
            if (((Boolean) n.Xe(this.a).f()).booleanValue() == false) goto L13;
            ArrayList r0 = new ArrayList();
            ArrayList r2 = new ArrayList();
        L6:
            if (r1 >= r8.size()) goto L12;
            if (r1 >= 3) goto L10;
            r0.add(r8.get(r1));
        L11:
            r1 = r1 + 1;
            goto L6
        L10:
            r2.add(r8.get(r1));
            goto L11
        L12:
            n.Ye(this.a).q(r0);
            n.Ze(this.a).q(r2);
        L19:
            n.bf(this.a).q(r8);
            return;
        L13:
            Iterator<com.yy.hiyo.channel.plugins.micup.bean.d> r3 = r8.iterator();
        L15:
            if (r3.hasNext() == false) goto L19;
            com.yy.hiyo.channel.plugins.micup.bean.d r4 = r3.next();
            if (r4.a != com.yy.appbase.account.b.n()) goto L15;
            n.af(this.a).q(r4);
            goto L19
        }
    }

    public n() {
        this.b = new t();
        this.c = new t();
        this.d = new t();
        this.f = new t();
        this.g = new t();
        this.h = new t();
        com.yy.base.featurelog.d.b("FTMicUpResult", "invoke MicUpViewMode construct。", new Object[0]);
        this.a = new c();
    }

    static /* synthetic */ t Xe(n r0) {
        return r0.b;
    }

    static /* synthetic */ t Ye(n r0) {
        return r0.f;
    }

    static /* synthetic */ t Ze(n r0) {
        return r0.g;
    }

    static /* synthetic */ t af(n r0) {
        return r0.c;
    }

    static /* synthetic */ t bf(n r0) {
        return r0.d;
    }

    private void lf() {
        if (ServiceManagerProxy.d() != null) goto L5;
        return;
    L5:
        if (ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class) == null) goto L9;
        List<com.yy.hiyo.share.base.a> r0 = ((com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class)).r0(this);
        this.h.q(r0);
        return;
    }

    @Override // com.yy.hiyo.share.base.f
    public String cE() {
        return "mic_up_result_page";
    }

    public void cf(@NonNull String r4, int r5) {
        com.yy.base.featurelog.d.b("FTMicUpResult", "fetch data roomId: %s,term: %s", new Object[]{r4, Integer.valueOf(r5)});
        this.a.a(r4, r5, new a(this));
    }

    public t<List<com.yy.hiyo.channel.plugins.micup.bean.d>> df() {
        return this.f;
    }

    public t<List<com.yy.hiyo.channel.plugins.micup.bean.d>> ef() {
        return this.g;
    }

    public t<com.yy.hiyo.channel.plugins.micup.bean.d> ff() {
        return this.c;
    }

    public t<List<com.yy.hiyo.channel.plugins.micup.bean.d>> gf() {
        return this.d;
    }

    public t<List<com.yy.hiyo.share.base.a>> hf() {
        lf();
        return this.h;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public t<Boolean> m769if() {
        return this.b;
    }

    public void jf(boolean r2) {
        this.b.q(Boolean.valueOf(r2));
    }

    public boolean kf() {
        return true;
    }
}
