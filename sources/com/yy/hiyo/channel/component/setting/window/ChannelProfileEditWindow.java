package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.controller.ChannelProfileEditController;
import com.yy.hiyo.channel.component.setting.page.z;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelProfileEditWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final kotlin.j a;

    public ChannelProfileEditWindow(@NotNull final Context r3, @NotNull final ChannelProfileEditController r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "controller");
        super(r3, r4, "ChannelProfileEditWindow");
        this.a = kotlin.k.a(LazyThreadSafetyMode.NONE, new ChannelProfileEditWindow$mPage$2(r3, r4));
        getBaseLayer().addView(getMPage());
    }

    private final z getMPage() {
        return (z) this.a.getValue();
    }

    @NotNull
    public final z getPage() {
        return getMPage();
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
