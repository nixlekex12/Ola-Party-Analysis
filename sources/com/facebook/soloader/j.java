package com.facebook.soloader;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class j extends t {
    protected final File i;
    protected final String j;

    static /* synthetic */ class a {
    }

    private static final class b extends t.b implements Comparable {
        final ZipEntry c;
        final int d;

        b(String r2, ZipEntry r3, int r4) {
            super(r2, a(r3));
            this.c = r3;
            this.d = r4;
        }

        private static String a(ZipEntry r3) {
            return String.format("pseudo-zip-hash-1-%s-%s-%s-%s", new Object[]{r3.getName(), Long.valueOf(r3.getSize()), Long.valueOf(r3.getCompressedSize()), Long.valueOf(r3.getCrc())});
        }

        @Override // java.lang.Comparable
        public int compareTo(Object r2) {
            return this.a.compareTo(((b) r2).a);
        }
    }

    protected class c extends t.g {

        @Nullable
        private b[] a;
        private final ZipFile b;
        private final t c;
        final /* synthetic */ j d;

        private final class a extends t.e {
            private int a;
            final /* synthetic */ c b;

            private a(c r1) {
                this.b = r1;
            }

            /* synthetic */ a(c r1, a r2) {
                this(r1);
            }

            @Override // com.facebook.soloader.t.e
            public boolean a() {
                this.b.e();
                if (this.a >= c.c(this.b).length) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // com.facebook.soloader.t.e
            public t.d b() throws IOException {
                this.b.e();
                b[] r0 = c.c(this.b);
                int r1 = this.a;
                this.a = r1 + 1;
                b r2 = r0[r1];
                InputStream r3 = c.d(this.b).getInputStream(r2.c);
                return new t.f(r2, r3);
            L5:
                th = move-exception;
                if (r3 == null) goto L8;
                r3.close();
            L8:
                throw th;
            }
        }

        c(j r2, t r3) throws IOException {
            this.d = r2;
            this.b = new ZipFile(r2.i);
            this.c = r3;
        }

        static /* synthetic */ b[] c(c r0) {
            return r0.a;
        }

        static /* synthetic */ ZipFile d(c r0) {
            return r0.b;
        }

        @Override // com.facebook.soloader.t.g
        public final t.c a() throws IOException {
            return new t.c(e());
        }

        @Override // com.facebook.soloader.t.g
        public final t.e b() throws IOException {
            return new a(this, null);
        }

        @Override // com.facebook.soloader.t.g, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.b.close();
        }

        final b[] e() {
            if (this.a != null) goto L33;
            LinkedHashSet r0 = new LinkedHashSet();
            HashMap r1 = new HashMap();
            Pattern r2 = Pattern.compile(this.d.j);
            String[] r3 = q.k();
            Enumeration<? extends ZipEntry> r4 = this.b.entries();
        L6:
            if (r4.hasMoreElements() == false) goto L16;
            ZipEntry r5 = r4.nextElement();
            Matcher r6 = r2.matcher(r5.getName());
            if (r6.matches() == false) goto L6;
            String r7 = r6.group(1);
            String r8 = r6.group(2);
            int r9 = q.e(r3, r7);
            if (r9 < 0) goto L6;
            r0.add(r7);
            b r10 = (b) r1.get(r8);
            if (r10 == null) goto L15;
            if (r9 >= r10.d) goto L6;
        L15:
            r1.put(r8, new b(r8, r5, r9));
            goto L6
        L16:
            this.c.w((String[]) r0.toArray(new String[r0.size()]));
            b[] r11 = (b[]) r1.values().toArray(new b[r1.size()]);
            Arrays.sort(r11);
            int r12 = 0;
            int r13 = 0;
            int r14 = 0;
        L18:
            if (r13 >= r11.length) goto L24;
            b r15 = r11[r13];
            if (g(r15.c, r15.a) == false) goto L22;
            r14 = r14 + 1;
        L23:
            r13 = r13 + 1;
            goto L18
        L22:
            r11[r13] = null;
            goto L23
        L24:
            b[] r16 = new b[r14];
            int r17 = 0;
        L26:
            if (r12 >= r11.length) goto L31;
            b r18 = r11[r12];
            if (r18 == null) goto L30;
            r16[r17] = r18;
            r17 = r17 + 1;
        L30:
            r12 = r12 + 1;
            goto L26
        L31:
            this.a = r16;
        L33:
            return this.a;
        }

        protected boolean g(ZipEntry r1, String r2) {
            throw null;
        }
    }

    public j(Context r1, String r2, File r3, String r4) {
        super(r1, r2);
        this.i = r3;
        this.j = r4;
    }
}
