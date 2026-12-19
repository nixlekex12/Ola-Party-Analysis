package com.hgrouter.generated;

import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class s3 implements com.hgrouter.service.e {

    private static class a {
        static final s3 a = null;

        static {
            a = new s3();
        }
    }

    public s3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.socialplatformbase.callback.q.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new com.yy.socialplatform.g();
    }
}
