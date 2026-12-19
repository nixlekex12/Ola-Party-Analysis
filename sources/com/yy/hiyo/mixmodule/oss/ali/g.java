package com.yy.hiyo.mixmodule.oss.ali;

import android.text.TextUtils;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.proto.p0;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.oss.api.upload.Provider;
import net.ihago.oss.api.upload.TokenInfo;
import net.ihago.oss.api.upload.UploadTokenForAppReq;
import net.ihago.oss.api.upload.UploadTokenForAppRsp;

/* JADX INFO: loaded from: classes8.dex */
public class g implements com.yy.hiyo.mixmodule.oss.a<com.yy.hiyo.mixmodule.oss.ali.a.C2103a> {

    class a implements kotlin.jvm.functions.n<UploadTokenForAppRsp, Long, String, Unit> {
        final /* synthetic */ com.yy.hiyo.mixmodule.oss.c a;
        final /* synthetic */ g b;

        a(g r1, com.yy.hiyo.mixmodule.oss.c r2) {
            this.b = r1;
            this.a = r2;
        }

        public Unit a(UploadTokenForAppRsp r1, Long r2, String r3) {
            g.d(this.b, this.a);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ Unit invoke(UploadTokenForAppRsp r1, Long r2, String r3) {
            return a(r1, r2, r3);
        }
    }

    class b implements Function1<UploadTokenForAppRsp, Unit> {
        final /* synthetic */ com.yy.hiyo.mixmodule.oss.c a;
        final /* synthetic */ g b;

        b(g r1, com.yy.hiyo.mixmodule.oss.c r2) {
            this.b = r1;
            this.a = r2;
        }

        public Unit a(UploadTokenForAppRsp r4) {
            boolean r0 = com.yy.base.g.a;
            com.yy.hiyo.mixmodule.oss.ali.a.C2103a r1 = new com.yy.hiyo.mixmodule.oss.ali.a.C2103a();
            r1.a = r4.token_info.ali_token_info;
            TokenInfo r5 = r4.backup_token_info;
            if (r5 == null) goto L5;
            r1.b = r5.ali_token_info;
        L5:
            r1.c = -1;
            r1.d = -1;
            g.e(this.b, this.a, r1);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UploadTokenForAppRsp r1) {
            return a(r1);
        }
    }

    public g() {
    }

    public static /* synthetic */ void b(com.yy.hiyo.mixmodule.oss.c r0, int r1, String r2) {
        h(r0, r1, r2);
    }

    public static /* synthetic */ void c(com.yy.hiyo.mixmodule.oss.c r0, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r1) {
        i(r0, r1);
    }

    static /* synthetic */ boolean d(g r0, com.yy.hiyo.mixmodule.oss.c r1) {
        return r0.g(r1);
    }

    static /* synthetic */ void e(g r0, com.yy.hiyo.mixmodule.oss.c r1, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r2) {
        r0.k(r1, r2);
    }

    private static String f() {
        String r0 = com.yy.appbase.account.b.v();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        r0 = SystemUtils.e();
    L5:
        if (r0 != null) goto L9;
        return "";
    L9:
        return r0.toUpperCase(Locale.US);
    }

    private boolean g(com.yy.hiyo.mixmodule.oss.c<com.yy.hiyo.mixmodule.oss.ali.a.C2103a> r3) {
        j(r3, 99, "timeout");
        return false;
    }

    private static /* synthetic */ void h(com.yy.hiyo.mixmodule.oss.c r0, int r1, String r2) {
        r0.onFail(r1, r2);
    }

    private static /* synthetic */ void i(com.yy.hiyo.mixmodule.oss.c r0, com.yy.hiyo.mixmodule.oss.ali.a.C2103a r1) {
        r0.onSuccess(r1);
    }

    private void j(final com.yy.hiyo.mixmodule.oss.c<com.yy.hiyo.mixmodule.oss.ali.a.C2103a> r2, final int r3, final String r4) {
        u.W(new e(r2, r3, r4));
    }

    private void k(final com.yy.hiyo.mixmodule.oss.c<com.yy.hiyo.mixmodule.oss.ali.a.C2103a> r2, final com.yy.hiyo.mixmodule.oss.ali.a.C2103a r3) {
        u.W(new f(r2, r3));
    }

    @Override // com.yy.hiyo.mixmodule.oss.a
    public void a(com.yy.hiyo.mixmodule.oss.c<com.yy.hiyo.mixmodule.oss.ali.a.C2103a> r2, String r3) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        r2.onFail(-6, "file path is null");
        return;
    L8:
        UploadTokenForAppReq r4 = new UploadTokenForAppReq.Builder().local_file_path(r3).provider(Integer.valueOf(Provider.PROVIDER_ALI.getValue())).reg_country_code(f()).method("POST").build();
        ((net.ihago.oss.api.upload.a) p0.a(net.ihago.oss.api.upload.a.class)).b(r4).a().a(new b(this, r2)).a(new a(this, r2));
    }
}
