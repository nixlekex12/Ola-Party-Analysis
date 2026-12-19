package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class t6 {

    @NotNull
    public static final a b = null;

    @NotNull
    public static final ConcurrentHashMap<String, t6> c = null;
    public final SharedPreferences a;

    public static final class a {
        public a() {
        }

        @JvmStatic
        @NotNull
        public final t6 a(@NotNull Context r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "fileKey");
            String r4 = a(r3);
            t6 r0 = (t6) t6.a().get(r4);
            if (r0 != null) goto L8;
            t6 r1 = new t6(r2, r4);
            t6 r5 = (t6) t6.a().putIfAbsent(r4, r1);
            if (r5 != null) goto L7;
            return r1;
        L7:
            return r5;
        L8:
            return r0;
        }

        @NotNull
        public final String a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "fileKey");
            return Intrinsics.o("com.im.keyValueStore.", r2);
        }
    }

    static {
        b = new a();
        c = new ConcurrentHashMap();
    }

    public t6(Context r2, String r3) {
        this.a = r2.getSharedPreferences(r3, 0);
    }

    @JvmStatic
    @NotNull
    public static final t6 a(@NotNull Context r1, @NotNull String r2) {
        return b.a(r1, r2);
    }

    public static final /* synthetic */ ConcurrentHashMap a() {
        return c;
    }

    public final int a(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.getInt(r2, r3);
    }

    public final long a(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.getLong(r2, r3);
    }

    @Nullable
    public final String a(@NotNull String r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.getString(r2, null);
    }

    public final boolean a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.contains(r2);
    }

    public final boolean a(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.getBoolean(r2, r3);
    }

    public final void b(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        SharedPreferences.Editor r0 = this.a.edit();
        r0.putInt(r2, r3);
        r0.apply();
    }

    public final void b(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        SharedPreferences.Editor r0 = this.a.edit();
        r0.putLong(r2, r3);
        r0.apply();
    }

    public final void b(@NotNull String r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        SharedPreferences.Editor r0 = this.a.edit();
        r0.putString(r2, r3);
        r0.apply();
    }

    public final void b(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        SharedPreferences.Editor r0 = this.a.edit();
        r0.putBoolean(r2, r3);
        r0.apply();
    }

    public final boolean b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        if (a(r2) == false) goto L5;
        SharedPreferences.Editor r0 = this.a.edit();
        r0.remove(r2);
        r0.apply();
        return true;
    L5:
        return false;
    }
}
