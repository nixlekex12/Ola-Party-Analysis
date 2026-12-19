package com.yy.hiyo.share.download.request;

import android.os.Build;
import android.text.TextUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.n0;
import com.yy.base.utils.s;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class b extends com.yy.hiyo.share.download.request.a {

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.yy.hiyo.share.download.request.b$b, reason: collision with other inner class name */
    public static class C2323b {
        private b a;

        public C2323b() {
            this.a = new b(null);
        }

        private String c(String r5) {
            if (TextUtils.isEmpty(r5) == false) goto L6;
            return null;
        L6:
            int r1 = r5.lastIndexOf(".");
            if (r1 == (-1)) goto L9;
            String r2 = r5.substring(r1);
        L11:
            if (Build.VERSION.SDK_INT <= 21) goto L13;
        L15:
            StringBuilder r0 = new StringBuilder();
            String r6 = n0.g(r5);
        L16:
            r0.append(r6);
            r0.append(r2);
            String r7 = r0.toString();
            StringBuilder r3 = new StringBuilder();
            r3.append(com.yy.base.utils.filestorage.b.l().h());
            String r4 = File.separator;
            r3.append(r4);
            r3.append("share_img");
            r3.append(r4);
            r3.append(r7);
            return r3.toString();
        L13:
            if (d1.g("md5string", true) == false) goto L15;
            r6 = s.g(r5.replace(".", ""));
            r0 = new StringBuilder();
            r0.append("image");
            goto L16
        L9:
            r2 = ".jpg";
            goto L11
        }

        public b a() {
            return this.a;
        }

        public C2323b b(com.yy.hiyo.share.base.b r2) {
            this.a.b = r2;
            return this;
        }

        public C2323b d(String r2) {
            this.a.a.d(r2);
            this.a.a.c(c(r2));
            return this;
        }
    }

    private b() {
    }

    /* synthetic */ b(a r1) {
        this();
    }

    public static C2323b e() {
        return new C2323b();
    }
}
