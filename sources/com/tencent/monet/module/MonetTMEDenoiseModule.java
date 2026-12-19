package com.tencent.monet.module;

import com.tencent.monet.api.module.singleinput.IMonetTMESuperResolutionModule;
import com.tencent.monet.e.b;
import com.tencent.monet.module.operator.MonetTMEDNOperator;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@MonetModuleInner.ModuleAnnotation("MonetTMEDenoiseModule")
public class MonetTMEDenoiseModule extends MonetModuleInner implements IMonetTMESuperResolutionModule {
    private static final MonetOperatorData INPUT_DATA = null;

    static {
        INPUT_DATA = new MonetOperatorData("denoise_input", 34836);
    }

    public MonetTMEDenoiseModule() {
        super("Denoise", INPUT_DATA);
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    protected ArrayList<MonetOperator> build() {
        ArrayList<MonetOperator> r0 = new ArrayList();
        MonetTMEDNOperator r1 = new MonetTMEDNOperator();     // Catch: Exception -> L5
        r1.addInput(INPUT_DATA);     // Catch: Exception -> L5
        r0.add(r1);     // Catch: Exception -> L5
    L7:
        return r0;
    L5:
        e = move-exception;
        b.c("MonetTMEDenoiseModule", "build protocol, ex=" + e.toString());
        goto L7
    }

    @Override // com.tencent.monet.api.module.IMonetModule
    public String getModuleType() {
        return "MonetTMEDenoiseModule";
    }
}
