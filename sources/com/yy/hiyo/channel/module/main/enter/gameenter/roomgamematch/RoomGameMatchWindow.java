package com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;

/* JADX INFO: loaded from: classes7.dex */
public class RoomGameMatchWindow extends DefaultWindow {
    private c a;

    public RoomGameMatchWindow(Context r1, g0 r2, String r3) {
        super(r1, r2, r3);
        this.a = new c(r1);
        getBaseLayer().addView(this.a);
        setWindowType(117);
    }

    public c getRoomGameMatchPage() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public boolean isNeedFullScreen() {
        return true;
    }
}
