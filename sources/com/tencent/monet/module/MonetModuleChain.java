package com.tencent.monet.module;

import androidx.annotation.NonNull;
import com.tencent.monet.api.module.IMonetSingleInputModule;
import com.tencent.monet.api.module.singleinput.IMonetModuleChain;
import com.tencent.monet.e.b;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import com.tencent.monet.process.core.MonetProcessParams;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MonetModuleChain extends MonetModuleInner implements IMonetModuleChain {
    private static final MonetOperatorData DEFAULT_INPUT_DATA = null;
    private ArrayList<IMonetSingleInputModule> mMonetModuleList;

    static {
        DEFAULT_INPUT_DATA = new MonetOperatorData("monet_chain_input", 6408);
    }

    public MonetModuleChain() {
        super("MonetModuleChain", DEFAULT_INPUT_DATA);
        this.mMonetModuleList = new ArrayList();
    }

    static /* synthetic */ MonetOperatorData access$000() {
        return DEFAULT_INPUT_DATA;
    }

    @NonNull
    private JSONArray buildModuleProtocol() {
        JSONArray r0 = new JSONArray();
        ArrayList<String> r1 = getInputName();
        int r2 = 0;
    L4:
        if (r2 >= this.mMonetModuleList.size()) goto L6;
        ArrayList<MonetOperator> r3 = ((MonetModuleInner) this.mMonetModuleList.get(r2)).build();
        JSONArray r4 = buildOpProtocol(r3, r1);
        ArrayList<String> r5 = getOutputName(r3.get(r3.size() - 1).getOutput());
        convertArrayJson(r4, r0);
        r2 = r2 + 1;
        r1 = r5;
        goto L4
    L6:
        return r0;
    }

    private void convertArrayJson(JSONArray r3, JSONArray r4) {
        int r0 = 0;
    L4:
        if (r0 >= r3.length()) goto L6;
        r4.put(r3.get(r0));
        r0 = r0 + 1;
        goto L4
    }

    private ArrayList<String> getOutputName(@NonNull ArrayList<MonetOperatorData> r4) {
        ArrayList<String> r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r4.size()) goto L6;
        r0.add(r4.get(r1).getDataName());
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @Override // com.tencent.monet.api.module.singleinput.IMonetModuleChain
    public void addSingleModule(@NonNull IMonetSingleInputModule r2) {
        if (this.mMonetModuleList.contains(r2) == false) goto L6;
        b.f("MonetModuleChain", "had added.");
        return;
    L6:
        this.mMonetModuleList.add(r2);
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    @NonNull
    protected ArrayList<MonetOperator> build() {
        return null;
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    @NonNull
    public ArrayList<MonetOperatorData> getInputData() {
        if (this.mMonetModuleList.isEmpty() == false) goto L7;
        return new AnonymousClass1(this);
    L7:
        return ((MonetModuleInner) this.mMonetModuleList.get(0)).getInputData();
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    public ArrayList<MonetProcessParams> getModuleProcessParams() {
        ArrayList<MonetProcessParams> r0 = new ArrayList();
        Iterator<IMonetSingleInputModule> r1 = this.mMonetModuleList.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.addAll(((MonetModuleInner) ((IMonetSingleInputModule) r1.next())).getModuleProcessParams());
        goto L4
    L6:
        return r0;
    }

    @Override // com.tencent.monet.api.module.IMonetModule
    @NonNull
    public String getModuleType() {
        return "MonetModuleChain";
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    @NonNull
    public String getProtocol() {
        if (this.mMonetModuleList.isEmpty() == false) goto L14;
        return "";
    L14:
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L11
        r1.put("name", "MonetModuleChain");     // Catch: Exception -> L11
        r1.put("operators", buildModuleProtocol());     // Catch: Exception -> L11
        return r1.toString();
    L11:
        e = move-exception;
        b.c("MonetModuleChain", "ex=" + e.toString());
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.monet.api.module.singleinput.IMonetModuleChain
    public void removeSingleModule(@NonNull IMonetSingleInputModule r2) {
        ((MonetModuleInner) r2).moduleWillRemove();
        this.mMonetModuleList.remove(r2);
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    public void setCommonParameters(String r3, String r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        Iterator<IMonetSingleInputModule> r0 = this.mMonetModuleList.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        ((MonetModuleInner) ((IMonetSingleInputModule) r0.next())).setCommonParameters(r3, r4);
        goto L6
    }
}
