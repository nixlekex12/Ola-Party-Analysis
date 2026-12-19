package com.yy.base.image.compress;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.util.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.b1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class Luban implements Handler.Callback {
    private String a;
    private boolean b;
    private int c;
    private i d;
    private h f;
    private c g;
    private List<f> h;
    private CopyOnWriteArrayList<com.yy.base.image.compress.a> i;
    private volatile int j;
    private Builder.ForceCompressFormat[] k;
    private int l;
    private Handler m;

    public static class Builder {
        private Context a;
        private String b;
        private int c;
        private i d;
        private h e;
        private com.yy.base.image.compress.c f;
        private List<f> g;
        private ForceCompressFormat[] h;
        private int i;

        public static final enum ForceCompressFormat extends Enum<ForceCompressFormat> {
            private static final /* synthetic */ ForceCompressFormat[] $VALUES = null;
            public static final ForceCompressFormat HEIF = null;
            public static final ForceCompressFormat JPG = null;
            public static final ForceCompressFormat PNG = null;
            public static final ForceCompressFormat WEBP = null;
            String[] extendNames;

            static {
                ForceCompressFormat r0 = new ForceCompressFormat("HEIF", 0, new String[]{"heif", "heic"});
                HEIF = r0;
                ForceCompressFormat r1 = new ForceCompressFormat("JPG", 1, new String[]{"jpg", "jpeg"});
                JPG = r1;
                ForceCompressFormat r2 = new ForceCompressFormat("PNG", 2, new String[]{"png"});
                PNG = r2;
                ForceCompressFormat r4 = new ForceCompressFormat("WEBP", 3, new String[]{"webp"});
                WEBP = r4;
                $VALUES = new ForceCompressFormat[]{r0, r1, r2, r4};
            }

            private ForceCompressFormat(String r1, int r2, String... r3) {
                super(r1, r2);
                this.extendNames = r3;
            }

            public static ForceCompressFormat valueOf(String r1) {
                return (ForceCompressFormat) Enum.valueOf(ForceCompressFormat.class, r1);
            }

            public static ForceCompressFormat[] values() {
                return (ForceCompressFormat[]) $VALUES.clone();
            }
        }

        class a implements f {
            final /* synthetic */ File a;
            final /* synthetic */ Builder b;

            a(Builder r1, File r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.base.image.compress.f
            public String D() {
                return this.a.getAbsolutePath();
            }

            @Override // com.yy.base.image.compress.f
            public /* synthetic */ void a(String r1) {
                e.b(this, r1);
            }

            @Override // com.yy.base.image.compress.f
            public InputStream f0() throws IOException {
                return new FileInputStream(this.a);
            }

            @Override // com.yy.base.image.compress.f
            public /* synthetic */ Uri getUri() {
                return e.a(this);
            }
        }

        class b implements f {
            final /* synthetic */ String a;
            final /* synthetic */ Builder b;

            b(Builder r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.base.image.compress.f
            public String D() {
                return this.a;
            }

            @Override // com.yy.base.image.compress.f
            public /* synthetic */ void a(String r1) {
                e.b(this, r1);
            }

            @Override // com.yy.base.image.compress.f
            public InputStream f0() throws IOException {
                return new FileInputStream(this.a);
            }

            @Override // com.yy.base.image.compress.f
            public /* synthetic */ Uri getUri() {
                return e.a(this);
            }
        }

        class c implements f {
            String a;
            final /* synthetic */ Uri b;
            final /* synthetic */ Builder c;

            c(Builder r1, Uri r2) {
                this.c = r1;
                this.b = r2;
            }

            @Override // com.yy.base.image.compress.f
            public String D() {
                if (p1.E(this.a) == false) goto L7;
                return this.b.getPath();
            L7:
                return this.a;
            }

            @Override // com.yy.base.image.compress.f
            public void a(String r1) {
                this.a = r1;
            }

            @Override // com.yy.base.image.compress.f
            public InputStream f0() throws IOException {
                return Builder.a(this.c).getContentResolver().openInputStream(this.b);
            }

            @Override // com.yy.base.image.compress.f
            public Uri getUri() {
                return this.b;
            }
        }

        Builder(Context r2) {
            this.c = com.yy.base.image.compress.b.b();
            this.h = com.yy.base.image.compress.b.c();
            this.i = com.yy.base.image.compress.b.a();
            this.a = r2;
            this.g = new ArrayList();
        }

        static /* bridge */ /* synthetic */ Context a(Builder r0) {
            return r0.a;
        }

        static /* bridge */ /* synthetic */ h b(Builder r0) {
            return r0.e;
        }

        static /* bridge */ /* synthetic */ int c(Builder r0) {
            return r0.i;
        }

        static /* bridge */ /* synthetic */ com.yy.base.image.compress.c d(Builder r0) {
            return r0.f;
        }

        static /* bridge */ /* synthetic */ ForceCompressFormat[] e(Builder r0) {
            return r0.h;
        }

        static /* bridge */ /* synthetic */ int f(Builder r0) {
            return r0.c;
        }

        static /* bridge */ /* synthetic */ i g(Builder r0) {
            return r0.d;
        }

        static /* bridge */ /* synthetic */ List h(Builder r0) {
            return r0.g;
        }

        static /* bridge */ /* synthetic */ String i(Builder r0) {
            return r0.b;
        }

        private Luban j() {
            return new Luban(this, null);
        }

        public Builder k(com.yy.base.image.compress.c r1) {
            this.f = r1;
            return this;
        }

        public Builder l(int r1) {
            this.c = r1;
            return this;
        }

        public void m() {
            Luban.g(j(), this.a);
        }

        public Builder n(Uri r3) {
            this.g.add(new c(this, r3));
            return this;
        }

        public Builder o(File r3) {
            this.g.add(new a(this, r3));
            return this;
        }

        public Builder p(String r3) {
            this.g.add(new b(this, r3));
            return this;
        }

        public <T> Builder q(List<T> r4) {
            Iterator<T> r5 = r4.iterator();
        L4:
            if (r5.hasNext() == false) goto L23;
            T r0 = r5.next();
            if ((r0 instanceof String) == true) goto L7;
            if ((r0 instanceof File) == false) goto L18;
            o((File) r0);
            goto L4
        L18:
            if ((r0 instanceof Uri) == false) goto L22;
            Uri r1 = (Uri) r0;
        L20:
            n(r1);
            goto L4
        L22:
            throw new IllegalArgumentException("Incoming data type exception, it must be String, File, Uri or Bitmap");
        L7:
            String r2 = (String) r0;
            if (b1.c() == true) goto L10;
            p(r2);
            goto L4
        L10:
            if (w1.e0(r2) == false) goto L12;
            r1 = Uri.parse(r2);
            goto L20
        L12:
            r1 = x1.m(com.yy.base.g.b, new File(r2));
            goto L20
        L23:
            return this;
        }

        public Builder r(h r1) {
            this.e = r1;
            return this;
        }

        public Builder s(String r1) {
            this.b = r1;
            return this;
        }
    }

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ f b;
        final /* synthetic */ Luban c;

        a(Luban r1, Context r2, f r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Luban.b(this.c).sendMessage(Luban.b(this.c).obtainMessage(1));     // Catch: Exception -> L8
            File r0 = Luban.f(this.c, this.a, this.b);     // Catch: Exception -> L8
            Luban.b(this.c).sendMessage(Luban.b(this.c).obtainMessage(0, r0));     // Catch: Exception -> L8
            Luban r1 = this.c;     // Catch: Exception -> L8
            Luban.d(r1, Luban.a(r1) + 1);     // Catch: Exception -> L8
            if (Luban.e(this.c) == true) goto L5;
            return;
        L5:
            if (Luban.a(this.c) != Luban.c(this.c).size()) goto L14;
            Luban.b(this.c).sendMessage(Luban.b(this.c).obtainMessage(3));     // Catch: Exception -> L8
            return;
        L14:
            return;
        L8:
            e = move-exception;
            Luban.b(this.c).sendMessage(Luban.b(this.c).obtainMessage(2, e));
        }
    }

    private Luban(Builder r2) {
        this.l = 80;
        this.a = Builder.i(r2);
        this.d = Builder.g(r2);
        this.h = Builder.h(r2);
        this.f = Builder.b(r2);
        this.c = Builder.f(r2);
        this.g = Builder.d(r2);
        this.k = Builder.e(r2);
        this.l = Builder.c(r2);
        this.m = new Handler(Looper.getMainLooper(), this);
    }

    /* synthetic */ Luban(Builder r1, g r2) {
        this(r1);
    }

    static /* bridge */ /* synthetic */ int a(Luban r0) {
        return r0.j;
    }

    static /* bridge */ /* synthetic */ Handler b(Luban r0) {
        return r0.m;
    }

    static /* bridge */ /* synthetic */ CopyOnWriteArrayList c(Luban r0) {
        return r0.i;
    }

    static /* bridge */ /* synthetic */ void d(Luban r0, int r1) {
        r0.j = r1;
    }

    static /* bridge */ /* synthetic */ boolean e(Luban r0) {
        return r0.h();
    }

    static /* bridge */ /* synthetic */ File f(Luban r0, Context r1, f r2) {
        return r0.i(r1, r2);
    }

    static /* bridge */ /* synthetic */ void g(Luban r0, Context r1) {
        r0.p(r1);
    }

    private boolean h() {
        int r1 = 0;
    L4:
        if (r1 >= this.i.size()) goto L9;
        if (TextUtils.isEmpty(this.i.get(r1).f) == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    private File i(Context r7, f r8) throws IOException {
        Checker r0 = Checker.SINGLE;
        File r1 = m(r7, r0.extSuffix(r8));
        if (r1.exists() == true) goto L6;
        r1.createNewFile();
    L6:
        if (b1.c() == true) goto L8;
    L12:
        com.yy.base.image.compress.a r2 = null;
        Iterator<com.yy.base.image.compress.a> r3 = this.i.iterator();
    L14:
        if (r3.hasNext() == false) goto L18;
        com.yy.base.image.compress.a r4 = r3.next();
        if (TextUtils.equals(r8.D(), r4.b) == false) goto L14;
        r2 = r4;
    L18:
        if (r2 != null) goto L20;
        r2 = new com.yy.base.image.compress.a();
        this.i.add(r2);
        r2.b = r8.D();
    L20:
        i r5 = this.d;
        if (r5 == null) goto L23;
        r1 = n(r7, r5.a(r8.D()));
    L23:
        Checker r9 = Checker.SINGLE;
        boolean r6 = r9.needCompress(this.c, r8.D());
        boolean r10 = r9.isForceCompressFormat(r8.D(), this.k);
        if (r6 == false) goto L26;
        int r11 = this.l;
    L27:
        c r12 = this.g;
        if (r12 != null) goto L30;
        if (r6 == true) goto L40;
        if (r10 == true) goto L40;
        return new File(r8.D());
    L40:
        d r13 = new d(r8, r1, this.b, r11);
    L41:
        return r13.a();
    L30:
        if (r12.apply(r8.D()) == false) goto L35;
        if (r6 == true) goto L33;
        if (r10 == false) goto L35;
    L33:
        r2.f = r1.getAbsolutePath();
        r13 = new d(r8, r1, this.b, r11);
    L35:
        r2.f = r8.D();
        return new File(r8.D());
    L26:
        r11 = 100;
        goto L27
    L8:
        if (r8.getUri() == null) goto L12;
        if (w1.e0(r8.getUri().toString()) == false) goto L12;
        File r14 = j(r7, r0.extSuffix(r8));
        w1.u(r8.getUri(), r14.getAbsolutePath());
        r8.a(r14.getAbsolutePath());
        goto L12
    }

    private File j(Context r5, String r6) {
        if (TextUtils.isEmpty(this.a) == false) goto L5;
        this.a = k(r5).getAbsolutePath();
    L5:
        StringBuilder r7 = new StringBuilder();
        r7.append(this.a);
        r7.append("/");
        r7.append(System.currentTimeMillis());
        r7.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(r6) == false) goto L8;
    L11:
        String r8 = "_copy.jpg";
    L12:
        r7.append(r8);
        return new File(r7.toString());
    L8:
        if (o(r6) == true) goto L11;
        r8 = "_copy" + r6;
        goto L12
    }

    private File k(Context r2) {
        return l(r2, "luban_disk_cache");
    }

    private static File l(Context r2, String r3) {
        File r4 = r2.getExternalCacheDir();
        if (r4 == null) goto L13;
        File r1 = new File(r4, r3);
        if (r1.mkdirs() == false) goto L7;
    L11:
        return r1;
    L7:
        if (r1.exists() == true) goto L9;
    L10:
        return null;
    L9:
        if (r1.isDirectory() == true) goto L11;
    L13:
        if (m.u("Luban", 6) == false) goto L15;
        Log.e("Luban", "default disk cache dir is null");
    L15:
        return null;
    }

    private File m(Context r5, String r6) {
        if (TextUtils.isEmpty(this.a) == false) goto L5;
        this.a = k(r5).getAbsolutePath();
    L5:
        StringBuilder r7 = new StringBuilder();
        r7.append(this.a);
        r7.append("/");
        r7.append(System.currentTimeMillis());
        r7.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(r6) == false) goto L8;
    L9:
        r6 = ".jpg";
    L10:
        r7.append(r6);
        return new File(r7.toString());
    L8:
        if (o(r6) == false) goto L10;
        goto L9
    }

    private File n(Context r2, String r3) {
        if (TextUtils.isEmpty(this.a) == false) goto L6;
        this.a = k(r2).getAbsolutePath();
    L6:
        return new File(this.a + "/" + r3);
    }

    private boolean o(String r8) {
        String[] r0 = Builder.ForceCompressFormat.HEIF.extendNames;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (p1.n(r8, "." + r0[r3]) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private void p(Context r5) {
        List<f> r0 = this.h;
        if (r0 != null) goto L5;
    L8:
        this.f.onError(new NullPointerException("image file cannot be null"));
    L9:
        CopyOnWriteArrayList<com.yy.base.image.compress.a> r1 = this.i;
        if (r1 != null) goto L12;
        this.i = new CopyOnWriteArrayList();
    L13:
        Iterator<f> r2 = this.h.iterator();
        this.h.size();
    L15:
        if (r2.hasNext() == false) goto L17;
        f r3 = r2.next();
        com.yy.base.image.compress.a r4 = new com.yy.base.image.compress.a();
        r4.b = r3.D();
        this.i.add(r4);
        this.j = 0;
        u.q(new a(this, r5, r3));
        r2.remove();
        goto L15
    L17:
        return;
    L12:
        r1.clear();
        goto L13
    L5:
        if (r0.size() != 0) goto L9;
        if (this.f == null) goto L9;
        goto L8
    }

    public static Builder q(Context r1) {
        return new Builder(r1);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r5) {
        h r0 = this.f;
        if (r0 != null) goto L5;
        return false;
    L5:
        int r2 = r5.what;
        if (r2 != 0) goto L8;
        r0.a((File) r5.obj);
    L18:
        return false;
    L8:
        if (r2 != 1) goto L10;
        r0.onStart();
        goto L18
    L10:
        if (r2 != 2) goto L12;
        r0.onError((Throwable) r5.obj);
        goto L18
    L12:
        if (r2 != 3) goto L18;
        r0.b(this.i);
        goto L18
    }
}
