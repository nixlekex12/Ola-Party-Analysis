package com.vk.sdk.api.methods;

import com.vk.sdk.api.VKParameters;
import com.vk.sdk.api.VKRequest;
import com.vk.sdk.api.model.VKApiUserFull;
import com.vk.sdk.api.model.VKList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.vk.sdk.api.methods.a {

    class a extends com.vk.sdk.api.d {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.vk.sdk.api.d
        public Object a(JSONObject r3) {
            return new VKList(r3, VKApiUserFull.class);
        }
    }

    public d() {
    }

    @Override // com.vk.sdk.api.methods.a
    protected String a() {
        return "users";
    }

    public VKRequest e(VKParameters r3) {
        return c("get", r3, new a(this));
    }
}
