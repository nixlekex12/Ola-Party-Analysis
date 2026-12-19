package com.hiyo.grace;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.IOException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public abstract class d {

    @NotNull
    public static final a a = null;

    @Metadata
    public static final class a {

        /* JADX INFO: renamed from: com.hiyo.grace.d$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0490a extends d {
            final /* synthetic */ k0 b;
            final /* synthetic */ ByteString c;

            C0490a(k0 r1, ByteString r2) {
                this.b = r1;
                this.c = r2;
            }

            @Override // com.hiyo.grace.d
            public long a() {
                return this.c.size();
            }

            @Override // com.hiyo.grace.d
            @Nullable
            public k0 b() {
                return this.b;
            }

            @Override // com.hiyo.grace.d
            public void d(@NotNull BufferedSink r2) {
                Intrinsics.checkNotNullParameter(r2, "sink");
                r2.write(this.c);
            }
        }

        @Metadata
        public static final class b extends d {
            final /* synthetic */ k0 b;
            final /* synthetic */ int c;
            final /* synthetic */ byte[] d;
            final /* synthetic */ int e;

            b(k0 r1, int r2, byte[] r3, int r4) {
                this.b = r1;
                this.c = r2;
                this.d = r3;
                this.e = r4;
            }

            @Override // com.hiyo.grace.d
            public long a() {
                return this.c;
            }

            @Override // com.hiyo.grace.d
            @Nullable
            public k0 b() {
                return this.b;
            }

            @Override // com.hiyo.grace.d
            public void d(@NotNull BufferedSink r4) {
                Intrinsics.checkNotNullParameter(r4, "sink");
                r4.write(this.d, this.e, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ d e(a r0, k0 r1, byte[] r2, int r3, int r4, int r5, Object r6) {
            if ((r5 & 4) == 0) goto L6;
            r3 = 0;
        L6:
            if ((r5 & 8) == 0) goto L9;
            r4 = r2.length;
        L9:
            return r0.d(r1, r2, r3, r4);
        }

        public static /* synthetic */ d i(a r0, byte[] r1, k0 r2, int r3, int r4, int r5, Object r6) {
            if ((r5 & 1) == 0) goto L6;
            r2 = null;
        L6:
            if ((r5 & 2) == 0) goto L9;
            r3 = 0;
        L9:
            if ((r5 & 4) == 0) goto L12;
            r4 = r1.length;
        L12:
            return r0.h(r1, r2, r3, r4);
        }

        @NotNull
        public final d a(@NotNull File r4, @Nullable k0 r5) {
            Intrinsics.checkNotNullParameter(r4, "<this>");
            return new x(r4, 0, r5);
        }

        @Deprecated
        @NotNull
        public final d b(@Nullable k0 r2, @NotNull File r3) {
            Intrinsics.checkNotNullParameter(r3, "file");
            return a(r3, r2);
        }

        @Deprecated
        @NotNull
        public final d c(@Nullable k0 r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            return f(r3, r2);
        }

        @Deprecated
        @NotNull
        public final d d(@Nullable k0 r2, @NotNull byte[] r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            return h(r3, r2, r4, r5);
        }

        @NotNull
        public final d f(@NotNull String r4, @Nullable k0 r5) {
            Intrinsics.checkNotNullParameter(r4, "<this>");
            com.hiyo.grace.bridge.a r0 = com.hiyo.grace.bridge.b.e();
            if (r5 == null) goto L7;
            r0 = k0.d(r5, null, 1, null);
            if (r0 != null) goto L7;
            r0 = com.hiyo.grace.bridge.b.e();
            r5 = k0.e.d(r5 + "; charset=utf-8");
        L7:
            kotlin.text.h.w(r4);
            byte[] r6 = com.hiyo.grace.bridge.d.j(r4, r0);
            return h(r6, r5, 0, r6.length);
        }

        @NotNull
        public final d g(@NotNull ByteString r2, @Nullable k0 r3) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            return new C0490a(r3, r2);
        }

        @NotNull
        public final d h(@NotNull byte[] r8, @Nullable k0 r9, int r10, int r11) {
            Intrinsics.checkNotNullParameter(r8, "<this>");
            com.hiyo.grace.common.a.b(r8.length, r10, r11);
            return new b(r9, r11, r8, r10);
        }
    }

    static {
        a = new a(null);
    }

    public d() {
    }

    public long a() throws IOException {
        return -1;
    }

    @Nullable
    public abstract k0 b();

    @NotNull
    public final String c() {
        k0 r0 = b();
        if (r0 == null) goto L6;
        String r1 = r0.toString();
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    public abstract void d(@NotNull BufferedSink r1) throws IOException;
}
