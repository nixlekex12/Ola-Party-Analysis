package com.applovin.impl;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import com.huawei.hms.support.api.entity.auth.AuthCode;

/* JADX INFO: loaded from: classes.dex */
public abstract class b7 {

    private static final class a {
        public static boolean a(Throwable r0) {
            return r0 instanceof DeniedByServerException;
        }

        public static boolean b(Throwable r0) {
            return r0 instanceof NotProvisionedException;
        }
    }

    private static final class b {
        public static boolean a(Throwable r0) {
            return r0 instanceof MediaDrm.MediaDrmStateException;
        }

        public static int b(Throwable r0) {
            return r2.a(yp.a(((MediaDrm.MediaDrmStateException) r0).getDiagnosticInfo()));
        }
    }

    private static final class c {
        public static boolean a(Throwable r0) {
            return r0 instanceof MediaDrmResetException;
        }
    }

    public static int a(Exception r5, int r6) {
        int r0 = yp.a;
        if (r0 < 21) goto L9;
        if (b.a(r5) == false) goto L9;
        return b.b(r5);
    L9:
        if (r0 < 23) goto L14;
        if (c.a(r5) == false) goto L14;
        return AuthCode.StatusCode.PERMISSION_EXPIRED;
    L14:
        if (r0 >= 18) goto L16;
    L18:
        if (r0 < 18) goto L24;
        if (a.a(r5) == false) goto L24;
        return 6007;
    L24:
        if ((r5 instanceof tp) == false) goto L28;
        return 6001;
    L28:
        if ((r5 instanceof w5.e) == false) goto L32;
        return 6003;
    L32:
        if ((r5 instanceof ub) == false) goto L36;
        return 6008;
    L36:
        if (r6 != 1) goto L39;
        return AuthCode.StatusCode.PERMISSION_EXPIRED;
    L39:
        if (r6 != 2) goto L43;
        return AuthCode.StatusCode.PERMISSION_NOT_EXIST;
    L43:
        if (r6 != 3) goto L46;
        return 6002;
    L46:
        throw new IllegalArgumentException();
    L16:
        if (a.b(r5) == false) goto L18;
        return 6002;
    }
}
