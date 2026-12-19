package com.yy.hiyo.cactivity.mine;

import android.content.Context;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MineAwardPage extends CommonActListView {

    @NotNull
    private final MineAwardService h;

    public MineAwardPage(@NotNull MineAwardService r8, @NotNull Context r9) {
        Intrinsics.checkNotNullParameter(r8, "service");
        Intrinsics.checkNotNullParameter(r9, "context");
        super(r8, r9, null, 4, null);
        this.h = r8;
    }

    public static final /* synthetic */ MineAwardService Ic(MineAwardPage r0) {
        return r0.h;
    }

    @Override // com.yy.hiyo.cactivity.mine.CommonActListView
    protected void Ec(@NotNull me.drakeet.multitype.f r3) {
        Intrinsics.checkNotNullParameter(r3, "adapter");
        super.Ec(r3);
        CommonExtensionsKt.t(r3, b.class, new MineAwardPage$registerAdapterItems$1(this));
    }

    @Override // com.yy.hiyo.cactivity.mine.CommonActListView
    @NotNull
    public ActItemSource getSource() {
        return ActItemSource.MineAwards;
    }

    @Override // com.yy.hiyo.cactivity.mine.CommonActListView, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.cactivity.mine.CommonActListView, com.yy.hiyo.cactivity.mine.base.b
    public void onShow() {
        super.onShow();
        com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "my_reward_page_show", null, 2, null);
    }
}
