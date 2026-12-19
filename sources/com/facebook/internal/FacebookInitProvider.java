package com.facebook.internal;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class FacebookInitProvider extends ContentProvider {

    @NotNull
    public static final a a = null;
    private static final String b = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
        b = FacebookInitProvider.class.getSimpleName();
    }

    public FacebookInitProvider() {
    }

    @Override // android.content.ContentProvider
    public int delete(@NotNull Uri r1, @Nullable String r2, @Nullable String[] r3) {
        Intrinsics.checkNotNullParameter(r1, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NotNull Uri r2) {
        Intrinsics.checkNotNullParameter(r2, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NotNull Uri r1, @Nullable ContentValues r2) {
        Intrinsics.checkNotNullParameter(r1, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context r0 = getContext();     // Catch: Exception -> L7
        if (r0 == null) goto L6;
        com.facebook.w.O(r0);     // Catch: Exception -> L7
        return false;
    L6:
        throw new IllegalArgumentException("Required value was null.".toString());     // Catch: Exception -> L7
    L7:
        e = move-exception;
        Log.i(b, "Failed to auto initialize the Facebook SDK", e);
        return false;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NotNull Uri r1, @Nullable String[] r2, @Nullable String r3, @Nullable String[] r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r1, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NotNull Uri r1, @Nullable ContentValues r2, @Nullable String r3, @Nullable String[] r4) {
        Intrinsics.checkNotNullParameter(r1, "uri");
        return 0;
    }
}
