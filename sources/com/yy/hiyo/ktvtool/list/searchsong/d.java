package com.yy.hiyo.ktvtool.list.searchsong;

import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface d extends com.yy.appbase.basecontract.b<c> {
    void C8(int r1);

    void F0(List<KTVMusicInfo> r1);

    void I(List<KTVMusicInfo> r1, boolean r2, boolean r3);

    void L0(List<String> r1);

    void h6(List<KTVMusicInfo> r1, boolean r2, boolean r3);

    void hideLoading();

    void hideNoData();

    void q0();

    void showLoading();
}
