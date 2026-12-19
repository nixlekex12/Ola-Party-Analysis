package com.yy.hiyo.ktvtool.list.searchsong;

import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import net.ihago.ktv.api.search.SearchType;

/* JADX INFO: loaded from: classes8.dex */
public interface c extends com.yy.appbase.basecontract.a {
    boolean F();

    void a0(String r1);

    void clearSearchHistory();

    void n();

    void o1();

    void r0(String r1, boolean r2, SearchType r3);

    void stop();

    boolean u0();

    void wa(KTVMusicInfo r1);

    void z1(boolean r1);
}
