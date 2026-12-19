package com.tencent.monet.module;

import com.tencent.monet.api.module.singleinput.IMonetPatchModule;
import com.tencent.monet.module.operator.MonetPatchOperator;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import com.tencent.monet.process.core.MonetProcessParams;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@MonetModuleInner.ModuleAnnotation("MonetPatchModule")
public class MonetPatchModule extends MonetModuleInner implements IMonetPatchModule {
    private static final MonetOperatorData INPUT_DATA = null;
    ArrayList<MonetProcessParams> mParamsList;
    private MonetOperator mPatchOperator;
    private final Object mSync;

    static {
        INPUT_DATA = new MonetOperatorData("patch_input", 6408);
    }

    public MonetPatchModule() {
        super("Patch", INPUT_DATA);
        this.mPatchOperator = new MonetPatchOperator();
        this.mSync = new Object();
        this.mParamsList = new ArrayList();
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    protected ArrayList<MonetOperator> build() {
        MonetOperatorData r0 = new MonetOperatorData("patch_input", 6408);
        this.mPatchOperator.addInput(r0);
        ArrayList<MonetOperator> r1 = new ArrayList();
        r1.add(this.mPatchOperator);
        return r1;
    }

    MonetProcessParams createMonetParam(MonetOperator r2, String r3, String r4) {
        return new MonetProcessParams(r2.getOpIdentifier(), r3, r4);
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    public ArrayList<MonetProcessParams> getModuleProcessParams() {
        Object r0 = this.mSync;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mParamsList.size() != 0) goto L9;
        ArrayList<MonetProcessParams> r1 = this.mParamsList;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L9:
        ArrayList<MonetProcessParams> r2 = new ArrayList(this.mParamsList);     // Catch: Throwable -> L12
        this.mParamsList.clear();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    }

    @Override // com.tencent.monet.api.module.IMonetModule
    public String getModuleType() {
        return "MonetPatchModule";
    }

    @Override // com.tencent.monet.api.module.singleinput.IMonetPatchModule
    public void setPatchParams(String r5, String r6, String r7, String r8, String r9) {
        Object r0 = this.mSync;
        monitor-enter(r0);
        ArrayList<MonetProcessParams> r1 = this.mParamsList;     // Catch: Throwable -> L17
        r1.add(createMonetParam(this.mPatchOperator, "patch_count", r5));     // Catch: Throwable -> L17
        ArrayList<MonetProcessParams> r10 = this.mParamsList;     // Catch: Throwable -> L17
        r10.add(createMonetParam(this.mPatchOperator, "patch_type_str", r6));     // Catch: Throwable -> L17
        ArrayList<MonetProcessParams> r11 = this.mParamsList;     // Catch: Throwable -> L17
        r11.add(createMonetParam(this.mPatchOperator, "patch_loc_desc1_str", r7));     // Catch: Throwable -> L17
        ArrayList<MonetProcessParams> r12 = this.mParamsList;     // Catch: Throwable -> L17
        r12.add(createMonetParam(this.mPatchOperator, "patch_loc_desc2_str", r8));     // Catch: Throwable -> L17
        ArrayList<MonetProcessParams> r13 = this.mParamsList;     // Catch: Throwable -> L17
        r13.add(createMonetParam(this.mPatchOperator, "patch_loc_desc3_str", r9));     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }
}
