package com.hiyo.grace;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface t0 extends b0 {

    @Metadata
    public static final class a<T> {

        @NotNull
        private final Request<T> a;

        @Nullable
        private final String b;

        public a(@NotNull Request<T> r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r2, "request");
            this.a = r2;
            this.b = r3;
        }

        @Nullable
        public final String a() {
            return this.b;
        }

        @NotNull
        public final Request<T> b() {
            return this.a;
        }
    }

    @Metadata
    public static final class b {

        @NotNull
        private final String a;

        @Nullable
        private final String b;

        public b(@NotNull String r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            this.a = r2;
            this.b = r3;
        }

        @Nullable
        public final String a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }
    }

    @NotNull
    b e(@NotNull u r1, @Nullable Request.c r2, @NotNull String r3, @Nullable String r4);

    @NotNull
    <T> a<T> i(@NotNull u r1, @NotNull Request<T> r2, int r3);
}
