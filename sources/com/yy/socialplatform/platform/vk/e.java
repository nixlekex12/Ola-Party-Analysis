package com.yy.socialplatform.platform.vk;

import android.content.Context;
import com.vk.sdk.api.VKParameters;
import com.vk.sdk.api.VKRequest;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.socialplatformbase.callback.s;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    private Context a;
    private com.yy.socialplatform.platform.vk.a b;
    private HashMap<String, com.yy.socialplatformbase.d> c;

    class a extends VKRequest.d {
        final /* synthetic */ s a;
        final /* synthetic */ e b;

        a(e r1, s r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.vk.sdk.api.VKRequest.d
        public void a(VKRequest r1, int r2, int r3) {
        }

        @Override // com.vk.sdk.api.VKRequest.d
        public void b(com.vk.sdk.api.e r5) {
            m.l("VkUserInfoManager", "response=%s", new Object[]{r5});
            com.yy.socialplatformbase.d r6 = e.a(this.b, r5.b);
            if (r6 != null) goto L6;
            e.b(this.b, this.a, 108, new Exception("parse data error!"));
            return;
        L6:
            if (g.f == false) goto L8;
            m.l("VkUserInfoManager", "user:" + r6.toString(), new Object[0]);
        L8:
            HashMap r0 = e.c(this.b);
            monitor-enter(r0);
            e.c(this.b).put(r6.c(), r6);     // Catch: Throwable -> L16
            monitor-exit(r0);     // Catch: Throwable -> L16
            s r1 = this.a;
            if (r1 == null) goto L22;
            r1.b(r6);
            return;
        L22:
            return;
        L16:
            th = move-exception;
            throw th;
        }

        @Override // com.vk.sdk.api.VKRequest.d
        public void c(com.vk.sdk.api.c r4) {
            m.l("VkUserInfoManager", "errorCode=%d, errorMessage=%s", new Object[]{Integer.valueOf(r4.d), r4.f});
            e.b(this.b, this.a, 108, new Exception("response is empty!"));
        }
    }

    public e(Context r3, com.yy.socialplatform.platform.vk.a r4) {
        this.c = new HashMap(3);
        this.a = r3;
        this.b = r4;
    }

    static /* synthetic */ com.yy.socialplatformbase.d a(e r0, JSONObject r1) {
        return r0.f(r1);
    }

    static /* synthetic */ void b(e r0, s r1, int r2, Exception r3) {
        r0.e(r1, r2, r3);
    }

    static /* synthetic */ HashMap c(e r0) {
        return r0.c;
    }

    private void e(s r1, int r2, Exception r3) {
        if (r1 == null) goto L5;
        r1.a(r2, r3);
        m.e("VkUserInfoManager", r3);
        return;
    }

    private com.yy.socialplatformbase.d f(JSONObject r15) {
        if (r15 != null) goto L35;
        return null;
    L35:
        JSONArray r16 = r15.optJSONArray("response");     // Catch: Exception -> L32
        if (r16 != null) goto L8;
    L34:
        return null;
    L8:
        if (r16.length() <= 0) goto L34;
        JSONObject r17 = r16.getJSONObject(0);     // Catch: Exception -> L32
        String r8 = r17.optString("id");     // Catch: Exception -> L32
        if (p1.E(r8) == false) goto L12;
        return null;
    L12:
        String r6 = r17.getString("last_name");     // Catch: Exception -> L32
        String r9 = r17.getString("first_name") + r6;     // Catch: Exception -> L32
        String r10 = "";
        if (r17.has("sex") == true) goto L16;
        String r11 = "";
    L22:
        if (r17.has("bdate") == false) goto L26;
        String[] r2 = r17.optString("bdate").split("[.]");     // Catch: Exception -> L32
        if (r2.length <= 2) goto L26;
        String r12 = r2[1] + "/" + r2[0] + "/" + r2[2];     // Catch: Exception -> L32
    L28:
        if (r17.has("photo_200") == false) goto L30;
        r10 = r17.optString("photo_200");     // Catch: Exception -> L32
    L30:
        return new com.yy.socialplatformbase.d(r8, r9, r10, r11, r12, "");
    L26:
        r12 = "";
        goto L28
    L16:
        if (r17.optInt("sex") != 1) goto L18;
        String r3 = "female";
    L19:
        r11 = r3;
        goto L22
    L18:
        r3 = "male";
    L32:
        e = move-exception;
        m.e("VkUserInfoManager", e);
        goto L34
    }

    public com.yy.socialplatformbase.d d(s r6) {
        com.vk.sdk.a r0 = com.vk.sdk.a.b();
        if (r0 == null) goto L5;
        String r1 = r0.c;
    L7:
        if (p1.G(r1) == false) goto L22;
        HashMap<String, com.yy.socialplatformbase.d> r2 = this.c;
        monitor-enter(r2);
        com.yy.socialplatformbase.d r3 = this.c.get(r1);     // Catch: Throwable -> L18
        if (r3 == null) goto L16;
        if (r6 == null) goto L14;
        r6.b(r3);     // Catch: Throwable -> L18
    L14:
        monitor-exit(r2);     // Catch: Throwable -> L18
        return r3;
    L16:
        monitor-exit(r2);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L22:
        if (this.b.b() == true) goto L26;
        if (r6 == null) goto L25;
        r6.a(101, new Exception("token is invalid!"));
    L25:
        return null;
    L26:
        VKRequest r4 = com.vk.sdk.api.a.b().e(VKParameters.from(new Object[]{"fields", "id,first_name,last_name,sex,bdate,photo_200"}));
        r4.r = true;
        r4.k(new a(this, r6));
        return null;
    L5:
        r1 = null;
        goto L7
    }
}
