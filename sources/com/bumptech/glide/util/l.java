package com.bumptech.glide.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static void a(boolean r0, @NonNull String r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r1);
    }

    @NonNull
    public static String b(@Nullable String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        return r1;
    L6:
        throw new IllegalArgumentException("Must not be null or empty");
    }

    @NonNull
    public static <T extends Collection<Y>, Y> T c(@NonNull T r1) {
        if (r1.isEmpty() == true) goto L6;
        return r1;
    L6:
        throw new IllegalArgumentException("Must not be empty.");
    }

    @NonNull
    public static <T> T d(@Nullable T r1) {
        return (T) e(r1, "Argument must not be null");
    }

    @NonNull
    public static <T> T e(@Nullable T r0, @NonNull String r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(r1);
    }
}
