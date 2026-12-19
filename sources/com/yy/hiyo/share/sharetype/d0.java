package com.yy.hiyo.share.sharetype;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ed;
import com.yy.base.utils.n0;
import com.yy.base.utils.t1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class d0 extends o {
    private String k;

    class a implements downloader.e {
        final /* synthetic */ String a;
        final /* synthetic */ d0 b;

        a(d0 r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(downloader.c r3) {
            com.yy.base.logger.m.l("VietnamInviteCardModel", "download onStart!! : %s", new Object[]{r3.d()});
        }

        @Override // downloader.e
        public void c(downloader.c r1, long r2, long r4) {
        }

        @Override // downloader.e
        public void d(downloader.c r2, int r3, String r4) {
            com.yy.base.logger.m.l("VietnamInviteCardModel", "downloadFile onError errorType: %s errorInfo: %s", new Object[]{Integer.valueOf(r3), r4});
            d0 r5 = this.b;
            String r6 = this.a;
            d0.y(r5, r6, r6);
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(downloader.c r4) {
            com.yy.base.logger.m.l("VietnamInviteCardModel", "downloadFile onComplete onResourceReady", new Object[0]);
            d0.y(this.b, this.a, r4.d());
        }
    }

    public d0(UserInfoKS r1, com.yy.appbase.service.c0 r2, com.yy.framework.core.ui.dialog.frame.h r3) {
        super(r1, r2, r3);
        this.k = "https://o-sg.ihago.net/ikxd/02566dae9bef2931e050272c5bb86d73/vietnam_share_bg.png";
    }

    private void A(Context r4) {
        String r0 = this.k;
        ed r1 = (ed) UnifyConfig.INSTANCE.getConfigData(BssCode.VIETNAM_INVITE_FRIEND);
        if (r1 != null) goto L5;
    L7:
        z(r4, t1.p(r0));
        return;
    L5:
        if (com.yy.base.utils.r.e(r1.c()) == true) goto L7;
        r0 = r1.c();
        goto L7
    }

    private void B(String r2, String r3, String r4) {
        downloader.c.a r0 = new downloader.c.a(r2, r3, r4);
        r0.j(100);
        r0.m(true);
        r0.f(new a(this, r2));
        r0.a().k();
    }

    private void C(String r3, String r4) {
        this.e = r4;
        this.f = r3;
        com.yy.base.logger.m.l("VietnamInviteCardModel", "onReadyData imagePath: %s  url: %s", new Object[]{r4, r3});
        b();
    }

    static /* synthetic */ void y(d0 r0, String r1, String r2) {
        r0.C(r1, r2);
    }

    private void z(Context r5, String r6) {
        String r7 = n0.g(r6) + ".png";
        String r0 = w1.W() + "/share" + File.separator;
        String r1 = r0 + r7;
        if (new File(r1).exists() == false) goto L6;
        C(r6, r1);
        return;
    L6:
        com.yy.base.logger.m.l("VietnamInviteCardModel", "checkFileIsExit need to download : %s", new Object[]{r6});
        B(r6, r0, r7);
    }

    @Override // com.yy.hiyo.share.sharetype.o, com.yy.hiyo.share.sharetype.g
    protected String h(boolean r2) {
        if (r2 == false) goto L7;
        return q(x0.k(R.string.tip_vietnam_invite_content));
    L7:
        return x0.k(R.string.tip_vietnam_invite_content);
    }

    @Override // com.yy.hiyo.share.sharetype.o, com.yy.hiyo.share.sharetype.g
    protected String i(boolean r2) {
        if (r2 == false) goto L7;
        return q(x0.k(R.string.title_vietnam_invite));
    L7:
        return x0.k(R.string.title_vietnam_invite);
    }

    @Override // com.yy.hiyo.share.sharetype.o, com.yy.hiyo.share.sharetype.g
    protected void n(Context r1) {
        A(r1);
    }
}
