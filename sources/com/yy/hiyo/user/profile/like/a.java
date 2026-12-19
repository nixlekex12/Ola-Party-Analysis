package com.yy.hiyo.user.profile.like;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.like.bean.GameResultLikeBean;
import com.yy.appbase.service.v;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.k;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public class a extends k implements v {

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.like.a$a, reason: collision with other inner class name */
    class C2412a extends u.i {
        final /* synthetic */ GameResultLikeBean a;
        final /* synthetic */ INetRespCallback b;
        final /* synthetic */ a c;

        C2412a(a r1, GameResultLikeBean r2, INetRespCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap r0 = new HashMap();     // Catch: Exception -> L4
            r0.put(RemoteMessageConst.DATA, com.yy.base.utils.json.a.o(this.a));     // Catch: Exception -> L4
            HttpUtil.httpReq(UriProvider.w0, r0, 1, this.b);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            m.e("LikeController", e);
        }
    }

    public a(com.yy.framework.core.m r1) {
        super(r1);
    }

    @Override // com.yy.appbase.service.v
    public void mr(GameResultLikeBean r2, INetRespCallback<GameResultLikeBean> r3) {
        u.q(new C2412a(this, r2, r3));
    }
}
