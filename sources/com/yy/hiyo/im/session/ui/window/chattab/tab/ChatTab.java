package com.yy.hiyo.im.session.ui.window.chattab.tab;

import android.content.Context;
import com.live.party.R;
import com.yy.framework.core.v;
import com.yy.hiyo.im.m;
import com.yy.hiyo.im.session.base.data.BaseTab;
import com.yy.hiyo.im.session.base.interfaces.a;
import com.yy.hiyo.im.session.base.interfaces.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ChatTab extends BaseTab {

    @NotNull
    private final BaseTab.Type type;

    public ChatTab() {
        this.type = BaseTab.Type.CHAT;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    @NotNull
    public g createPageView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Object r4 = v.r().i(m.f);
        Object r1 = null;
        if ((r4 instanceof a) == false) goto L5;
        a r5 = (a) r4;
    L6:
        if (r5 == null) goto L8;
        r1 = r5.VI();
    L8:
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.im.session.base.interfaces.ITabPageView");
        return (g) r1;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    public int getDefaultIconRes() {
        return R.drawable.im_icon_tab_item_chat;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    @NotNull
    public BaseTab.Type getType() {
        return this.type;
    }
}
