package com.yy.hiyo.channel.module.recommend.v3.ui.follow;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.module.recommend.base.bean.i> {

    @NotNull
    public static final a b = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v3.ui.follow.j$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1492a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.i, j> {
            C1492a() {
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
            protected j q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                RoundImageView r5 = new RoundImageView(r4.getContext());
                r5.setBorderRadius(w0.d((float) 50.0d));
                r5.setScaleType(ImageView.ScaleType.CENTER_CROP);
                r5.setClickable(false);
                return new j(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.i, j> a() {
            return new C1492a();
        }
    }

    static {
        b = new a(null);
    }

    public j(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        r3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    public void s(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.i r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        View r0 = this.itemView;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.weight.image.RoundImageView");
        com.yy.base.imageloader.g.S((RoundImageView) r0, r3.a() + x1.s(75), R.drawable.icon_avatar_default_male, R.drawable.icon_avatar_default_male);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.module.recommend.base.bean.i r1) {
        s(r1);
    }
}
