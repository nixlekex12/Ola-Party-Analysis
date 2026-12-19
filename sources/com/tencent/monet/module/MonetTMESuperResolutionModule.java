package com.tencent.monet.module;

import com.tencent.monet.api.module.singleinput.IMonetTMESuperResolutionModule;
import com.tencent.monet.e.b;
import com.tencent.monet.module.operator.MonetRGB2YUVOperator;
import com.tencent.monet.module.operator.MonetSrAssembleOperator;
import com.tencent.monet.module.operator.MonetSrConvOperator;
import com.tencent.monet.module.operator.MonetTMESROperator;
import com.tencent.monet.module.operator.MonetYUV2RGBOperator;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@MonetModuleInner.ModuleAnnotation("MonetTMESuperResolutionModule")
public class MonetTMESuperResolutionModule extends MonetModuleInner implements IMonetTMESuperResolutionModule {
    private static final MonetOperatorData INPUT_DATA = null;

    static {
        INPUT_DATA = new MonetOperatorData("super_resolution_input_TME", 34836);
    }

    public MonetTMESuperResolutionModule() {
        super("SuperResolution_TME", INPUT_DATA);
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    protected ArrayList<MonetOperator> build() {
        ArrayList<MonetOperator> r0 = new ArrayList();
        MonetRGB2YUVOperator r1 = new MonetRGB2YUVOperator();     // Catch: Exception -> L5
        r1.addInput(INPUT_DATA);     // Catch: Exception -> L5
        MonetSrConvOperator r2 = new MonetSrConvOperator();     // Catch: Exception -> L5
        r2.addInput(r1.getOutput().get(0));     // Catch: Exception -> L5
        MonetSrAssembleOperator r3 = new MonetSrAssembleOperator();     // Catch: Exception -> L5
        r3.addInput(r2.getOutput().get(0));     // Catch: Exception -> L5
        MonetYUV2RGBOperator r5 = new MonetYUV2RGBOperator();     // Catch: Exception -> L5
        r5.addInput(r3.getOutput().get(0));     // Catch: Exception -> L5
        r5.addInput(r1.getOutput().get(0));     // Catch: Exception -> L5
        MonetTMESROperator r6 = new MonetTMESROperator();     // Catch: Exception -> L5
        r6.addInput(r5.getOutput().get(0));     // Catch: Exception -> L5
        r0.add(r1);     // Catch: Exception -> L5
        r0.add(r2);     // Catch: Exception -> L5
        r0.add(r3);     // Catch: Exception -> L5
        r0.add(r5);     // Catch: Exception -> L5
        r0.add(r6);     // Catch: Exception -> L5
    L7:
        return r0;
    L5:
        e = move-exception;
        b.c("MonetTMESuperResolutionModule", "build protocol, ex=" + e.toString());
        goto L7
    }

    @Override // com.tencent.monet.api.module.IMonetModule
    public String getModuleType() {
        return "MonetTMESuperResolutionModule";
    }
}
