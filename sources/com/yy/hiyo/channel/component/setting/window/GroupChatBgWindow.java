package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.controller.k0;
import com.yy.hiyo.channel.component.setting.page.e2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class GroupChatBgWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final e2 a;

    public GroupChatBgWindow(@NotNull Context r2, @NotNull k0 r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "controller");
        super(r2, r3, "GroupChatBgWindow");
        e2 r0 = new e2(r2, r3);
        this.a = r0;
        getBaseLayer().addView(r0);
    }

    @NotNull
    public final e2 getPage() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
