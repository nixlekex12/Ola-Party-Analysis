package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    @Nullable
    private final a a;

    a(@Nullable a r1) {
        this.a = r1;
    }

    @Nullable
    public static a e(@NonNull Context r2, @NonNull Uri r3) {
        return new c(null, r2, r3);
    }

    @Nullable
    public static a f(@NonNull Context r3, @NonNull Uri r4) {
        return new d(null, r3, DocumentsContract.buildDocumentUriUsingTree(r4, DocumentsContract.getTreeDocumentId(r4)));
    }

    @Nullable
    public abstract a a(@NonNull String r1);

    @Nullable
    public abstract a b(@NonNull String r1, @NonNull String r2);

    public abstract boolean c();

    @Nullable
    public a d(@NonNull String r6) {
        a[] r0 = k();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        a r3 = r0[r2];
        if (r6.equals(r3.g()) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L8:
        return null;
    }

    @Nullable
    public abstract String g();

    @NonNull
    public abstract Uri h();

    public abstract boolean i();

    public abstract boolean j();

    @NonNull
    public abstract a[] k();
}
