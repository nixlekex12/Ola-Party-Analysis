package com.yy.hiyo.im.session.friend.follow;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.recommend.bean.d;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.widget.LoopMicLabelView;
import com.yy.hiyo.channel.widget.RoomFollowView;
import com.yy.hiyo.im.session.friend.base.i;
import com.yy.hiyo.im.session.friend.base.l;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends i {

    @NotNull
    public static final a x = null;

    @NotNull
    private final LoopMicLabelView v;

    @NotNull
    private final RoomFollowView w;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.friend.follow.c$a$a, reason: collision with other inner class name */
        public static final class C1957a extends BaseItemBinder<com.yy.hiyo.im.session.friend.bean.a, c> {
            final /* synthetic */ int b;
            final /* synthetic */ l c;

            C1957a(int r1, l r2) {
                this.b = r1;
                this.c = r2;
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
            protected c q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.fan_follow_list_item, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                c r6 = new c(r5, this.b);
                r6.O(this.c);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.im.session.friend.bean.a, c> a(@Nullable l r2, int r3) {
            return new C1957a(r3, r2);
        }
    }

    public static final class b implements t {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfos");
            if (r3.isEmpty() == true) goto L6;
            g.R(c.Y(this.a), r3.get(0).avatar + x1.s(75), R.drawable.icon_default_photo);
            return;
        }
    }

    static {
        x = new a(null);
    }

    public c(@NotNull View r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8, r9, false, 4, null);
        View r10 = r8.findViewById(R.id.lmlv_carouselType);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.lmlv_carouselType)");
        this.v = (LoopMicLabelView) r10;
        View r11 = r8.findViewById(R.id.rfv_btn_follow);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.rfv_btn_follow)");
        this.w = (RoomFollowView) r11;
    }

    public static final /* synthetic */ CircleImageView Y(c r0) {
        return r0.F();
    }

    @Override // com.yy.hiyo.im.session.friend.base.i
    public void D(@Nullable com.yy.hiyo.im.session.friend.bean.a r8) {
        if (r8 == null) goto L4;
        d r0 = r8.c();
    L5:
        if (r0 == null) goto L7;
        k.Y(this.w);
        this.w.z3();
        RoomFollowView r1 = this.w;
        Intrinsics.e(r8);
        d r9 = r8.c();
        Intrinsics.e(r9);
        RoomFollowView.u3(r1, r9.getId(), false, null, 4, null);
        return;
    L7:
        super.D(r8);
        return;
    L4:
        r0 = null;
        goto L5
    }

    @Override // com.yy.hiyo.im.session.friend.base.i
    public void N(@NotNull com.yy.hiyo.im.session.friend.bean.a r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.N(r10);
        if (r10.c() == null) goto L19;
        d r11 = r10.c();
        if (r11 == null) goto L21;
        k.E(I());
        YYImageView r1 = L();
        Intrinsics.checkNotNullExpressionValue(r1, "sex");
        k.E(r1);
        YYTextView r2 = E();
        Intrinsics.checkNotNullExpressionValue(r2, "age");
        k.E(r2);
        YYView r3 = G();
        Intrinsics.checkNotNullExpressionValue(r3, "divider");
        k.E(r3);
        YYTextView r4 = J();
        Intrinsics.checkNotNullExpressionValue(r4, "location");
        k.E(r4);
        K().setText(r11.getName());
        if (TextUtils.isEmpty(r11.getChannelAvatar()) == true) goto L11;
        StringBuilder r0 = new StringBuilder();
        String r5 = r11.getChannelAvatar();
    L9:
        r0.append(r5);
        r0.append(x1.s(75));
        String r6 = r0.toString();
        g.R(F(), r6, R.drawable.icon_default_photo);
    L18:
        k.Y(this.v);
        this.v.setCarouselFlag(r11.getCarouselType());
        return;
    L11:
        if (r11.getOwnerUid() <= 0) goto L18;
        UserInfoKS r7 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r11.getOwnerUid());
        Intrinsics.checkNotNullExpressionValue(r7, "getService(IUserInfoServ….getUserInfo(it.ownerUid)");
        if (r7.uid > 0) goto L15;
    L17:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r11.getOwnerUid(), new b(this));
        goto L18
    L15:
        if (TextUtils.isEmpty(r7.avatar) == true) goto L17;
        r0 = new StringBuilder();
        r5 = r7.avatar;
        goto L9
    L21:
        return;
    L19:
        V();
        Q();
        k.Y(I());
        k.E(this.w);
        k.E(this.v);
    }

    @Override // com.yy.hiyo.im.session.friend.base.i, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.im.session.friend.bean.a r1) {
        N(r1);
    }
}
