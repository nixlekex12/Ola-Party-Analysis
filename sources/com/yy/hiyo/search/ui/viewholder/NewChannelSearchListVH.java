package com.yy.hiyo.search.ui.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelJoinStatus;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.m;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NewChannelSearchListVH extends BaseVH<com.yy.appbase.recommend.bean.d> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final com.yy.hiyo.search.databinding.a d;

    @NotNull
    private final j f;

    @NotNull
    private final Drawable g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.search.ui.viewholder.NewChannelSearchListVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2310a extends BaseItemBinder<com.yy.appbase.recommend.bean.d, NewChannelSearchListVH> {
            C2310a() {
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
            protected NewChannelSearchListVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.search.databinding.a r8 = com.yy.hiyo.search.databinding.a.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…esultNewBinding::inflate)");
                return new NewChannelSearchListVH(r8);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.yy.hiyo.search.databinding.a.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.d, NewChannelSearchListVH> a() {
            return new C2310a();
        }
    }

    public static abstract class b {

        public static final class a extends b {

            @NotNull
            public static final a a = null;

            static {
                a = new a();
            }

            private a() {
                super(null);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public NewChannelSearchListVH(@NotNull com.yy.hiyo.search.databinding.a r5) {
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYConstraintLayout r0 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r5;
        this.f = k.b(NewChannelSearchListVH$searchService$2.INSTANCE);
        Drawable r1 = androidx.core.graphics.drawable.a.r(x0.e(R.drawable.bg_ffc102_corner_no_alpha)).mutate();
        Intrinsics.checkNotNullExpressionValue(r1, "wrap(\n        ResourceUt…_no_alpha)\n    ).mutate()");
        this.g = r1;
        LazyThreadSafetyMode r2 = LazyThreadSafetyMode.NONE;
        this.h = k.a(r2, NewChannelSearchListVH$joinStatusService$2.INSTANCE);
        this.i = k.a(r2, new NewChannelSearchListVH$recallType$2(this));
        Drawable r3 = androidx.core.graphics.drawable.a.r(x0.e(R.drawable.icon_group_total_people)).mutate();
        Intrinsics.checkNotNullExpressionValue(r3, "wrap(ResourceUtils.getDr…e))\n            .mutate()");
        androidx.core.graphics.drawable.a.n(r3, i.e("#FFC102"));
        r3.setBounds(0, 0, CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(10).intValue());
        r5.l.setImageDrawable(r3);
        YYTextView r4 = r5.m;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.channelSearchTotalPeopleTv");
        com.yy.weight.extensions.k.H(r4);
        YYTextView r6 = r5.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.channelSearchDistanceTv");
        com.yy.weight.extensions.k.H(r6);
        this.itemView.setOnClickListener(new com.yy.hiyo.search.ui.viewholder.a(this));
        r5.i.setOnClickListener(new com.yy.hiyo.search.ui.viewholder.b(this));
        com.yy.weight.press.d.d(this.itemView, true);
        YYTextView r7 = r5.h;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.channelSearchHotActiveTv");
        com.yy.weight.extensions.k.D(r7, FontUtils.FontType.HagoNumber);
    }

    private final m A() {
        return (m) this.h.getValue();
    }

    private final int B() {
        return ((Number) this.i.getValue()).intValue();
    }

    private final com.yy.hiyo.search.base.c C() {
        return (com.yy.hiyo.search.base.c) this.f.getValue();
    }

    private final void E(String r3, String r4, String r5, int r6) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", r3).p("room_id", r4).p("discoverd_group_source", r5).p("channel_recall_type", String.valueOf(r6)));
    }

    private final void G(com.yy.appbase.recommend.bean.d r5) {
        if (r5.getSecondType() == 0) goto L6;
        int r6 = r5.getSecondType();
    L9:
        GroupChatClassificationData r7 = ((l) ServiceManagerProxy.getService(l.class)).Lg(r6);
        if (r7 == null) goto L12;
        YYTextView r0 = this.d.b;
        androidx.core.graphics.drawable.a.n(this.g, i.e(r7.getBgColor()));
        r0.setBackground(this.g);
        r0.setTextColor(i.e(r7.getTextColor()));
        r0.setText(r7.getName());
        r0.setVisibility(0);
        return;
    L12:
        this.d.b.setVisibility(8);
        return;
    L6:
        if (r5.getFirstType() == 0) goto L8;
        r6 = r5.getFirstType();
        goto L9
    L8:
        r6 = 0;
        goto L9
    }

    private final void H(com.yy.appbase.recommend.bean.d r4) {
        YYTextView r0 = this.d.i;
        if (r4.isJoined() == false) goto L6;
        this.d.i.setSelected(true);
        int r5 = R.string.channel_more_list_page_joined;
    L9:
        r0.setText(r5);
        return;
    L6:
        if (A().fg(r4.getId()) != ChannelJoinStatus.VERIFYING) goto L8;
        this.d.i.setSelected(true);
        r5 = R.string.channel_more_list_page_verifying;
        goto L9
    L8:
        this.d.i.setSelected(false);
        r5 = R.string.channel_more_list_page_join;
        goto L9
    }

    public static /* synthetic */ void w(NewChannelSearchListVH r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void x(NewChannelSearchListVH r0, View r1) {
        y(r0, r1);
    }

    private static final void y(NewChannelSearchListVH r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        EnterParam r9 = EnterParam.obtain(r7.getData().getId(), 59);
        r9.joinChannel = false;
        r9.joinMemberFrom = "63";
        r9.entryInfo = new EntryInfo(FirstEntType.SEARCH, "4", null, 4, null);
        com.yy.hiyo.search.base.c r0 = r7.C();
        Intrinsics.checkNotNullExpressionValue(r9, "enterParam");
        r0.a4(r9);
        r7.E("channel_im_group_click", r7.getData().getId(), String.valueOf(DiscoveryChannelParams.From.HOME_SEARCG_RECOMMEND.getIndex()), r7.B());
    }

    private static final void z(NewChannelSearchListVH r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        EnterParam r9 = EnterParam.obtain(r7.getData().getId(), 59);
        r9.joinChannel = !r7.getData().isJoined();
        r9.joinMemberFrom = "63";
        r9.entryInfo = new EntryInfo(FirstEntType.SEARCH, "4", null, 4, null);
        com.yy.hiyo.search.base.c r0 = r7.C();
        Intrinsics.checkNotNullExpressionValue(r9, "enterParam");
        r0.a4(r9);
        r7.E("channel_im_group_join_click", r7.getData().getId(), String.valueOf(DiscoveryChannelParams.From.HOME_SEARCG_RECOMMEND.getIndex()), r7.B());
    }

    public void D(@Nullable com.yy.appbase.recommend.bean.d r3, @Nullable List<Object> r4) {
        super.onPartialUpdate(r3, r4);
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L16;
        if (r3 != null) goto L13;
        return;
    L13:
        if (Intrinsics.c(r4.get(0), b.a.a) == false) goto L17;
        H(r3);
        return;
    L17:
        return;
    L16:
        return;
    L5:
        if (r4.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    public void F(@NotNull com.yy.appbase.recommend.bean.d r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        com.yy.hiyo.channel.base.utils.a.a.c(r7.getChannelVersion(), r7.getChannelAvatar(), r7.getOwnerAvatar(), this.d.c);
        this.d.d.setText(r7.getName());
        long r0 = r7.getCmemberJoined();
        com.yy.hiyo.search.databinding.a r1 = this.d;
        if (r0 <= 0) goto L5;
        r1.m.setText(String.valueOf(r7.getCmemberJoined()));
        YYLinearLayout r2 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.channelSearchTotalPeople");
        com.yy.weight.extensions.k.Y(r2);
    L6:
        H(r7);
        G(r7);
        E("channel_show", r7.getId(), String.valueOf(DiscoveryChannelParams.From.HOME_SEARCG_RECOMMEND.getIndex()), B());
        return;
    L5:
        YYLinearLayout r3 = r1.k;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.channelSearchTotalPeople");
        com.yy.weight.extensions.k.E(r3);
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        D((com.yy.appbase.recommend.bean.d) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        F((com.yy.appbase.recommend.bean.d) r1);
    }
}
