package com.yy.hiyo.channel.cbase.module.radio;

import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.module.BaseModulePresenter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IRoomFloatPresenter<PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> extends BaseModulePresenter<PAGE, CONTEXT> {
    public IRoomFloatPresenter() {
    }

    public static /* synthetic */ void kf(IRoomFloatPresenter r0, com.yy.appbase.roomfloat.a r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.jf(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFloatMsgItem");
    }

    public abstract void jf(@NotNull com.yy.appbase.roomfloat.a r1, boolean r2);
}
