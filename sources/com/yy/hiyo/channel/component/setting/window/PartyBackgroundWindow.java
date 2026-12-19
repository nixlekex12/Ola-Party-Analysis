package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.component.setting.page.s2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class PartyBackgroundWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final s2 a;

    public PartyBackgroundWindow(@NotNull Context r2, @NotNull g0 r3, @NotNull com.yy.hiyo.channel.component.setting.callback.c r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        Intrinsics.checkNotNullParameter(r4, "bgCallback");
        super(r2, r3, "PartyBackgroundWindow");
        s2 r5 = new s2(r2, r4);
        this.a = r5;
        getBaseLayer().addView(r5);
    }

    @NotNull
    public final s2 getPage() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
