package com.yy.hiyo.channel.component.setting.viewmodel;

import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.component.setting.window.CategorySettingWindow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends d0 {

    @NotNull
    private final t<CategorySettingWindow.b> a;

    @NotNull
    private final t<Boolean> b;

    @Nullable
    private com.yy.hiyo.channel.base.l c;
    private int d;
    private String f;
    private boolean g;
    private int h;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.viewmodel.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1358a implements com.yy.appbase.callback.b<List<GroupChatClassificationData>> {
        final /* synthetic */ a a;

        C1358a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<GroupChatClassificationData> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.af().n(CategorySettingWindow.b.C1361b.a);
        }

        public void a(@Nullable List<GroupChatClassificationData> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (r3 == null) goto L10;
            List r5 = new ArrayList();
            Iterator<T> r6 = r3.iterator();
        L6:
            if (r6.hasNext() == false) goto L11;
            Object r0 = r6.next();
            if (((GroupChatClassificationData) r0).isFamily() == true) goto L6;
            r5.add(r0);
        L11:
            this.a.af().n(new CategorySettingWindow.b.a(r5, a.Xe(this.a)));
            return;
        L10:
            r5 = r.m();
            goto L11
        }
    }

    public static final class b implements y.i {
        final /* synthetic */ a a;
        final /* synthetic */ GroupChatClassificationData b;

        b(a r1, GroupChatClassificationData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.i
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_join_net_error);
            this.a.Ze().n(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.channel.base.service.y.i
        public void b(@Nullable String r1, int r2, int r3) {
            ToastUtils.l(com.yy.base.g.b, R.string.tips_modify_success);
            this.a.Ze().n(Boolean.FALSE);
            com.yy.hiyo.channel.component.setting.controller.d.b.a(this.b);
        }

        @Override // com.yy.hiyo.channel.base.service.y.i
        public void f(@Nullable String r3) {
            ToastUtils.q(com.yy.base.g.b, r3, 1);
            this.a.Ze().n(Boolean.FALSE);
        }
    }

    public a() {
        this.a = new t();
        this.b = new t();
        this.g = true;
    }

    public static final /* synthetic */ int Xe(a r0) {
        return r0.d;
    }

    private final com.yy.hiyo.channel.base.l Ye() {
        if (this.c != null) goto L6;
        this.c = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);
    L6:
        return this.c;
    }

    @NotNull
    public final t<Boolean> Ze() {
        return this.b;
    }

    @NotNull
    public final t<CategorySettingWindow.b> af() {
        return this.a;
    }

    public final void bf() {
        CategorySettingWindow.b r0 = this.a.f();
        CategorySettingWindow.b.c r1 = CategorySettingWindow.b.c.a;
        if (Intrinsics.c(r0, r1) == false) goto L5;
        return;
    L5:
        this.a.q(r1);
        com.yy.hiyo.channel.base.l r2 = Ye();
        if (r2 == null) goto L8;
        r2.U8(new C1358a(this));
        Unit r3 = Unit.a;
    L9:
        if (r3 != null) goto L11;
        com.yy.base.logger.m.w("CategorySettingVM", "inflateRootCategory service is null??", new Object[0]);
        this.a.n(CategorySettingWindow.b.C1361b.a);
    L11:
        this.g = true;
        return;
    L8:
        r3 = null;
        goto L9
    }

    public final void cf(int r4, @NotNull List<GroupChatClassificationData> r5) {
        Intrinsics.checkNotNullParameter(r5, "subCategoryList");
        this.a.q(new CategorySettingWindow.b.a(r5, this.d));
        this.g = false;
        this.h = r4;
    }

    public final void df(@NotNull GroupChatClassificationData r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        List<GroupChatClassificationData> r6 = r10.getSubClassification();
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        Object r4 = null;
        if (r2 == false) goto L45;
        this.b.n(Boolean.TRUE);
        com.yy.hiyo.channel.base.l r3 = Ye();
        if (r3 == null) goto L43;
        String r5 = this.f;
        if (r5 != null) goto L16;
        Intrinsics.x("groupId");
        r5 = null;
    L16:
        com.yy.hiyo.channel.base.service.j r7 = r3.tm(r5);
        if (r7 == null) goto L43;
        y r8 = r7.x();
        if (r8 == null) goto L43;
        if (this.g == false) goto L23;
        int r9 = r10.getId();
    L25:
        if (this.g == false) goto L27;
        int r11 = 0;
    L28:
        com.yy.hiyo.channel.base.l r12 = Ye();
        if (r12 == null) goto L42;
        String r13 = this.f;
        if (r13 != null) goto L33;
        Intrinsics.x("groupId");
        r13 = null;
    L33:
        com.yy.hiyo.channel.base.service.j r14 = r12.tm(r13);
        if (r14 == null) goto L42;
        y r15 = r14.x();
        if (r15 == null) goto L42;
        ChannelDetailInfo r16 = r15.a1();
        if (r16 == null) goto L42;
        ChannelInfo r17 = r16.baseInfo;
        if (r17 == null) goto L42;
        r4 = r17.source;
    L42:
        r8.b8(r9, r11, true ^ Intrinsics.c(r4, "hago.game"), new b(this, r10));
        r4 = Unit.a;
        goto L43
    L27:
        r11 = r10.getId();
        goto L28
    L23:
        r9 = this.h;
    L43:
        if (r4 != null) goto L51;
        com.yy.base.logger.m.w("CategorySettingVM", "loadOrSelect service is null??", new Object[0]);
        this.b.n(Boolean.FALSE);
        ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_join_net_error);
        return;
    L51:
        return;
    L45:
        com.yy.hiyo.channel.component.setting.controller.d.a r0 = com.yy.hiyo.channel.component.setting.controller.d.b;
        int r18 = this.d;
        String r1 = this.f;
        if (r1 != null) goto L48;
        Intrinsics.x("groupId");
        String r19 = null;
    L49:
        r0.b(new com.yy.hiyo.channel.component.setting.controller.d.b.C1351b(r18, r19, r10.getId(), r10.getName(), r6));
        return;
    L48:
        r19 = r1;
        goto L49
    L5:
        if (r6.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    public final void ef(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "groupId");
        this.f = r2;
        this.d = r3;
    }
}
