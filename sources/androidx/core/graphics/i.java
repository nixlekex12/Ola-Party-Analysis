package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;

/* JADX INFO: loaded from: classes.dex */
public class i {
    private static final g0 a = null;
    private static final androidx.collection.f<String, Typeface> b = null;

    @RestrictTo
    public static class a extends FontsContractCompat.FontRequestCallback {

        @Nullable
        private androidx.core.content.res.g.e a;

        public a(@Nullable androidx.core.content.res.g.e r1) {
            this.a = r1;
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        public void a(int r2) {
            androidx.core.content.res.g.e r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFontRetrievalFailed(r2);
            return;
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        public void b(@NonNull Typeface r2) {
            androidx.core.content.res.g.e r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFontRetrieved(r2);
            return;
        }
    }

    static {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 29) goto L7;
        g0 r1 = new f0();
    L5:
        a = r1;
        b = new androidx.collection.f(16);
        return;
    L7:
        if (r0 < 28) goto L10;
        r1 = new q();
        goto L5
    L10:
        if (r0 < 26) goto L13;
        r1 = new p();
        goto L5
    L13:
        if (r0 >= 24) goto L15;
    L17:
        r1 = new j();
        goto L5
    L15:
        if (k.j() == false) goto L17;
        r1 = new k();
        goto L5
    }

    @NonNull
    public static Typeface a(@NonNull Context r0, @Nullable Typeface r1, int r2) {
        if (r0 == null) goto L6;
        return Typeface.create(r1, r2);
    L6:
        throw new IllegalArgumentException("Context cannot be null");
    }

    @Nullable
    @RestrictTo
    public static Typeface b(@NonNull Context r1, @Nullable CancellationSignal r2, @NonNull FontsContractCompat.b[] r3, int r4) {
        return a.b(r1, r2, r3, r4);
    }

    @Nullable
    @RestrictTo
    public static Typeface c(@NonNull Context r13, @NonNull FontResourcesParserCompat.b r14, @NonNull Resources r15, int r16, @Nullable String r17, int r18, int r19, @Nullable androidx.core.content.res.g.e r20, @Nullable Handler r21, boolean r22) {
        if ((r14 instanceof FontResourcesParserCompat.e) == false) goto L21;
        FontResourcesParserCompat.e r0 = (FontResourcesParserCompat.e) r14;
        Typeface r3 = g(r0.c());
        if (r3 == null) goto L10;
        if (r20 == null) goto L8;
        r20.callbackSuccessAsync(r3, r21);
    L8:
        return r3;
    L10:
        if (r22 == true) goto L12;
        if (r20 != null) goto L16;
    L15:
        boolean r9 = true;
    L17:
        if (r22 == false) goto L19;
        int r10 = r0.d();
    L20:
        Handler r11 = androidx.core.content.res.g.e.getHandler(r21);
        a r12 = new a(r20);
        Typeface r1 = FontsContractCompat.c(r13, r0.b(), r19, r9, r10, r11, r12);
    L26:
        if (r1 == null) goto L28;
        b.put(e(r15, r16, r17, r18, r19), r1);
    L28:
        return r1;
    L19:
        r10 = -1;
    L16:
        r9 = false;
        goto L17
    L12:
        if (r0.a() != 0) goto L16;
    L21:
        r1 = a.a(r13, (FontResourcesParserCompat.c) r14, r15, r19);
        if (r20 == null) goto L26;
        if (r1 == null) goto L25;
        r20.callbackSuccessAsync(r1, r21);
        goto L26
    L25:
        r20.callbackFailAsync(-3, r21);
        goto L26
    }

    @Nullable
    @RestrictTo
    public static Typeface d(@NonNull Context r6, @NonNull Resources r7, int r8, String r9, int r10, int r11) {
        Typeface r12 = a.d(r6, r7, r8, r9, r11);
        if (r12 == null) goto L5;
        String r13 = e(r7, r8, r9, r10, r11);
        b.put(r13, r12);
    L5:
        return r12;
    }

    private static String e(Resources r1, int r2, String r3, int r4, int r5) {
        return r1.getResourcePackageName(r2) + '-' + r3 + '-' + r4 + '-' + r2 + '-' + r5;
    }

    @Nullable
    @RestrictTo
    public static Typeface f(@NonNull Resources r1, int r2, @Nullable String r3, int r4, int r5) {
        return b.get(e(r1, r2, r3, r4, r5));
    }

    private static Typeface g(@Nullable String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.isEmpty() == true) goto L16;
        Typeface r4 = Typeface.create(r3, 0);
        Typeface r1 = Typeface.create(Typeface.DEFAULT, 0);
        if (r4 != null) goto L10;
        return null;
    L10:
        if (r4.equals(r1) == false) goto L12;
        return null;
    L12:
        return r4;
    L16:
        return null;
    }
}
