package com.yy.hiyo.channel.cbase.module.ktv.room;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomData;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.c;
import java.util.List;
import net.ihago.money.api.interact.GuideNotify;

/* JADX INFO: loaded from: classes6.dex */
public interface b {
    void addSong(@NonNull String r1, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> r2);

    boolean canAddSong();

    void deleteSong(@NonNull String r1, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> r2);

    void downStage();

    void fetchKTVRoomOrderedSongList(@Nullable com.yy.hiyo.channel.cbase.module.ktv.a<c> r1);

    KTVRoomData getCurrentKTVRoomData();

    List<KTVRoomSongInfo> getKTVRoomSongInfoList();

    List<KTVRoomSongInfo> getMySongList();

    boolean hasHeadset();

    boolean hasWhiteRoomConfig();

    boolean isMySong(String r1);

    void pauseSong(@NonNull String r1, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> r2);

    void registerAddSongNotify(a<KTVRoomSongInfo> r1);

    void registerDelSongNotify(a<List<com.yy.hiyo.channel.cbase.module.ktv.bean.b>> r1);

    void registerKtvGiftNotify(a<GuideNotify> r1);

    void registerSetTopSongNotify(a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> r1);

    void registerTerminateSongNotify(a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> r1);

    void setHeadset(boolean r1);

    void setSongTop(@NonNull String r1, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> r2);

    void startSong(@NonNull String r1, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> r2);

    void terminateSong(@NonNull String r1, int r2, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> r3);

    void unRegisterAddSongNotify(a<KTVRoomSongInfo> r1);

    void unRegisterDelSongNotify(a<List<com.yy.hiyo.channel.cbase.module.ktv.bean.b>> r1);

    void unRegisterKtvGiftNotify(a<GuideNotify> r1);

    void unRegisterSetTopSongNotify(a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> r1);

    void unRegisterTerminateSongNotify(a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> r1);
}
