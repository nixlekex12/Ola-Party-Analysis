package com.yy.hiyo.channel.service.rolepermission;

import androidx.annotation.NonNull;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.RoomRolePermissionConfig;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.p;
import com.yy.hiyo.channel.base.rolepermission.RolePermission;
import com.yy.hiyo.channel.base.rolepermission.RoleSession;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.f1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.base.service.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class c extends com.yy.hiyo.channel.service.a implements com.yy.hiyo.channel.base.rolepermission.a {
    private final CopyOnWriteArrayList<com.yy.hiyo.channel.base.rolepermission.a.InterfaceC1212a> d;
    private final j f;
    private final d1.m g;
    private y.b h;
    private long i;

    class a implements d1.m {
        final /* synthetic */ j a;
        final /* synthetic */ c b;

        a(c r1, j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public void onMemberListChanged(String r1, ArrayList<ChannelUser> r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public void onMyRoleChanged(String r4, int r5) {
            c.Wh(this.b, this.a, com.yy.appbase.account.b.n(), r5);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public void onRoleChanged(String r2, long r3, int r5) {
            c.Wh(this.b, this.a, r3, r5);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onSpeakBanned(long r1, boolean r3) {
            f1.d(this, r1, r3);
        }
    }

    class b implements y.b {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void Hc(String r1, long r2) {
            z.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void aa(String r1, String r2) {
            z.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void e4(String r1, List r2) {
            z.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public void g5(String r5, ChannelDetailInfo r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            if (r6.baseInfo.ownerUid == c.Zh(this.a)) goto L8;
            c.bi(this.a, r6.baseInfo.ownerUid);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g9(String r1, p r2, List r3, List r4, ThemeItemBean r5) {
            z.e(this, r1, r2, r3, r4, r5);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.rolepermission.c$c, reason: collision with other inner class name */
    class C1769c implements y.d {
        final /* synthetic */ c a;

        C1769c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void a(String r1, int r2, String r3, Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void b(String r4, ChannelInfo r5) {
            if (r5 == null) goto L7;
            long r6 = r5.ownerUid;
            if (r6 <= 0) goto L8;
            c.bi(this.a, r6);
            return;
        L8:
            return;
        }
    }

    class d implements d1.f {
        final /* synthetic */ long a;
        final /* synthetic */ com.yy.base.callback.a b;
        final /* synthetic */ c c;

        d(c r1, long r2, com.yy.base.callback.a r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(String r1, int r2, String r3, Exception r4) {
            this.b.onResponse(RoleSession.NONE);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(String r3, int r4) {
            RoleSession r5 = RoleSession.getSession(r4, c.ci(this.c, this.a));
            this.b.onResponse(r5);
        }
    }

    public c(j r3) {
        super(r3);
        this.f = r3;
        this.d = new CopyOnWriteArrayList();
        a r0 = new a(this, r3);
        this.g = r0;
        this.h = new b(this);
        r3.t3().Na(r0);
        r3.x().c5(this.h);
        r3.x().qa(new C1769c(this));
    }

    public static /* synthetic */ void Nh(c r0, int r1, long r2) {
        r0.oi(r1, r2);
    }

    public static /* synthetic */ void Th(c r0, com.yy.base.callback.a r1, int r2, long r3) {
        r0.ki(r1, r2, r3);
    }

    static /* synthetic */ void Wh(c r0, j r1, long r2, int r4) {
        r0.si(r1, r2, r4);
    }

    static /* synthetic */ long Zh(c r2) {
        return r2.i;
    }

    static /* synthetic */ long bi(c r0, long r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ boolean ci(c r0, long r1) {
        return r0.ig(r1);
    }

    private RoleSession fi(long r5) {
        if (hi() == false) goto L13;
        m.w("RolePermissionService", "checkRoleSession uid %d, owner %d, 禁用权限", new Object[]{Long.valueOf(r5), Long.valueOf(this.i)});
        long r0 = this.i;
        if (r5 != r0) goto L11;
        if (r0 <= 0) goto L11;
        return RoleSession.OWNER;
    L11:
        return RoleSession.GUEST;
    L13:
        return RoleSession.getSession(gi(r5), ig(r5));
    }

    private int gi(long r6) {
        long r0 = this.i;
        if (r6 == r0) goto L5;
    L8:
        int r7 = ((com.yy.hiyo.channel.service.role.d) this.f.t3()).Ui().q(r6);
        m.l("RolePermissionService", "getPermission cache %d", new Object[]{Integer.valueOf(r7)});
        return r7;
    L5:
        if (r0 <= 0) goto L8;
        return 15;
    }

    private boolean hi() {
        RoomRolePermissionConfig r0 = (RoomRolePermissionConfig) UnifyConfig.INSTANCE.getConfigData(BssCode.ROOM_ROLE_PERMISSION);
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.a().isDisablePermission == false) goto L7;
        return true;
    }

    private boolean ig(long r2) {
        j r0 = this.f;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.t3() != null) goto L7;
        return false;
    L7:
        return this.f.t3().ig(r2);
    }

    private /* synthetic */ void ki(com.yy.base.callback.a r1, int r2, long r3) {
        r1.onResponse(RoleSession.getSession(r2, ig(r3)));
    }

    private /* synthetic */ void oi(int r3, long r4) {
        RoleSession r5 = RoleSession.getSession(r3, ig(r4));
        Iterator<com.yy.hiyo.channel.base.rolepermission.a.InterfaceC1212a> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().Q1(r4, r5);
        goto L4
    }

    private void si(j r1, final long r2, final int r4) {
        u.W(new com.yy.hiyo.channel.service.rolepermission.a(this, r4, r2));
    }

    @Override // com.yy.hiyo.channel.base.rolepermission.a
    public boolean J2(long r2, RolePermission... r4) {
        if (r.j(r4) == false) goto L7;
        return false;
    L7:
        return fi(r2).getPermissions().containsAll(Arrays.asList(r4));
    }

    @Override // com.yy.hiyo.channel.base.rolepermission.a
    public void be(com.yy.hiyo.channel.base.rolepermission.a.InterfaceC1212a r2) {
        this.d.remove(r2);
    }

    @Override // com.yy.hiyo.channel.base.rolepermission.a
    public void h0(final long r8, @NonNull final com.yy.base.callback.a<RoleSession> r10) {
        final int r3 = gi(r8);
        if (r3 == (-1)) goto L5;
        u.W(new com.yy.hiyo.channel.service.rolepermission.b(this, r10, r3, r8));
        return;
    L5:
        this.f.t3().pa(r8, new d(this, r8, r10));
    }

    @Override // com.yy.hiyo.channel.base.rolepermission.a
    public void t0(com.yy.hiyo.channel.base.rolepermission.a.InterfaceC1212a r2) {
        this.d.add(r2);
    }

    @Override // com.yy.hiyo.channel.base.rolepermission.a
    public RoleSession y8(long r1) {
        return fi(r1);
    }
}
