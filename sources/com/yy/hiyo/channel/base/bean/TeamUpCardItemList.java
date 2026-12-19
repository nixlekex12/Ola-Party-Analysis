package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TeamUpCardItemList extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_team_up_card_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<z1> gameInfoList;

    @KvoFieldAnnotation(name = "kvo_source_team_up_card_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<z1> sourceInfoList;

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

    public TeamUpCardItemList() {
        this.gameInfoList = new com.yy.base.event.kvo.list.a(this, "kvo_team_up_card_list");
        this.sourceInfoList = new com.yy.base.event.kvo.list.a(this, "kvo_source_team_up_card_list");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<z1> getGameInfoList() {
        return this.gameInfoList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<z1> getSourceInfoList() {
        return this.sourceInfoList;
    }
}
