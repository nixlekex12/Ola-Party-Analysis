package com.yy.hiyo.ktvtool.base.inter.record;

import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.base.inter.record.a$a, reason: collision with other inner class name */
    public interface InterfaceC1983a {
        void e(@NotNull String r1, @NotNull KTVRoomSongInfo r2);
    }

    void cancelRecord();

    boolean getNeedRecordSong();

    boolean hasRecordPermission();

    boolean isRecording();

    void setKtvRecordListener(@Nullable InterfaceC1983a r1);

    void setNeedRecordSong(boolean r1);

    void startRecord();

    void stopRecord();
}
