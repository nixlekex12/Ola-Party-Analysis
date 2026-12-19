package com.yy.hiyo.channel.base;

import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.o0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends o0 implements Comparable<z> {
    private boolean f;

    @NotNull
    private MyJoinChannelItem g;

    @Nullable
    private String h;

    @Nullable
    private Boolean i;

    @Nullable
    private Boolean j;
    private boolean k;

    public z(boolean r2, @NotNull MyJoinChannelItem r3) {
        Intrinsics.checkNotNullParameter(r3, "channelItem");
        super(r3);
        this.f = r2;
        this.g = r3;
        Boolean r4 = Boolean.FALSE;
        this.i = r4;
        this.j = r4;
        this.k = true;
    }

    public int c(@NotNull z r4) {
        Intrinsics.checkNotNullParameter(r4, "other");
        String r0 = this.name;
        String r1 = r4.name;
        Intrinsics.checkNotNullExpressionValue(r1, "other.name");
        if (r0.compareTo(r1) <= 0) goto L6;
        return 1;
    L6:
        String r2 = this.name;
        String r5 = r4.name;
        Intrinsics.checkNotNullExpressionValue(r5, "other.name");
        if (r2.compareTo(r5) >= 0) goto L10;
        return -1;
    L10:
        return 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(z r1) {
        return c(r1);
    }

    @NotNull
    public final MyJoinChannelItem e() {
        return this.g;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof z) == true) goto L8;
        return false;
    L8:
        z r6 = (z) r5;
        if (this.f == r6.f) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.g, r6.g) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Nullable
    public final String f() {
        return this.h;
    }

    public final boolean g() {
        return this.k;
    }

    public final boolean h() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean r0 = this.f;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (r1 * 31) + this.g.hashCode();
    }

    public final void i(@Nullable String r1) {
        this.h = r1;
    }

    public final void o(@Nullable Boolean r1) {
        this.j = r1;
    }

    public final void p(boolean r1) {
        this.f = r1;
    }

    public final void q(boolean r1) {
        this.k = r1;
    }

    @Override // com.yy.hiyo.channel.base.bean.MyJoinChannelItem
    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("cvid: ");
        r0.append(this.cvid);
        r0.append("  name: ");
        r0.append(this.name);
        r0.append("  role: ");
        ChannelUser r1 = this.myRoleData;
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.roleType);
    L6:
        r0.append(r2);
        return r0.toString();
    L5:
        r2 = null;
        goto L6
    }
}
