package com.yy.hiyo.voice.base.offlinevoice;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class VoiceChatInfo extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;
    private final long duration;
    private boolean myself;

    @KvoFieldAnnotation(name = "progress")
    private long progress;

    @KvoFieldAnnotation(name = "progress_rate")
    private float progressRate;

    @KvoFieldAnnotation(name = "state")
    @NotNull
    private VoicePlayState state;

    @NotNull
    private String url;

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

    public VoiceChatInfo(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        this.url = r2;
        this.duration = r3;
        this.state = VoicePlayState.NONE;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final boolean getMyself() {
        return this.myself;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final float getProgressRate() {
        return this.progressRate;
    }

    @NotNull
    public final VoicePlayState getState() {
        return this.state;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final void setMyself(boolean r1) {
        this.myself = r1;
    }

    public final void setProgress(long r1) {
        setValue("progress", Long.valueOf(r1));
    }

    public final void setProgressRate(float r2) {
        setValue("progress_rate", Float.valueOf(r2));
    }

    public final void setState(@NotNull VoicePlayState r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("state", r2);
    }

    public final void setUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.url = r2;
    }
}
