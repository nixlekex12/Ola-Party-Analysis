package com.yy.hiyo.ktvtool.base.callback;

import androidx.annotation.MainThread;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface g {
    @MainThread
    void a(KTVMusicInfo r1, String r2, long r3, long r5);

    @MainThread
    void b(KTVMusicInfo r1, String r2);

    @MainThread
    void c(KTVMusicInfo r1, String r2, String r3);

    @MainThread
    void d(KTVMusicInfo r1, String r2, String r3);
}
