package com.facebook;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.util.Pair;
import com.facebook.internal.o0;
import com.huawei.hms.api.FailedBinderCallBack;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class FacebookContentProvider extends ContentProvider {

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

        @JvmStatic
        @NotNull
        public final String a(@Nullable String r5, @NotNull UUID r6, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r6, FailedBinderCallBack.CALLER_ID);
            kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
            String r8 = String.format("%s%s/%s/%s", Arrays.copyOf(new Object[]{"content://com.facebook.app.FacebookContentProvider", r5, r6.toString(), r7}, 4));
            Intrinsics.checkNotNullExpressionValue(r8, "java.lang.String.format(format, *args)");
            return r8;
        }
    }

    static {
        a = new a(null);
        b = FacebookContentProvider.class.getName();
    }

    public FacebookContentProvider() {
    }

    private final Pair<UUID, String> a(Uri r9) {
        String r10 = r9.getPath();     // Catch: Exception -> L18
        if (r10 == null) goto L17;
        String r2 = r10.substring(1);     // Catch: Exception -> L18
        Intrinsics.checkNotNullExpressionValue(r2, "(this as java.lang.String).substring(startIndex)");     // Catch: Exception -> L18
        Object[] r11 = kotlin.text.h.J0(r2, new String[]{"/"}, false, 0, 6, null).toArray(new String[0]);     // Catch: Exception -> L18
        if (r11 == null) goto L15;
        String[] r12 = (String[]) r11;     // Catch: Exception -> L18
        String r3 = r12[0];     // Catch: Exception -> L18
        String r13 = r12[1];     // Catch: Exception -> L18
        if ("..".contentEquals(r3) == true) goto L13;
        if ("..".contentEquals(r13) == true) goto L13;
        return new Pair(UUID.fromString(r3), r13);
    L13:
        throw new Exception();     // Catch: Exception -> L18
    L15:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Exception -> L18
    L17:
        throw new IllegalStateException("Required value was null.".toString());     // Catch: Exception -> L18
    L18:
        return null;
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
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public ParcelFileDescriptor openFile(@NotNull Uri r2, @NotNull String r3) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(r2, "uri");
        Intrinsics.checkNotNullParameter(r3, "mode");
        Pair<UUID, String> r4 = a(r2);
        if (r4 == null) goto L14;
        o0 r5 = o0.a;     // Catch: FileNotFoundException -> L10
        File r6 = o0.j((UUID) r4.first, (String) r4.second);     // Catch: FileNotFoundException -> L10
        if (r6 == null) goto L9;
        return ParcelFileDescriptor.open(r6, 268435456);
    L9:
        throw new FileNotFoundException();     // Catch: FileNotFoundException -> L10
    L10:
        e = move-exception;
        Log.e(b, Intrinsics.o("Got unexpected exception:", e));
        throw e;
    L14:
        throw new FileNotFoundException();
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
