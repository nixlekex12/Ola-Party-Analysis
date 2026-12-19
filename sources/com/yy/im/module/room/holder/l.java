package com.yy.im.module.room.holder;

import android.content.Context;
import android.view.View;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.OfficialContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class l<T> extends BaseItemBinder.ViewHolder<T> {

    @NotNull
    private final com.yy.hiyo.mvp.base.h iMvpContext;

    public l(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "iMvpContext");
        super(r2);
        this.iMvpContext = r3;
    }

    @NotNull
    public final Context getContext() {
        return this.iMvpContext.getContext();
    }

    @Nullable
    public final com.yy.im.module.room.refactor.a getEventCallback() {
        com.yy.hiyo.mvp.base.h r0 = this.iMvpContext;
        if ((r0 instanceof OfficialContext) == false) goto L7;
        return ((OfficialContext) r0).g();
    L7:
        if ((r0 instanceof IMContext) == true) goto L9;
        return null;
    L9:
        return ((IMContext) r0).u();
    }

    @NotNull
    protected final com.yy.hiyo.mvp.base.h getIMvpContext() {
        return this.iMvpContext;
    }

    protected void onItemViewHide() {
    }

    protected void onItemViewShow() {
    }
}
