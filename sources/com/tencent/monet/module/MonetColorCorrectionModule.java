package com.tencent.monet.module;

import com.tencent.monet.api.module.singleinput.IMonetColorCorrectionModule;
import com.tencent.monet.module.operator.MonetColorCorrectionOperator;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@MonetModuleInner.ModuleAnnotation("MonetColorCorrectionModule")
public class MonetColorCorrectionModule extends MonetModuleInner implements IMonetColorCorrectionModule {
    private static final MonetOperatorData INPUT_DATA = null;

    static {
        INPUT_DATA = new MonetOperatorData("color_correct_input", 6408);
    }

    public MonetColorCorrectionModule() {
        super("ColorCorrect", INPUT_DATA);
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    protected ArrayList<MonetOperator> build() {
        MonetColorCorrectionOperator r0 = new MonetColorCorrectionOperator();
        r0.addInput(INPUT_DATA);
        ArrayList<MonetOperator> r1 = new ArrayList();
        r1.add(r0);
        return r1;
    }

    @Override // com.tencent.monet.api.module.IMonetModule
    public String getModuleType() {
        return "MonetColorCorrectionModule";
    }
}
