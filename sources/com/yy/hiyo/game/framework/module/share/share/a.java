package com.yy.hiyo.game.framework.module.share.share;

import android.os.Message;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.permission.helper.e;
import com.yy.appbase.permission.helper.j;
import com.yy.appbase.ui.toast.h;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.network.g;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.hiyo.share.base.f;
import com.yy.hiyo.share.base.p;
import com.yy.socialplatformbase.data.ShareData;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class a extends k implements f {

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.share.share.a$a, reason: collision with other inner class name */
    class C1848a extends j {
        final /* synthetic */ Message a;
        final /* synthetic */ a b;

        C1848a(a r1, Message r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r2) {
            Object r3 = this.a.obj;
            if ((r3 instanceof String) == false) goto L6;
            a r0 = this.b;
            a.tO(r0, (String) r3);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.share.share.a$b$a, reason: collision with other inner class name */
        class RunnableC1849a implements Runnable {
            final /* synthetic */ CommonShareData a;
            final /* synthetic */ b b;

            RunnableC1849a(b r1, CommonShareData r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.uO(this.b.b, this.a);
            }
        }

        b(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            CommonShareData r0 = (CommonShareData) com.yy.base.utils.json.a.l(this.a, CommonShareData.class);
            if (r0 != null) goto L6;
            com.yy.base.featurelog.d.b("FTSHARECommon", "parse share data error.", new Object[0]);
            return;
        L6:
            String r2 = r0.getImageUrl();
            if (p1.G(r2) == true) goto L9;
        L16:
            u.W(new RunnableC1849a(this, r0));
            return;
        L9:
            if (r2.startsWith("http") == true) goto L16;
            String r3 = com.yy.base.utils.filestorage.b.l().u() + File.separator + "shareTmp.png";
            w1.n(new File(r2), new File(r3));     // Catch: IOException -> L13
            r0.setImageUrl(r3);     // Catch: IOException -> L13
            boolean r5 = false;
        L15:
            m.l("CommonShareController", "exception:%b ,copy %s to %s", new Object[]{Boolean.valueOf(r5), r2, r3});
        L13:
            e = move-exception;
            e.printStackTrace();
            r5 = true;
            goto L15
        }
    }

    class c implements p {
        final /* synthetic */ CommonShareData a;
        final /* synthetic */ a b;

        c(a r1, CommonShareData r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.share.base.p
        public void a(int r3) {
            a.vO(this.b, r3, this.a);
        }
    }

    class d implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ CommonShareData a;
        final /* synthetic */ int b;
        final /* synthetic */ a c;

        d(a r1, CommonShareData r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r1, int r2, String r3) {
            com.yy.base.featurelog.d.b("FTSHARECommon", "getShortUrl onError: %s", new Object[]{r3});
            this.c.BO(this.b, this.a);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r3, String r4) {
            com.yy.base.featurelog.d.b("FTSHARECommon", "getShortUrl onSuccess", new Object[0]);
            this.a.setGoToUrl(r4);
            this.c.BO(this.b, this.a);
        }
    }

    public a(com.yy.framework.core.m r1) {
        super(r1);
    }

    private void AO(String r3) {
        if (p1.E(r3) == false) goto L6;
        com.yy.base.featurelog.d.b("FTSHARECommon", "json params is empty.", new Object[0]);
        return;
    L6:
        u.q(new b(this, r3));
    }

    private void CO(CommonShareData r5) {
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(10, ShareData.builder().k(0).g(true).h(r5.getTitle() + "\n" + r5.getContent() + "\n" + r5.getGoToUrl()).b());
    }

    private void DO(CommonShareData r4) {
        ShareData r5 = ShareData.builder().k(2).g(false).i(r4.getTitle()).h(r4.getContent()).c(r4.getGoToUrl()).j(2).b();
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(5, r5);
    }

    private void EO(CommonShareData r5) {
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(3, ShareData.builder().k(1).g(true).h(r5.getTitle() + "\n" + r5.getContent() + "\n" + r5.getGoToUrl()).e(r5.getImageUrl()).j(2).b());
    }

    private void FO(CommonShareData r6) {
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(1, ShareData.builder().k(0).g(true).h(r6.getTitle() + "\n" + r6.getContent() + "\n" + r6.getGoToUrl()).j(1).b());
    }

    private void GO(CommonShareData r3) {
        ShareData r4 = ShareData.builder().k(2).g(false).i(r3.getTitle()).h(r3.getContent()).c(r3.getGoToUrl()).j(1).b();
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(6, r4);
    }

    private void HO(CommonShareData r6) {
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(0, ShareData.builder().k(0).g(true).h(r6.getTitle() + "\n" + r6.getContent() + "\n" + r6.getGoToUrl()).b());
    }

    private void IO(CommonShareData r4) {
        ShareData r5 = ShareData.builder().k(2).g(false).i(r4.getTitle()).h(r4.getContent()).e(r4.getImageUrl()).c(r4.getGoToUrl()).j(2).b();
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(9, r5);
    }

    private void JO(CommonShareData r5) {
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(2, ShareData.builder().k(1).g(true).h(r5.getTitle() + "\n" + r5.getContent() + "\n" + r5.getGoToUrl()).e(r5.getImageUrl()).j(2).b());
    }

    static /* synthetic */ void tO(a r0, String r1) {
        r0.AO(r1);
    }

    static /* synthetic */ void uO(a r0, CommonShareData r1) {
        r0.zO(r1);
    }

    static /* synthetic */ void vO(a r0, int r1, CommonShareData r2) {
        r0.yO(r1, r2);
    }

    private void xO() {
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).FA();
    }

    private void yO(int r3, CommonShareData r4) {
        if (g.N(com.yy.base.g.b) == true) goto L6;
        h.c(x0.k(R.string.network_error), 0);
    L6:
        if (wO(r3) == true) goto L8;
        return;
    L8:
        ShortUrlUtil.getShortUrl(r4.getGoToUrl(), new d(this, r4, r3));
    }

    private void zO(CommonShareData r3) {
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).t3(this, new c(this, r3));
    }

    public void BO(int r2, CommonShareData r3) {
        if (r2 != 0) goto L4;
        HO(r3);
        return;
    L4:
        if (r2 != 1) goto L6;
        FO(r3);
        return;
    L6:
        if (r2 != 2) goto L8;
        JO(r3);
        return;
    L8:
        if (r2 != 3) goto L10;
        EO(r3);
        return;
    L10:
        if (r2 != 5) goto L12;
        DO(r3);
        return;
    L12:
        if (r2 != 6) goto L14;
        GO(r3);
        return;
    L14:
        if (r2 != 9) goto L16;
        IO(r3);
        return;
    L16:
        if (r2 == 10) goto L18;
        com.yy.base.featurelog.d.a("FTSHARECommon", "unable to handle this share type.", new Object[0]);
        return;
    L18:
        CO(r3);
    }

    @Override // com.yy.hiyo.share.base.f
    public String cE() {
        return "game_common_share";
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != com.yy.hiyo.game.framework.module.share.share.b.a) goto L6;
        e.f(getActivity(), new C1848a(this, r3));
        return;
    L6:
        if (r0 != com.yy.hiyo.game.framework.module.share.share.b.b) goto L8;
        xO();
        return;
    L8:
        com.yy.base.featurelog.d.a("FTSHARECommon", "unable to handle this message.", new Object[0]);
    }

    public boolean wO(int r3) {
        return ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).sj(r3);
    }
}
