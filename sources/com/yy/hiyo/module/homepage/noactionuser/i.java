package com.yy.hiyo.module.homepage.noactionuser;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.lowactive.VoiceRoom;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements b {

    @NotNull
    private final List<String> a;
    private final int b;
    private final long c;
    private final long d;

    @NotNull
    private final List<Long> e;

    public i(@NotNull List<String> r2, int r3, long r4, long r6, @NotNull List<Long> r8) {
        Intrinsics.checkNotNullParameter(r2, "avatars");
        Intrinsics.checkNotNullParameter(r8, "uids");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r8;
    }

    public i(@NotNull VoiceRoom r10) {
        Intrinsics.checkNotNullParameter(r10, "originData");
        List<String> r2 = r10.avatars;
        Intrinsics.checkNotNullExpressionValue(r2, "originData.avatars");
        Integer r0 = r10.like_num;
        Intrinsics.checkNotNullExpressionValue(r0, "originData.like_num");
        int r3 = r0.intValue();
        Long r1 = r10.message_time;
        Intrinsics.checkNotNullExpressionValue(r1, "originData.message_time");
        long r4 = r1.longValue();
        Long r5 = r10.bubble_exists_time;
        Intrinsics.checkNotNullExpressionValue(r5, "originData.bubble_exists_time");
        long r6 = r5.longValue();
        List<Long> r8 = r10.uids;
        Intrinsics.checkNotNullExpressionValue(r8, "originData.uids");
        this(r2, r3, r4, r6, r8);
    }

    @NotNull
    public final List<String> a() {
        return this.a;
    }

    public final long b() {
        return this.d;
    }

    public final int c() {
        return this.b;
    }

    public final long d() {
        return this.c;
    }

    @NotNull
    public final List<Long> e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof i) == true) goto L8;
        return false;
    L8:
        i r9 = (i) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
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
        if (Intrinsics.c(this.e, r9.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + this.e.hashCode();
    }

    @NotNull
    public String toString() {
        return "VoiceRoom(avatars=" + this.a + ", likeNum=" + this.b + ", messageTime=" + this.c + ", bubbleExistsTime=" + this.d + ", uids=" + this.e + ')';
    }
}
