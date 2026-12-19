package com.duowan.sword;

import android.app.Application;
import com.duowan.sword.plugin.g;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class e {

    @NotNull
    private final Application a;

    @NotNull
    private final String b;
    private final int c;

    @NotNull
    private final com.duowan.sword.a d;

    @NotNull
    private final com.duowan.sword.plugin.c e;
    private final boolean f;
    private final boolean g;

    @Nullable
    private final String h;

    @Nullable
    private final ExecutorService i;

    @Nullable
    private final g j;

    @Nullable
    private final String k;

    @Nullable
    private final String l;

    @Nullable
    private final Integer m;

    @Metadata
    public static final class a {
        private Application a;
        private String b;
        private int c;
        private com.duowan.sword.a d;
        private com.duowan.sword.plugin.c e;
        private boolean f;

        @Nullable
        private ExecutorService g;

        @Nullable
        private String h;
        private boolean i;

        @Nullable
        private g j;

        @Nullable
        private String k;

        @Nullable
        private String l;

        @Nullable
        private Integer m;

        public a() {
            this.c = 2;
        }

        @NotNull
        public final a a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "appVer");
            this.l = r2;
            return this;
        }

        @NotNull
        public final a b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "appkey");
            this.b = r2;
            return this;
        }

        @NotNull
        public final a c(@NotNull Application r2) {
            Intrinsics.checkNotNullParameter(r2, "application");
            this.a = r2;
            return this;
        }

        @NotNull
        public final e d() {
            Application r1 = this.a;
            if (r1 != null) goto L5;
            Intrinsics.x("application");
            Application r3 = null;
        L6:
            String r2 = this.b;
            if (r2 != null) goto L9;
            Intrinsics.x("appkey");
            String r4 = null;
        L10:
            int r5 = this.c;
            com.duowan.sword.a r6 = this.d;
            if (r6 != null) goto L13;
            Intrinsics.x("statReporter");
            com.duowan.sword.a r7 = null;
        L14:
            com.duowan.sword.plugin.c r8 = this.e;
            if (r8 != null) goto L17;
            Intrinsics.x("fileUploader");
            com.duowan.sword.plugin.c r9 = null;
        L19:
            return new e(r3, r4, r5, r7, r9, this.f, this.i, this.h, this.g, this.j, this.k, this.l, this.m);
        L17:
            r9 = r8;
            goto L19
        L13:
            r7 = r6;
            goto L14
        L9:
            r4 = r2;
            goto L10
        L5:
            r3 = r1;
            goto L6
        }

        @NotNull
        public final a e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "branch");
            this.k = r2;
            return this;
        }

        @NotNull
        public final a f(int r1) {
            this.m = Integer.valueOf(r1);
            return this;
        }

        @NotNull
        public final a g(boolean r1) {
            this.f = r1;
            return this;
        }

        @NotNull
        public final a h(@NotNull ExecutorService r2) {
            Intrinsics.checkNotNullParameter(r2, "executorService");
            this.g = r2;
            return this;
        }

        @NotNull
        public final a i(@NotNull com.duowan.sword.plugin.c r2) {
            Intrinsics.checkNotNullParameter(r2, "fileUploader");
            this.e = r2;
            return this;
        }

        @NotNull
        public final a j(boolean r1) {
            this.i = r1;
            return this;
        }

        @NotNull
        public final a k(int r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final a l(@NotNull g r2) {
            Intrinsics.checkNotNullParameter(r2, "logger");
            this.j = r2;
            return this;
        }

        @NotNull
        public final a m(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "singleActivityFullName");
            this.h = r2;
            return this;
        }

        @NotNull
        public final a n(@NotNull com.duowan.sword.a r2) {
            Intrinsics.checkNotNullParameter(r2, "statReporter");
            this.d = r2;
            return this;
        }
    }

    public e(@NotNull Application r2, @NotNull String r3, int r4, @NotNull com.duowan.sword.a r5, @NotNull com.duowan.sword.plugin.c r6, boolean r7, boolean r8, @Nullable String r9, @Nullable ExecutorService r10, @Nullable g r11, @Nullable String r12, @Nullable String r13, @Nullable Integer r14) {
        Intrinsics.checkNotNullParameter(r2, "application");
        Intrinsics.checkNotNullParameter(r3, "appkey");
        Intrinsics.checkNotNullParameter(r5, "statReporter");
        Intrinsics.checkNotNullParameter(r6, "fileUploader");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
    }

    @Nullable
    public final String a() {
        return this.l;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final Application c() {
        return this.a;
    }

    @Nullable
    public final String d() {
        return this.k;
    }

    @Nullable
    public final Integer e() {
        return this.m;
    }

    public final boolean f() {
        return this.f;
    }

    @Nullable
    public final ExecutorService g() {
        return this.i;
    }

    @NotNull
    public final com.duowan.sword.plugin.c h() {
        return this.e;
    }

    @Nullable
    public final g i() {
        return this.j;
    }

    public final int j() {
        return this.c;
    }

    @Nullable
    public final String k() {
        return this.h;
    }

    @NotNull
    public final com.duowan.sword.a l() {
        return this.d;
    }

    public final boolean m() {
        return this.g;
    }

    @NotNull
    public String toString() {
        return "SwordConfig( appkey='" + this.b + "', phoneType=" + this.c + ", debug=" + this.f + ", isLocalBuild=" + this.g + ",  branch=" + this.k + ", appVer=" + this.l + ", buildId=" + this.m + ")";
    }
}
