package com.yy.hiyo.im.session.base.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameHistoryData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_last_game_history")
    @Nullable
    private d lastGameHistoryData;

    @KvoFieldAnnotation(name = "kvo_play_together_list")
    @NotNull
    private List<e> list;

    @KvoFieldAnnotation(name = "kvo_play_online")
    private int onlineNum;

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

    public GameHistoryData() {
        this.list = new ArrayList();
    }

    @Nullable
    public final d getLastGameHistoryData() {
        return this.lastGameHistoryData;
    }

    @NotNull
    public final List<e> getList() {
        return this.list;
    }

    public final int getOnlineNum() {
        return this.onlineNum;
    }

    public final void reset() {
        setOnlineNum(0);
        setLastGameHistoryData(null);
        setList(new ArrayList());
    }

    public final void setLastGameHistoryData(@Nullable d r2) {
        setValue("kvo_last_game_history", r2);
    }

    public final void setList(@NotNull List<e> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_play_together_list", r2);
    }

    public final void setOnlineNum(int r2) {
        setValue("kvo_play_online", Integer.valueOf(r2));
    }
}
