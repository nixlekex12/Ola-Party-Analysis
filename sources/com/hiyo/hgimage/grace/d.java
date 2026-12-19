package com.hiyo.hgimage.grace;

import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.model.g;
import com.hiyo.grace.Request;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.r1;
import com.hiyo.grace.v1;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.hiyo.hgimage.glide.j;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements com.bumptech.glide.load.data.d<InputStream> {

    @NotNull
    private static final b d = null;

    @NotNull
    private static final a f = null;

    @NotNull
    private final g a;

    @NotNull
    private final com.hiyo.hgimage.grace.c b;

    @Nullable
    private com.hiyo.grace.g<byte[]> c;

    public static final class a extends com.hiyo.grace.components.b {
        a() {
        }

        @Override // com.hiyo.grace.components.b, com.hiyo.grace.v1
        @Nullable
        public String getBackUpUrl(@Nullable String r1, @Nullable Request.c r2) {
            return null;
        }

        @Override // com.hiyo.grace.components.b, com.hiyo.grace.v1
        public int retryTimes() {
            return 2;
        }

        @Override // com.hiyo.grace.components.b, com.hiyo.grace.v1
        public boolean useBackupHostInLastRetry() {
            return true;
        }
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c extends com.hiyo.grace.singlerequest.strategy.a {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.singlerequest.strategy.a, com.hiyo.grace.singlerequest.strategy.b
        public int a() {
            com.hiyo.hgimage.grace.c.a r0 = d.d(this.a).a();
            if (r0 != null) goto L7;
            return 30;
        L7:
            return r0.a();
        }

        @Override // com.hiyo.grace.singlerequest.strategy.a, com.hiyo.grace.singlerequest.strategy.b
        @NotNull
        public <T> String b(@NotNull Request<T> r2) {
            Intrinsics.checkNotNullParameter(r2, "request");
            return r2.M().toString();
        }

        @Override // com.hiyo.grace.singlerequest.strategy.a, com.hiyo.grace.singlerequest.strategy.b
        public long c(@NotNull Request<?> r1, @Nullable r1<?> r2) {
            Intrinsics.checkNotNullParameter(r1, "request");
            com.hiyo.hgimage.grace.c.a r3 = d.d(this.a).a();
            if (r3 != null) goto L7;
            return 2000;
        L7:
            return r3.b(r1.M().toString());
        }

        @Override // com.hiyo.grace.singlerequest.strategy.a, com.hiyo.grace.singlerequest.strategy.b
        public boolean d() {
            com.hiyo.hgimage.grace.c.a r0 = d.d(this.a).a();
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.isEnabled() != true) goto L7;
            return true;
        }
    }

    /* JADX INFO: renamed from: com.hiyo.hgimage.grace.d$d, reason: collision with other inner class name */
    public static final class C0502d extends Request.a<byte[]> {
        C0502d() {
        }
    }

    static {
        d = new b(null);
        f = new a();
    }

    public d(@NotNull g r2, @NotNull com.hiyo.hgimage.grace.c r3) {
        Intrinsics.checkNotNullParameter(r2, "mGlideUrl");
        Intrinsics.checkNotNullParameter(r3, "graceContext");
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ com.hiyo.hgimage.grace.c d(d r0) {
        return r0.b;
    }

    private final void e(com.bumptech.glide.load.data.d.a<? super InputStream> r5) {
        String r1 = this.a.h();
        Intrinsics.checkNotNullExpressionValue(r1, "requestUrl");     // Catch: Throwable -> L15
        Request.a<byte[]> r2 = h(r1).group(BizScenc.IMAGELOADER);     // Catch: Throwable -> L15
        v1 r3 = this.b.c();     // Catch: Throwable -> L15
        if (r3 == null) goto L6;
    L5:
        r2.retryStrategy(r3);     // Catch: Throwable -> L15
        r2.uniqueRequestStrategy(f());     // Catch: Throwable -> L15
        Request<byte[]> r4 = r2.build();     // Catch: Throwable -> L15
        com.hiyo.grace.g<byte[]> r6 = this.b.b().S(r4);     // Catch: Throwable -> L15
        this.c = r6;     // Catch: Throwable -> L15
        if (r6 == null) goto L12;
        r1<byte[]> r7 = r6.execute();     // Catch: Throwable -> L15
        if (r7 == null) goto L12;
        byte[] r8 = r7.c();     // Catch: Throwable -> L15
    L13:
        r5.d(new ByteArrayInputStream(r8));     // Catch: Throwable -> L15
        return;
    L12:
        r8 = null;
        goto L13
    L6:
        r3 = f;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        Intrinsics.checkNotNullExpressionValue(r1, "requestUrl");
        g(th, r5, r1, this.c);
    }

    private final c f() {
        return new c(this);
    }

    private final void g(Throwable r4, com.bumptech.glide.load.data.d.a<? super InputStream> r5, String r6, com.hiyo.grace.g<?> r7) {
        j r0 = RuntimeContextKt.e();
        if (r0 == null) goto L9;
        StringBuilder r1 = new StringBuilder();
        r1.append("is cancel: ");
        if (r7 == null) goto L7;
        Boolean r2 = Boolean.valueOf(r7.isCanceled());
    L8:
        r1.append(r2);
        r1.append(", load Error url: ");
        r1.append(r6);
        r0.error("ImageLoader", r1.toString(), r4);
        goto L9
    L7:
        r2 = null;
    L9:
        boolean r8 = true;
        if (r7 != null) goto L12;
    L14:
        r8 = false;
    L15:
        if (r8 == false) goto L17;
    L21:
        if (r7 == null) goto L24;
        r7.disconnect();
        return;
    L24:
        return;
    L17:
        if ((r4 instanceof Exception) == false) goto L19;
        Exception r9 = (Exception) r4;
    L20:
        r5.onLoadFailed(r9);
        goto L21
    L19:
        r9 = new IOException(r4.getMessage(), r4);
        goto L20
    L12:
        if (r7.isCanceled() != true) goto L14;
        goto L14
    }

    private final Request.a<byte[]> h(String r10) {
        Request.a<byte[]> r11 = new C0502d().url(r10);
        Iterator<Map.Entry<String, String>> r0 = this.a.e().entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L15;
        Map.Entry<String, String> r1 = r0.next();
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.collections.Map.Entry<*, *>");
        Map.Entry<String, String> r2 = r1;
        String r3 = r2.getKey();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.String");
        String r4 = r3;
        String r5 = r2.getValue();
        if (TextUtils.isEmpty(r4) == true) goto L4;
        if (r5 == null) goto L4;
        if (Intrinsics.c(r4, "User-Agent") == false) goto L12;
        r5 = h.I(r5, 12288, ' ', false, 4, null);
    L12:
        if (Intrinsics.c(r4, "X-Auth-Token") == true) goto L13;
        r11.addHeader(r4, r5);
        goto L4
    L13:
        r11.addHeader(r4, "");
        goto L4
    L15:
        return r11;
    }

    @Override // com.bumptech.glide.load.data.d
    @NotNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        com.hiyo.grace.g<byte[]> r0 = this.c;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        com.hiyo.grace.g<byte[]> r1 = this.c;
        if (r1 == null) goto L9;
        r1.disconnect();
        return;
    }

    @Override // com.bumptech.glide.load.data.d
    public void c(@NotNull Priority r2, @NotNull com.bumptech.glide.load.data.d.a<? super InputStream> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.PRIORITY);
        Intrinsics.checkNotNullParameter(r3, "callback");
        e(r3);
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        com.hiyo.grace.g<byte[]> r0 = this.c;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    @Override // com.bumptech.glide.load.data.d
    @NotNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
