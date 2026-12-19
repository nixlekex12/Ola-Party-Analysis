package com.yy.game.gamemodule.pkgame.gameresult.ui.rank;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.databinding.x;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends BaseVH<GroupInfo> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final x d;

    @Nullable
    private Function2<? super GroupInfo, ? super Integer, Unit> f;

    @Nullable
    private Function2<? super GroupInfo, ? super Integer, Unit> g;

    @Nullable
    private Function2<? super GroupInfo, ? super Integer, Unit> h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.rank.l$a$a, reason: collision with other inner class name */
        public static final class C0908a extends BaseItemBinder<GroupInfo, l> {
            final /* synthetic */ Function2<GroupInfo, Integer, Unit> b;
            final /* synthetic */ Function2<GroupInfo, Integer, Unit> c;
            final /* synthetic */ Function2<GroupInfo, Integer, Unit> d;

            /* JADX WARN: Multi-variable type inference failed */
            C0908a(Function2<? super GroupInfo, ? super Integer, Unit> r1, Function2<? super GroupInfo, ? super Integer, Unit> r2, Function2<? super GroupInfo, ? super Integer, Unit> r3) {
                this.b = r1;
                this.c = r2;
                this.d = r3;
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
            protected l q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                x r5 = x.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                l r6 = new l(r5);
                Function2<GroupInfo, Integer, Unit> r7 = this.b;
                Function2<GroupInfo, Integer, Unit> r0 = this.c;
                Function2<GroupInfo, Integer, Unit> r1 = this.d;
                r6.C(r7);
                r6.E(r0);
                r6.F(r1);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<GroupInfo, l> a(@NotNull Function2<? super GroupInfo, ? super Integer, Unit> r2, @NotNull Function2<? super GroupInfo, ? super Integer, Unit> r3, @NotNull Function2<? super GroupInfo, ? super Integer, Unit> r4) {
            Intrinsics.checkNotNullParameter(r2, "clickListener");
            Intrinsics.checkNotNullParameter(r3, "itemClickListener");
            Intrinsics.checkNotNullParameter(r4, "showListener");
            return new C0908a(r2, r3, r4);
        }
    }

    static {
        i = new a(null);
    }

    public l(@NotNull x r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        r4.b.setOnClickListener(new i(this));
        r4.c.setOnClickListener(new j(this));
        r4.d.setOnClickListener(new k(this));
    }

    private static final void A(l r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Function2<? super GroupInfo, ? super Integer, Unit> r4 = r2.g;
        if (r4 == null) goto L6;
        GroupInfo r0 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        r4.invoke(r0, Integer.valueOf(r2.getAdapterPosition()));
        return;
    }

    private static final void B(l r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Function2<? super GroupInfo, ? super Integer, Unit> r4 = r2.g;
        if (r4 == null) goto L6;
        GroupInfo r0 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        r4.invoke(r0, Integer.valueOf(r2.getAdapterPosition()));
        return;
    }

    public static /* synthetic */ void w(l r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void x(l r0, View r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void y(l r0, View r1) {
        B(r0, r1);
    }

    private static final void z(l r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Function2<? super GroupInfo, ? super Integer, Unit> r4 = r2.f;
        if (r4 == null) goto L6;
        GroupInfo r0 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        r4.invoke(r0, Integer.valueOf(r2.getAdapterPosition()));
        return;
    }

    public final void C(@Nullable Function2<? super GroupInfo, ? super Integer, Unit> r1) {
        this.f = r1;
    }

    public void D(@NotNull GroupInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.d.g.setText(r4.name);
        com.yy.base.imageloader.g.Q(this.d.d, r4.cover_url + x1.r());
        this.d.f.setText(r4.rec_content);
        Boolean r5 = r4.has_joined;
        Intrinsics.checkNotNullExpressionValue(r5, "data.has_joined");
        if (r5.booleanValue() == false) goto L5;
        YYTextView r6 = this.d.b;
        int r0 = R.string.game_rec_group_item_share;
    L6:
        r6.setText(x0.k(r0));
        return;
    L5:
        r6 = this.d.b;
        r0 = R.string.game_rec_group_item_join;
        goto L6
    }

    public final void E(@Nullable Function2<? super GroupInfo, ? super Integer, Unit> r1) {
        this.g = r1;
    }

    public final void F(@Nullable Function2<? super GroupInfo, ? super Integer, Unit> r1) {
        this.h = r1;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        if (getData() == null) goto L8;
        Function2<? super GroupInfo, ? super Integer, Unit> r0 = this.h;
        if (r0 == null) goto L9;
        GroupInfo r1 = getData();
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
        r0.invoke(r1, Integer.valueOf(getAdapterPosition()));
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((GroupInfo) r1);
    }
}
