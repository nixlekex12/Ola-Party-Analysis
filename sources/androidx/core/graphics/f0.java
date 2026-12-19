package androidx.core.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.Typeface$CustomFallbackBuilder;
import android.graphics.fonts.Font;
import android.graphics.fonts.Font$Builder;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontFamily$Builder;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class f0 extends g0 {
    public f0() {
    }

    private Font h(@NonNull FontFamily r6, int r7) {
        if ((r7 & 1) == 0) goto L5;
        int r1 = 700;
    L6:
        int r3 = 1;
        if ((r7 & 2) == 0) goto L9;
        int r8 = 1;
    L10:
        FontStyle r0 = new FontStyle(r1, r8);
        Font r9 = s.a(r6, 0);
        int r2 = i(r0, c0.a(r9));
    L12:
        if (r3 >= t.a(r6)) goto L17;
        Font r4 = s.a(r6, r3);
        int r5 = i(r0, c0.a(r4));
        if (r5 >= r2) goto L16;
        r9 = r4;
        r2 = r5;
    L16:
        r3 = r3 + 1;
        goto L12
    L17:
        return r9;
    L9:
        r8 = 0;
        goto L10
    L5:
        r1 = 400;
        goto L6
    }

    private static int i(@NonNull FontStyle r2, @NonNull FontStyle r3) {
        int r0 = Math.abs(u.a(r2) - u.a(r3)) / 100;
        if (v.a(r2) != v.a(r3)) goto L5;
        int r4 = 0;
    L7:
        return r0 + r4;
    L5:
        r4 = 2;
        goto L7
    }

    @Override // androidx.core.graphics.g0
    @Nullable
    public Typeface a(Context r8, FontResourcesParserCompat.c r9, Resources r10, int r11) {
        FontResourcesParserCompat.d[] r12 = r9.a();     // Catch: Exception -> L20
        int r0 = r12.length;     // Catch: Exception -> L20
        FontFamily$Builder r3 = null;
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L15;
        FontResourcesParserCompat.d r4 = r12[r2];     // Catch: Exception -> L20
        Font$Builder r5 = r.a(new Font$Builder(r10, r4.b()), r4.e());     // Catch: IOException -> L19 Exception -> L20
        if (r4.f() == false) goto L9;
        int r6 = 1;
    L10:
        Font r7 = z.a(y.a(x.a(w.a(r5, r6), r4.c()), r4.d()));     // Catch: IOException -> L19 Exception -> L20
        if (r3 != null) goto L13;
        r3 = new FontFamily$Builder(r7);     // Catch: IOException -> L19 Exception -> L20
        goto L14
    L13:
        a0.a(r3, r7);     // Catch: IOException -> L19 Exception -> L20
        goto L14
    L9:
        r6 = 0;
    L14:
        r2 = r2 + 1;
        goto L4
    L15:
        if (r3 != null) goto L17;
        return null;
    L17:
        FontFamily r13 = b0.a(r3);     // Catch: Exception -> L20
        return e0.a(d0.a(new Typeface$CustomFallbackBuilder(r13), c0.a(h(r13, r11))));
    L28:
        return null;
    }

    @Override // androidx.core.graphics.g0
    @Nullable
    public Typeface b(Context r10, @Nullable CancellationSignal r11, @NonNull FontsContractCompat.b[] r12, int r13) {
        ContentResolver r14 = r10.getContentResolver();
        int r1 = r12.length;     // Catch: Exception -> L31
        FontFamily$Builder r4 = null;
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L27;
        FontsContractCompat.b r5 = r12[r3];     // Catch: Exception -> L31
        ParcelFileDescriptor r6 = r14.openFileDescriptor(r5.d(), "r", r11);     // Catch: IOException -> L32 Exception -> L31
        if (r6 != null) goto L33;
        if (r6 == null) goto L26;
    L9:
        r6.close();     // Catch: IOException -> L32 Exception -> L31
        goto L26
    L33:
        Font$Builder r7 = r.a(new Font$Builder(r6), r5.e());     // Catch: Throwable -> L20
        if (r5.f() == false) goto L14;
        int r8 = 1;
    L15:
        Font r9 = z.a(x.a(w.a(r7, r8), r5.c()));     // Catch: Throwable -> L20
        if (r4 != null) goto L18;
        r4 = new FontFamily$Builder(r9);     // Catch: Throwable -> L20
        goto L9
    L18:
        a0.a(r4, r9);     // Catch: Throwable -> L20
        goto L9
    L14:
        r8 = 0;
    L20:
        th = move-exception;
        r6.close();     // Catch: Throwable -> L23
    L25:
        throw th;     // Catch: IOException -> L32 Exception -> L31
    L23:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L32 Exception -> L31
    L26:
        r3 = r3 + 1;
        goto L4
    L27:
        if (r4 != null) goto L29;
        return null;
    L29:
        FontFamily r15 = b0.a(r4);     // Catch: Exception -> L31
        return e0.a(d0.a(new Typeface$CustomFallbackBuilder(r15), c0.a(h(r15, r13))));
    L31:
        return null;
    }

    @Override // androidx.core.graphics.g0
    @Nullable
    public Typeface d(Context r1, Resources r2, int r3, String r4, int r5) {
        Font r6 = z.a(new Font$Builder(r2, r3));     // Catch: Exception -> L4
        return e0.a(d0.a(new Typeface$CustomFallbackBuilder(b0.a(new FontFamily$Builder(r6))), c0.a(r6)));
    L4:
        return null;
    }

    @Override // androidx.core.graphics.g0
    protected FontsContractCompat.b g(FontsContractCompat.b[] r1, int r2) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
