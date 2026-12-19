package com.yy.socialplatform.platform.zalo;

import android.content.Context;
import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.socialplatformbase.callback.s;
import com.zing.zalo.zalosdk.oauth.ZaloOpenAPICallback;
import com.zing.zalo.zalosdk.oauth.ZaloSDK;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ZaloUserInfoManager {
    private Context a;
    private c b;
    private HashMap<String, com.yy.socialplatformbase.d> c;
    private boolean d;

    @Keep
    private final ArrayList<ZaloOpenAPICallback> keepProfileCallback;

    class a implements ZaloOpenAPICallback {
        final /* synthetic */ s a;
        final /* synthetic */ ZaloUserInfoManager b;

        a(ZaloUserInfoManager r1, s r2) {
            this.b = r1;
            this.a = r2;
            ZaloUserInfoManager.a(r1).add(this);
        }

        @Override // com.zing.zalo.zalosdk.oauth.ZaloOpenAPICallback
        public void onResult(JSONObject r5) {
            m.l("ZaloUserInfoManager", "getProfile response=%s", new Object[]{r5});
            ZaloUserInfoManager.c(this.b, false);
            com.yy.socialplatformbase.d r6 = ZaloUserInfoManager.d(this.b, r5);
            if (r6 != null) goto L6;
            ZaloUserInfoManager.e(this.b, this.a, 108, new Exception("parse data error!"));
        L15:
            ZaloUserInfoManager.a(this.b).remove(this);
            return;
        L6:
            if (g.f == false) goto L8;
            m.l("ZaloUserInfoManager", "user:" + r6.toString(), new Object[0]);
        L8:
            HashMap r0 = ZaloUserInfoManager.f(this.b);
            monitor-enter(r0);
            ZaloUserInfoManager.f(this.b).put(r6.c(), r6);     // Catch: Throwable -> L17
            monitor-exit(r0);     // Catch: Throwable -> L17
            s r1 = this.a;
            if (r1 == null) goto L15;
            r1.b(r6);
        L17:
            th = move-exception;
            throw th;
        }
    }

    class b implements Runnable {
        final /* synthetic */ s a;
        final /* synthetic */ ZaloUserInfoManager b;

        b(ZaloUserInfoManager r1, s r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("ZaloUserInfoManager", "getUserInfo timeout isRequesting=%b", new Object[]{Boolean.valueOf(ZaloUserInfoManager.b(this.b))});
            if (ZaloUserInfoManager.b(this.b) == false) goto L6;
            ZaloUserInfoManager.e(this.b, this.a, 108, new Exception("request zalo profile timeout!"));
            ZaloUserInfoManager.c(this.b, false);
            return;
        }
    }

    public ZaloUserInfoManager(Context r3, c r4) {
        this.c = new HashMap(3);
        this.d = false;
        this.keepProfileCallback = new ArrayList();
        this.a = r3;
        this.b = r4;
    }

    static /* synthetic */ ArrayList a(ZaloUserInfoManager r0) {
        return r0.keepProfileCallback;
    }

    static /* synthetic */ boolean b(ZaloUserInfoManager r0) {
        return r0.d;
    }

    static /* synthetic */ boolean c(ZaloUserInfoManager r0, boolean r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ com.yy.socialplatformbase.d d(ZaloUserInfoManager r0, JSONObject r1) {
        return r0.i(r1);
    }

    static /* synthetic */ void e(ZaloUserInfoManager r0, s r1, int r2, Exception r3) {
        r0.h(r1, r2, r3);
    }

    static /* synthetic */ HashMap f(ZaloUserInfoManager r0) {
        return r0.c;
    }

    private void h(s r1, int r2, Exception r3) {
        if (r1 == null) goto L5;
        r1.a(r2, r3);
        m.e("ZaloUserInfoManager", r3);
        return;
    }

    private com.yy.socialplatformbase.d i(JSONObject r10) {
        if (r10 != null) goto L16;
        return null;
    L16:
        String r3 = r10.optString("id");     // Catch: Exception -> L13
        String r4 = r10.optString("name");     // Catch: Exception -> L13
        String r6 = r10.optString("gender");     // Catch: Exception -> L13
        String r7 = r10.optString("birthday");     // Catch: Exception -> L13
        JSONObject r11 = r10.optJSONObject("picture");     // Catch: Exception -> L13
        if (r11 == null) goto L10;
        JSONObject r12 = r11.optJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L13
        if (r12 == null) goto L10;
        String r5 = r12.getString(RemoteMessageConst.Notification.URL);     // Catch: Exception -> L13
    L11:
        return new com.yy.socialplatformbase.d(r3, r4, r5, r6, r7, "");
    L10:
        r5 = "";
    L13:
        e = move-exception;
        m.e("ZaloUserInfoManager", e);
        return null;
    }

    public com.yy.socialplatformbase.d g(s r10) {
        m.l("ZaloUserInfoManager", "getUserInfo", new Object[0]);
        if (this.b.b() == true) goto L8;
        m.l("ZaloUserInfoManager", "getUserInfo, token invalid", new Object[0]);
        if (r10 == null) goto L7;
        r10.a(101, new Exception("token is invalid!"));
    L7:
        return null;
    L8:
        this.d = true;
        String r5 = com.yy.socialplatform.platform.zalo.b.e();
        m.l("ZaloUserInfoManager", "getUserInfo accessToken %s", new Object[]{r5});
        ZaloSDK.Instance.getProfile(this.a, r5, new a(this, r10), new String[]{"id", "birthday", "gender", "picture", "name"});
        u.X(new b(this, r10), 15000);
        return null;
    }
}
