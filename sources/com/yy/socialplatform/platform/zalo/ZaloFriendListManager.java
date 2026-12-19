package com.yy.socialplatform.platform.zalo;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.socialplatformbase.callback.g;
import com.zing.zalo.zalosdk.oauth.ZaloOpenAPICallback;
import com.zing.zalo.zalosdk.oauth.ZaloSDK;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ZaloFriendListManager {
    private Context a;
    private c b;
    private boolean c;
    private g d;
    private final ZaloOpenAPICallback e;

    @Keep
    private final ArrayList<ZaloOpenAPICallback> keepOpenApiCallback;

    class a implements ZaloOpenAPICallback {
        final /* synthetic */ ZaloFriendListManager a;

        /* JADX INFO: renamed from: com.yy.socialplatform.platform.zalo.ZaloFriendListManager$a$a, reason: collision with other inner class name */
        class C2707a implements ZaloOpenAPICallback {
            final /* synthetic */ ArrayList a;
            final /* synthetic */ a b;

            C2707a(a r1, ArrayList r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.zing.zalo.zalosdk.oauth.ZaloOpenAPICallback
            public void onResult(JSONObject r4) {
                ZaloFriendListManager.a(this.b.a).remove(this);
                m.l("ZaloFriendList", "getFriendListUsedApp response = " + r4, new Object[0]);
                this.a.addAll(ZaloFriendListManager.d(this.b.a, r4));
                if (ZaloFriendListManager.f(this.b.a) == null) goto L6;
                ZaloFriendListManager.f(this.b.a).b(this.a);
                return;
            }
        }

        a(ZaloFriendListManager r1) {
            this.a = r1;
            ZaloFriendListManager.a(r1).add(this);
        }

        @Override // com.zing.zalo.zalosdk.oauth.ZaloOpenAPICallback
        public void onResult(JSONObject r12) {
            m.l("ZaloFriendList", "getFriendListInvitable response = " + r12, new Object[0]);
            ZaloFriendListManager.c(this.a, false);
            ArrayList r13 = ZaloFriendListManager.d(this.a, r12);
            if (com.yy.base.g.f == false) goto L5;
            m.l("ZaloFriendList", "user:" + r13.toString(), new Object[0]);
        L5:
            ZaloSDK.Instance.getFriendListUsedApp(ZaloFriendListManager.e(this.a), com.yy.socialplatform.platform.zalo.b.e(), 0, 999, new C2707a(this, r13), new String[]{"id", "name", "gender", "picture"});
        }
    }

    class b implements Runnable {
        final /* synthetic */ g a;
        final /* synthetic */ ZaloFriendListManager b;

        b(ZaloFriendListManager r1, g r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("ZaloFriendList", "getUserInfo timeout isRequesting=%b", new Object[]{Boolean.valueOf(ZaloFriendListManager.b(this.b))});
            if (ZaloFriendListManager.b(this.b) == false) goto L6;
            ZaloFriendListManager.g(this.b, this.a, 108, new Exception("request zalo profile timeout!"));
            ZaloFriendListManager.c(this.b, false);
            return;
        }
    }

    public ZaloFriendListManager(Context r2, c r3) {
        this.keepOpenApiCallback = new ArrayList();
        this.e = new a(this);
        this.a = r2;
        this.b = r3;
    }

    static /* synthetic */ ArrayList a(ZaloFriendListManager r0) {
        return r0.keepOpenApiCallback;
    }

    static /* synthetic */ boolean b(ZaloFriendListManager r0) {
        return r0.c;
    }

    static /* synthetic */ boolean c(ZaloFriendListManager r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ ArrayList d(ZaloFriendListManager r0, JSONObject r1) {
        return r0.k(r1);
    }

    static /* synthetic */ Context e(ZaloFriendListManager r0) {
        return r0.a;
    }

    static /* synthetic */ g f(ZaloFriendListManager r0) {
        return r0.d;
    }

    static /* synthetic */ void g(ZaloFriendListManager r0, g r1, int r2, Exception r3) {
        r0.i(r1, r2, r3);
    }

    private void i(g r1, int r2, Exception r3) {
        if (r1 == null) goto L5;
        r1.a(r2, r3);
        Log.e("ZaloFriendList", r3.getMessage());
        return;
    }

    private com.yy.socialplatformbase.data.f j(JSONObject r9) {
        if (r9 != null) goto L27;
        return null;
    L27:
        String r4 = r9.optString("id");     // Catch: Exception -> L24
        if (p1.E(r4) == false) goto L8;
        return null;
    L8:
        String r5 = r9.optString("name");     // Catch: Exception -> L24
        if (p1.m("Zalo", r5) == false) goto L11;
        return null;
    L11:
        String r6 = "";
        if (r9.has("picture") == false) goto L22;
        JSONObject r10 = r9.optJSONObject("picture");     // Catch: Exception -> L24
        if (r10 == null) goto L22;
        if (r10.has(RemoteMessageConst.DATA) == false) goto L22;
        JSONObject r11 = r10.optJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L24
        if (r11 == null) goto L22;
        if (r11.has(RemoteMessageConst.Notification.URL) == false) goto L22;
        r6 = r11.optString(RemoteMessageConst.Notification.URL);     // Catch: Exception -> L24
    L22:
        return new com.yy.socialplatformbase.data.f(r4, r5, r6);
    L24:
        e = move-exception;
        m.e("ZaloFriendList", e);
        return null;
    }

    private ArrayList<com.yy.socialplatformbase.data.f> k(JSONObject r5) {
        ArrayList<com.yy.socialplatformbase.data.f> r0 = new ArrayList();
        JSONArray r6 = r5.optJSONArray(RemoteMessageConst.DATA);
        if (r6 == null) goto L12;
        int r1 = r6.length();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L12;
        JSONObject r3 = r6.optJSONObject(r2);
        if (r3 == null) goto L11;
        com.yy.socialplatformbase.data.f r4 = j(r3);
        if (r4 == null) goto L11;
        r0.add(r4);
    L11:
        r2 = r2 + 1;
    L12:
        return r0;
    }

    public void h(g r12) {
        this.d = r12;
        if (this.b.b() == true) goto L7;
        if (r12 == null) goto L9;
        r12.a(101, new Exception("token is invalid!"));
        return;
    L9:
        return;
    L7:
        m.l("ZaloFriendList", "getUserInfo", new Object[0]);
        this.c = true;
        ZaloSDK r4 = ZaloSDK.Instance;
        Context r5 = this.a;
        String r6 = com.yy.socialplatform.platform.zalo.b.e();
        ZaloOpenAPICallback r9 = this.e;
        r4.getFriendListInvitable(r5, r6, 0, 999, r9, new String[]{"id", "name", "gender", "picture"});
        u.X(new b(this, r12), 15000);
    }
}
