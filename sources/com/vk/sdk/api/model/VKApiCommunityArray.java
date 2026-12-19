package com.vk.sdk.api.model;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiCommunityArray extends VKList<VKApiCommunityFull> {
    public VKApiCommunityArray() {
    }

    @Override // com.vk.sdk.api.model.VKList, com.vk.sdk.api.model.VKApiModel
    public VKApiModel parse(JSONObject r2) throws JSONException {
        fill(r2, VKApiCommunityFull.class);
        return this;
    }
}
