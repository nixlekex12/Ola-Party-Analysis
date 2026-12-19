package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.controller.RoomProfileController;
import com.yy.hiyo.channel.component.setting.page.s3;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class RoomProfileWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final kotlin.j a;

    public RoomProfileWindow(@NotNull final Context r3, @NotNull final RoomProfileController r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "controller");
        super(r3, r4, "RoomProfileWindow");
        this.a = kotlin.k.a(LazyThreadSafetyMode.NONE, new RoomProfileWindow$mPage$2(r3, r4));
        getBaseLayer().addView(getMPage());
    }

    private final s3 getMPage() {
        return (s3) this.a.getValue();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public View getNeedOffsetView() {
        return getMPage().findViewById(R.id.titleBar);
    }

    @NotNull
    public final s3 getPage() {
        return getMPage();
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
