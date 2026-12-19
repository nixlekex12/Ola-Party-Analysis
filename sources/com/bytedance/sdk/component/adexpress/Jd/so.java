package com.bytedance.sdk.component.adexpress.Jd;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class so {

    public static final enum pvs extends Enum<pvs> {
        public static final pvs Jd = null;
        public static final pvs icD = null;
        public static final pvs pvs = null;
        private static final /* synthetic */ pvs[] sUS = null;
        public static final pvs vG = null;
        private String NB;

        static {
            pvs r0 = new pvs("HTML", 0, "text/html");
            pvs = r0;
            pvs r1 = new pvs("CSS", 1, "text/css");
            icD = r1;
            pvs r3 = new pvs("JS", 2, "application/x-javascript");
            vG = r3;
            pvs r5 = new pvs("IMAGE", 3, "image/*");
            Jd = r5;
            sUS = new pvs[]{r0, r1, r3, r5};
        }

        private pvs(String r1, int r2, String r3) {
            super(r1, r2);
            this.NB = r3;
        }

        public static pvs valueOf(String r1) {
            return (pvs) Enum.valueOf(pvs.class, r1);
        }

        public static pvs[] values() {
            return (pvs[]) sUS.clone();
        }

        public String pvs() {
            return this.NB;
        }
    }

    public static boolean icD(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return false;
    L5:
        Uri r3 = Uri.parse(r2);
        if (r3 != null) goto L8;
        return false;
    L8:
        String r4 = r3.getPath();
        if (TextUtils.isEmpty(r4) == false) goto L12;
        return false;
    L12:
        return r4.endsWith(".gif");
    }

    public static pvs pvs(String r2) {
        pvs r0 = pvs.Jd;
        if (TextUtils.isEmpty(r2) == false) goto L34;
    L31:
        return r0;
    L34:
        String r3 = Uri.parse(r2).getPath();     // Catch: Throwable -> L32
        if (r3 != null) goto L7;
    L33:
        goto L31
    L7:
        if (r3.endsWith(".css") == false) goto L10;
        r0 = pvs.icD;     // Catch: Throwable -> L32
        goto L33
    L10:
        if (r3.endsWith(".js") == false) goto L13;
        r0 = pvs.vG;     // Catch: Throwable -> L32
        goto L33
    L13:
        if (r3.endsWith(".jpg") == true) goto L33;
        if (r3.endsWith(".gif") == true) goto L33;
        if (r3.endsWith(".png") == true) goto L33;
        if (r3.endsWith(".jpeg") == true) goto L33;
        if (r3.endsWith(".webp") == true) goto L33;
        if (r3.endsWith(".bmp") == true) goto L33;
        if (r3.endsWith(".ico") == true) goto L33;
        if (r3.endsWith(".html") == false) goto L33;
        r0 = pvs.pvs;     // Catch: Throwable -> L32
        goto L33
    }
}
