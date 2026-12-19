package com.yy.hiyo.plugintools.common.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.proto.RoomPluginType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ToolPanelRulesBean extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_bg_res")
    @Nullable
    private com.yy.hiyo.dyres.inner.d bgRes;

    @NotNull
    private final com.yy.hiyo.dyres.inner.d resource;
    private final boolean showImage;

    @NotNull
    private final RoomPluginType type;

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

    public ToolPanelRulesBean(@NotNull RoomPluginType r2, @NotNull com.yy.hiyo.dyres.inner.d r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "resource");
        this.type = r2;
        this.resource = r3;
        this.showImage = r4;
    }

    public /* synthetic */ ToolPanelRulesBean(RoomPluginType r1, com.yy.hiyo.dyres.inner.d r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = true;
    L5:
        this(r1, r2, r3);
    }

    @Nullable
    public final com.yy.hiyo.dyres.inner.d getBgRes() {
        return this.bgRes;
    }

    @NotNull
    public final com.yy.hiyo.dyres.inner.d getResource() {
        return this.resource;
    }

    public final boolean getShowImage() {
        return this.showImage;
    }

    @NotNull
    public final RoomPluginType getType() {
        return this.type;
    }

    public final void setBgRes(@Nullable com.yy.hiyo.dyres.inner.d r2) {
        setValue("kvo_bg_res", r2);
    }
}
