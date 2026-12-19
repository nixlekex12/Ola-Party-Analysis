package androidx.core.provider;

import android.util.Base64;
import androidx.annotation.ArrayRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.h;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    private final String a;
    private final String b;
    private final String c;
    private final List<List<byte[]>> d;
    private final int e;
    private final String f;

    public e(@NonNull String r2, @NonNull String r3, @NonNull String r4, @NonNull List<List<byte[]>> r5) {
        this.a = (String) h.g(r2);
        this.b = (String) h.g(r3);
        this.c = (String) h.g(r4);
        this.d = (List) h.g(r5);
        this.e = 0;
        this.f = a(r2, r3, r4);
    }

    private String a(@NonNull String r2, @NonNull String r3, @NonNull String r4) {
        return r2 + "-" + r3 + "-" + r4;
    }

    @Nullable
    public List<List<byte[]>> b() {
        return this.d;
    }

    @ArrayRes
    public int c() {
        return this.e;
    }

    @NonNull
    @RestrictTo
    String d() {
        return this.f;
    }

    @NonNull
    public String e() {
        return this.a;
    }

    @NonNull
    public String f() {
        return this.b;
    }

    @NonNull
    public String g() {
        return this.c;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("FontRequest {mProviderAuthority: " + this.a + ", mProviderPackage: " + this.b + ", mQuery: " + this.c + ", mCertificates:");
        int r2 = 0;
    L4:
        if (r2 >= this.d.size()) goto L10;
        r0.append(" [");
        List<byte[]> r3 = this.d.get(r2);
        int r4 = 0;
    L7:
        if (r4 >= r3.size()) goto L9;
        r0.append(" \"");
        r0.append(Base64.encodeToString(r3.get(r4), 0));
        r0.append("\"");
        r4 = r4 + 1;
        goto L7
    L9:
        r0.append(" ]");
        r2 = r2 + 1;
        goto L4
    L10:
        r0.append("}");
        r0.append("mCertificatesArray: " + this.e);
        return r0.toString();
    }
}
