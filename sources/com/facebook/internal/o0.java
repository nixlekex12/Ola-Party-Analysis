package com.facebook.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import com.facebook.FacebookContentProvider;
import com.facebook.FacebookException;
import com.huawei.hms.api.FailedBinderCallBack;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class o0 {

    @NotNull
    public static final o0 a = null;
    private static final String b = null;

    @Nullable
    private static File c;

    @Metadata
    public static final class a {

        @NotNull
        private final UUID a;

        @Nullable
        private final Bitmap b;

        @Nullable
        private final Uri c;

        @NotNull
        private final String d;

        @Nullable
        private final String e;
        private boolean f;
        private boolean g;

        public a(@NotNull UUID r6, @Nullable Bitmap r7, @Nullable Uri r8) {
            Intrinsics.checkNotNullParameter(r6, FailedBinderCallBack.CALLER_ID);
            this.a = r6;
            this.b = r7;
            this.c = r8;
            String r0 = null;
            boolean r1 = true;
            if (r8 == null) goto L20;
            String r9 = r8.getScheme();
            if (kotlin.text.h.z(RemoteMessageConst.Notification.CONTENT, r9, true) == false) goto L13;
            this.f = true;
            String r10 = r8.getAuthority();
            if (r10 != null) goto L9;
        L11:
            r1 = false;
        L21:
            this.g = r1;
        L23:
            if (this.g == false) goto L26;
            r0 = UUID.randomUUID().toString();
        L26:
            this.e = r0;
            if (this.g == true) goto L29;
            String r11 = String.valueOf(r8);
        L30:
            this.d = r11;
            return;
        L29:
            r11 = FacebookContentProvider.a.a(com.facebook.w.m(), r6, r0);
            goto L30
        L9:
            if (kotlin.text.h.P(r10, "media", false, 2, null) == true) goto L11;
        L13:
            if (kotlin.text.h.z("file", r8.getScheme(), true) == true) goto L21;
            if (z0.g0(r8) == true) goto L23;
            throw new FacebookException(Intrinsics.o("Unsupported scheme for media Uri : ", r9));
        L20:
            if (r7 != null) goto L21;
            throw new FacebookException("Cannot share media without a bitmap or Uri set");
        }

        @Nullable
        public final String a() {
            return this.e;
        }

        @NotNull
        public final String b() {
            return this.d;
        }

        @Nullable
        public final Bitmap c() {
            return this.b;
        }

        @NotNull
        public final UUID d() {
            return this.a;
        }

        @Nullable
        public final Uri e() {
            return this.c;
        }

        public final boolean f() {
            return this.g;
        }

        public final boolean g() {
            return this.f;
        }
    }

    static {
        a = new o0();
        b = o0.class.getName();
    }

    private o0() {
    }

    @JvmStatic
    public static final void a(@Nullable Collection<a> r5) throws FacebookException {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.isEmpty() == false) goto L7;
        return;
    L7:
        if (c != null) goto L9;
        b();
    L9:
        f();
        ArrayList r0 = new ArrayList();
        Iterator<a> r6 = r5.iterator();     // Catch: IOException -> L26
    L11:
        if (r6.hasNext() == false) goto L25;
        a r1 = r6.next();     // Catch: IOException -> L26
        if (r1.f() == false) goto L11;
        File r2 = g(r1.d(), r1.a(), true);     // Catch: IOException -> L26
        if (r2 == null) goto L11;
        r0.add(r2);     // Catch: IOException -> L26
        if (r1.c() != null) goto L20;
        if (r1.e() == null) goto L11;
        a.l(r1.e(), r1.g(), r2);     // Catch: IOException -> L26
        goto L11
    L20:
        a.k(r1.c(), r2);     // Catch: IOException -> L26
        goto L11
    L25:
        return;
    L26:
        e = move-exception;
        Log.e(b, Intrinsics.o("Got unexpected exception:", e));
        Iterator r3 = r0.iterator();
    L29:
        if (r3.hasNext() == false) goto L37;
        File r4 = (File) r3.next();
        if (r4 == null) goto L29;
        r4.delete();     // Catch: Exception -> L35
        goto L29
    L37:
        throw new FacebookException(e);
    }

    @JvmStatic
    public static final void b() {
        File r0 = h();
        if (r0 == null) goto L7;
        kotlin.io.g.w(r0);
        return;
    }

    @JvmStatic
    public static final void c(@NotNull UUID r1) {
        Intrinsics.checkNotNullParameter(r1, FailedBinderCallBack.CALLER_ID);
        File r2 = i(r1, false);
        if (r2 == null) goto L7;
        kotlin.io.g.w(r2);
        return;
    }

    @JvmStatic
    @NotNull
    public static final a d(@NotNull UUID r2, @NotNull Bitmap r3) {
        Intrinsics.checkNotNullParameter(r2, FailedBinderCallBack.CALLER_ID);
        Intrinsics.checkNotNullParameter(r3, "attachmentBitmap");
        return new a(r2, r3, null);
    }

    @JvmStatic
    @NotNull
    public static final a e(@NotNull UUID r2, @NotNull Uri r3) {
        Intrinsics.checkNotNullParameter(r2, FailedBinderCallBack.CALLER_ID);
        Intrinsics.checkNotNullParameter(r3, "attachmentUri");
        return new a(r2, null, r3);
    }

    @JvmStatic
    @Nullable
    public static final File f() {
        File r0 = h();
        if (r0 == null) goto L6;
        r0.mkdirs();
    L6:
        return r0;
    }

    @JvmStatic
    @Nullable
    public static final File g(@NotNull UUID r2, @Nullable String r3, boolean r4) throws IOException {
        Intrinsics.checkNotNullParameter(r2, FailedBinderCallBack.CALLER_ID);
        File r5 = i(r2, r4);
        if (r5 != null) goto L9;
        return null;
    L9:
        return new File(r5, URLEncoder.encode(r3, "UTF-8"));
    L11:
        return null;
    }

    @JvmStatic
    @Nullable
    public static final synchronized File h() {
        monitor-enter(o0.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L7;
        c = new File(com.facebook.w.l().getCacheDir(), "com.facebook.NativeAppCallAttachmentStore.files");     // Catch: Throwable -> L10
    L7:
        File r1 = c;     // Catch: Throwable -> L10
        monitor-exit(o0.class);
        return r1;
    }

    @JvmStatic
    @Nullable
    public static final File i(@NotNull UUID r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, FailedBinderCallBack.CALLER_ID);
        if (c != null) goto L6;
        return null;
    L6:
        File r0 = new File(c, r2.toString());
        if (r3 == true) goto L9;
    L11:
        return r0;
    L9:
        if (r0.exists() == true) goto L11;
        r0.mkdirs();
        goto L11
    }

    @JvmStatic
    @Nullable
    public static final File j(@Nullable UUID r1, @Nullable String r2) throws FileNotFoundException {
        if (z0.e0(r2) == true) goto L11;
        if (r1 == null) goto L11;
        return g(r1, r2, false);
    L9:
        throw new FileNotFoundException();
    L11:
        throw new FileNotFoundException();
    }

    private final void k(Bitmap r3, File r4) throws IOException {
        FileOutputStream r0 = new FileOutputStream(r4);
        r3.compress(Bitmap.CompressFormat.JPEG, 100, r0);     // Catch: Throwable -> L6
        z0.j(r0);
        return;
    L6:
        th = move-exception;
        z0.j(r0);
        throw th;
    }

    private final void l(Uri r2, boolean r3, File r4) throws IOException {
        FileOutputStream r0 = new FileOutputStream(r4);
        if (r3 == true) goto L7;
        InputStream r5 = new FileInputStream(r2.getPath());     // Catch: Throwable -> L5
    L8:
        z0.q(r5, r0);     // Catch: Throwable -> L5
        z0.j(r0);
        return;
    L7:
        r5 = com.facebook.w.l().getContentResolver().openInputStream(r2);     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        z0.j(r0);
        throw th;
    }
}
