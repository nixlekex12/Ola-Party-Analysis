package com.yy.hiyo.mixmodule.oss.ali;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.yy.base.taskexecutor.u;
import net.ihago.oss.api.upload.AliTokenInfo;

/* JADX INFO: loaded from: classes8.dex */
public class o {
    private String a;
    private String b;
    private byte[] c;

    class a implements OSSCompletedCallback<PutObjectRequest, PutObjectResult> {
        final /* synthetic */ AliTokenInfo a;
        final /* synthetic */ com.yy.hiyo.mixmodule.oss.b b;
        final /* synthetic */ o c;

        a(o r1, AliTokenInfo r2, com.yy.hiyo.mixmodule.oss.b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(PutObjectRequest r5, ClientException r6, ServiceException r7) {
            o r0 = this.c;
            com.yy.hiyo.mixmodule.oss.b r1 = this.b;
            if (r6 == null) goto L5;
            Exception r2 = r6;
        L6:
            o.g(r0, r1, 2222220, r2);
            Throwable r8 = r6;
            if (r6 != null) goto L10;
            r8 = r7;
        L10:
            com.yy.base.logger.m.e("AliUploader", r8);
            if (r5 != null) goto L13;
            String r9 = "file path is empty";
        L14:
            com.yy.base.logger.m.l("AliUploader", r9, new Object[0]);
            return;
        L13:
            r9 = r5.getUploadFilePath();
            goto L14
        L5:
            r2 = r7;
            goto L6
        }

        public void b(PutObjectRequest r3, PutObjectResult r4) {
            String r5 = "https://" + this.a.cdn_access_domain + "/" + this.a.blob_prefix + o.e(this.c);
            com.yy.base.logger.m.l("AliUploader", "upload to aliyun successfully url " + r5, new Object[0]);
            o.f(this.c, this.b, r5);
        }

        @Override // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
        public /* bridge */ /* synthetic */ void onFailure(OSSRequest r1, ClientException r2, ServiceException r3) {
            a((PutObjectRequest) r1, r2, r3);
        }

        @Override // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
        public /* bridge */ /* synthetic */ void onSuccess(OSSRequest r1, OSSResult r2) {
            b((PutObjectRequest) r1, (PutObjectResult) r2);
        }
    }

    o() {
        if (com.yy.base.g.f == false) goto L5;
        OSSLog.enableLog();
        return;
    L5:
        OSSLog.disableLog();
    }

    public static /* synthetic */ void a(o r0, com.yy.hiyo.mixmodule.oss.b r1, PutObjectRequest r2, long r3, long r5) {
        r0.k(r1, r2, r3, r5);
    }

    public static /* synthetic */ void b(com.yy.hiyo.mixmodule.oss.b r0, long r1, long r3) {
        i(r0, r1, r3);
    }

    public static /* synthetic */ void c(com.yy.hiyo.mixmodule.oss.b r0, int r1, Exception r2) {
        h(r0, r1, r2);
    }

    public static /* synthetic */ void d(com.yy.hiyo.mixmodule.oss.b r0, String r1) {
        j(r0, r1);
    }

    static /* synthetic */ String e(o r0) {
        return r0.b;
    }

    static /* synthetic */ void f(o r0, com.yy.hiyo.mixmodule.oss.b r1, String r2) {
        r0.n(r1, r2);
    }

    static /* synthetic */ void g(o r0, com.yy.hiyo.mixmodule.oss.b r1, int r2, Exception r3) {
        r0.l(r1, r2, r3);
    }

    private static /* synthetic */ void h(com.yy.hiyo.mixmodule.oss.b r0, int r1, Exception r2) {
        r0.a(r1, r2);
    }

    private static /* synthetic */ void i(com.yy.hiyo.mixmodule.oss.b r0, long r1, long r3) {
        r0.b(r1, r3);
    }

    private static /* synthetic */ void j(com.yy.hiyo.mixmodule.oss.b r0, String r1) {
        r0.onSuccess(r1);
    }

    private /* synthetic */ void k(com.yy.hiyo.mixmodule.oss.b r7, PutObjectRequest r8, long r9, long r11) {
        m(r7, r9, r11);
    }

    private void l(final com.yy.hiyo.mixmodule.oss.b r2, final int r3, final Exception r4) {
        u.W(new n(r2, r3, r4));
    }

    private void m(final com.yy.hiyo.mixmodule.oss.b r8, final long r9, final long r11) {
        u.W(new l(r8, r9, r11));
    }

    private void n(final com.yy.hiyo.mixmodule.oss.b r2, final String r3) {
        u.W(new m(r2, r3));
    }

    public static void o(OSSClient r7, AliTokenInfo r8, String r9, String r10, byte[] r11, com.yy.hiyo.mixmodule.oss.b r12) {
        new o().p(r7, r8, r9, r10, r11, r12);
    }

    private void p(OSSClient r5, AliTokenInfo r6, String r7, String r8, byte[] r9, final com.yy.hiyo.mixmodule.oss.b r10) {
        com.yy.base.logger.m.l("AliUploader", "get upload token successfully", new Object[0]);
        if (r10 != null) goto L5;
        return;
    L5:
        this.a = r7;
        this.b = r8;
        this.c = r9;
        PutObjectRequest r11 = new PutObjectRequest(r6.bucket, r6.blob_prefix + this.b, this.a);
        r11.setUploadData(this.c);
        r11.setProgressCallback(new k(this, r10));
        com.yy.base.logger.m.l("AliUploader", "start uploading to Aliyun", new Object[0]);
        r5.asyncPutObject(r11, new a(this, r6, r10));
    }
}
