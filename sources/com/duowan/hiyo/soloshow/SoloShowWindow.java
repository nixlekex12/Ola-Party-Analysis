package com.duowan.hiyo.soloshow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class SoloShowWindow extends DefaultWindow {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.duowan.hiyo.soloshow.base.g a;

    @NotNull
    private final SoloShowController b;

    @NotNull
    private final com.duowan.hiyo.soloshow.databinding.e c;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public SoloShowWindow(@NotNull com.duowan.hiyo.soloshow.base.g r4, @NotNull Context r5, @NotNull SoloShowController r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "controller");
        super(r5, r6, "SoloShowWindow");
        this.a = r4;
        this.b = r6;
        ViewGroup r7 = getBaseLayer();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.duowan.hiyo.soloshow.databinding.e r9 = com.duowan.hiyo.soloshow.databinding.e.c(r1, r7, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(baseLayer…owWindowBinding::inflate)");
        this.c = r9;
        SoloShowController r10 = this.b;
        com.duowan.hiyo.soloshow.base.g r11 = this.a;
        YYFrameLayout r12 = r9.b;
        e0 r0 = getPanelLayer();
        Intrinsics.checkNotNullExpressionValue(r0, "panelLayer");
        r10.BO(r11, r12, r0);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r13 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r9 = com.duowan.hiyo.soloshow.databinding.e.c(r13, r7, true);
        goto L7
    }

    public final boolean getGameInterceptBackKey() {
        return this.d;
    }

    @NotNull
    public final com.duowan.hiyo.soloshow.base.g getParam() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    public final void setGameInterceptBackKey(boolean r1) {
        this.d = r1;
    }
}
