package androidx.core.app;

import android.app.Person;
import android.app.Person$Builder;
import android.graphics.drawable.Icon;
import android.os.PersistableBundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public class x0 {

    @Nullable
    CharSequence a;

    @Nullable
    IconCompat b;

    @Nullable
    String c;

    @Nullable
    String d;
    boolean e;
    boolean f;

    @RequiresApi
    static class a {
        @DoNotInline
        static x0 a(PersistableBundle r2) {
            return new c().f(r2.getString("name")).g(r2.getString("uri")).e(r2.getString("key")).b(w0.a(r2, "isBot")).d(w0.a(r2, "isImportant")).a();
        }

        @DoNotInline
        static PersistableBundle b(x0 r3) {
            PersistableBundle r0 = new PersistableBundle();
            CharSequence r1 = r3.a;
            if (r1 == null) goto L5;
            String r2 = r1.toString();
        L6:
            r0.putString("name", r2);
            r0.putString("uri", r3.c);
            r0.putString("key", r3.d);
            v0.a(r0, "isBot", r3.e);
            v0.a(r0, "isImportant", r3.f);
            return r0;
        L5:
            r2 = null;
            goto L6
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static x0 a(Person r2) {
            c r0 = new c().f(i1.a(r2));
            if (j1.a(r2) == null) goto L5;
            IconCompat r1 = IconCompat.c(j1.a(r2));
        L7:
            return r0.c(r1).g(k1.a(r2)).e(z0.a(r2)).b(a1.a(r2)).d(b1.a(r2)).a();
        L5:
            r1 = null;
            goto L7
        }

        @DoNotInline
        static Person b(x0 r2) {
            Person$Builder r0 = y0.a(new Person$Builder(), r2.c());
            if (r2.a() == null) goto L5;
            Icon r1 = r2.a().w();
        L7:
            return h1.a(g1.a(f1.a(e1.a(d1.a(c1.a(r0, r1), r2.d()), r2.b()), r2.e()), r2.f()));
        L5:
            r1 = null;
            goto L7
        }
    }

    public static class c {

        @Nullable
        CharSequence a;

        @Nullable
        IconCompat b;

        @Nullable
        String c;

        @Nullable
        String d;
        boolean e;
        boolean f;

        public c() {
        }

        @NonNull
        public x0 a() {
            return new x0(this);
        }

        @NonNull
        public c b(boolean r1) {
            this.e = r1;
            return this;
        }

        @NonNull
        public c c(@Nullable IconCompat r1) {
            this.b = r1;
            return this;
        }

        @NonNull
        public c d(boolean r1) {
            this.f = r1;
            return this;
        }

        @NonNull
        public c e(@Nullable String r1) {
            this.d = r1;
            return this;
        }

        @NonNull
        public c f(@Nullable CharSequence r1) {
            this.a = r1;
            return this;
        }

        @NonNull
        public c g(@Nullable String r1) {
            this.c = r1;
            return this;
        }
    }

    x0(c r2) {
        this.a = r2.a;
        this.b = r2.b;
        this.c = r2.c;
        this.d = r2.d;
        this.e = r2.e;
        this.f = r2.f;
    }

    @Nullable
    public IconCompat a() {
        return this.b;
    }

    @Nullable
    public String b() {
        return this.d;
    }

    @Nullable
    public CharSequence c() {
        return this.a;
    }

    @Nullable
    public String d() {
        return this.c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    @NonNull
    @RestrictTo
    public String g() {
        String r0 = this.c;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (this.a != null) goto L8;
        return "";
    L8:
        return "name:" + this.a;
    }

    @NonNull
    @RequiresApi
    @RestrictTo
    public Person h() {
        return b.b(this);
    }

    @NonNull
    @RequiresApi
    @RestrictTo
    public PersistableBundle i() {
        return a.b(this);
    }
}
