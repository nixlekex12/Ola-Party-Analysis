package com.yy.hiyo.channel.component.invite.friend;

import android.view.View;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class FriendListPageContext extends PageMvpContext {
    private boolean l;

    public FriendListPageContext(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2, true);
    }

    @Override // com.yy.hiyo.mvp.base.PageMvpContext
    protected boolean e() {
        return this.l;
    }

    @Override // com.yy.hiyo.mvp.base.PageMvpContext, com.yy.hiyo.mvp.base.h
    public void onDestroy() {
        super.onDestroy();
        d().k();
    }
}
