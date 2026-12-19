package com.tencent.monet.module.operator;

import androidx.annotation.NonNull;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class MonetYUV2RGBOperator extends MonetOperator {
    public MonetYUV2RGBOperator() {
        super("YUV2RGB");
    }

    @Override // com.tencent.monet.module.operator.common.MonetOperator
    @NonNull
    public ArrayList<MonetOperatorData> getOutput() {
        ArrayList<MonetOperatorData> r0 = new ArrayList();
        r0.add(new MonetOperatorData(getType() + "_" + hashCode() + "_output_0", 34836));
        return r0;
    }
}
