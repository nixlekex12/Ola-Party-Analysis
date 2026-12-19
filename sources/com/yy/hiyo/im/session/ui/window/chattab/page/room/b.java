package com.yy.hiyo.im.session.ui.window.chattab.page.room;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import biz.ChannelCarouselType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends BaseItemBinder.ViewHolder<MyJoinChannelItem> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final View.OnClickListener b;
    private final YYTextView c;
    private final YYTextView d;
    private final YYTextView f;
    private final CircleImageView g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.ui.window.chattab.page.room.b$a$a, reason: collision with other inner class name */
        public static final class C1970a extends BaseItemBinder<MyJoinChannelItem, b> {
            final /* synthetic */ View.OnClickListener b;

            C1970a(View.OnClickListener r1) {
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
            protected b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = k(r3, r4, R.layout.item_manager_room_layout);
                Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…item_manager_room_layout)");
                return new b(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<MyJoinChannelItem, b> a(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C1970a(r2);
        }
    }

    static {
        h = new a(null);
    }

    public b(@NotNull View r2, @NotNull View.OnClickListener r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2);
        this.b = r3;
        this.c = (YYTextView) r2.findViewById(R.id.tvName);
        this.d = (YYTextView) r2.findViewById(R.id.tvId);
        this.f = (YYTextView) r2.findViewById(R.id.tvRoomType);
        this.g = (CircleImageView) r2.findViewById(R.id.ivAvatar);
        r2.setOnClickListener(new com.yy.hiyo.im.session.ui.window.chattab.page.room.a(this));
    }

    public static /* synthetic */ void s(b r0, View r1) {
        t(r0, r1);
    }

    private static final void t(b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.onClick(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(MyJoinChannelItem r1) {
        u(r1);
    }

    public void u(@NotNull MyJoinChannelItem r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        this.itemView.setTag(r8);
        this.c.setText(r8.name);
        this.d.setText("ID : " + r8.cvid);
        if (r8.carouselType != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L7;
        YYTextView r0 = this.f;
        Intrinsics.checkNotNullExpressionValue(r0, "mTvRoomType");
        k.Y(r0);
        this.f.setText(x0.k(R.string.im_room_type_official));
        YYTextView r1 = this.f;
        GradientDrawable r2 = p.d(3, new int[]{Color.parseColor("#F92642"), Color.parseColor("#FFB20F"), Color.parseColor("#FF22C4")}, GradientDrawable.Orientation.LEFT_RIGHT);
    L5:
        r1.setBackground(r2);
    L10:
        UserInfoKS r3 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r8.ownerUid);
        Intrinsics.checkNotNullExpressionValue(r3, "getService(IUserInfoServ…etUserInfo(data.ownerUid)");
        String r4 = p1.I(r3.avatar);
        Intrinsics.checkNotNullExpressionValue(r4, "notNull(cache.avatar)");
        ChannelPluginData r5 = r8.mPluginData;
        if (r5 == null) goto L19;
        if (r5 == null) goto L14;
        String r6 = r5.getPluginId();
    L16:
        if (Intrinsics.c(r6, "base") == true) goto L19;
        g.K(this.g, r4 + x1.s(75), R.drawable.ico_default_channel_cover);
        return;
    L14:
        r6 = null;
    L19:
        com.yy.hiyo.channel.base.utils.a.a.c(r8.version, r8.channelAvatar, r4, this.g);
        return;
    L7:
        if (r8.carouselType != ChannelCarouselType.CCT_UNION.getValue()) goto L9;
        YYTextView r7 = this.f;
        Intrinsics.checkNotNullExpressionValue(r7, "mTvRoomType");
        k.Y(r7);
        this.f.setText(x0.k(R.string.im_room_type_union));
        r1 = this.f;
        r2 = p.d(3, new int[]{Color.parseColor("#2A24FF"), Color.parseColor("#81BCFF"), Color.parseColor("#D957FD")}, GradientDrawable.Orientation.LEFT_RIGHT);
        goto L5
    L9:
        YYTextView r9 = this.f;
        Intrinsics.checkNotNullExpressionValue(r9, "mTvRoomType");
        k.E(r9);
        goto L10
    }
}
