package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.bussiness.discovery.JoinActionView;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.base.service.certification.CertificationItem;
import com.yy.weight.image.CircleImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoverGroupUserHolder extends BaseDiscoverHolder<com.yy.hiyo.bbs.bussiness.discovery.bean.f> {
    private final YYTextView A;
    private final YYConstraintLayout B;

    @NotNull
    private final ViewGroup y;
    private final YYFrameLayout z;

    public static final class a implements com.yy.appbase.callback.b<CertificationItem> {
        final /* synthetic */ DiscoverGroupUserHolder a;

        a(DiscoverGroupUserHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(CertificationItem r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.weight.extensions.k.E(this.a.H());
        }

        public void a(@NotNull CertificationItem r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.weight.extensions.k.Y(this.a.H());
            if (this.a.J() == false) goto L5;
            int r4 = 20;
        L6:
            com.yy.base.imageloader.g.C(this.a.H(), r2.getTagIcon(), r4, r4);
            return;
        L5:
            r4 = 27;
            goto L6
        }
    }

    public DiscoverGroupUserHolder(@NotNull ViewGroup r13, int r14) {
        Intrinsics.checkNotNullParameter(r13, "parent");
        super(r13, r14, f1.a());
        this.y = r13;
        this.z = (YYFrameLayout) this.itemView.findViewById(R.id.iconHolder);
        YYTextView r15 = (YYTextView) this.itemView.findViewById(R.id.tvOnline);
        this.A = r15;
        this.B = (YYConstraintLayout) this.itemView.findViewById(R.id.onlineContent);
        Intrinsics.checkNotNullExpressionValue(r15, "tvOnlineValue");
        com.yy.weight.extensions.k.D(r15, FontUtils.FontType.HagoNumber);
        com.yy.weight.extensions.k.Y(I());
        com.yy.weight.extensions.k.k(this.itemView, 0, new AnonymousClass1(this), 1, null);
        View r0 = A().getContentView();
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass2(this), 1, null);
    L5:
        com.yy.weight.extensions.k.k(K(), 0, new AnonymousClass3(this), 1, null);
        K().setBorderRadius(w0.d(6.0f));
        y().setBorderRadius(w0.d(6.0f));
    }

    public static final /* synthetic */ void Q(DiscoverGroupUserHolder r0, boolean r1) {
        r0.R(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void R(boolean r6) {
        String r0 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.f) getData()).j().baseInfo.gid;
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        EnterParam r2 = EnterParam.obtain(r0, 119);
        EntryInfo r3 = new EntryInfo(FirstEntType.FRIENDS, "2", "2");
        r2.joinChannel = r6;
        r2.joinMemberFrom = "73";
        r2.hideInfoPage = true;
        r2.entryInfo = r3;
        r1.obj = r2;
        v.r().v(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void U() {
        String r0 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.f) getData()).j().baseInfo.gid;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r2 = r1.tm(r0);
        if (r2 == null) goto L11;
        com.yy.hiyo.channel.base.service.certification.a r3 = r2.m3();
        if (r3 == null) goto L12;
        r3.R2(new a(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    @NotNull
    protected String D() {
        String r0 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.f) getData()).j().baseInfo.name;
        Intrinsics.checkNotNullExpressionValue(r0, "data.channel.baseInfo.name");
        return r0;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public /* bridge */ /* synthetic */ void O(com.yy.hiyo.bbs.base.bean.c r1) {
        S((com.yy.hiyo.bbs.bussiness.discovery.bean.f) r1);
    }

    public void S(@NotNull final com.yy.hiyo.bbs.bussiness.discovery.bean.f r18) {
        Intrinsics.checkNotNullParameter(r18, RemoteMessageConst.DATA);
        super.O(r18);
        com.yy.weight.extensions.k.J(F());
        View r2 = w();
        if ((r2 instanceof JoinActionView) == false) goto L5;
        JoinActionView r3 = (JoinActionView) r2;
    L6:
        int r4 = 0;
        if (r3 != null) goto L9;
        Context r5 = this.y.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "parent.context");
        JoinActionView r6 = new JoinActionView(r5, false);
        r6.setOnActionClick(new DiscoverGroupUserHolder$setData$1$1(this, r18));
        N(r6);
    L9:
        this.A.setText(String.valueOf(r18.j().dynamicInfo.onlines));
        YYConstraintLayout r7 = this.B;
        if (r18.j().dynamicInfo.onlines < 3) goto L12;
        int r8 = 0;
    L13:
        r7.setVisibility(r8);
        B().setImageResource(R.drawable.icon_bbs_member);
        com.yy.base.imageloader.g.R(K(), CommonExtensionsKt.B(r18.j().baseInfo.avatar, 75, 75, true), R.drawable.ico_default_channel_cover);
        T();
        List<String> r9 = r18.j().userAvatorList;
        if (r9 != null) goto L17;
    L31:
        U();
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r10 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        String r11 = r18.j().baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r11, "data.channel.baseInfo.channelId");
        r10.u(r11, r18.j().dynamicInfo.onlines, r18.m() + 1, DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE.getIndex(), r18.g(), 4);
        return;
    L17:
        if ((!r9.isEmpty()) == false) goto L31;
        this.z.removeAllViews();
        Iterator<T> r12 = r9.iterator();
    L20:
        if (r12.hasNext() == false) goto L31;
        Object r13 = r12.next();
        int r14 = r4 + 1;
        if (r4 >= 0) goto L24;
        r.v();
    L24:
        String r15 = (String) r13;
        if (this.z.getChildCount() >= 6) goto L30;
        Intrinsics.checkNotNullExpressionValue(r15, "userAvator");
        if ((!kotlin.text.h.C(r15)) == false) goto L30;
        CircleImageView r16 = new CircleImageView(this.z.getContext());
        this.z.addView(r16);
        r16.setBorderWidth(w0.d(2.0f));
        r16.setBorderColor(-1);
        r16.getLayoutParams().width = w0.d(28.0f);
        r16.getLayoutParams().height = w0.d(28.0f);
        ViewGroup.LayoutParams r17 = r16.getLayoutParams();
        Intrinsics.f(r17, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) r17).setMarginStart(w0.d(r4 * 23.0f));
        com.yy.base.imageloader.g.R(r16, CommonExtensionsKt.B(r15, 28, 28, true), R.drawable.icon_avatar_default_male);
    L30:
        r4 = r14;
        goto L20
    L12:
        r8 = 8;
        goto L13
    L5:
        r3 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T() {
        boolean r1 = false;
        x().setVisibility(0);
        C().setVisibility(8);
        long r2 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.f) getData()).l();
        GroupChatClassificationData r0 = ((com.yy.hiyo.bbs.bussiness.discovery.bean.f) getData()).k();
        if (r0 == null) goto L5;
        String r3 = r0.getName();
    L6:
        if (r3 != null) goto L8;
    L9:
        r1 = true;
    L10:
        if (r1 == false) goto L12;
        String r4 = String.valueOf(r2);
    L13:
        x().setText(r4);
        return;
    L12:
        r4 = r2 + " | " + r3;
        goto L13
    L8:
        if (kotlin.text.h.C(r3) == false) goto L10;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        S((com.yy.hiyo.bbs.bussiness.discovery.bean.f) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        if (f1.a() == false) goto L5;
        return R.layout.item_discover_people_group_content_new_layout;
    L5:
        return R.layout.item_discover_people_group_content_layout;
    }
}
