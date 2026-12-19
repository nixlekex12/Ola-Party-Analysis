package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service;

import com.yy.base.event.fw.FWEventActionKey;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private RoomState a;

    @NotNull
    private String b;
    private long c;

    @NotNull
    private String d;

    @NotNull
    private MatchType e;
    private long f;

    public a() {
        this.a = RoomState.None;
        this.b = "";
        this.d = "";
        this.e = MatchType.None;
    }

    @NotNull
    public final RoomState a() {
        return this.a;
    }

    public final void b(@NotNull MatchType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void d(long r1) {
        this.c = r1;
    }

    public final void e(long r1) {
        this.f = r1;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void g(@NotNull RoomState r4) {
        Intrinsics.checkNotNullParameter(r4, "value");
        this.a = r4;
        com.yy.base.event.fw.b.l(this, FWEventActionKey.FWAction_On_WorldFightingStateChange, new Object[]{r4});
    }
}
