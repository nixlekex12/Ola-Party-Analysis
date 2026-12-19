package com.yy.hiyo.channel.component.bottombar;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 {

    @NotNull
    public static final a h = null;

    @NotNull
    private static final v0 i = null;
    private final boolean a;

    @Nullable
    private final String b;
    private final boolean c;

    @Nullable
    private final String d;
    private final long e;
    private final boolean f;

    @Nullable
    private final BaseImMsg g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final v0 a() {
            return v0.a();
        }
    }

    static {
        h = new a(null);
        i = new v0(false, null, false, null, 0, false, null, 127, null);
    }

    public v0() {
        this(false, null, false, null, 0, false, null, 127, null);
    }

    public v0(boolean r1, @Nullable String r2, boolean r3, @Nullable String r4, long r5, boolean r7, @Nullable BaseImMsg r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r7;
        this.g = r8;
    }

    public /* synthetic */ v0(boolean r9, String r10, boolean r11, String r12, long r13, boolean r15, BaseImMsg r16, int r17, DefaultConstructorMarker r18) {
        boolean r1 = false;
        if ((r17 & 1) == 0) goto L5;
        boolean r0 = false;
    L6:
        String r3 = "";
        if ((r17 & 2) == 0) goto L9;
        String r2 = "";
    L11:
        if ((r17 & 4) == 0) goto L13;
        boolean r4 = false;
    L15:
        if ((r17 & 8) != 0) goto L19;
        r3 = r12;
    L19:
        if ((r17 & 16) == 0) goto L21;
        long r5 = -1;
    L23:
        if ((r17 & 32) != 0) goto L27;
        r1 = r15;
    L27:
        if ((r17 & 64) == 0) goto L29;
        BaseImMsg r7 = null;
    L30:
        this(r0, r2, r4, r3, r5, r1, r7);
        return;
    L29:
        r7 = r16;
        goto L30
    L21:
        r5 = r13;
        goto L23
    L13:
        r4 = r11;
        goto L15
    L9:
        r2 = r10;
        goto L11
    L5:
        r0 = r9;
        goto L6
    }

    public static final /* synthetic */ v0 a() {
        return i;
    }

    public static /* synthetic */ v0 c(v0 r9, boolean r10, String r11, boolean r12, String r13, long r14, boolean r16, BaseImMsg r17, int r18, Object r19) {
        if ((r18 & 1) == 0) goto L5;
        boolean r1 = r9.a;
    L7:
        if ((r18 & 2) == 0) goto L9;
        String r2 = r9.b;
    L11:
        if ((r18 & 4) == 0) goto L13;
        boolean r3 = r9.c;
    L15:
        if ((r18 & 8) == 0) goto L17;
        String r4 = r9.d;
    L19:
        if ((r18 & 16) == 0) goto L21;
        long r5 = r9.e;
    L23:
        if ((r18 & 32) == 0) goto L25;
        boolean r7 = r9.f;
    L27:
        if ((r18 & 64) == 0) goto L29;
        BaseImMsg r8 = r9.g;
    L31:
        return r9.b(r1, r2, r3, r4, r5, r7, r8);
    L29:
        r8 = r17;
        goto L31
    L25:
        r7 = r16;
        goto L27
    L21:
        r5 = r14;
        goto L23
    L17:
        r4 = r13;
        goto L19
    L13:
        r3 = r12;
        goto L15
    L9:
        r2 = r11;
        goto L11
    L5:
        r1 = r10;
        goto L7
    }

    @NotNull
    public final v0 b(boolean r11, @Nullable String r12, boolean r13, @Nullable String r14, long r15, boolean r17, @Nullable BaseImMsg r18) {
        return new v0(r11, r12, r13, r14, r15, r17, r18);
    }

    @Nullable
    public final String d() {
        return this.d;
    }

    public final long e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof v0) == true) goto L8;
        return false;
    L8:
        v0 r9 = (v0) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    public final boolean f() {
        return this.a;
    }

    public final boolean g() {
        return this.f;
    }

    @Nullable
    public final String h() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        String r4 = this.b;
        int r5 = 0;
        if (r4 != null) goto L8;
        int r6 = 0;
    L9:
        int r7 = (r3 + r6) * 31;
        boolean r8 = this.c;
        ?? r9 = r8;
        if (r8 == false) goto L12;
        r9 = 1;
    L12:
        int r10 = (r7 + r9) * 31;
        String r11 = this.d;
        if (r11 != null) goto L15;
        int r12 = 0;
    L16:
        int r13 = (((r10 + r12) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31;
        boolean r14 = this.f;
        if (r14 == true) goto L20;
        r1 = r14;
    L20:
        int r15 = (r13 + r1) * 31;
        BaseImMsg r16 = this.g;
        if (r16 == null) goto L25;
        r5 = r16.hashCode();
    L25:
        return r15 + r5;
    L15:
        r12 = r11.hashCode();
        goto L16
    L8:
        r6 = r4.hashCode();
        goto L9
    }

    public final boolean i() {
        return this.c;
    }

    @NotNull
    public String toString() {
        return "InputState(showExpress=" + this.a + ", text=" + this.b + ", isFromMention=" + this.c + ", mentionName=" + this.d + ", mentionUid=" + this.e + ", showGreet=" + this.f + ", quoteMsg=" + this.g + ')';
    }
}
