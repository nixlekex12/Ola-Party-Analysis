package com.facebook.soloader;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends t {

    static /* synthetic */ class a {
    }

    private final class b extends t.g {
        private final c[] a;
        final /* synthetic */ i b;

        private final class a extends t.e {
            private int a;
            final /* synthetic */ b b;

            private a(b r1) {
                this.b = r1;
            }

            /* synthetic */ a(b r1, a r2) {
                this(r1);
            }

            @Override // com.facebook.soloader.t.e
            public boolean a() {
                if (this.a >= b.c(this.b).length) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // com.facebook.soloader.t.e
            public t.d b() throws IOException {
                c[] r0 = b.c(this.b);
                int r1 = this.a;
                this.a = r1 + 1;
                c r2 = r0[r1];
                FileInputStream r3 = new FileInputStream(r2.c);
                return new t.f(r2, r3);
            L5:
                th = move-exception;
                r3.close();
                throw th;
            }
        }

        b(i r18, t r19) throws IOException {
            this.b = r18;
            File r2 = new File("/data/local/tmp/exopackage/" + r18.d.getPackageName() + "/native-libs/");
            ArrayList r0 = new ArrayList();
            LinkedHashSet r3 = new LinkedHashSet();
            String[] r4 = q.k();
            int r5 = r4.length;
            int r6 = 0;
            int r7 = 0;
        L3:
            if (r7 >= r5) goto L49;
            String r8 = r4[r7];
            File r9 = new File(r2, r8);
            if (r9.isDirectory() == false) goto L33;
            r3.add(r8);
            File r10 = new File(r9, "metadata.txt");
            if (r10.isFile() == false) goto L33;
            FileReader r11 = new FileReader(r10);
            BufferedReader r12 = new BufferedReader(r11);     // Catch: Throwable -> L42
        L51:
            String r13 = r12.readLine();     // Catch: Throwable -> L34
            if (r13 == null) goto L31;
            if (r13.length() == 0) goto L51;
            int r14 = r13.indexOf(32);     // Catch: Throwable -> L34
            if (r14 == (-1)) goto L30;
            String r15 = r13.substring(r6, r14) + ".so";     // Catch: Throwable -> L34
            int r16 = r0.size();     // Catch: Throwable -> L34
            int r17 = 0;
        L20:
            if (r17 >= r16) goto L25;
            if (((c) r0.get(r17)).a.equals(r15) == true) goto L23;
            r17 = r17 + 1;     // Catch: Throwable -> L34
            goto L20
        L23:
            boolean r20 = true;
        L26:
            if (r20 == false) goto L28;
        L27:
            r6 = 0;
            goto L51
        L28:
            String r21 = r13.substring(r14 + 1);     // Catch: Throwable -> L34
            r0.add(new c(r15, r21, new File(r9, r21)));     // Catch: Throwable -> L34
            goto L27
        L25:
            r20 = false;
            goto L26
        L30:
            throw new RuntimeException("illegal line in exopackage metadata: [" + r13 + "]");     // Catch: Throwable -> L34
        L31:
            r12.close();     // Catch: Throwable -> L42
            r11.close();
        L34:
            th = move-exception;
            r12.close();     // Catch: Throwable -> L38
        L72:
            throw th;     // Catch: Throwable -> L42
        L38:
            th = move-exception;
            th.addSuppressed(th);     // Catch: Throwable -> L42
            throw th;     // Catch: Throwable -> L42
        L42:
            th = move-exception;
            r11.close();     // Catch: Throwable -> L46
            throw th;
        L46:
            th = move-exception;
            th.addSuppressed(th);
            throw th;
        L33:
            r7 = r7 + 1;
            r6 = 0;
            goto L3
        L49:
            r19.w((String[]) r3.toArray(new String[r3.size()]));
            this.a = (c[]) r0.toArray(new c[r0.size()]);
        }

        static /* synthetic */ c[] c(b r0) {
            return r0.a;
        }

        @Override // com.facebook.soloader.t.g
        public t.c a() throws IOException {
            return new t.c(this.a);
        }

        @Override // com.facebook.soloader.t.g
        public t.e b() throws IOException {
            return new a(this, null);
        }
    }

    private static final class c extends t.b {
        final File c;

        c(String r1, String r2, File r3) {
            super(r1, r2);
            this.c = r3;
        }
    }

    public i(Context r1, String r2) {
        super(r1, r2);
    }

    @Override // com.facebook.soloader.t
    protected t.g s(byte r1) throws IOException {
        return new b(this, this);
    }
}
