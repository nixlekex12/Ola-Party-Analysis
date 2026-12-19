package com.yy.hiyo.channel.module.recommend.v3.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class TopBoardData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_live_board_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<String> liveBoardList;

    @KvoFieldAnnotation(name = "kvo_party_board_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<String> partyBoardList;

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

    public TopBoardData() {
        this.partyBoardList = new com.yy.base.event.kvo.list.a(this, "kvo_party_board_list");
        this.liveBoardList = new com.yy.base.event.kvo.list.a(this, "kvo_live_board_list");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<String> getLiveBoardList() {
        return this.liveBoardList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<String> getPartyBoardList() {
        return this.partyBoardList;
    }

    public final void setLiveBoardList(@NotNull com.yy.base.event.kvo.list.a<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.liveBoardList = r2;
    }

    public final void setPartyBoardList(@NotNull com.yy.base.event.kvo.list.a<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.partyBoardList = r2;
    }
}
