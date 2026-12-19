package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.page.x1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilySettingWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @Nullable
    private x1 a;

    public FamilySettingWindow(@NotNull Context r2, @NotNull com.yy.hiyo.channel.component.setting.controller.j r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "familySettingController");
        super(r2, r3, "Setting");
        this.a = new x1(r2, r3);
        getBaseLayer().addView(this.a);
    }

    @Nullable
    public final x1 getPage() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
