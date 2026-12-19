package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.hiyo.grace.r1;
import com.live.party.R;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.n0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class k extends g {
    private boolean k;

    class a implements com.hiyo.grace.h<File> {
        final /* synthetic */ String a;
        final /* synthetic */ k b;

        a(k r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void c(a r0, r1 r1, String r2) {
            r0.d(r1, r2);
        }

        private /* synthetic */ void d(r1 r2, String r3) {
            w1.y0(((File) r2.c()).getAbsolutePath(), r3);
            k r4 = this.b;
            r4.e = ((File) r2.c()).getAbsolutePath();
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<File> r3, Throwable r4) {
            com.yy.base.featurelog.d.a("FTQuicFileDownload", "AdPictureCardModel error e = " + r4, new Object[0]);
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 0);
            l r5 = this.b.d;
            if (r5 == null) goto L6;
            r5.qA(false);
            return;
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<File> r3, final r1<File> r4) {
            com.yy.base.featurelog.d.a("FTQuicFileDownload", "AdPictureCardModel sucess", new Object[0]);
            final String r5 = this.a;
            Runnable r0 = new i(this, r4, r5);
            final k r6 = this.b;
            com.yy.base.taskexecutor.u.t(r0, new j(r6));
        }
    }

    public k(boolean r1, UserInfoKS r2, com.yy.appbase.service.c0 r3, com.yy.framework.core.ui.dialog.frame.h r4) {
        super(r2, r3, r4);
        this.k = r1;
    }

    public static /* synthetic */ void r(k r0) {
        r0.v();
    }

    private void s(String r3, String r4) {
        HttpUtil.downloadFile(this.f, r3, new a(this, r4));
    }

    private String t(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return null;
    L6:
        int r1 = r5.lastIndexOf(".");
        if (r1 == (-1)) goto L9;
        String r2 = r5.substring(r1);
    L11:
        if (Build.VERSION.SDK_INT <= 21) goto L13;
    L15:
        StringBuilder r0 = new StringBuilder();
        String r6 = n0.g(r5);
    L16:
        r0.append(r6);
        r0.append(r2);
        String r7 = r0.toString();
        StringBuilder r3 = new StringBuilder();
        r3.append(com.yy.base.utils.filestorage.b.l().h());
        String r4 = File.separator;
        r3.append(r4);
        r3.append("share_img");
        r3.append(r4);
        r3.append(r7);
        return r3.toString();
    L13:
        if (d1.g("md5string", true) == false) goto L15;
        r6 = com.yy.base.utils.s.g(r5.replace(".", ""));
        r0 = new StringBuilder();
        goto L16
    L9:
        r2 = ".jpg";
        goto L11
    }

    private String u() {
        StringBuilder r0 = new StringBuilder();
        r0.append(com.yy.base.utils.filestorage.b.l().h());
        String r1 = File.separator;
        r0.append(r1);
        r0.append("share_img");
        r0.append(r1);
        r0.append("share_img_tmp");
        return r0.toString();
    }

    private /* synthetic */ void v() {
        String r0 = d();
        this.f = r0;
        String r1 = t(r0);
        if (w1.j0(r1) == false) goto L5;
        this.e = r1;
        b();
        return;
    L5:
        String r2 = u();
        if (w1.l0(r2) == false) goto L8;
        w1.x0(r2);
        return;
    L8:
        s(r2, r1);
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String h(boolean r2) {
        if (r2 == false) goto L7;
        return q(x0.k(R.string.title_invite_share_text));
    L7:
        return x0.k(R.string.title_invite_share_text);
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String i(boolean r2) {
        if (r2 == false) goto L7;
        return q(x0.k(R.string.title_invite_share_title));
    L7:
        return x0.k(R.string.title_invite_share_title);
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String j() {
        return c();
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected void n(Context r1) {
        if (this.k == true) goto L6;
        b();
        return;
    L6:
        com.yy.base.taskexecutor.u.q(new h(this));
    }
}
