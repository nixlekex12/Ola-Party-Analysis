package com.yy.hiyo.channel.component.bottombar.toolsItem;

import android.os.Message;
import biz.CInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.appbase.unifyconfig.config.f2;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.component.bottombar.v2.add.share.ShareGroupPresenter;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    public static final a i = null;
    private int e;
    private boolean f;

    @Nullable
    private com.yy.hiyo.channel.plugins.family.base.c g;

    @NotNull
    private final t h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<q> {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(q r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull q r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r5, "ext");
            boolean r0 = true;
            this.a.C(1);
            if (r4.b() == false) goto L19;
            com.yy.hiyo.channel.plugins.family.base.c r6 = r4.a();
            if (r6 == null) goto L16;
            CInfo r7 = r6.a();
            if (r7 == null) goto L16;
            String r8 = r7.cid;
            if (r8 == null) goto L16;
            if (r8.length() <= 0) goto L13;
            boolean r9 = true;
        L14:
            if (r9 != true) goto L16;
            boolean r10 = true;
        L17:
            if (r10 == false) goto L19;
            this.a.C(0);
            c.v(this.a, r4.a());
            goto L19
        L13:
            r9 = false;
        L16:
            r10 = false;
        L19:
            com.yy.appbase.push.pushhiido.a<e> r11 = this.a.h();
            c r12 = this.a;
            if (r12.y() != 0) goto L22;
        L25:
            r11.onSuccess(c.t(r12, r0));
            return;
        L22:
            if (c.u(this.a) == true) goto L25;
            r0 = false;
            goto L25
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.toolsItem.c$c, reason: collision with other inner class name */
    public static final class C1268c implements x {
        C1268c() {
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            Message r0 = Message.obtain();
            com.yy.hiyo.channel.base.bean.create.a r1 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.n);
            r1.v = "hago.family";
            r0.what = com.yy.appbase.a.d.G;
            r0.obj = r1;
            v.r().v(r0);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
        }
    }

    static {
        i = new a(null);
    }

    public c() {
        this.e = -1;
        t r0 = new com.yy.hiyo.channel.component.bottombar.toolsItem.b(this);
        this.h = r0;
        z.i().p(com.yy.appbase.notify.a.x0, r0);
    }

    private final boolean A() {
        if (i().t().baseInfo.isAmongUsUser() == false) goto L5;
    L19:
        return false;
    L5:
        if (f2.d.c() == false) goto L19;
        if (i().R2().yf().mode != 14) goto L14;
        if (i().t3().S1() == false) goto L12;
        return true;
    L12:
        return false;
    L14:
        if (i().t3().O(com.yy.appbase.account.b.n()) == false) goto L17;
        return true;
    L17:
        if (i().t3().J() == false) goto L19;
        return true;
    }

    private static final void B(c r1, y r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2.a != com.yy.appbase.notify.a.x0) goto L6;
        r1.f = true;
        return;
    }

    public static /* synthetic */ void s(c r0, y r1) {
        B(r0, r1);
    }

    public static final /* synthetic */ e t(c r0, boolean r1) {
        return r0.x(r1);
    }

    public static final /* synthetic */ boolean u(c r0) {
        return r0.f;
    }

    public static final /* synthetic */ void v(c r0, com.yy.hiyo.channel.plugins.family.base.c r1) {
        r0.g = r1;
    }

    private final boolean w() {
        ((n) ServiceManagerProxy.getService(n.class)).Kj(i().getOwnerUid(), new b(this));
        return true;
    }

    private final e x(boolean r9) {
        String r0 = x0.k(R.string.title_share_family);
        e r7 = new e(this, c(), false, 4, null);
        Intrinsics.checkNotNullExpressionValue(r0, "contentTxt");
        r7.C(r0);
        r7.s(R.drawable.icon_family_share_tool);
        r7.D(i.e("#80ffffff"));
        Boolean r10 = Boolean.valueOf(r9);
        r7.b().put("share_key", r10);
        return r7;
    }

    private final void z() {
        e0 r0 = new e0();
        String r1 = x0.k(R.string.tips_go_to_create_family);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_go_to_create_family)");
        r0.q(r1);
        String r2 = x0.k(R.string.btn_channel_list_create);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.btn_channel_list_create)");
        r0.s(r2);
        String r3 = x0.k(R.string.btn_upgard_later);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.btn_upgard_later)");
        r0.o(r3);
        r0.u(false);
        r0.n(new C1268c());
        j().getDialogLinkManager().x(r0);
    }

    public final void C(int r1) {
        this.e = r1;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.SHARE_FAMILY;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull h r2, @NotNull com.yy.appbase.push.pushhiido.a<e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (A() == false) goto L15;
        int r4 = this.e;
        if (r4 != (-1)) goto L7;
        w();
        return;
    L7:
        if (r4 != 0) goto L9;
    L12:
        boolean r5 = true;
    L13:
        r3.onSuccess(x(r5));
        return;
    L9:
        if (this.f == true) goto L12;
        r5 = false;
        goto L13
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        l();
        if ((r3.b().get("share_key") instanceof Boolean) == false) goto L5;
        Object r4 = r3.b().get("share_key");
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Boolean");
        boolean r5 = ((Boolean) r4).booleanValue();
    L6:
        if (r5 == false) goto L11;
        com.yy.hiyo.channel.plugins.family.base.c r6 = this.g;
        if (r6 == null) goto L15;
        ((ShareGroupPresenter) k(ShareGroupPresenter.class)).kf(r6);
        return;
    L15:
        return;
    L11:
        if (i().t3().S1() == true) goto L13;
        ToastUtils.l(j().getContext(), R.string.tips_family_count_empty);
        return;
    L13:
        z();
        return;
    L5:
        r5 = false;
        goto L6
    }

    public final int y() {
        return this.e;
    }
}
