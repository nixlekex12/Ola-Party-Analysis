package com.yy.game.gamemodule.simplegame.single.list.request;

import com.yy.hiyo.game.base.bean.SingleGameListItem;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    void a();

    void onError(Exception r1);

    void onSuccess(List<SingleGameListItem> r1);
}
