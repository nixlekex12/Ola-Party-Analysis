package com.vk.sdk.api.methods;

import com.vk.sdk.api.VKParameters;

/* JADX INFO: loaded from: classes4.dex */
class VKApiUsers$2 extends VKParameters {
    private static final long serialVersionUID = 7458591447441581671L;
    final /* synthetic */ d this$0;
    final /* synthetic */ int val$userID;

    VKApiUsers$2(d r1, int r2) {
        this.this$0 = r1;
        this.val$userID = r2;
        put("user_id", String.valueOf(r2));
    }
}
