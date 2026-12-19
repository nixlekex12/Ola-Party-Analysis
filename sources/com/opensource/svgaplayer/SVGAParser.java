package com.opensource.svgaplayer;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.http.HttpResponseCache;
import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opensource.svgaplayer.proto.MovieEntity;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public class SVGAParser {

    @NotNull
    public static final a f = null;

    @NotNull
    private static final AtomicInteger g = null;

    @NotNull
    private static SVGAParser h;

    @Nullable
    private static ExecutorService i;

    @Nullable
    private Context a;
    private volatile int b;
    private volatile int c;

    @NotNull
    private volatile String d;

    @NotNull
    private FileDownloader e;

    public static class FileDownloader {
        private boolean a;

        public FileDownloader() {
        }

        public static /* synthetic */ void a(FileDownloader r0, URL r1, Function1 r2, Ref$BooleanRef r3, Function1 r4) {
            c(r0, r1, r2, r3, r4);
        }

        private static final void c(FileDownloader r8, URL r9, Function1 r10, Ref$BooleanRef r11, Function1 r12) {
            Intrinsics.checkNotNullParameter(r8, "this$0");
            Intrinsics.checkNotNullParameter(r9, "$url");
            Intrinsics.checkNotNullParameter(r10, "$failure");
            Intrinsics.checkNotNullParameter(r11, "$cancelled");
            Intrinsics.checkNotNullParameter(r12, "$complete");
            com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "================ svga file download start ================");     // Catch: Exception -> L52
            if (HttpResponseCache.getInstalled() == null) goto L6;
        L8:
            URLConnection r13 = r9.openConnection();     // Catch: Exception -> L52
            if ((r13 instanceof HttpURLConnection) == false) goto L11;
            HttpURLConnection r14 = (HttpURLConnection) r13;     // Catch: Exception -> L52
        L12:
            if (r14 == null) goto L68;
            r14.setConnectTimeout(20000);     // Catch: Exception -> L52
            r14.setRequestMethod("GET");     // Catch: Exception -> L52
            r14.setRequestProperty("Connection", "close");     // Catch: Exception -> L52
            r14.connect();     // Catch: Exception -> L52
            InputStream r15 = r14.getInputStream();     // Catch: Exception -> L52
            ByteArrayOutputStream r16 = new ByteArrayOutputStream();     // Catch: Throwable -> L47
            byte[] r3 = new byte[4096];     // Catch: Throwable -> L42
        L19:
            if (r11.element == true) goto L20;
            int r6 = r15.read(r3, 0, 4096);     // Catch: Throwable -> L42
            if (r6 == (-1)) goto L24;
            r16.write(r3, 0, r6);     // Catch: Throwable -> L42
        L24:
            if (r11.element == false) goto L29;
            com.opensource.svgaplayer.utils.log.d.g("SVGAParser", "================ svga file download canceled ================");     // Catch: Throwable -> L42
            kotlin.io.b.a(r16, null);     // Catch: Throwable -> L47
            kotlin.io.b.a(r15, null);     // Catch: Exception -> L52
            return;
        L29:
            ByteArrayInputStream r17 = new ByteArrayInputStream(r16.toByteArray());     // Catch: Throwable -> L42
            com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "================ svga file download complete ================");     // Catch: Throwable -> L35
            r12.invoke(r17);     // Catch: Throwable -> L35
            Unit r18 = Unit.a;     // Catch: Throwable -> L35
            kotlin.io.b.a(r17, null);     // Catch: Throwable -> L42
            kotlin.io.b.a(r16, null);     // Catch: Throwable -> L47
            kotlin.io.b.a(r15, null);     // Catch: Exception -> L52
            return;
        L35:
            th = move-exception;
            throw th;     // Catch: Throwable -> L37
        L37:
            th = move-exception;
            kotlin.io.b.a(r17, th);     // Catch: Throwable -> L42
            throw th;     // Catch: Throwable -> L42
        L20:
            com.opensource.svgaplayer.utils.log.d.g("SVGAParser", "================ svga file download canceled ================");     // Catch: Throwable -> L42
        L42:
            th = move-exception;
            throw th;     // Catch: Throwable -> L44
        L44:
            th = move-exception;
            kotlin.io.b.a(r16, th);     // Catch: Throwable -> L47
            throw th;     // Catch: Throwable -> L47
        L47:
            th = move-exception;
            throw th;     // Catch: Throwable -> L49
        L49:
            th = move-exception;
            kotlin.io.b.a(r15, th);     // Catch: Exception -> L52
            throw th;     // Catch: Exception -> L52
        L68:
            return;
        L11:
            r14 = null;
            goto L12
        L6:
            if (r8.a == true) goto L8;
            com.opensource.svgaplayer.utils.log.d.b("SVGAParser", "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache");     // Catch: Exception -> L52
            com.opensource.svgaplayer.utils.log.d.b("SVGAParser", "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache ");     // Catch: Exception -> L52
        L52:
            e = move-exception;
            com.opensource.svgaplayer.utils.log.d.b("SVGAParser", "================ svga file download fail ================");
            com.opensource.svgaplayer.utils.log.d.b("SVGAParser", "error: " + e.getMessage());
            e.printStackTrace();
            r10.invoke(e);
        }

        @NotNull
        public Function0<Unit> b(@NotNull final URL r10, @NotNull final Function1<? super InputStream, Unit> r11, @NotNull final Function1<? super Exception, Unit> r12) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r11, "complete");
            Intrinsics.checkNotNullParameter(r12, "failure");
            final Ref$BooleanRef r5 = new Ref$BooleanRef();
            Function0<Unit> r0 = new SVGAParser$FileDownloader$resume$cancelBlock$1(r5);
            SVGAParser.f.d().execute(new u(this, r10, r12, r5, r11));
            return r0;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ Thread a(Runnable r0) {
            return e(r0);
        }

        private static final Thread e(Runnable r4) {
            return new com.yy.base.taskexecutor.hook.f(r4, "SVGAParser-Thread-" + SVGAParser.i().getAndIncrement(), "\u200bcom.opensource.svgaplayer.SVGAParser$Companion", "com.opensource.svgaplayer.SVGAParser$Companion#threadPoolExecutor$lambda$0");
        }

        public final void b(@NotNull ThreadPoolExecutor r2) {
            Intrinsics.checkNotNullParameter(r2, "executor");
            SVGAParser.l(r2);
        }

        @NotNull
        public final SVGAParser c() {
            return SVGAParser.h();
        }

        @NotNull
        public final ExecutorService d() {
            if (SVGAParser.j() != null) goto L5;
            SVGAParser.l(com.yy.base.taskexecutor.hook.a.c(new t(), "\u200bcom.opensource.svgaplayer.SVGAParser$Companion", "com.opensource.svgaplayer.SVGAParser$Companion#threadPoolExecutor"));
        L5:
            ExecutorService r0 = SVGAParser.j();
            Intrinsics.e(r0);
            return r0;
        }
    }

    public interface b {

        public static final class a {
            public static void a(@NotNull b r0, @Nullable Throwable r1, @NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "alias");
            }
        }

        void a(@Nullable Throwable r1, @NotNull String r2);

        void b(@NotNull z r1);

        void onError();
    }

    public interface c {
        void a(@NotNull List<? extends File> r1);
    }

    static {
        f = new a(null);
        g = new AtomicInteger(0);
        h = new SVGAParser(null);
    }

    public SVGAParser(@Nullable Context r2) {
        if (r2 == null) goto L5;
        Context r0 = r2.getApplicationContext();
    L6:
        this.a = r0;
        SVGACache.a.k(r2);
        this.d = "";
        this.e = new FileDownloader();
        return;
    L5:
        r0 = null;
        goto L6
    }

    private final byte[] D(byte[] r7) {
        Unit r0 = null;
        Inflater r1 = new Inflater();     // Catch: Throwable -> L23
        r1.setInput(r7, 0, r7.length);     // Catch: Throwable -> L21
        byte[] r2 = new byte[2048];     // Catch: Throwable -> L21
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();     // Catch: Throwable -> L21
    L49:
        int r5 = r1.inflate(r2, 0, 2048);     // Catch: Throwable -> L19
        if (r5 <= 0) goto L7;
        r4.write(r2, 0, r5);     // Catch: Throwable -> L19
        goto L49
    L7:
        byte[] r8 = r4.toByteArray();     // Catch: Throwable -> L19
        Result.a r3 = Result.Companion;     // Catch: Throwable -> L10
        r1.end();     // Catch: Throwable -> L10
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L10
    L51:
        r4.close();     // Catch: Throwable -> L14
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L14
    L16:
        return r8;
    L14:
        th = move-exception;
        Result.a r6 = Result.Companion;
        Result.m826constructorimpl(kotlin.n.a(th));
    L10:
        th = move-exception;
        Result.a r9 = Result.Companion;
        Result.m826constructorimpl(kotlin.n.a(th));
    L19:
        th = th;
    L43:
        Result.a r10 = Result.Companion;     // Catch: Throwable -> L31
        if (r1 == null) goto L28;
        r1.end();     // Catch: Throwable -> L31
        Unit r11 = Unit.a;     // Catch: Throwable -> L31
    L29:
        Result.m826constructorimpl(r11);     // Catch: Throwable -> L31
    L33:
        if (r4 != null) goto L45;
    L37:
        Result.m826constructorimpl(r0);     // Catch: Throwable -> L35
        throw th;
    L35:
        th = move-exception;
        Result.a r12 = Result.Companion;
        Result.m826constructorimpl(kotlin.n.a(th));
        throw th;
    L45:
        r4.close();     // Catch: Throwable -> L35
        r0 = Unit.a;     // Catch: Throwable -> L35
        goto L37
    L28:
        r11 = null;
    L31:
        th = move-exception;
        Result.a r13 = Result.Companion;
        Result.m826constructorimpl(kotlin.n.a(th));
    L21:
        th = th;
        r4 = null;
    L23:
        th = th;
        r1 = null;
        r4 = null;
        goto L43
    }

    private static final void F(String r2, b r3, z r4) {
        Intrinsics.checkNotNullParameter(r4, "$videoItem");
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "================ " + r2 + " parser complete ================");
        if (r3 == null) goto L6;
        r3.b(r4);
        return;
    }

    private final void G(final Exception r4, final b r5, final String r6) {
        r4.printStackTrace();
        com.opensource.svgaplayer.utils.log.d.b("SVGAParser", "================ " + r6 + " parser error ================");
        StringBuilder r0 = new StringBuilder();
        r0.append(r6);
        r0.append(" parse error");
        com.opensource.svgaplayer.utils.log.d.c("SVGAParser", r0.toString(), r4);
        new Handler(Looper.getMainLooper()).post(new o(r5, r4, r6));
    }

    private static final void H(b r1, Exception r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "$e");
        if (r1 == null) goto L5;
        r1.onError();
    L5:
        if (r1 == null) goto L10;
        if (r3 != null) goto L8;
        r3 = "";
    L8:
        r1.a(r2, r3);
        return;
    }

    private final boolean I(byte[] r6) {
        if (r6.length > 4) goto L5;
    L13:
        return false;
    L5:
        if (r6[0] != 80) goto L13;
        if (r6[1] != 75) goto L13;
        if (r6[2] != 3) goto L13;
        if (r6[3] != 4) goto L13;
        return true;
    }

    private final byte[] J(InputStream r6) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        byte[] r2 = new byte[2048];     // Catch: Throwable -> L11
    L4:
        int r4 = r6.read(r2, 0, 2048);     // Catch: Throwable -> L11
        if (r4 <= 0) goto L6;
        r0.write(r2, 0, r4);     // Catch: Throwable -> L11
        goto L4
    L6:
        byte[] r7 = r0.toByteArray();     // Catch: Throwable -> L11
        kotlin.io.b.a(r0, null);
        return r7;
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        kotlin.io.b.a(r0, th);
        throw th;
    }

    private final void O(InputStream r11, String r12) {
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "================ unzip prepare ================");
        File r13 = SVGACache.a.b(r12);
        r13.mkdirs();
        BufferedInputStream r3 = new BufferedInputStream(r11);     // Catch: Exception -> L42
        ZipInputStream r14 = new ZipInputStream(r3);     // Catch: Throwable -> L37
    L45:
        ZipEntry r4 = r14.getNextEntry();     // Catch: Throwable -> L32
        if (r4 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue(r4, "zipInputStream.nextEntry ?: break");     // Catch: Throwable -> L32
        String r6 = r4.getName();     // Catch: Throwable -> L32
        Intrinsics.checkNotNullExpressionValue(r6, "zipItem.name");     // Catch: Throwable -> L32
        if (kotlin.text.h.U(r6, "../", false, 2, null) == true) goto L45;
        String r7 = r4.getName();     // Catch: Throwable -> L32
        Intrinsics.checkNotNullExpressionValue(r7, "zipItem.name");     // Catch: Throwable -> L32
        if (kotlin.text.h.U(r7, "/", false, 2, null) == true) goto L45;
        File r8 = new File(r13, r4.getName());     // Catch: Throwable -> L32
        String r5 = r13.getAbsolutePath();     // Catch: Throwable -> L32
        Intrinsics.checkNotNullExpressionValue(r5, "cacheDir.absolutePath");     // Catch: Throwable -> L32
        z(r8, r5);     // Catch: Throwable -> L32
        FileOutputStream r9 = new FileOutputStream(r8);     // Catch: Throwable -> L32
        byte[] r10 = new byte[2048];     // Catch: Throwable -> L27
    L20:
        int r15 = r14.read(r10);     // Catch: Throwable -> L27
        if (r15 <= 0) goto L22;
        r9.write(r10, 0, r15);     // Catch: Throwable -> L27
        goto L20
    L22:
        Unit r16 = Unit.a;     // Catch: Throwable -> L27
        kotlin.io.b.a(r9, null);     // Catch: Throwable -> L32
        com.opensource.svgaplayer.utils.log.d.b("SVGAParser", "================ unzip complete ================");     // Catch: Throwable -> L32
        r14.closeEntry();     // Catch: Throwable -> L32
        goto L45
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        kotlin.io.b.a(r9, th);     // Catch: Throwable -> L32
        throw th;     // Catch: Throwable -> L32
    L7:
        Unit r0 = Unit.a;     // Catch: Throwable -> L32
        kotlin.io.b.a(r14, null);     // Catch: Throwable -> L37
        kotlin.io.b.a(r3, null);     // Catch: Exception -> L42
        return;
    L32:
        th = move-exception;
        throw th;     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        kotlin.io.b.a(r14, th);     // Catch: Throwable -> L37
        throw th;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        throw th;     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        kotlin.io.b.a(r3, th);     // Catch: Exception -> L42
        throw th;     // Catch: Exception -> L42
    L42:
        e = move-exception;
        com.opensource.svgaplayer.utils.log.d.b("SVGAParser", "================ unzip error ================");
        com.opensource.svgaplayer.utils.log.d.c("SVGAParser", "error", e);
        SVGACache r1 = SVGACache.a;
        String r2 = r13.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r2, "cacheDir.absolutePath");
        r1.f(r2);
        r13.delete();
        throw e;
    }

    public static /* synthetic */ void a(SVGAParser r0, String r1, b r2, c r3) {
        o(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(String r0, b r1, z r2) {
        F(r0, r1, r2);
    }

    public static /* synthetic */ void c(SVGAParser r0, String r1, b r2, String r3, c r4) {
        x(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void d(b r0, Exception r1, String r2) {
        H(r0, r1, r2);
    }

    public static /* synthetic */ void e(String r0, byte[] r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void f(SVGAParser r0, InputStream r1, b r2, String r3, boolean r4, String r5, c r6) {
        r(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void g(String r0, String r1, SVGAParser r2, b r3, c r4) {
        u(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ SVGAParser h() {
        return h;
    }

    public static final /* synthetic */ AtomicInteger i() {
        return g;
    }

    public static final /* synthetic */ ExecutorService j() {
        return i;
    }

    public static final /* synthetic */ void k(SVGAParser r0, Exception r1, b r2, String r3) {
        r0.G(r1, r2, r3);
    }

    public static final /* synthetic */ void l(ExecutorService r0) {
        i = r0;
    }

    public static /* synthetic */ void n(SVGAParser r0, String r1, b r2, c r3, int r4, Object r5) {
        if (r5 != null) goto L9;
        if ((r4 & 4) == 0) goto L6;
        r3 = null;
    L6:
        r0.m(r1, r2, r3);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeFromAssets");
    }

    private static final void o(SVGAParser r8, String r9, b r10, c r11) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$name");
        Context r0 = r8.a;     // Catch: Exception -> L11
        if (r0 == null) goto L16;
        AssetManager r1 = r0.getAssets();     // Catch: Exception -> L11
        if (r1 == null) goto L17;
        InputStream r2 = r1.open(r9);     // Catch: Exception -> L11
        if (r2 == null) goto L18;
        r8.q(r2, SVGACache.a.c("file:///assets/" + r9), r10, true, r11, r9);     // Catch: Exception -> L11
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L11:
        e = move-exception;
        r8.G(e, r10, r9);
    }

    private final void p(String r13, b r14, String r15) {
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "================ decode " + r15 + " from cache ================");
        StringBuilder r0 = new StringBuilder();
        r0.append("decodeFromCacheKey called with cacheKey : ");
        r0.append(r13);
        com.opensource.svgaplayer.utils.log.d.a("SVGAParser", r0.toString());
        if (this.a != null) goto L66;
        com.opensource.svgaplayer.utils.log.d.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        return;
    L66:
        File r16 = SVGACache.a.b(r13);     // Catch: Exception -> L54
        File r1 = new File(r16, "movie.binary");     // Catch: Exception -> L54
        if (r1.isFile() == true) goto L11;
        r1 = null;
    L11:
        if (r1 != null) goto L62;
    L24:
        File r2 = new File(r16, "movie.spec");     // Catch: Exception -> L54
        if (r2.isFile() == true) goto L28;
        r2 = null;
    L28:
        if (r2 == null) goto L72;
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "spec change to entity");     // Catch: Exception -> L51
        FileInputStream r9 = new FileInputStream(r2);     // Catch: Exception -> L51
        ByteArrayOutputStream r10 = new ByteArrayOutputStream();     // Catch: Throwable -> L46
        byte[] r3 = new byte[2048];     // Catch: Throwable -> L41
    L33:
        int r5 = r9.read(r3, 0, 2048);     // Catch: Throwable -> L41
        if (r5 == (-1)) goto L35;
        r10.write(r3, 0, r5);     // Catch: Throwable -> L41
        goto L33
    L35:
        JSONObject r4 = new JSONObject(r10.toString());     // Catch: Throwable -> L41
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "spec change to entity success");     // Catch: Throwable -> L41
        E(new z(r4, r16, this.b, this.c, this.d), r14, r15);     // Catch: Throwable -> L41
        Unit r6 = Unit.a;     // Catch: Throwable -> L41
        kotlin.io.b.a(r10, null);     // Catch: Throwable -> L46
        kotlin.io.b.a(r9, null);     // Catch: Exception -> L51
        return;
    L41:
        th = move-exception;
        throw th;     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        kotlin.io.b.a(r10, th);     // Catch: Throwable -> L46
        throw th;     // Catch: Throwable -> L46
    L46:
        th = move-exception;
        throw th;     // Catch: Throwable -> L48
    L48:
        th = move-exception;
        kotlin.io.b.a(r9, th);     // Catch: Exception -> L51
        throw th;     // Catch: Exception -> L51
    L51:
        e = move-exception;
        com.opensource.svgaplayer.utils.log.d.c("SVGAParser", r15 + " movie.spec change to entity fail", e);     // Catch: Exception -> L54
        r16.delete();     // Catch: Exception -> L54
        r2.delete();     // Catch: Exception -> L54
        throw e;     // Catch: Exception -> L54
    L72:
        return;
    L62:
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "binary change to entity");     // Catch: Exception -> L21
        FileInputStream r11 = new FileInputStream(r1);     // Catch: Exception -> L21
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "binary change to entity success");     // Catch: Throwable -> L16
        MovieEntity r7 = MovieEntity.ADAPTER.decode(r11);     // Catch: Throwable -> L16
        Intrinsics.checkNotNullExpressionValue(r7, "ADAPTER.decode(it)");     // Catch: Throwable -> L16
        E(new z(r7, r16, this.b, this.c, this.d), r14, r15);     // Catch: Throwable -> L16
        Unit r8 = Unit.a;     // Catch: Throwable -> L16
        kotlin.io.b.a(r11, null);     // Catch: Exception -> L21
        goto L24
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        kotlin.io.b.a(r11, th);     // Catch: Exception -> L21
        throw th;     // Catch: Exception -> L21
    L21:
        e = move-exception;
        com.opensource.svgaplayer.utils.log.d.c("SVGAParser", "binary change to entity fail", e);     // Catch: Exception -> L54
        r16.delete();     // Catch: Exception -> L54
        r1.delete();     // Catch: Exception -> L54
        throw e;     // Catch: Exception -> L54
    L54:
        e = move-exception;
        G(e, r14, r15);
    }

    private static final void r(SVGAParser r9, InputStream r10, b r11, String r12, boolean r13, final String r14, c r15) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$inputStream");
        Intrinsics.checkNotNullParameter(r14, "$cacheKey");
        final byte[] r0 = r9.J(r10);     // Catch: Throwable -> L44 Exception -> L46
        Unit r1 = null;
        if (r0 != null) goto L6;
    L39:
        if (r1 != null) goto L41;
        r9.G(new Exception("readAsBytes(inputStream) cause exception"), r11, r12);     // Catch: Throwable -> L44 Exception -> L46
    L41:
        if (r13 == false) goto L43;
        r10.close();
    L43:
        String r16 = "SVGAParser";
        StringBuilder r17 = new StringBuilder();
    L51:
        r17.append("================ decode ");
        r17.append(r12);
        r17.append(" from input stream end ================");
        com.opensource.svgaplayer.utils.log.d.e(r16, r17.toString());
        return;
    L6:
        if (r9.I(r0) == false) goto L31;
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "decode from zip file");     // Catch: Throwable -> L44 Exception -> L46
        SVGACache r18 = SVGACache.a;     // Catch: Throwable -> L44 Exception -> L46
        if (r18.b(r14).exists() == true) goto L10;
    L11:
        Integer r2 = Integer.valueOf(v.a());     // Catch: Throwable -> L44 Exception -> L46
        monitor-enter(r2);     // Catch: Throwable -> L44 Exception -> L46
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L44 Exception -> L46
    L14:
        if (r18.b(r14).exists() == true) goto L24;
        v.c(true);     // Catch: Throwable -> L27
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "no cached, prepare to unzip");     // Catch: Throwable -> L27
        ByteArrayInputStream r19 = new ByteArrayInputStream(r0);     // Catch: Throwable -> L27
        r9.O(r19, r14);     // Catch: Throwable -> L19
        v.c(false);     // Catch: Throwable -> L19
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "unzip success");     // Catch: Throwable -> L19
        Unit r3 = Unit.a;     // Catch: Throwable -> L19
        kotlin.io.b.a(r19, null);     // Catch: Throwable -> L27
        goto L24
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        kotlin.io.b.a(r19, th);     // Catch: Throwable -> L27
        throw th;     // Catch: Throwable -> L27
    L24:
        Unit r110 = Unit.a;     // Catch: Throwable -> L27
        monitor-exit(r2);     // Catch: Throwable -> L44 Exception -> L46
    L26:
        r9.p(r14, r11, r12);     // Catch: Throwable -> L44 Exception -> L46
    L38:
        r1 = Unit.a;     // Catch: Throwable -> L44 Exception -> L46
        goto L39
    L10:
        if (v.b() == false) goto L26;
    L31:
        if (SVGACache.a.i() == true) goto L33;
        f.d().execute(new q(r14, r0));     // Catch: Throwable -> L44 Exception -> L46
    L33:
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "inflate start");     // Catch: Throwable -> L44 Exception -> L46
        byte[] r4 = r9.D(r0);     // Catch: Throwable -> L44 Exception -> L46
        if (r4 == null) goto L36;
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "inflate complete");     // Catch: Throwable -> L44 Exception -> L46
        MovieEntity r5 = MovieEntity.ADAPTER.decode(r4);     // Catch: Throwable -> L44 Exception -> L46
        Intrinsics.checkNotNullExpressionValue(r5, "ADAPTER.decode(it)");     // Catch: Throwable -> L44 Exception -> L46
        z r6 = new z(r5, new File(r14), r9.b, r9.c, r9.d);     // Catch: Throwable -> L44 Exception -> L46
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "SVGAVideoEntity prepare start");     // Catch: Throwable -> L44 Exception -> L46
        r9.y(r6, r11, r12, r15);     // Catch: Throwable -> L44 Exception -> L46
        r1 = Unit.a;     // Catch: Throwable -> L44 Exception -> L46
    L36:
        if (r1 != null) goto L38;
        r9.G(new Exception("inflate(bytes) cause exception"), r11, r12);     // Catch: Throwable -> L44 Exception -> L46
    L46:
        e = move-exception;
        r9.G(e, r11, r12);     // Catch: Throwable -> L44
        if (r13 == false) goto L50;
        r10.close();
    L50:
        r16 = "SVGAParser";
        r17 = new StringBuilder();
    L44:
        th = move-exception;
        if (r13 == false) goto L55;
        r10.close();
    L55:
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "================ decode " + r12 + " from input stream end ================");
        throw th;
    }

    private static final void s(String r2, byte[] r3) {
        Intrinsics.checkNotNullParameter(r2, "$cacheKey");
        Intrinsics.checkNotNullParameter(r3, "$bytes");
        File r4 = SVGACache.a.e(r2);
    L18:
        e = move-exception;
        com.opensource.svgaplayer.utils.log.d.c("SVGAParser", "create cache file fail.", e);
        r4.delete();
        return;
    L4:
        if ((!r4.exists()) == false) goto L6;
        File r0 = r4;
    L7:
        if (r0 == null) goto L9;
        r0.createNewFile();     // Catch: Exception -> L18
    L9:
        FileOutputStream r1 = new FileOutputStream(r4);     // Catch: Exception -> L18
        r1.write(r3);     // Catch: Throwable -> L13
        Unit r5 = Unit.a;     // Catch: Throwable -> L13
        kotlin.io.b.a(r1, null);     // Catch: Exception -> L18
        return;
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        kotlin.io.b.a(r1, th);     // Catch: Exception -> L18
        throw th;     // Catch: Exception -> L18
    L6:
        r0 = null;
        goto L7
    }

    private static final void u(String r17, String r18, SVGAParser r19, b r20, c r21) {
        Intrinsics.checkNotNullParameter(r18, "$cacheKey");
        Intrinsics.checkNotNullParameter(r19, "this$0");
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "================ decode " + r17 + " from svga cachel file to entity ================");     // Catch: Throwable -> L29 Exception -> L31
        FileInputStream r7 = new FileInputStream(SVGACache.a.e(r18));     // Catch: Throwable -> L29 Exception -> L31
        byte[] r8 = r19.J(r7);     // Catch: Throwable -> L22
        if (r8 != null) goto L7;
        Unit r0 = null;
    L17:
        if (r0 != null) goto L19;
        r19.G(new Exception("readAsBytes(inputStream) cause exception"), r20, r17);     // Catch: Throwable -> L22
    L19:
        Unit r1 = Unit.a;     // Catch: Throwable -> L22
        kotlin.io.b.a(r7, null);     // Catch: Throwable -> L29 Exception -> L31
        StringBuilder r2 = new StringBuilder();
    L34:
        r2.append("================ decode ");
        r2.append(r17);
        r2.append(" from svga cachel file to entity end ================");
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", r2.toString());
        return;
    L7:
        if (r19.I(r8) == false) goto L9;
        r19.p(r18, r20, r17);     // Catch: Throwable -> L22
    L15:
        r0 = Unit.a;     // Catch: Throwable -> L22
        goto L17
    L9:
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "inflate start");     // Catch: Throwable -> L22
        byte[] r9 = r19.D(r8);     // Catch: Throwable -> L22
        if (r9 == null) goto L12;
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "inflate complete");     // Catch: Throwable -> L22
        MovieEntity r10 = MovieEntity.ADAPTER.decode(r9);     // Catch: Throwable -> L22
        Intrinsics.checkNotNullExpressionValue(r10, "ADAPTER.decode(it)");     // Catch: Throwable -> L22
        z r11 = new z(r10, new File(r18), r19.b, r19.c, r19.d);     // Catch: Throwable -> L22
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "SVGAVideoEntity prepare start");     // Catch: Throwable -> L22
        r19.y(r11, r20, r17, r21);     // Catch: Throwable -> L22
        Unit r3 = Unit.a;     // Catch: Throwable -> L22
    L13:
        if (r3 != null) goto L15;
        r19.G(new Exception("inflate(bytes) cause exception"), r20, r17);     // Catch: Throwable -> L22
        goto L15
    L12:
        r3 = null;
    L22:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        kotlin.io.b.a(r7, th);     // Catch: Throwable -> L29 Exception -> L31
        throw th;     // Catch: Throwable -> L29 Exception -> L31
    L31:
        e = move-exception;
        r19.G(e, r20, r17);     // Catch: Throwable -> L29
        r2 = new StringBuilder();
    L29:
        th = move-exception;
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "================ decode " + r17 + " from svga cachel file to entity end ================");
        throw th;
    }

    public static /* synthetic */ Function0 w(SVGAParser r0, URL r1, b r2, c r3, int r4, Object r5) {
        if (r5 != null) goto L9;
        if ((r4 & 4) == 0) goto L7;
        r3 = null;
    L7:
        return r0.v(r1, r2, r3);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeFromURL");
    }

    private static final void x(SVGAParser r1, String r2, b r3, String r4, c r5) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$cacheKey");
        Intrinsics.checkNotNullParameter(r4, "$urlPath");
        if (SVGACache.a.i() == false) goto L5;
        r1.p(r2, r3, r4);
        return;
    L5:
        r1.t(r2, r3, r5, r4);
    }

    private final void z(File r4, String r5) {
        String r6 = new File(r5).getCanonicalPath();
        String r7 = r4.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(r7, "outputFileCanonicalPath");
        Intrinsics.checkNotNullExpressionValue(r6, "dstDirCanonicalPath");
        if (kotlin.text.h.P(r7, r6, false, 2, null) == false) goto L6;
        return;
    L6:
        throw new IOException("Found Zip Path Traversal Vulnerability with " + r6);
    }

    @NotNull
    public final FileDownloader A() {
        return this.e;
    }

    public final int B() {
        return this.c;
    }

    public final int C() {
        return this.b;
    }

    protected final void E(@NotNull final z r3, @Nullable final b r4, @Nullable final String r5) {
        Intrinsics.checkNotNullParameter(r3, "videoItem");
        new Handler(Looper.getMainLooper()).post(new p(r5, r4, r3));
    }

    public final void K(@NotNull FileDownloader r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void L(int r1, int r2) {
        this.b = r1;
        this.c = r2;
    }

    public final void M(@NotNull SVGAImageView r3) {
        Intrinsics.checkNotNullParameter(r3, "svgaImageView");
        int r1 = 0;
        if (r3.getMeasuredWidth() == 0) goto L6;
        int r0 = r3.getMeasuredWidth();
    L11:
        this.b = r0;
        if (r3.getMeasuredHeight() == 0) goto L15;
        r1 = r3.getMeasuredHeight();
    L19:
        this.c = r1;
        return;
    L15:
        if (r3.getLayoutParams() == null) goto L19;
        if (r3.getLayoutParams().height <= 0) goto L19;
        r1 = r3.getLayoutParams().height;
        goto L19
    L6:
        if (r3.getLayoutParams() != null) goto L8;
    L10:
        r0 = 0;
        goto L11
    L8:
        if (r3.getLayoutParams().width <= 0) goto L10;
        r0 = r3.getLayoutParams().width;
        goto L11
    }

    public final void N(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "uri");
        this.d = r2;
    }

    public final void m(@NotNull final String r4, @Nullable final b r5, @Nullable final c r6) {
        Intrinsics.checkNotNullParameter(r4, "name");
        if (this.a != null) goto L6;
        com.opensource.svgaplayer.utils.log.d.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        return;
    L6:
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "================ decode " + r4 + " from assets ================");
        f.d().execute(new m(this, r4, r5, r6));
    }

    public final void q(@NotNull final InputStream r12, @NotNull final String r13, @Nullable final b r14, final boolean r15, @Nullable final c r16, @Nullable final String r17) {
        Intrinsics.checkNotNullParameter(r12, "inputStream");
        Intrinsics.checkNotNullParameter(r13, "cacheKey");
        if (this.a != null) goto L6;
        com.opensource.svgaplayer.utils.log.d.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        return;
    L6:
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "================ decode " + r17 + " from input stream ================");
        f.d().execute(new n(this, r12, r14, r17, r15, r13, r16));
    }

    public final void t(@NotNull final String r9, @Nullable final b r10, @Nullable final c r11, @Nullable final String r12) {
        Intrinsics.checkNotNullParameter(r9, "cacheKey");
        f.d().execute(new s(r12, r9, this, r10, r11));
    }

    @Nullable
    public final Function0<Unit> v(@NotNull final URL r10, @Nullable final b r11, @Nullable final c r12) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.URL);
        if (this.a != null) goto L6;
        com.opensource.svgaplayer.utils.log.d.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        return null;
    L6:
        final String r0 = r10.toString();
        Intrinsics.checkNotNullExpressionValue(r0, "url.toString()");
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "================ decode from url: " + r0 + " ================");
        SVGACache r3 = SVGACache.a;
        final String r5 = r3.d(r10);
        if (r3.h(r5) == false) goto L10;
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "this url cached");
        f.d().execute(new l(this, r5, r11, r0, r12));
        return null;
    L10:
        com.opensource.svgaplayer.utils.log.d.e("SVGAParser", "no cached, prepare to download");
        return this.e.b(r10, new SVGAParser$decodeFromURL$2(this, r5, r11, r12, r0), new SVGAParser$decodeFromURL$3(r10, this, r11, r0));
    }

    protected void y(@NotNull final z r2, @Nullable final b r3, @Nullable final String r4, @Nullable c r5) {
        Intrinsics.checkNotNullParameter(r2, "videoItem");
        r2.G(new SVGAParser$doVideoEntityPrepare$1(this, r2, r3, r4), r5);
    }
}
