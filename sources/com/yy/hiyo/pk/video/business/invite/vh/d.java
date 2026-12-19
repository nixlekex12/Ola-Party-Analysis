package com.yy.hiyo.pk.video.business.invite.vh;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends BaseItemBinder.ViewHolder<com.yy.hiyo.pk.video.data.entity.l> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final com.yy.hiyo.pk.databinding.p b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.invite.vh.d$a$a, reason: collision with other inner class name */
        public static final class C2218a extends BaseItemBinder<com.yy.hiyo.pk.video.data.entity.l, d> {
            final /* synthetic */ List<WeakReference<CommonEffectsPlayer>> b;

            C2218a(List<WeakReference<CommonEffectsPlayer>> r1) {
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
            protected d q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.hiyo.pk.databinding.p r5 = com.yy.hiyo.pk.databinding.p.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new d(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.pk.video.data.entity.l, d> a(@NotNull List<WeakReference<CommonEffectsPlayer>> r2) {
            Intrinsics.checkNotNullParameter(r2, "cacheViews");
            return new C2218a(r2);
        }
    }

    static {
        c = new a(null);
    }

    public d(@NotNull com.yy.hiyo.pk.databinding.p r2, @NotNull List<WeakReference<CommonEffectsPlayer>> r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "cacheViews");
        super(r2.b());
        this.b = r2;
        r3.add(new WeakReference(r2.c));
    }

    public void s(@NotNull com.yy.hiyo.pk.video.data.entity.l r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        if (r3.a() == null) goto L6;
        this.b.c.setEffectUrl(com.yy.hiyo.pk.video.data.entity.l.d.a(r3));
        this.b.d.setText(r3.a().prize_name);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.pk.video.data.entity.l r1) {
        s(r1);
    }
}
