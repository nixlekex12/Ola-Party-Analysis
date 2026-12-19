package com.yy.hiyo.moduleloader.fakeModules.socialplatform;

import android.content.Context;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.socialplatformbase.c;
import com.yy.socialplatformbase.callback.i;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.moduleloader.fakeModules.socialplatform.a$a, reason: collision with other inner class name */
    class C2173a implements c.a {
        final /* synthetic */ FragmentActivity a;

        /* JADX INFO: renamed from: com.yy.hiyo.moduleloader.fakeModules.socialplatform.a$a$a, reason: collision with other inner class name */
        class C2174a extends com.yy.socialplatformbase.a {
            final /* synthetic */ C2173a d;

            C2174a(C2173a r1, Context r2, int r3) {
                this.d = r1;
                super(r2, r3);
            }

            @Override // com.yy.socialplatformbase.a
            public String g() {
                return "";
            }

            @Override // com.yy.socialplatformbase.a
            public Object k(Message r1) {
                return "";
            }

            @Override // com.yy.socialplatformbase.a
            public void p(i r3) {
                ToastUtils.q(g.b, "SocialPlatform module is excluded", 0);
            }

            @Override // com.yy.socialplatformbase.a
            public void q() {
            }
        }

        C2173a(FragmentActivity r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.c.a
        public com.yy.socialplatformbase.a a(int r3) {
            return new C2174a(this, this.a, r3);
        }
    }

    public static void a(FragmentActivity r1) {
        c.e(r1, new C2173a(r1));
    }
}
