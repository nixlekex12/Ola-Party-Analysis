package com.yy.hiyo.ktvtool.base.inter.download;

import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.ktvtool.base.callback.g;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    int checkInstrumentalVaild(KTVMusicInfo r1);

    String getLocalInstrumentalFilePath(KTVMusicInfo r1);

    String getLocalLyricFilePath(KTVMusicInfo r1);

    String getLocalRhythmFilePath(KTVMusicInfo r1);

    void registerKTVDonwloadListener(@Nonnull g r1);

    void unRegisterKTVDonwloadListener(@Nonnull g r1);
}
