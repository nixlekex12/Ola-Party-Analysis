package com.yy.hiyo.channel.component.theme;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.Background;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class IThemeAvatarView extends FrameLayout {
    @JvmOverloads
    public IThemeAvatarView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    public abstract void a(@NotNull f r1, @NotNull Background r2, float r3);
}
