package com.yy.hiyo.channel.module.mycreated;

import androidx.annotation.MainThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.y0;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.create.CreatedChannelModuleData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CreatedChannelService implements x, l.c, t {

    @NotNull
    public static final a c = null;

    @NotNull
    private final l a;

    @NotNull
    private final j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements l.f {
        final /* synthetic */ CreatedChannelService a;

        b(CreatedChannelService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r1, @Nullable Exception r2) {
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@NotNull ArrayList<MyJoinChannelItem> r2) {
            Intrinsics.checkNotNullParameter(r2, "groupSummays");
            CreatedChannelService.e(this.a, r2);
        }
    }

    public static final class c implements u<y0<ChannelPermissionData>> {
        final /* synthetic */ LiveData<y0<ChannelPermissionData>> a;
        final /* synthetic */ CreatedChannelService b;

        c(LiveData<y0<ChannelPermissionData>> r1, CreatedChannelService r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(CreatedChannelService r0, ChannelPermissionData r1) {
            c(r0, r1);
        }

        private static final void c(CreatedChannelService r1, ChannelPermissionData r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            CreatedChannelService.d(r1).setPermissionData(r2);
            if (CreatedChannelService.d(r1).getDataFetched() == false) goto L5;
            return;
        L5:
            if (CreatedChannelService.d(r1).getMyChannelCount() == (-1)) goto L9;
            CreatedChannelService.f(r1);
            CreatedChannelService.d(r1).setDataFetched(true);
            return;
        }

        public void b(@Nullable y0<ChannelPermissionData> r3) {
            this.a.o(this);
            if (r3 == null) goto L6;
            final CreatedChannelService r0 = this.b;
            r3.d(new com.yy.hiyo.channel.module.mycreated.c(r0));
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(y0<ChannelPermissionData> r1) {
            b(r1);
        }
    }

    static {
        c = new a(null);
    }

    public CreatedChannelService() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(l.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IChannelCenterService::class.java)");
        l r1 = (l) r0;
        this.a = r1;
        this.b = k.b(CreatedChannelService$data$2.INSTANCE);
        r1.dH(this);
        i();
        if (com.yy.base.taskexecutor.u.O() == true) goto L5;
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.module.mycreated.b(this));
        return;
    L5:
        Xe(true);
    }

    public static /* synthetic */ void b(CreatedChannelService r0) {
        c(r0);
    }

    private static final void c(CreatedChannelService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Xe(true);
    }

    public static final /* synthetic */ CreatedChannelModuleData d(CreatedChannelService r0) {
        return r0.h();
    }

    public static final /* synthetic */ void e(CreatedChannelService r0, List r1) {
        r0.l(r1);
    }

    public static final /* synthetic */ void f(CreatedChannelService r0) {
        r0.n();
    }

    private final CreatedChannelModuleData h() {
        return (CreatedChannelModuleData) this.b.getValue();
    }

    private final void i() {
        z.i().p(e.q, this);
        z.i().p(e.r, this);
        z.i().p(e.s, this);
    }

    private final void l(List<? extends MyJoinChannelItem> r10) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r11 = r10.iterator();
    L3:
        boolean r2 = false;
        if (r11.hasNext() == false) goto L17;
        Object r1 = r11.next();
        MyJoinChannelItem r4 = (MyJoinChannelItem) r1;
        ChannelPluginData r5 = r4.mPluginData;
        if (r5 != null) goto L8;
    L10:
        boolean r6 = false;
    L11:
        if (r6 == true) goto L13;
    L15:
        if (r2 == false) goto L3;
        r0.add(r1);
        goto L3
    L13:
        if (r4.ownerUid != com.yy.appbase.account.b.n()) goto L15;
        r2 = true;
        goto L15
    L8:
        if (r5.mode != 1) goto L10;
        r6 = true;
        goto L11
    L17:
        m.l("CreatedChannelService", "updateChannels size=" + r0.size(), new Object[0]);
        CreatedChannelModuleData r12 = h();
        r12.getCreatedChannels().d(r0);
        r12.setMyChannelCount(r0.size());
        if (r12.getMyChannelCount() <= 0) goto L20;
        d1.u("key_boolean_has_created_channel", true);
    L20:
        ChannelPermissionData r3 = r12.getPermissionData();
        if (r3 == null) goto L27;
        if (r12.getMyChannelCount() >= r3.getGroupChatMaxCount()) goto L25;
        r2 = true;
    L25:
        r12.setCanCreateChannel(r2);
    L27:
        if (h().getDataFetched() == false) goto L29;
        return;
    L29:
        if (r12.getPermissionData() == null) goto L38;
        n();
        h().setDataFetched(true);
        return;
    }

    private final void n() {
        if (d1.g("key_boolean_has_created_channel", false) == false) goto L5;
        return;
    L5:
        if (d1.g("key_boolean_has_showed_party_guide", false) == true) goto L9;
        d1.u("key_boolean_need_show_party_guide", true);
        return;
    }

    @MainThread
    private final void p(boolean r4) {
        LiveData<y0<ChannelPermissionData>> r5 = this.a.HI(false, r4, false, "");
        r5.k(new c(r5, this));
    }

    @Override // com.yy.hiyo.channel.base.service.x
    public void Au(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        h().setSelectChannel(r2);
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void Ej() {
        com.yy.hiyo.channel.base.m.b(this);
    }

    @Override // com.yy.hiyo.channel.base.service.x
    @NotNull
    public String Qh() {
        return h().getSelectChannel();
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void WH(String r1, s0 r2) {
        com.yy.hiyo.channel.base.m.d(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.x
    public void Xe(boolean r3) {
        p(r3);
        this.a.s7(new b(this), r3);
    }

    @Override // com.yy.hiyo.channel.base.service.x
    @NotNull
    public CreatedChannelModuleData a() {
        return h();
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void j8(String r1, int r2) {
        com.yy.hiyo.channel.base.m.a(this, r1, r2);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.NOTIFICATION);
        int r0 = r5.a;
        boolean r2 = true;
        if (r0 != e.q) goto L10;
        Object r6 = r5.b;
        if ((r6 instanceof Boolean) == true) goto L7;
        return;
    L7:
        if (Intrinsics.c(r6, Boolean.TRUE) == false) goto L20;
        m.l("CreatedChannelService", "login before is guest", new Object[0]);
        Xe(true);
        return;
    L20:
        return;
    L10:
        if (r0 != e.r) goto L13;
    L16:
        if (r2 == false) goto L22;
        h().setSelectChannel("");
        h().setMyChannelCount(-1);
        h().getCreatedChannels().clear();
        h().setCanCreateChannel(false);
        h().setPermissionData(null);
        h().setDataFetched(false);
        return;
    L22:
        return;
    L13:
        if (r0 == e.s) goto L16;
        r2 = false;
        goto L16
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public void x6() {
        ArrayList<MyJoinChannelItem> r0 = this.a.s7(null, false);
        Intrinsics.checkNotNullExpressionValue(r0, "myJoinedChannels");
        l(r0);
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void zC(HashMap r1) {
        com.yy.hiyo.channel.base.m.e(this, r1);
    }
}
