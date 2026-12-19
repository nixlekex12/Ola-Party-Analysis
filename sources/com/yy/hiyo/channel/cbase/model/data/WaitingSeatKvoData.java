package com.yy.hiyo.channel.cbase.model.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.hiyo.channel.cbase.model.bean.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class WaitingSeatKvoData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_add_queue_user")
    private int addUserQueue;
    private long curTopGiftValue;

    @KvoFieldAnnotation(name = "kvo_has_entrance")
    private boolean hasEmptySeat;

    @KvoFieldAnnotation(name = "key_auto_invite")
    private boolean isAutoInviteSeatDown;

    @KvoFieldAnnotation(name = "kvo_white_room")
    private boolean isWhiteRoom;

    @KvoFieldAnnotation(name = "kvo_is_joined")
    private boolean joined;

    @KvoFieldAnnotation(name = "kvo_opened_queue_white")
    @Nullable
    private com.yy.hiyo.channel.cbase.model.data.a queueSeatConfig;

    @KvoFieldAnnotation(name = "key_role_type")
    private int roleType;

    @KvoFieldAnnotation(name = "kvo_waiting_queue")
    private int totalSize;

    @NotNull
    private final Map<Long, Long> waitingJumpQueueGiftInfo;
    private long waitingJumpQueueMinValue;

    @NotNull
    private final KvoPageList<c> waitingList;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public WaitingSeatKvoData() {
        this.waitingList = new KvoPageList();
        this.waitingJumpQueueGiftInfo = new LinkedHashMap();
        this.hasEmptySeat = true;
        this.isAutoInviteSeatDown = true;
    }

    public final void clear() {
        this.curTopGiftValue = 0;
        this.waitingJumpQueueGiftInfo.clear();
    }

    public final int getAddUserQueue() {
        return this.addUserQueue;
    }

    public final long getCurTopGiftValue() {
        return this.curTopGiftValue;
    }

    public final boolean getHasEmptySeat() {
        return this.hasEmptySeat;
    }

    public final boolean getJoined() {
        return this.joined;
    }

    @Nullable
    public final c getLastUser() {
        if (this.waitingList.datas.isEmpty() == false) goto L6;
        return null;
    L6:
        com.yy.base.event.kvo.list.a<c> r0 = this.waitingList.datas;
        Intrinsics.checkNotNullExpressionValue(r0, "waitingList.datas");
        return (c) r.t0(r0);
    }

    @Nullable
    public final com.yy.hiyo.channel.cbase.model.data.a getQueueSeatConfig() {
        return this.queueSeatConfig;
    }

    public final int getRoleType() {
        return this.roleType;
    }

    public final int getTotalSize() {
        return this.totalSize;
    }

    @NotNull
    public final Map<Long, Long> getWaitingJumpQueueGiftInfo() {
        return this.waitingJumpQueueGiftInfo;
    }

    public final long getWaitingJumpQueueMinValue() {
        return this.waitingJumpQueueMinValue;
    }

    @NotNull
    public final KvoPageList<c> getWaitingList() {
        return this.waitingList;
    }

    public final boolean isAutoInviteSeatDown() {
        return this.isAutoInviteSeatDown;
    }

    public final boolean isOpenedWaitingSeat() {
        com.yy.hiyo.channel.cbase.model.data.a r0 = this.queueSeatConfig;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.a());
    L7:
        return com.yy.appbase.extension.a.a(r1);
    L5:
        r1 = null;
        goto L7
    }

    public final boolean isWhiteRoom() {
        return this.isWhiteRoom;
    }

    public final void setAddUserQueue(int r2) {
        setValue("kvo_add_queue_user", Integer.valueOf(r2));
    }

    public final void setAutoInviteSeatDown(boolean r2) {
        setValue("key_auto_invite", Boolean.valueOf(r2));
    }

    public final void setCurTopGiftValue(long r1) {
        this.curTopGiftValue = r1;
    }

    public final void setHasEmptySeat(boolean r2) {
        setValue("kvo_has_entrance", Boolean.valueOf(r2));
    }

    public final void setJoined(boolean r2) {
        setValue("kvo_is_joined", Boolean.valueOf(r2));
    }

    public final void setQueueSeatConfig(@Nullable com.yy.hiyo.channel.cbase.model.data.a r2) {
        setValue("kvo_opened_queue_white", r2);
    }

    public final void setRoleType(int r2) {
        setValue("key_role_type", Integer.valueOf(r2));
    }

    public final void setTotalSize(int r2) {
        setValue("kvo_waiting_queue", Integer.valueOf(r2));
    }

    public final void setWaitingJumpQueueMinValue(long r1) {
        this.waitingJumpQueueMinValue = r1;
    }

    public final void setWhiteRoom(boolean r2) {
        setValue("kvo_white_room", Boolean.valueOf(r2));
    }
}
