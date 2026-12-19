package com.tencent.monet.module;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tencent.monet.api.module.singleinput.IMonetColorBlindnessModule;
import com.tencent.monet.module.operator.MonetColorBlindnessOperator;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import com.tencent.monet.process.core.MonetProcessParams;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
@MonetModuleInner.ModuleAnnotation("MonetColorBlindnessModule")
public class MonetColorBlindnessModule extends MonetModuleInner implements IMonetColorBlindnessModule {
    private static final MonetOperatorData INPUT_DATA = null;
    private static String PARAM_KEY_COLOR_BLINDNESS_MODE = "color_blindness_mode";
    private static String PARAM_KEY_LUT_PATH = "color_blindness_path";
    private String mColorBlindnessMode;
    private boolean mColorBlindnessModeChangeState;
    private MonetOperator mColorBlindnessOperator;
    private String mLookUpTablePath;
    private boolean mLookUpTablePathChangeState;

    static {
        INPUT_DATA = new MonetOperatorData("color_blindness_input", 6408);
    }

    public MonetColorBlindnessModule() {
        super("ColorBlindness", INPUT_DATA);
        this.mColorBlindnessMode = "";
        this.mColorBlindnessModeChangeState = false;
        this.mLookUpTablePath = "";
        this.mLookUpTablePathChangeState = false;
    }

    private MonetProcessParams transformProcessParams(String r3, String r4) {
        return new MonetProcessParams(this.mColorBlindnessOperator.getOpIdentifier(), r3, r4);
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    @NonNull
    protected ArrayList<MonetOperator> build() {
        HashMap r0 = new HashMap();
        r0.put(PARAM_KEY_COLOR_BLINDNESS_MODE, this.mColorBlindnessMode);
        r0.put(PARAM_KEY_LUT_PATH, this.mLookUpTablePath);
        MonetColorBlindnessOperator r1 = new MonetColorBlindnessOperator(r0);
        r1.addInput(INPUT_DATA);
        ArrayList<MonetOperator> r2 = new ArrayList();
        r2.add(r1);
        this.mColorBlindnessOperator = r1;
        return r2;
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    public ArrayList<MonetProcessParams> getModuleProcessParams() {
        ArrayList<MonetProcessParams> r0 = new ArrayList();
        if (this.mColorBlindnessModeChangeState == false) goto L8;
        if (TextUtils.isEmpty(this.mColorBlindnessMode) == true) goto L8;
        r0.add(transformProcessParams(PARAM_KEY_COLOR_BLINDNESS_MODE, this.mColorBlindnessMode));
        this.mColorBlindnessModeChangeState = false;
    L8:
        if (this.mLookUpTablePathChangeState == true) goto L10;
    L12:
        return r0;
    L10:
        if (TextUtils.isEmpty(this.mLookUpTablePath) == true) goto L12;
        r0.add(transformProcessParams(PARAM_KEY_LUT_PATH, this.mLookUpTablePath));
        this.mLookUpTablePathChangeState = false;
        goto L12
    }

    @Override // com.tencent.monet.api.module.IMonetModule
    public String getModuleType() {
        return "MonetColorBlindnessModule";
    }

    @Override // com.tencent.monet.api.module.singleinput.IMonetColorBlindnessModule
    public void setColorBlindnessMode(String r1) {
        this.mColorBlindnessMode = r1;
        this.mColorBlindnessModeChangeState = true;
    }

    @Override // com.tencent.monet.api.module.singleinput.IMonetColorBlindnessModule
    public void setLutPath(@NonNull String r1) {
        this.mLookUpTablePath = r1;
        this.mLookUpTablePathChangeState = true;
    }
}
