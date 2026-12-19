package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.IDefaultEncrypt;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class zM implements IDefaultEncrypt {
    private final PangleEncryptConstant.CryptDataScene pvs;

    public zM(PangleEncryptConstant.CryptDataScene r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.component.embedapplog.IDefaultEncrypt
    public JSONObject encrypt(JSONObject r3, int r4) {
        uc.pvs(1, this.pvs, r4);
        return com.bytedance.sdk.component.utils.pvs.pvs(r3);
    }
}
