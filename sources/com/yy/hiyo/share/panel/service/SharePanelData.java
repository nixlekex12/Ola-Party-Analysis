package com.yy.hiyo.share.panel.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.share.panel.SharePanelPageId;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SharePanelData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "panelCloseSignal")
    @NotNull
    private Object closePanelSignal;

    @KvoFieldAnnotation(name = "panelCurrentPageId")
    @NotNull
    private SharePanelPageId panelCurrentPageId;

    @KvoFieldAnnotation(name = "panelPageList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<SharePanelPageId> panelPageIdList;

    @KvoFieldAnnotation(name = "panelPlatform")
    @NotNull
    private com.yy.base.event.kvo.list.a<Integer> panelSharePlatformList;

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

    public SharePanelData() {
        this.panelSharePlatformList = new com.yy.base.event.kvo.list.a(this, "panelPlatform");
        this.panelCurrentPageId = SharePanelPageId.NONE;
        this.panelPageIdList = new com.yy.base.event.kvo.list.a(this, "panelPageList");
        this.closePanelSignal = new Object();
    }

    @NotNull
    public final Object getClosePanelSignal() {
        return this.closePanelSignal;
    }

    @NotNull
    public final SharePanelPageId getPanelCurrentPageId() {
        return this.panelCurrentPageId;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<SharePanelPageId> getPanelPageIdList() {
        return this.panelPageIdList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Integer> getPanelSharePlatformList() {
        return this.panelSharePlatformList;
    }

    public final void setClosePanelSignal(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("panelCloseSignal", r2);
    }

    public final void setPanelCurrentPageId(@NotNull SharePanelPageId r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("panelCurrentPageId", r2);
    }

    public final void setPanelSharePlatformList(@NotNull com.yy.base.event.kvo.list.a<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.panelSharePlatformList = r2;
    }
}
