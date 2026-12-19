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
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class b extends com.yy.socialplatform.platform.facebook.a {
    private final HashMap<String, ArrayList<com.yy.socialplatformbase.data.f>> c;

    class a implements GraphRequest.b {
        final /* synthetic */ com.yy.socialplatformbase.callback.g a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        a(b r1, com.yy.socialplatformbase.callback.g r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.facebook.GraphRequest.b
        public void a(GraphResponse r7) {
            int r0 = 108;
            if (r7 != null) goto L6;
            b.e(this.c, this.a, 108, new Exception("response is empty!"));
            return;
        L6:
            FacebookRequestError r1 = r7.b();
            if (r1 == null) goto L9;
            r0 = r1.getErrorCode();
        L9:
            if (r1 != null) goto L11;
            FacebookException r2 = null;
        L13:
            if (r7.c() != null) goto L16;
            if (r2 != null) goto L16;
            r2 = new FacebookException("GraphObjectPagingLoader received neither a result nor an error.");
        L16:
            if (r2 == null) goto L19;
            int r8 = this.c.a(r0);
            b.e(this.c, this.a, r8, r2);
            return;
        L19:
            JSONArray r9 = r7.c().optJSONArray(RemoteMessageConst.DATA);
            ArrayList<com.yy.socialplatformbase.data.f> r3 = new ArrayList();
            if (r9 != null) goto L25;
            com.yy.socialplatformbase.callback.g r10 = this.a;
            if (r10 == null) goto L60;
            r10.b(r3);
            return;
        L60:
            return;
        L25:
            int r4 = r9.length();
            int r5 = 0;
        L26:
            if (r5 >= r4) goto L34;
            JSONObject r6 = r9.optJSONObject(r5);
            if (r6 == null) goto L32;
            com.yy.socialplatformbase.data.f r11 = b.f(this.c, r6);
            if (r11 == null) goto L32;
            r3.add(r11);
        L32:
            r5 = r5 + 1;
            goto L26
        L34:
            if (r3.size() <= 0) goto L43;
            HashMap r12 = b.g(this.c);
            monitor-enter(r12);
            b.g(this.c).put(this.b, r3);     // Catch: Throwable -> L40
            monitor-exit(r12);     // Catch: Throwable -> L40
        L40:
            th = move-exception;
            throw th;
        L43:
            com.yy.socialplatformbase.callback.g r13 = this.a;
            if (r13 == null) goto L47;
            r13.b(r3);
        L47:
            if (com.yy.base.g.f == false) goto L52;
            Iterator<com.yy.socialplatformbase.data.f> r14 = r3.iterator();
        L50:
            if (r14.hasNext() == false) goto L61;
            m.l("FacebookFriendListManger", r14.next().toString(), new Object[0]);
            goto L50
        L61:
            return;
        L52:
            return;
        L11:
            r2 = r1.getException();
            goto L13
        }
    }

    public b(Context r1, i r2) {
        super(r1, r2);
        this.c = new HashMap(3);
        h.a();
    }

    static /* synthetic */ void e(b r0, com.yy.socialplatformbase.callback.g r1, int r2, Exception r3) {
        r0.j(r1, r2, r3);
    }

    static /* synthetic */ com.yy.socialplatformbase.data.f f(b r0, JSONObject r1) {
        return r0.k(r1);
    }

    static /* synthetic */ HashMap g(b r0) {
        return r0.c;
    }

    private GraphRequest h(String r5, Set<String> r6) {
        GraphRequest r7 = GraphRequest.B(AccessToken.getCurrentAccessToken(), r5 + "/friends", null);
        HashSet r0 = new HashSet(r6);
        r0.addAll(Arrays.asList(new String[]{"id", "name"}));
        int r8 = x0.d(R.dimen.default_user_icon_height);
        String r9 = p1.p("picture.height(%d).width(%d)", new Object[]{Integer.valueOf(r8), Integer.valueOf(r8)});
        if (r9 == null) goto L5;
        r0.add(r9);
    L5:
        Bundle r10 = r7.u();
        r10.putString("fields", TextUtils.join(",", r0));
        r7.J(r10);
        return r7;
    }

    private void j(com.yy.socialplatformbase.callback.g r1, int r2, Exception r3) {
        if (r1 == null) goto L5;
        r1.a(r2, r3);
        m.e("FacebookFriendListManger", r3);
        return;
    }

    private com.yy.socialplatformbase.data.f k(JSONObject r9) {
        if (r9 != null) goto L24;
        return null;
    L24:
        String r4 = r9.optString("id");     // Catch: Exception -> L21
        if (p1.E(r4) == false) goto L8;
        return null;
    L8:
        String r5 = r9.optString("name");     // Catch: Exception -> L21
        String r6 = "";
        if (r9.has("picture") == false) goto L19;
        JSONObject r10 = r9.optJSONObject("picture");     // Catch: Exception -> L21
        if (r10 == null) goto L19;
        if (r10.has(RemoteMessageConst.DATA) == false) goto L19;
        JSONObject r11 = r10.optJSONObject(RemoteMessageConst.DATA);     // Catch: Exception -> L21
        if (r11 == null) goto L19;
        if (r11.has(RemoteMessageConst.Notification.URL) == false) goto L19;
        r6 = r11.optString(RemoteMessageConst.Notification.URL);     // Catch: Exception -> L21
    L19:
        return new com.yy.socialplatformbase.data.f(r4, r5, r6);
    L21:
        e = move-exception;
        m.e("FacebookFriendListManger", e);
        return null;
    }

    @Override // com.yy.socialplatform.platform.facebook.a
    public /* bridge */ /* synthetic */ int a(int r1) {
        return super.a(r1);
    }

    @Override // com.yy.socialplatform.platform.facebook.a
    public /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    @Override // com.yy.socialplatform.platform.facebook.a
    public /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    public ArrayList<com.yy.socialplatformbase.data.f> i(com.yy.socialplatformbase.callback.g r6) {
        AccessToken r0 = AccessToken.getCurrentAccessToken();
        if (r0 != null) goto L5;
    L25:
        j(r6, 101, new Exception("token is invalid!"));
        return null;
    L5:
        if (p1.E(r0.getUserId()) == true) goto L25;
        String r1 = r0.getUserId();
        HashMap<String, ArrayList<com.yy.socialplatformbase.data.f>> r3 = this.c;
        monitor-enter(r3);
        ArrayList<com.yy.socialplatformbase.data.f> r4 = this.c.get(r1);     // Catch: Throwable -> L22
        if (r4 == null) goto L15;
        if (r6 == null) goto L13;
        r6.b(r4);     // Catch: Throwable -> L22
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L22
        return r4;
    L15:
        monitor-exit(r3);     // Catch: Throwable -> L22
        if (this.b.b() == true) goto L20;
        j(r6, 101, new Exception("token is invalid!"));
        return null;
    L20:
        GraphRequest r2 = h(r1, new androidx.collection.b());
        r2.F(new a(this, r6, r1));
        r2.l();
        return null;
    L22:
        th = move-exception;
        throw th;
    }
}
