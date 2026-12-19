package com.yy.hiyo.mixmodule.oss.ali;

import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import java.io.File;
import net.ihago.oss.api.upload.AliTokenInfo;

/* JADX INFO: loaded from: classes8.dex */
public class q {
    public static /* synthetic */ void a(String r0) {
        d(r0);
    }

    public static void b(final String r1) {
        u.q(new p(r1));
    }

    public static boolean c(AliTokenInfo r4, AliTokenInfo r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L28;
        if (r4 == null) goto L28;
        if (p1.m(r4.access_key_id, r5.access_key_id) == true) goto L13;
        return false;
    L13:
        if (p1.m(r4.access_key_secret, r5.access_key_secret) == true) goto L16;
        return false;
    L16:
        if (p1.m(r4.bucket, r5.bucket) == true) goto L19;
        return false;
    L19:
        if (p1.m(r4.cdn_access_domain, r5.cdn_access_domain) == true) goto L22;
        return false;
    L22:
        if (p1.m(r4.endpoint, r5.endpoint) == true) goto L25;
        return false;
    L25:
        if (p1.m(r4.security_token, r5.security_token) == true) goto L27;
        return false;
    L27:
        return true;
    L28:
        return false;
    }

    private static /* synthetic */ void d(String r3) {
        if (p1.G(r3) == true) goto L5;
        return;
    L5:
        if (r3.contains("com.live.party") == true) goto L7;
        return;
    L7:
        if (r3.contains("tmp") == true) goto L11;
        if (r3.contains("temp") == true) goto L11;
        return;
    L11:
        if (x1.A(r3) == false) goto L21;
        String r0 = w1.d0() + File.separator + new File(r3).getName();
        if (r3.contains("profile_share") == false) goto L15;
        return;
    L15:
        if (p1.n(r3, r0) == false) goto L23;
        w1.B(new File(r3));
        return;
    L23:
        return;
    }
}
