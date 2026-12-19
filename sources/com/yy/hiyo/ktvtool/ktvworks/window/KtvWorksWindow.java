package com.yy.hiyo.ktvtool.ktvworks.window;

import com.yy.appbase.room.b;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.ktvtool.ktvworks.controller.a;
import com.yy.hiyo.ktvtool.ktvworks.page.d;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class KtvWorksWindow extends DefaultWindow implements b {

    @Nullable
    private d a;

    public KtvWorksWindow(@NotNull h r3, @NotNull a r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "controller");
        super(r3.getContext(), r4, "KtvWorksWindow");
        this.a = new d(r3, true);
        getBaseLayer().addView(this.a);
    }

    @Nullable
    public final d getPage() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
