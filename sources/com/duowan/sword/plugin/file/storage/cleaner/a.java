package com.duowan.sword.plugin.file.storage.cleaner;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {
    private int a;
    private long b;
    private int c;
    private boolean d;
    private boolean e;

    @Nullable
    private com.duowan.sword.plugin.file.storage.cleaner.strategy.c f;

    /* JADX INFO: renamed from: com.duowan.sword.plugin.file.storage.cleaner.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0300a {
        private int a;
        private long b;
        private int c;
        private boolean d;
        private boolean e;

        @Nullable
        private com.duowan.sword.plugin.file.storage.cleaner.strategy.c f;

        public C0300a() {
            this.a = 1;
            this.d = true;
        }

        @NotNull
        public final a a() {
            return new a(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        @NotNull
        public final C0300a b(boolean r1) {
            this.e = r1;
            return this;
        }

        @NotNull
        public final C0300a c(int r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final C0300a d(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final C0300a e(int r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final C0300a f(boolean r1) {
            this.d = r1;
            return this;
        }
    }

    public a() {
        this(0, 0, 0, false, false, null, 63, null);
    }

    public a(int r1, long r2, int r4, boolean r5, boolean r6, @Nullable com.duowan.sword.plugin.file.storage.cleaner.strategy.c r7) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    public /* synthetic */ a(int r6, long r7, int r9, boolean r10, boolean r11, com.duowan.sword.plugin.file.storage.cleaner.strategy.c r12, int r13, DefaultConstructorMarker r14) {
        boolean r0 = true;
        if ((r13 & 1) == 0) goto L5;
        int r15 = 1;
    L7:
        if ((r13 & 2) == 0) goto L9;
        r7 = 0;
    L9:
        long r1 = r7;
        if ((r13 & 4) == 0) goto L12;
        int r3 = 0;
    L14:
        if ((r13 & 8) != 0) goto L18;
        r0 = r10;
    L18:
        if ((r13 & 16) == 0) goto L20;
        boolean r4 = false;
    L22:
        if ((r13 & 32) == 0) goto L24;
        r12 = null;
    L24:
        com.duowan.sword.plugin.file.storage.cleaner.strategy.c r16 = r12;
        this(r15, r1, r3, r0, r4, r16);
        return;
    L20:
        r4 = r11;
        goto L22
    L12:
        r3 = r9;
        goto L14
    L5:
        r15 = r6;
        goto L7
    }

    public final boolean a() {
        return this.e;
    }

    @Nullable
    public final com.duowan.sword.plugin.file.storage.cleaner.strategy.c b() {
        return this.f;
    }

    public final int c() {
        return this.a;
    }

    public final long d() {
        return this.b;
    }

    public final int e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final boolean f() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((((this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c) * 31;
        boolean r1 = this.d;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.e;
        if (r5 == true) goto L9;
        r2 = r5;
    L9:
        int r6 = (r4 + r2) * 31;
        com.duowan.sword.plugin.file.storage.cleaner.strategy.c r7 = this.f;
        if (r7 != null) goto L12;
        int r8 = 0;
    L14:
        return r6 + r8;
    L12:
        r8 = r7.hashCode();
        goto L14
    }

    @NotNull
    public String toString() {
        return "FileStorageConfig(expiredDays=" + this.a + ",maxSize=" + this.b + ", maxSubFile=" + this.c + ",skipSubDir=" + this.d + ", cleanEmptyFile=" + this.e + ", cleanStrategy=" + this.f + ")";
    }
}
