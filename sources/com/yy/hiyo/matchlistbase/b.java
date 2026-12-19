package com.yy.hiyo.matchlistbase;

import com.yy.framework.core.m;
import com.yy.hiyo.matchlistbase.callback.d;
import com.yy.hiyo.matchlistbase.card.MatchType;
import com.yy.webservice.event.JsEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface b extends com.hgrouter.service.b {
    @NotNull
    JsEvent[] F(@NotNull m r1);

    void KB(long r1, @Nullable d r3);

    void Kr(@NotNull MatchType r1, @NotNull com.yy.hiyo.matchlistbase.card.a r2);

    void Vr(long r1, @Nullable com.yy.hiyo.matchlistbase.callback.b r3);

    boolean Y7();

    void dB(@Nullable com.yy.hiyo.matchlistbase.ac.a r1);

    void fJ(long r1, @Nullable com.yy.hiyo.matchlistbase.callback.c r3);

    @NotNull
    MatchInfoData getData();

    void m();

    void tn();

    void xz(@NotNull String r1);
}
