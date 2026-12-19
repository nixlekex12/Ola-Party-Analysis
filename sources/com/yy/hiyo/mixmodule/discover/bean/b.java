package com.yy.hiyo.mixmodule.discover.bean;

import androidx.annotation.Nullable;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.framework.core.v;
import com.yy.hiyo.login.base.k;
import common.Header;
import ikxd.apigateway.ApiGateway;
import ikxd.apigateway.EFromType;
import ikxd.apigateway.FriendListType;
import ikxd.apigateway.GetDiscoverPeopleReq;
import ikxd.apigateway.Uri;
import ikxd.apigateway.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private static String b = "DiscoverDataModel";
    private long a;

    class a extends com.yy.hiyo.proto.callback.d<ApiGateway> {
        final /* synthetic */ GetDiscoverPeopleReq d;
        final /* synthetic */ com.yy.appbase.callback.b f;
        final /* synthetic */ b g;

        a(b r1, GetDiscoverPeopleReq r2, com.yy.appbase.callback.b r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((ApiGateway) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        public void m(@Nullable ApiGateway r7) {
            if (r7 != null) goto L4;
            return;
        L4:
            Header r0 = r7.header;
            if (r0.seqid.longValue() == b.a(this.g)) goto L7;
            return;
        L7:
            String r1 = b.b();
            GetDiscoverPeopleReq r3 = this.d;
            m.l(r1, "requestDiscoverPeople onResponse seqId: %s, lat: %s, long: %s", new Object[]{r0.seqid, r3.latitude, r3.longitude});
            b.c(this.g, r7.get_discover_people_res.users, this.f);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.discover.bean.b$b, reason: collision with other inner class name */
    public static class C2089b {
        static b a;

        static {
            a = new b();
        }
    }

    static {
    }

    public b() {
    }

    static /* synthetic */ long a(b r2) {
        return r2.a;
    }

    static /* synthetic */ String b() {
        return b;
    }

    static /* synthetic */ void c(b r0, List r1, com.yy.appbase.callback.b r2) {
        r0.d(r1, r2);
    }

    private void d(List<UserInfo> r6, com.yy.appbase.callback.b<List<e>> r7) {
        m.o();
        if (r.f(r6) == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList(r.t(r6));
        Iterator<UserInfo> r8 = r6.iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        UserInfo r1 = r8.next();
        r0.add(e.i().i(r1.avatar).j(r1.nick).h(r1.dist).m(r1.uid.longValue()).k(r1.sex.intValue()).l(e(r1.type.longValue())).g());
        goto L7
    L9:
        if (r7 == null) goto L13;
        r7.O1(r0, new Object[0]);
        return;
    }

    private int e(long r4) {
        if (r4 != FriendListType.EFB.getValue()) goto L7;
        return 1;
    L7:
        if (r4 != FriendListType.ENearby.getValue()) goto L11;
        return 2;
    L11:
        if (r4 != FriendListType.ELike.getValue()) goto L14;
        return 4;
    L14:
        return 3;
    }

    public static b f() {
        return C2089b.a;
    }

    public boolean g() {
        if (l.K() == true) goto L5;
    L9:
        boolean r0 = false;
    L10:
        m.l(b, "needShowGuide isStartAtFirstInstalled %s, AB: %s, SettingFlagKeys.KEY_DISCOVER_PEOPLE_GUIDE: %s, show: %s", new Object[]{Boolean.valueOf(l.K()), com.yy.appbase.abtest.newab.d.o.getTest(), Boolean.valueOf(d1.g("is_first_show_discover_people_guide", true)), Boolean.valueOf(r0)});
        return r0;
    L5:
        if (com.yy.appbase.abtest.newab.a.d.equals(com.yy.appbase.abtest.newab.d.o.getTest()) == false) goto L9;
        if (d1.g("is_first_show_discover_people_guide", true) == false) goto L9;
        r0 = true;
        goto L10
    }

    public void h(EFromType r7, boolean r8, int r9, com.yy.appbase.callback.b<List<e>> r10) {
        if (r8 == false) goto L5;
        com.yy.location.e r11 = com.yy.location.d.f(true);
    L6:
        Object r1 = v.r().i(k.b);
        float r2 = 0.0f;
        if (r11 != null) goto L9;
        float r3 = 0.0f;
    L10:
        if (r11 == null) goto L13;
        r2 = (float) r11.f();
    L13:
        Header r12 = com.yy.hiyo.proto.r.o().l("ikxd_apigateway_d");
        GetDiscoverPeopleReq.Builder r13 = new GetDiscoverPeopleReq.Builder().latitude(Float.valueOf(r3)).longitude(Float.valueOf(r2)).sex(Long.valueOf(r9));
        if ((r1 instanceof Integer) == false) goto L16;
        long r4 = ((Integer) r1).longValue();
    L17:
        GetDiscoverPeopleReq r14 = r13.my_sex(Long.valueOf(r4)).from_type(Long.valueOf(r7.getValue())).limit(300L).build();
        ApiGateway r15 = new ApiGateway.Builder().header(r12).uri(Uri.kUriGetDiscoverPeopleReq).get_discover_people_req(r14).build();
        this.a = r12.seqid.longValue();
        m.l(b, "requestDiscoverPeople seqId: %s, lat: %s, long: %s", new Object[]{r12.seqid, r14.latitude, r14.longitude});
        com.yy.hiyo.proto.r.o().G(r15, new a(this, r14, r10));
        return;
    L16:
        r4 = 1;
        goto L17
    L9:
        r3 = (float) r11.e();
        goto L10
    L5:
        r11 = null;
        goto L6
    }

    public void i() {
        m.l(b, "setGuideShowed", new Object[0]);
        d1.u("is_first_show_discover_people_guide", false);
    }
}
