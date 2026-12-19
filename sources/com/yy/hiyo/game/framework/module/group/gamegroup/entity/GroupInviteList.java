package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class GroupInviteList {

    @Nullable
    private final List<NotifyDataDefine.SetRole> inviteList;

    @Nullable
    private final PullParams next;

    /* JADX WARN: Multi-variable type inference failed */
    public GroupInviteList() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GroupInviteList(@Nullable List<? extends NotifyDataDefine.SetRole> r1, @Nullable PullParams r2) {
        this.inviteList = r1;
        this.next = r2;
    }

    public /* synthetic */ GroupInviteList(List r10, PullParams r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L6;
        r10 = new ArrayList();
    L6:
        if ((r12 & 2) == 0) goto L8;
        r11 = new PullParams(0, 0, 0, 7, null);
    L8:
        this(r10, r11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupInviteList copy$default(GroupInviteList r0, List r1, PullParams r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.inviteList;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.next;
    L9:
        return r0.copy(r1, r2);
    }

    @Nullable
    public final List<NotifyDataDefine.SetRole> component1() {
        return this.inviteList;
    }

    @Nullable
    public final PullParams component2() {
        return this.next;
    }

    @NotNull
    public final GroupInviteList copy(@Nullable List<? extends NotifyDataDefine.SetRole> r2, @Nullable PullParams r3) {
        return new GroupInviteList(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GroupInviteList) == true) goto L8;
        return false;
    L8:
        GroupInviteList r6 = (GroupInviteList) r5;
        if (Intrinsics.c(this.inviteList, r6.inviteList) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.next, r6.next) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Nullable
    public final List<NotifyDataDefine.SetRole> getInviteList() {
        return this.inviteList;
    }

    @Nullable
    public final PullParams getNext() {
        return this.next;
    }

    public int hashCode() {
        List<NotifyDataDefine.SetRole> r0 = this.inviteList;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        PullParams r4 = this.next;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return r3 + r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "GroupInviteList(inviteList=" + this.inviteList + ", next=" + this.next + ')';
    }
}
