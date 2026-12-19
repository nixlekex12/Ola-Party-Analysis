package com.bytedance.sdk.openadsdk.so.pvs;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.pvs.vA;
import com.bytedance.sdk.openadsdk.core.CvL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class yiw extends com.bytedance.sdk.component.pvs.NB<JSONObject, JSONObject> {
    private final CvL pvs;

    public yiw(CvL r1) {
        this.pvs = r1;
    }

    public static void pvs(vA r1, CvL r2) {
        r1.pvs("overlayRenderFinish", new yiw(r2));
    }

    @Override // com.bytedance.sdk.component.pvs.NB
    @Nullable
    public /* bridge */ /* synthetic */ JSONObject pvs(@NonNull JSONObject r1, @NonNull com.bytedance.sdk.component.pvs.sUS r2) throws Exception {
        return pvs2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: pvs, reason: avoid collision after fix types in other method */
    public JSONObject pvs2(@NonNull JSONObject r1, @NonNull com.bytedance.sdk.component.pvs.sUS r2) throws Exception {
        this.pvs.kj();
        return null;
    }
}
