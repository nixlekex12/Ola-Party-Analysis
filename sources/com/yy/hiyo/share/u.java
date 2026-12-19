package com.yy.hiyo.share;

import android.content.DialogInterface;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.y;
import com.yy.base.utils.r;
import com.yy.hiyo.share.report.ShareFrom;
import com.yy.hiyo.share.ui.ShareDialogWithRecentChat;
import com.yy.socialplatformbase.data.ShareData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class u extends com.yy.framework.core.k implements com.yy.hiyo.share.base.c {
    private h a;
    private d b;
    private b c;
    private HashMap<String, String> d;

    class a implements com.yy.hiyo.share.base.b {
        final /* synthetic */ com.yy.hiyo.share.base.b a;
        final /* synthetic */ u b;

        a(u r1, com.yy.hiyo.share.base.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.share.base.b
        public void onFail(String r2) {
            com.yy.hiyo.share.base.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFail(r2);
            return;
        }

        @Override // com.yy.hiyo.share.base.b
        public void onSuccess(String r2, String r3) {
            com.yy.hiyo.share.base.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess(r2, r3);
            return;
        }
    }

    public u(com.yy.framework.core.m r2) {
        super(r2);
        this.d = new HashMap();
        this.b = new d();
        this.a = new h(r2.getContext());
        this.c = new b();
    }

    @Override // com.yy.hiyo.share.base.c
    public com.yy.hiyo.share.base.dataprovider.d Ah(String r3) {
        return new com.yy.hiyo.share.dataprovider.c(r3, (y) ServiceManagerProxy.getService(y.class));
    }

    @Override // com.yy.hiyo.share.base.c
    public void Bl(int r3, com.yy.hiyo.share.base.n r4, com.yy.hiyo.share.base.h r5) {
        if (r4 != null) goto L6;
        com.yy.base.featurelog.d.a("FTSHAREBase", "share error, shareBundle is null", new Object[0]);
        return;
    L6:
        if (r5 != null) goto L9;
        com.yy.base.featurelog.d.a("FTSHAREBase", "share error, shareTemplate is null", new Object[0]);
        return;
    L9:
        iu(r3, r5.a(r3, r4));
    }

    @Override // com.yy.hiyo.share.base.c
    public Map<String, String> Bz(String r2) {
        return this.a.l(r2);
    }

    @Override // com.yy.hiyo.share.base.c
    public void FA() {
        if (this.mDialogLinkManager.m() == false) goto L6;
        this.mDialogLinkManager.a();
        return;
    }

    @Override // com.yy.hiyo.share.base.c
    public List<com.yy.hiyo.share.base.a> FN(com.yy.hiyo.share.base.f r3) {
        List<com.yy.hiyo.share.base.a> r0 = this.b.e();
        if (r.f(r0) == true) goto L6;
        return r0;
    L6:
        return r0(r3);
    }

    @Override // com.yy.hiyo.share.base.c
    public boolean HF(int r2) {
        return this.a.f(r2);
    }

    @Override // com.yy.hiyo.share.base.c
    public String HM(String r3, String r4) {
        HashMap<String, String> r0 = this.d;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.size() <= 3) goto L7;
        this.d.clear();
    L7:
        this.d.put(r3, r4);
        return null;
    }

    @Override // com.yy.hiyo.share.base.c
    public void IC(int r4, ShareData r5, @Nullable com.yy.hiyo.share.base.g r6) {
        com.yy.base.featurelog.d.b("FTSHAREBase", "share, channelId:%d, %s", new Object[]{Integer.valueOf(r4), r5});
        this.a.s(r4, r5, r6);
        if (r.e(r5.getGotoUrl()) == true) goto L6;
        com.yy.hiyo.share.report.a.a.a(r5.getGotoUrl(), ShareFrom.FROM_APP);
        return;
    }

    @Override // com.yy.hiyo.share.base.c
    public void IJ(int r2, ShareData r3, com.yy.hiyo.share.base.g r4) {
        this.a.g(r2, r3, r4);
        if (r.e(r3.getGotoUrl()) == true) goto L6;
        com.yy.hiyo.share.report.a.a.a(r3.getGotoUrl(), ShareFrom.FROM_H5);
        return;
    }

    @Override // com.yy.hiyo.share.base.c
    public boolean Iw() {
        return this.mDialogLinkManager.m();
    }

    @Override // com.yy.hiyo.share.base.c
    public void LB(int r2, com.yy.hiyo.share.base.n r3, @Nullable com.yy.hiyo.share.base.g r4) {
        if (r3 != null) goto L5;
        com.yy.base.featurelog.d.a("FTSHAREBase", "share error, shareBundle is null", new Object[0]);
        return;
    L5:
        IC(r2, this.c.a().a(r2, r3), r4);
    }

    @Override // com.yy.hiyo.share.base.c
    public void Md(String r2, com.yy.hiyo.share.base.b r3) {
        com.yy.hiyo.share.download.request.b r4 = com.yy.hiyo.share.download.request.b.e().d(r2).b(new a(this, r3)).a();
        com.yy.hiyo.share.download.b.e().d(r4);
    }

    @Override // com.yy.hiyo.share.base.c
    public void VE(int r2, com.yy.hiyo.share.base.n r3) {
        LB(r2, r3, null);
    }

    @Override // com.yy.hiyo.share.base.c
    public String Vc(String r2) {
        HashMap<String, String> r0 = this.d;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.containsKey(r2) == true) goto L7;
        return null;
    L7:
        return this.d.get(r2);
    }

    @Override // com.yy.hiyo.share.base.c
    public String WC() {
        return com.yy.hiyo.share.dir.a.a().c().getAbsolutePath();
    }

    @Override // com.yy.hiyo.share.base.c
    public void eD(int r7, String r8, String r9, String r10, String r11) {
        this.a.v(r7, r8, r9, r10, r11);
        if (r.e(r11) == true) goto L6;
        com.yy.hiyo.share.report.a.a.a(r11, ShareFrom.FROM_H5);
        return;
    }

    @Override // com.yy.hiyo.share.base.c
    public void fH(com.yy.hiyo.share.base.f r8, com.yy.socialplatformbase.callback.l r9, @Nullable com.yy.hiyo.share.base.g r10) {
        ShareDialogWithRecentChat r0 = new ShareDialogWithRecentChat(r8, this.b.b(r8), this, r9, r10);
        this.mDialogLinkManager.x(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "system_share_show"));
    }

    @Override // com.yy.hiyo.share.base.c
    public void ib(com.yy.hiyo.share.base.f r2, com.yy.hiyo.share.base.p r3, DialogInterface.OnDismissListener r4) {
        com.yy.hiyo.share.ui.j r0 = new com.yy.hiyo.share.ui.j(this.b.b(r2));
        r0.e(r3);
        r0.f(r4);
        this.mDialogLinkManager.x(r0);
    }

    @Override // com.yy.hiyo.share.base.c
    public void iu(int r2, ShareData r3) {
        IC(r2, r3, null);
    }

    @Override // com.yy.hiyo.share.base.c
    public void preload() {
        this.c.b();
    }

    @Override // com.yy.hiyo.share.base.c
    public List<com.yy.hiyo.share.base.a> r0(com.yy.hiyo.share.base.f r2) {
        return this.b.b(r2);
    }

    @Override // com.yy.hiyo.share.base.c
    public boolean sj(int r2) {
        return this.a.p(r2);
    }

    @Override // com.yy.hiyo.share.base.c
    public void t3(com.yy.hiyo.share.base.f r2, com.yy.hiyo.share.base.p r3) {
        ib(r2, r3, null);
    }

    @Override // com.yy.hiyo.share.base.c
    public void tv(com.yy.hiyo.share.base.o r3, com.yy.hiyo.share.base.j r4, DialogInterface.OnDismissListener r5) {
        com.yy.hiyo.share.ui.i r0 = new com.yy.hiyo.share.ui.i(this.mContext, r4);
        r0.U(r3);
        com.yy.hiyo.share.ui.a r6 = new com.yy.hiyo.share.ui.a();
        r6.c(r0.getContentView());
        r6.d(r5);
        r6.b(true);
        this.mDialogLinkManager.x(r6);
    }

    @Override // com.yy.hiyo.share.base.c
    public void yN(com.yy.hiyo.share.base.e r3, DialogInterface.OnDismissListener r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.yy.hiyo.share.ui.a r0 = new com.yy.hiyo.share.ui.a();
        r0.c(r3.getContentView());
        r0.e(r3.getShareImage());
        r0.d(r4);
        r0.b(true);
        this.mDialogLinkManager.x(r0);
    }

    @Override // com.yy.hiyo.share.base.c
    public void zr(com.yy.hiyo.share.base.bean.c r2, ShareData r3, com.yy.hiyo.share.base.g r4) {
        this.a.u(r2, r3, r4);
    }
}
