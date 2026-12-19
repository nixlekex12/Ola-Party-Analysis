package androidx.core.os;

import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    private static final f b = null;
    private final h a;

    @RequiresApi
    static class a {
        @DoNotInline
        static LocaleList a(Locale... r1) {
            return new LocaleList(r1);
        }

        @DoNotInline
        static LocaleList b() {
            return androidx.browser.customtabs.e.a();
        }

        @DoNotInline
        static LocaleList c() {
            return e.a();
        }
    }

    static {
        b = a(new Locale[0]);
    }

    private f(h r1) {
        this.a = r1;
    }

    @NonNull
    public static f a(@NonNull Locale... r2) {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return d(a.a(r2));
    L7:
        return new f(new g(r2));
    }

    static Locale b(String r6) {
        if (r6.contains("-") == false) goto L17;
        String[] r0 = r6.split("-", -1);
        if (r0.length <= 2) goto L9;
        return new Locale(r0[0], r0[1], r0[2]);
    L9:
        if (r0.length <= 1) goto L13;
        return new Locale(r0[0], r0[1]);
    L13:
        if (r0.length != 1) goto L31;
        return new Locale(r0[0]);
    L31:
        throw new IllegalArgumentException("Can not parse language tag: [" + r6 + "]");
    L17:
        if (r6.contains("_") == false) goto L33;
        String[] r1 = r6.split("_", -1);
        if (r1.length <= 2) goto L23;
        return new Locale(r1[0], r1[1], r1[2]);
    L23:
        if (r1.length <= 1) goto L27;
        return new Locale(r1[0], r1[1]);
    L27:
        if (r1.length != 1) goto L31;
        return new Locale(r1[0]);
    L33:
        return new Locale(r6);
    }

    @NonNull
    @RequiresApi
    public static f d(@NonNull LocaleList r2) {
        return new f(new k(r2));
    }

    @Nullable
    public Locale c(int r2) {
        return this.a.get(r2);
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof f) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.a.equals(((f) r2).a) == false) goto L7;
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NonNull
    public String toString() {
        return this.a.toString();
    }
}
