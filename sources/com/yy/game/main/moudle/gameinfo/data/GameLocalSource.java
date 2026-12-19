package com.yy.game.main.moudle.gameinfo.data;

import android.annotation.SuppressLint;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.rec.srv.home.GameItemStatic;
import net.ihago.rec.srv.home.GetGameStaticsRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class GameLocalSource {

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;
    private volatile GetGameStaticsRes d;

    @NotNull
    private final Object e;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ GameLocalSource a;
        final /* synthetic */ GetGameStaticsRes b;

        public a(GameLocalSource r1, GetGameStaticsRes r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            File r0 = new File(GameLocalSource.b(this.a));     // Catch: Exception -> L15
            if (r0.exists() == true) goto L5;
            r0.mkdirs();     // Catch: Exception -> L15
        L5:
            File r1 = new File(GameLocalSource.b(this.a) + File.separator + GameLocalSource.a(this.a));     // Catch: Exception -> L15
            w1.B(r1);     // Catch: Exception -> L15
            GZIPOutputStream r2 = new GZIPOutputStream(new FileOutputStream(r1), 4096);     // Catch: Exception -> L15
            this.b.encode(r2);     // Catch: Throwable -> L10
            r2.flush();     // Catch: Throwable -> L10
            r2.close();     // Catch: Throwable -> L10
            Unit r3 = Unit.a;     // Catch: Throwable -> L10
            kotlin.io.b.a(r2, null);     // Catch: Exception -> L15
            return;
        L10:
            th = move-exception;
            throw th;     // Catch: Throwable -> L12
        L12:
            th = move-exception;
            kotlin.io.b.a(r2, th);     // Catch: Exception -> L15
            throw th;     // Catch: Exception -> L15
        L15:
            e = move-exception;
            m.e("FTHomePage.Data.GameLocalSource", e);
        }
    }

    public GameLocalSource() {
        this.a = k.b(GameLocalSource$filePath$2.INSTANCE);
        this.b = k.b(GameLocalSource$fileName$2.INSTANCE);
        this.c = k.b(GameLocalSource$assetFileName$2.INSTANCE);
        this.e = new Object();
    }

    public static final /* synthetic */ String a(GameLocalSource r0) {
        return r0.d();
    }

    public static final /* synthetic */ String b(GameLocalSource r0) {
        return r0.e();
    }

    private final String d() {
        return (String) this.b.getValue();
    }

    private final String e() {
        return (String) this.a.getValue();
    }

    public final void c() {
        w1.C(new File(e() + File.separator + d()));
    }

    @WorkerThread
    @NotNull
    public final GetGameStaticsRes f() {
        Object r0 = this.e;
        monitor-enter(r0);
        GetGameStaticsRes r2 = null;
        if (this.d != null) goto L27;
        m.l("FTHomePage.Data.GameLocalSource", "readData", new Object[0]);     // Catch: Throwable -> L34
        File r1 = new File(e() + File.separator + d());     // Catch: Throwable -> L34
        GetGameStaticsRes r3 = new GetGameStaticsRes.Builder().build();     // Catch: Throwable -> L34
        Intrinsics.checkNotNullExpressionValue(r3, "Builder().build()");     // Catch: Throwable -> L34
        this.d = r3;     // Catch: Throwable -> L34
        if (r1.exists() == true) goto L44;
    L26:
        m.l("FTHomePage.Data.GameLocalSource", "readData finished", new Object[0]);     // Catch: Throwable -> L34
        goto L27
    L44:
        System.nanoTime();     // Catch: Exception -> L20 Throwable -> L34
        GZIPInputStream r4 = new GZIPInputStream(new FileInputStream(r1), 4096);     // Catch: Exception -> L20 Throwable -> L34
        byte[] r5 = kotlin.io.a.c(r4);     // Catch: Throwable -> L15
        r4.close();     // Catch: Throwable -> L15
        if (kotlin.collections.j.W(r5) == true) goto L12;
        GetGameStaticsRes r6 = GetGameStaticsRes.ADAPTER.decode(r5);     // Catch: Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r6, "ADAPTER.decode(cache)");     // Catch: Throwable -> L15
        this.d = r6;     // Catch: Throwable -> L15
    L12:
        Unit r7 = Unit.a;     // Catch: Throwable -> L15
        kotlin.io.b.a(r4, null);     // Catch: Exception -> L20 Throwable -> L34
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        kotlin.io.b.a(r4, th);     // Catch: Exception -> L20 Throwable -> L34
        throw th;     // Catch: Exception -> L20 Throwable -> L34
    L20:
        e = move-exception;
        m.c("FTHomePage.Data.GameLocalSource", "readData error", e, new Object[0]);     // Catch: Throwable -> L34
        w1.B(new File(e() + File.separator + d()));     // Catch: Exception -> L24 Throwable -> L34
    L24:
        e = move-exception;
        m.e("FTHomePage.Data.GameLocalSource", e);     // Catch: Throwable -> L34
    L27:
        GetGameStaticsRes r8 = this.d;     // Catch: Throwable -> L34
        if (r8 != null) goto L31;
        Intrinsics.x("cacheResponse");     // Catch: Throwable -> L34
    L32:
        monitor-exit(r0);
        return r2;
    L31:
        r2 = r8;
    L34:
        th = move-exception;
        throw th;
    }

    public final void g(@NotNull GetGameStaticsRes r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        GetGameStaticsRes r0 = this.d;
        if (r0 != null) goto L6;
        Intrinsics.x("cacheResponse");
        r0 = null;
    L6:
        if (Intrinsics.c(r0, r6) == true) goto L32;
        List<GameItemStatic> r1 = r6.GStatics;
        Intrinsics.checkNotNullExpressionValue(r1, "data.GStatics");
        if ((!r1.isEmpty()) == false) goto L33;
        m.l("FTHomePage.Data.GameLocalSource", "saveData: " + r6.GStatics.size(), new Object[0]);
        this.d = r6;
        if (u.O() == false) goto L27;
        u.S(new a(this, r6));
        return;
    L27:
        File r2 = new File(b(this));     // Catch: Exception -> L24
        if (r2.exists() == true) goto L15;
        r2.mkdirs();     // Catch: Exception -> L24
    L15:
        File r3 = new File(b(this) + File.separator + a(this));     // Catch: Exception -> L24
        w1.B(r3);     // Catch: Exception -> L24
        GZIPOutputStream r4 = new GZIPOutputStream(new FileOutputStream(r3), 4096);     // Catch: Exception -> L24
        r6.encode(r4);     // Catch: Throwable -> L19
        r4.flush();     // Catch: Throwable -> L19
        r4.close();     // Catch: Throwable -> L19
        Unit r7 = Unit.a;     // Catch: Throwable -> L19
        kotlin.io.b.a(r4, null);     // Catch: Exception -> L24
        return;
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        kotlin.io.b.a(r4, th);     // Catch: Exception -> L24
        throw th;     // Catch: Exception -> L24
    L24:
        e = move-exception;
        m.e("FTHomePage.Data.GameLocalSource", e);
        return;
    L33:
        return;
    }
}
