package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.controller.ChannelViewTextController;
import com.yy.hiyo.channel.component.setting.page.x3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class TextViewWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @Nullable
    private x3 a;

    public TextViewWindow(@NotNull Context r2, @NotNull ChannelViewTextController r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "textController");
        super(r2, r3, "TextViewWindow");
        this.a = new x3(r2, r3);
        getBaseLayer().addView(this.a);
    }

    @Nullable
    public final x3 getPage() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
