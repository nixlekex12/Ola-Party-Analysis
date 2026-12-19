package com.yy.hiyo.tools.revenue.point;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class PkLuckBagVipUser {

    @NotNull
    private final String avatar;

    @NotNull
    private final String name;

    @NotNull
    private final String uid;

    public PkLuckBagVipUser(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "uid");
        Intrinsics.checkNotNullParameter(r3, "avatar");
        Intrinsics.checkNotNullParameter(r4, "name");
        this.uid = r2;
        this.avatar = r3;
        this.name = r4;
    }

    public static /* synthetic */ PkLuckBagVipUser copy$default(PkLuckBagVipUser r0, String r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.uid;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.avatar;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.name;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final String component1() {
        return this.uid;
    }

    @NotNull
    public final String component2() {
        return this.avatar;
    }

    @NotNull
    public final String component3() {
        return this.name;
    }

    @NotNull
    public final PkLuckBagVipUser copy(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "uid");
        Intrinsics.checkNotNullParameter(r3, "avatar");
        Intrinsics.checkNotNullParameter(r4, "name");
        return new PkLuckBagVipUser(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PkLuckBagVipUser) == true) goto L8;
        return false;
    L8:
        PkLuckBagVipUser r6 = (PkLuckBagVipUser) r5;
        if (Intrinsics.c(this.uid, r6.uid) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.avatar, r6.avatar) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.name, r6.name) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (((this.uid.hashCode() * 31) + this.avatar.hashCode()) * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "PkLuckBagVipUser(uid=" + this.uid + ", avatar=" + this.avatar + ", name=" + this.name + ')';
    }
}
