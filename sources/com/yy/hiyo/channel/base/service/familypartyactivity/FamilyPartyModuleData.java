package com.yy.hiyo.channel.base.service.familypartyactivity;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.money.api.familyparty.Act;
import net.ihago.money.api.familyparty.ActStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyPartyModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private Act activity;

    @KvoFieldAnnotation(name = "state")
    private int activityState;

    @KvoFieldAnnotation(name = "kvo_my_activity")
    @Nullable
    private com.yy.hiyo.channel.base.service.familypartyactivity.a myActivityInfo;

    @KvoFieldAnnotation(name = "kvo_room_activity")
    @Nullable
    private com.yy.hiyo.channel.base.service.familypartyactivity.a roomActivityInfo;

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

    public FamilyPartyModuleData() {
        this.activityState = ActStatus.UNRECOGNIZED.getValue();
    }

    @Nullable
    public final Act getActivity() {
        return this.activity;
    }

    public final int getActivityState() {
        return this.activityState;
    }

    @Nullable
    public final com.yy.hiyo.channel.base.service.familypartyactivity.a getMyActivityInfo() {
        return this.myActivityInfo;
    }

    @Nullable
    public final com.yy.hiyo.channel.base.service.familypartyactivity.a getRoomActivityInfo() {
        return this.roomActivityInfo;
    }

    public final void setActivity(@Nullable Act r1) {
        this.activity = r1;
    }

    public final void setActivityState(int r1) {
        this.activityState = r1;
    }

    public final void setMyActivityInfo(@Nullable com.yy.hiyo.channel.base.service.familypartyactivity.a r1) {
        this.myActivityInfo = r1;
        notifyKvoEvent("kvo_my_activity");
    }

    public final void setRoomActivityInfo(@Nullable com.yy.hiyo.channel.base.service.familypartyactivity.a r1) {
        this.roomActivityInfo = r1;
        notifyKvoEvent("kvo_room_activity");
    }
}
