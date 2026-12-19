package com.hiyo.netquality.diagno.model.resource.connect;

import android.net.Network;
import androidx.annotation.Keep;
import com.hiyo.grace.e0;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import com.hiyo.netquality.diagno.tester.a;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class ConnectTester implements a<Result> {
    private boolean a;
    private int b;

    @Nullable
    private Network c;
    private int d;

    @Keep
    @Metadata
    public static final class Result extends BaseTestResult {
        private final long avgConnectTime;
        private final int timeoutTime;
        private final long useTime;

        public Result(boolean r1, long r2, long r4, int r6) {
            super(r1);
            this.avgConnectTime = r2;
            this.useTime = r4;
            this.timeoutTime = r6;
        }

        public final long getAvgConnectTime() {
            return this.avgConnectTime;
        }

        public final int getTimeoutTime() {
            return this.timeoutTime;
        }

        public final long getUseTime() {
            return this.useTime;
        }
    }

    public ConnectTester() {
        this.a = true;
        this.b = 3;
    }

    private final long b(InetAddress r13) {
        int r0 = this.b;
        int r3 = 4000;
        int r4 = 0;
        long r5 = 0;
    L3:
        if (r4 >= r0) goto L9;
        long r7 = d(r13, r3);
        if (r7 != (-1)) goto L7;
        r3 = r3 + 4000;
    L8:
        r4 = r4 + 1;
        goto L3
    L7:
        r5 = r5 + r7;
        goto L8
    L9:
        int r14 = this.b;
        if ((r14 - r3) != 0) goto L13;
        return 0;
    L13:
        return r5 / ((long) r14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9 */
    private final long d(InetAddress r9, int r10) {
        ?? r2 = 0;
        Unit r3 = null;
        Unit r4 = null;
        Socket r5 = new Socket();     // Catch: Throwable -> L18 IOException -> L20 SocketTimeoutException -> L29
        Network r6 = this.c;     // Catch: IOException -> L48 SocketTimeoutException -> L49 Throwable -> L39
        if (r6 == null) goto L8;
        r6.bindSocket(r5);     // Catch: IOException -> L48 SocketTimeoutException -> L49 Throwable -> L39
    L8:
        if (this.a == false) goto L10;
        int r7 = 443;
    L11:
        long r8 = System.currentTimeMillis();     // Catch: IOException -> L48 SocketTimeoutException -> L49 Throwable -> L39
        r5.connect(new InetSocketAddress(r9, r7), r10);     // Catch: IOException -> L48 SocketTimeoutException -> L49 Throwable -> L39
        long r11 = System.currentTimeMillis() - r8;
        kotlin.Result.a r0 = kotlin.Result.Companion;     // Catch: Throwable -> L15
        r5.close();     // Catch: Throwable -> L15
        kotlin.Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L15
    L17:
        return r11;
    L15:
        th = move-exception;
        kotlin.Result.a r1 = kotlin.Result.Companion;
        kotlin.Result.m826constructorimpl(n.a(th));
        goto L17
    L10:
        r7 = 80;
    L30:
        this.d++;     // Catch: Throwable -> L39
        kotlin.Result.a r12 = kotlin.Result.Companion;     // Catch: Throwable -> L36
        if (r5 == null) goto L34;
        r5.close();     // Catch: Throwable -> L36
        r3 = Unit.a;     // Catch: Throwable -> L36
    L34:
        kotlin.Result.m826constructorimpl(r3);     // Catch: Throwable -> L36
    L38:
        return -1;
    L36:
        th = move-exception;
        kotlin.Result.a r13 = kotlin.Result.Companion;
        kotlin.Result.m826constructorimpl(n.a(th));
    L50:
        kotlin.Result.a r14 = kotlin.Result.Companion;     // Catch: Throwable -> L26
        if (r5 == null) goto L24;
        r5.close();     // Catch: Throwable -> L26
        r4 = Unit.a;     // Catch: Throwable -> L26
    L24:
        kotlin.Result.m826constructorimpl(r4);     // Catch: Throwable -> L26
    L28:
        return -1;
    L26:
        th = move-exception;
        kotlin.Result.a r15 = kotlin.Result.Companion;
        kotlin.Result.m826constructorimpl(n.a(th));
        goto L28
    L39:
        th = th;
    L54:
        kotlin.Result.a r16 = kotlin.Result.Companion;     // Catch: Throwable -> L45
        if (0 == 0) goto L43;
        r2.close();     // Catch: Throwable -> L45
        r2 = Unit.a;     // Catch: Throwable -> L45
    L43:
        kotlin.Result.m826constructorimpl(r2);     // Catch: Throwable -> L45
    L47:
        throw th;
    L45:
        th = move-exception;
        kotlin.Result.a r17 = kotlin.Result.Companion;
        kotlin.Result.m826constructorimpl(n.a(th));
    L29:
        r5 = null;
    L20:
        r5 = null;
    L18:
        th = th;
        goto L54
    }

    @NotNull
    public Result a(@NotNull String r19) {
        Intrinsics.checkNotNullParameter(r19, "host");
        long r2 = System.currentTimeMillis();     // Catch: Throwable -> L17
        List<InetAddress> r1 = e0.a.n(r19);     // Catch: Throwable -> L17
        if (r1 == null) goto L16;
        InetAddress r3 = (InetAddress) r.j0(r1);     // Catch: Throwable -> L17
        if (r3 == null) goto L16;
        long r6 = b(r3);     // Catch: Throwable -> L17
        long r8 = System.currentTimeMillis() - r2;     // Catch: Throwable -> L17
        int r10 = this.d;     // Catch: Throwable -> L17
        if (r10 != this.b) goto L12;
    L10:
        boolean r5 = false;
    L20:
        return new Result(r5, r6, r8, r10);
    L12:
        if (r6 <= 0) goto L10;
        r5 = true;
    L16:
        return new Result(false, -1, -1, this.d);
    L18:
        return new Result(false, -1, -1, this.d);
    }

    public final void c(@Nullable Network r1) {
        this.c = r1;
    }

    @Override // com.hiyo.netquality.diagno.tester.a
    public /* bridge */ /* synthetic */ BaseTestResult executeTest(String r1) {
        return a(r1);
    }
}
