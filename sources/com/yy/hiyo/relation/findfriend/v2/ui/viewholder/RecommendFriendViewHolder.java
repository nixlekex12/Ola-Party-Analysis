package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.relation.findfriend.v2.data.j;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class RecommendFriendViewHolder extends com.yy.hiyo.relation.findfriend.v2.ui.viewholder.a<j> {

    @NotNull
    public static final a i = null;
    private final CircleImageView b;
    private final RecycleImageView c;
    private final YYTextView d;
    private final YYTextView f;
    private final YYTextView g;
    private final HagoOfficialLabel h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.RecommendFriendViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2294a extends BaseItemBinder<j, RecommendFriendViewHolder> {
            C2294a() {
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
            protected RecommendFriendViewHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_find_friend_recommend_friend, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(\n      …lse\n                    )");
                return new RecommendFriendViewHolder(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<j, RecommendFriendViewHolder> a() {
            return new C2294a();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.d {
        final /* synthetic */ RecommendFriendViewHolder a;

        b(RecommendFriendViewHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            HagoOfficialLabel r0 = RecommendFriendViewHolder.u(this.a);
            if (r0 == null) goto L10;
            if (r2 == false) goto L7;
            int r3 = 0;
        L8:
            r0.setVisibility(r3);
            return;
        L7:
            r3 = 8;
            goto L8
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            HagoOfficialLabel r0 = RecommendFriendViewHolder.u(this.a);
            if (r0 == null) goto L7;
            r0.setVisibility(8);
            return;
        }
    }

    static {
        i = new a(null);
    }

    public RecommendFriendViewHolder(@NotNull View r9) {
        Intrinsics.checkNotNullParameter(r9, "itemView");
        super(r9);
        this.b = (CircleImageView) r9.findViewById(R.id.iv_avatar);
        this.c = (RecycleImageView) r9.findViewById(R.id.iv_online);
        this.d = (YYTextView) r9.findViewById(R.id.tv_nick);
        this.f = (YYTextView) r9.findViewById(R.id.tv_desc);
        YYTextView r1 = (YYTextView) r9.findViewById(R.id.tv_play);
        this.g = r1;
        this.h = (HagoOfficialLabel) r9.findViewById(R.id.hagoOfficialIv);
        k.k(r9, 0, new AnonymousClass1(this), 1, null);
        k.k(r1, 0, new AnonymousClass2(this), 1, null);
    }

    public static final /* synthetic */ HagoOfficialLabel u(RecommendFriendViewHolder r0) {
        return r0.h;
    }

    private final void w(long r3) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new b(this));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((j) r1);
    }

    public void v(@NotNull j r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        g.R(this.b, CommonExtensionsKt.C(r8.a(), 48, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        RecycleImageView r0 = this.c;
        if (r8.d() == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        this.d.setText(r8.c());
        this.f.setText(r8.b());
        w(r8.e());
        return;
    L5:
        r1 = 8;
        goto L6
    }
}
