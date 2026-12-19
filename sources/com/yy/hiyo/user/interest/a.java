package com.yy.hiyo.user.interest;

import com.yy.hiyo.user.interest.callback.c;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends com.hgrouter.service.b {
    boolean Ek();

    void Od(@Nullable List<String> r1, @Nullable c r2);

    @NotNull
    InterestLabelModuleData a();

    void jb(int r1, @Nullable com.yy.hiyo.user.interest.callback.b r2);

    void tf(@Nullable com.yy.hiyo.user.interest.callback.a r1);

    void wC(@Nullable com.yy.hiyo.user.interest.callback.a r1);
}
