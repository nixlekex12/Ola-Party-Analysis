package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.controller.h0;
import com.yy.hiyo.channel.component.setting.page.a2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class GroupBgPreviewWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final a2 a;

    public GroupBgPreviewWindow(@NotNull Context r2, @NotNull h0 r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "controller");
        super(r2, r3, "GroupBgPreviewWindow");
        a2 r0 = new a2(r2, r3);
        this.a = r0;
        getBaseLayer().addView(r0);
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
