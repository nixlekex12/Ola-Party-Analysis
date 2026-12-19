package com.hago.kmmbase;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class LocalStorage {

    @NotNull
    private final kotlin.j a;

    public LocalStorage(@NotNull final String r2, @Nullable final Object r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.a = kotlin.k.b(new LocalStorage$sp$2(r3, r2));
    }

    private final SharedPreferences b() {
        return (SharedPreferences) this.a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T a(@NotNull String r5, T r6) {
        Intrinsics.checkNotNullParameter(r5, "key");
        Object r1 = null;
        if ((r6 instanceof String) == false) goto L8;
        SharedPreferences r0 = b();
        if (r0 == null) goto L34;
        r1 = r0.getString(r5, (String) r6);
    L34:
        if (r1 != null) goto L37;
        return r6;
    L37:
        return (T) r1;
    L8:
        if ((r6 instanceof Integer) == false) goto L13;
        SharedPreferences r2 = b();
        if (r2 == null) goto L34;
        Integer r3 = (Integer) r6;
        Intrinsics.e(r3);
        r1 = Integer.valueOf(r2.getInt(r5, r3.intValue()));
        goto L34
    L13:
        if ((r6 instanceof Long) == false) goto L18;
        SharedPreferences r4 = b();
        if (r4 == null) goto L34;
        Long r7 = (Long) r6;
        Intrinsics.e(r7);
        r1 = Long.valueOf(r4.getLong(r5, r7.longValue()));
        goto L34
    L18:
        if ((r6 instanceof Float) == false) goto L23;
        SharedPreferences r8 = b();
        if (r8 == null) goto L34;
        Float r9 = (Float) r6;
        Intrinsics.e(r9);
        r1 = Float.valueOf(r8.getFloat(r5, r9.floatValue()));
        goto L34
    L23:
        if ((r6 instanceof Double) == false) goto L30;
        SharedPreferences r10 = b();
        if (r10 == null) goto L34;
        String r11 = r10.getString(r5, String.valueOf(((Number) r6).doubleValue()));
        if (r11 == null) goto L34;
        r1 = Double.valueOf(Double.parseDouble(r11));
        goto L34
    L30:
        if ((r6 instanceof Boolean) == false) goto L39;
        SharedPreferences r12 = b();
        if (r12 == null) goto L34;
        Boolean r13 = (Boolean) r6;
        Intrinsics.e(r13);
        r1 = Boolean.valueOf(r12.getBoolean(r5, r13.booleanValue()));
        goto L34
    L39:
        throw new RuntimeException("");
    }

    public final void c(@NotNull String r4, @NotNull Object r5) {
        Intrinsics.checkNotNullParameter(r4, "key");
        Intrinsics.checkNotNullParameter(r5, "value");
        SharedPreferences r0 = b();
        if (r0 == null) goto L25;
        SharedPreferences.Editor r1 = r0.edit();
        if ((r5 instanceof String) == false) goto L9;
        String r6 = (String) r5;
    L7:
        r1.putString(r4, r6);
    L23:
        r1.apply();
        return;
    L9:
        if ((r5 instanceof Integer) == false) goto L12;
        r1.putInt(r4, ((Integer) r5).intValue());
        goto L23
    L12:
        if ((r5 instanceof Long) == false) goto L15;
        r1.putLong(r4, ((Long) r5).longValue());
        goto L23
    L15:
        if ((r5 instanceof Float) == false) goto L18;
    L16:
        r1.putBoolean(r4, ((Boolean) r5).booleanValue());
        goto L23
    L18:
        if ((r5 instanceof Double) == false) goto L21;
        r6 = r5.toString();
        goto L7
    L21:
        if ((r5 instanceof Boolean) == false) goto L23;
    }

    public final void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        SharedPreferences r0 = b();
        if (r0 == null) goto L10;
        SharedPreferences.Editor r1 = r0.edit();
        if (r1 == null) goto L11;
        SharedPreferences.Editor r3 = r1.remove(r2);
        if (r3 == null) goto L12;
        r3.apply();
        return;
    L12:
        return;
    L11:
        return;
    }
}
