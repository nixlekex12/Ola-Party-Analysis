package com.yy.hiyo.newchannellist.v5.model;

import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final boolean b() {
        return !d1.e("key_first_enter_channel_time");
    }

    private final boolean c() {
        if (d1.e("key_new_for_channel_list") == false) goto L6;
        return true;
    L6:
        if (d1.e("key_first_enter_channel_list_time") == false) goto L12;
        long r4 = d1.n("key_first_enter_channel_list_time", 0);
        if ((s1.k() - r4) >= 172800000) goto L13;
        return false;
    L13:
        return true;
    L12:
        return false;
    }

    public final boolean a() {
        if (d1.e("key_new_for_channel_list") == false) goto L6;
        return false;
    L6:
        if (d1.e("key_first_enter_channel_list_time") == true) goto L11;
        if (b() == false) goto L11;
        return true;
    L11:
        if (c() == false) goto L14;
        d();
        return false;
    L14:
        return true;
    }

    public final void d() {
        if (d1.e("key_new_for_channel_list") == false) goto L5;
        return;
    L5:
        d1.u("key_new_for_channel_list", false);
    }
}
