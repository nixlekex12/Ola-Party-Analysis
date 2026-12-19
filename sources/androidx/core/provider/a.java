package androidx.core.provider;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
class a {

    @NonNull
    private final FontsContractCompat.FontRequestCallback a;

    @NonNull
    private final Handler b;

    /* JADX INFO: renamed from: androidx.core.provider.a$a, reason: collision with other inner class name */
    class RunnableC0043a implements Runnable {
        final /* synthetic */ FontsContractCompat.FontRequestCallback a;
        final /* synthetic */ Typeface b;
        final /* synthetic */ a c;

        RunnableC0043a(a r1, FontsContractCompat.FontRequestCallback r2, Typeface r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ FontsContractCompat.FontRequestCallback a;
        final /* synthetic */ int b;
        final /* synthetic */ a c;

        b(a r1, FontsContractCompat.FontRequestCallback r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b);
        }
    }

    a(@NonNull FontsContractCompat.FontRequestCallback r1, @NonNull Handler r2) {
        this.a = r1;
        this.b = r2;
    }

    private void a(int r4) {
        FontsContractCompat.FontRequestCallback r0 = this.a;
        this.b.post(new b(this, r0, r4));
    }

    private void c(@NonNull Typeface r4) {
        FontsContractCompat.FontRequestCallback r0 = this.a;
        this.b.post(new RunnableC0043a(this, r0, r4));
    }

    void b(@NonNull f.e r2) {
        if (r2.a() == false) goto L5;
        c(r2.a);
        return;
    L5:
        a(r2.b);
    }
}
