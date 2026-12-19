package com.yy.game.gamemodule.pkgame.tools;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class PkGameTools extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "boss")
    @NotNull
    private ToolsBoss boss;

    @KvoFieldAnnotation(name = "onReceiveItemEvent")
    @Nullable
    private com.yy.game.gamemodule.pkgame.tools.a onReceiveItemEvent;

    @KvoFieldAnnotation(name = "onSendItemEvent")
    @Nullable
    private com.yy.game.gamemodule.pkgame.tools.a onSendItemEvent;

    @NotNull
    private final e pkInfo;

    @NotNull
    private final List<g> receiveList;
    private long resultBarDuration;

    @NotNull
    private List<String> resultIdOrder;
    private long splashInkId;

    @KvoFieldAnnotation(name = "tools")
    @NotNull
    private List<f> tools;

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

    public PkGameTools(@NotNull e r10) {
        Intrinsics.checkNotNullParameter(r10, "pkInfo");
        this.pkInfo = r10;
        this.resultBarDuration = 4000;
        this.boss = new ToolsBoss(null, null, false, false, 15, null);
        this.tools = r.m();
        this.receiveList = new ArrayList();
        this.resultIdOrder = r.m();
    }

    @NotNull
    public final ToolsBoss getBoss() {
        return this.boss;
    }

    @Nullable
    public final com.yy.game.gamemodule.pkgame.tools.a getOnReceiveItemEvent() {
        return this.onReceiveItemEvent;
    }

    @Nullable
    public final com.yy.game.gamemodule.pkgame.tools.a getOnSendItemEvent() {
        return this.onSendItemEvent;
    }

    @NotNull
    public final e getPkInfo() {
        return this.pkInfo;
    }

    @NotNull
    public final List<g> getReceiveList() {
        return this.receiveList;
    }

    public final long getResultBarDuration() {
        return this.resultBarDuration;
    }

    @NotNull
    public final List<String> getResultIdOrder() {
        return this.resultIdOrder;
    }

    public final long getSplashInkId() {
        return this.splashInkId;
    }

    @NotNull
    public final List<f> getTools() {
        return this.tools;
    }

    public final void setBoss(@NotNull ToolsBoss r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("boss", r2);
    }

    public final void setOnReceiveItemEvent(@Nullable com.yy.game.gamemodule.pkgame.tools.a r2) {
        setValue("onReceiveItemEvent", r2);
        if (r2 == null) goto L6;
        this.receiveList.add(r2.a());
        return;
    }

    public final void setOnSendItemEvent(@Nullable com.yy.game.gamemodule.pkgame.tools.a r2) {
        setValue("onSendItemEvent", r2);
    }

    public final void setResultBarDuration(long r1) {
        this.resultBarDuration = r1;
    }

    public final void setResultIdOrder(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.resultIdOrder = r2;
    }

    public final void setSplashInkId(long r1) {
        this.splashInkId = r1;
    }

    public final void setTools(@NotNull List<f> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("tools", r2);
    }
}
