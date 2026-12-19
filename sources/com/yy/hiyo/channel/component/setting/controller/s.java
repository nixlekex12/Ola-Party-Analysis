package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Message;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.ChannelPermissionWindow;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends com.yy.hiyo.mvp.base.r implements com.yy.hiyo.channel.component.setting.callback.h {

    @NotNull
    public static final a g = null;

    @Nullable
    private ChannelPermissionWindow b;

    @NotNull
    private String c;

    @Nullable
    private GroupSettingViewModel d;

    @Nullable
    private com.yy.hiyo.channel.base.service.y.b f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.y.b {
        final /* synthetic */ s a;

        b(s r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void Hc(String r1, long r2) {
            com.yy.hiyo.channel.base.service.z.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void aa(String r1, String r2) {
            com.yy.hiyo.channel.base.service.z.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void e4(String r1, List r2) {
            com.yy.hiyo.channel.base.service.z.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public void g5(@Nullable String r4, @Nullable ChannelDetailInfo r5) {
            if (Intrinsics.c(r4, s.xO(this.a)) == false) goto L14;
            if (r5 == null) goto L6;
            ChannelInfo r0 = r5.baseInfo;
        L7:
            if (r0 != null) goto L9;
            return;
        L9:
            if (r5.baseInfo == null) goto L16;
            s r1 = this.a;
            com.yy.base.logger.m.l("ChannelPermissionController", "get groupInfo success, channelId: " + r4 + ", info:" + r5, new Object[0]);
            ChannelPermissionWindow r6 = s.zO(r1);
            if (r6 == null) goto L17;
            r6.Jc(r5);
            return;
        L17:
            return;
        L16:
            return;
        L6:
            r0 = null;
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g9(String r1, com.yy.hiyo.channel.base.bean.p r2, List r3, List r4, ThemeItemBean r5) {
            com.yy.hiyo.channel.base.service.z.e(this, r1, r2, r3, r4, r5);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ s a;

        c(s r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l("ChannelPermissionController", "get groupInfo failed, channelId: " + r1 + " errorCode: " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r4, @Nullable ChannelDetailInfo r5) {
            if (r5 == null) goto L7;
            s r0 = this.a;
            com.yy.base.logger.m.l("ChannelPermissionController", "get groupInfo success, channelId: " + r4 + ", info:" + r5, new Object[0]);
            ChannelPermissionWindow r6 = s.zO(r0);
            if (r6 == null) goto L8;
            r6.Jc(r5);
            return;
        L8:
            return;
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.service.y.l {
        final /* synthetic */ s a;

        d(s r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("ChannelPermissionController", "onOpenPartySettingSwitch, channelId: " + r2 + " errorCode: " + r3 + ", tips: " + r4, new Object[0]);
            ToastUtils.l(s.yO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.service.b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.service.b0.b(this, r1);
        }
    }

    static {
        g = new a(null);
    }

    public s(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.c = "";
    }

    private final com.yy.hiyo.channel.base.service.y.b AO() {
        com.yy.hiyo.channel.base.service.y.b r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        b r1 = new b(this);
        this.f = r1;
        Intrinsics.e(r1);
        return r1;
    }

    public static final /* synthetic */ String xO(s r0) {
        return r0.c;
    }

    public static final /* synthetic */ Context yO(s r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ ChannelPermissionWindow zO(s r0) {
        return r0.b;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.h
    public void G1() {
        int r0 = RoomTrack.INSTANCE.getUserRole(this.c);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("30011901").p("function_id", "black_list_enter_click").p("room_id", this.c).p("user_role", String.valueOf(r0)));
        com.yy.framework.core.v.r().e(com.yy.hiyo.channel.b.m, this.c);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L21;
        com.yy.hiyo.mvp.base.h r3 = vO();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext");
        ChannelPermissionWindow r4 = new ChannelPermissionWindow(r3, this, this);
        this.b = r4;
        this.mWindowMgr.r(r4, true);
        Object r0 = null;
        if (r6 == null) goto L12;
        Object r5 = r6.obj;
    L14:
        if ((r5 instanceof String) == false) goto L22;
        if (r6 == null) goto L17;
        r0 = r6.obj;
    L17:
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.String");
        this.c = (String) r0;
        GroupSettingViewModel r7 = new GroupSettingViewModel(this.c);
        this.d = r7;
        r7.b(AO());
        GroupSettingViewModel r8 = this.d;
        if (r8 == null) goto L23;
        r8.l(new c(this), false);
        return;
    L23:
        return;
    L22:
        return;
    L12:
        r5 = null;
        goto L14
    L21:
        return;
    L5:
        if (r6.what != com.yy.hiyo.channel.b.j) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
        this.f = null;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.h
    public void rz(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "group_ban_creat_voice");
        if (r4 == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("create_goup_voice_switch", r1).p("room_id", this.c));
        GroupSettingViewModel r2 = this.d;
        if (r2 == null) goto L10;
        r2.S(r4, new d(this));
        return;
    L10:
        return;
    L5:
        r1 = "2";
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.h
    public void sB() {
        com.yy.framework.core.v.r().e(com.yy.hiyo.channel.b.n, this.c);
    }
}
