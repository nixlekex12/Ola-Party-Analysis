package com.hiyo.networkokhttp.impl;

import androidx.annotation.Keep;
import com.hiyo.netlibbase.NetLibDef;
import com.hiyo.netlibbase.NetLibProvider;
import com.hiyo.netlibbase.f;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class OkhttpLib implements f {
    public OkhttpLib() {
    }

    @Override // com.hiyo.netlibbase.f
    public void doInit() {
        NetLibProvider r0 = NetLibProvider.a;
        NetLibDef r1 = NetLibDef.OKHTTP;
        r0.f(r1.getNetLibName(), new b());
        r0.g(r1.getNetLibName(), new a());
    }
}
