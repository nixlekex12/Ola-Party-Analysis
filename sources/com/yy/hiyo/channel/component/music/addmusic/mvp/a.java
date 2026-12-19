package com.yy.hiyo.channel.component.music.addmusic.mvp;

import androidx.lifecycle.LiveData;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.hiyo.mvp.base.e;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface a extends e {
    LiveData<List<MusicPlaylistDBBean>> N3(boolean r1);

    void O();

    void exit();

    void k0(List<MusicPlaylistDBBean> r1);

    void s2(List<MusicPlaylistDBBean> r1);
}
