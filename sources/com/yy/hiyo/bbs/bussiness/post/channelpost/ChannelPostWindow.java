package com.yy.hiyo.bbs.bussiness.post.channelpost;

import com.yy.architecture.LifecycleWindow;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.mvp.base.h;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelPostWindow extends LifecycleWindow implements com.yy.appbase.room.b {

    @NotNull
    private final j c;

    public ChannelPostWindow(@NotNull final h r8, @NotNull a r9, @NotNull final ChannelDetailInfo r10, final int r11, final int r12, @Nullable final Boolean r13) {
        Intrinsics.checkNotNullParameter(r8, "mvpContext");
        Intrinsics.checkNotNullParameter(r9, "controller");
        Intrinsics.checkNotNullParameter(r10, "channelInfo");
        super(r8, r9, "ChannelPostWindow");
        this.c = k.b(new ChannelPostWindow$mPage$2(r8, r10, r11, r12, r13));
        getBaseLayer().addView(getMPage());
    }

    private final ChannelPostPage getMPage() {
        return (ChannelPostPage) this.c.getValue();
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        getMPage().onPageHide();
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        getMPage().onPageShow();
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
