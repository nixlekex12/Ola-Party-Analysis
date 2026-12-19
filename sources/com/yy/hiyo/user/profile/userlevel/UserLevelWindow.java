package com.yy.hiyo.user.profile.userlevel;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class UserLevelWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final j a;

    public UserLevelWindow(@NotNull Context r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "controller");
        super(r2, r3, "UserLevelWindow");
        j r0 = new j(r2, r3);
        this.a = r0;
        getBaseLayer().addView(r0);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.a.findViewById(R.id.title_bar);
    }

    @NotNull
    public final j getPage() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
