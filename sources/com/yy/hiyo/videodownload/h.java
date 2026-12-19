package com.yy.hiyo.videodownload;

import com.hiyo.grace.Request;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.d0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.transvod.net.NetRequest;
import com.yy.transvod.net.NetRequestClient;
import com.yy.transvod.net.NetRequestHandler;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class h implements NetRequestClient {

    @NotNull
    public static final a j = null;

    @Nullable
    private final com.yy.hiyo.videodownload.a a;

    @Nullable
    private NetRequest b;
    private long c;
    private long d;
    private long e;
    private long f;
    private final long g;
    private boolean h;

    @Nullable
    private com.hiyo.grace.g<s1> i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends Request.a<s1> {
        b() {
        }
    }

    static {
        j = new a(null);
    }

    public h(@Nullable com.yy.hiyo.videodownload.a r3) {
        this.a = r3;
        this.e = -1;
    }

    public static /* synthetic */ void a(h r0, long r1, NetRequest r3) {
        f(r0, r1, r3);
    }

    private final void b(long r9, NetRequest r11) {
        Request.a<s1> r2 = new b().url(g()).group(BizScenc.VIDEO).get();     // Catch: Throwable -> L73 Exception -> L75
        NetRequest r3 = this.b;     // Catch: Throwable -> L73 Exception -> L75
        Intrinsics.e(r3);     // Catch: Throwable -> L73 Exception -> L75
        if (r3.bStreamMode == false) goto L7;
        r2.addHeader("Accept", "text/xml,application/xml,application/xhtml+xml,text/html;q=0.9,text/plain;q=0.8,video/x-mng,image/png,image/jpeg,image/gif;q=0.2,*/*;q=0.1");     // Catch: Throwable -> L73 Exception -> L75
        r2.addHeader("Accept-Language", "en-us,en;q=0.5");     // Catch: Throwable -> L73 Exception -> L75
        r2.addHeader("Accept-Charset", "ISO-8859-1,utf-8;q=0.7,*;q=0.7");     // Catch: Throwable -> L73 Exception -> L75
    L7:
        if (r11.rangeEnd <= 0) goto L9;
        StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L73 Exception -> L75
        r4.append("bytes=");     // Catch: Throwable -> L73 Exception -> L75
        r4.append(r11.rangeStart);     // Catch: Throwable -> L73 Exception -> L75
        r4.append('-');     // Catch: Throwable -> L73 Exception -> L75
        NetRequest r12 = this.b;     // Catch: Throwable -> L73 Exception -> L75
        Intrinsics.e(r12);     // Catch: Throwable -> L73 Exception -> L75
        r4.append(r12.rangeEnd);     // Catch: Throwable -> L73 Exception -> L75
        r2.addHeader("Range", r4.toString());     // Catch: Throwable -> L73 Exception -> L75
    L9:
        com.hiyo.grace.g<s1> r13 = com.yy.base.okhttp.g.r().S(r2.build());     // Catch: Throwable -> L73 Exception -> L75
        this.i = r13;     // Catch: Throwable -> L73 Exception -> L75
        String r5 = null;
        if (r13 == null) goto L13;
        r1<s1> r14 = r13.execute();     // Catch: Throwable -> L73 Exception -> L75
    L14:
        String r6 = "";
        if (r14 != null) goto L96;
    L21:
        this.e = p1.Q(r5, -1);     // Catch: Exception -> L19 Throwable -> L73
        if (r14 == null) goto L32;
        com.hiyo.grace.a r7 = r14.j();     // Catch: Exception -> L19 Throwable -> L73
        if (r7 == null) goto L32;
        String r8 = r7.e("Content-Range");     // Catch: Exception -> L19 Throwable -> L73
        if (r8 == null) goto L32;
        r6 = r8;
    L19:
        e = move-exception;
        if (com.yy.base.g.f == false) goto L32;
        e.printStackTrace();     // Catch: Throwable -> L73 Exception -> L75
    L32:
        if (r14 == null) goto L34;
        int r1 = r14.e();     // Catch: Throwable -> L73 Exception -> L75
    L36:
        if (200 <= r1) goto L38;
    L40:
        boolean r10 = false;
    L41:
        if (r10 == false) goto L66;
        int r15 = (int) (System.currentTimeMillis() - this.g);     // Catch: Throwable -> L73 Exception -> L75
        NetRequestHandler.onNetStatIntValue(this.c, 15, r15);     // Catch: Throwable -> L73 Exception -> L75
        NetRequestHandler.onNetStatIntValue(this.c, 35, r15);     // Catch: Throwable -> L73 Exception -> L75
        e(r6);     // Catch: Throwable -> L73 Exception -> L75
        if (r14 == null) goto L59;
        s1 r16 = r14.c();     // Catch: Throwable -> L73 Exception -> L75
        if (r16 == null) goto L59;
        com.hiyo.grace.common.d r17 = r16.a();     // Catch: Throwable -> L73 Exception -> L75
        if (r17 == null) goto L59;
        InputStream r18 = d0.a(r17);     // Catch: Throwable -> L73 Exception -> L75
        if (r18 == null) goto L59;
        c(r18);     // Catch: Throwable -> L73 Exception -> L75
        com.hiyo.grace.g<s1> r19 = this.i;
        if (r19 == null) goto L55;
        r19.disconnect();
    L55:
        com.yy.hiyo.videodownload.a r110 = this.a;
        if (r110 == null) goto L100;
        r110.a(r9);
        return;
    L100:
        return;
    L59:
        com.hiyo.grace.g<s1> r111 = this.i;
        if (r111 == null) goto L62;
        r111.disconnect();
    L62:
        com.yy.hiyo.videodownload.a r112 = this.a;
        if (r112 == null) goto L101;
        r112.a(r9);
        return;
    L101:
        return;
    L66:
        d(r1);     // Catch: Throwable -> L73 Exception -> L75
        com.hiyo.grace.g<s1> r113 = this.i;
        if (r113 == null) goto L70;
        r113.disconnect();
    L70:
        com.yy.hiyo.videodownload.a r114 = this.a;
        if (r114 == null) goto L88;
    L72:
        r114.a(r9);
        return;
    L88:
        return;
    L38:
        if (r1 >= 301) goto L40;
        r10 = true;
        goto L41
    L34:
        r1 = -1;
        goto L36
    L96:
        com.hiyo.grace.a r20 = r14.j();     // Catch: Exception -> L19 Throwable -> L73
        if (r20 == null) goto L21;
        r5 = r20.e("Content-Length");     // Catch: Exception -> L19 Throwable -> L73
        goto L21
    L13:
        r14 = null;
    L75:
        e = move-exception;
        if (com.yy.base.g.f == false) goto L79;
        e.printStackTrace();     // Catch: Throwable -> L73
    L79:
        m.d("videodownload", "e:" + e, new Object[0]);     // Catch: Throwable -> L73
        if (this.h == true) goto L82;
        d(31);     // Catch: Throwable -> L73
    L82:
        com.hiyo.grace.g<s1> r115 = this.i;
        if (r115 == null) goto L85;
        r115.disconnect();
    L85:
        r114 = this.a;
        if (r114 != null) goto L72;
        return;
    L73:
        th = move-exception;
        com.hiyo.grace.g<s1> r0 = this.i;
        if (r0 == null) goto L92;
        r0.disconnect();
    L92:
        com.yy.hiyo.videodownload.a r21 = this.a;
        if (r21 == null) goto L95;
        r21.a(r9);
    L95:
        throw th;
    }

    private final void c(InputStream r8) {
        byte[] r1 = new byte[Segment.SIZE];     // Catch: Throwable -> L19
        ByteBuffer r0 = ByteBuffer.allocateDirect(Segment.SIZE);     // Catch: Throwable -> L19
    L5:
        if (this.h == true) goto L13;
        int r2 = r8.read(r1);     // Catch: Throwable -> L19
        if (r2 == (-1)) goto L13;
        this.d += (long) r2;     // Catch: Throwable -> L19
        r0.put(r1, 0, r2);     // Catch: Throwable -> L19
        r0.flip();     // Catch: Throwable -> L19
        NetRequest r3 = this.b;     // Catch: Throwable -> L19
        Intrinsics.e(r3);     // Catch: Throwable -> L19
        if (r3.bStreamMode == false) goto L11;
        NetRequestHandler.onNetDataStream(this.c, this.f, r0);     // Catch: Throwable -> L19
    L12:
        r0.clear();     // Catch: Throwable -> L19
        goto L5
    L11:
        NetRequestHandler.onNetData(this.c, r0);     // Catch: Throwable -> L19
    L13:
        NetRequestHandler.onNetStatIntValue(this.c, 47, (int) (System.currentTimeMillis() - this.g));     // Catch: Throwable -> L19
        NetRequestHandler.onNetComplete(this.c, CrashConfig.DEFAULT_MAX_NO_OF_LINES);     // Catch: Throwable -> L19
        Result.a r4 = Result.Companion;     // Catch: Throwable -> L16
        r8.close();     // Catch: Throwable -> L16
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        Result.a r5 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        return;
    L19:
        th = move-exception;
        Result.a r6 = Result.Companion;     // Catch: Throwable -> L22
        r8.close();     // Catch: Throwable -> L22
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L22
    L24:
        throw th;
    L22:
        th = move-exception;
        Result.a r7 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        goto L24
    }

    private final void d(int r5) {
        com.hiyo.grace.g<s1> r0 = this.i;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        NetRequest r1 = this.b;
        Intrinsics.e(r1);
        if (r1.bStreamMode == false) goto L8;
        NetRequestHandler.onNetErrorStream(this.c, this.f, r5);
        return;
    L8:
        NetRequestHandler.onNetError(this.c, r5);
    }

    private final void e(String r13) {
        NetRequest r0 = this.b;
        Intrinsics.e(r0);
        if (r0.rangeEnd > 0) goto L5;
    L10:
        long r1 = -1;
    L11:
        NetRequest r14 = this.b;
        Intrinsics.e(r14);
        if (r14.rangeEnd > 0) goto L14;
    L15:
        NetRequest r15 = this.b;
        Intrinsics.e(r15);
        if (r15.rangeEnd < 0) goto L18;
    L21:
        NetRequest r16 = this.b;
        Intrinsics.e(r16);
        if (r16.bStreamMode == false) goto L27;
        long r2 = i.a();
        this.f = r2;
        NetRequestHandler.onStreamCreate(this.c, r2);
        return;
    L27:
        return;
    L18:
        if (r1 != (-1)) goto L20;
        r1 = this.e;
    L20:
        NetRequestHandler.onNetFileLength(this.c, r1);
        goto L21
    L14:
        if (r1 != (-1)) goto L18;
    L5:
        if (p1.G(r13) == false) goto L10;
        r1 = Long.parseLong(((String[]) kotlin.text.h.J0(r13, new String[]{"/"}, false, 0, 6, null).toArray(new String[0]))[1]);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    private static final void f(h r1, long r2, NetRequest r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$req");
        r1.b(r2, r4);
    }

    private final String g() {
        NetRequest r0 = this.b;
        Intrinsics.e(r0);
        String r1 = r0.url;
        Intrinsics.checkNotNullExpressionValue(r1, "mRequest!!.url");
        if (kotlin.text.h.U(r1, "?d_", false, 2, null) == false) goto L5;
        NetRequest r2 = this.b;
        Intrinsics.e(r2);
        String r3 = r2.url;
        Intrinsics.checkNotNullExpressionValue(r3, "mRequest!!.url");
        NetRequest r4 = this.b;
        Intrinsics.e(r4);
        String r5 = r4.url;
        Intrinsics.checkNotNullExpressionValue(r5, "mRequest!!.url");
        String r6 = r3.substring(0, kotlin.text.h.h0(r5, "?", 0, false, 6, null));
        String r7 = "this as java.lang.String…ing(startIndex, endIndex)";
    L6:
        Intrinsics.checkNotNullExpressionValue(r6, r7);
        return r6;
    L5:
        NetRequest r8 = this.b;
        Intrinsics.e(r8);
        r6 = r8.url;
        r7 = "{\n            mRequest!!.url\n        }";
        goto L6
    }

    @Override // com.yy.transvod.net.NetRequestClient
    public void onSendRequest(final long r3, @NotNull final NetRequest r5) {
        Intrinsics.checkNotNullParameter(r5, HiAnalyticsConstant.Direction.REQUEST);
        this.b = r5;
        this.c = r3;
        com.yy.base.okhttp.g.q().execute(new g(this, r3, r5));
    }

    @Override // com.yy.transvod.net.NetRequestClient
    public void onStopRequest(long r4) {
        NetRequest r5 = this.b;
        Intrinsics.e(r5);
        if (r5.bStreamMode == true) goto L8;
        long r6 = this.d;
        if (r6 == 0) goto L8;
        if (r6 < this.e) goto L8;
        return;
    L8:
        this.h = true;
        com.hiyo.grace.g<s1> r7 = this.i;
        if (r7 == null) goto L13;
        r7.cancel();
        return;
    }
}
