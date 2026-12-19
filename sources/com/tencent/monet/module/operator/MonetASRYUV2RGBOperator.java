package com.tencent.monet.module.operator;

import androidx.annotation.NonNull;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class MonetASRYUV2RGBOperator extends MonetOperator {
    public MonetASRYUV2RGBOperator() {
        super("ASR_YUV2RGB_F16");
    }

    @Override // com.tencent.monet.module.operator.common.MonetOperator
    @NonNull
    public ArrayList<MonetOperatorData> getOutput() {
        ArrayList<MonetOperatorData> r0 = new ArrayList();
        r0.add(new MonetOperatorData(getType() + "_" + hashCode() + "_output_0", 34842));
        return r0;
    }
}
