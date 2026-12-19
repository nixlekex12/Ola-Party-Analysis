package com.yy.hiyo.channel.component.setting.window;

import android.annotation.SuppressLint;
import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.component.setting.callback.s;
import com.yy.hiyo.channel.component.setting.callback.y;
import com.yy.hiyo.channel.component.setting.page.z3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class AddChannelMasterListWindow extends DefaultWindow implements com.yy.appbase.room.b, y {

    @NotNull
    private z3 a;

    public AddChannelMasterListWindow(@NotNull Context r2, @NotNull g0 r3, @NotNull s r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "uiCallbacks");
        Intrinsics.checkNotNullParameter(r4, "masterListCallback");
        super(r2, r3, "AddChannelMasterListWindow");
        this.a = new z3(r2, r4);
        getBaseLayer().addView(this.a);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.y
    @NotNull
    public z3 getPage() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
