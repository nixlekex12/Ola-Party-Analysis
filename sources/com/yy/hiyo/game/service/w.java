package com.yy.hiyo.game.service;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.game.base.IMGameCancelReqBean;
import com.yy.hiyo.game.base.IMGameReqBean;
import com.yy.hiyo.game.base.IMPKAcceptReqBean;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public interface w {
    void EL(@NonNull com.yy.hiyo.game.service.callback.j r1);

    void Ic(@NonNull IMGameCancelReqBean r1, @NonNull String r2, @Nullable com.yy.hiyo.game.service.callback.j r3);

    void XA(@NonNull com.yy.hiyo.game.service.callback.j r1);

    void YN(@NonNull IMGameCancelReqBean r1, @NonNull String r2, boolean r3, @Nullable com.yy.hiyo.game.service.callback.j r4);

    void Yk(@NonNull IMGameReqBean r1, @Nullable com.yy.hiyo.game.service.callback.j r2, boolean r3, Map<String, Object> r4);

    void mO(@NonNull IMPKAcceptReqBean r1, @Nullable com.yy.hiyo.game.service.callback.j r2);

    void rj(@NonNull IMGameReqBean r1, @Nullable com.yy.hiyo.game.service.callback.j r2);
}
