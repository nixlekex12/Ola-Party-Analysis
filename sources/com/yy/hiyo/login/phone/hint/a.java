package com.yy.hiyo.login.phone.hint;

import android.os.Message;
import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import com.yy.base.utils.g;
import com.yy.base.utils.r;
import com.yy.hiyo.login.v0;
import com.yy.socialplatformbase.callback.n;
import com.yy.socialplatformbase.data.e;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private Pattern a;
    private com.yy.base.callback.a<String> b;
    private e c;

    /* JADX INFO: renamed from: com.yy.hiyo.login.phone.hint.a$a, reason: collision with other inner class name */
    class C2059a implements n {
        final /* synthetic */ a a;

        C2059a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.n
        public void a(String r3) {
            if (r.s(r3) >= 4) goto L5;
            return;
        L5:
            if (a.a(this.a) == null) goto L9;
            a.a(this.a).onResponse(r3);
            v0.k();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.n
        public void onStartSuccess() {
            m.l("FTLogin HagoSmsRetriever", "start onSuccess", new Object[0]);
            v0.j();
        }
    }

    public a() {
        this.a = Pattern.compile("\\d{4,8}");
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(6);
        Message r1 = Message.obtain();
        r1.what = com.yy.socialplatformbase.b.e;
        Object r2 = r0.k(r1);
        if ((r2 instanceof e) == false) goto L6;
        this.c = (e) r2;
        return;
    L6:
        if (g.e() == true) goto L9;
        return;
    L9:
        throw new RuntimeException("why is null!");
    }

    static /* synthetic */ com.yy.base.callback.a a(a r0) {
        return r0.b;
    }

    public void b() {
        m.l("FTLogin HagoSmsRetriever", "onDestroy mSmsCodeListener %s", new Object[]{this.b});
        this.b = null;
        this.c.stop();
    }

    public void c(@NonNull com.yy.base.callback.a<String> r1) {
        this.b = r1;
    }

    public void d() {
        m.l("FTLogin HagoSmsRetriever", "start", new Object[0]);
        this.c.a(new C2059a(this));
    }
}
