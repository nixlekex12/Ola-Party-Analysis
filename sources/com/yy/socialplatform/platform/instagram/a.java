package com.yy.socialplatform.platform.instagram;

import android.content.Context;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.h;
import com.yy.base.utils.r;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.callback.k;
import com.yy.socialplatformbase.data.ShareData;

/* JADX INFO: loaded from: classes10.dex */
public class a extends com.yy.socialplatformbase.a {
    private b d;

    /* JADX INFO: renamed from: com.yy.socialplatform.platform.instagram.a$a, reason: collision with other inner class name */
    class RunnableC2701a implements Runnable {
        final /* synthetic */ ShareData a;
        final /* synthetic */ a b;

        RunnableC2701a(a r1, ShareData r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ShareData r0 = this.a;
            if (r0 == null) goto L9;
            String r1 = r0.getText();
            if (r.e(r1) == true) goto L7;
            h.a(r1);
        L7:
            ShareData r2 = this.a;
            r2.systemSharePkgName = this.b.g();
            a.C(this.b).a(a.B(this.b), this.a);
            return;
        }
    }

    public a(Context r1, int r2) {
        super(r1, r2);
        this.d = new b();
    }

    static /* synthetic */ Context B(a r0) {
        return r0.b;
    }

    static /* synthetic */ b C(a r0) {
        return r0.d;
    }

    @Override // com.yy.socialplatformbase.a
    public void A(ShareData r1, k r2) {
        super.A(r1, r2);
        u.W(new RunnableC2701a(this, r1));
    }

    @Override // com.yy.socialplatformbase.a
    public String f() {
        return "Instagram";
    }

    @Override // com.yy.socialplatformbase.a
    public String g() {
        return "com.instagram.android";
    }

    @Override // com.yy.socialplatformbase.a
    public void p(i r1) {
    }

    @Override // com.yy.socialplatformbase.a
    public void q() {
    }
}
