package com.yy.hiyo.channel.plugins.voiceroom.plugin.ktv;

import androidx.annotation.Nullable;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class IKTVPluginPresenter extends AbsPluginPresenter {
    public IKTVPluginPresenter() {
    }

    public abstract void tf();

    @Nullable
    @NotNull
    public abstract KTVRoomSongInfo uf();

    public abstract void vf(@org.jetbrains.annotations.Nullable String r1, long r2, int r4);
}
