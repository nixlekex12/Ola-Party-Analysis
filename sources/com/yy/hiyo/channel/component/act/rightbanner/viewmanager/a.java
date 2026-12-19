package com.yy.hiyo.channel.component.act.rightbanner.viewmanager;

import android.content.Context;
import com.yy.hiyo.channel.component.act.rightbanner.ui.d;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a<T extends com.yy.hiyo.channel.component.act.rightbanner.ui.d> {
    protected InterfaceC1242a a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a$a, reason: collision with other inner class name */
    public interface InterfaceC1242a {
        void J1(ActivityAction r1);
    }

    public a(InterfaceC1242a r1) {
        this.a = r1;
    }

    public abstract T a(Context r1, RoomActivityAction r2);

    public abstract void b();
}
