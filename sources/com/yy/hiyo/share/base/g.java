package com.yy.hiyo.share.base;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface g {

    public static final class a {
        private final int a;

        @NotNull
        private final String b;
        private long c;

        @NotNull
        private String d;

        public a(int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            this.a = r2;
            this.b = r3;
            this.d = "";
        }

        public final int a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        @NotNull
        public final String c() {
            return this.d;
        }

        public final long d() {
            return this.c;
        }

        public final void e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.d = r2;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public final void f(long r1) {
            this.c = r1;
        }

        public int hashCode() {
            return (this.a * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareResultInfo(code=" + this.a + ", msg=" + this.b + ')';
        }
    }

    void a(@NotNull a r1);
}
