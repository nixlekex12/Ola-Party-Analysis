package com.hiyo.networkokhttp.impl;

import com.hiyo.grace.c0;
import com.hiyo.grace.m0;
import com.hiyo.grace.r0;
import com.hiyo.grace.s0;
import com.hiyo.grace.u;
import com.hiyo.netlibbase.g;
import com.hiyo.networkokhttp.OkhttpStack;
import com.hiyo.networkokhttp.o;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a implements com.hiyo.netlibbase.c {

    @NotNull
    public static final C0516a a = null;

    /* JADX INFO: renamed from: com.hiyo.networkokhttp.impl.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0516a {
        private C0516a() {
        }

        public /* synthetic */ C0516a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata
    public static final class b<T> implements s0<T, com.hiyo.networkokhttp.c> {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.s0
        public /* bridge */ /* synthetic */ void a(u r1, r0 r2, int r3, List r4) {
            j(r1, (com.hiyo.networkokhttp.c) r2, r3, r4);
        }

        @Override // com.hiyo.grace.s0
        public /* bridge */ /* synthetic */ m0 b(u r1, r0 r2, Object r3) {
            return i(r1, (com.hiyo.networkokhttp.c) r2, r3);
        }

        @Override // com.hiyo.grace.s0
        public /* bridge */ /* synthetic */ void c(u r1, r0 r2) {
            h(r1, (com.hiyo.networkokhttp.c) r2);
        }

        @Override // com.hiyo.grace.s0
        public /* bridge */ /* synthetic */ void d(u r1, r0 r2, Object r3) {
            f(r1, (com.hiyo.networkokhttp.c) r2, r3);
        }

        @Override // com.hiyo.grace.s0
        public /* bridge */ /* synthetic */ void e(u r1, r0 r2, String r3) {
            g(r1, (com.hiyo.networkokhttp.c) r2, r3);
        }

        public void f(@NotNull u r5, @NotNull com.hiyo.networkokhttp.c r6, @Nullable Object r7) {
            Intrinsics.checkNotNullParameter(r5, "context");
            Intrinsics.checkNotNullParameter(r6, "f");
            OkHttpClient r8 = r6.d();
            if (r7 != null) goto L5;
            r8.dispatcher().cancelAll();     // Catch: Exception -> L19
        L17:
            r5.i("CronetConvertor", "okhttp cancel request success, tag: " + r7);     // Catch: Exception -> L19
            return;
        L5:
            Iterator<Call> r1 = r8.dispatcher().queuedCalls().iterator();     // Catch: Exception -> L19
        L7:
            if (r1.hasNext() == false) goto L11;
            Call r2 = r1.next();     // Catch: Exception -> L19
            if (Intrinsics.c(r7, r2.request().tag()) == false) goto L7;
            r2.cancel();     // Catch: Exception -> L19
            goto L7
        L11:
            Iterator<Call> r9 = r8.dispatcher().runningCalls().iterator();     // Catch: Exception -> L19
        L13:
            if (r9.hasNext() == false) goto L17;
            Call r3 = r9.next();     // Catch: Exception -> L19
            if (Intrinsics.c(r7, r3.request().tag()) == false) goto L13;
            r3.cancel();     // Catch: Exception -> L19
        L19:
            e = move-exception;
            r5.e("CronetConvertor", "cancelRequestCalls tag: " + r7, e);
        }

        public void g(@NotNull u r2, @NotNull com.hiyo.networkokhttp.c r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "f");
            Intrinsics.checkNotNullParameter(r4, "host");
            h(r2, r3);
        }

        public void h(@NotNull u r2, @NotNull com.hiyo.networkokhttp.c r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "f");
            r3.d().connectionPool().evictAll();     // Catch: Exception -> L5
            r2.i("CronetConvertor", "okhttp clearConnections success");     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            e.printStackTrace();
        }

        @NotNull
        public m0<T> i(@NotNull u r2, @NotNull com.hiyo.networkokhttp.c r3, @Nullable Object r4) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "f");
            return new OkhttpStack(r3, r4);
        }

        public void j(@NotNull u r4, @NotNull com.hiyo.networkokhttp.c r5, int r6, @Nullable List<String> r7) {
            Intrinsics.checkNotNullParameter(r4, "context");
            Intrinsics.checkNotNullParameter(r5, "f");
            if (r7 != null) goto L5;
        L8:
            boolean r8 = true;
        L9:
            if (r8 == true) goto L16;
            g r9 = a.b(this.a, r4);
            Iterator<String> r10 = r7.iterator();
        L12:
            if (r10.hasNext() == false) goto L22;
            String r0 = r10.next();
            r4.i("CronetConvertor", "okhttp preConnect url: " + r0);
            c0 r1 = r4.pool();
            if (r1 == null) goto L12;
            r1.execute(new o(r5, r0, r9));
            goto L12
        L22:
            return;
        L16:
            return;
        L5:
            if (r7.isEmpty() == true) goto L8;
            r8 = false;
            goto L9
        }
    }

    @Metadata
    public static final class c implements g {
        final /* synthetic */ u a;

        c(u r1) {
            this.a = r1;
        }

        @Override // com.hiyo.netlibbase.g
        public void a(@NotNull Throwable r4) {
            Intrinsics.checkNotNullParameter(r4, "t");
            this.a.e("CronetConvertor", "PreConnection connectFailed", r4);
        }

        @Override // com.hiyo.netlibbase.g
        public void b(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
            this.a.i("CronetConvertor", "PreConnection success, url: " + r4);
        }
    }

    static {
        a = new C0516a(null);
    }

    public a() {
    }

    public static final /* synthetic */ g b(a r0, u r1) {
        return r0.c(r1);
    }

    private final g c(u r2) {
        return new c(r2);
    }

    @Override // com.hiyo.netlibbase.c
    @NotNull
    public <T> s0<T, ? extends r0<?>> a(@NotNull u r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new b(this);
    }
}
