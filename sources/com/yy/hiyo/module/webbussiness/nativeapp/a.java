package com.yy.hiyo.module.webbussiness.nativeapp;

import com.yy.appbase.account.b;
import com.yy.appbase.data.f;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.home.base.startup.StartUpBridgeHelper;
import com.yy.yylite.commonbase.hiido.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public a() {
    }

    @NotNull
    public final String a() {
        String r0 = f.e().f("h", "" + UriProvider.q0()).f("region", b.w()).f("locale", b.v()).f("lang", SystemUtils.g()).f("systemLang", SystemUtils.f()).f("systemLocale", SystemUtils.o()).f("hdid", l.a()).f("pcid", StartUpBridgeHelper.a.b().getPcid()).a();
        Intrinsics.checkNotNullExpressionValue(r0, "newBuilder()\n           …\n            .buildJson()");
        return r0;
    }
}
