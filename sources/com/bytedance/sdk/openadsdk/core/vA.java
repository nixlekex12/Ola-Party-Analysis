package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public interface vA<T> {

    public interface icD {
        void pvs(int r1, String r2);

        void pvs(cR.icD r1);
    }

    public interface pvs {
        void pvs(int r1, String r2);

        void pvs(com.bytedance.sdk.openadsdk.core.model.pvs r1, com.bytedance.sdk.openadsdk.core.model.icD r2);
    }

    com.bytedance.sdk.component.adexpress.pvs.vG.pvs pvs();

    com.bytedance.sdk.openadsdk.icD.NB pvs(JSONObject r1);

    com.bytedance.sdk.openadsdk.icD.NB pvs(JSONObject r1, String r2, boolean r3);

    void pvs(AdSlot r1, com.bytedance.sdk.openadsdk.core.model.uc r2, int r3, pvs r4);

    void pvs(String r1);

    void pvs(String r1, List<FilterWord> r2, String r3, String r4, String r5);

    void pvs(JSONObject r1, icD r2);

    void pvs(JSONObject r1, String r2);
}
