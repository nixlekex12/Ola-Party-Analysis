package com.vk.sdk.api.model;

import android.os.Parcelable;
import android.util.SparseArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class VKApiModel implements Parcelable {
    public JSONObject fields;
    private SparseArray<Object> mKeyedTags;
    private Object mTag;

    public VKApiModel() {
    }

    public VKApiModel(JSONObject r1) throws JSONException {
        parse(r1);
    }

    public Object getTag() {
        return this.mTag;
    }

    public Object getTag(int r2) {
        SparseArray<Object> r0 = this.mKeyedTags;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.get(r2);
    }

    public VKApiModel parse(JSONObject r1) throws JSONException {
        return (VKApiModel) b.e(this, r1);
    }

    public void setTag(int r3, Object r4) {
        if (this.mKeyedTags != null) goto L5;
        this.mKeyedTags = new SparseArray(2);
    L5:
        this.mKeyedTags.put(r3, r4);
    }

    public void setTag(Object r1) {
        this.mTag = r1;
    }
}
