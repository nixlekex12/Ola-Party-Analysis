package com.yy.hiyo.pk.video.business.ranking;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.pk.databinding.v;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends BaseItemBinder.ViewHolder<PkUserData> {

    @NotNull
    public static final C2225a d = null;

    @NotNull
    private final v b;
    private final boolean c;

    /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.ranking.a$a, reason: collision with other inner class name */
    public static final class C2225a {

        /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.ranking.a$a$a, reason: collision with other inner class name */
        public static final class C2226a extends BaseItemBinder<PkUserData, a> {
            final /* synthetic */ boolean b;

            C2226a(boolean r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                q((a) r1, (PkUserData) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, PkUserData r2) {
                q((a) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            protected void q(@NotNull a r2, @NotNull PkUserData r3) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                Intrinsics.checkNotNullParameter(r3, "item");
                super.l(r2, r3);
                int r4 = c(r2);
                RecycleImageView r5 = r2.s().d;
                if (r4 != 0) goto L5;
                int r6 = 0;
            L6:
                r5.setVisibility(r6);
                return;
            L5:
                r6 = 4;
                goto L6
            }

            @NotNull
            protected a r(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                v r4 = v.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new a(r4, this.b);
            }
        }

        private C2225a() {
        }

        public /* synthetic */ C2225a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<PkUserData, a> a(boolean r2) {
            return new C2226a(r2);
        }
    }

    static {
        d = new C2225a(null);
    }

    public a(@NotNull v r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        CircleImageView r4 = r2.b;
        if (r4 == null) goto L7;
        r4.setBorderWidth(w0.d(1.0f));
        return;
    }

    @NotNull
    public final v s() {
        return this.b;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(PkUserData r1) {
        t(r1);
    }

    public void t(@NotNull PkUserData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        CircleImageView r0 = this.b.b;
        if (r0 == null) goto L9;
        r0.setImageBitmap(null);
        if (this.c == false) goto L7;
        int r1 = R.color.color_0076ee;
    L8:
        r0.setBorderColor(x0.b(r1));
        g.R(this.b.b, r4.getAvatar() + x1.t(75, true), R.drawable.icon_pk_ranking_empty);
        goto L9
    L7:
        r1 = R.color.color_bb2216;
    L9:
        RecycleImageView r5 = this.b.d;
        if (r5 != null) goto L12;
        return;
    L12:
        if (this.c == false) goto L14;
        int r2 = R.drawable.icon_pk_ranking_left_first;
    L15:
        r5.setImageResource(r2);
        return;
    L14:
        r2 = R.drawable.icon_pk_ranking_right_first;
        goto L15
    }
}
