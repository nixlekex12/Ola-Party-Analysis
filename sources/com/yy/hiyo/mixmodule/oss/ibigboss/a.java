package com.yy.hiyo.mixmodule.oss.ibigboss;

import androidx.annotation.Nullable;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.n8;
import com.yy.base.utils.filestorage.b;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private OssSupportFormatBean a;

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.oss.ibigboss.a$a, reason: collision with other inner class name */
    private static class C2105a {
        private static final a a = null;

        static {
            a = new a();
        }

        static /* synthetic */ a a() {
            return a;
        }
    }

    public a() {
    }

    public static a a() {
        return C2105a.a();
    }

    private String c() {
        return b.l().t(true, "hago_oss_support_format_json_config");
    }

    private OssSupportFormatBean d(String r3) {
        if (p1.E(r3) == false) goto L10;
        return null;
    L10:
        return (OssSupportFormatBean) com.yy.base.utils.json.a.j(r3, OssSupportFormatBean.class);
    L7:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    private void e(String r4) {
        if (p1.G(r4) == false) goto L6;
        b.l().D(true, r4, "hago_oss_support_format_json_config");
        return;
    }

    @Nullable
    public OssSupportFormatBean b() {
        n8 r0 = (n8) UnifyConfig.INSTANCE.getConfigData(BssCode.OSS_MATCH);
        String r1 = c();
        if (r0 == null) goto L8;
        if (p1.k(r0.a(), r1) == true) goto L8;
        r1 = r0.a();
        e(r1);
        this.a = null;
    L8:
        if (this.a != null) goto L11;
        this.a = d(r1);
    L11:
        return this.a;
    }
}
