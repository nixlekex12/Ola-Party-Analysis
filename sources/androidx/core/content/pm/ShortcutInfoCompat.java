package androidx.core.content.pm;

import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.v0;
import androidx.core.app.x0;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ShortcutInfoCompat {
    Context a;
    String b;
    Intent[] c;
    ComponentName d;
    CharSequence e;
    CharSequence f;
    CharSequence g;
    IconCompat h;
    boolean i;
    x0[] j;
    Set<String> k;

    @Nullable
    androidx.core.content.k l;
    boolean m;
    int n;
    PersistableBundle o;
    boolean p;
    int q;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Surface {
    }

    public static class a {
        private final ShortcutInfoCompat a;
        private boolean b;
        private Set<String> c;
        private Map<String, Map<String, List<String>>> d;
        private Uri e;

        public a(@NonNull Context r2, @NonNull String r3) {
            ShortcutInfoCompat r0 = new ShortcutInfoCompat();
            this.a = r0;
            r0.a = r2;
            r0.b = r3;
        }

        @NonNull
        public ShortcutInfoCompat a() {
            if (TextUtils.isEmpty(this.a.e) == true) goto L47;
            ShortcutInfoCompat r0 = this.a;
            Intent[] r1 = r0.c;
            if (r1 == null) goto L45;
            if (r1.length == 0) goto L45;
            if (this.b == false) goto L15;
            if (r0.l != null) goto L13;
            r0.l = new androidx.core.content.k(r0.b);
        L13:
            this.a.m = true;
        L15:
            if (this.c == null) goto L21;
            ShortcutInfoCompat r2 = this.a;
            if (r2.k != null) goto L19;
            r2.k = new HashSet();
        L19:
            this.a.k.addAll(this.c);
        L21:
            if (this.d == null) goto L37;
            ShortcutInfoCompat r3 = this.a;
            if (r3.o != null) goto L25;
            r3.o = new PersistableBundle();
        L25:
            Iterator<String> r4 = this.d.keySet().iterator();
        L27:
            if (r4.hasNext() == false) goto L37;
            String r5 = r4.next();
            Map<String, List<String>> r6 = this.d.get(r5);
            this.a.o.putStringArray(r5, (String[]) r6.keySet().toArray(new String[0]));
            Iterator<String> r7 = r6.keySet().iterator();
        L30:
            if (r7.hasNext() == false) goto L27;
            String r8 = r7.next();
            List<String> r9 = r6.get(r8);
            PersistableBundle r10 = this.a.o;
            String r11 = r5 + "/" + r8;
            if (r9 != null) goto L34;
            String[] r12 = new String[0];
        L35:
            r10.putStringArray(r11, r12);
            goto L30
        L34:
            r12 = (String[]) r9.toArray(new String[0]);
        L37:
            if (this.e == null) goto L43;
            ShortcutInfoCompat r13 = this.a;
            if (r13.o != null) goto L41;
            r13.o = new PersistableBundle();
        L41:
            this.a.o.putString("extraSliceUri", androidx.core.net.a.a(this.e));
        L43:
            return this.a;
        L45:
            throw new IllegalArgumentException("Shortcut must have an intent");
        L47:
            throw new IllegalArgumentException("Shortcut must have a non-empty label");
        }

        @NonNull
        public a b(IconCompat r2) {
            this.a.h = r2;
            return this;
        }

        @NonNull
        public a c(@NonNull Intent r3) {
            return d(new Intent[]{r3});
        }

        @NonNull
        public a d(@NonNull Intent[] r2) {
            this.a.c = r2;
            return this;
        }

        @NonNull
        public a e(@NonNull CharSequence r2) {
            this.a.e = r2;
            return this;
        }
    }

    ShortcutInfoCompat() {
        this.p = true;
    }

    @RequiresApi
    @RestrictTo
    private PersistableBundle b() {
        if (this.o != null) goto L5;
        this.o = new PersistableBundle();
    L5:
        x0[] r0 = this.j;
        if (r0 != null) goto L8;
    L13:
        androidx.core.content.k r1 = this.l;
        if (r1 == null) goto L16;
        this.o.putString("extraLocusId", r1.a());
    L16:
        v0.a(this.o, "extraLongLived", this.m);
        return this.o;
    L8:
        if (r0.length <= 0) goto L13;
        this.o.putInt("extraPersonCount", r0.length);
        int r2 = 0;
    L11:
        if (r2 >= this.j.length) goto L13;
        PersistableBundle r3 = this.o;
        StringBuilder r4 = new StringBuilder();
        r4.append("extraPerson_");
        int r5 = r2 + 1;
        r4.append(r5);
        r3.putPersistableBundle(r4.toString(), this.j[r2].i());
        r2 = r5;
        goto L11
    }

    Intent a(Intent r4) {
        Intent[] r0 = this.c;
        r4.putExtra("android.intent.extra.shortcut.INTENT", r0[r0.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.e.toString());
        if (this.h == null) goto L14;
        Drawable r1 = null;
        if (this.i == false) goto L13;
        PackageManager r2 = this.a.getPackageManager();
        ComponentName r3 = this.d;
        if (r3 != null) goto L15;
    L11:
        if (r1 != null) goto L13;
        r1 = this.a.getApplicationInfo().loadIcon(r2);
        goto L13
    L15:
        r1 = r2.getActivityIcon(r3);     // Catch: PackageManager.NameNotFoundException -> L10
    L13:
        this.h.a(r4, r1, this.a);
    L14:
        return r4;
    }

    public boolean c(int r2) {
        if ((r2 & this.q) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @RequiresApi
    public ShortcutInfo d() {
        ShortcutInfo.Builder r0 = o.a(g.a(new ShortcutInfo.Builder(this.a, this.b), this.e), this.c);
        IconCompat r1 = this.h;
        if (r1 == null) goto L6;
        p.a(r0, r1.x(this.a));
    L6:
        if (TextUtils.isEmpty(this.f) == true) goto L9;
        q.a(r0, this.f);
    L9:
        if (TextUtils.isEmpty(this.g) == true) goto L11;
        r.a(r0, this.g);
    L11:
        ComponentName r2 = this.d;
        if (r2 == null) goto L14;
        s.a(r0, r2);
    L14:
        Set<String> r3 = this.k;
        if (r3 == null) goto L17;
        h.a(r0, r3);
    L17:
        i.a(r0, this.n);
        PersistableBundle r4 = this.o;
        if (r4 == null) goto L21;
        m.a(r0, r4);
    L21:
        if (Build.VERSION.SDK_INT < 29) goto L34;
        x0[] r5 = this.j;
        if (r5 != null) goto L25;
    L30:
        androidx.core.content.k r6 = this.l;
        if (r6 == null) goto L33;
        k.a(r0, r6.c());
    L33:
        l.a(r0, this.m);
    L36:
        return n.a(r0);
    L25:
        if (r5.length <= 0) goto L30;
        int r7 = r5.length;
        Person[] r8 = new Person[r7];
        int r9 = 0;
    L27:
        if (r9 >= r7) goto L29;
        r8[r9] = this.j[r9].h();
        r9 = r9 + 1;
        goto L27
    L29:
        j.a(r0, r8);
        goto L30
    L34:
        m.a(r0, b());
        goto L36
    }
}
