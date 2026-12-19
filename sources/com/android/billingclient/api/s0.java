package com.android.billingclient.api;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class s0 {
    s0(JSONObject r2) throws JSONException {
        r2.getInt("commitmentPaymentsCount");
        r2.optInt("subsequentCommitmentPaymentsCount");
    }
}
