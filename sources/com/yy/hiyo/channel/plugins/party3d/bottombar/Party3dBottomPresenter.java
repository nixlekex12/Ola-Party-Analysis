package com.yy.hiyo.channel.plugins.party3d.bottombar;

import androidx.fragment.app.FragmentActivity;
import biz.UserInfo;
import com.duowan.hiyo.dress.base.bean.h;
import com.duowan.hiyo.dress.base.d;
import com.duowan.hiyo.dress.base.f;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.publicscreen.c;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.g;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.component.bottombar.InputDialog;
import com.yy.hiyo.channel.component.bottombar.virtual.BaseVirtualBottomPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.EUri;
import net.ihago.money.api.dressup.NotifyUserDressing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class Party3dBottomPresenter extends BaseVirtualBottomPresenter {

    @NotNull
    public static final a T = null;

    @Nullable
    private h R;

    @Nullable
    private f S;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements f {
        final /* synthetic */ Party3dBottomPresenter a;

        b(Party3dBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.base.f
        public void a(@NotNull EUri r5, @NotNull NotifyUserDressing r6) {
            Intrinsics.checkNotNullParameter(r5, "uri");
            Intrinsics.checkNotNullParameter(r6, "notify");
            if (r5 != EUri.URI_DRESS_GIFT) goto L10;
            long r0 = com.yy.appbase.account.b.n();
            Long r7 = r6.gift_info.receiver.uid;
            if (r7 == null) goto L10;
            if (r0 != r7.longValue()) goto L10;
        L11:
            Party3dBottomPresenter.Bj(this.a);
            return;
        L10:
            if (r6.uri == EUri.URI_USER_MOUNT) goto L11;
        }

        @Override // com.duowan.hiyo.dress.base.f
        public void b(@NotNull UserInfo r5, @NotNull UserInfo r6, @NotNull List<h> r7, boolean r8) {
            Intrinsics.checkNotNullParameter(r5, "sender");
            Intrinsics.checkNotNullParameter(r6, "receiver");
            Intrinsics.checkNotNullParameter(r7, "list");
            if (r8 == false) goto L12;
            Long r9 = r6.uid;
            long r0 = com.yy.appbase.account.b.n();
            if (r9 != null) goto L8;
        L10:
            Party3dBottomPresenter.Aj(this.a, r5, r6, r7);
            return;
        L8:
            if (r9.longValue() != r0) goto L10;
            Party3dBottomPresenter r10 = this.a;
            Party3dBottomPresenter.Dj(r10, r5, Party3dBottomPresenter.Cj(r10, r7));
            goto L10
        }
    }

    static {
        T = new a(null);
    }

    public Party3dBottomPresenter() {
    }

    public static final /* synthetic */ void Aj(Party3dBottomPresenter r0, UserInfo r1, UserInfo r2, List r3) {
        r0.Ej(r1, r2, r3);
    }

    public static final /* synthetic */ void Bj(Party3dBottomPresenter r0) {
        r0.Fj();
    }

    public static final /* synthetic */ h Cj(Party3dBottomPresenter r0, List r1) {
        return r0.Gj(r1);
    }

    public static final /* synthetic */ void Dj(Party3dBottomPresenter r0, UserInfo r1, h r2) {
        r0.Hj(r1, r2);
    }

    private final void Ej(UserInfo r6, UserInfo r7, List<h> r8) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Iterator<T> r9 = r8.iterator();
    L7:
        if (r9.hasNext() == false) goto L13;
        h r0 = (h) r9.next();
        g r1 = ((c) ServiceManagerProxy.getService(c.class)).i8();
        String r2 = r6.nick;
        Intrinsics.checkNotNullExpressionValue(r2, "sender.nick");
        String r3 = r7.nick;
        Intrinsics.checkNotNullExpressionValue(r3, "receiver.nick");
        BaseImMsg r4 = r1.o(r2, r3, r0.a().getCommodityName(), r0.a().getIcon());
        if (isDestroyed() == true) goto L7;
        j r5 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r5 == null) goto L7;
        r5.b8(r4);
        goto L7
    }

    private final void Fj() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        InputDialog r0 = vg();
        if (r0 == null) goto L9;
        r0.dismiss();
        return;
    }

    private final h Gj(List<h> r8) {
        if (r8.isEmpty() == false) goto L6;
        return null;
    L6:
        h r0 = r8.get(0);
        Iterator<T> r9 = r8.iterator();
    L8:
        if (r9.hasNext() == false) goto L13;
        h r1 = (h) r9.next();
        if (r1.b() <= r0.b()) goto L8;
        r0 = r1;
        goto L8
    L13:
        return r0;
    }

    private final void Hj(UserInfo r3, h r4) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        this.R = r4;
        if (r4 != null) goto L8;
        m.d("Party3dBottomPresenter", "showReceiveGuideAnim commodity is null", new Object[0]);
    L8:
        com.yy.hiyo.channel.component.bottombar.f r5 = xg();
        if ((r5 instanceof Party3dBottomView) == false) goto L11;
        Party3dBottomView r6 = (Party3dBottomView) r5;
    L12:
        if (r6 == null) goto L15;
        String r7 = r3.avatar;
        Intrinsics.checkNotNullExpressionValue(r7, "sender.avatar");
        r6.i4(r7);
        return;
    L15:
        return;
    L11:
        r6 = null;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Di() {
        if (getChannel().R2().yf().isCamp() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if ((r0 instanceof Party3dBottomView) == false) goto L8;
        Party3dBottomView r1 = (Party3dBottomView) r0;
    L9:
        if (r1 == null) goto L12;
        r1.setActionVisible(getChannel().T2().W8());
        return;
    L12:
        return;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.bottombar.virtual.BaseVirtualBottomPresenter, com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        this.S = new b(this);
        d r4 = (d) ServiceManagerProxy.getService(d.class);
        f r5 = this.S;
        Intrinsics.e(r5);
        r4.C1(r5);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.virtual.BaseVirtualBottomPresenter
    public void gj() {
        if (this.R == null) goto L21;
        LinkedHashMap r0 = new LinkedHashMap();
        h r1 = this.R;
        if (r1 == null) goto L11;
        CommodityItem r2 = r1.a();
        if (r2 == null) goto L11;
        com.duowan.hiyo.virtualmall.resource.a r3 = r2.getIdKey();
        if (r3 == null) goto L11;
        int r4 = r3.a();
    L12:
        r0.put("category", Integer.valueOf(r4));
        h r5 = this.R;
        if (r5 == null) goto L19;
        CommodityItem r6 = r5.a();
        if (r6 == null) goto L19;
        com.duowan.hiyo.virtualmall.resource.a r7 = r6.getIdKey();
        if (r7 == null) goto L19;
        long r8 = r7.b();
    L20:
        r0.put("dressId", Long.valueOf(r8));
        r0.put("source", 1);
        r0.put("isMeTab", Boolean.TRUE);
        getChannel().M2().I1(r0);
        this.R = null;
        return;
    L19:
        r8 = 0;
    L11:
        r4 = 0;
        goto L12
    L21:
        super.gj();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.virtual.BaseVirtualBottomPresenter
    public void ij(@NotNull YYPlaceHolderView r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        ci(new Party3dBottomView(r1));
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        Intrinsics.e(r0);
        r0.setPresenter(this);
        com.yy.hiyo.channel.component.bottombar.f r2 = xg();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.party3d.bottombar.Party3dBottomView");
        r4.c((Party3dBottomView) r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.virtual.BaseVirtualBottomPresenter
    public void oj() {
        super.oj();
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if ((r0 instanceof Party3dBottomView) == false) goto L5;
        Party3dBottomView r1 = (Party3dBottomView) r0;
    L6:
        if (r1 == null) goto L9;
        r1.f4();
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.virtual.BaseVirtualBottomPresenter, com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.S = null;
    }
}
