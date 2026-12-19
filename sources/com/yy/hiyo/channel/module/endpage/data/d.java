package com.yy.hiyo.channel.module.endpage.data;

import com.yy.hiyo.channel.base.bean.ChannelLeaveResp;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private long a;
    private int b;
    private int c;
    private int d;

    @Nullable
    private ChannelLeaveResp e;

    public d(long r1, int r3, int r4, int r5, @Nullable ChannelLeaveResp r6) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public /* synthetic */ d(long r8, int r10, int r11, int r12, ChannelLeaveResp r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 16) == 0) goto L5;
        r13 = null;
    L5:
        this(r8, r10, r11, r12, r13);
    }

    public final long a() {
        return this.a;
    }

    @Nullable
    public final ChannelLeaveResp b() {
        return this.e;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.b;
    }

    public final int e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r9 = (d) r8;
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
        if (Intrinsics.c(this.e, r9.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final void f(long r1) {
        this.a = r1;
    }

    public final void g(@Nullable ChannelLeaveResp r1) {
        this.e = r1;
    }

    public final void h(int r1) {
        this.c = r1;
    }

    public int hashCode() {
        int r0 = ((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31;
        ChannelLeaveResp r1 = this.e;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    public final void i(int r1) {
        this.b = r1;
    }

    public final void j(int r1) {
        this.d = r1;
    }

    @NotNull
    public String toString() {
        return "LocalEndPageData(lastTraceTime=" + this.a + ", localShowTime=" + this.b + ", localAudioShowTime=" + this.c + ", localVideoShowTime=" + this.d + ", leaveResp=" + this.e + ')';
    }
}
