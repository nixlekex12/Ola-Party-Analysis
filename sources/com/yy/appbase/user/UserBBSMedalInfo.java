package com.yy.appbase.user;

import androidx.annotation.NonNull;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.cache.g;
import com.yy.base.cache.h;
import com.yy.base.cache.i;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.List;
import net.ihago.medal.srv.mgr.MedalInfo;
import net.ihago.medal.srv.mgr.UserMedalInfos;

/* JADX INFO: loaded from: classes5.dex */
public class UserBBSMedalInfo extends e {
    private static com.yy.base.cache.e<UserBBSMedalInfo> cache;

    @KvoFieldAnnotation(name = "medalInfoList")
    public List<MedalInfo> medalInfoList;

    @KvoFieldAnnotation(name = "uid")
    public long uid;

    class a extends com.yy.base.cache.e.c<UserBBSMedalInfo> {
        a() {
        }

        @Override // com.yy.base.cache.e.c
        public /* bridge */ /* synthetic */ UserBBSMedalInfo b(@NonNull h r1) {
            return d(r1);
        }

        @Override // com.yy.base.cache.e.c
        public void c(@NonNull h r3, @NonNull i<UserBBSMedalInfo> r4) {
            Long r5 = (Long) r3.b(0);
            ((g0) ServiceManagerProxy.d().U(g0.class)).pt(new Long[]{r5});
        }

        public UserBBSMedalInfo d(@NonNull h r4) {
            UserBBSMedalInfo r0 = new UserBBSMedalInfo();
            r0.uid = ((Long) r4.b(0)).longValue();
            return r0;
        }
    }

    static {
        cache = g.b(UserBBSMedalInfo.class, new a());
    }

    public UserBBSMedalInfo() {
        this.medalInfoList = new ArrayList();
    }

    public static UserBBSMedalInfo info(long r5) {
        h r1 = h.a(new Object[]{Long.valueOf(r5)});
        if (cache.n(r1, false) != null) goto L6;
        ((g0) ServiceManagerProxy.d().U(g0.class)).pt(new Long[]{Long.valueOf(r5)});
    L6:
        return cache.m(r1);
    }

    public UserBBSMedalInfo fromProto(UserMedalInfos r3) {
        UserBBSMedalInfo r0 = info(r3.uid.longValue());
        ArrayList r1 = new ArrayList();
        List<MedalInfo> r4 = r3.medal_infos;
        if (r4 == null) goto L5;
        r1.addAll(r4);
    L5:
        r0.setValue("medalInfoList", r1);
        return r0;
    }
}
