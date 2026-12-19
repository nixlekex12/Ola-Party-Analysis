package com.yy.hiyo.channel.component.familygroup.panel;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends com.yy.framework.core.k {
    public j(@Nullable com.yy.framework.core.m r1) {
        super(r1);
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        if (r4.what != com.yy.appbase.a.d.p1) goto L13;
        Object r5 = r4.obj;
        if ((r5 instanceof Pair) == false) goto L7;
        Pair r6 = (Pair) r5;
    L8:
        if (r6 == null) goto L11;
        ((FamilyPanelPresenter) ((com.yy.hiyo.channel.cbase.context.c) r6.getSecond()).getPresenter(FamilyPanelPresenter.class)).Qf();
        return ((FamilyPanelPresenter) ((com.yy.hiyo.channel.cbase.context.c) r6.getSecond()).getPresenter(FamilyPanelPresenter.class)).Pf((com.yy.appbase.ui.panel.b) r6.getFirst());
    L11:
        return null;
    L7:
        r6 = null;
        goto L8
    L13:
        return super.handleMessageSync(r4);
    }
}
