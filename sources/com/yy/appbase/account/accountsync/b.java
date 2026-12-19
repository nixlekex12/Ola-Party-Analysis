package com.yy.appbase.account.accountsync;

import android.os.Build;
import com.yy.base.utils.m;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static void a(int r3) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.f("ifield", r3);
        r0.h("sfield", m.j());
        r0.h("sfieldtwo", Build.MODEL);
        r0.h("perftype", "account_sync");
        i.M(r0);
    }
}
