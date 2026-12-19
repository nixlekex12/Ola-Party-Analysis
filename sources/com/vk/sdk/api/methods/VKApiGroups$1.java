package com.vk.sdk.api.methods;

import com.vk.sdk.api.VKParameters;

/* JADX INFO: loaded from: classes4.dex */
class VKApiGroups$1 extends VKParameters {
    final /* synthetic */ b this$0;
    final /* synthetic */ int val$group_id;

    VKApiGroups$1(b r1, int r2) {
        this.val$group_id = r2;
        put("group_id", String.valueOf(r2));
    }
}
