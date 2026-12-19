package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.PopupWindow;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import com.yy.hiyo.channel.component.setting.manager.ChannelRoleListManager;
import com.yy.hiyo.channel.component.setting.page.z3;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.ViewMemberListWindow;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelMemberListController extends com.yy.framework.core.k {

    @NotNull
    public static final a m = null;

    @Nullable
    private ViewMemberListWindow a;

    @Nullable
    private com.yy.hiyo.channel.component.setting.manager.f b;

    @Nullable
    private ChannelRoleListManager c;

    @Nullable
    private GroupSettingViewModel d;

    @NotNull
    private String f;

    @Nullable
    private PopupWindow g;
    private boolean h;
    private int i;
    private int j;

    @NotNull
    private final e k;

    @Nullable
    private Runnable l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> {
        final /* synthetic */ ChannelMemberListController a;
        final /* synthetic */ int b;

        b(ChannelMemberListController r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.component.setting.data.i r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.d("ChannelMemberListController", "deleteMasterToMember onFail errCode: " + r1, new Object[0]);
        }

        public void a(@Nullable com.yy.hiyo.channel.component.setting.data.i r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            ViewMemberListWindow r5 = ChannelMemberListController.DO(this.a);
            if (r5 == null) goto L10;
            z3 r6 = r5.getPage();
            if (r6 == null) goto L11;
            r6.Ec(10, this.b);
            if (r3 == null) goto L12;
            r6.lc(5, r3);
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    public static final class c implements com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> {
        final /* synthetic */ ChannelMemberListController a;
        final /* synthetic */ int b;

        c(ChannelMemberListController r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.component.setting.data.i r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.d("ChannelMemberListController", "deleteToGuest onFail errCode: " + r1, new Object[0]);
        }

        public void a(@Nullable com.yy.hiyo.channel.component.setting.data.i r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ViewMemberListWindow r4 = ChannelMemberListController.DO(this.a);
            if (r4 == null) goto L8;
            z3 r5 = r4.getPage();
            if (r5 == null) goto L9;
            r5.Ec(5, this.b);
            return;
        L9:
            return;
        }
    }

    public static final class d implements com.yy.hiyo.channel.component.setting.callback.s {
        final /* synthetic */ ChannelMemberListController a;
        final /* synthetic */ String b;

        public static final class a implements com.yy.appbase.ui.dialog.h0 {
            final /* synthetic */ ChannelMemberListController a;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.controller.ChannelMemberListController$d$a$a, reason: collision with other inner class name */
            public static final class C1348a implements GroupSettingViewModel.b {
                final /* synthetic */ ChannelMemberListController a;

                C1348a(ChannelMemberListController r1) {
                    this.a = r1;
                }

                @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
                public void b(long r1, @Nullable String r3) {
                    GroupSettingViewModel.b.a.a(this, r1, r3);
                }

                @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
                public void d(@Nullable String r1, long r2, boolean r4) {
                    ToastUtils.l(ChannelMemberListController.zO(this.a), R.string.tips_role_remove_success);
                    ViewMemberListWindow r3 = ChannelMemberListController.DO(this.a);
                    if (r3 == null) goto L17;
                    z3 r5 = r3.getPage();
                    if (r5 == null) goto L18;
                    ChannelMemberListController r6 = this.a;
                    com.yy.hiyo.channel.component.setting.manager.f r7 = ChannelMemberListController.wO(r6);
                    if (r7 == null) goto L9;
                    List<com.yy.hiyo.channel.component.setting.data.i> r8 = r7.p();
                L10:
                    r5.wc(r8);
                    com.yy.hiyo.channel.component.setting.manager.f r9 = ChannelMemberListController.wO(r6);
                    if (r9 == null) goto L15;
                    List<com.yy.hiyo.channel.component.setting.data.i> r10 = r9.p();
                    if (r10 == null) goto L15;
                    r10.clear();
                L15:
                    r5.mc();
                    return;
                L9:
                    r8 = null;
                    goto L10
                L18:
                    return;
                }
            }

            a(ChannelMemberListController r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public void onCancel() {
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public /* synthetic */ void onClose() {
                com.yy.appbase.ui.dialog.g0.a(this);
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public /* synthetic */ void onDismiss() {
                com.yy.appbase.ui.dialog.g0.b(this);
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public void onOk() {
                com.yy.hiyo.channel.component.setting.manager.f r0 = ChannelMemberListController.wO(this.a);
                if (r0 == null) goto L21;
                List<com.yy.hiyo.channel.component.setting.data.i> r1 = r0.p();
                if (r1 == null) goto L22;
                ChannelMemberListController r2 = this.a;
                ArrayList r4 = new ArrayList();
                Iterator<com.yy.hiyo.channel.component.setting.data.i> r3 = r1.iterator();
            L8:
                if (r3.hasNext() == false) goto L12;
                UserInfoKS r5 = r3.next().c().c();
                if (r5 == null) goto L8;
                r4.add(Long.valueOf(r5.uid));
                goto L8
            L12:
                com.yy.hiyo.channel.cbase.channelhiido.a r6 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
                r6.A2(String.valueOf(r4.size()));
                r6.z2("2");
                GroupSettingViewModel r7 = ChannelMemberListController.CO(r2);
                if (r7 == null) goto L23;
                Context r8 = ChannelMemberListController.zO(r2);
                Intrinsics.checkNotNullExpressionValue(r8, "mContext");
                String r9 = x0.k(R.string.tips_channel_remove_role_failed);
                Intrinsics.checkNotNullExpressionValue(r9, "getString(\n             …annel_remove_role_failed)");
                GroupSettingViewModel.W(r7, r8, r4, 1, r9, new C1348a(r2), null, 32, null);
                return;
            L23:
                return;
            L22:
                return;
            }
        }

        public static final class b implements com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> {
            final /* synthetic */ ChannelMemberListController a;

            b(ChannelMemberListController r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.component.setting.data.i r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                com.yy.base.logger.m.d("ChannelMemberListController", "fetch member failed,errCode: " + r1, new Object[0]);
            }

            public void a(@Nullable com.yy.hiyo.channel.component.setting.data.i r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r4, "ext");
                com.yy.base.logger.m.l("ChannelMemberListController", "add master onSuccess: " + r3, new Object[0]);
                if (r3 == null) goto L10;
                ViewMemberListWindow r5 = ChannelMemberListController.DO(this.a);
                if (r5 == null) goto L11;
                z3 r6 = r5.getPage();
                if (r6 == null) goto L12;
                r6.Ac(r3);
                return;
            L12:
                return;
            L11:
                return;
            }
        }

        d(ChannelMemberListController r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void B9() {
            com.yy.hiyo.channel.component.setting.callback.s.a.l(this);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public boolean J() {
            GroupSettingViewModel r0 = ChannelMemberListController.CO(this.a);
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.K();
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        @NotNull
        public List<com.yy.hiyo.channel.component.setting.data.i> Nw() {
            com.yy.hiyo.channel.component.setting.manager.f r0 = ChannelMemberListController.wO(this.a);
            if (r0 == null) goto L7;
            List<com.yy.hiyo.channel.component.setting.data.i> r1 = r0.p();
            if (r1 == null) goto L7;
            return r1;
        L7:
            return new ArrayList();
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void R(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.a.PO(r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void X() {
            ViewMemberListWindow r0 = ChannelMemberListController.DO(this.a);
            if (r0 == null) goto L12;
            z3 r1 = r0.getPage();
            if (r1 == null) goto L13;
            boolean r2 = r1.v3();
            com.yy.hiyo.channel.cbase.channelhiido.a r3 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            if (r2 == false) goto L9;
            String r4 = "2";
        L10:
            r3.F2(r4);
            return;
        L9:
            r4 = "1";
            goto L10
        L13:
            return;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void Z2(int r1, int r2, boolean r3, @Nullable com.yy.hiyo.channel.component.setting.data.i r4) {
            com.yy.hiyo.channel.component.setting.callback.s.a.i(this, r1, r2, r3, r4);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public boolean d1(@Nullable Long r4) {
            GroupSettingViewModel r0 = ChannelMemberListController.CO(this.a);
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.M(r4) != true) goto L7;
            return true;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void dc(int r5, @NotNull IGroupItem<?> r6, @NotNull View r7) {
            Intrinsics.checkNotNullParameter(r6, "item");
            Intrinsics.checkNotNullParameter(r7, "itemView");
            com.yy.hiyo.channel.component.setting.callback.s.a.j(this, r5, r6, r7);
            GroupSettingViewModel r0 = ChannelMemberListController.CO(this.a);
            com.yy.hiyo.channel.component.setting.data.i r1 = null;
            if (r0 == null) goto L5;
            Integer r2 = Integer.valueOf(r0.B());
        L7:
            if (r2 == null) goto L18;
            if (r2.intValue() != 15) goto L18;
            if ((r6 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L14;
            r1 = (com.yy.hiyo.channel.component.setting.data.i) r6;
        L14:
            if (r1 == null) goto L33;
            ChannelMemberListController r8 = this.a;
        L16:
            ChannelMemberListController.HO(r8, r5, r7, r1);
            return;
        L33:
            return;
        L18:
            if (r2 != null) goto L21;
            return;
        L21:
            if (r2.intValue() == 10) goto L23;
            return;
        L23:
            if ((r6 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L25;
            r1 = (com.yy.hiyo.channel.component.setting.data.i) r6;
        L25:
            if (r1 == null) goto L36;
            r8 = this.a;
            ChannelUser r3 = r1.c().a();
            boolean r4 = false;
            if (r3 != null) goto L29;
        L31:
            if (r4 == true) goto L16;
            return;
        L29:
            if (r3.roleType != 5) goto L31;
            r4 = true;
            goto L31
        L36:
            return;
        L5:
            r2 = null;
            goto L7
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        /* JADX INFO: renamed from: do */
        public void mo758do(int r1, @NotNull com.yy.hiyo.channel.component.setting.data.i r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "item");
            ChannelMemberListController.EO(this.a, r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        @Nullable
        public DefaultWindow getCurWindow() {
            return ChannelMemberListController.DO(this.a);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public int getMyRole() {
            GroupSettingViewModel r0 = ChannelMemberListController.CO(this.a);
            if (r0 != null) goto L7;
            return -1;
        L7:
            return r0.B();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void h8(int r12, @NotNull IGroupItem<?> r13) {
            Intrinsics.checkNotNullParameter(r13, "item");
            ViewMemberListWindow r0 = ChannelMemberListController.DO(this.a);
            if (r0 == null) goto L9;
            z3 r1 = r0.getPage();
            if (r1 == null) goto L9;
            if (r1.v3() != true) goto L9;
            boolean r2 = true;
        L10:
            com.yy.hiyo.channel.component.setting.data.q r3 = null;
            com.yy.hiyo.channel.component.setting.data.i r4 = null;
            int r5 = -1;
            if (r2 == false) goto L27;
            if ((r13 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L15;
            r4 = (com.yy.hiyo.channel.component.setting.data.i) r13;
        L15:
            if (r4 == null) goto L67;
            ChannelMemberListController r14 = this.a;
            ChannelUser r6 = r4.c().a();
            if (r6 == null) goto L19;
            int r7 = r6.roleType;
        L20:
            GroupSettingViewModel r8 = ChannelMemberListController.CO(r14);
            if (r8 == null) goto L23;
            r5 = r8.B();
        L23:
            if (r7 >= r5) goto L68;
            ChannelMemberListController.EO(r14, r12, r4);
            return;
        L68:
            return;
        L19:
            r7 = -1;
            goto L20
        L67:
            return;
        L27:
            if ((r13 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L29;
            com.yy.hiyo.channel.component.setting.data.i r15 = (com.yy.hiyo.channel.component.setting.data.i) r13;
        L30:
            if (r15 == null) goto L48;
            com.yy.hiyo.channel.component.setting.data.g r16 = r15.c();
            if (r16 == null) goto L48;
            ChannelUser r17 = r16.a();
            if (r17 == null) goto L48;
            ChannelMemberListController r9 = this.a;
            String r10 = this.b;
            if (r17.uid <= 0) goto L48;
            Object r11 = r9.sendMessageSync(com.yy.hiyo.channel.b.o);
            com.yy.base.logger.m.l("ChannelSettingController", "onClickMemberInfoPage openByGame:" + r11, new Object[0]);
            if (Intrinsics.c(r11, Boolean.TRUE) == false) goto L41;
            ToastUtils.m(com.yy.base.g.b, R.string.tips_can_not_click_in_game, 0);
            return;
        L41:
            ViewMemberListWindow r18 = ChannelMemberListController.DO(r9);
            if (r18 == null) goto L46;
            z3 r19 = r18.getPage();
            if (r19 == null) goto L46;
            r19.getMode();
            com.yy.hiyo.channel.cbase.channelhiido.a.a.n3("1", "1");
        L46:
            com.yy.base.logger.m.l("ChannelMemberListController", "open profile window:%s", new Object[]{"" + r17.uid});
            ProfileReportBean r20 = new ProfileReportBean();
            r20.setUid(Long.valueOf(r17.uid));
            r20.setChannelId(r10);
            r20.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.h()));
            r20.setSource(19);
            r9.sendMessage(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r20);
        L48:
            if ((r13 instanceof com.yy.hiyo.channel.component.setting.data.b) == false) goto L50;
            com.yy.hiyo.channel.component.setting.data.b r110 = (com.yy.hiyo.channel.component.setting.data.b) r13;
        L51:
            if (r110 == null) goto L54;
            this.a.sendMessage(com.yy.appbase.a.d.L, -1, -1, this.b);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.k2();
        L54:
            if ((r13 instanceof com.yy.hiyo.channel.component.setting.data.a) == false) goto L56;
            com.yy.hiyo.channel.component.setting.data.a r111 = (com.yy.hiyo.channel.component.setting.data.a) r13;
        L57:
            if (r111 == null) goto L60;
            ChannelMemberListController r112 = this.a;
            String r21 = this.b;
            Message r22 = Message.obtain();
            r22.what = com.yy.appbase.a.d.O;
            Bundle r23 = new Bundle();
            r23.putString("currentChannelId", r21);
            r23.putInt("openFromWhere", 1);
            r22.setData(r23);
            r22.obj = new b(r112);
            r112.sendMessage(r22);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.K0("3");
        L60:
            if ((r13 instanceof com.yy.hiyo.channel.component.setting.data.q) == false) goto L62;
            r3 = (com.yy.hiyo.channel.component.setting.data.q) r13;
        L62:
            if (r3 == null) goto L69;
            ChannelMemberListController r113 = this.a;
            String r114 = this.b;
            if (r3.b().b() == false) goto L70;
            r113.sendMessage(com.yy.appbase.a.d.z, -1, 2, r114);
            return;
        L70:
            return;
        L69:
            return;
        L56:
            r111 = null;
            goto L57
        L50:
            r110 = null;
            goto L51
        L29:
            r15 = null;
        L9:
            r2 = false;
            goto L10
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void ls(long r1, int r3) {
            com.yy.hiyo.channel.component.setting.callback.s.a.g(this, r1, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void onBack() {
            ChannelMemberListController.FO(this.a);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void qo(boolean r9) {
            if (r9 == false) goto L12;
            com.yy.hiyo.channel.component.setting.manager.f r10 = ChannelMemberListController.wO(this.a);
            boolean r0 = false;
            if (r10 == null) goto L10;
            List<com.yy.hiyo.channel.component.setting.data.i> r11 = r10.p();
            if (r11 == null) goto L10;
            if (r11.size() != 0) goto L10;
            r0 = true;
        L10:
            if (r0 == true) goto L12;
            com.yy.appbase.ui.dialog.f0 r12 = new com.yy.appbase.ui.dialog.f0(x0.k(R.string.hint_channel_remove_role_confirm_new), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new a(this.a));
            ChannelMemberListController.AO(this.a).x(r12);
            return;
        L12:
            ViewMemberListWindow r13 = ChannelMemberListController.DO(this.a);
            if (r13 == null) goto L17;
            z3 r14 = r13.getPage();
            if (r14 == null) goto L17;
            r14.mc();
        L17:
            com.yy.hiyo.channel.cbase.channelhiido.a.a.y2();
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void t1() {
            com.yy.hiyo.channel.component.setting.manager.f r1 = ChannelMemberListController.wO(this.a);
            if (r1 == null) goto L6;
            ChannelMemberListController r0 = this.a;
            com.yy.hiyo.channel.component.setting.manager.f.m(r1, r1.o(), false, ChannelMemberListController.DO(r0), false, 8, null);
            return;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void tM() {
            com.yy.hiyo.channel.component.setting.callback.s.a.h(this);
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.hiyo.channel.base.service.q {
        final /* synthetic */ ChannelMemberListController a;

        e(ChannelMemberListController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.q
        public void a(@NotNull String r4, boolean r5) {
            Intrinsics.checkNotNullParameter(r4, "cid");
            if (Intrinsics.c(r4, ChannelMemberListController.yO(this.a)) == true) goto L6;
            return;
        L6:
            if (ChannelMemberListController.DO(this.a) == null) goto L25;
            ChannelMemberListController r0 = this.a;
            com.yy.base.logger.m.l("ChannelMemberListController", "onChange cid:%s, switch:%s", new Object[]{r4, Boolean.valueOf(r5)});
            ViewMemberListWindow r6 = ChannelMemberListController.DO(r0);
            Intrinsics.e(r6);
            Iterator r7 = r6.getPage().getAdapter().r().iterator();
        L9:
            if (r7.hasNext() == false) goto L16;
            IGroupItem r1 = (IGroupItem) r7.next();
            if ((r1 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L9;
            ChannelUser r2 = ((com.yy.hiyo.channel.component.setting.data.i) r1).c().a();
            if (r2 == null) goto L9;
            r2.isShowChannelNick = r5;
            goto L9
        L16:
            ViewMemberListWindow r8 = ChannelMemberListController.DO(r0);
            Intrinsics.e(r8);
            r8.getPage().getAdapter().notifyDataSetChanged();
            return;
        }
    }

    public static final class f implements GroupSettingViewModel.b {
        final /* synthetic */ ChannelMemberListController a;
        final /* synthetic */ UserInfoKS b;
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> c;
        final /* synthetic */ com.yy.hiyo.channel.component.setting.data.i d;
        final /* synthetic */ int e;
        final /* synthetic */ boolean f;

        f(ChannelMemberListController r1, UserInfoKS r2, com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> r3, com.yy.hiyo.channel.component.setting.data.i r4, int r5, boolean r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void b(long r1, @Nullable String r3) {
            GroupSettingViewModel.b.a.a(this, r1, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void d(@Nullable String r3, long r4, boolean r6) {
            Context r5 = ChannelMemberListController.zO(this.a);
            if (r6 == true) goto L10;
            ToastUtils.q(r5, x0.l(R.string.tips_set_role_success, new Object[]{this.b.nick}), 0);
            com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> r7 = this.c;
            if (r7 == null) goto L8;
            r7.O1(com.yy.hiyo.channel.component.setting.data.i.g.a(this.d, this.e), new Object[0]);
        L8:
            if (this.f == false) goto L12;
            ChannelMemberListController.BO(this.a).p(true, ChannelMemberListController.DO(this.a));
            return;
        L12:
            return;
        L10:
            ToastUtils.q(r5, x0.k(R.string.tips_channel_invite_wait_accept), 0);
        }
    }

    public static final class g implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ int a;
        final /* synthetic */ ChannelMemberListController b;
        final /* synthetic */ int c;
        final /* synthetic */ com.yy.hiyo.channel.component.setting.data.i d;

        g(int r1, ChannelMemberListController r2, int r3, com.yy.hiyo.channel.component.setting.data.i r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            if (this.a != 5) goto L5;
            ChannelMemberListController.uO(this.b, this.c, this.d);
            return;
        L5:
            ChannelMemberListController.vO(this.b, this.c, this.d);
        }
    }

    static {
        m = new a(null);
    }

    public ChannelMemberListController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.f = "";
        this.h = true;
        this.k = new e(this);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h AO(ChannelMemberListController r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f BO(ChannelMemberListController r0) {
        return r0.mWindowMgr;
    }

    public static final /* synthetic */ GroupSettingViewModel CO(ChannelMemberListController r0) {
        return r0.d;
    }

    public static final /* synthetic */ ViewMemberListWindow DO(ChannelMemberListController r0) {
        return r0.a;
    }

    public static final /* synthetic */ void EO(ChannelMemberListController r0, int r1, com.yy.hiyo.channel.component.setting.data.i r2) {
        r0.MO(r1, r2);
    }

    public static final /* synthetic */ void FO(ChannelMemberListController r0) {
        r0.NO();
    }

    public static final /* synthetic */ void GO(ChannelMemberListController r0, int r1, int r2, com.yy.hiyo.channel.component.setting.data.i r3) {
        r0.SO(r1, r2, r3);
    }

    public static final /* synthetic */ void HO(ChannelMemberListController r0, int r1, View r2, com.yy.hiyo.channel.component.setting.data.i r3) {
        r0.TO(r1, r2, r3);
    }

    private final void IO(int r10, com.yy.hiyo.channel.component.setting.data.i r11) {
        RO(this, 5, r11, false, new b(this, r10), false, null, 32, null);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.L0("3");
    }

    private final void JO(int r10, com.yy.hiyo.channel.component.setting.data.i r11) {
        RO(this, 1, r11, false, new c(this, r10), false, null, 32, null);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.z2("3");
    }

    private final void KO(int r2) {
        if (r2 != com.yy.appbase.a.d.C) goto L6;
        this.l = new n(this);
        return;
    }

    private static final void LO(ChannelMemberListController r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.network.g.N(r8.mContext) == false) goto L12;
        ViewMemberListWindow r0 = r8.a;
        if (r0 == null) goto L9;
        z3 r1 = r0.getPage();
        if (r1 == null) goto L9;
        r1.showLoading();
    L9:
        com.yy.hiyo.channel.component.setting.manager.f r2 = r8.b;
        if (r2 == null) goto L18;
        com.yy.hiyo.channel.component.setting.manager.f.m(r2, r2.o(), true, r8.a, false, 8, null);
        return;
    L18:
        return;
    L12:
        ViewMemberListWindow r9 = r8.a;
        if (r9 == null) goto L20;
        z3 r10 = r9.getPage();
        if (r10 == null) goto L21;
        r10.showError();
        return;
    L21:
        return;
    }

    private final void MO(int r6, com.yy.hiyo.channel.component.setting.data.i r7) {
        com.yy.hiyo.channel.component.setting.manager.f r0 = this.b;
        if (r0 == null) goto L44;
        boolean r2 = false;
        if (r0.p().contains(r7) == false) goto L17;
        com.yy.hiyo.channel.component.setting.manager.f r1 = this.b;
        if (r1 == null) goto L9;
        r1.r(r7);
    L9:
        ViewMemberListWindow r8 = this.a;
        if (r8 == null) goto L14;
        z3 r9 = r8.getPage();
        if (r9 == null) goto L14;
        r9.Kc(r6, false);
    L14:
        int r10 = this.i - 1;
    L15:
        this.i = r10;
        ViewMemberListWindow r11 = this.a;
        if (r11 == null) goto L36;
        z3 r12 = r11.getPage();
        if (r12 == null) goto L36;
        if (r12.getMode() != 1) goto L36;
        r2 = true;
    L36:
        if (r2 == false) goto L38;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.n3("2", String.valueOf(this.i));
    L38:
        ViewMemberListWindow r13 = this.a;
        if (r13 == null) goto L45;
        z3 r14 = r13.getPage();
        if (r14 == null) goto L46;
        r14.Tc(r0.p().size());
        return;
    L46:
        return;
    L45:
        return;
    L17:
        if (this.i < 100) goto L20;
        ToastUtils.l(this.mContext, R.string.tips_selected_max);
        return;
    L20:
        com.yy.hiyo.channel.component.setting.manager.f r3 = this.b;
        if (r3 == null) goto L23;
        r3.h(r7);
    L23:
        ViewMemberListWindow r15 = this.a;
        if (r15 == null) goto L28;
        z3 r16 = r15.getPage();
        if (r16 == null) goto L28;
        r16.Kc(r6, true);
    L28:
        r10 = this.i + 1;
        goto L15
    }

    private final void NO() {
        ViewMemberListWindow r0 = this.a;
        boolean r2 = false;
        if (r0 == null) goto L9;
        z3 r1 = r0.getPage();
        if (r1 == null) goto L9;
        if (r1.getMode() != 1) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L16;
        OO();
        this.i = 0;
        ViewMemberListWindow r4 = this.a;
        if (r4 == null) goto L36;
        z3 r5 = r4.getPage();
        if (r5 == null) goto L37;
        r5.pc(0);
        return;
    L37:
        return;
    L36:
        return;
    L16:
        ViewMemberListWindow r6 = this.a;
        if (r6 == null) goto L23;
        z3 r7 = r6.getPage();
        if (r7 == null) goto L23;
        if (r7.v3() != true) goto L23;
        r2 = true;
    L23:
        if (r2 == false) goto L34;
        ViewMemberListWindow r8 = this.a;
        if (r8 == null) goto L29;
        z3 r9 = r8.getPage();
        if (r9 == null) goto L29;
        r9.mc();
    L29:
        com.yy.hiyo.channel.component.setting.manager.f r10 = this.b;
        if (r10 == null) goto L39;
        List<com.yy.hiyo.channel.component.setting.data.i> r11 = r10.p();
        if (r11 == null) goto L40;
        r11.clear();
        return;
    L40:
        return;
    L39:
        return;
    L34:
        this.mWindowMgr.p(true, this.a);
        return;
    L9:
        r3 = false;
        goto L10
    }

    private final void OO() {
        if (this.h == true) goto L19;
        this.h = true;
        com.yy.hiyo.channel.component.setting.manager.f r0 = this.b;
        if (r0 == null) goto L7;
        r0.s();
    L7:
        ChannelRoleListManager r1 = this.c;
        if (r1 == null) goto L10;
        r1.g();
    L10:
        ViewMemberListWindow r2 = this.a;
        if (r2 == null) goto L15;
        z3 r3 = r2.getPage();
        if (r3 == null) goto L15;
        r3.uc();
    L15:
        Runnable r4 = this.l;
        if (r4 == null) goto L20;
        r4.run();
        return;
    L20:
        return;
    }

    private final void QO(int r18, com.yy.hiyo.channel.component.setting.data.i r19, boolean r20, com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> r21, boolean r22, String r23) {
        UserInfoKS r2 = r19.c().c();
        if (r2 == null) goto L8;
        GroupSettingViewModel r8 = this.d;
        if (r8 == null) goto L9;
        Context r9 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r9, "mContext");
        long r10 = r2.uid;
        String r13 = x0.k(R.string.tips_set_failed);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.tips_set_failed)");
        r8.T(r9, r10, r18, r13, r20, new f(this, r2, r21, r19, r18, r22), r23);
        return;
    L9:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void RO(ChannelMemberListController r7, int r8, com.yy.hiyo.channel.component.setting.data.i r9, boolean r10, com.yy.appbase.callback.b r11, boolean r12, String r13, int r14, Object r15) {
        if ((r14 & 8) == 0) goto L5;
        r11 = null;
    L5:
        com.yy.appbase.callback.b r4 = r11;
        if ((r14 & 16) == 0) goto L8;
        boolean r5 = true;
    L10:
        if ((r14 & 32) == 0) goto L12;
        r13 = "0";
    L12:
        r7.QO(r8, r9, r10, r4, r5, r13);
        return;
    L8:
        r5 = r12;
        goto L10
    }

    private final void SO(int r6, int r7, com.yy.hiyo.channel.component.setting.data.i r8) {
        boolean r0 = false;
        if (r7 != 1) goto L5;
        ChannelUser r2 = r8.c().a();
        if (r2 != null) goto L15;
    L17:
        if (r0 == false) goto L19;
        int r1 = R.string.short_tips_channel_delete_master_and_member;
    L20:
        String r3 = x0.k(r1);
    L21:
        com.yy.appbase.ui.dialog.f0 r9 = com.yy.appbase.ui.dialog.f0.b().e(r3).c(true).g(true).d(new g(r7, this, r6, r8)).a();
        this.mDialogLinkManager.x(r9);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.z2("3");
        return;
    L19:
        r1 = R.string.hint_channel_remove_role_confirm_new;
        goto L20
    L15:
        if (r2.roleType != 10) goto L17;
        r0 = true;
        goto L17
    L5:
        if (r7 == 5) goto L7;
        r3 = "";
        goto L21
    L7:
        String r4 = x0.k(R.string.tips_ensure_remove_master_role);
        Object[] r5 = new Object[1];
        UserInfoKS r10 = r8.c().c();
        if (r10 == null) goto L10;
        String r11 = r10.nick;
    L11:
        r5[0] = r11;
        r3 = p1.p(r4, r5);
        goto L21
    L10:
        r11 = null;
        goto L11
    }

    private final void TO(final int r5, View r6, com.yy.hiyo.channel.component.setting.data.i r7) {
        ViewMemberListWindow r0 = this.a;
        if (r0 == null) goto L9;
        z3 r1 = r0.getPage();
        if (r1 == null) goto L9;
        if (r1.v3() == false) goto L9;
        return;
    L9:
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        PopupWindow r3 = new PopupWindow(new com.yy.hiyo.channel.component.setting.widget.j(r2, r7, new ChannelMemberListController$showOperateView$2(this, r5)), -2, -2, true);
        r3.setTouchable(true);
        r3.setOutsideTouchable(true);
        r3.showAsDropDown(r6, w0.d(136.0f), w0.d(-60.0f));
        this.g = r3;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.A0();
    }

    public static /* synthetic */ void tO(ChannelMemberListController r0) {
        LO(r0);
    }

    public static final /* synthetic */ void uO(ChannelMemberListController r0, int r1, com.yy.hiyo.channel.component.setting.data.i r2) {
        r0.IO(r1, r2);
    }

    public static final /* synthetic */ void vO(ChannelMemberListController r0, int r1, com.yy.hiyo.channel.component.setting.data.i r2) {
        r0.JO(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.manager.f wO(ChannelMemberListController r0) {
        return r0.b;
    }

    public static final /* synthetic */ PopupWindow xO(ChannelMemberListController r0) {
        return r0.g;
    }

    public static final /* synthetic */ String yO(ChannelMemberListController r0) {
        return r0.f;
    }

    public static final /* synthetic */ Context zO(ChannelMemberListController r0) {
        return r0.mContext;
    }

    public final void PO(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        if (r4.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        OO();
        return;
    L9:
        com.yy.hiyo.channel.component.setting.manager.f r1 = this.b;
        if (r1 == null) goto L13;
        this.h = false;
        r1.n(r4, this.a, 9);
        return;
    L13:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        if (r6 == null) goto L5;
        Integer r0 = Integer.valueOf(r6.what);
    L6:
        int r1 = com.yy.appbase.a.d.C;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() != r1) goto L32;
        Object r2 = r6.obj;
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlin.String");
        String r3 = (String) r2;
        this.f = r3;
        ViewMemberListWindow r4 = this.a;
        if (r4 == null) goto L14;
        this.mWindowMgr.p(false, r4);
    L14:
        Context r5 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r5, "mContext");
        this.a = new ViewMemberListWindow(r5, this, new d(this, r3));
        this.b = new com.yy.hiyo.channel.component.setting.manager.f(r3);
        this.d = new GroupSettingViewModel(r3);
        ViewMemberListWindow r7 = this.a;
        if (r7 == null) goto L23;
        z3 r8 = r7.getPage();
        if (r8 == null) goto L23;
        String r9 = x0.k(R.string.title_channel_member);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.title_channel_member)");
        r8.setLeftTitle(r9);
        GroupSettingViewModel r10 = this.d;
        if (r10 == null) goto L23;
        if (r10.B() < 10) goto L23;
        String r11 = x0.k(R.string.title_channel_delete);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.title_channel_delete)");
        r8.setRightBtn(r11);
    L23:
        KO(r6.what);
        Runnable r12 = this.l;
        if (r12 == null) goto L26;
        r12.run();
    L26:
        this.mWindowMgr.r(this.a, true);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.G2();
        com.yy.hiyo.channel.base.l r13 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r13 == null) goto L33;
        com.yy.hiyo.channel.base.service.j r14 = r13.tm(r3);
        if (r14 == null) goto L34;
        com.yy.base.logger.m.l("ChannelMemberListController", "channelMemberService addListener", new Object[0]);
        r14.r3().i1(this.k);
        return;
    L34:
        return;
    L33:
        return;
    L32:
        return;
    L5:
        r0 = null;
        goto L6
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
        if (this.f.length() <= 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L26;
        Object r5 = r4.b;
        if ((r5 instanceof String) == false) goto L20;
        r0 = (String) r5;
    L20:
        if (Intrinsics.c(r0, this.f) == false) goto L27;
        ViewMemberListWindow r6 = this.a;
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

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        NO();
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r5) {
        super.onWindowDetach(r5);
        com.yy.hiyo.channel.base.l r6 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r6 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r7 = r6.tm(this.f);
        if (r7 == null) goto L7;
        com.yy.base.logger.m.l("ChannelMemberListController", "channelMemberService removeListener", new Object[0]);
        r7.r3().P1(this.k);
    L7:
        PopupWindow r8 = this.g;
        if (r8 == null) goto L10;
        r8.dismiss();
    L10:
        this.j = 0;
        ViewMemberListWindow r9 = this.a;
        if (r9 == null) goto L15;
        z3 r10 = r9.getPage();
        if (r10 == null) goto L15;
        r10.uc();
    L15:
        this.a = null;
        com.yy.hiyo.channel.component.setting.manager.f r0 = this.b;
        if (r0 == null) goto L20;
        List<com.yy.hiyo.channel.component.setting.data.i> r1 = r0.p();
        if (r1 == null) goto L20;
        r1.clear();
    L20:
        this.b = null;
    }
}
