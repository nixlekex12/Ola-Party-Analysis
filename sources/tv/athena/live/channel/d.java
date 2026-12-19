package tv.athena.live.channel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class d implements tv.athena.core.sly.c {
    private final int a;

    @NotNull
    private final String b;

    public d(int r2, @NotNull String r3) {
        Intrinsics.g(r3, "streamRoomId");
        this.a = r2;
        this.b = r3;
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L15:
        return true;
    L5:
        if ((r5 instanceof d) == false) goto L14;
        d r6 = (d) r5;
        if (this.a != r6.a) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L14;
        if (Intrinsics.c(this.b, r6.b) == false) goto L14;
    L9:
        r1 = false;
    L14:
        return false;
    }

    public int hashCode() {
        int r0 = this.a * 31;
        String r1 = this.b;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "RoomStatusEvent(status=" + this.a + ", streamRoomId=" + this.b + ")";
    }
}
