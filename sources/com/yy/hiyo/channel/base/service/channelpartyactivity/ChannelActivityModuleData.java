package com.yy.hiyo.channel.base.service.channelpartyactivity;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.event.kvo.map.s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.ActStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelActivityModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private ActInfo activity;

    @KvoFieldAnnotation(name = "activity_state")
    private int activityState;

    @KvoFieldAnnotation(name = "red_point_map")
    @NotNull
    private final s<String, Boolean> redPointMap;

    @KvoFieldAnnotation(name = "kvo_room_channel_activity")
    @Nullable
    private ActInfo roomActivityInfo;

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

    public ChannelActivityModuleData() {
        this.activityState = ActStatus.UNRECOGNIZED.getValue();
        this.redPointMap = new s(this, "red_point_map");
    }

    @Nullable
    public final ActInfo getActivity() {
        return this.activity;
    }

    public final int getActivityState() {
        return this.activityState;
    }

    @NotNull
    public final s<String, Boolean> getRedPointMap() {
        return this.redPointMap;
    }

    @Nullable
    public final ActInfo getRoomActivityInfo() {
        return this.roomActivityInfo;
    }

    public final void setActivity(@Nullable ActInfo r1) {
        this.activity = r1;
    }

    public final void setActivityState(int r1) {
        this.activityState = r1;
    }

    public final void setRoomActivityInfo(@Nullable ActInfo r1) {
        this.roomActivityInfo = r1;
        notifyKvoEvent("kvo_room_channel_activity");
    }
}
