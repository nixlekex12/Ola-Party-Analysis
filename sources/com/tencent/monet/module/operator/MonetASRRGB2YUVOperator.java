package com.tencent.monet.module.operator;

import androidx.annotation.IntRange;
import com.tencent.monet.module.operator.common.MonetOperator;

/* JADX INFO: loaded from: classes4.dex */
public class MonetASRRGB2YUVOperator extends MonetOperator {
    public MonetASRRGB2YUVOperator() {
        super("ASR_RGB2YUV_F16");
    }

    @Override // com.tencent.monet.module.operator.common.MonetOperator
    @IntRange
    protected int getOutputSize() {
        return 3;
    }
}
