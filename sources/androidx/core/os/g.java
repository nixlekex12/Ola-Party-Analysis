package androidx.core.os;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class g implements h {
    private static final Locale[] c = null;
    private static final Locale d = null;
    private static final Locale e = null;
    private static final Locale f = null;
    private final Locale[] a;

    @NonNull
    private final String b;

    static {
        c = new Locale[0];
        d = new Locale("en", "XA");
        e = new Locale("ar", "XB");
        f = f.b("en-Latn");
    }

    g(@NonNull Locale... r8) {
        if (r8.length != 0) goto L6;
        this.a = c;
        String r9 = "";
    L5:
        this.b = r9;
        return;
    L6:
        ArrayList r0 = new ArrayList();
        HashSet r1 = new HashSet();
        StringBuilder r2 = new StringBuilder();
        int r4 = 0;
    L8:
        if (r4 >= r8.length) goto L20;
        Locale r5 = r8[r4];
        if (r5 == null) goto L19;
        if (r1.contains(r5) == true) goto L17;
        Locale r6 = (Locale) r5.clone();
        r0.add(r6);
        b(r2, r6);
        if (r4 >= (r8.length - 1)) goto L16;
        r2.append(',');
    L16:
        r1.add(r6);
    L17:
        r4 = r4 + 1;
        goto L8
    L19:
        throw new NullPointerException("list[" + r4 + "] is null");
    L20:
        this.a = (Locale[]) r0.toArray(new Locale[0]);
        r9 = r2.toString();
        goto L5
    }

    @VisibleForTesting
    static void b(StringBuilder r1, Locale r2) {
        r1.append(r2.getLanguage());
        String r0 = r2.getCountry();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L9;
        r1.append('-');
        r1.append(r2.getCountry());
        return;
    }

    @Override // androidx.core.os.h
    @Nullable
    public Object a() {
        return null;
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof g) == true) goto L8;
        return false;
    L8:
        Locale[] r7 = ((g) r6).a;
        if (this.a.length == r7.length) goto L11;
        return false;
    L11:
        int r1 = 0;
    L12:
        Locale[] r3 = this.a;
        if (r1 >= r3.length) goto L18;
        if (r3[r1].equals(r7[r1]) == false) goto L16;
        r1 = r1 + 1;
        goto L12
    L16:
        return false;
    L18:
        return true;
    }

    @Override // androidx.core.os.h
    public Locale get(int r3) {
        if (r3 < 0) goto L6;
        Locale[] r0 = this.a;
        if (r3 >= r0.length) goto L6;
        return r0[r3];
    L6:
        return null;
    }

    public int hashCode() {
        Locale[] r0 = this.a;
        int r1 = r0.length;
        int r2 = 1;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        r2 = (r2 * 31) + r0[r3].hashCode();
        r3 = r3 + 1;
        goto L3
    L5:
        return r2;
    }

    @NonNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("[");
        int r1 = 0;
    L3:
        Locale[] r2 = this.a;
        if (r1 >= r2.length) goto L9;
        r0.append(r2[r1]);
        if (r1 >= (this.a.length - 1)) goto L8;
        r0.append(',');
    L8:
        r1 = r1 + 1;
        goto L3
    L9:
        r0.append("]");
        return r0.toString();
    }
}
