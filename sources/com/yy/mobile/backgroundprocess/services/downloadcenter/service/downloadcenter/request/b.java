package com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request;

import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import java.io.File;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    @Nullable
    public static a a(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4) {
        if (c(r4) == true) goto L6;
        return null;
    L6:
        String r0 = r4.i(RemoteMessageConst.Notification.URL);
        File r1 = new File(r4.i("path"), r4.i("filename"));
        boolean r3 = true;
        if (r4.e("ctrans") == 1) goto L10;
        r3 = false;
    L10:
        a r2 = new a(r0, r1.getPath(), r3);
        b(r4, r2);
        return r2;
    }

    private static void b(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r14, a r15) {
        if (r14.e("ctrans") != 1) goto L5;
        boolean r0 = true;
    L6:
        long r3 = r14.g("cursize");
        if (r0 == true) goto L9;
    L11:
        String r1 = r14.i("etagkey");
        if (p1.k(r1, "sha1") == false) goto L15;
        r15.E(2);
    L17:
        String r2 = r14.d("etagcontent");
        String r4 = r14.d("referer");
        String r6 = r14.d("cookie");
        String r7 = r14.d("useragent");
        int r8 = r14.e("dgroup");
        String r9 = r14.d("maxconcurrency");
        String r10 = r14.d("speedlimit");
        String r11 = r14.d("download_type");
        String r12 = r14.d("progressinterval");
        boolean r13 = r14.b("progresssupportbytes");
        r15.D(r11);
        if (p1.E(r2) == true) goto L21;
        r15.G(r2);
    L21:
        if (p1.E(r4) == true) goto L24;
        r15.getHeaders().put("Referer", r4);
    L24:
        if (p1.E(r6) == true) goto L27;
        r15.getHeaders().put("Cookie", r6);
    L27:
        if (p1.E(r7) == true) goto L30;
        r15.getHeaders().put("User-Agent", r7);
    L30:
        if (r8 <= 0) goto L39;
        if (p1.G(r9) == false) goto L36;
        int r16 = p1.O(r9, 1);
        if (g.f == false) goto L37;
        m.l("DownloadRequestBuilder", " url:%s group:%d maxConcurrency:%d", new Object[]{r14.i(RemoteMessageConst.Notification.URL), Integer.valueOf(r8), Integer.valueOf(r16)});
    L37:
        r15.C(String.valueOf(r8), r16);
        goto L39
    L36:
        r16 = 1;
    L39:
        if (p1.G(r12) == false) goto L41;
        r15.H(p1.O(r12, -1));
    L41:
        r15.W(r13);
        if (p1.G(r10) == false) goto L47;
        r15.Z(p1.O(r10, -1));
        if (g.f == false) goto L48;
        m.l("DownloadRequestBuilder", " url:%s speedLimitValue:%s", new Object[]{r14.i(RemoteMessageConst.Notification.URL), r10});
        return;
    L48:
        return;
    L47:
        return;
    L15:
        if (p1.k(r1, "md5") == false) goto L17;
        r15.E(3);
        goto L17
    L9:
        if (r3 <= 0) goto L11;
        r15.X(r3);
        goto L11
    L5:
        r0 = false;
        goto L6
    }

    private static boolean c(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        String r1 = r4.i(RemoteMessageConst.Notification.URL);
        String r2 = r4.i("path");
        String r5 = r4.i("filename");
        if (p1.E(r1) == false) goto L8;
    L14:
        return false;
    L8:
        if (p1.E(r2) == true) goto L14;
        if (p1.E(r5) == true) goto L14;
        return true;
    }
}
