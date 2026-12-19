package com.yy.hiyo.ktvtool.ktvworks.page;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.ktvtool.databinding.m;
import com.yy.hiyo.ktvtool.model.record.l;
import com.yy.hiyo.mvp.base.h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import net.ihago.bbs.srv.mgr.KTVDraft;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class d extends com.yy.architecture.a {

    @NotNull
    private final h a;
    private final boolean b;
    private com.yy.hiyo.ktvtool.ktvworks.a c;

    @NotNull
    private f d;

    @NotNull
    private final m f;

    public static final class a extends BaseItemBinder.ViewHolder<KTVDraft> {

        @NotNull
        private YYTextView b;

        @NotNull
        private YYTextView c;

        @NotNull
        private YYTextView d;

        @NotNull
        private RecycleImageView f;

        @NotNull
        private Context g;

        @NotNull
        private YYTextView h;

        public a(@NotNull Context r2, @NotNull View r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            this.g = r2;
            View r4 = r3.findViewById(R.id.ktv_works_sing_time);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.ktv_works_sing_time)");
            this.c = (YYTextView) r4;
            View r5 = r3.findViewById(R.id.ktv_works_singer);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.ktv_works_singer)");
            this.b = (YYTextView) r5;
            View r6 = r3.findViewById(R.id.ktv_works_song_cover);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.ktv_works_song_cover)");
            this.f = (RecycleImageView) r6;
            View r7 = r3.findViewById(R.id.ktv_works_song_name);
            Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.ktv_works_song_name)");
            this.d = (YYTextView) r7;
            View r8 = r3.findViewById(R.id.ktv_works_add_mv);
            Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.ktv_works_add_mv)");
            this.h = (YYTextView) r8;
        }

        public static /* synthetic */ void s(a r0, KTVDraft r1, View r2) {
            u(r0, r1, r2);
        }

        private static final void u(a r1, KTVDraft r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$data");
            l.a.f(r1.g, r2, null);
            com.yy.hiyo.ktvtool.report.a.g();
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public /* bridge */ /* synthetic */ void setData(KTVDraft r1) {
            t(r1);
        }

        public void t(@NotNull final KTVDraft r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            super.setData(r4);
            g.R(this.f, r4.cover_url, R.drawable.icon_song_cover_default);
            this.b.setText(r4.nick);
            this.d.setText(r4.song_name);
            this.c.setText(r4.create_time);
            this.h.setOnClickListener(new com.yy.hiyo.ktvtool.ktvworks.page.c(this, r4));
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ List b;

        public b(d r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.jc(this.a).b.hideLoading();
            List r0 = this.b;
            if (r0 == null) goto L7;
            Intrinsics.checkNotNullExpressionValue(r0, "it");
            if ((!this.b.isEmpty()) == false) goto L7;
            this.a.getMAdapter().y(this.b);
            this.a.getMAdapter().notifyDataSetChanged();
            return;
        L7:
            d.jc(this.a).b.showNoData();
        }
    }

    public static final class c extends BaseItemBinder<KTVDraft, a> {
        final /* synthetic */ d b;

        c(d r1) {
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
        protected a q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_ktv_works);
            Context r0 = d.lc(this.b).getContext();
            Intrinsics.checkNotNullExpressionValue(r5, "itemView");
            return new a(r0, r5);
        }
    }

    public d(@NotNull h r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super(r4.getContext());
        this.a = r4;
        this.b = r5;
        this.d = new f();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        m r7 = m.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…orksListBinding::inflate)");
        this.f = r7;
        initView();
        mc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = m.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(d r0, List r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void hc(View r0) {
        qc(r0);
    }

    private final void initView() {
        if (this.b == false) goto L5;
        this.f.d.setLeftTitle(x0.k(R.string.ktv_works_title));
        this.f.d.C3(R.drawable.icon_nav_back, new com.yy.hiyo.ktvtool.ktvworks.page.b());
    L6:
        this.d.w(KTVDraft.class, new c(this));
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        r0.setOrientation(1);
        this.f.c.setLayoutManager(r0);
        this.f.c.setAdapter(this.d);
        return;
    L5:
        this.f.d.setVisibility(8);
        goto L6
    }

    public static final /* synthetic */ m jc(d r0) {
        return r0.f;
    }

    public static final /* synthetic */ h lc(d r0) {
        return r0.a;
    }

    private final void mc() {
        com.yy.hiyo.ktvtool.ktvworks.a r0 = new com.yy.hiyo.ktvtool.ktvworks.a();
        r0.c().j(this.a.G2(), new com.yy.hiyo.ktvtool.ktvworks.page.a(this));
        this.c = r0;
        this.f.b.showLoading();
        com.yy.hiyo.ktvtool.ktvworks.a r1 = this.c;
        if (r1 != null) goto L5;
        Intrinsics.x("ktvWorksVM");
        r1 = null;
    L5:
        r1.b();
    }

    private static final void pc(d r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        u.X(new b(r1, r2), 0);
    }

    private static final void qc(View r1) {
        v.r().a(com.yy.appbase.a.d.t0);
    }

    @NotNull
    public final f getMAdapter() {
        return this.d;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setMAdapter(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }
}
