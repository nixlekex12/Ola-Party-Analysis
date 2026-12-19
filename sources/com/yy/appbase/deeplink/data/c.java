package com.yy.appbase.deeplink.data;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.room.api.rrec.DeepLinkParamRoomType;
import net.ihago.room.api.rrec.DeepLinkParamSexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private boolean a;
    private int b;
    private int c;
    private long d;
    private long e;

    public c() {
        this(false, 0, 0, 0, 0, 31, null);
    }

    public c(boolean r1, int r2, int r3, long r4, long r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r6;
    }

    public /* synthetic */ c(boolean r6, int r7, int r8, long r9, long r11, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 1) == 0) goto L6;
        r6 = false;
    L6:
        if ((r13 & 2) == 0) goto L8;
        r7 = DeepLinkParamRoomType.DEEP_LINK_ROOM_TYPE_UNSPECIFIED.getValue();
    L8:
        int r15 = r7;
        if ((r13 & 4) == 0) goto L11;
        r8 = DeepLinkParamSexType.DEEP_LINK_SEX_TYPE_UNSPECIFIED.getValue();
    L11:
        int r0 = r8;
        if ((r13 & 8) == 0) goto L14;
        r9 = 0;
    L14:
        long r1 = r9;
        if ((r13 & 16) == 0) goto L17;
        r11 = -1;
    L17:
        boolean r10 = r6;
        this(r10, r15, r0, r1, r11);
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final long c() {
        return this.d;
    }

    public final long d() {
        return this.e;
    }

    public final boolean e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L8;
        return false;
    L8:
        c r9 = (c) r8;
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
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (((((((r1 * 31) + this.b) * 31) + this.c) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e);
    }

    @NotNull
    public String toString() {
        return "DeepLinkChannelConfig(useGoodAnchor=" + this.a + ", roomType=" + this.b + ", sex=" + this.c + ", tagId=" + this.d + ", uid=" + this.e + ')';
    }
}
