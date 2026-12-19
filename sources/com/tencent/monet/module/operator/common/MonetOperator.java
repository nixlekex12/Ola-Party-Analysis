package com.tencent.monet.module.operator.common;

import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.tencent.monet.e.b;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MonetOperator {
    private ArrayList<String> mInputNameList;
    private String mOperatorType;
    private ArrayList<MonetOperatorData> mOutputDataList;
    private HashMap<String, String> mParamsMap;

    protected MonetOperator(@NonNull String r2) {
        this.mInputNameList = new ArrayList();
        this.mOutputDataList = new ArrayList();
        this.mOperatorType = r2;
        this.mParamsMap = new HashMap();
    }

    protected MonetOperator(@NonNull String r2, @NonNull HashMap<String, String> r3) {
        this.mInputNameList = new ArrayList();
        this.mOutputDataList = new ArrayList();
        this.mOperatorType = r2;
        this.mParamsMap = r3;
    }

    public void addInput(@NonNull MonetOperatorData r3) {
        if (TextUtils.isEmpty(r3.getDataName()) == true) goto L11;
        if (this.mInputNameList.contains(r3.getDataName()) == false) goto L8;
        b.g("MonetOperator", "dup add! check protocol.");
        return;
    L8:
        this.mInputNameList.add(r3.getDataName());
        return;
    L11:
        throw new IllegalArgumentException("input name empty! check protocol.");
    }

    @NonNull
    public ArrayList<String> getInputName() {
        return this.mInputNameList;
    }

    @NonNull
    public String getOpIdentifier() {
        return this.mOperatorType + "_" + hashCode();
    }

    @NonNull
    public HashMap<String, String> getOperatorParams() {
        return this.mParamsMap;
    }

    @NonNull
    public ArrayList<MonetOperatorData> getOutput() {
        if (this.mOutputDataList.size() > 0) goto L5;
        int r0 = 0;
    L8:
        if (r0 >= getOutputSize()) goto L11;
        this.mOutputDataList.add(new MonetOperatorData(getType() + "_" + hashCode() + "_output_" + r0, 6408));
        r0 = r0 + 1;
        goto L8
    L11:
        return this.mOutputDataList;
    L5:
        return this.mOutputDataList;
    }

    @IntRange
    protected int getOutputSize() {
        return 1;
    }

    @NonNull
    public String getType() {
        return this.mOperatorType;
    }
}
