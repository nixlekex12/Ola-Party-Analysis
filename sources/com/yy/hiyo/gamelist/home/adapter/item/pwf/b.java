package com.yy.hiyo.gamelist.home.adapter.item.pwf;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvo.moduledata.PlatformPermissionModuleData;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.relation.base.friend.data.NewFriendsData;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class b extends com.yy.hiyo.gamelist.home.adapter.item.a<com.yy.hiyo.gamelist.home.adapter.item.pwf.c> implements com.yy.hiyo.gamelist.home.adapter.item.pwf.a {
    private static String c = "PwfItemPresenter";
    private com.yy.hiyo.gamelist.home.adapter.item.pwf.c a;
    private List<com.yy.hiyo.mixmodule.base.discover.b> b;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.l(true);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.pwf.b$b, reason: collision with other inner class name */
    class C1895b implements e.a {
        final /* synthetic */ b a;

        C1895b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.kvomodule.e.a
        public void a() {
            com.yy.base.event.kvo.a.a(e.k(com.yy.appbase.kvomodule.module.b.class), this.a, "onFriendsUpdate");
        }
    }

    class c implements a0 {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r2, String r3, String r4) {
            m.d(b.i(), "onNewFriendsUpdate getUserInfos failed : " + r3, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r1, List<UserInfoKS> r2) {
            if (b.h(this.a) == null) goto L6;
            b.h(this.a).W(r2);
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    static {
    }

    public b() {
    }

    static /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.pwf.c h(b r0) {
        return r0.a;
    }

    static /* synthetic */ String i() {
        return c;
    }

    private List<com.yy.hiyo.mixmodule.base.discover.b> j(List<com.yy.appbase.kvo.a> r6) {
        ArrayList r0 = new ArrayList();
        if (r.f(r6) == false) goto L6;
        com.yy.hiyo.mixmodule.base.discover.b r7 = new com.yy.hiyo.mixmodule.base.discover.b();
        r7.c = R.drawable.ico_share_whatsapp;
        r0.add(r7);
        com.yy.hiyo.mixmodule.base.discover.b r8 = new com.yy.hiyo.mixmodule.base.discover.b();
        r8.c = R.drawable.ico_share_facebook;
        r0.add(r8);
        com.yy.hiyo.mixmodule.base.discover.b r9 = new com.yy.hiyo.mixmodule.base.discover.b();
        r9.c = R.drawable.ico_share_line;
        r0.add(r9);
        return r0;
    L6:
        Iterator<com.yy.appbase.kvo.a> r10 = r6.iterator();
    L8:
        if (r10.hasNext() == false) goto L10;
        com.yy.appbase.kvo.a r1 = r10.next();
        com.yy.hiyo.mixmodule.base.discover.b r2 = new com.yy.hiyo.mixmodule.base.discover.b();
        r2.b = r1.b();
        r2.a = r1.i();
        r0.add(r2);
        goto L8
    L10:
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.pwf.a
    public List<com.yy.hiyo.mixmodule.base.discover.b> a() {
        return this.b;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.pwf.a
    public void b() {
        l(true);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(@NonNull ViewGroup r1, int r2) {
        return k(r1, r2);
    }

    public com.yy.hiyo.gamelist.home.adapter.item.pwf.c k(@NonNull ViewGroup r3, int r4) {
        this.a = new com.yy.hiyo.gamelist.home.adapter.item.pwf.c(X2CUtils.inflate(r3.getContext(), R.layout.layout_rotate_view_new, r3, false), this);
        u.X(new a(this), 3000);
        return this.a;
    }

    public void l(boolean r3) {
        NewFriendsData r0 = ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class)).xe();
        if (r3 == false) goto L5;
        com.yy.base.event.kvo.a.a(r0, this, "onNewFriendsUpdate");
    L7:
        if (e.o() == false) goto L9;
        com.yy.base.event.kvo.a.a(e.k(com.yy.appbase.kvomodule.module.b.class), this, "onFriendsUpdate");
        return;
    L9:
        e.a(new C1895b(this));
        return;
    L5:
        com.yy.base.event.kvo.a.h(r0, this, "onNewFriendsUpdate");
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "findFriendList", sourceClass = PlatformPermissionModuleData.class)
    public void onFriendsUpdate(com.yy.base.event.kvo.b r5) {
        List<com.yy.appbase.kvo.a> r6 = (List) r5.n(new ArrayList());
        m.l(c, "onFriendsUpdate datas.size: %s", new Object[]{Integer.valueOf(r.t(r6))});
        this.b = j(r6);
        com.yy.hiyo.gamelist.home.adapter.item.pwf.c r7 = this.a;
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.w() == 0) goto L9;
        ((PwfItemData) this.a.w()).rotateIconInfos = this.b;
        ((PwfItemData) this.a.w()).notifyItemDataChange();
        return;
    }

    @KvoMethodAnnotation(name = "mNewFriendsUids", sourceClass = NewFriendsData.class)
    public void onNewFriendsUpdate(com.yy.base.event.kvo.b r6) {
        List<Long> r7 = (List) r6.o();
        if (r7 != null) goto L5;
    L7:
        com.yy.hiyo.gamelist.home.adapter.item.pwf.c r8 = this.a;
        if (r8 == null) goto L10;
        r8.W(null);
    L10:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("new_friend_num", "0"));
        return;
    L5:
        if (r7.size() <= 0) goto L7;
        m.l(c, "onNewFriendsUpdate : uids = " + r7, new Object[0]);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("new_friend_num", String.valueOf(r7.size())));
        ((com.yy.appbase.kvomodule.module.c) e.i(com.yy.appbase.kvomodule.module.c.class)).z(r7, new c(this));
    }
}
