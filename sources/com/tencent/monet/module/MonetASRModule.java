package com.tencent.monet.module;

import com.tencent.monet.api.module.singleinput.IMonetASRModule;
import com.tencent.monet.e.b;
import com.tencent.monet.module.operator.MonetASRDCCIXOperator;
import com.tencent.monet.module.operator.MonetASRDCCIYOperator;
import com.tencent.monet.module.operator.MonetASRRGB2YUVOperator;
import com.tencent.monet.module.operator.MonetASRYUV2RGBOperator;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@MonetModuleInner.ModuleAnnotation("MonetASRModule")
public class MonetASRModule extends MonetModuleInner implements IMonetASRModule {
    private static final MonetOperatorData INPUT_DATA = null;

    static {
        INPUT_DATA = new MonetOperatorData("asr_super_resolution_input", 34836);
    }

    public MonetASRModule() {
        super("ASR_SuperResolution", INPUT_DATA);
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    protected ArrayList<MonetOperator> build() {
        ArrayList<MonetOperator> r0 = new ArrayList();
        MonetASRRGB2YUVOperator r1 = new MonetASRRGB2YUVOperator();     // Catch: Exception -> L5
        MonetOperatorData r2 = INPUT_DATA;     // Catch: Exception -> L5
        r1.addInput(r2);     // Catch: Exception -> L5
        MonetASRDCCIXOperator r3 = new MonetASRDCCIXOperator();     // Catch: Exception -> L5
        r3.addInput(r1.getOutput().get(0));     // Catch: Exception -> L5
        MonetASRDCCIYOperator r4 = new MonetASRDCCIYOperator();     // Catch: Exception -> L5
        r4.addInput(r3.getOutput().get(0));     // Catch: Exception -> L5
        MonetASRYUV2RGBOperator r6 = new MonetASRYUV2RGBOperator();     // Catch: Exception -> L5
        r6.addInput(r4.getOutput().get(0));     // Catch: Exception -> L5
        r6.addInput(r1.getOutput().get(1));     // Catch: Exception -> L5
        r6.addInput(r1.getOutput().get(2));     // Catch: Exception -> L5
        r6.addInput(r2);     // Catch: Exception -> L5
        r0.add(r1);     // Catch: Exception -> L5
        r0.add(r3);     // Catch: Exception -> L5
        r0.add(r4);     // Catch: Exception -> L5
        r0.add(r6);     // Catch: Exception -> L5
    L7:
        return r0;
    L5:
        e = move-exception;
        b.c("MonetSuperResolutionModuleASR", "build protocol, ex=" + e.toString());
        goto L7
    }

    @Override // com.tencent.monet.api.module.IMonetModule
    public String getModuleType() {
        return "MonetASRModule";
    }
}
