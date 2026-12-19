package com.tencent.monet.module;

import com.tencent.monet.api.module.singleinput.IMonetSDREnhanceModule;
import com.tencent.monet.module.operator.MonetSDREnhanceOperator;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@MonetModuleInner.ModuleAnnotation("MonetSDREnhanceModule")
public class MonetSDREnhanceModule extends MonetModuleInner implements IMonetSDREnhanceModule {
    private static final MonetOperatorData INPUT_DATA = null;

    static {
        INPUT_DATA = new MonetOperatorData("sdr_enhance_input", 6408);
    }

    public MonetSDREnhanceModule() {
        super("SDREnhance", INPUT_DATA);
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    protected ArrayList<MonetOperator> build() {
        MonetOperatorData r0 = new MonetOperatorData("sdr_enhance_input", 6408);
        MonetSDREnhanceOperator r1 = new MonetSDREnhanceOperator();
        r1.addInput(r0);
        ArrayList<MonetOperator> r2 = new ArrayList();
        r2.add(r1);
        return r2;
    }

    @Override // com.tencent.monet.api.module.IMonetModule
    public String getModuleType() {
        return "MonetSDREnhanceModule";
    }
}
