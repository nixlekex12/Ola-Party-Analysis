package com.yy.mobile.framework.revenuesdk.gift.cache;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.yy.mobile.framework.revenuesdk.gift.GiftListFrom;
import com.yy.mobile.framework.revenuesdk.gift.bean.f;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface a {

    /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.gift.cache.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2663a {

        @NotNull
        private final f a;

        @NotNull
        private final String b;

        public C2663a(@NotNull f r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "prop");
            Intrinsics.checkNotNullParameter(r3, "reduceJsonMsg");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final f a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
        }
    }

    @Metadata
    public static final class b {

        @NotNull
        private final List<f> a;

        @NotNull
        private final String b;

        @NotNull
        private final String c;

        @NotNull
        private final String d;

        public b(@NotNull List<f> r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "propsList");
            Intrinsics.checkNotNullParameter(r3, "md5Version");
            Intrinsics.checkNotNullParameter(r4, "jsonMsg");
            Intrinsics.checkNotNullParameter(r5, "reduceJsonMsg");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @NotNull
        public final String a() {
            return this.c;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        @NotNull
        public final List<f> c() {
            return this.a;
        }

        @NotNull
        public final String d() {
            return this.d;
        }
    }

    @Metadata
    public static final class c {

        @NotNull
        private final List<f> a;

        @NotNull
        private final String b;

        @NotNull
        private final String c;

        @NotNull
        private final GiftListFrom d;

        public c(@NotNull List<f> r2, @NotNull String r3, @NotNull String r4, @NotNull GiftListFrom r5) {
            Intrinsics.checkNotNullParameter(r2, "propsList");
            Intrinsics.checkNotNullParameter(r3, "md5Version");
            Intrinsics.checkNotNullParameter(r4, "reduceJsonMsg");
            Intrinsics.checkNotNullParameter(r5, "cacheFrom");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @NotNull
        public final GiftListFrom a() {
            return this.d;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        @NotNull
        public final List<f> c() {
            return this.a;
        }

        @NotNull
        public final String d() {
            return this.c;
        }
    }

    @WorkerThread
    @NotNull
    c a(int r1, int r2, int r3, @NotNull String r4, @NotNull List<Integer> r5);

    @WorkerThread
    @NotNull
    c b(int r1, int r2, int r3, @NotNull String r4);

    @Nullable
    C2663a c(int r1, int r2, int r3, int r4, @NotNull String r5);

    void d(@NotNull Context r1, @NotNull com.yy.mobile.framework.revenuesdk.baseapi.config.a r2);

    @WorkerThread
    @NotNull
    String e(int r1, int r2, int r3, @NotNull String r4);

    void f(int r1, int r2, int r3, @NotNull String r4, @NotNull Map<Integer, Integer> r5);

    @WorkerThread
    void g(int r1, int r2, int r3, @NotNull String r4, @NotNull b r5);

    @WorkerThread
    void h(int r1, int r2, int r3, @NotNull String r4, @NotNull List<f> r5);

    @NotNull
    GiftListFrom i();
}
