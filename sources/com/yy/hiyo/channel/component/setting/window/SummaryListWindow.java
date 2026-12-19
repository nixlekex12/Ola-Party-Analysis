package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.controller.o0;
import com.yy.hiyo.channel.component.setting.page.u3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class SummaryListWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final u3 a;

    public SummaryListWindow(@NotNull Context r2, @NotNull o0 r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "mController");
        super(r2, r3, "GroupSummaryList");
        u3 r0 = new u3(r2, r3);
        this.a = r0;
        getBaseLayer().addView(r0);
    }

    @NotNull
    public final u3 getPage() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
