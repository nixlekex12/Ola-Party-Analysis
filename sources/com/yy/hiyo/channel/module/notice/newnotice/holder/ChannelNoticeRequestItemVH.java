package com.yy.hiyo.channel.module.notice.newnotice.holder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.x;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.d;
import com.yy.framework.core.v;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.databinding.i0;
import com.yy.hiyo.im.base.ChannelNoticeMessage;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelNoticeRequestItemVH extends BaseVH<ChannelNoticeMessage> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final i0 d;

    @NotNull
    private final Function2<ChannelNoticeMessage, Boolean, Unit> f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.notice.newnotice.holder.ChannelNoticeRequestItemVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1425a extends BaseItemBinder<ChannelNoticeMessage, ChannelNoticeRequestItemVH> {
            final /* synthetic */ Function2<ChannelNoticeMessage, Boolean, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1425a(Function2<? super ChannelNoticeMessage, ? super Boolean, Unit> r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected ChannelNoticeRequestItemVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                i0 r8 = i0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new ChannelNoticeRequestItemVH(r8, this.b);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = i0.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<ChannelNoticeMessage, ChannelNoticeRequestItemVH> a(@NotNull Function2<? super ChannelNoticeMessage, ? super Boolean, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "cb");
            return new C1425a(r2);
        }
    }

    static {
        g = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelNoticeRequestItemVH(@NotNull i0 r4, @NotNull Function2<? super ChannelNoticeMessage, ? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        Intrinsics.checkNotNullParameter(r5, "cb");
        YYFrameLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = r5;
    }

    private final void C(ChannelNoticeMessage r4) {
        YYTextView r0 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvNoticeStatus");
        k.Y(r0);
        Group r1 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.operateBtnGroup");
        k.E(r1);
        int r5 = r4.getStatus();
        if (r5 != 0) goto L5;
        Group r6 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.operateBtnGroup");
        k.Y(r6);
        YYTextView r7 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvNoticeStatus");
        k.E(r7);
        return;
    L5:
        if (r5 != 1) goto L7;
        YYTextView r8 = this.d.m;
        int r2 = R.string.tips_channel_notice_status_rejected;
    L14:
        r8.setText(x0.k(r2));
        return;
    L7:
        if (r5 != 2) goto L9;
        r8 = this.d.m;
        r2 = R.string.tips_channel_notice_status_agreeed;
        goto L14
    L9:
        if (r5 != 3) goto L18;
        r8 = this.d.m;
        r2 = R.string.tips_channel_notice_status_expired;
        goto L14
    }

    public static final /* synthetic */ void w(ChannelNoticeRequestItemVH r0, long r1) {
        r0.z(r1);
    }

    private final String y(long r3) {
        if (s1.u(r3, s1.k()) == false) goto L5;
        String r0 = "mon/day hour:min";
    L7:
        return s1.g(r3, r0);
    L5:
        r0 = "year/mon/day hour:min";
        goto L7
    }

    private final void z(long r3) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r3));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.h()));
        r0.setSource(18);
        v.r().d(d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r0);
    }

    public void A(@Nullable ChannelNoticeMessage r1, @Nullable List<Object> r2) {
        super.onPartialUpdate(r1, r2);
        if (r1 == null) goto L6;
        C(r1);
        return;
    }

    public void B(@NotNull final ChannelNoticeMessage r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        g.C(this.d.d, r8.getFromAvatar(), 48, 48);
        this.d.n.setText(r8.getFromNick());
        this.d.l.setText(r8.getContent());
        this.d.o.setText(y(r8.getTs() * ((long) 1000)));
        C(r8);
        k.k(this.d.i, 0, new ChannelNoticeRequestItemVH$setData$1$1(this, r8), 1, null);
        k.k(this.d.j, 0, new ChannelNoticeRequestItemVH$setData$1$2(this, r8), 1, null);
        k.k(this.d.d, 0, new ChannelNoticeRequestItemVH$setData$1$3(this, r8), 1, null);
        if (r8.getType() != 7) goto L7;
        YYFrameLayout r0 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.fromContentLayout");
        k.Y(r0);
        YYTextView r1 = this.d.k;
        String r9 = x0.l(R.string.channel_notice_req_from_invite, new Object[]{x.b(r8.getInviteNick(), 15)});
    L5:
        r1.setText(r9);
        return;
    L7:
        if (r8.getType() == 2) goto L9;
        return;
    L9:
        if (r8.getStatus() == 0) goto L11;
        return;
    L11:
        if (CommonExtensionsKt.k(r8.getReason()) == false) goto L16;
        YYFrameLayout r2 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.fromContentLayout");
        k.Y(r2);
        r1 = this.d.k;
        r9 = x0.l(R.string.tips_join_apply_reason, new Object[]{r8.getReason()});
        goto L5
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        A((ChannelNoticeMessage) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((ChannelNoticeMessage) r1);
    }

    @NotNull
    public final Function2<ChannelNoticeMessage, Boolean, Unit> x() {
        return this.f;
    }
}
