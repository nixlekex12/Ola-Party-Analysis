package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class AcceptInvite {
    private final boolean accept;

    @SerializedName(alternate = {"set_id"}, value = "inviteId")
    @NotNull
    private final String inviteId;

    public AcceptInvite(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "inviteId");
        this.inviteId = r2;
        this.accept = r3;
    }

    public /* synthetic */ AcceptInvite(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = "";
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ AcceptInvite copy$default(AcceptInvite r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.inviteId;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.accept;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final String component1() {
        return this.inviteId;
    }

    public final boolean component2() {
        return this.accept;
    }

    @NotNull
    public final AcceptInvite copy(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "inviteId");
        return new AcceptInvite(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AcceptInvite) == true) goto L8;
        return false;
    L8:
        AcceptInvite r6 = (AcceptInvite) r5;
        if (Intrinsics.c(this.inviteId, r6.inviteId) == true) goto L12;
        return false;
    L12:
        if (this.accept == r6.accept) goto L14;
        return false;
    L14:
        return true;
    }

    public final boolean getAccept() {
        return this.accept;
    }

    @NotNull
    public final String getInviteId() {
        return this.inviteId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int r0 = this.inviteId.hashCode() * 31;
        boolean r1 = this.accept;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "AcceptInvite(inviteId=" + this.inviteId + ", accept=" + this.accept + ')';
    }
}
