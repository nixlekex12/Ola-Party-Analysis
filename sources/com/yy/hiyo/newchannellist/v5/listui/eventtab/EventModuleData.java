package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import com.yy.hiyo.newchannellist.ListTab;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.ECategory;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class EventModuleData extends com.yy.base.event.kvo.e {

    @NotNull
    private List<? extends com.yy.hiyo.newchannellist.l> events;

    @NotNull
    private ListTab tab;

    public EventModuleData() {
        this.tab = new ListTab(0, "", ECategory.UNRECOGNIZED.getValue(), false, false, 24, null);
        this.events = r.m();
    }

    @NotNull
    public final List<com.yy.hiyo.newchannellist.l> getEvents() {
        return this.events;
    }

    @NotNull
    public final ListTab getTab() {
        return this.tab;
    }

    public final void setEvents(@NotNull List<? extends com.yy.hiyo.newchannellist.l> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.events = r2;
    }

    public final void setTab(@NotNull ListTab r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.tab = r2;
    }
}
