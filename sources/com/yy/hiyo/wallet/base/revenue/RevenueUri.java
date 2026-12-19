package com.yy.hiyo.wallet.base.revenue;

import com.yy.appbase.envsetting.uriprovider.UriProvider;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes9.dex */
public class RevenueUri {

    @Retention(RetentionPolicy.SOURCE)
    public @interface CMD {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface UriType {
    }

    public static String a() {
        return UriProvider.S0();
    }
}
