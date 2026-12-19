package com.yy.im.module.room.game;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ImGameModuleData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final c enterParams;

    @KvoFieldAnnotation(name = "party_game_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<com.yy.im.module.room.game.partygame.a> partyGameList;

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

    public ImGameModuleData() {
        this.partyGameList = new com.yy.base.event.kvo.list.a(this, "party_game_list");
        this.enterParams = new c(0, null, false, 7, null);
    }

    @NotNull
    public final c getEnterParams() {
        return this.enterParams;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.im.module.room.game.partygame.a> getPartyGameList() {
        return this.partyGameList;
    }
}
