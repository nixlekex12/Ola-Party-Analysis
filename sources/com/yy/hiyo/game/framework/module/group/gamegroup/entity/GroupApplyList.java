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
public final class GroupApplyList {

    @Nullable
    private final List<NotifyDataDefine.JoinApply> applyList;

    @Nullable
    private final PullParams next;

    /* JADX WARN: Multi-variable type inference failed */
    public GroupApplyList() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GroupApplyList(@Nullable List<? extends NotifyDataDefine.JoinApply> r1, @Nullable PullParams r2) {
        this.applyList = r1;
        this.next = r2;
    }

    public /* synthetic */ GroupApplyList(List r10, PullParams r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L6;
        r10 = new ArrayList();
    L6:
        if ((r12 & 2) == 0) goto L8;
        r11 = new PullParams(0, 0, 0, 7, null);
    L8:
        this(r10, r11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupApplyList copy$default(GroupApplyList r0, List r1, PullParams r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.applyList;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.next;
    L9:
        return r0.copy(r1, r2);
    }

    @Nullable
    public final List<NotifyDataDefine.JoinApply> component1() {
        return this.applyList;
    }

    @Nullable
    public final PullParams component2() {
        return this.next;
    }

    @NotNull
    public final GroupApplyList copy(@Nullable List<? extends NotifyDataDefine.JoinApply> r2, @Nullable PullParams r3) {
        return new GroupApplyList(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GroupApplyList) == true) goto L8;
        return false;
    L8:
        GroupApplyList r6 = (GroupApplyList) r5;
        if (Intrinsics.c(this.applyList, r6.applyList) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.next, r6.next) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Nullable
    public final List<NotifyDataDefine.JoinApply> getApplyList() {
        return this.applyList;
    }

    @Nullable
    public final PullParams getNext() {
        return this.next;
    }

    public int hashCode() {
        List<NotifyDataDefine.JoinApply> r0 = this.applyList;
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
        return "GroupApplyList(applyList=" + this.applyList + ", next=" + this.next + ')';
    }
}
