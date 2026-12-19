package com.vk.sdk.api.photo;

import com.vk.sdk.api.VKParameters;
import com.vk.sdk.api.VKRequest;
import com.vk.sdk.util.c;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b extends a {
    public b(VKUploadImage[] r1, long r2, int r4) {
        this.v = r2;
        this.u = r4;
        this.w = new File[r1.length];
        int r3 = 0;
    L4:
        if (r3 >= r1.length) goto L6;
        this.w[r3] = r1[r3].getTmpFile();
        r3 = r3 + 1;
        goto L4
    }

    @Override // com.vk.sdk.api.f
    protected VKRequest D(JSONObject r10) {
        VKRequest r11 = com.vk.sdk.api.a.a().g(new VKParameters(com.vk.sdk.util.a.c(r10)));     // Catch: JSONException -> L10
        long r0 = this.v;
        if (r0 == 0) goto L6;
        r11.i(c.i(new Object[]{"user_id", Long.valueOf(r0)}));
    L6:
        long r1 = this.u;
        if (r1 == 0) goto L9;
        r11.i(c.i(new Object[]{"group_id", Long.valueOf(r1)}));
    L9:
        return r11;
    L10:
        return null;
    }

    @Override // com.vk.sdk.api.f
    protected VKRequest E() {
        long r0 = this.u;
        com.vk.sdk.api.methods.c r1 = com.vk.sdk.api.a.a();
        if (r0 == 0) goto L7;
        return r1.f(this.u);
    L7:
        return r1.e();
    }
}
