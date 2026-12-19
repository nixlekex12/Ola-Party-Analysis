package com.yy.hiyo.channel.component.setting.window;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.controller.ChannelSettingController;
import com.yy.hiyo.channel.component.setting.page.ChannelProfilePage;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelProfileWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final kotlin.j a;

    public ChannelProfileWindow(@NotNull final AppCompatActivity r3, @NotNull final ChannelSettingController r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "controller");
        super(r3, r4, "ChannelProfile");
        this.a = kotlin.k.a(LazyThreadSafetyMode.NONE, new ChannelProfileWindow$mPage$2(r3, r4, this));
        getBaseLayer().addView(getMPage());
    }

    private final ChannelProfilePage getMPage() {
        return (ChannelProfilePage) this.a.getValue();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return getMPage().getOffsetView();
    }

    @NotNull
    public final ChannelProfilePage getSettingPage() {
        return getMPage();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void uc(boolean r2) {
        getMPage().Ke(r2);
    }
}
