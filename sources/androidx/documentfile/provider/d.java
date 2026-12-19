package androidx.documentfile.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class d extends a {
    private Context b;
    private Uri c;

    d(@Nullable a r1, Context r2, Uri r3) {
        super(r1);
        this.b = r2;
        this.c = r3;
    }

    private static void l(@Nullable AutoCloseable r0) {
        if (r0 != null) goto L9;
        return;
    L9:
        r0.close();     // Catch: RuntimeException -> L5 Exception -> L8
        goto L12
    L11:
        return;
    L5:
        e = move-exception;
        throw e;
    }

    @Nullable
    private static Uri m(Context r0, Uri r1, String r2, String r3) {
        return DocumentsContract.createDocument(r0.getContentResolver(), r1, r2, r3);
    L4:
        return null;
    }

    @Override // androidx.documentfile.provider.a
    @Nullable
    public a a(String r4) {
        Uri r5 = m(this.b, this.c, "vnd.android.document/directory", r4);
        if (r5 != null) goto L7;
        return null;
    L7:
        return new d(this, this.b, r5);
    }

    @Override // androidx.documentfile.provider.a
    @Nullable
    public a b(String r3, String r4) {
        Uri r5 = m(this.b, this.c, r3, r4);
        if (r5 != null) goto L7;
        return null;
    L7:
        return new d(this, this.b, r5);
    }

    @Override // androidx.documentfile.provider.a
    public boolean c() {
        return b.b(this.b, this.c);
    }

    @Override // androidx.documentfile.provider.a
    @Nullable
    public String g() {
        return b.c(this.b, this.c);
    }

    @Override // androidx.documentfile.provider.a
    public Uri h() {
        return this.c;
    }

    @Override // androidx.documentfile.provider.a
    public boolean i() {
        return b.e(this.b, this.c);
    }

    @Override // androidx.documentfile.provider.a
    public boolean j() {
        return b.f(this.b, this.c);
    }

    @Override // androidx.documentfile.provider.a
    public a[] k() {
        ContentResolver r1 = this.b.getContentResolver();
        Uri r0 = this.c;
        Uri r2 = DocumentsContract.buildChildDocumentsUriUsingTree(r0, DocumentsContract.getDocumentId(r0));
        ArrayList r3 = new ArrayList();
        int r7 = 0;
        Cursor r8 = null;
        r8 = r1.query(r2, new String[]{"document_id"}, null, null, null);     // Catch: Throwable -> L9 Exception -> L11
    L5:
        if (r8.moveToNext() == false) goto L8;
        r3.add(DocumentsContract.buildDocumentUriUsingTree(this.c, r8.getString(0)));     // Catch: Throwable -> L9 Exception -> L11
    L8:
        l(r8);
        Uri[] r4 = (Uri[]) r3.toArray(new Uri[r3.size()]);
        a[] r5 = new a[r4.length];
    L16:
        if (r7 >= r4.length) goto L18;
        r5[r7] = new d(this, this.b, r4[r7]);
        r7 = r7 + 1;
        goto L16
    L18:
        return r5;
    L11:
        e = move-exception;
        Log.w("DocumentFile", "Failed query: " + e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        l(r8);
        throw th;
    }
}
