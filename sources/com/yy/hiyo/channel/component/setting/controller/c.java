package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import com.yy.hiyo.channel.component.setting.manager.ChannelRoleListManager;
import com.yy.hiyo.channel.component.setting.page.z3;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.AddChannelMasterListWindow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends com.yy.framework.core.l {

    @NotNull
    public static final a j = null;

    @Nullable
    private AddChannelMasterListWindow a;
    private GroupSettingViewModel b;

    @Nullable
    private ChannelRoleListManager c;

    @Nullable
    private com.yy.hiyo.channel.component.setting.manager.a d;

    @NotNull
    private String f;

    @NotNull
    private String g;
    private boolean h;
    private int i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.component.setting.callback.s {
        final /* synthetic */ c a;
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> b;

        b(c r1, com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void B9() {
            com.yy.hiyo.channel.component.setting.callback.s.a.l(this);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public boolean J() {
            return com.yy.hiyo.channel.component.setting.callback.s.a.c(this);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        @NotNull
        public List<com.yy.hiyo.channel.component.setting.data.i> Nw() {
            return com.yy.hiyo.channel.component.setting.callback.s.a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void R(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.a.EO(r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void X() {
            AddChannelMasterListWindow r0 = c.zO(this.a);
            if (r0 == null) goto L12;
            z3 r1 = r0.getPage();
            if (r1 == null) goto L13;
            boolean r2 = r1.v3();
            com.yy.hiyo.channel.cbase.channelhiido.a r3 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            if (r2 == false) goto L9;
            String r4 = "2";
        L10:
            r3.a(r4);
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
        public boolean d1(@Nullable Long r1) {
            return com.yy.hiyo.channel.component.setting.callback.s.a.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void dc(int r1, @NotNull IGroupItem<?> r2, @NotNull View r3) {
            com.yy.hiyo.channel.component.setting.callback.s.a.j(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        /* JADX INFO: renamed from: do */
        public void mo758do(int r1, @NotNull com.yy.hiyo.channel.component.setting.data.i r2, boolean r3) {
            com.yy.hiyo.channel.component.setting.callback.s.a.e(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        @Nullable
        public DefaultWindow getCurWindow() {
            return c.zO(this.a);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public int getMyRole() {
            return com.yy.hiyo.channel.component.setting.callback.s.a.b(this);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void h8(int r9, @NotNull IGroupItem<?> r10) {
            Intrinsics.checkNotNullParameter(r10, "item");
            AddChannelMasterListWindow r11 = c.zO(this.a);
            boolean r0 = true;
            if (r11 == null) goto L9;
            z3 r12 = r11.getPage();
            if (r12 == null) goto L9;
            if (r12.getMode() != 1) goto L9;
        L10:
            if (r0 == false) goto L13;
            com.yy.hiyo.channel.cbase.channelhiido.a.a.b();
        L13:
            if ((r10 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L15;
            com.yy.hiyo.channel.component.setting.data.i r13 = (com.yy.hiyo.channel.component.setting.data.i) r10;
        L16:
            com.yy.hiyo.channel.component.setting.data.i r2 = r13;
            if (r2 == null) goto L20;
            c.HO(this.a, 10, r2, true, this.b, null, 16, null);
            return;
        L20:
            return;
        L15:
            r13 = null;
        L9:
            r0 = false;
            goto L10
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void ls(long r1, int r3) {
            com.yy.hiyo.channel.component.setting.callback.s.a.g(this, r1, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void onBack() {
            AddChannelMasterListWindow r0 = c.zO(this.a);
            if (r0 == null) goto L9;
            z3 r1 = r0.getPage();
            if (r1 == null) goto L9;
            if (r1.getMode() != 1) goto L9;
            boolean r2 = true;
        L10:
            if (r2 == false) goto L16;
            AddChannelMasterListWindow r3 = c.zO(this.a);
            if (r3 == null) goto L18;
            z3 r4 = r3.getPage();
            if (r4 == null) goto L19;
            r4.pc(0);
            return;
        L19:
            return;
        L18:
            return;
        L16:
            c.yO(this.a).p(true, c.zO(this.a));
            return;
        L9:
            r2 = false;
            goto L10
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void qo(boolean r1) {
            com.yy.hiyo.channel.component.setting.callback.s.a.f(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void t1() {
            ChannelRoleListManager r0 = c.AO(this.a);
            if (r0 == null) goto L6;
            r0.d(5, c.wO(this.a), c.zO(this.a));
            return;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void tM() {
            com.yy.hiyo.channel.component.setting.callback.s.a.h(this);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.controller.c$c, reason: collision with other inner class name */
    public static final class C1350c implements com.yy.hiyo.channel.component.setting.callback.s {
        final /* synthetic */ c a;
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> b;

        C1350c(c r1, com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void B9() {
            com.yy.hiyo.channel.component.setting.callback.s.a.l(this);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public boolean J() {
            return com.yy.hiyo.channel.component.setting.callback.s.a.c(this);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        @NotNull
        public List<com.yy.hiyo.channel.component.setting.data.i> Nw() {
            return com.yy.hiyo.channel.component.setting.callback.s.a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void R(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.a.EO(r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void X() {
            AddChannelMasterListWindow r0 = c.zO(this.a);
            if (r0 == null) goto L12;
            z3 r1 = r0.getPage();
            if (r1 == null) goto L13;
            boolean r2 = r1.v3();
            com.yy.hiyo.channel.cbase.channelhiido.a r3 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            if (r2 == false) goto L9;
            String r4 = "2";
        L10:
            r3.a(r4);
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
        public boolean d1(@Nullable Long r1) {
            return com.yy.hiyo.channel.component.setting.callback.s.a.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void dc(int r1, @NotNull IGroupItem<?> r2, @NotNull View r3) {
            com.yy.hiyo.channel.component.setting.callback.s.a.j(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        /* JADX INFO: renamed from: do */
        public void mo758do(int r1, @NotNull com.yy.hiyo.channel.component.setting.data.i r2, boolean r3) {
            com.yy.hiyo.channel.component.setting.callback.s.a.e(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        @Nullable
        public DefaultWindow getCurWindow() {
            return c.zO(this.a);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public int getMyRole() {
            return com.yy.hiyo.channel.component.setting.callback.s.a.b(this);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void h8(int r9, @NotNull IGroupItem<?> r10) {
            Intrinsics.checkNotNullParameter(r10, "item");
            AddChannelMasterListWindow r11 = c.zO(this.a);
            boolean r0 = true;
            if (r11 == null) goto L9;
            z3 r12 = r11.getPage();
            if (r12 == null) goto L9;
            if (r12.getMode() != 1) goto L9;
        L10:
            if (r0 == false) goto L13;
            com.yy.hiyo.channel.cbase.channelhiido.a.a.b();
        L13:
            if ((r10 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L15;
            com.yy.hiyo.channel.component.setting.data.i r13 = (com.yy.hiyo.channel.component.setting.data.i) r10;
        L16:
            com.yy.hiyo.channel.component.setting.data.i r2 = r13;
            if (r2 == null) goto L20;
            c.HO(this.a, 10, r2, true, this.b, null, 16, null);
            return;
        L20:
            return;
        L15:
            r13 = null;
        L9:
            r0 = false;
            goto L10
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void ls(long r1, int r3) {
            com.yy.hiyo.channel.component.setting.callback.s.a.g(this, r1, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void onBack() {
            AddChannelMasterListWindow r0 = c.zO(this.a);
            if (r0 == null) goto L9;
            z3 r1 = r0.getPage();
            if (r1 == null) goto L9;
            if (r1.getMode() != 1) goto L9;
            boolean r2 = true;
        L10:
            if (r2 == false) goto L16;
            AddChannelMasterListWindow r3 = c.zO(this.a);
            if (r3 == null) goto L18;
            z3 r4 = r3.getPage();
            if (r4 == null) goto L19;
            r4.pc(0);
            return;
        L19:
            return;
        L18:
            return;
        L16:
            c.yO(this.a).p(true, c.zO(this.a));
            return;
        L9:
            r2 = false;
            goto L10
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void qo(boolean r1) {
            com.yy.hiyo.channel.component.setting.callback.s.a.f(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void t1() {
            c r0 = this.a;
            c.vO(r0, c.BO(r0), true);
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.s
        public void tM() {
            com.yy.hiyo.channel.component.setting.callback.s.a.h(this);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.base.callback.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ c a;

        d(c r1) {
            this.a = r1;
        }

        public void a(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r10) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
            if ((!r10.isEmpty()) == false) goto L20;
            ArrayList r0 = new ArrayList();
            Iterator<T> r11 = r10.iterator();
        L6:
            if (r11.hasNext() == false) goto L15;
            com.yy.hiyo.channel.component.setting.data.i r3 = (com.yy.hiyo.channel.component.setting.data.i) r11.next();
            ChannelUser r4 = r3.c().a();
            if (r4 != null) goto L10;
        L12:
            boolean r5 = false;
        L13:
            if (r5 == true) goto L6;
            r0.add(r3);
            goto L6
        L10:
            if (r4.uid != com.yy.appbase.account.b.n()) goto L12;
            r5 = true;
            goto L13
        L15:
            AddChannelMasterListWindow r12 = c.zO(this.a);
            if (r12 == null) goto L20;
            z3 r13 = r12.getPage();
            if (r13 == null) goto L20;
            z3.Jc(r13, r0, 0, 2, null);
        L20:
            c r14 = this.a;
            c.vO(r14, c.BO(r14), false);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1) {
            a(r1);
        }
    }

    public static final class e implements com.yy.base.callback.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ c a;

        e(c r1) {
            this.a = r1;
        }

        public void a(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            if ((!r5.isEmpty()) == false) goto L9;
            AddChannelMasterListWindow r0 = c.zO(this.a);
            if (r0 == null) goto L9;
            z3 r1 = r0.getPage();
            if (r1 == null) goto L9;
            z3.Jc(r1, r5, 0, 2, null);
        L9:
            c r6 = this.a;
            c.vO(r6, c.BO(r6), false);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1) {
            a(r1);
        }
    }

    public static final class f implements GroupSettingViewModel.b {
        final /* synthetic */ c a;
        final /* synthetic */ UserInfoKS b;
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> c;
        final /* synthetic */ com.yy.hiyo.channel.component.setting.data.i d;
        final /* synthetic */ int e;

        f(c r1, UserInfoKS r2, com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> r3, com.yy.hiyo.channel.component.setting.data.i r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void b(long r1, @Nullable String r3) {
            GroupSettingViewModel.b.a.a(this, r1, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void d(@Nullable String r6, long r7, boolean r9) {
            if (r9 == true) goto L11;
            ToastUtils.q(c.xO(this.a), x0.l(R.string.tips_set_role_success, new Object[]{this.b.nick}), 0);
            com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> r10 = this.c;
            if (r10 == null) goto L6;
            r10.O1(com.yy.hiyo.channel.component.setting.data.i.g.a(this.d, this.e), new Object[0]);
        L6:
            c.yO(this.a).p(true, c.zO(this.a));
            com.yy.hiyo.channel.cbase.channelhiido.c r11 = com.yy.hiyo.channel.cbase.channelhiido.c.a;
            if (r6 != null) goto L9;
            r6 = "";
        L9:
            r11.B(r6, r7);
            return;
        }
    }

    static {
        j = new a(null);
    }

    public c(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.f = "";
        this.g = "";
        this.i = 1;
    }

    public static final /* synthetic */ ChannelRoleListManager AO(c r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.manager.a BO(c r0) {
        return r0.d;
    }

    private final void CO(com.yy.hiyo.channel.component.setting.manager.a r2, final boolean r3) {
        if (r2 == null) goto L5;
        r2.i(new com.yy.hiyo.channel.component.setting.controller.a(r3, this));
        return;
    }

    private static final void DO(boolean r4, c r5, List r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r6.isEmpty() == false) goto L31;
        if (r4 == true) goto L26;
        AddChannelMasterListWindow r7 = r5.a;
        if (r7 == null) goto L12;
        z3 r8 = r7.getPage();
        if (r8 == null) goto L12;
        if (r8.getItemCount() != 0) goto L12;
        boolean r9 = true;
    L13:
        if (r9 == false) goto L26;
        GroupSettingViewModel r10 = r5.b;
        if (r10 != null) goto L18;
        Intrinsics.x("settingViewModel");
        r10 = null;
    L18:
        if (Intrinsics.c(r10.H(), Boolean.TRUE) == false) goto L20;
        int r11 = R.string.title_no_channel_member;
    L21:
        String r12 = x0.k(r11);
        AddChannelMasterListWindow r13 = r5.a;
        if (r13 == null) goto L37;
        z3 r14 = r13.getPage();
        if (r14 == null) goto L38;
        z3.Sc(r14, r12, 0, 2, null);
        return;
    L38:
        return;
    L37:
        return;
    L20:
        r11 = R.string.tips_no_online_members;
    L12:
        r9 = false;
    L26:
        AddChannelMasterListWindow r15 = r5.a;
        if (r15 == null) goto L40;
        z3 r16 = r15.getPage();
        if (r16 == null) goto L41;
        r16.xc();
        return;
    L41:
        return;
    L40:
        return;
    L31:
        AddChannelMasterListWindow r17 = r5.a;
        if (r17 == null) goto L43;
        z3 r18 = r17.getPage();
        if (r18 == null) goto L44;
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        z3.Cc(r18, r6, 0, 2, null);
        return;
    L44:
        return;
    }

    private static final void FO(c r4, List r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        AddChannelMasterListWindow r0 = r4.a;
        if (r0 == null) goto L8;
        z3 r1 = r0.getPage();
        if (r1 == null) goto L8;
        r1.hideNoData();
    L8:
        if (r5.isEmpty() == false) goto L19;
        AddChannelMasterListWindow r6 = r4.a;
        if (r6 == null) goto L14;
        z3 r7 = r6.getPage();
        if (r7 == null) goto L14;
        r7.uc();
    L14:
        AddChannelMasterListWindow r8 = r4.a;
        if (r8 == null) goto L30;
        z3 r9 = r8.getPage();
        if (r9 == null) goto L31;
        r9.Oc(x0.k(R.string.no_search_result), 0);
        return;
    L31:
        return;
    L30:
        return;
    L19:
        AddChannelMasterListWindow r2 = r4.a;
        if (r2 == null) goto L24;
        z3 r3 = r2.getPage();
        if (r3 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        z3.Jc(r3, r5, 0, 2, null);
    L24:
        AddChannelMasterListWindow r10 = r4.a;
        if (r10 == null) goto L33;
        z3 r11 = r10.getPage();
        if (r11 == null) goto L34;
        r11.xc();
        return;
    L34:
        return;
    }

    private final void GO(int r17, com.yy.hiyo.channel.component.setting.data.i r18, boolean r19, com.yy.appbase.callback.b<com.yy.hiyo.channel.component.setting.data.i> r20, String r21) {
        UserInfoKS r2 = r18.c().c();
        if (r2 == null) goto L9;
        GroupSettingViewModel r0 = this.b;
        if (r0 != null) goto L7;
        Intrinsics.x("settingViewModel");
        r0 = null;
    L7:
        Context r8 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r8, "mContext");
        long r9 = r2.uid;
        String r12 = x0.k(R.string.tips_set_failed);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.tips_set_failed)");
        r0.T(r8, r9, r17, r12, r19, new f(this, r2, r20, r18, r17), r21);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void HO(c r6, int r7, com.yy.hiyo.channel.component.setting.data.i r8, boolean r9, com.yy.appbase.callback.b r10, String r11, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        r10 = null;
    L5:
        com.yy.appbase.callback.b r4 = r10;
        if ((r12 & 16) == 0) goto L8;
        r11 = "0";
    L8:
        r6.GO(r7, r8, r9, r4, r11);
    }

    private final void resetData() {
        AddChannelMasterListWindow r0 = this.a;
        if (r0 == null) goto L7;
        z3 r1 = r0.getPage();
        if (r1 == null) goto L7;
        r1.uc();
    L7:
        AddChannelMasterListWindow r2 = this.a;
        if (r2 == null) goto L13;
        z3 r3 = r2.getPage();
        if (r3 == null) goto L13;
        r3.hideNoData();
    L13:
        if (this.h == false) goto L20;
        com.yy.hiyo.channel.component.setting.manager.a r4 = this.d;
        if (r4 == null) goto L17;
        r4.l();
    L17:
        com.yy.hiyo.channel.component.setting.manager.a r5 = this.d;
        if (r5 == null) goto L27;
        r5.j(new e(this));
        return;
    L27:
        return;
    L20:
        ChannelRoleListManager r6 = this.c;
        if (r6 == null) goto L23;
        r6.g();
    L23:
        ChannelRoleListManager r7 = this.c;
        if (r7 == null) goto L29;
        r7.d(5, this.i, this.a);
        return;
    }

    public static /* synthetic */ void tO(c r0, List r1) {
        FO(r0, r1);
    }

    public static /* synthetic */ void uO(boolean r0, c r1, List r2) {
        DO(r0, r1, r2);
    }

    public static final /* synthetic */ void vO(c r0, com.yy.hiyo.channel.component.setting.manager.a r1, boolean r2) {
        r0.CO(r1, r2);
    }

    public static final /* synthetic */ int wO(c r0) {
        return r0.i;
    }

    public static final /* synthetic */ Context xO(c r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f yO(c r0) {
        return r0.mWindowMgr;
    }

    public static final /* synthetic */ AddChannelMasterListWindow zO(c r0) {
        return r0.a;
    }

    public final void EO(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        if (r4.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        resetData();
        return;
    L10:
        if (this.h == false) goto L14;
        com.yy.hiyo.channel.component.setting.manager.a r1 = this.d;
        if (r1 == null) goto L18;
        r1.m(r4, new com.yy.hiyo.channel.component.setting.controller.b(this));
        return;
    L18:
        return;
    L14:
        ChannelRoleListManager r2 = this.c;
        if (r2 == null) goto L20;
        r2.e(5, this.a, r4);
        return;
    L20:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r11) {
        super.handleMessage(r11);
        GroupSettingViewModel r0 = null;
        com.yy.appbase.callback.b r1 = null;
        if (r11 == null) goto L5;
        Integer r2 = Integer.valueOf(r11.what);
    L6:
        int r3 = com.yy.appbase.a.d.O;
        String r7 = "";
        if (r2 != null) goto L10;
    L30:
        int r4 = com.yy.appbase.a.d.g0;
        if (r2 != null) goto L34;
        return;
    L34:
        if (r2.intValue() != r4) goto L82;
        this.h = true;
        Bundle r5 = r11.getData();
        if (r5 == null) goto L38;
        String r6 = r5.getString("parentChannelId");
    L39:
        if (r6 != null) goto L41;
        r6 = "";
    L41:
        this.g = r6;
        Bundle r8 = r11.getData();
        if (r8 == null) goto L44;
        String r9 = r8.getString("currentChannelId");
    L45:
        if (r9 == null) goto L48;
        r7 = r9;
    L48:
        this.f = r7;
        Bundle r10 = r11.getData();
        if (r10 == null) goto L51;
        boolean r12 = r10.getBoolean("isGroupParty");
    L52:
        Object r13 = r11.obj;
        if ((r13 instanceof com.yy.appbase.callback.b) == false) goto L55;
        com.yy.appbase.callback.b r14 = (com.yy.appbase.callback.b) r13;
    L56:
        this.d = new com.yy.hiyo.channel.component.setting.manager.a(this.f, this.g, r12);
        this.b = new GroupSettingViewModel(this.f);
        Context r15 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r15, "mContext");
        AddChannelMasterListWindow r16 = new AddChannelMasterListWindow(r15, this, new C1350c(this, r14));
        this.a = r16;
        z3 r17 = r16.getPage();
        if (r17 == null) goto L59;
        String r18 = x0.k(R.string.title_channel_add_new_master);
        Intrinsics.checkNotNullExpressionValue(r18, "getString(R.string\n     …e_channel_add_new_master)");
        r17.setLeftTitle(r18);
    L59:
        GroupSettingViewModel r19 = this.b;
        if (r19 != null) goto L62;
        Intrinsics.x("settingViewModel");
    L64:
        if (Intrinsics.c(r0.H(), Boolean.TRUE) == false) goto L70;
        AddChannelMasterListWindow r110 = this.a;
        if (r110 == null) goto L76;
        z3 r111 = r110.getPage();
        if (r111 == null) goto L76;
        String r20 = x0.k(R.string.tip_search_member);
        String r21 = "getString(R.string\n     …      .tip_search_member)";
    L75:
        Intrinsics.checkNotNullExpressionValue(r20, r21);
        r111.setSearchTip(r20);
    L76:
        this.mWindowMgr.r(this.a, true);
        com.yy.hiyo.channel.component.setting.manager.a r112 = this.d;
        if (r112 == null) goto L83;
        r112.j(new d(this));
        return;
    L83:
        return;
    L70:
        AddChannelMasterListWindow r113 = this.a;
        if (r113 == null) goto L76;
        r111 = r113.getPage();
        if (r111 == null) goto L76;
        r20 = x0.k(R.string.tips_tip_search_online_member);
        r21 = "getString(R.string\n     …tip_search_online_member)";
        goto L75
    L62:
        r0 = r19;
        goto L64
    L55:
        r14 = null;
        goto L56
    L51:
        r12 = false;
        goto L52
    L44:
        r9 = null;
        goto L45
    L38:
        r6 = null;
        goto L39
    L82:
        return;
    L10:
        if (r2.intValue() != r3) goto L30;
        Bundle r22 = r11.getData();
        if (r22 == null) goto L17;
        String r23 = r22.getString("currentChannelId");
        if (r23 == null) goto L17;
        r7 = r23;
    L17:
        this.f = r7;
        Bundle r24 = r11.getData();
        if (r24 == null) goto L20;
        int r25 = r24.getInt("openFromWhere");
    L21:
        this.i = r25;
        Object r114 = r11.obj;
        if ((r114 instanceof com.yy.appbase.callback.b) == false) goto L24;
        r1 = (com.yy.appbase.callback.b) r114;
    L24:
        this.c = new ChannelRoleListManager(r7);
        this.b = new GroupSettingViewModel(r7);
        Context r26 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r26, "mContext");
        AddChannelMasterListWindow r115 = new AddChannelMasterListWindow(r26, this, new b(this, r1));
        this.a = r115;
        z3 r116 = r115.getPage();
        if (r116 == null) goto L27;
        String r27 = x0.k(R.string.title_channel_add_new_master);
        Intrinsics.checkNotNullExpressionValue(r27, "getString(R.string\n     …e_channel_add_new_master)");
        r116.setLeftTitle(r27);
    L27:
        this.mWindowMgr.r(this.a, true);
        ChannelRoleListManager r117 = this.c;
        if (r117 == null) goto L80;
        r117.d(5, this.i, this.a);
        return;
    L80:
        return;
    L20:
        r25 = 1;
        goto L21
    L5:
        r2 = null;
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
        if (kotlin.text.h.C(this.f) == false) goto L23;
        Object r5 = r4.b;
        if ((r5 instanceof String) == false) goto L17;
        r0 = (String) r5;
    L17:
        if (Intrinsics.c(r0, this.f) == false) goto L24;
        AddChannelMasterListWindow r6 = this.a;
        if (r6 == null) goto L25;
        this.mWindowMgr.p(true, r6);
        return;
    L25:
        return;
    L24:
        return;
    L23:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.f = "";
        this.g = "";
        this.a = null;
        this.d = null;
        this.h = false;
    }
}
