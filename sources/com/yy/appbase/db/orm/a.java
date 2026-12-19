package com.yy.appbase.db.orm;

import androidx.annotation.NonNull;
import com.yy.appbase.db.orm.bean.KvoDbBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvo.UserInfoKS_;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.cache.i;
import io.objectbox.BoxStore;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a extends b {

    /* JADX INFO: renamed from: com.yy.appbase.db.orm.a$a, reason: collision with other inner class name */
    class C0745a extends com.yy.base.cache.e.c<UserInfoKS> {
        final /* synthetic */ a a;

        C0745a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.base.cache.e.c
        public /* bridge */ /* synthetic */ UserInfoKS b(@NonNull com.yy.base.cache.h r1) {
            return d(r1);
        }

        @Override // com.yy.base.cache.e.c
        public void c(@NonNull com.yy.base.cache.h r3, @NonNull i<UserInfoKS> r4) {
            ((g0) ServiceManagerProxy.getService(g0.class)).EB(((Long) r3.b(0)).longValue(), null);
        }

        public UserInfoKS d(@NonNull com.yy.base.cache.h r4) {
            return com.yy.appbase.kvo.b.a.a(((Long) r4.b(0)).longValue());
        }
    }

    public a(@NonNull BoxStore r1) {
        super(r1);
    }

    @Override // com.yy.appbase.db.orm.b
    @NonNull
    protected ConcurrentHashMap<Class<? extends KvoDbBean>, g<? extends KvoDbBean>> a(@NonNull BoxStore r6) {
        ConcurrentHashMap<Class<? extends KvoDbBean>, g<? extends KvoDbBean>> r1 = new ConcurrentHashMap();
        r1.put(UserInfoKS.class, new com.yy.appbase.db.orm.cache.d().g(UserInfoKS.class).h(UserInfoKS_.uid).i(r6).f(new com.yy.base.cache.g.a().a(new C0745a(this)).c(3600000).d(512)));
        return r1;
    }
}
