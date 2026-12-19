package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class MyJoinChannel {

    @NotNull
    private final String avatar;

    @NotNull
    private final String groupId;
    private final boolean isTransToClient;
    private final int memberNum;

    @NotNull
    private final String name;

    public MyJoinChannel(@NotNull String r2, @NotNull String r3, @NotNull String r4, boolean r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "groupId");
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "avatar");
        this.groupId = r2;
        this.name = r3;
        this.avatar = r4;
        this.isTransToClient = r5;
        this.memberNum = r6;
    }

    public /* synthetic */ MyJoinChannel(String r7, String r8, String r9, boolean r10, int r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 16) == 0) goto L5;
        int r5 = 0;
    L6:
        this(r7, r8, r9, r10, r5);
        return;
    L5:
        r5 = r11;
        goto L6
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getGroupId() {
        return this.groupId;
    }

    public final int getMemberNum() {
        return this.memberNum;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean isTransToClient() {
        return this.isTransToClient;
    }
}
