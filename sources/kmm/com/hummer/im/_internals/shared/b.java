package kmm.com.hummer.im._internals.shared;

import com.yy.hiidostatis.api.HiidoSDK;

/* JADX INFO: loaded from: classes10.dex */
public final class b {
    public static void a(String r7, long r8, int r10) {
        if (r8 >= 0) goto L5;
        return;
    L5:
        String r3 = "kmm/" + r7 + "/" + kmm.com.hummer.im._internals.a.c;
        kmm.com.hummer.im._internals.bridge.h.a("RPTER", "report return code, uri: " + r3 + ", code: " + r10 + ", rtt: " + r8);
        HiidoSDK.o().x(50216, r3, r8, String.valueOf(r10));
    }
}
