package com.yy.hiyo.channel.module.mycreated;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.create.ChannelCreatorControllerEnter;
import com.yy.hiyo.channel.base.bean.create.CreatedChannelModuleData;
import com.yy.hiyo.channel.base.service.x;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.module.mycreated.ui.CreatedChannelWindow;
import com.yy.hiyo.proto.GlobalBanInterface;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends k implements d {

    @Nullable
    private CreatedChannelWindow a;

    @NotNull
    private final x b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;
    private boolean d;
    private int f;
    private int g;
    private int h;

    @NotNull
    private String i;

    @NotNull
    private String j;
    private boolean k;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.mycreated.a$a, reason: collision with other inner class name */
    public static final class C1420a implements EnterParam.d {
        final /* synthetic */ a a;

        C1420a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.EnterParam.d
        public void onError(int r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.channel.base.EnterParam.d
        public void onSuccess() {
            a r0 = this.a;
            a.uO(r0, a.tO(r0));
        }
    }

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        com.hgrouter.service.b r3 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r3, "getService(ICreatedChannelService::class.java)");
        this.b = (x) r3;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        this.d = true;
        this.f = 28;
        this.g = 1;
        this.h = com.yy.hiyo.channel.base.bean.create.a.b.y;
        this.i = "";
        this.j = "";
    }

    public static final /* synthetic */ String tO(a r0) {
        return r0.i;
    }

    public static final /* synthetic */ void uO(a r0, String r1) {
        r0.wO(r1);
    }

    private final void vO(int r4, String r5, boolean r6) {
        if (this.i.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        C1420a r1 = new C1420a(this);
    L9:
        com.yy.hiyo.channel.base.bean.create.a r7 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().h(this.h).g("1").l(r6).j(r5).f(this.f).d(r1).c();
        Message r8 = Message.obtain();
        r8.what = com.yy.appbase.a.d.V;
        r8.obj = r7;
        r8.arg1 = r4;
        v.r().v(r8);
        RoomTrack.INSTANCE.enterPartyClick();
        return;
    L8:
        r1 = null;
        goto L9
    L5:
        r0 = false;
        goto L6
    }

    private final void wO(String r5) {
        if (r5 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        v.r().h(com.yy.hiyo.channel.b.f924J, r5, 1000);
        return;
    L4:
        if (r5.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    @Override // com.yy.hiyo.channel.module.mycreated.d
    public void B2(boolean r3) {
        CreatedChannelWindow r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.d == true) goto L9;
        this.d = true;
        this.mWindowMgr.p(r3, r0);
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.channel.module.mycreated.d
    public void J1(@NotNull com.yy.hiyo.channel.module.mycreated.data.a r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        EnterParam r0 = EnterParam.of(r9.a()).Z(69).a0(new EntryInfo(FirstEntType.CREATE_CHANNEL, null, null, 6, null)).o0("pluginType", 1).V();
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        t r2 = (t) r1.U(t.class);
        if (r2 == null) goto L7;
        r2.zd(r0);
    L7:
        RoomTrack.INSTANCE.enterChannelClick(r9.a());
    }

    @Override // com.yy.hiyo.channel.module.mycreated.d
    public void K1(@Nullable com.yy.hiyo.channel.module.mycreated.data.a r4) {
        com.yy.hiyo.channel.base.bean.create.a.C1206a r0 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().h(com.yy.hiyo.channel.base.bean.create.a.b.v);
        if (r4 == null) goto L5;
        String r1 = r4.a();
    L6:
        com.yy.hiyo.channel.base.bean.create.a.C1206a r2 = r0.i(r1);
        boolean r3 = true;
        if (r4 != null) goto L9;
    L11:
        r3 = false;
    L12:
        com.yy.hiyo.channel.base.bean.create.a r5 = r2.k(r3).g("1").c();
        Message r6 = Message.obtain();
        r6.what = com.yy.appbase.a.d.V;
        r6.obj = r5;
        r6.arg1 = 3;
        v.r().v(r6);
        RoomTrack.INSTANCE.enterLiveClick();
        return;
    L9:
        if (r4.b() != true) goto L11;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.mycreated.d
    public void X2(int r4) {
        com.yy.hiyo.channel.base.bean.create.a r5 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().h(com.yy.hiyo.channel.base.bean.create.a.b.y).f(r4).c();
        Intrinsics.checkNotNullExpressionValue(r5, "params");
        ChannelCreatorControllerEnter.e(r5, false, 2, null);
    }

    @KvoMethodAnnotation(name = "kvo_boolean_data_fetched", sourceClass = CreatedChannelModuleData.class)
    public final void dataFetched(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEventIntent");
        if (r3.i() == false) goto L6;
        return;
    L6:
        if (com.yy.appbase.extension.a.a((Boolean) r3.o()) == false) goto L8;
        vO(this.g, this.j, this.k);
    L8:
        this.c.a();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        if (r5.what == com.yy.appbase.a.d.E0) goto L5;
        return;
    L5:
        if (com.yy.hiyo.login.base.utils.a.a(9) == false) goto L7;
        return;
    L7:
        GlobalBanInterface r0 = GlobalBanInterface.f;
        if (r0.l() == false) goto L12;
        r0.o();
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "has baned!!!", new Object[0]);
        return;
    L12:
        if ((r5.getData().get("fromCreate") instanceof Integer) == false) goto L14;
        Object r1 = r5.getData().get("fromCreate");
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Int");
        int r2 = ((Integer) r1).intValue();
    L15:
        this.f = r2;
        if ((r5.getData().get(RemoteMessageConst.FROM) instanceof Integer) == false) goto L18;
        Object r3 = r5.getData().get(RemoteMessageConst.FROM);
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Int");
        int r4 = ((Integer) r3).intValue();
    L19:
        this.h = r4;
        if ((r5.getData().get("roomType") instanceof Integer) == false) goto L22;
        Object r6 = r5.getData().get("roomType");
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Int");
        this.g = ((Integer) r6).intValue();
    L23:
        String r7 = r5.getData().getString("expandParam");
        String r8 = "";
        if (r7 != null) goto L26;
        r7 = "";
    L26:
        this.i = r7;
        String r9 = r5.getData().getString("groupCid");
        if (r9 == null) goto L30;
        r8 = r9;
    L30:
        this.j = r8;
        this.k = r5.getData().getBoolean("isFromGroup");
        com.yy.base.logger.m.l("CreatedChannelService", "count = " + this.b.a().getMyChannelCount(), new Object[0]);
        if (this.b.a().getDataFetched() == true) goto L33;
        this.c.d(this.b.a());
        this.b.Xe(true);
        return;
    L33:
        vO(this.g, this.j, this.k);
        return;
    L22:
        this.g = 0;
        goto L23
    L18:
        r4 = com.yy.hiyo.channel.base.bean.create.a.b.y;
        goto L19
    L14:
        r2 = 28;
        goto L15
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        B2(true);
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }

    @Override // com.yy.hiyo.channel.module.mycreated.d
    public void z5(@Nullable com.yy.hiyo.channel.module.mycreated.data.a r3, int r4, int r5, int r6) {
        com.yy.hiyo.channel.base.bean.create.a.C1206a r7 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().h(r5).g("1");
        if (r3 == null) goto L5;
        String r0 = r3.a();
    L6:
        com.yy.hiyo.channel.base.bean.create.a.C1206a r8 = r7.i(r0);
        boolean r1 = true;
        if (r3 != null) goto L9;
    L11:
        r1 = false;
    L12:
        com.yy.hiyo.channel.base.bean.create.a r9 = r8.k(r1).f(r4).c();
        Message r10 = Message.obtain();
        r10.what = com.yy.appbase.a.d.V;
        r10.obj = r9;
        r10.arg1 = r6;
        v.r().v(r10);
        RoomTrack.INSTANCE.enterPartyClick();
        return;
    L9:
        if (r3.b() != true) goto L11;
    L5:
        r0 = null;
        goto L6
    }
}
