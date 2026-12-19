package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ScreenLiveData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_continue_live")
    private final boolean continueLive;

    @KvoFieldAnnotation(name = "kvo_bubble_msg")
    @Nullable
    private BaseImMsg curMsg;

    @KvoFieldAnnotation(name = "kvo_live_status")
    private int liveStatus;

    @KvoFieldAnnotation(name = "kvo_uid")
    private long livingUid;

    @KvoFieldAnnotation(name = "kvo_bubble_msg_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<BaseImMsg> msgList;

    @KvoFieldAnnotation(name = "kvo_pause_live")
    private final boolean pauseLive;

    @KvoFieldAnnotation(name = "kvo_start_live")
    private final boolean startLive;

    @KvoFieldAnnotation(name = "kvo_stop_live")
    private final boolean stopLive;

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State HIDE = null;
        public static final State SHOW = null;

        private static final /* synthetic */ State[] $values() {
            return new State[]{SHOW, HIDE};
        }

        static {
            SHOW = new State("SHOW", 0);
            HIDE = new State("HIDE", 1);
            $VALUES = $values();
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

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

    public ScreenLiveData() {
        this.msgList = new com.yy.base.event.kvo.list.a(this, "kvo_bubble_msg_list");
    }

    public final void continueLive() {
        notifyKvoEvent("kvo_continue_live");
    }

    public final boolean getContinueLive() {
        return this.continueLive;
    }

    @Nullable
    public final BaseImMsg getCurMsg() {
        return this.curMsg;
    }

    public final int getLiveStatus() {
        return this.liveStatus;
    }

    public final long getLivingUid() {
        return this.livingUid;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<BaseImMsg> getMsgList() {
        return this.msgList;
    }

    public final boolean getPauseLive() {
        return this.pauseLive;
    }

    public final boolean getStartLive() {
        return this.startLive;
    }

    public final boolean getStopLive() {
        return this.stopLive;
    }

    public final void pauseLive() {
        notifyKvoEvent("kvo_pause_live");
    }

    public final void setCurMsg(@Nullable BaseImMsg r1) {
        this.curMsg = r1;
    }

    public final void setLiveStatus(int r2) {
        setValue("kvo_live_status", Integer.valueOf(r2));
    }

    public final void setLivingUid(long r1) {
        setValue("kvo_uid", Long.valueOf(r1));
    }

    public final void startLive() {
        notifyKvoEvent("kvo_start_live");
    }

    public final void stopLive() {
        notifyKvoEvent("kvo_stop_live");
    }
}
