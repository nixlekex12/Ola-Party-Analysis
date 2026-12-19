package com.yy.hiyo.im.session.base;

import com.yy.base.event.kvo.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class SessionModuleData extends e {

    @NotNull
    private final RedPoint friendRedPoint;

    @NotNull
    private final RedPoint panelRedPoint;

    @NotNull
    private final RedPoint sessionRedPoint;

    @NotNull
    private final RedPoint totalRedPoint;

    public SessionModuleData() {
        this.sessionRedPoint = new RedPoint();
        this.friendRedPoint = new RedPoint();
        this.totalRedPoint = new RedPoint();
        this.panelRedPoint = new RedPoint();
    }

    @NotNull
    public final RedPoint getFriendRedPoint() {
        return this.friendRedPoint;
    }

    @NotNull
    public final RedPoint getPanelRedPoint() {
        return this.panelRedPoint;
    }

    @NotNull
    public final RedPoint getSessionRedPoint() {
        return this.sessionRedPoint;
    }

    @NotNull
    public final RedPoint getTotalRedPoint() {
        return this.totalRedPoint;
    }
}
