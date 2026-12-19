package com.tencent.monet.module;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.e.b;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import com.tencent.monet.process.core.MonetProcessParams;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public abstract class MonetModuleInner {
    public static final String EMPTY_STRING = "";
    public static final int FIRST_OPERATOR_INDEX = 0;
    protected static final String JSON_IDENTIFIER = "identifier";
    protected static final String JSON_INPUTS = "inputs";
    protected static final String JSON_MODULE_NAME = "name";
    protected static final String JSON_OPERATOR = "operators";
    protected static final String JSON_OUTPUTS = "outputs";
    protected static final String JSON_PARAMS = "param_keys";
    protected static final String JSON_TYPE = "type";
    private static final String TAG = "MonetModuleInner";
    private ArrayList<MonetProcessParams> mDefaultParams;
    private MonetOperatorData mInputData;
    protected HashMap<String, String> mModuleCommonParams;
    private String mModuleName;
    private String mModuleProtocol;

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface ModuleAnnotation {
        String value();
    }

    protected MonetModuleInner(@NonNull String r2, @NonNull MonetOperatorData r3) {
        this.mDefaultParams = new ArrayList();
        this.mModuleCommonParams = new HashMap();
        this.mModuleName = r2;
        this.mInputData = r3;
    }

    static /* synthetic */ MonetOperatorData access$000(MonetModuleInner r0) {
        return r0.mInputData;
    }

    private JSONArray arrayListToJsonArray(@NonNull ArrayList<?> r5) {
        JSONArray r0 = new JSONArray();
        int r1 = 0;
    L4:
        if (r1 >= r5.size()) goto L13;
        Object r2 = r5.get(r1);
        if ((r2 instanceof MonetOperatorData) == false) goto L10;
        r2 = ((MonetOperatorData) r2).getDataName();
    L8:
        r0.put(r2);
    L12:
        r1 = r1 + 1;
        goto L4
    L10:
        if ((r2 instanceof String) == false) goto L12;
    L13:
        return r0;
    }

    @NonNull
    protected abstract ArrayList<MonetOperator> build();

    protected JSONArray buildOpProtocol(@NonNull ArrayList<MonetOperator> r11, @NonNull ArrayList<String> r12) {
        JSONArray r0 = new JSONArray();
        String r2 = "";
        int r3 = 0;
    L4:
        if (r3 >= r11.size()) goto L25;
        MonetOperator r4 = r11.get(r3);
        JSONObject r5 = new JSONObject();
        r5.put(JSON_IDENTIFIER, r4.getOpIdentifier());
        r5.put(JSON_TYPE, r4.getType());
        if (r3 == 0) goto L8;
    L10:
        ArrayList<String> r6 = r4.getInputName();
    L11:
        ArrayList<?> r7 = new ArrayList();
        Iterator<String> r8 = r6.iterator();
    L13:
        if (r8.hasNext() == false) goto L19;
        String r9 = r8.next();
        if (r9.equals(r2) == false) goto L18;
        r9 = r12.get(0);
    L18:
        r7.add(r9);
        goto L13
    L19:
        r5.put(JSON_INPUTS, arrayListToJsonArray(r7));
        r5.put(JSON_OUTPUTS, arrayListToJsonArray(r4.getOutput()));
        if (r4.getOperatorParams() == null) goto L24;
        if (r4.getOperatorParams().size() <= 0) goto L24;
        JSONArray r10 = new JSONArray();
        r10.put(new JSONObject(r4.getOperatorParams()).toString());
        r5.put(JSON_PARAMS, r10);
    L24:
        r0.put(r5);
        r3 = r3 + 1;
        goto L4
    L8:
        if (r12.size() == 0) goto L10;
        r2 = r4.getInputName().get(0);
        r6 = r12;
        goto L11
    L25:
        return r0;
    }

    @NonNull
    public ArrayList<MonetOperatorData> getInputData() {
        return new AnonymousClass1(this);
    }

    protected ArrayList<String> getInputName() {
        ArrayList<String> r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= getInputData().size()) goto L6;
        r0.add(getInputData().get(r1).getDataName());
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    public ArrayList<MonetProcessParams> getModuleProcessParams() {
        return this.mDefaultParams;
    }

    @NonNull
    public String getProtocol() {
        if (TextUtils.isEmpty(this.mModuleProtocol) == false) goto L5;
        ArrayList<MonetOperator> r0 = build();     // Catch: Exception -> L19
        if (r0 != null) goto L9;
        return "";
    L9:
        if (r0.isEmpty() == true) goto L25;
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L19
        r1.put(JSON_MODULE_NAME, this.mModuleName);     // Catch: Exception -> L19
        r1.put(JSON_OPERATOR, buildOpProtocol(r0, getInputName()));     // Catch: Exception -> L19
        this.mModuleProtocol = r1.toString();     // Catch: Exception -> L19
    L22:
        return this.mModuleProtocol;
    L25:
        return "";
    L19:
        e = move-exception;
        b.c(TAG, "build protocol ex=" + e.toString());
        goto L22
    L5:
        return this.mModuleProtocol;
    }

    public void moduleWillLoad() {
    }

    public void moduleWillRemove() {
    }

    public ArrayList<MonetProcessParams> parseParameters(@Nullable Map<String, String> r1) {
        return this.mDefaultParams;
    }

    public void setCommonParameters(String r1, String r2) {
    }
}
