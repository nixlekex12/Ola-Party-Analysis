package com.yy.hiyo.teamup.list.event;

import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends com.yy.appbase.common.event.a {

    @NotNull
    private final TeamUpFilter a;

    @NotNull
    public final TeamUpFilter a() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "OnFilterTitleClick()";
    }
}
