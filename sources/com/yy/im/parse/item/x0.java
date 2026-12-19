package com.yy.im.parse.item;

import android.os.Message;
import androidx.annotation.Nullable;
import com.yy.appbase.data.oas.OfficialAccountsDb;
import com.yy.appbase.data.oas.OfficialAccountsMsgDb;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class x0 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    class a implements Runnable {
        final /* synthetic */ com.yy.framework.core.y a;
        final /* synthetic */ x0 b;

        a(x0 r1, com.yy.framework.core.y r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.framework.core.z.i().l(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.hiyo.im.session.base.data.b a;
        final /* synthetic */ x0 b;

        b(x0 r1, com.yy.hiyo.im.session.base.data.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null) goto L10;
            Message r0 = Message.obtain();
            r0.what = com.yy.hiyo.im.m.x;
            r0.obj = this.a;
            com.yy.framework.core.v.r().v(r0);
            if (this.a.b() != null) goto L7;
            return;
        L7:
            if (com.yy.base.utils.r.f(this.a.b().d()) == true) goto L12;
            OfficialAccountsDb r1 = this.a.b();
            OfficialAccountsMsgDb r2 = r1.d().get(0);
            com.yy.hiyo.im.base.p.a.e(r1.g(), r2.c(), "3", false, 4, 1, 0);
            return;
        L12:
            return;
        }
    }

    public x0(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    private void b(com.yy.hiyo.im.session.base.data.b r2) {
        com.yy.base.taskexecutor.u.W(new b(this, r2));
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r14) {
        JSONObject r1 = (JSONObject) com.yy.hiyo.im.p.c(r14).first;
        if (r1 != null) goto L32;
        if (com.yy.base.utils.g.e() == true) goto L8;
        return null;
    L8:
        throw new IllegalArgumentException("官方号信息解析出错" + r14.d());
    L32:
        JSONObject r3 = com.yy.base.utils.json.a.f(r14.h());     // Catch: JSONException -> L18
        String r4 = r3.optString("push_source");     // Catch: JSONException -> L18
    L16:
        e = e;
    L20:
        com.yy.base.logger.m.e("MsgInnerOfficialAccount", e);
    L21:
        JSONObject r0 = r1.optJSONObject("info");
        if (r0 == null) goto L28;
        OfficialAccountsDb r2 = OfficialAccountsDb.a(r0);
        com.yy.hiyo.im.session.base.data.b r5 = new com.yy.hiyo.im.session.base.data.b(r14.n(), r14.l(), r14.m(), r14.b(), r2);
        r5.g(r4);
        com.yy.base.taskexecutor.u.W(new a(this, com.yy.framework.core.y.b(com.yy.hiyo.im.q.q, r5)));
        if (r2.f() != 3) goto L28;
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.M.getTest()) == false) goto L28;
        b(r5);
    L28:
        return null;
    L12:
        if (r3.has("display_front") == false) goto L14;
        this.a.a(r14, r4, r3.optBoolean("display_front"));     // Catch: JSONException -> L16
    L29:
        goto L21
    L14:
        this.a.a(r14, r4, false);     // Catch: JSONException -> L16
    L18:
        e = e;
        r4 = null;
        goto L20
    }
}
