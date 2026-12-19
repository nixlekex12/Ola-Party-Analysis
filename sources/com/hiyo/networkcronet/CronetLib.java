package com.hiyo.networkcronet;

import androidx.annotation.Keep;
import com.hiyo.netlibbase.NetLibDef;
import com.hiyo.netlibbase.NetLibProvider;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class CronetLib implements com.hiyo.netlibbase.f {
    public CronetLib() {
    }

    @Override // com.hiyo.netlibbase.f
    public void doInit() {
        NetLibProvider r0 = NetLibProvider.a;
        NetLibDef r1 = NetLibDef.CRONET;
        r0.f(r1.getNetLibName(), new com.hiyo.networkcronet.impl.e());
        r0.g(r1.getNetLibName(), new com.hiyo.networkcronet.impl.a());
    }
}
