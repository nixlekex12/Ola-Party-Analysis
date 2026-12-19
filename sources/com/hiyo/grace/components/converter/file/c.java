package com.hiyo.grace.components.converter.file;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.hiyo.grace.Grace;
import com.hiyo.grace.Request;
import com.hiyo.grace.exception.GraceCodeException;
import com.hiyo.grace.g;
import com.hiyo.grace.s1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlin.text.h;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class c<T> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final Grace a;

    @NotNull
    private final File b;

    @NotNull
    private final File c;

    @Nullable
    private final g<T> d;

    @NotNull
    private final s1 e;

    @NotNull
    private final com.hiyo.grace.a f;

    @Nullable
    private com.hiyo.grace.components.converter.file.a g;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ File a(a r0, String r1) {
            return r0.c(r1);
        }

        public static final /* synthetic */ File b(a r0, Context r1, String r2, String r3) {
            return r0.d(r1, r2, r3);
        }

        private final File c(String r3) {
            File r0 = new File(r3);
            File r4 = r0.getParentFile();
            if (r4 == null) goto L8;
            if (r4.exists() == true) goto L8;
            r4.mkdirs();
        L8:
            if (r0.exists() == false) goto L12;
        L10:
            return r0;
        L12:
            r0.createNewFile();     // Catch: IOException -> L11
            goto L10
        }

        private final File d(Context r2, String r3, String r4) {
            int r5 = com.hiyo.grace.components.c.a.a(r4, r3);
            return c(f(r2, r3) + "/download/" + r5 + "_temp.tmp");
        }

        private final String f(Context r1, String r2) {
            if (h(r2) == false) goto L9;
            File r3 = r1.getExternalCacheDir();
            if (r3 == null) goto L9;
            String r4 = r3.getAbsolutePath();
            String r5 = "externalFile.absolutePath";
        L7:
            Intrinsics.checkNotNullExpressionValue(r4, r5);
            return r4;
        L9:
            r4 = r1.getCacheDir().getAbsolutePath();
            r5 = "context.cacheDir.absolutePath";
            goto L7
        }

        public final long e(@NotNull Context r2, @NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "storeFilePath");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
            c(r3);
            File r5 = d(r2, r3, r4);
            if (r5.exists() == true) goto L7;
            return 0;
        L7:
            return r5.length();
        }

        @NotNull
        public final String g(@NotNull com.hiyo.grace.a r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r2, "response");
            String r4 = r2.e(r3);
            if (r4 != null) goto L6;
            return "";
        L6:
            return r4;
        }

        public final boolean h(@Nullable String r5) {
            File r0 = Environment.getExternalStorageDirectory();
            if (r5 == null) goto L6;
            String r1 = r0.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(r1, "externalStorageDirectory.absolutePath");
            return h.P(r5, r1, false, 2, null);
        L6:
            return false;
        }

        public final boolean i(@NotNull com.hiyo.grace.a r2) {
            Intrinsics.checkNotNullParameter(r2, "response");
            return TextUtils.equals(g(r2, "Content-Encoding"), "gzip");
        }

        public final boolean j(@NotNull com.hiyo.grace.a r6) {
            Intrinsics.checkNotNullParameter(r6, "response");
            if (TextUtils.equals(g(r6, "Accept-Ranges"), "bytes") == false) goto L5;
            return true;
        L5:
            String r7 = g(r6, "Content-Range");
            if (r7 != null) goto L8;
        L10:
            return false;
        L8:
            if (h.P(r7, "bytes", false, 2, null) == false) goto L10;
            return true;
        }
    }

    static {
        h = new a(null);
    }

    public c(@NotNull Grace r8, @Nullable g<T> r9, @NotNull s1 r10, @Nullable com.hiyo.grace.h<T> r11, @NotNull com.hiyo.grace.a r12) {
        Intrinsics.checkNotNullParameter(r8, "grace");
        Intrinsics.checkNotNullParameter(r10, "value");
        Intrinsics.checkNotNullParameter(r12, "abstractResponse");
        this.a = r8;
        this.d = r9;
        this.e = r10;
        this.f = r12;
        if ((r11 instanceof com.hiyo.grace.components.converter.file.a) == false) goto L5;
        this.g = (com.hiyo.grace.components.converter.file.a) r11;
    L5:
        if (r9 == null) goto L9;
        Request<T> r13 = r9.request();
        if (r13 == null) goto L9;
        String r14 = r13.g();
    L11:
        if (TextUtils.isEmpty(r14) == true) goto L34;
        a r15 = h;
        Intrinsics.e(r14);
        this.b = a.a(r15, r14);
        Context r16 = com.hiyo.grace.c.a(r8);
        if (r9 == null) goto L18;
        Request<T> r17 = r9.request();
        if (r17 == null) goto L18;
        String r18 = r17.M();
        if (r18 == null) goto L18;
    L19:
        File r19 = a.b(r15, r16, r14, r18);
        this.c = r19;
        if (r19.exists() == false) goto L35;
    L29:
        com.hago.kmmbase.g r20 = this.a.r();
        if (r20 == null) goto L37;
        r20.i("FileRequest", "create file origin exist " + this.b.exists() + " temp exist " + this.c.exists());
        return;
    L37:
        return;
    L35:
        boolean r21 = r19.createNewFile();     // Catch: IOException -> L25
        com.hago.kmmbase.g r22 = r8.r();     // Catch: IOException -> L25
        if (r22 == null) goto L29;
        r22.i("FileRequest", "create temp file isSuccess " + r21);     // Catch: IOException -> L25
    L25:
        e = move-exception;
        com.hago.kmmbase.g r23 = this.a.r();
        if (r23 == null) goto L29;
        r23.i("FileRequest", "create temp file exception " + e);
    L18:
        r18 = "temp";
        goto L19
    L34:
        throw new GraceCodeException(35, "File path is null", null, 4, null);
    L9:
        r14 = null;
        goto L11
    }

    public final T a() throws IOException {
        long r0 = this.e.d();
        long r2 = this.c.length();
        a r4 = h;
        boolean r5 = r4.j(this.f);
        if (r5 == false) goto L8;
        r0 = r0 + r2;
        String r6 = this.f.e("Content-Range");
        if (TextUtils.isEmpty(r6) == true) goto L8;
        TextUtils.indexOf(r6, "bytes " + r2 + '-' + (r0 - 1));
    L8:
        if (r0 > 0) goto L10;
    L19:
        com.hago.kmmbase.g r9 = this.a.r();
        if (r9 == null) goto L22;
        r9.i("FileRequest", "file Download Start! Temp: " + this.c.getAbsolutePath() + ' ' + this.c.length() + " Dest: " + this.b.length() + " \n Range:" + r2);
    L22:
        RandomAccessFile r10 = new RandomAccessFile(this.c, "rw");
        if (r5 == false) goto L25;
        r10.seek(r2);
    L26:
        Unit r7 = null;
        BufferedSource r8 = this.e.i();     // Catch: Throwable -> L114
        if (r8 == null) goto L30;
        InputStream r11 = r8.inputStream();     // Catch: Throwable -> L114
    L31:
        Intrinsics.e(r11);     // Catch: Throwable -> L114
    L112:
        th = th;
    L142:
    L118:
        th = move-exception;
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L124
        if (r11 == null) goto L122;
        r11.close();     // Catch: Throwable -> L124
        r7 = Unit.a;     // Catch: Throwable -> L124
    L122:
        Result.m826constructorimpl(r7);     // Catch: Throwable -> L124
    L126:
        this.e.close();
        r10.close();     // Catch: Throwable -> L129
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L129
        throw th;
    L129:
        th = move-exception;
        Result.a r3 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        throw th;
    L124:
        th = move-exception;
        Result.a r12 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        goto L126
    L117:
        throw new IOException(th);     // Catch: Throwable -> L118
    L33:
        if (r4.i(this.f) == true) goto L35;
    L37:
        byte[] r13 = new byte[6144];     // Catch: Throwable -> L112
    L38:
        int r14 = r11.read(r13);     // Catch: Throwable -> L112
        if (r14 == (-1)) goto L138;
        boolean r15 = false;
        r10.write(r13, 0, r14);     // Catch: Throwable -> L112
        r2 = r2 + ((long) r14);     // Catch: Throwable -> L112
        com.hiyo.grace.components.converter.file.a r16 = this.g;     // Catch: Throwable -> L112
        if (r16 != null) goto L43;
    L45:
        boolean r17 = false;
    L46:
        if (r17 == true) goto L50;
        com.hiyo.grace.components.converter.file.a r18 = this.g;     // Catch: Throwable -> L112
        if (r18 == null) goto L50;
        r18.b(r2, r0);     // Catch: Throwable -> L112
    L50:
        g<T> r19 = this.d;     // Catch: Throwable -> L112
        if (r19 != null) goto L53;
    L55:
        boolean r20 = false;
    L56:
        if (r20 == true) goto L57;
        com.hiyo.grace.components.converter.file.a r21 = this.g;     // Catch: Throwable -> L112
        if (r21 != null) goto L63;
    L65:
        if (r15 == false) goto L38;
        g<T> r22 = this.d;     // Catch: Throwable -> L112
        if (r22 == null) goto L38;
        r22.cancel();     // Catch: Throwable -> L112
        goto L38
    L63:
        if (r21.a() != true) goto L65;
        r15 = true;
        goto L65
    L57:
        com.hago.kmmbase.g r23 = this.a.r();     // Catch: Throwable -> L112
        if (r23 == null) goto L138;
        r23.i("FileRequest", "file download cancel!");     // Catch: Throwable -> L112
        goto L138
    L53:
        if (r19.isCanceled() != true) goto L55;
        r20 = true;
        goto L56
    L43:
        if (r16.a() != true) goto L45;
        r17 = true;
    L138:
        Result.a r24 = Result.Companion;     // Catch: Throwable -> L75
        if (r11 == null) goto L73;
        r11.close();     // Catch: Throwable -> L75
        r7 = Unit.a;     // Catch: Throwable -> L75
    L73:
        Result.m826constructorimpl(r7);     // Catch: Throwable -> L75
    L77:
        this.e.close();
        r10.close();     // Catch: Throwable -> L80
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L80
    L82:
        com.hago.kmmbase.g r25 = this.a.r();
        if (r25 == null) goto L86;
        r25.i("FileRequest", "file Download Finish! Temp: " + this.c.getAbsolutePath() + ' ' + this.c.length() + " Dest: " + this.b.length());
    L86:
        if (this.c.renameTo(this.b) == false) goto L92;
        com.hago.kmmbase.g r26 = this.a.r();
        if (r26 == null) goto L91;
        String r27 = "temp file rename success! ";
    L90:
        r26.i("FileRequest", r27);
    L91:
        this.c.delete();
        return (T) this.b;
    L92:
        com.hago.kmmbase.g r28 = this.a.r();
        if (r28 == null) goto L96;
        r28.i("FileRequest", "temp file rename fail!");
    L96:
        if (this.b.exists() == false) goto L98;
        this.b.delete();
    L98:
        com.hago.kmmbase.g r29 = this.a.r();
        if (r29 == null) goto L102;
        r29.i("FileRequest", "temp file rename again!");
    L102:
        if (this.c.renameTo(this.b) == false) goto L107;
        r26 = this.a.r();
        if (r26 == null) goto L91;
        r27 = "temp file rename again success!";
        goto L90
    L107:
        com.hago.kmmbase.g r30 = this.a.r();
        if (r30 == null) goto L111;
        r30.i("FileRequest", "temp file rename again fail!");
    L111:
        throw new IOException("Can't rename the download temporary file!");
    L80:
        th = move-exception;
        Result.a r31 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
    L75:
        th = move-exception;
        Result.a r32 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        goto L77
    L35:
        if ((r11 instanceof GZIPInputStream) == true) goto L37;
        r11 = new GZIPInputStream(r11);     // Catch: Throwable -> L112
        goto L37
    L30:
        r11 = null;
    L114:
        th = th;
        r11 = null;
        goto L142
    L25:
        r10.setLength(0);
        r2 = 0;
        goto L26
    L10:
        if (this.b.length() != r0) goto L19;
        com.hago.kmmbase.g r33 = this.a.r();
        if (r33 == null) goto L14;
        r33.i("FileRequest", "file is exist");
    L14:
        this.c.delete();
        com.hiyo.grace.components.converter.file.a r34 = this.g;
        if (r34 == null) goto L18;
        r34.b(r0, r0);
    L18:
        return (T) this.b;
    }
}
