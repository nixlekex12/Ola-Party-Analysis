package com.yy.hiyo.im.base;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.n0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class k {

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ c b;
        final /* synthetic */ k c;

        /* JADX INFO: renamed from: com.yy.hiyo.im.base.k$a$a, reason: collision with other inner class name */
        class C1946a implements com.yy.appbase.service.oos.b {
            final /* synthetic */ a a;

            C1946a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.oos.b
            public void b(UploadObjectRequest r2, int r3, Exception r4) {
                a r5 = this.a;
                c r0 = r5.b;
                if (r0 == null) goto L6;
                r0.a(r5.a, r3, r4);
                return;
            }

            @Override // com.yy.appbase.service.oos.b
            public /* synthetic */ boolean c() {
                return com.yy.appbase.service.oos.a.a(this);
            }

            @Override // com.yy.appbase.service.oos.b
            public void d(UploadObjectRequest r3) {
                String r4 = r3.mUrl;
                a r0 = this.a;
                c r1 = r0.b;
                if (r1 == null) goto L6;
                r1.b(r0.a, r4);
                return;
            }
        }

        a(k r1, String r2, c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void a(c r0, String r1, int r2, int r3) {
            b(r0, r1, r2, r3);
        }

        private static /* synthetic */ void b(c r0, String r1, int r2, int r3) {
            if (r0 == null) goto L5;
            r0.c(r1, r2, r3);
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            BitmapFactory.Options r0 = new BitmapFactory.Options();
            r0.inJustDecodeBounds = true;
            x1.e(this.a, r0);
            final int r1 = r0.outWidth;
            final int r2 = r0.outHeight;
            int r3 = this.a.lastIndexOf(".");
            if (r3 < 0) goto L5;
            String r4 = this.a.substring(r3);
        L15:
            String r5 = w1.N(new File(this.a), 1000);     // Catch: IOException -> L8
        L11:
            if (TextUtils.isEmpty(r5) == false) goto L13;
            r5 = com.yy.appbase.account.b.n() + "_" + n0.g(this.a) + "_" + System.currentTimeMillis();
        L13:
            String r6 = "im/image/" + r5 + r4;
            final c r7 = this.b;
            final String r8 = this.a;
            u.W(new j(r7, r8, r1, r2));
            ((y) ServiceManagerProxy.d().U(y.class)).bf(r6, this.a, new C1946a(this));
            return;
        L8:
            e = move-exception;
            e.printStackTrace();
            r5 = "";
            goto L11
        L5:
            r4 = ".jpg";
            goto L15
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ c b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ k f;

        class a implements com.yy.appbase.service.oos.b {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.oos.b
            public void b(UploadObjectRequest r2, int r3, Exception r4) {
                b r5 = this.a;
                c r0 = r5.b;
                if (r0 == null) goto L6;
                r0.a(r5.a, r3, r4);
                return;
            }

            @Override // com.yy.appbase.service.oos.b
            public /* synthetic */ boolean c() {
                return com.yy.appbase.service.oos.a.a(this);
            }

            @Override // com.yy.appbase.service.oos.b
            public void d(UploadObjectRequest r3) {
                String r4 = r3.mUrl;
                b r0 = this.a;
                c r1 = r0.b;
                if (r1 == null) goto L6;
                r1.b(r0.a, r4);
                return;
            }
        }

        b(k r1, String r2, c r3, int r4, int r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public static /* synthetic */ void a(c r0, String r1, int r2, int r3) {
            b(r0, r1, r2, r3);
        }

        private static /* synthetic */ void b(c r0, String r1, int r2, int r3) {
            if (r0 == null) goto L5;
            r0.c(r1, r2, r3);
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = this.a.lastIndexOf(".");
            if (r0 < 0) goto L5;
            String r1 = this.a.substring(r0);
        L15:
            String r2 = w1.N(new File(this.a), 1000);     // Catch: IOException -> L8
        L11:
            if (TextUtils.isEmpty(r2) == false) goto L13;
            r2 = com.yy.appbase.account.b.n() + "_" + n0.g(this.a) + "_" + System.currentTimeMillis();
        L13:
            String r3 = "im/image/" + r2 + r1;
            final c r4 = this.b;
            final String r5 = this.a;
            final int r6 = this.c;
            final int r7 = this.d;
            u.W(new l(r4, r5, r6, r7));
            ((y) ServiceManagerProxy.d().U(y.class)).bf(r3, this.a, new a(this));
            return;
        L8:
            e = move-exception;
            e.printStackTrace();
            r2 = "";
            goto L11
        L5:
            r1 = ".jpg";
            goto L15
        }
    }

    public interface c {
        void a(String r1, int r2, Exception r3);

        void b(String r1, String r2);

        void c(String r1, int r2, int r3);
    }

    public k() {
    }

    public void a(String r2, c r3) {
        u.q(new a(this, r2, r3));
    }

    public void b(String r8, c r9, int r10, int r11) {
        u.q(new b(this, r8, r9, r10, r11));
    }
}
