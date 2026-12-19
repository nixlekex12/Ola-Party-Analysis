package tv.athena.live.channel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class c implements tv.athena.core.sly.c {
    public static final a d = null;
    private final int a;

    @NotNull
    private final String b;
    private final long c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public c(int r2, @NotNull String r3, long r4) {
        Intrinsics.g(r3, "sid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public final long a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L5;
    L20:
        return true;
    L5:
        if ((r8 instanceof c) == false) goto L19;
        c r9 = (c) r8;
        if (this.a != r9.a) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L19;
        if (Intrinsics.c(this.b, r9.b) == false) goto L19;
        if (this.c != r9.c) goto L16;
        boolean r10 = true;
    L17:
        if (r10 == false) goto L19;
    L16:
        r10 = false;
        goto L17
    L9:
        r1 = false;
    L19:
        return false;
    }

    public int hashCode() {
        int r0 = this.a * 31;
        String r1 = this.b;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L6:
        int r3 = (r0 + r2) * 31;
        long r4 = this.c;
        return r3 + ((int) (r4 ^ (r4 >>> 32)));
    L5:
        r2 = 0;
        goto L6
    }

    @NotNull
    public String toString() {
        return "ChannelStatusEvent(status=" + this.a + ", sid=" + this.b + ", enterTime=" + this.c + ")";
    }
}
