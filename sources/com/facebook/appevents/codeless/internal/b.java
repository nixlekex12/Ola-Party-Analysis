package com.facebook.appevents.codeless.internal;

import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final boolean a(TextView r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L33;
        return false;
    L33:
        String r9 = new Regex("\\s").replace(d.k(r8), "");     // Catch: Throwable -> L30
        int r0 = r9.length();     // Catch: Throwable -> L30
        if (r0 >= 12) goto L8;
        return false;
    L8:
        if (r0 > 19) goto L38;
        int r1 = r0 - 1;     // Catch: Throwable -> L30
        if (r1 < 0) goto L25;
        boolean r3 = false;
        int r4 = 0;
    L13:
        int r5 = r1 - 1;     // Catch: Throwable -> L30
        char r2 = r9.charAt(r1);     // Catch: Throwable -> L30
        if (Character.isDigit(r2) == false) goto L15;
        int r6 = CharsKt.e(r2);     // Catch: Throwable -> L30
        if (r3 == false) goto L21;
        r6 = r6 * 2;     // Catch: Throwable -> L30
        if (r6 <= 9) goto L21;
        r6 = (r6 % 10) + 1;     // Catch: Throwable -> L30
    L21:
        r4 = r4 + r6;     // Catch: Throwable -> L30
        r3 = !r3;     // Catch: Throwable -> L30
        if (r5 < 0) goto L26;
        r1 = r5;
    L26:
        if ((r4 % 10) != 0) goto L39;
        return true;
    L39:
        return false;
    L15:
        return false;
    L25:
        r4 = 0;
        goto L26
    L38:
        return false;
    L30:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    private final boolean b(TextView r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L21;
        return false;
    L21:
        boolean r3 = true;
        if (r5.getInputType() != 32) goto L8;
        return true;
    L8:
        String r6 = d.k(r5);     // Catch: Throwable -> L18
        if (r6 != null) goto L11;
        return false;
    L11:
        if (r6.length() == 0) goto L14;
        r3 = false;
    L14:
        if (r3 == true) goto L24;
        return Patterns.EMAIL_ADDRESS.matcher(r6).matches();
    L24:
        return false;
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    private final boolean c(TextView r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L14;
        return false;
    L14:
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    L6:
        if (r4.getInputType() != 128) goto L9;
        return true;
    L9:
        return r4.getTransformationMethod() instanceof PasswordTransformationMethod;
    }

    private final boolean d(TextView r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return false;
    L13:
        if (r3.getInputType() != 96) goto L15;
        return true;
    L15:
        return false;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    private final boolean e(TextView r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return false;
    L13:
        if (r3.getInputType() != 3) goto L15;
        return true;
    L15:
        return false;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    private final boolean f(TextView r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return false;
    L13:
        if (r3.getInputType() != 112) goto L15;
        return true;
    L15:
        return false;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    @JvmStatic
    public static final boolean g(@Nullable View r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L24;
        return false;
    L24:
    L21:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
        return false;
    L6:
        if ((r4 instanceof TextView) == false) goto L26;
        b r1 = a;     // Catch: Throwable -> L21
        if (r1.c((TextView) r4) == false) goto L10;
    L19:
        return true;
    L10:
        if (r1.a((TextView) r4) == true) goto L19;
        if (r1.d((TextView) r4) == true) goto L19;
        if (r1.f((TextView) r4) == true) goto L19;
        if (r1.e((TextView) r4) == true) goto L19;
        if (r1.b((TextView) r4) == true) goto L19;
        return false;
    L26:
        return false;
    }
}
