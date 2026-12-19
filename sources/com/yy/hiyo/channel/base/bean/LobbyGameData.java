package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class LobbyGameData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_lobby_game_data_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<x1> gameList;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public LobbyGameData() {
        this.gameList = new com.yy.base.event.kvo.list.a(this, "kvo_lobby_game_data_list");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<x1> getGameList() {
        return this.gameList;
    }

    public final void setGameList(@NotNull com.yy.base.event.kvo.list.a<x1> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameList = r2;
    }
}
