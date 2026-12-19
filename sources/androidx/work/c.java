package androidx.work;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class c {
    private final Set<a> a;

    public static final class a {

        @NonNull
        private final Uri a;
        private final boolean b;

        a(@NonNull Uri r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @NonNull
        public Uri a() {
            return this.a;
        }

        public boolean b() {
            return this.b;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L17:
            return false;
        L8:
            if (a.class != r5.getClass()) goto L17;
            a r6 = (a) r5;
            if (this.b == r6.b) goto L13;
        L15:
            return false;
        L13:
            if (this.a.equals(r6.a) == false) goto L15;
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + (this.b ? 1 : 0);
        }
    }

    public c() {
        this.a = new HashSet();
    }

    public void a(@NonNull Uri r2, boolean r3) {
        a r0 = new a(r2, r3);
        this.a.add(r0);
    }

    @NonNull
    public Set<a> b() {
        return this.a;
    }

    public int c() {
        return this.a.size();
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (c.class == r3.getClass()) goto L10;
        return false;
    L10:
        return this.a.equals(((c) r3).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
