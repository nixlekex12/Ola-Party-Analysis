package com.yy.hiyo.channel.component.setting.data;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    @Nullable
    private ChannelUser a;

    @Nullable
    private UserInfoKS b;
    private long c;

    public g() {
        this(null, null, 0, 7, null);
    }

    public g(@Nullable ChannelUser r1, @Nullable UserInfoKS r2, long r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public /* synthetic */ g(ChannelUser r2, UserInfoKS r3, long r4, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = null;
    L9:
        if ((r6 & 4) == 0) goto L11;
        r4 = 0;
    L11:
        this(r2, r3, r4);
    }

    @Nullable
    public final ChannelUser a() {
        return this.a;
    }

    public final long b() {
        return this.c;
    }

    @Nullable
    public final UserInfoKS c() {
        return this.b;
    }

    public final void d(long r1) {
        this.c = r1;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof g) == true) goto L8;
        return false;
    L8:
        g r9 = (g) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        ChannelUser r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        UserInfoKS r4 = this.b;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return ((r3 + r1) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c);
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "GroupMemberData(groupUser=" + this.a + ", userInfoKS=" + this.b + ", onlineStatus=" + this.c + ')';
    }
}
