package com.yy.hiyo.mixmodule.oss;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.utils.p1;
import com.yy.hiyo.mixmodule.oss.ali.j;
import com.yy.hiyo.mixmodule.oss.google.u;
import com.yy.hiyo.mixmodule.oss.ibigboss.OssSupportFormatBean;
import java.io.File;
import java.util.Iterator;
import net.ihago.oss.api.upload.AliTokenInfo;

/* JADX INFO: loaded from: classes8.dex */
public class i implements y {
    public i() {
    }

    public static /* synthetic */ void b(i r0, String r1, String r2, com.yy.appbase.service.oos.b r3) {
        r0.l(r1, r2, r3);
    }

    public static /* synthetic */ void c(i r0, String r1, byte[] r2, com.yy.appbase.service.oos.b r3) {
        r0.i(r1, r2, r3);
    }

    public static /* synthetic */ void d(i r0, String r1, String r2, AliTokenInfo r3, com.yy.appbase.service.oos.b r4) {
        r0.n(r1, r2, r3, r4);
    }

    public static /* synthetic */ void e(String r0) {
        h(r0);
    }

    private d f(UploadObjectRequest r4) {
        String r5 = r4.getUploadFilePath();
        OssSupportFormatBean r0 = com.yy.hiyo.mixmodule.oss.ibigboss.a.a().b();
        if (p1.E(r5) == true) goto L23;
        if (r0 == null) goto L23;
        String r6 = MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(r5)).toString());
        Iterator<String> r1 = r0.mAliOssSupportFormat.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        if (p1.n(r6, r1.next()) == false) goto L8;
        return j.p();
    L13:
        Iterator<String> r2 = r0.mGoogleOssSupportFormat.iterator();
    L15:
        if (r2.hasNext() == false) goto L21;
        if (p1.n(r6, r2.next()) == false) goto L15;
        return u.i();
    L21:
        return j.p();
    L23:
        return j.p();
    }

    private static /* synthetic */ void h(String r1) {
        u.i().e(r1);
        j.p().n(r1);
    }

    private /* synthetic */ void i(String r2, byte[] r3, com.yy.appbase.service.oos.b r4) {
        p(new UploadObjectRequest(r2, r3), r4);
    }

    private /* synthetic */ void l(String r2, String r3, com.yy.appbase.service.oos.b r4) {
        p(new UploadObjectRequest(r2, r3), r4);
    }

    private /* synthetic */ void n(String r2, String r3, AliTokenInfo r4, com.yy.appbase.service.oos.b r5) {
        UploadObjectRequest r0 = new UploadObjectRequest(r2, r3);
        r0.token = r4;
        p(r0, r5);
    }

    private void p(UploadObjectRequest r2, com.yy.appbase.service.oos.b r3) {
        f(r2).a(r2, r3);
    }

    @Override // com.yy.appbase.service.y
    public void Ed(final String r2, final byte[] r3, final com.yy.appbase.service.oos.b r4) {
        com.yy.base.taskexecutor.u.q(new e(this, r2, r3, r4));
    }

    @Override // com.yy.appbase.service.y
    public void S5(final String r8, final String r9, final AliTokenInfo r10, final com.yy.appbase.service.oos.b r11) {
        com.yy.base.taskexecutor.u.q(new f(this, r8, r9, r10, r11));
    }

    @Override // com.yy.appbase.service.y
    public void bf(final String r2, final String r3, final com.yy.appbase.service.oos.b r4) {
        com.yy.base.taskexecutor.u.q(new g(this, r2, r3, r4));
    }

    @Override // com.yy.appbase.service.y
    public void bp(final String r1, String r2) {
        com.yy.base.taskexecutor.u.q(new h(r1));
    }
}
