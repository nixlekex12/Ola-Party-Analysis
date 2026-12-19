package com.yy.hiyo.channel.plugins.multivideo.view;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.config.x7;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends YYFrameLayout {

    @NotNull
    public static final a b = null;

    @NotNull
    private s a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public r(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = new s(r2);
    }

    public final void gc() {
        com.yy.base.logger.m.l("LightEffectContainer", "closeLightEffectView", new Object[0]);
        this.a.S();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hc(@NotNull x7 r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.base.logger.m.l("LightEffectContainer", "showLightEffectView", new Object[0]);
        this.a.T(r4, this);
    }
}
