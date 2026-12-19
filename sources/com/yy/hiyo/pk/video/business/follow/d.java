package com.yy.hiyo.pk.video.business.follow;

import android.view.View;
import com.yy.appbase.data.relation.RelationInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface d extends com.yy.hiyo.mvp.base.g<b> {
    void D9(@NotNull String r1);

    @NotNull
    int[] M5(boolean r1);

    void Nb(@NotNull String r1);

    boolean R6();

    boolean W2();

    void X5(@NotNull RelationInfo r1, boolean r2);

    @NotNull
    View getView();

    void s4(@NotNull String r1, int r2);

    void setOwnerOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r1);

    void setViewCallback(@NotNull c r1);

    void z1(@NotNull RelationInfo r1);

    void z9(@NotNull String r1, int r2);
}
