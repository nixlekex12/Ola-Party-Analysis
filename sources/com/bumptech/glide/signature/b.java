package com.bumptech.glide.signature;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static final ConcurrentMap<String, com.bumptech.glide.load.c> a = null;

    static {
        a = new ConcurrentHashMap();
    }

    @Nullable
    private static PackageInfo a(@NonNull Context r3) {
        return r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0);
    L4:
        e = move-exception;
        Log.e("AppVersionSignature", "Cannot resolve info for" + r3.getPackageName(), e);
        return null;
    }

    @NonNull
    private static String b(@Nullable PackageInfo r0) {
        if (r0 == null) goto L5;
        return String.valueOf(r0.versionCode);
    L5:
        return UUID.randomUUID().toString();
    }

    @NonNull
    public static com.bumptech.glide.load.c c(@NonNull Context r3) {
        String r0 = r3.getPackageName();
        ConcurrentMap<String, com.bumptech.glide.load.c> r1 = a;
        com.bumptech.glide.load.c r2 = r1.get(r0);
        if (r2 != null) goto L9;
        com.bumptech.glide.load.c r4 = d(r3);
        com.bumptech.glide.load.c r5 = r1.putIfAbsent(r0, r4);
        if (r5 != null) goto L8;
        return r4;
    L8:
        return r5;
    L9:
        return r2;
    }

    @NonNull
    private static com.bumptech.glide.load.c d(@NonNull Context r1) {
        return new d(b(a(r1)));
    }
}
