package com.yy.hiyo.channel.service.notify;

import com.yy.base.utils.p1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    protected InterfaceC1713a a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.notify.a$a, reason: collision with other inner class name */
    public interface InterfaceC1713a {
        com.yy.hiyo.channel.service.msg.a S();

        g a();

        ArrayList<WeakReference<com.yy.hiyo.channel.base.callback.f>> b();
    }

    public a(InterfaceC1713a r1) {
        this.a = r1;
    }

    static String a(String r3) {
        if (p1.E(r3) == false) goto L7;
        return "";
    L7:
        if (r3.length() > 13) goto L9;
        return r3;
    L9:
        return r3.substring(0, 10) + "...";
    }
}
