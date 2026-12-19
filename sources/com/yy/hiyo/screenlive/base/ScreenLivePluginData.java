package com.yy.hiyo.screenlive.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.channel.srv.share.Status;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ScreenLivePluginData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "Kvo_anchor_action")
    private int anchorAction;

    @KvoFieldAnnotation(name = "Kvo_live_status")
    private int liveStatus;

    @KvoFieldAnnotation(name = "Kvo_uid")
    private long livingUid;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a(int r3) {
            if (r3 != Status.S_NONE.getValue()) goto L6;
            return 0;
        L6:
            if (r3 != Status.S_SHARING.getValue()) goto L9;
            return 1;
        L9:
            if (r3 != Status.S_PAUSE.getValue()) goto L12;
            return 2;
        L12:
            if (r3 != Status.S_NOT_IN_SHARE.getValue()) goto L17;
            return 3;
        L17:
            return 0;
        }
    }

    static {
        Companion = new a(null);
    }

    public ScreenLivePluginData() {
    }

    public final int getAnchorAction() {
        return this.anchorAction;
    }

    public final int getLiveStatus() {
        return this.liveStatus;
    }

    public final long getLivingUid() {
        return this.livingUid;
    }

    public final void notifyStart() {
        notifyKvoEvent("Kvo_anchor_action", 1);
    }

    public final void setAnchorAction(int r1) {
        this.anchorAction = r1;
    }

    public final void setLiveStatus(int r1) {
        this.liveStatus = r1;
    }

    public final void setLivingUid(long r1) {
        this.livingUid = r1;
    }
}
