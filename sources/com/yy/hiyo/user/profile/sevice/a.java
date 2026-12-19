package com.yy.hiyo.user.profile.sevice;

import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.f;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.i;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.hiyo.user.profile.q2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class a extends k {
    private final HashMap<String, UserInfoKS> a;

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.sevice.a$a, reason: collision with other inner class name */
    class C2421a implements INetRespCallback<ProfileListBean> {
        final /* synthetic */ i a;
        final /* synthetic */ HashMap b;
        final /* synthetic */ a c;

        C2421a(a r1, i r2, HashMap r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(g r2, Exception r3, int r4) {
            m.l("AccountTransformService", "error =" + r3, new Object[0]);
            i r5 = this.a;
            if (r5 == null) goto L6;
            r5.c("11111", r3);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r7, BaseResponseBean<ProfileListBean> r8, int r9) {
            if (com.yy.base.g.f == false) goto L5;
            m.l("AccountTransformService", "success = " + r7, new Object[0]);
        L5:
            List<ProfileListBean.ProfileListUserItem> r10 = null;
            String r11 = null;
        L18:
            boolean r0 = false;
        L19:
            String r2 = "";
            boolean r5 = r0;
            String r1 = "11112";
        L21:
            if (r5 == true) goto L26;
            i r12 = this.a;
            if (r12 == null) goto L76;
            r12.c(r1, new RuntimeException(r2));
            return;
        L76:
            return;
        L26:
            if (r10 != null) goto L62;
        L51:
            i r13 = this.a;
            if (r13 == null) goto L77;
            r13.b(this.b);
            return;
        L77:
            return;
        L62:
        L49:
            e = move-exception;
            m.d("AccountTransformService", "getUserInfoByThirdPartyAccount error: " + e.toString(), new Object[0]);
            goto L51
        L28:
            if (r10.size() <= 0) goto L51;
            HashMap r14 = a.tO(this.c);     // Catch: Exception -> L49
            monitor-enter(r14);     // Catch: Exception -> L49
            Iterator<ProfileListBean.ProfileListUserItem> r15 = r10.iterator();     // Catch: Throwable -> L46
        L33:
            if (r15.hasNext() == false) goto L44;
            ProfileListBean.ProfileListUserItem r3 = r15.next();     // Catch: Throwable -> L46
            if (r3 == null) goto L33;
            if (r3.uid == null) goto L33;
            if (p1.E(r3.bindAccount) == true) goto L33;
            if (r3.ver == null) goto L33;
            UserInfoKS r4 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r3.uid.longValue());     // Catch: Throwable -> L46
            q2.b(r3, r4);     // Catch: Throwable -> L46
            ((g0) ServiceManagerProxy.getService(g0.class)).qv(r4);     // Catch: Throwable -> L46
            this.b.put(r3.bindAccount, r4);     // Catch: Throwable -> L46
            a.tO(this.c).put(r3.bindAccount, r4);     // Catch: Throwable -> L46
            goto L33
        L44:
            monitor-exit(r14);     // Catch: Throwable -> L46
        L46:
            th = move-exception;
            throw th;     // Catch: Exception -> L49
        L7:
            if (r8.isSuccess() == true) goto L10;
            r1 = String.valueOf(r8.code);     // Catch: Exception -> L18
            String r16 = r8.message;     // Catch: Exception -> L18
            boolean r6 = false;
            List<ProfileListBean.ProfileListUserItem> r17 = null;
            r11 = r16;
        L17:
            r5 = r6;
            r2 = r11;
            r10 = r17;
            goto L21
        L10:
            r0 = true;
            String r18 = String.valueOf(r8.code);     // Catch: Exception -> L55
            ProfileListBean r19 = r8.data;     // Catch: Exception -> L55
            if (r19 == null) goto L15;
            r17 = r19.userInfo;     // Catch: Exception -> L55
        L16:
            r1 = r18;
            r6 = true;
            goto L17
        L15:
            r17 = null;
            goto L16
        }
    }

    public a(com.yy.framework.core.m r2) {
        super(r2);
        this.a = new HashMap(10);
    }

    static /* synthetic */ HashMap tO(a r0) {
        return r0.a;
    }

    private String uO(ArrayList<String> r3) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("account", new JSONArray(r3));     // Catch: JSONException -> L6
        return r0.toString();
    L6:
        e = move-exception;
        m.e("AccountTransformService", e);
        return "";
    }

    public void AF(ArrayList<String> r6, i r7) {
        if (r6 != null) goto L4;
    L34:
        if (r7 == null) goto L49;
        r7.c("11113", new RuntimeException());
        return;
    L49:
        return;
    L4:
        if (r6.size() <= 0) goto L34;
        HashMap<String, UserInfoKS> r0 = new HashMap();
        ArrayList<String> r1 = new ArrayList();
        Iterator<String> r8 = r6.iterator();
    L8:
        if (r8.hasNext() == false) goto L23;
        String r2 = r8.next();
        if (p1.E(r2) == true) goto L8;
        HashMap<String, UserInfoKS> r3 = this.a;
        monitor-enter(r3);
        UserInfoKS r4 = this.a.get(r2);     // Catch: Throwable -> L19
        monitor-exit(r3);     // Catch: Throwable -> L19
        if (r4 != null) goto L17;
        r1.add(r2);
        goto L8
    L17:
        r0.put(r2, r4);
    L19:
        th = move-exception;
        throw th;
    L23:
        if (r1.size() != 0) goto L27;
        if (r7 == null) goto L47;
        r7.b(r0);
        return;
    L47:
        return;
    L27:
        String r9 = uO(r1);
        if (p1.E(r9) == false) goto L32;
        if (r7 == null) goto L48;
        r7.c("11113", new RuntimeException("create request params error!"));
        return;
    L48:
        return;
    L32:
        HttpUtil.httpReqPostString(UriProvider.s0() + UriProvider.k0 + "&token=" + String.valueOf(com.yy.appbase.account.b.n()), r9, null, new C2421a(this, r7, r0));
    }
}
