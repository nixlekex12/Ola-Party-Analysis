package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.VoiceRoomTagConfigData;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.setting.page.q1;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.ChannelSelectorWindow;
import com.yy.hiyo.channel.creator.lock.LockPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelSelectorController extends com.yy.framework.core.k {

    @NotNull
    public static final a p = null;

    @Nullable
    private ChannelSelectorWindow a;

    @NotNull
    private final com.yy.hiyo.channel.module.main.tag.b b;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.l> c;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.l> d;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.l> f;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.l> g;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.l> h;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.l> i;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.l> j;

    @NotNull
    private final int[] k;

    @Nullable
    private com.yy.hiyo.channel.creator.lock.c l;

    @Nullable
    private GroupSettingViewModel m;

    @Nullable
    private com.yy.appbase.callback.b<String> n;

    @NotNull
    private String o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements d1.b {
        final /* synthetic */ ChannelSelectorController a;
        final /* synthetic */ Message b;
        final /* synthetic */ long c;

        b(ChannelSelectorController r1, Message r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.b
        public void a(@Nullable com.yy.hiyo.channel.base.service.j r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            com.yy.base.logger.m.l("ChannelSelectorController", "banUserSpeakItemClick banUserId: " + this.c + " code: " + r4 + " tips: " + r5, new Object[0]);
            ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.b
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r4, long r5, long r7) {
            boolean r0 = false;
            ToastUtils.q(ChannelSelectorController.wO(this.a), x0.k(R.string.tips_modify_success), 0);
            ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
            if (r4 == null) goto L11;
            com.yy.hiyo.channel.base.service.plugin.a r6 = r4.R2();
            if (r6 == null) goto L11;
            ChannelPluginData r8 = r6.yf();
            if (r8 == null) goto L11;
            if (r8.isParty3D() != true) goto L11;
            r0 = true;
        L11:
            if (r0 == false) goto L27;
            com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mute_click").p("room_id", r4.e()).p("source", this.b.getData().getString("ban_source", ""));
            d1 r10 = r4.t3();
            String r1 = null;
            if (r10 == null) goto L15;
            Integer r11 = Integer.valueOf(r10.d4());
        L16:
            com.yy.yylite.commonbase.hiido.a r12 = r9.p("user_role", String.valueOf(r11));
            if (r7 <= 0) goto L19;
            String r13 = "0";
        L20:
            com.yy.yylite.commonbase.hiido.a r14 = r12.p("mute_state", r13);
            com.yy.hiyo.channel.base.service.plugin.a r15 = r4.R2();
            if (r15 == null) goto L25;
            ChannelPluginData r16 = r15.yf();
            if (r16 == null) goto L25;
            r1 = r16.getPluginId();
        L25:
            com.yy.yylite.commonbase.hiido.i.O(r14.p("gid", r1));
            return;
        L19:
            r13 = "1";
            goto L20
        L15:
            r11 = null;
            goto L16
        }

        @Override // com.yy.hiyo.channel.base.service.d1.b
        public void c() {
            ToastUtils.q(ChannelSelectorController.wO(this.a), x0.k(R.string.tips_channel_no_permission), 0);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.y.l {
        final /* synthetic */ ChannelSelectorController a;

        c(ChannelSelectorController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("ChannelSelectorController", "guestSpeakLimitClick channelId: " + r2 + " code: " + r3 + " tips: " + r4, new Object[0]);
            ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
            ToastUtils.q(ChannelSelectorController.wO(this.a), x0.k(R.string.tips_modify_success), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
            ToastUtils.q(ChannelSelectorController.wO(this.a), x0.k(R.string.tips_channel_no_permission), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.service.b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
            ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.service.b0.b(this, r1);
        }
    }

    public static final class d implements com.yy.hiyo.channel.component.setting.callback.v {
        final /* synthetic */ ChannelSelectorController a;

        d(ChannelSelectorController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void a(@NotNull Object r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
            if ((r5 instanceof Integer) == false) goto L44;
            ChannelSelectorWindow r0 = ChannelSelectorController.yO(this.a);
            String r1 = null;
            if (r0 == null) goto L9;
            q1 r2 = r0.getPage();
            if (r2 == null) goto L9;
            Object r3 = r2.getCurSelectedTag();
        L11:
            if (Intrinsics.c(r3, r5) == false) goto L13;
            return;
        L13:
            ChannelSelectorWindow r4 = ChannelSelectorController.yO(this.a);
            if (r4 == null) goto L18;
            q1 r7 = r4.getPage();
            if (r7 == null) goto L18;
            r7.setItemSelected(r6);
        L18:
            ChannelSelectorController.FO(this.a, ((Number) r5).intValue());
            com.yy.hiyo.channel.cbase.channelhiido.a.a.v2(String.valueOf(r5));
            com.yy.hiyo.channel.base.service.j r8 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(ChannelSelectorController.vO(this.a));
            boolean r9 = true;
            if (r8 == null) goto L27;
            com.yy.hiyo.channel.base.service.plugin.a r10 = r8.R2();
            if (r10 == null) goto L27;
            ChannelPluginData r11 = r10.yf();
            if (r11 == null) goto L27;
            if (r11.isParty3D() != true) goto L27;
        L28:
            if (r9 == false) goto L45;
            com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "set_speaking_permission").p("room_id", ChannelSelectorController.vO(this.a));
            if (Intrinsics.c(r5, 3) == false) goto L32;
            String r13 = "0";
        L33:
            com.yy.yylite.commonbase.hiido.a r14 = r12.p("speak_permission", r13);
            d1 r15 = r8.t3();
            if (r15 == null) goto L36;
            String r16 = Integer.valueOf(r15.d4()).toString();
        L37:
            com.yy.yylite.commonbase.hiido.a r17 = r14.p("user_role", r16);
            com.yy.hiyo.channel.base.service.plugin.a r18 = r8.R2();
            if (r18 == null) goto L42;
            ChannelPluginData r19 = r18.yf();
            if (r19 == null) goto L42;
            r1 = r19.getPluginId();
        L42:
            com.yy.yylite.commonbase.hiido.i.O(r17.p("gid", r1));
            return;
        L36:
            r16 = null;
            goto L37
        L32:
            r13 = "1";
            goto L33
        L45:
            return;
        L27:
            r9 = false;
        L9:
            r3 = null;
            goto L11
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void onBack() {
            ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
            ChannelSelectorController.EO(this.a, null);
        }
    }

    public static final class e implements com.yy.hiyo.channel.component.setting.callback.v {
        final /* synthetic */ ChannelSelectorController a;

        e(ChannelSelectorController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void a(@NotNull Object r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
            if ((r3 instanceof Integer) == false) goto L19;
            ChannelSelectorWindow r0 = ChannelSelectorController.yO(this.a);
            if (r0 == null) goto L9;
            q1 r1 = r0.getPage();
            if (r1 == null) goto L9;
            Object r2 = r1.getCurSelectedTag();
        L11:
            if (Intrinsics.c(r2, r3) == false) goto L13;
            return;
        L13:
            ChannelSelectorController.DO(this.a, ((Number) r3).intValue(), r4);
            com.yy.hiyo.channel.cbase.channelhiido.a r5 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            if (Intrinsics.c(r3, 2) == false) goto L16;
            String r6 = "1";
        L17:
            r5.t2(r6);
            return;
        L16:
            r6 = "2";
        L9:
            r2 = null;
            goto L11
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void onBack() {
            ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
            ChannelSelectorController.EO(this.a, null);
        }
    }

    public static final class f implements com.yy.hiyo.channel.component.setting.callback.v {
        final /* synthetic */ ChannelSelectorController a;

        public static final class a implements com.yy.appbase.callback.b<Boolean> {
            final /* synthetic */ ChannelSelectorController a;
            final /* synthetic */ Object b;

            a(ChannelSelectorController r1, Object r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
            }

            public void a(@Nullable Boolean r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r4, "ext");
                if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L9;
                com.yy.appbase.callback.b r5 = ChannelSelectorController.AO(this.a);
                if (r5 == null) goto L7;
                r5.O1(this.b, new Object[0]);
            L7:
                ToastUtils.q(ChannelSelectorController.wO(this.a), x0.k(R.string.tips_modify_success), 0);
                ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
                return;
            }
        }

        f(ChannelSelectorController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void a(@NotNull Object r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
            GroupSettingViewModel r0 = ChannelSelectorController.BO(this.a);
            if (r0 != null) goto L5;
        L7:
            boolean r1 = false;
        L8:
            Object r2 = null;
            if (r1 == true) goto L16;
            ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_no_permission);
            StringBuilder r7 = new StringBuilder();
            r7.append("my cache role: ");
            GroupSettingViewModel r8 = ChannelSelectorController.BO(this.a);
            if (r8 == null) goto L13;
            r2 = Integer.valueOf(r8.B());
        L13:
            r7.append(r2);
            com.yy.base.logger.m.l("ChannelSelectorController", r7.toString(), new Object[0]);
            return;
        L16:
            if ((r5 instanceof String) == false) goto L35;
            ChannelSelectorWindow r3 = ChannelSelectorController.yO(this.a);
            if (r3 == null) goto L23;
            q1 r4 = r3.getPage();
            if (r4 == null) goto L23;
            r2 = r4.getCurSelectedTag();
        L23:
            if (Intrinsics.c(r2, r5) == false) goto L25;
            return;
        L25:
            ChannelSelectorWindow r9 = ChannelSelectorController.yO(this.a);
            if (r9 == null) goto L30;
            q1 r10 = r9.getPage();
            if (r10 == null) goto L30;
            r10.setItemSelected(r6);
        L30:
            GroupSettingViewModel r11 = ChannelSelectorController.BO(this.a);
            if (r11 == null) goto L33;
            Context r12 = ChannelSelectorController.wO(this.a);
            Intrinsics.checkNotNullExpressionValue(r12, "mContext");
            r11.q0(r12, (String) r5, new a(this.a, r5));
        L33:
            RoomTrack.INSTANCE.onVoiceRoomCreateLabelClick("2", ChannelSelectorController.vO(this.a), (String) r5);
            return;
        L35:
            return;
        L5:
            if (r0.B() != 15) goto L7;
            r1 = true;
            goto L8
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void onBack() {
            ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
            ChannelSelectorController.EO(this.a, null);
        }
    }

    public static final class g implements com.yy.hiyo.channel.module.main.tag.b.a {
        final /* synthetic */ ChannelSelectorController a;
        final /* synthetic */ String b;

        g(ChannelSelectorController r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.module.main.tag.b.a
        public void a(@Nullable LinkedHashMap<String, VoiceRoomTagConfigData> r8) {
            if (r8 == null) goto L14;
            ChannelSelectorController r0 = this.a;
            String r1 = this.b;
            ArrayList r2 = new ArrayList();
            Iterator<Map.Entry<String, VoiceRoomTagConfigData>> r9 = r8.entrySet().iterator();
        L5:
            if (r9.hasNext() == false) goto L7;
            Map.Entry<String, VoiceRoomTagConfigData> r3 = r9.next();
            String r5 = r3.getValue().getTagId();
            Intrinsics.checkNotNullExpressionValue(r5, "item.value.tagId");
            String r4 = r3.getValue().getTagname();
            Intrinsics.checkNotNullExpressionValue(r4, "item.value.tagname");
            r2.add(new com.yy.hiyo.channel.component.setting.data.l(r5, r4));
            goto L5
        L7:
            ChannelSelectorWindow r10 = ChannelSelectorController.yO(r0);
            if (r10 == null) goto L15;
            q1 r11 = r10.getPage();
            if (r11 == null) goto L16;
            String r6 = x0.k(R.string.title_channel_theme);
            Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.title_channel_theme)");
            r11.setTitle(r6);
            r11.lc(r2, r1);
            return;
        L16:
            return;
        L15:
            return;
        }
    }

    public static final class h implements com.yy.hiyo.channel.component.setting.callback.v {
        final /* synthetic */ ChannelSelectorController a;

        public static final class a implements com.yy.hiyo.channel.base.service.y.l {
            final /* synthetic */ ChannelSelectorController a;
            final /* synthetic */ Ref$BooleanRef b;

            a(ChannelSelectorController r1, Ref$BooleanRef r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.y.l
            public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
                ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_join_net_error);
            }

            @Override // com.yy.hiyo.channel.base.service.y.l
            public void b(@Nullable com.yy.hiyo.channel.base.service.j r4) {
                if (r4 == null) goto L4;
                String r5 = r4.e();
            L6:
                if (this.b.element == false) goto L8;
                int r0 = 2;
            L9:
                com.yy.base.env.l.Z(r5, r0);
                ToastUtils.q(ChannelSelectorController.wO(this.a), x0.k(R.string.tips_modify_success), 0);
                ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
                return;
            L8:
                r0 = 1;
                goto L9
            L4:
                r5 = null;
                goto L6
            }

            @Override // com.yy.hiyo.channel.base.service.y.l
            public void c() {
                ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_no_permission);
            }

            @Override // com.yy.hiyo.channel.base.service.y.l
            public /* synthetic */ void d() {
                com.yy.hiyo.channel.base.service.b0.a(this);
            }

            @Override // com.yy.hiyo.channel.base.service.y.l
            public void e() {
                ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_contain_sensitive_word);
            }

            @Override // com.yy.hiyo.channel.base.service.y.l
            public /* synthetic */ void f(String r1) {
                com.yy.hiyo.channel.base.service.b0.b(this, r1);
            }
        }

        h(ChannelSelectorController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void a(@NotNull Object r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
            GroupSettingViewModel r0 = ChannelSelectorController.BO(this.a);
            if (r0 != null) goto L5;
        L7:
            boolean r1 = false;
        L8:
            Object r3 = null;
            if (r1 == true) goto L16;
            ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_no_permission);
            StringBuilder r7 = new StringBuilder();
            r7.append("my cache role: ");
            GroupSettingViewModel r8 = ChannelSelectorController.BO(this.a);
            if (r8 == null) goto L13;
            r3 = Integer.valueOf(r8.B());
        L13:
            r7.append(r3);
            com.yy.base.logger.m.l("ChannelSelectorController", r7.toString(), new Object[0]);
            return;
        L16:
            if ((r5 instanceof Integer) == false) goto L41;
            ChannelSelectorWindow r2 = ChannelSelectorController.yO(this.a);
            if (r2 == null) goto L23;
            q1 r4 = r2.getPage();
            if (r4 == null) goto L23;
            r3 = r4.getCurSelectedTag();
        L23:
            if (Intrinsics.c(r3, r5) == false) goto L25;
            return;
        L25:
            ChannelSelectorWindow r9 = ChannelSelectorController.yO(this.a);
            if (r9 == null) goto L30;
            q1 r10 = r9.getPage();
            if (r10 == null) goto L30;
            r10.setItemSelected(r6);
        L30:
            Ref$BooleanRef r11 = new Ref$BooleanRef();
            if (Intrinsics.c(r5, 2) == false) goto L34;
            r11.element = true;
        L34:
            if (r11.element == false) goto L36;
            String r12 = "1";
        L37:
            com.yy.hiyo.channel.cbase.channelhiido.a.a.m1("2", r12);
            GroupSettingViewModel r13 = ChannelSelectorController.BO(this.a);
            if (r13 == null) goto L42;
            r13.l0(r11.element, new a(this.a, r11));
            return;
        L42:
            return;
        L36:
            r12 = "2";
            goto L37
        L41:
            return;
        L5:
            if (r0.B() != 15) goto L7;
            r1 = true;
            goto L8
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void onBack() {
            ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
            ChannelSelectorController.EO(this.a, null);
        }
    }

    public static final class i implements LockPresenter.d {
        final /* synthetic */ ChannelSelectorController a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        i(ChannelSelectorController r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.creator.lock.LockPresenter.d
        public /* synthetic */ void a(String r1) {
            com.yy.hiyo.channel.creator.lock.d.a(this, r1);
        }

        @Override // com.yy.hiyo.channel.creator.lock.LockPresenter.d
        public void b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "str");
        }

        @Override // com.yy.hiyo.channel.creator.lock.LockPresenter.d
        public void c(@NotNull com.yy.hiyo.channel.cbase.model.bean.a r3) {
            Intrinsics.checkNotNullParameter(r3, "lockInfo");
            com.yy.hiyo.channel.service.f0.b(ChannelSelectorController.vO(this.a), this.b);
            ChannelSelectorWindow r4 = ChannelSelectorController.yO(this.a);
            if (r4 == null) goto L7;
            q1 r5 = r4.getPage();
            if (r5 == null) goto L7;
            r5.setItemSelected(this.c);
        L7:
            ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "lockroom_change").p("room_id", ChannelSelectorController.vO(this.a)).p("password_type", "1"));
        }

        @Override // com.yy.hiyo.channel.creator.lock.LockPresenter.d
        public void onCancel() {
        }
    }

    public static final class j implements com.yy.hiyo.channel.base.service.y.d {
        final /* synthetic */ ChannelSelectorController a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        j(ChannelSelectorController r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("ChannelSelectorController", "getBaseInfoFromServer channelId: " + r2 + " errorCode: " + r3 + " tips: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void b(@Nullable String r3, @Nullable ChannelInfo r4) {
            if (r4 == null) goto L7;
            String r5 = r4.password;
            if (r5 == null) goto L8;
            ChannelSelectorController.GO(this.a, r5, this.b, this.c);
            return;
        L8:
            return;
        }
    }

    public static final class k implements com.yy.hiyo.channel.component.setting.callback.v {
        final /* synthetic */ ChannelSelectorController a;
        final /* synthetic */ long b;
        final /* synthetic */ Message c;

        k(ChannelSelectorController r1, long r2, Message r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void a(@NotNull Object r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
            if ((r5 instanceof Integer) == false) goto L20;
            ChannelSelectorWindow r0 = ChannelSelectorController.yO(this.a);
            if (r0 == null) goto L9;
            q1 r1 = r0.getPage();
            if (r1 == null) goto L9;
            Object r2 = r1.getCurSelectedTag();
        L11:
            if (Intrinsics.c(r2, r5) == false) goto L13;
            return;
        L13:
            ChannelSelectorWindow r3 = ChannelSelectorController.yO(this.a);
            if (r3 == null) goto L18;
            q1 r4 = r3.getPage();
            if (r4 == null) goto L18;
            r4.setItemSelected(r6);
        L18:
            ChannelSelectorController.uO(this.a, ((Number) r5).intValue(), this.b, this.c);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.r2(String.valueOf(r5));
            return;
        L9:
            r2 = null;
            goto L11
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void onBack() {
            ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
            ChannelSelectorController.EO(this.a, null);
        }
    }

    public static final class l implements com.yy.hiyo.channel.component.setting.callback.v {
        final /* synthetic */ ChannelSelectorController a;
        final /* synthetic */ Ref$IntRef b;

        l(ChannelSelectorController r1, Ref$IntRef r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void a(@NotNull Object r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            if ((r2 instanceof Integer) == false) goto L21;
            ChannelSelectorWindow r0 = ChannelSelectorController.yO(this.a);
            if (r0 == null) goto L9;
            q1 r1 = r0.getPage();
            if (r1 == null) goto L9;
            r1.setMultiItemSelected(r3);
        L9:
            Ref$IntRef r4 = this.b;
            ChannelSelectorWindow r5 = ChannelSelectorController.yO(this.a);
            if (r5 == null) goto L14;
            q1 r6 = r5.getPage();
            if (r6 == null) goto L14;
            Object r7 = r6.getCurSelectedTag();
        L16:
            if (Intrinsics.c(r7, r2) == false) goto L18;
            int r8 = this.b.element;
            int r9 = (~((Number) r2).intValue()) & r8;
        L19:
            r4.element = r9;
            ChannelSelectorController.CO(this.a, this.b.element);
            return;
        L18:
            int r10 = this.b.element;
            r9 = ((Number) r2).intValue() ^ r10;
        L14:
            r7 = null;
            goto L16
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void onBack() {
            ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
            ChannelSelectorController.EO(this.a, null);
        }
    }

    public static final class m implements com.yy.hiyo.channel.component.setting.callback.v {
        final /* synthetic */ ChannelSelectorController a;

        m(ChannelSelectorController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void a(@NotNull Object r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            if ((r2 instanceof Integer) == false) goto L20;
            ChannelSelectorWindow r0 = ChannelSelectorController.yO(this.a);
            if (r0 == null) goto L9;
            q1 r1 = r0.getPage();
            if (r1 == null) goto L9;
            Object r4 = r1.getCurSelectedTag();
        L11:
            if (Intrinsics.c(r4, r2) == false) goto L13;
            return;
        L13:
            ChannelSelectorWindow r5 = ChannelSelectorController.yO(this.a);
            if (r5 == null) goto L18;
            q1 r6 = r5.getPage();
            if (r6 == null) goto L18;
            r6.setItemSelected(r3);
        L18:
            ChannelSelectorController.IO(this.a, ((Number) r2).intValue());
            com.yy.hiyo.channel.cbase.channelhiido.a.a.x2(String.valueOf(r2));
            return;
        L9:
            r4 = null;
            goto L11
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.v
        public void onBack() {
            ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
            ChannelSelectorController.EO(this.a, null);
        }
    }

    public static final class n implements com.yy.hiyo.channel.base.service.y.l {
        final /* synthetic */ ChannelSelectorController a;

        n(ChannelSelectorController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("ChannelSelectorController", "speakModeItemClick channelId: " + r2 + " code: " + r3 + " tips: " + r4, new Object[0]);
            ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
            ToastUtils.q(ChannelSelectorController.wO(this.a), x0.k(R.string.tips_modify_success), 0);
            ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
            ToastUtils.q(ChannelSelectorController.wO(this.a), x0.k(R.string.tips_channel_no_permission), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.service.b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
            ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.service.b0.b(this, r1);
        }
    }

    public static final class o implements LockPresenter.d {
        final /* synthetic */ String a;
        final /* synthetic */ ChannelSelectorController b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        o(String r1, ChannelSelectorController r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.channel.creator.lock.LockPresenter.d
        public void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "pwd");
            if (Intrinsics.c(r4, this.a) == true) goto L5;
            ChannelSelectorController.GO(this.b, this.a, this.c, this.d);
            return;
        L5:
            ChannelSelectorController.HO(this.b, "", this.c, this.d);
        }

        @Override // com.yy.hiyo.channel.creator.lock.LockPresenter.d
        public void b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "str");
        }

        @Override // com.yy.hiyo.channel.creator.lock.LockPresenter.d
        public void c(@NotNull com.yy.hiyo.channel.cbase.model.bean.a r2) {
            Intrinsics.checkNotNullParameter(r2, "lockInfo");
        }

        @Override // com.yy.hiyo.channel.creator.lock.LockPresenter.d
        public void onCancel() {
        }
    }

    public static final class p implements com.yy.hiyo.channel.base.service.y.l {
        final /* synthetic */ ChannelSelectorController a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        p(ChannelSelectorController r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
            com.yy.hiyo.channel.creator.lock.c r4 = ChannelSelectorController.xO(this.a);
            if (r4 == null) goto L5;
            r4.t9();
        L5:
            ChannelSelectorWindow r5 = ChannelSelectorController.yO(this.a);
            if (r5 == null) goto L10;
            q1 r6 = r5.getPage();
            if (r6 == null) goto L10;
            r6.setItemSelected(this.b);
        L10:
            ToastUtils.q(ChannelSelectorController.wO(this.a), x0.k(R.string.tips_modify_success), 0);
            com.yy.hiyo.channel.service.f0.b(ChannelSelectorController.vO(this.a), this.c);
            ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "lockroom_change").p("room_id", ChannelSelectorController.vO(this.a)).p("password_type", String.valueOf(this.c)));
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
            ToastUtils.q(ChannelSelectorController.wO(this.a), x0.k(R.string.tips_channel_no_permission), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.service.b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
            ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.service.b0.b(this, r1);
        }
    }

    public static final class q implements com.yy.hiyo.channel.base.service.y.l {
        final /* synthetic */ ChannelSelectorController a;

        q(ChannelSelectorController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("ChannelSelectorController", "voiceEnterModeItemClick channelId: " + r2 + " code: " + r3 + " tips: " + r4, new Object[0]);
            ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
            ToastUtils.q(ChannelSelectorController.wO(this.a), x0.k(R.string.tips_modify_success), 0);
            ChannelSelectorController.zO(this.a).p(true, ChannelSelectorController.yO(this.a));
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
            ToastUtils.q(ChannelSelectorController.wO(this.a), x0.k(R.string.tips_channel_no_permission), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.service.b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
            ToastUtils.l(ChannelSelectorController.wO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.service.b0.b(this, r1);
        }
    }

    static {
        p = new a(null);
    }

    public ChannelSelectorController(@NotNull com.yy.framework.core.m r15) {
        Intrinsics.checkNotNullParameter(r15, "env");
        super(r15);
        this.b = new com.yy.hiyo.channel.module.main.tag.b();
        String r6 = x0.k(R.string.summary_group_free_speech);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.summary_group_free_speech)");
        String r11 = x0.k(R.string.summary_group_all_ban_speak);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string\n     …mary_group_all_ban_speak)");
        this.c = kotlin.collections.r.r(new com.yy.hiyo.channel.component.setting.data.l[]{new com.yy.hiyo.channel.component.setting.data.l(1, r6), new com.yy.hiyo.channel.component.setting.data.l(3, r11)});
        String r5 = x0.k(R.string.summary_group_free_speech);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.summary_group_free_speech)");
        String r7 = x0.k(R.string.summary_group_guest_ban_speak);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.summary_group_guest_ban_speak)");
        String r8 = x0.k(R.string.summary_group_all_ban_speak);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string\n     …mary_group_all_ban_speak)");
        this.d = kotlin.collections.r.r(new com.yy.hiyo.channel.component.setting.data.l[]{new com.yy.hiyo.channel.component.setting.data.l(1, r5), new com.yy.hiyo.channel.component.setting.data.l(2, r7), new com.yy.hiyo.channel.component.setting.data.l(3, r8)});
        String r9 = x0.k(R.string.summary_group_free_join);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.summary_group_free_join)");
        String r12 = x0.k(R.string.summary_group_password_join);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string\n     …mary_group_password_join)");
        this.f = kotlin.collections.r.r(new com.yy.hiyo.channel.component.setting.data.l[]{new com.yy.hiyo.channel.component.setting.data.l(1, r9), new com.yy.hiyo.channel.component.setting.data.l(2, r12)});
        String r10 = x0.k(R.string.summary_group_free_join);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.summary_group_free_join)");
        String r13 = x0.k(R.string.group_permission_only_group_member);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string\n     …ission_only_group_member)");
        String r14 = x0.k(R.string.summary_group_password_join);
        Intrinsics.checkNotNullExpressionValue(r14, "getString(R.string\n     …mary_group_password_join)");
        String r16 = x0.k(R.string.summary_group_fans_follow_join);
        Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.summary_group_fans_follow_join)");
        this.g = kotlin.collections.r.r(new com.yy.hiyo.channel.component.setting.data.l[]{new com.yy.hiyo.channel.component.setting.data.l(1, r10), new com.yy.hiyo.channel.component.setting.data.l(3, r13), new com.yy.hiyo.channel.component.setting.data.l(2, r14), new com.yy.hiyo.channel.component.setting.data.l(4, r16)});
        String r17 = x0.k(R.string.title_channel_type_public);
        Intrinsics.checkNotNullExpressionValue(r17, "getString(R.string\n     …itle_channel_type_public)");
        String r18 = x0.k(R.string.title_channel_type_private);
        Intrinsics.checkNotNullExpressionValue(r18, "getString(R.string.title_channel_type_private)");
        this.h = kotlin.collections.r.r(new com.yy.hiyo.channel.component.setting.data.l[]{new com.yy.hiyo.channel.component.setting.data.l(1, r17), new com.yy.hiyo.channel.component.setting.data.l(2, r18)});
        String r19 = x0.k(R.string.summary_channel_voice_chat_free);
        Intrinsics.checkNotNullExpressionValue(r19, "getString(R.string.summa…_channel_voice_chat_free)");
        String r20 = x0.k(R.string.summary_channel_group_voice_chat_members);
        Intrinsics.checkNotNullExpressionValue(r20, "getString(R.string.summa…group_voice_chat_members)");
        String r21 = x0.k(R.string.summary_channel_group_voice_chat_master);
        Intrinsics.checkNotNullExpressionValue(r21, "getString(R.string\n     …_group_voice_chat_master)");
        this.i = kotlin.collections.r.r(new com.yy.hiyo.channel.component.setting.data.l[]{new com.yy.hiyo.channel.component.setting.data.l(0, r19), new com.yy.hiyo.channel.component.setting.data.l(1, r20), new com.yy.hiyo.channel.component.setting.data.l(2, r21)});
        String r110 = x0.k(R.string.channel_tourist_speech_limit_text);
        Intrinsics.checkNotNullExpressionValue(r110, "getString(R.string.chann…ourist_speech_limit_text)");
        String r22 = x0.k(R.string.channel_tourist_speech_limit_face);
        Intrinsics.checkNotNullExpressionValue(r22, "getString(R.string.chann…ourist_speech_limit_face)");
        String r4 = x0.k(R.string.channel_tourist_speech_limit_image);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.chann…urist_speech_limit_image)");
        String r0 = x0.k(R.string.channel_tourist_speech_limit_voice);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.chann…urist_speech_limit_voice)");
        String r2 = x0.k(R.string.channel_tourist_speech_limit_game_invite);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.chann…speech_limit_game_invite)");
        this.j = kotlin.collections.r.r(new com.yy.hiyo.channel.component.setting.data.l[]{new com.yy.hiyo.channel.component.setting.data.l(1, r110), new com.yy.hiyo.channel.component.setting.data.l(16, r22), new com.yy.hiyo.channel.component.setting.data.l(2, r4), new com.yy.hiyo.channel.component.setting.data.l(4, r0), new com.yy.hiyo.channel.component.setting.data.l(8, r2)});
        this.k = new int[]{1, 16, 2, 4, 8};
        this.o = "";
    }

    public static final /* synthetic */ com.yy.appbase.callback.b AO(ChannelSelectorController r0) {
        return r0.n;
    }

    public static final /* synthetic */ GroupSettingViewModel BO(ChannelSelectorController r0) {
        return r0.m;
    }

    public static final /* synthetic */ void CO(ChannelSelectorController r0, int r1) {
        r0.KO(r1);
    }

    public static final /* synthetic */ void DO(ChannelSelectorController r0, int r1, int r2) {
        r0.LO(r1, r2);
    }

    public static final /* synthetic */ void EO(ChannelSelectorController r0, ChannelSelectorWindow r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void FO(ChannelSelectorController r0, int r1) {
        r0.QO(r1);
    }

    public static final /* synthetic */ void GO(ChannelSelectorController r0, String r1, int r2, int r3) {
        r0.RO(r1, r2, r3);
    }

    public static final /* synthetic */ void HO(ChannelSelectorController r0, String r1, int r2, int r3) {
        r0.SO(r1, r2, r3);
    }

    public static final /* synthetic */ void IO(ChannelSelectorController r0, int r1) {
        r0.TO(r1);
    }

    private final void JO(int r7, long r8, Message r10) {
        GroupSettingViewModel r0 = this.m;
        if (r0 == null) goto L6;
        r0.f(r8, r7, new b(this, r10, r8));
        return;
    }

    private final void KO(int r3) {
        GroupSettingViewModel r0 = this.m;
        if (r0 == null) goto L6;
        r0.f0(r3, new c(this));
        return;
    }

    private final void LO(int r8, int r9) {
        int r1 = 2;
        boolean r2 = false;
        if (r8 != 1) goto L5;
    L38:
        GroupSettingViewModel r4 = this.m;
        if (r4 == null) goto L51;
        com.yy.hiyo.channel.base.service.j r5 = r4.A();
        if (r5 == null) goto L51;
        com.yy.hiyo.channel.base.service.y r6 = r5.x();
        if (r6 == null) goto L51;
        ChannelDetailInfo r7 = r6.a1();
        if (r7 == null) goto L51;
        ChannelInfo r10 = r7.baseInfo;
        if (r10 == null) goto L51;
        if (r10.enterMode != 2) goto L51;
        r2 = true;
    L51:
        if (r2 == false) goto L55;
        GroupSettingViewModel r0 = this.m;
        if (r0 == null) goto L56;
        r0.p(new j(this, r8, r9));
    L56:
        if (r8 != 1) goto L60;
        RoomTrack.INSTANCE.clickUnlock(this.o);
        return;
    L60:
        return;
    L55:
        SO("", r8, r9);
        goto L56
    L5:
        if (r8 == 2) goto L11;
        if (r8 == 3) goto L38;
        if (r8 == 4) goto L38;
        return;
    L11:
        if (this.l != null) goto L13;
        this.l = new LockPresenter(this.mContext);
    L13:
        com.yy.hiyo.channel.creator.lock.c r11 = this.l;
        if (r11 == null) goto L16;
        r11.setChannelId(this.o);
    L16:
        GroupSettingViewModel r12 = this.m;
        if (r12 == null) goto L25;
        ChannelDetailInfo r13 = r12.z(null);
        if (r13 == null) goto L25;
        ChannelInfo r14 = r13.baseInfo;
        if (r14 == null) goto L25;
        if (r14.isGroupParty() != true) goto L25;
        boolean r15 = true;
    L26:
        if (r15 == true) goto L34;
        GroupSettingViewModel r16 = this.m;
        if (r16 != null) goto L30;
    L32:
        if (r2 == true) goto L34;
        r1 = 4;
        goto L34
    L30:
        if (r16.G() != true) goto L32;
        r2 = true;
    L34:
        com.yy.hiyo.channel.creator.lock.c r3 = this.l;
        if (r3 == null) goto L37;
        r3.Ed(r1, "", new i(this, r8, r9));
    L37:
        RoomTrack r17 = RoomTrack.INSTANCE;
        r17.showLock(this.o);
        r17.clickLock(this.o);
        return;
    L25:
        r15 = false;
        goto L26
    }

    private final void MO(final Message r3) {
        ChannelSelectorWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        return;
    L6:
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L12;
        com.yy.hiyo.channel.base.l r2 = (com.yy.hiyo.channel.base.l) r1.U(com.yy.hiyo.channel.base.l.class);
        if (r2 == null) goto L13;
        r2.SJ(new w(r3, this));
        return;
    L13:
        return;
    }

    private static final void NO(Message r9, ChannelSelectorController r10, MyChannelControlConfig r11) {
        Intrinsics.checkNotNullParameter(r9, "$msg");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        long r0 = r9.getData().getLong("ban_user_id");
        ArrayList<Long> r12 = r11.banTimeSelects;
        if (r12 == null) goto L13;
        ArrayList r2 = new ArrayList(kotlin.collections.r.w(r12, 10));
        Iterator<T> r13 = r12.iterator();
    L6:
        if (r13.hasNext() == false) goto L12;
        Long r3 = (Long) r13.next();
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        long r4 = r3.longValue();
        Integer r5 = Integer.valueOf((int) r3.longValue());
        if (r4 < 60) goto L10;
        StringBuilder r6 = new StringBuilder();
        r6.append(s1.d.b(r3.longValue()));
        r6.append(x0.k(R.string.channel_ban_user_speak_hour_mark));
        com.yy.hiyo.channel.component.setting.data.l r7 = new com.yy.hiyo.channel.component.setting.data.l(r5, r6.toString());
    L11:
        r2.add(r7);
        goto L6
    L10:
        r6 = new StringBuilder();
        r6.append(r3);
        r6.append(x0.k(R.string.channel_ban_user_speak_min_mark));
        r7 = new com.yy.hiyo.channel.component.setting.data.l(r5, r6.toString());
        goto L11
    L12:
        List<com.yy.hiyo.channel.component.setting.data.l> r14 = kotlin.collections.r.X0(r2);
    L15:
        if (r14 != null) goto L17;
    L23:
        ChannelSelectorWindow r15 = r10.a;
        if (r15 == null) goto L31;
        r10.mWindowMgr.p(false, r15);
        return;
    L31:
        return;
    L17:
        if (r14.isEmpty() == true) goto L23;
        Object r8 = r9.obj;
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.String");
        r10.o = (String) r8;
        com.yy.base.logger.m.l("ChannelSelectorController", "curGroupId: " + r10.o, new Object[0]);
        r10.m = new GroupSettingViewModel(r10.o);
        Context r16 = r10.mContext;
        Intrinsics.checkNotNullExpressionValue(r16, "mContext");
        ChannelSelectorWindow r17 = new ChannelSelectorWindow(r16, r10, new k(r10, r0, r9));
        r10.a = r17;
        q1 r18 = r17.getPage();
        if (r18 == null) goto L22;
        String r1 = x0.k(R.string.channel_ban_user_speak_setting);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.channel_ban_user_speak_setting)");
        r18.setTitle(r1);
        r18.lc(r14, -1);
    L22:
        r10.mWindowMgr.r(r10.a, true);
        return;
    L13:
        r14 = null;
        goto L15
    }

    private final void OO(Message r10) {
        ChannelSelectorWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        Ref$IntRef r1 = new Ref$IntRef();
        r1.element = r10.arg1;
        int[] r2 = this.k;
        ArrayList r3 = new ArrayList();
        int r4 = r2.length;
        int r5 = 0;
    L6:
        boolean r6 = true;
        if (r5 >= r4) goto L15;
        int r7 = r2[r5];
        if ((r1.element & r7) == 0) goto L12;
        r6 = false;
    L12:
        if (r6 == false) goto L14;
        r3.add(Integer.valueOf(r7));
    L14:
        r5 = r5 + 1;
        goto L6
    L15:
        Object r11 = r10.obj;
        Intrinsics.f(r11, "null cannot be cast to non-null type kotlin.String");
        this.o = (String) r11;
        com.yy.base.logger.m.l("ChannelSelectorController", "curGroupId: " + this.o, new Object[0]);
        this.m = new GroupSettingViewModel(this.o);
        Context r8 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r8, "mContext");
        ChannelSelectorWindow r12 = new ChannelSelectorWindow(r8, this, new l(this, r1));
        this.a = r12;
        q1 r13 = r12.getPage();
        if (r13 == null) goto L18;
        String r9 = x0.k(R.string.channel_tourist_speech_limit);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.channel_tourist_speech_limit)");
        r13.setTitle(r9);
        r13.mc(this.j, r3);
    L18:
        this.mWindowMgr.r(this.a, true);
    }

    private final void PO(Message r4) {
        ChannelSelectorWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        int r1 = r4.arg1;
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.String");
        this.o = (String) r5;
        com.yy.base.logger.m.l("ChannelSelectorController", "curGroupId: " + this.o, new Object[0]);
        this.m = new GroupSettingViewModel(this.o);
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        ChannelSelectorWindow r6 = new ChannelSelectorWindow(r2, this, new m(this));
        this.a = r6;
        q1 r7 = r6.getPage();
        if (r7 == null) goto L8;
        String r3 = x0.k(R.string.channel_voice_enter_mode);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.channel_voice_enter_mode)");
        r7.setTitle(r3);
        r7.lc(this.i, Integer.valueOf(r1));
    L8:
        this.mWindowMgr.r(this.a, true);
    }

    private final void QO(int r3) {
        GroupSettingViewModel r0 = this.m;
        if (r0 == null) goto L6;
        r0.p0(r3, new n(this));
    L6:
        if (r3 == 1) goto L9;
        com.yy.hiyo.channel.service.f0.g(this.o, r3);
        return;
    }

    private final void RO(String r5, int r6, int r7) {
        if (this.l != null) goto L5;
        this.l = new LockPresenter(this.mContext);
    L5:
        com.yy.hiyo.channel.creator.lock.c r0 = this.l;
        if (r0 == null) goto L8;
        r0.setChannelId(this.o);
    L8:
        com.yy.hiyo.channel.cbase.model.bean.a r1 = new com.yy.hiyo.channel.cbase.model.bean.a();
        r1.c(r5);
        com.yy.hiyo.channel.creator.lock.c r2 = this.l;
        if (r2 == null) goto L11;
        r2.zc(r1);
    L11:
        com.yy.hiyo.channel.creator.lock.c r3 = this.l;
        if (r3 == null) goto L14;
        r3.Ed(3, x0.k(R.string.tips_room_lock_incorrect_pwd), new o(r5, this, r6, r7));
    L14:
        RoomTrack.INSTANCE.showUnlock(this.o);
    }

    private final void SO(String r4, int r5, int r6) {
        GroupSettingViewModel r0 = this.m;
        if (r0 == null) goto L6;
        r0.s0(r5, r4, -1, new p(this, r6, r5));
        return;
    }

    private final void TO(int r3) {
        GroupSettingViewModel r0 = this.m;
        if (r0 == null) goto L6;
        r0.r0(r3, new q(this));
        return;
    }

    public static /* synthetic */ void tO(Message r0, ChannelSelectorController r1, MyChannelControlConfig r2) {
        NO(r0, r1, r2);
    }

    public static final /* synthetic */ void uO(ChannelSelectorController r0, int r1, long r2, Message r4) {
        r0.JO(r1, r2, r4);
    }

    public static final /* synthetic */ String vO(ChannelSelectorController r0) {
        return r0.o;
    }

    public static final /* synthetic */ Context wO(ChannelSelectorController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.creator.lock.c xO(ChannelSelectorController r0) {
        return r0.l;
    }

    public static final /* synthetic */ ChannelSelectorWindow yO(ChannelSelectorController r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f zO(ChannelSelectorController r0) {
        return r0.mWindowMgr;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r8) {
        super.handleMessage(r8);
        boolean r0 = true;
        boolean r1 = false;
        if (r8 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        com.yy.appbase.callback.b<String> r5 = null;
        String r6 = null;
        r6 = null;
        r6 = null;
        if (r2 == false) goto L53;
        ChannelSelectorWindow r3 = this.a;
        if (r3 == null) goto L13;
        this.mWindowMgr.p(false, r3);
    L13:
        Object r9 = r8.obj;
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.String");
        this.o = (String) r9;
        GroupSettingViewModel r10 = new GroupSettingViewModel(this.o);
        this.m = r10;
        ChannelDetailInfo r11 = r10.z(null);
        if (r11 == null) goto L18;
        ChannelInfo r12 = r11.baseInfo;
        if (r12 == null) goto L18;
        int r13 = r12.speakMode;
    L19:
        Context r4 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        ChannelSelectorWindow r7 = new ChannelSelectorWindow(r4, this, new d(this));
        this.a = r7;
        q1 r14 = r7.getPage();
        if (r14 == null) goto L52;
        String r15 = x0.k(R.string.title_channel_text_restrictions);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.title…hannel_text_restrictions)");
        r14.setTitle(r15);
        ArrayList r16 = new ArrayList();
        GroupSettingViewModel r17 = this.m;
        if (r17 == null) goto L30;
        ChannelDetailInfo r18 = r17.z(null);
        if (r18 == null) goto L30;
        ChannelInfo r19 = r18.baseInfo;
        if (r19 == null) goto L30;
        if (r19.isGroupParty() != true) goto L30;
        boolean r20 = true;
    L31:
        if (r20 == true) goto L40;
        GroupSettingViewModel r21 = this.m;
        if (r21 != null) goto L35;
    L37:
        if (r1 == true) goto L40;
        List<com.yy.hiyo.channel.component.setting.data.l> r22 = this.c;
    L41:
        r16.addAll(r22);
        GroupSettingViewModel r23 = this.m;
        if (r23 == null) goto L49;
        ChannelDetailInfo r24 = r23.z(null);
        if (r24 == null) goto L49;
        ChannelInfo r25 = r24.baseInfo;
        if (r25 == null) goto L49;
        r6 = r25.source;
    L49:
        if (Intrinsics.c(r6, "hago.indiegame") == false) goto L51;
        kotlin.collections.r.H(r16, ChannelSelectorController$handleMessage$2$1.INSTANCE);
    L51:
        r14.lc(r16, Integer.valueOf(r13));
        goto L52
    L35:
        if (r21.G() != true) goto L37;
        r1 = true;
    L40:
        r22 = this.d;
    L30:
        r20 = false;
    L52:
        this.mWindowMgr.r(this.a, true);
        return;
    L18:
        r13 = 1;
        goto L19
    L53:
        if (r8 != null) goto L55;
    L57:
        boolean r26 = false;
    L58:
        if (r26 == false) goto L66;
        ChannelSelectorWindow r27 = this.a;
        if (r27 == null) goto L62;
        this.mWindowMgr.p(false, r27);
    L62:
        int r28 = r8.arg1;
        Object r29 = r8.obj;
        Intrinsics.f(r29, "null cannot be cast to non-null type kotlin.String");
        this.o = (String) r29;
        this.m = new GroupSettingViewModel(this.o);
        Context r30 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r30, "mContext");
        ChannelSelectorWindow r31 = new ChannelSelectorWindow(r30, this, new e(this));
        this.a = r31;
        q1 r32 = r31.getPage();
        if (r32 == null) goto L52;
        String r33 = x0.k(R.string.title_channel_entry_mode);
        Intrinsics.checkNotNullExpressionValue(r33, "getString(R.string.title_channel_entry_mode)");
        r32.setTitle(r33);
        List<com.yy.hiyo.channel.component.setting.data.l> r34 = this.g;
    L65:
        r32.lc(r34, Integer.valueOf(r28));
        goto L52
    L66:
        if (r8 != null) goto L68;
    L70:
        boolean r35 = false;
    L71:
        if (r35 == false) goto L91;
        ChannelSelectorWindow r36 = this.a;
        if (r36 == null) goto L75;
        this.mWindowMgr.p(false, r36);
    L75:
        Bundle r37 = r8.getData();
        String r38 = "";
        if (r37 == null) goto L79;
        String r39 = r37.getString("themeId");
        if (r39 == null) goto L79;
    L80:
        Bundle r40 = r8.getData();
        if (r40 == null) goto L83;
        String r41 = r40.getString("currentGroupId");
    L84:
        if (r41 == null) goto L87;
        r38 = r41;
    L87:
        this.o = r38;
        Object r42 = r8.obj;
        if ((r42 instanceof com.yy.appbase.callback.b) == false) goto L90;
        r5 = (com.yy.appbase.callback.b) r42;
    L90:
        this.n = r5;
        this.m = new GroupSettingViewModel(this.o);
        Context r43 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r43, "mContext");
        this.a = new ChannelSelectorWindow(r43, this, new f(this));
        this.b.e(new g(this, r39), true);
        goto L52
    L83:
        r41 = null;
    L79:
        r39 = "";
        goto L80
    L91:
        if (r8 != null) goto L93;
    L95:
        boolean r44 = false;
    L96:
        if (r44 == false) goto L103;
        ChannelSelectorWindow r45 = this.a;
        if (r45 == null) goto L100;
        this.mWindowMgr.p(false, r45);
    L100:
        r28 = r8.arg1;
        Object r46 = r8.obj;
        Intrinsics.f(r46, "null cannot be cast to non-null type kotlin.String");
        this.o = (String) r46;
        this.m = new GroupSettingViewModel(this.o);
        Context r47 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r47, "mContext");
        ChannelSelectorWindow r48 = new ChannelSelectorWindow(r47, this, new h(this));
        this.a = r48;
        r32 = r48.getPage();
        if (r32 == null) goto L52;
        String r49 = x0.k(R.string.title_channel_group_type);
        Intrinsics.checkNotNullExpressionValue(r49, "getString(R.string.title_channel_group_type)");
        r32.setTitle(r49);
        r34 = this.h;
        goto L65
    L103:
        if (r8 != null) goto L105;
    L107:
        boolean r50 = false;
    L108:
        if (r50 == false) goto L110;
        PO(r8);
        return;
    L110:
        if (r8 != null) goto L112;
    L114:
        boolean r51 = false;
    L115:
        if (r51 == false) goto L117;
        MO(r8);
        return;
    L117:
        if (r8 != null) goto L119;
    L121:
        r0 = false;
    L122:
        if (r0 == false) goto L128;
        OO(r8);
        return;
    L128:
        return;
    L119:
        if (r8.what != com.yy.appbase.a.d.R) goto L121;
    L112:
        if (r8.what != com.yy.appbase.a.d.Q) goto L114;
        r51 = true;
        goto L115
    L105:
        if (r8.what != com.yy.appbase.a.d.P) goto L107;
        r50 = true;
        goto L108
    L93:
        if (r8.what != com.yy.appbase.a.d.K) goto L95;
        r44 = true;
        goto L96
    L68:
        if (r8.what != com.yy.appbase.a.d.I) goto L70;
        r35 = true;
        goto L71
    L55:
        if (r8.what != com.yy.appbase.a.d.A) goto L57;
        r26 = true;
        goto L58
    L5:
        if (r8.what != com.yy.appbase.a.d.B) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r4) {
        super.notify(r4);
        String r0 = null;
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.a);
    L6:
        int r2 = com.yy.appbase.notify.a.I;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() == r2) goto L12;
        return;
    L12:
        if (this.o.length() <= 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L26;
        Object r5 = r4.b;
        if ((r5 instanceof String) == false) goto L20;
        r0 = (String) r5;
    L20:
        if (Intrinsics.c(r0, this.o) == false) goto L27;
        ChannelSelectorWindow r6 = this.a;
        if (r6 == null) goto L28;
        this.mWindowMgr.p(false, r6);
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L14:
        r3 = false;
        goto L15
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
