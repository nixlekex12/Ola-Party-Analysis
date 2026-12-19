package com.yy.hiyo.record.common.music;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w1;
import com.yy.hiyo.record.data.MusicInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.MusicTypeInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class i extends YYFrameLayout implements m.a {

    @NotNull
    public static final a j = null;

    @NotNull
    private final Context a;

    @NotNull
    private final MusicPanelPresenter b;

    @NotNull
    private final MusicTypeInfo c;

    @Nullable
    private MusicPanelPresenter.b d;

    @NotNull
    private List<MusicInfo> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @Nullable
    private MusicInfo h;

    @NotNull
    private final com.yy.hiyo.videorecord.databinding.g i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<MusicInfo, m> {
        final /* synthetic */ i b;

        b(i r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((m) r1, (MusicInfo) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, MusicInfo r2) {
            q((m) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull m r2, @NotNull MusicInfo r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
        }

        @NotNull
        protected m r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_bbs_song_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…out.layout_bbs_song_item)");
            return new m(r5, this.b);
        }
    }

    static {
        j = new a(null);
    }

    public i(@NotNull Context r3, @NotNull MusicPanelPresenter r4, @NotNull MusicTypeInfo r5) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "mPresenter");
        Intrinsics.checkNotNullParameter(r5, "musicType");
        super(r3);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        ArrayList r6 = new ArrayList();
        this.f = r6;
        this.g = new me.drakeet.multitype.f(r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.videorecord.databinding.g r9 = com.yy.hiyo.videorecord.databinding.g.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…BankPageBinding::inflate)");
        this.i = r9;
        uc();
        wc();
        Fc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.videorecord.databinding.g.c(r10, this, true);
        goto L7
    }

    private static final void Ac(i r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g.notifyItemChanged(r2, "FRESH");
    }

    private static final void Bc(i r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g.notifyItemChanged(r2, "FRESH");
    }

    private static final void Cc(i r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g.notifyItemChanged(r2, "FRESH");
    }

    private final void Ec(MusicPanelPresenter.b r5) {
        boolean r1 = false;
        if (r5.e() == false) goto L17;
        boolean r0 = r5.b();
        if (r5.a() == false) goto L12;
        this.i.c.w();
        this.f.clear();
        if (com.yy.base.utils.r.f(r5.c()) == true) goto L11;
        List<MusicInfo> r2 = this.f;
        List<MusicInfo> r6 = r5.c();
        Intrinsics.e(r6);
        r2.addAll(r6);
        if (r0 == false) goto L11;
        this.i.c.Q(false);
    L11:
        this.g.notifyDataSetChanged();
    L15:
        r1 = r0;
    L20:
        if (r1 == true) goto L23;
        this.i.c.v();
        return;
    L23:
        return;
    L12:
        this.i.c.r();
        if (com.yy.base.utils.r.f(r5.c()) == true) goto L15;
        int r3 = this.f.size();
        List<MusicInfo> r4 = this.f;
        List<MusicInfo> r7 = r5.c();
        Intrinsics.e(r7);
        r4.addAll(r7);
        me.drakeet.multitype.f r8 = this.g;
        List<MusicInfo> r9 = r5.c();
        Intrinsics.e(r9);
        r8.notifyItemRangeInserted(r3, r9.size());
        goto L15
    L17:
        if (r5.a() == false) goto L19;
        this.i.c.w();
        goto L20
    L19:
        this.i.c.r();
        goto L20
    }

    private final void Fc() {
        this.i.c.T(new f(this));
        this.i.c.R(new g(this));
    }

    private static final void Ic(i r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        MusicPanelPresenter r4 = r2.b;
        String r5 = r2.c.type;
        Intrinsics.checkNotNullExpressionValue(r5, "musicType.type");
        r4.ff(r5, 0);
    }

    private static final void Jc(i r5, com.scwang.smartrefresh.layout.api.i r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "refreshLayout");
        MusicPanelPresenter.b r0 = r5.d;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.d() <= 0) goto L7;
        MusicPanelPresenter r7 = r5.b;
        String r1 = r5.c.type;
        Intrinsics.checkNotNullExpressionValue(r1, "musicType.type");
        MusicPanelPresenter.b r8 = r5.d;
        Intrinsics.e(r8);
        r7.ff(r1, r8.d());
        return;
    L7:
        r6.b();
        r6.e(false);
    }

    private final void Kc(MusicInfo r3) {
        r3.setPlayState(3);
        r3.setRequested(false);
        b0.a.C();
        this.h = null;
        String r4 = r3.getSongId();
        Intrinsics.e(r4);
        int r5 = qc(r4);
        if (r5 < 0) goto L6;
        this.g.notifyItemChanged(r5, "FRESH");
        return;
    }

    public static /* synthetic */ void gc(i r0, MusicPanelPresenter.b r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void hc(i r0, int r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void jc(i r0, com.scwang.smartrefresh.layout.api.i r1) {
        Jc(r0, r1);
    }

    public static /* synthetic */ void lc(i r0, int r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void mc(i r0, com.scwang.smartrefresh.layout.api.i r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void pc(i r0, int r1) {
        Bc(r0, r1);
    }

    private final int qc(String r5) {
        Iterator<MusicInfo> r0 = this.f.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        int r2 = r1 + 1;
        if (Intrinsics.c(r0.next().getSongId(), r5) == true) goto L7;
        r1 = r2;
        goto L4
    L7:
        return r1;
    L9:
        return -1;
    }

    private final void uc() {
        this.g.w(MusicInfo.class, new b(this));
        YYRecyclerView r0 = this.i.b;
        LinearLayoutManager r1 = new LinearLayoutManager(getContext());
        r1.setOrientation(1);
        r0.setLayoutManager(r1);
        this.i.b.setAdapter(this.g);
    }

    private final void wc() {
        com.yy.appbase.safelivedata.a<MusicPanelPresenter.b> r0 = this.b.bf().get(this.c.type);
        if (r0 == null) goto L5;
        r0.j(com.yy.hiyo.mvp.base.x.c.a(this), new h(this));
    L5:
        this.i.c.p();
    }

    private static final void xc(i r4, MusicPanelPresenter.b r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("MusicBankPage", "receive musicPage " + r4.c.type + ' ' + r5.f(), new Object[0]);
        if (Intrinsics.c(r5.f(), r4.c.type) == false) goto L5;
        r4.d = r5;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r4.Ec(r5);
        return;
    L5:
        com.yy.base.logger.m.w("MusicBankPage", "not need to procss musicPage", new Object[0]);
    }

    @Override // com.yy.hiyo.record.common.music.m.a
    public void H1(@NotNull MusicInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "song");
        this.b.jf(r2);
        com.yy.hiyo.videorecord.utils.a r0 = com.yy.hiyo.videorecord.utils.a.a;
        String r3 = r2.getSongId();
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r0.r(r3);
    }

    public final void I7() {
        MusicInfo r0 = this.h;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        r0.setPlayState(2);
        MusicInfo r1 = this.h;
        Intrinsics.e(r1);
        r1.setRequested(true);
        MusicInfo r2 = this.h;
        Intrinsics.e(r2);
        String r3 = r2.getSongId();
        Intrinsics.e(r3);
        final int r4 = qc(r3);
        if (r4 < 0) goto L9;
        com.yy.base.taskexecutor.u.W(new c(this, r4));
        return;
    L9:
        return;
    }

    @Nullable
    public final MusicPanelPresenter.b getCurPage() {
        return this.d;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @NotNull
    public final MusicPanelPresenter getMPresenter() {
        return this.b;
    }

    @NotNull
    public final MusicTypeInfo getMusicType() {
        return this.c;
    }

    @NotNull
    public final String getPageTitle() {
        String r0 = this.c.name;
        Intrinsics.checkNotNullExpressionValue(r0, "musicType.name");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void k3() {
        MusicInfo r0 = this.h;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        r0.setPlayState(3);
        MusicInfo r1 = this.h;
        Intrinsics.e(r1);
        r1.setRequested(false);
        b0.a.C();
        MusicInfo r2 = this.h;
        Intrinsics.e(r2);
        String r3 = r2.getSongId();
        Intrinsics.e(r3);
        final int r4 = qc(r3);
        if (r4 < 0) goto L9;
        com.yy.base.taskexecutor.u.W(new d(this, r4));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.record.common.music.m.a
    public void m(@NotNull MusicInfo r9) {
        Intrinsics.checkNotNullParameter(r9, "song");
        if (com.yy.base.utils.r.e(r9.getAudioUrl()) == false) goto L9;
        if (com.yy.base.env.l.E() == false) goto L35;
        ToastUtils.q(com.yy.base.g.b, "下载地址为空", 0);
        return;
    L35:
        return;
    L9:
        if (r9.getPlayState() != 3) goto L33;
        String r0 = r9.getSongId();
        MusicInfo r2 = this.h;
        if (r2 == null) goto L13;
        String r3 = r2.getSongId();
    L15:
        if (Intrinsics.c(r0, r3) == true) goto L33;
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L21;
        ToastUtils.l(com.yy.base.g.b, R.string.network_error);
        return;
    L21:
        MusicInfo r1 = this.h;
        if (r1 == null) goto L24;
        Intrinsics.e(r1);
        Kc(r1);
    L24:
        this.h = r9;
        r9.setPlayState(1);
        r9.setRequested(true);
        if (w1.j0(r9.getDownloadLocalUrl()) == false) goto L27;
        r9.setLocalPath(r9.getDownloadLocalUrl());
        b0 r4 = b0.a;
        String r5 = r9.getLocalPath();
    L28:
        r4.u(r5);
        String r6 = r9.getSongId();
        Intrinsics.e(r6);
        int r7 = qc(r6);
        if (r7 < 0) goto L31;
        this.g.notifyItemChanged(r7, "FRESH");
    L32:
        com.yy.hiyo.videorecord.utils.a.a.f("music_pg_listen");
        return;
    L31:
        this.h = null;
        r9.setPlayState(3);
        r9.setRequested(false);
        goto L32
    L27:
        r4 = b0.a;
        r5 = r9.getAudioUrl();
        goto L28
    L13:
        r3 = null;
    L33:
        Kc(r9);
    }

    public final void setCurPage(@Nullable MusicPanelPresenter.b r1) {
        this.d = r1;
    }

    public final void xa() {
        MusicInfo r0 = this.h;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        r0.setPlayState(3);
        MusicInfo r1 = this.h;
        Intrinsics.e(r1);
        r1.setRequested(false);
        b0.a.C();
        MusicInfo r2 = this.h;
        Intrinsics.e(r2);
        String r3 = r2.getSongId();
        Intrinsics.e(r3);
        final int r4 = qc(r3);
        if (r4 < 0) goto L9;
        com.yy.base.taskexecutor.u.W(new e(this, r4));
        return;
    L9:
        return;
    }
}
