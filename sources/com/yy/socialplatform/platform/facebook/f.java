package com.yy.socialplatform.platform.facebook;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.socialplatformbase.callback.s;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
class f extends com.yy.socialplatform.platform.facebook.a {
    private HashMap<String, com.yy.socialplatformbase.d> c;

    class a implements GraphRequest.d {
        final /* synthetic */ s a;
        final /* synthetic */ f b;

        a(f r1, s r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.facebook.GraphRequest.d
        public void a(JSONObject r4, GraphResponse r5) {
            if (r5 != null) goto L6;
            f.e(this.b, this.a, 108, new Exception("response is empty!"));
            return;
        L6:
            FacebookRequestError r0 = r5.b();
            if (r0 == null) goto L9;
            int r1 = r0.getErrorCode();
        L10:
            if (r0 != null) goto L12;
            FacebookException r2 = null;
        L14:
            if (r5.c() != null) goto L17;
            if (r2 != null) goto L17;
            r2 = new FacebookException("GraphObjectPagingLoader received neither a result nor an error.");
        L17:
            if (r2 == null) goto L20;
            f.e(this.b, this.a, this.b.a(r1), r2);
            return;
        L20:
            com.yy.socialplatformbase.d r6 = f.f(this.b, r5.c());
            if (r6 != null) goto L24;
            f.e(this.b, this.a, 108, new Exception("parse data error!"));
            return;
        L24:
            if (com.yy.base.g.f == false) goto L26;
            m.l("FacebookUserInfoManger", "user:" + r6.toString(), new Object[0]);
        L26:
            HashMap r7 = f.g(this.b);
            monitor-enter(r7);
            f.g(this.b).put(r6.c(), r6);     // Catch: Throwable -> L34
            monitor-exit(r7);     // Catch: Throwable -> L34
            s r8 = this.a;
            if (r8 == null) goto L40;
            r8.b(r6);
            return;
        L40:
            return;
        L34:
            th = move-exception;
            throw th;
        L12:
            r2 = r0.getException();
            goto L14
        L9:
            r1 = 108;
            goto L10
        }
    }

    f(Context r1, i r2) {
        super(r1, r2);
        this.c = new HashMap(3);
        h.a();
    }

    static /* synthetic */ void e(f r0, s r1, int r2, Exception r3) {
        r0.j(r1, r2, r3);
    }

    static /* synthetic */ com.yy.socialplatformbase.d f(f r0, JSONObject r1) {
        return r0.k(r1);
    }

    static /* synthetic */ HashMap g(f r0) {
        return r0.c;
    }

    private GraphRequest h(GraphRequest.d r4) {
        GraphRequest r5 = GraphRequest.C(AccessToken.getCurrentAccessToken(), r4);
        androidx.collection.b r0 = new androidx.collection.b();
        r0.add("email");
        r0.add("birthday");
        r0.add("gender");
        Set<String> r1 = b(r0);
        Bundle r2 = r5.u();
        r2.putString("fields", TextUtils.join(",", r1));
        r5.J(r2);
        return r5;
    }

    private void j(s r1, int r2, Exception r3) {
        if (r1 == null) goto L5;
        r1.a(r2, r3);
        m.e("FacebookUserInfoManger", r3);
        return;
    }

    private com.yy.socialplatformbase.d k(JSONObject r17) {
        if (r17 != null) goto L38;
        return null;
    L38:
        String r10 = r17.optString("id");     // Catch: Exception -> L35
        if (p1.E(r10) == false) goto L8;
        return null;
    L8:
        String r11 = r17.optString("name");     // Catch: Exception -> L35
        if (r17.has("picture") == false) goto L20;
        JSONObject r6 = r17.optJSONObject("picture");     // Catch: Exception -> L35
        if (r6 == null) goto L20;
        if (r6.has(RemoteMessageConst.DATA) == false) goto L20;
        JSONObject r3 = r6.optJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L35
        if (r3 == null) goto L20;
        if (r3.has(RemoteMessageConst.Notification.URL) == false) goto L20;
        String r12 = r3.optString(RemoteMessageConst.Notification.URL);     // Catch: Exception -> L35
    L22:
        if (r17.has("gender") == false) goto L24;
        String r13 = r17.optString("gender");     // Catch: Exception -> L35
    L26:
        if (r17.has("email") == false) goto L28;
        String r15 = r17.optString("email");     // Catch: Exception -> L35
    L30:
        if (r17.has("birthday") == false) goto L32;
        String r14 = r17.optString("birthday");     // Catch: Exception -> L35
    L33:
        return new com.yy.socialplatformbase.d(r10, r11, r12, r13, r14, r15);
    L32:
        r14 = "";
        goto L33
    L28:
        r15 = "";
        goto L30
    L24:
        r13 = "";
    L20:
        r12 = "";
    L35:
        e = move-exception;
        m.e("FacebookUserInfoManger", e);
        return null;
    }

    @Override // com.yy.socialplatform.platform.facebook.a
    public void c() {
    }

    @Override // com.yy.socialplatform.platform.facebook.a
    public void d() {
    }

    public com.yy.socialplatformbase.d i(s r5) {
        AccessToken r0 = AccessToken.getCurrentAccessToken();
        if (r0 == null) goto L5;
        String r1 = r0.getUserId();
    L7:
        if (p1.G(r1) == false) goto L22;
        HashMap<String, com.yy.socialplatformbase.d> r2 = this.c;
        monitor-enter(r2);
        com.yy.socialplatformbase.d r3 = this.c.get(r1);     // Catch: Throwable -> L18
        if (r3 == null) goto L16;
        if (r5 == null) goto L14;
        r5.b(r3);     // Catch: Throwable -> L18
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
        if (r5 == null) goto L25;
        r5.a(101, new Exception("token is invalid!"));
    L25:
        return null;
    L26:
        h(new a(this, r5)).l();
        return null;
    L5:
        r1 = null;
        goto L7
    }
}
