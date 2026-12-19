package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class c extends a {
    private Context b;
    private Uri c;

    c(@Nullable a r1, Context r2, Uri r3) {
        super(r1);
        this.b = r2;
        this.c = r3;
    }

    @Override // androidx.documentfile.provider.a
    public a a(String r1) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.documentfile.provider.a
    public a b(String r1, String r2) {
        throw new UnsupportedOperationException();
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
        throw new UnsupportedOperationException();
    }
}
