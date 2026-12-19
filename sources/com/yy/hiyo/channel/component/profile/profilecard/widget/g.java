package com.yy.hiyo.channel.component.profile.profilecard.widget;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.cbase.module.teamup.utils.TeamUpShowInfoUtils;
import com.yy.hiyo.channel.databinding.t0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends YYFrameLayout {

    @NotNull
    public static final b f = null;

    @NotNull
    private final List<Object> a;

    @NotNull
    private final com.yy.appbase.ui.adapter.d b;

    @NotNull
    private RecyclerView c;

    @Nullable
    private Function1<? super String, Unit> d;

    @SourceDebugExtension
    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            if (r4.getChildAdapterPosition(r3) != 0) goto L5;
            int r6 = w0.d((float) 6.0d);
            int r7 = w0.d((float) 11.0d);
        L6:
            r2.right = r6;
            r2.left = r7;
            return;
        L5:
            r6 = w0.d((float) 6.0d);
            r7 = 0;
            goto L6
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public final class c extends BaseItemBinder.ViewHolder<TeamUpGameInfoBean> {

        @NotNull
        private final t0 b;
        final /* synthetic */ g c;

        public c(@NotNull final g r2, t0 r3) {
            Intrinsics.checkNotNullParameter(r3, "binding");
            this.c = r2;
            super(r3.b());
            this.b = r3;
            this.itemView.setOnClickListener(new h(r2, this));
        }

        public static /* synthetic */ void s(g r0, c r1, View r2) {
            t(r0, r1, r2);
        }

        private static final void t(g r0, c r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "this$1");
            Function1 r3 = g.gc(r0);
            if (r3 == null) goto L6;
            TeamUpGameInfoBean r4 = r1.getData();
            Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean");
            r3.invoke(r4.getGid());
            return;
        }

        private final GameInfo u(String r4) {
            if (TextUtils.isEmpty(r4) == true) goto L10;
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L11;
            i r1 = (i) r0.U(i.class);
            if (r1 != null) goto L9;
            return null;
        L9:
            return r1.getGameInfoByGid(r4);
        L11:
            return null;
        L10:
            return null;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public /* bridge */ /* synthetic */ void setData(TeamUpGameInfoBean r1) {
            v(r1);
        }

        public void v(@NotNull TeamUpGameInfoBean r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            super.setData(r5);
            List r0 = g.hc(this.c);
            boolean r1 = true;
            if (r0 != null) goto L5;
        L7:
            r1 = false;
        L8:
            View r2 = this.itemView;
            if (r1 == false) goto L11;
            r2.setBackgroundResource(R.drawable.bg_profile_teamup);
            ViewGroup.LayoutParams r3 = this.itemView.getLayoutParams();
            int r4 = w0.i() - w0.d((float) 20.0d);
        L12:
            r3.width = r4;
            String r6 = r5.getGid();
            if (r6 == null) goto L22;
            GameInfo r7 = u(r6);
            if (r7 == null) goto L17;
            com.yy.base.imageloader.g.Q(this.b.d, r7.getIconUrl() + x1.s(75));
        L17:
            YYTextView r8 = this.b.c;
            if (r7 == null) goto L20;
            String r9 = r7.getGname();
        L21:
            r8.setText(r9);
            goto L22
        L20:
            r9 = null;
        L22:
            TeamUpShowInfoUtils r10 = TeamUpShowInfoUtils.a;
            r10.b(11, r5, r.e(this.b.b), r10.h());
            return;
        L11:
            r2.setBackgroundResource(R.drawable.bg_profile_teamup_short);
            r3 = this.itemView.getLayoutParams();
            r4 = (w0.i() - w0.d((float) 28.0d)) / 2;
            goto L12
        L5:
            if (r0.size() != 1) goto L7;
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class d extends BaseItemBinder<TeamUpGameInfoBean, c> {
        final /* synthetic */ g b;

        d(g r1) {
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
        protected c q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r7 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            t0 r8 = t0.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inflate\n                )");
            return new c(this.b, r8);
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r9 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
            r8 = t0.c(r9, r6, false);
            goto L7
        }
    }

    static {
        f = new b(null);
    }

    public g(@Nullable Context r5) {
        super(r5);
        ArrayList r0 = new ArrayList();
        this.a = r0;
        com.yy.appbase.ui.adapter.d r1 = new com.yy.appbase.ui.adapter.d(r0);
        this.b = r1;
        View.inflate(r5, R.layout.layout_channel_teamup_group, this);
        setVisibility(8);
        r1.w(TeamUpGameInfoBean.class, getBinder());
        View r2 = findViewById(R.id.recyclerView);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById<RecyclerView>(R.id.recyclerView)");
        RecyclerView r3 = (RecyclerView) r2;
        this.c = r3;
        r3.setAdapter(r1);
        this.c.setLayoutManager(new LinearLayoutManager(r5, 0, e0.i()));
        this.c.addItemDecoration(new a());
    }

    public static final /* synthetic */ Function1 gc(g r0) {
        return r0.d;
    }

    public static final /* synthetic */ List hc(g r0) {
        return r0.a;
    }

    @NotNull
    public final BaseItemBinder<TeamUpGameInfoBean, c> getBinder() {
        return new d(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc(@Nullable List<TeamUpGameInfoBean> r2) {
        if (r2 == null) goto L5;
        this.a.clear();
        this.a.addAll(r2);
        this.b.notifyDataSetChanged();
        return;
    }

    public final void setItemClickListener(@NotNull Function1<? super String, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.d = r2;
    }
}
