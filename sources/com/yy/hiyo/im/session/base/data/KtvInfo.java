package com.yy.hiyo.im.session.base.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class KtvInfo extends com.yy.base.event.kvo.e {

    @NotNull
    private String currentSongName;

    public KtvInfo() {
        this.currentSongName = "";
    }

    @NotNull
    public final String getCurrentSongName() {
        return this.currentSongName;
    }

    public final void setCurrentSongName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.currentSongName = r2;
    }
}
