package com.yy.hiyo.gamelist.base.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface d {

    public static final class a implements d {

        @NotNull
        private final List<String> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public a(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "preloadGid");
            this.a = r2;
        }

        public /* synthetic */ a(List r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = r.m();
        L5:
            this(r1);
        }

        @NotNull
        public final List<String> a() {
            return this.a;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof a) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.a, ((a) r4).a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return "GameList(preloadGid=" + this.a + ')';
        }
    }

    public static final class b implements d {

        @NotNull
        private final String a;

        @NotNull
        private final List<String> b;

        public b(@NotNull String r2, @NotNull List<String> r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r3, "preloadGid");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final List<String> a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            return "H5(url=" + this.a + ", preloadGid=" + this.b + ')';
        }
    }

    public static final class c implements d {

        @NotNull
        public static final c a = null;

        static {
            a = new c();
        }

        private c() {
        }
    }
}
