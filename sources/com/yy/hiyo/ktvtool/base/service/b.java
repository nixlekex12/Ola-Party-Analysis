package com.yy.hiyo.ktvtool.base.service;

import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.base.bean.KTV3dData;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    @NotNull
    KTVRoomSongInfo a();

    void b();

    @NotNull
    List<KTVRoomSongInfo> c();

    boolean d();

    @NotNull
    a e();

    @NotNull
    KTV3dData getData();
}
