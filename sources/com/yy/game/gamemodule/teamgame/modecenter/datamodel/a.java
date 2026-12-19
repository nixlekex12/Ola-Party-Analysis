package com.yy.game.gamemodule.teamgame.modecenter.datamodel;

import android.text.TextUtils;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.f;
import com.yy.base.taskexecutor.u;
import com.yy.game.gamemodule.teamgame.modecenter.model.l;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.modecenter.datamodel.a$a, reason: collision with other inner class name */
    class C0934a implements INetRespCallback<l> {
        final /* synthetic */ d a;
        final /* synthetic */ a b;

        C0934a(a r1, d r2) {
            this.b = r1;
            this.a = r2;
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
        public void onError(g r1, Exception r2, int r3) {
            a.a(this.b, this.a, r2.getMessage());
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<l> r2, int r3) {
            if (r2 != null) goto L5;
            a.a(this.b, this.a, "res is null");
            return;
        L5:
            if (r2.isSuccess() == true) goto L7;
            a.a(this.b, this.a, r2.message);
            return;
        L7:
            a.b(this.b, this.a, r2.data);
        }
    }

    class b implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ l b;
        final /* synthetic */ a c;

        b(a r1, d r2, l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b);
        }
    }

    class c implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        c(a r1, d r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onFail(this.b);
        }
    }

    public interface d {
        void a(l r1);

        void onFail(String r1);
    }

    public a() {
    }

    static /* synthetic */ void a(a r0, d r1, String r2) {
        r0.c(r1, r2);
    }

    static /* synthetic */ void b(a r0, d r1, l r2) {
        r0.d(r1, r2);
    }

    private void c(d r2, String r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        u.W(new c(this, r2, r3));
    }

    private void d(d r2, l r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        u.W(new b(this, r2, r3));
    }

    public void e(String r4, d r5) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        c(r5, "empty gid");
        return;
    L6:
        HashMap r0 = new HashMap(1);
        r0.put("gid", r4);
        HttpUtil.httpReq(UriProvider.f0(), r0, 1, new C0934a(this, r5));
    }
}
