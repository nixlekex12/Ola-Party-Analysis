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
public final class GroupApproveList {

    @Nullable
    private final List<NotifyDataDefine.JoinApprove> approveList;

    /* JADX WARN: Multi-variable type inference failed */
    public GroupApproveList() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GroupApproveList(@Nullable List<? extends NotifyDataDefine.JoinApprove> r1) {
        this.approveList = r1;
    }

    public /* synthetic */ GroupApproveList(List r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = new ArrayList();
    L5:
        this(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupApproveList copy$default(GroupApproveList r0, List r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.approveList;
    L6:
        return r0.copy(r1);
    }

    @Nullable
    public final List<NotifyDataDefine.JoinApprove> component1() {
        return this.approveList;
    }

    @NotNull
    public final GroupApproveList copy(@Nullable List<? extends NotifyDataDefine.JoinApprove> r2) {
        return new GroupApproveList(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof GroupApproveList) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.approveList, ((GroupApproveList) r4).approveList) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Nullable
    public final List<NotifyDataDefine.JoinApprove> getApproveList() {
        return this.approveList;
    }

    public int hashCode() {
        List<NotifyDataDefine.JoinApprove> r0 = this.approveList;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    @NotNull
    public String toString() {
        return "GroupApproveList(approveList=" + this.approveList + ')';
    }
}
