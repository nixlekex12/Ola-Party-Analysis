package com.yy.hiyo.gamelist.main;

import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
public final class e {
    public static final /* synthetic */ String a(String r0) {
        return b(r0);
    }

    private static final String b(String r4) {
        if (kotlin.text.h.U(r4, "?", false, 2, null) == false) goto L5;
        String r0 = "%s&%s";
    L6:
        String r5 = p1.p(r0, new Object[]{r4, UriProvider.e()});
        if (r5 != null) goto L10;
        return "";
    L10:
        return r5;
    L5:
        r0 = "%s?%s";
        goto L6
    }
}
