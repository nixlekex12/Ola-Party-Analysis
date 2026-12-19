package com.yy.hiyo.plugintools.throwthunder.data;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.plugintools.base.common.ToolSeatData;
import com.yy.hiyo.proto.RoomPluginType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.throwthunder.GameStatus;
import net.ihago.money.api.throwthunder.ThunderMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ThrowThunderData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "key_throw_thunder_mics")
    @NotNull
    private com.yy.base.event.kvo.list.a<Long> gameMics;

    @KvoFieldAnnotation(name = "key_throw_thunder_guide")
    @Nullable
    private com.yy.hiyo.plugintools.throwthunder.data.a guide;
    private boolean isShowedBurstAnim;

    @KvoFieldAnnotation(name = "key_throw_thunder_is_stand_up")
    private boolean isStandUp;
    private int readyInterval;

    @KvoFieldAnnotation(name = "key_throw_thunder_result")
    @Nullable
    private b result;

    @NotNull
    private final ToolSeatData seatData;

    @KvoFieldAnnotation(name = "key_throw_thunder_status")
    @NotNull
    private ThunderGameStatus status;

    @KvoFieldAnnotation(name = "key_throw_thunder_user")
    @Nullable
    private ThunderMsg thunderUser;

    @KvoFieldAnnotation(name = "key_throw_thunder_end_time")
    @Nullable
    private c thunderUserEndTime;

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

    public ThrowThunderData() {
        this.status = ThunderGameStatus.NONE;
        this.gameMics = new com.yy.base.event.kvo.list.a(this, "key_throw_thunder_mics");
        this.seatData = new ToolSeatData();
        this.readyInterval = 5;
    }

    public final void clearData() {
        this.isShowedBurstAnim = false;
        setStatus(ThunderGameStatus.NONE);
        setThunderUserEndTime(null);
        setThunderUser(null);
        setResult(null);
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Long> getGameMics() {
        return this.gameMics;
    }

    @Nullable
    public final com.yy.hiyo.plugintools.throwthunder.data.a getGuide() {
        return this.guide;
    }

    public final int getReadyInterval() {
        return this.readyInterval;
    }

    @Nullable
    public final b getResult() {
        return this.result;
    }

    @NotNull
    public final ToolSeatData getSeatData() {
        return this.seatData;
    }

    @NotNull
    public final ThunderGameStatus getStatus() {
        return this.status;
    }

    @Nullable
    public final ThunderMsg getThunderUser() {
        return this.thunderUser;
    }

    @Nullable
    public final c getThunderUserEndTime() {
        return this.thunderUserEndTime;
    }

    public final boolean isGaming() {
        ThunderGameStatus r0 = this.status;
        if (r0 != ThunderGameStatus.READY) goto L5;
    L10:
        return true;
    L5:
        if (r0 == ThunderGameStatus.PLAYING) goto L10;
        if (r0 == ThunderGameStatus.SHOW_RESULT) goto L10;
        return false;
    }

    public final boolean isPlaying() {
        if (this.status != ThunderGameStatus.PLAYING) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isShowedBurstAnim() {
        return this.isShowedBurstAnim;
    }

    public final boolean isStandUp() {
        return this.isStandUp;
    }

    public final void setGameMics(@NotNull com.yy.base.event.kvo.list.a<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameMics = r2;
    }

    public final void setGuide(@Nullable com.yy.hiyo.plugintools.throwthunder.data.a r2) {
        setValue("key_throw_thunder_guide", r2);
    }

    public final void setReadyInterval(int r1) {
        this.readyInterval = r1;
    }

    public final void setResult(@Nullable b r2) {
        setValue("key_throw_thunder_result", r2);
    }

    public final void setShowedBurstAnim(boolean r1) {
        this.isShowedBurstAnim = r1;
    }

    public final void setStandUp(boolean r2) {
        setValue("key_throw_thunder_is_stand_up", Boolean.valueOf(r2));
    }

    public final void setStatus(@NotNull ThunderGameStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_throw_thunder_status", r2);
    }

    public final void setThunderUser(@Nullable ThunderMsg r2) {
        setValue("key_throw_thunder_user", r2);
    }

    public final void setThunderUserEndTime(@Nullable c r2) {
        setValue("key_throw_thunder_end_time", r2);
    }

    public final void status2ThunderGameStatus(int r5) {
        if (r5 != GameStatus.GameNone.getValue()) goto L7;
        ThunderGameStatus r6 = ThunderGameStatus.NONE;
    L5:
        setStatus(r6);
        return;
    L7:
        if (r5 != GameStatus.ReadyGame.getValue()) goto L9;
        this.isShowedBurstAnim = false;
        ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).iG(RoomPluginType.RPT_THROWTHUNDER.getValue());
        r6 = ThunderGameStatus.READY;
        goto L5
    L9:
        boolean r3 = true;
        if (r5 != GameStatus.GameStart.getValue()) goto L13;
    L16:
        if (r3 == false) goto L19;
        ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).iG(RoomPluginType.RPT_THROWTHUNDER.getValue());
        r6 = ThunderGameStatus.PLAYING;
        goto L5
    L19:
        if (r5 != GameStatus.GameOver.getValue()) goto L22;
        this.isShowedBurstAnim = false;
        ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).iG(RoomPluginType.RPT_THROWTHUNDER.getValue());
        r6 = ThunderGameStatus.SHOW_RESULT;
        goto L5
    L22:
        if (r5 != GameStatus.ForceGameOver.getValue()) goto L26;
        setStatus(ThunderGameStatus.OVER);
        ((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).fm(RoomPluginType.RPT_THROWTHUNDER.getValue());
        return;
    L26:
        return;
    L13:
        if (r5 == GameStatus.GamePrgChange.getValue()) goto L16;
        r3 = false;
        goto L16
    }
}
