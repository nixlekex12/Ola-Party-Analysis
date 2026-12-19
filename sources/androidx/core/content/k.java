package androidx.core.content;

import android.content.LocusId;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    private final String a;
    private final LocusId b;

    @RequiresApi
    private static class a {
        @NonNull
        static LocusId a(@NonNull String r1) {
            return new LocusId(r1);
        }
    }

    public k(@NonNull String r3) {
        this.a = (String) androidx.core.util.h.j(r3, "id cannot be empty");
        if (Build.VERSION.SDK_INT < 29) goto L5;
        LocusId r4 = a.a(r3);
    L6:
        this.b = r4;
        return;
    L5:
        r4 = null;
        goto L6
    }

    @NonNull
    private String b() {
        return this.a.length() + "_chars";
    }

    @NonNull
    public String a() {
        return this.a;
    }

    @NonNull
    @RequiresApi
    public LocusId c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if (k.class == r5.getClass()) goto L11;
        return false;
    L11:
        String r2 = this.a;
        String r6 = ((k) r5).a;
        if (r2 != null) goto L18;
        if (r6 == null) goto L19;
        return false;
    L19:
        return true;
    L18:
        return r2.equals(r6);
    }

    public int hashCode() {
        String r0 = this.a;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return 31 + r1;
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    @NonNull
    public String toString() {
        return "LocusIdCompat[" + b() + "]";
    }
}
