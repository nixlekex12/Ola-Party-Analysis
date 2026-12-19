package com.yy.hiyo.mixmodule.oss.ali;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.proto.r;
import java.util.Locale;
import net.ihago.oss.api.upload.AliTokenInfo;
import net.ihago.oss.api.upload.Provider;
import net.ihago.oss.api.upload.TokenInfo;
import net.ihago.oss.api.upload.UploadTokenReq;
import net.ihago.oss.api.upload.UploadTokenRsp;

/* JADX INFO: loaded from: classes8.dex */
public class d implements com.yy.hiyo.mixmodule.oss.a<com.yy.hiyo.mixmodule.oss.ali.a.C2103a> {
    private com.yy.hiyo.mixmodule.oss.ali.a.C2103a a;

    class a extends com.yy.hiyo.proto.callback.d<UploadTokenRsp> {
        final /* synthetic */ com.yy.hiyo.mixmodule.oss.c d;
        final /* synthetic */ d f;

        a(d r1, com.yy.hiyo.mixmodule.oss.c r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return d.d(this.f, this.d);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            return d.d(this.f, this.d);
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull UploadTokenRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull UploadTokenRsp r2, long r3, String r5) {
            boolean r0 = com.yy.base.g.a;
            super.l(r2, r3, r5);
            if (r.u(r3) == false) goto L8;
            com.yy.hiyo.mixmodule.oss.ali.a.C2103a r4 = new com.yy.hiyo.mixmodule.oss.ali.a.C2103a();
            AliTokenInfo r6 = r2.token_info.ali_token_info;
            r4.a = r6;
            TokenInfo r7 = r2.backup_token_info;
            if (r7 == null) goto L7;
            r4.b = r7.ali_token_info;
        L7:
            r4.c = d.e(this.f, r6);
            r4.d = d.e(this.f, r4.b);
            d.f(this.f, r4);
            d.g(this.f, this.d);
            return;
        L8:
            d.h(this.f, this.d, (int) r3, r5);
        }
    }

    public d() {
    }

    public static /* synthetic */ void b(d r0, com.yy.hiyo.mixmodule.oss.c r1) {
        r0.n(r1);
    }

    public static /* synthetic */ void c(com.yy.hiyo.mixmodule.oss.c r0, int r1, String r2) {
        m(r0, r1, r2);
    }

    static /* synthetic */ boolean d(d r0, com.yy.hiyo.mixmodule.oss.c r1) {
        return r0.j(r1);
    }

    static /* synthetic */ long e(d r0, AliTokenInfo r1) {
        return r0.k(r1);
    }

    static /* synthetic */ com.yy.hiyo.mixmodule.oss.ali.a.C2103a f(d r0, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ void g(d r0, com.yy.hiyo.mixmodule.oss.c r1) {
        r0.p(r1);
    }

    static /* synthetic */ void h(d r0, com.yy.hiyo.mixmodule.oss.c r1, int r2, String r3) {
        r0.o(r1, r2, r3);
    }

    private static String i() {
        String r0 = com.yy.appbase.account.b.v();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        r0 = SystemUtils.e();
    L5:
        if (r0 != null) goto L9;
        return "";
    L9:
        return r0.toUpperCase(Locale.US);
    }

    private boolean j(com.yy.hiyo.mixmodule.oss.c<com.yy.hiyo.mixmodule.oss.ali.a.C2103a> r3) {
        o(r3, 99, "timeout");
        return false;
    }

    private long k(AliTokenInfo r7) {
        if (r7 != null) goto L5;
        return 0;
    L5:
        if (r7.ttl.longValue() > 0) goto L7;
        return 0;
    L7:
        return SystemClock.uptimeMillis() + ((r7.ttl.longValue() - 60) * 1000);
    }

    private boolean l() {
        long r0 = SystemClock.uptimeMillis();
        com.yy.hiyo.mixmodule.oss.ali.a.C2103a r2 = this.a;
        if (r2 != null) goto L5;
    L9:
        return false;
    L5:
        if (r0 >= r2.c) goto L9;
        if (r0 >= r2.d) goto L9;
        return true;
    }

    private static /* synthetic */ void m(com.yy.hiyo.mixmodule.oss.c r0, int r1, String r2) {
        r0.onFail(r1, r2);
    }

    private /* synthetic */ void n(com.yy.hiyo.mixmodule.oss.c r2) {
        r2.onSuccess(this.a);
    }

    private void o(final com.yy.hiyo.mixmodule.oss.c<com.yy.hiyo.mixmodule.oss.ali.a.C2103a> r2, final int r3, final String r4) {
        u.W(new c(r2, r3, r4));
    }

    private void p(final com.yy.hiyo.mixmodule.oss.c<com.yy.hiyo.mixmodule.oss.ali.a.C2103a> r2) {
        u.W(new b(this, r2));
    }

    @Override // com.yy.hiyo.mixmodule.oss.a
    public void a(com.yy.hiyo.mixmodule.oss.c<com.yy.hiyo.mixmodule.oss.ali.a.C2103a> r3, String r4) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (l() == false) goto L8;
        p(r3);
        return;
    L8:
        UploadTokenReq r5 = new UploadTokenReq.Builder().local_file_path("").provider(Integer.valueOf(Provider.PROVIDER_ALI.getValue())).reg_country_code(i()).method("POST").build();
        r.o().H(r5, new a(this, r3));
    }
}
