package com.yy.hiyo.ktvtool.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class KTV3dData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final SingingSong curSinging;

    @KvoFieldAnnotation(name = "kvo_is_expand")
    private boolean isExpand;

    @KvoFieldAnnotation(name = "kvo_is_headset_in")
    private boolean isHeadset;

    @KvoFieldAnnotation(name = "kvo_is_in_ear_mode")
    private boolean isInEarMode;

    @KvoFieldAnnotation(name = "kvo_is_paused")
    private boolean isPaused;

    @KvoFieldAnnotation(name = "kvo_last_song")
    @Nullable
    private KTVRoomSongInfo lastSong;

    @KvoFieldAnnotation(name = "kvo_panel_state")
    @NotNull
    private PanelState panelState;

    @NotNull
    private final Permission permission;

    @KvoFieldAnnotation(name = "kvo_song_size")
    private int songSize;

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

    public KTV3dData() {
        this.panelState = PanelState.NO_SONG;
        this.isExpand = true;
        this.curSinging = new SingingSong();
        this.permission = new Permission();
    }

    @NotNull
    public final SingingSong getCurSinging() {
        return this.curSinging;
    }

    @Nullable
    public final KTVRoomSongInfo getLastSong() {
        return this.lastSong;
    }

    @NotNull
    public final PanelState getPanelState() {
        return this.panelState;
    }

    @NotNull
    public final Permission getPermission() {
        return this.permission;
    }

    public final int getSongSize() {
        return this.songSize;
    }

    public final boolean isExpand() {
        return this.isExpand;
    }

    public final boolean isHeadset() {
        return this.isHeadset;
    }

    public final boolean isInEarMode() {
        return this.isInEarMode;
    }

    public final boolean isPaused() {
        return this.isPaused;
    }

    public final void setExpand(boolean r2) {
        setValue("kvo_is_expand", Boolean.valueOf(r2));
    }

    public final void setHeadset(boolean r2) {
        setValue("kvo_is_headset_in", Boolean.valueOf(r2));
    }

    public final void setInEarMode(boolean r2) {
        setValue("kvo_is_in_ear_mode", Boolean.valueOf(r2));
    }

    public final void setLastSong(@Nullable KTVRoomSongInfo r2) {
        setValue("kvo_last_song", r2);
    }

    public final void setPanelState(@NotNull PanelState r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_panel_state", r2);
    }

    public final void setPaused(boolean r2) {
        setValue("kvo_is_paused", Boolean.valueOf(r2));
    }

    public final void setSongSize(int r2) {
        setValue("kvo_song_size", Integer.valueOf(r2));
    }
}
