package com.yy.hiyo.record.common.mtv.musiclib.search;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.env.l;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.record.common.mtv.musiclib.widget.MusicLibMusicHolder;
import com.yy.hiyo.record.common.music.b0;
import com.yy.hiyo.record.common.music.m;
import com.yy.hiyo.record.data.MusicInfo;
import java.util.ArrayList;
import java.util.List;
import net.ihago.ktv.api.search.SearchType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class MusicLibSearchWindow extends DefaultWindow implements View.OnClickListener, com.yy.hiyo.record.common.mtv.musiclib.search.model.c, com.yy.hiyo.record.common.mtv.musiclib.search.adapter.a.c, com.yy.hiyo.record.common.music.b, com.yy.hiyo.record.common.component.j {
    private YYEditText a;
    private YYTextView b;
    private YYImageView c;
    private YYImageView d;
    private YYImageView f;
    private View g;
    private RecyclerView h;
    private RecyclerView i;
    private CommonStatusLayout j;
    private SmartRefreshLayout k;
    private YYTextView l;
    private YYTextView m;
    private me.drakeet.multitype.f n;
    private com.yy.hiyo.record.common.mtv.musiclib.search.adapter.a o;
    private com.yy.hiyo.record.common.mtv.musiclib.search.model.b p;
    private com.yy.hiyo.record.common.mtv.musiclib.a q;
    private List<MusicInfo> r;
    private MusicInfo s;
    private long t;
    private m0 u;
    private com.yy.hiyo.record.common.music.clip.e v;

    class a extends BaseItemBinder<MusicInfo, m> {
        final /* synthetic */ MusicLibSearchWindow b;

        /* JADX INFO: renamed from: com.yy.hiyo.record.common.mtv.musiclib.search.MusicLibSearchWindow$a$a, reason: collision with other inner class name */
        class C2262a implements m.a {
            final /* synthetic */ a a;

            C2262a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.record.common.music.m.a
            public void H1(@NotNull MusicInfo r2) {
                MusicLibSearchWindow.Ec(this.a.b, r2);
            }

            @Override // com.yy.hiyo.record.common.music.m.a
            public void m(@NotNull MusicInfo r2) {
                MusicLibSearchWindow.Cc(this.a.b, r2);
            }
        }

        a(MusicLibSearchWindow r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected m q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new m(k(r3, r4, R.layout.layout_bbs_song_item), new C2262a(this));
        }
    }

    class b extends BaseItemBinder<MusicInfo, MusicLibMusicHolder> {
        final /* synthetic */ MusicLibSearchWindow b;

        class a implements MusicLibMusicHolder.b {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.record.common.mtv.musiclib.widget.MusicLibMusicHolder.b
            public void m(@NotNull MusicInfo r3) {
                MusicLibSearchWindow.Ec(this.a.b, r3);
                if (MusicLibSearchWindow.Fc(this.a.b).getVisibility() != 0) goto L5;
                String r0 = "12";
            L6:
                com.yy.hiyo.videorecord.utils.a.a.m(r3.getSongId(), r0);
                return;
            L5:
                r0 = "3";
                goto L6
            }

            @Override // com.yy.hiyo.record.common.mtv.musiclib.widget.MusicLibMusicHolder.b
            public void n(@NotNull MusicInfo r2) {
                MusicLibSearchWindow.Cc(this.a.b, r2);
            }
        }

        b(MusicLibSearchWindow r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected MusicLibMusicHolder q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new MusicLibMusicHolder(k(r3, r4, R.layout.layout_musiclib_song_item), new a(this), 101);
        }
    }

    class c extends RecyclerView.q {
        final /* synthetic */ MusicLibSearchWindow a;

        c(MusicLibSearchWindow r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView r1, int r2) {
            super.onScrollStateChanged(r1, r2);
            a0.b(this.a.getContext(), MusicLibSearchWindow.Ic(this.a));
        }
    }

    class d implements TextWatcher {
        final /* synthetic */ MusicLibSearchWindow a;

        d(MusicLibSearchWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r3) {
            if (MusicLibSearchWindow.Jc(this.a).u0() == false) goto L7;
            MusicLibSearchWindow.Jc(this.a).z1(false);
            return;
        L7:
            if (TextUtils.isEmpty(r3.toString()) == true) goto L9;
            MusicLibSearchWindow.Kc(this.a).setVisibility(0);
        L10:
            MusicLibSearchWindow.Jc(this.a).a0(MusicLibSearchWindow.Mc(this.a));
            return;
        L9:
            MusicLibSearchWindow.Kc(this.a).setVisibility(8);
            goto L10
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    class e implements TextView.OnEditorActionListener {
        final /* synthetic */ MusicLibSearchWindow a;

        e(MusicLibSearchWindow r1) {
            this.a = r1;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView r1, int r2, KeyEvent r3) {
            if (r2 == 3) goto L10;
            if (r3 != null) goto L6;
            return false;
        L6:
            if (r3.getKeyCode() == 66) goto L10;
            return false;
        L10:
            a0.b(this.a.getContext(), MusicLibSearchWindow.Ic(this.a));
            return true;
        }
    }

    class f implements com.scwang.smartrefresh.layout.listener.e {
        final /* synthetic */ MusicLibSearchWindow a;

        f(MusicLibSearchWindow r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NonNull com.scwang.smartrefresh.layout.api.i r4) {
            if (MusicLibSearchWindow.Jc(this.a).F() == false) goto L5;
            MusicLibSearchWindow.Jc(this.a).r0(MusicLibSearchWindow.Mc(this.a), false, SearchType.kSearchDefault);
            return;
        L5:
            MusicLibSearchWindow.Nc(this.a).r();
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NonNull com.scwang.smartrefresh.layout.api.i r4) {
            MusicLibSearchWindow.Jc(this.a).r0(MusicLibSearchWindow.Mc(this.a), true, SearchType.kSearchDefault);
        }
    }

    public MusicLibSearchWindow(Context r2, g0 r3, long r4) {
        super(r2, r3, "BBSKTVSearch");
        this.r = new ArrayList();
        this.u = null;
        this.t = r4;
        Oc(r4);
    }

    public static /* synthetic */ void Ac(com.yy.framework.core.ui.dialog.frame.h r0) {
        cd(r0);
    }

    public static /* synthetic */ void Bc(MusicLibSearchWindow r0, int r1) {
        r0.gd(r1);
    }

    static /* synthetic */ void Cc(MusicLibSearchWindow r0, MusicInfo r1) {
        r0.id(r1);
    }

    static /* synthetic */ void Ec(MusicLibSearchWindow r0, MusicInfo r1) {
        r0.kd(r1);
    }

    static /* synthetic */ YYTextView Fc(MusicLibSearchWindow r0) {
        return r0.m;
    }

    static /* synthetic */ YYEditText Ic(MusicLibSearchWindow r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.search.model.b Jc(MusicLibSearchWindow r0) {
        return r0.p;
    }

    static /* synthetic */ YYImageView Kc(MusicLibSearchWindow r0) {
        return r0.c;
    }

    static /* synthetic */ String Mc(MusicLibSearchWindow r0) {
        return r0.getInput();
    }

    static /* synthetic */ SmartRefreshLayout Nc(MusicLibSearchWindow r0) {
        return r0.k;
    }

    private void Oc(long r5) {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.window_music_search, getBarLayer(), true);
        this.d = (YYImageView) r0.findViewById(R.id.iv_back);
        this.a = (YYEditText) r0.findViewById(R.id.et_input);
        this.c = (YYImageView) r0.findViewById(R.id.iv_clear);
        this.j = (CommonStatusLayout) r0.findViewById(R.id.csl_status);
        this.k = (SmartRefreshLayout) r0.findViewById(R.id.srl_refresh);
        this.h = (RecyclerView) r0.findViewById(R.id.rv_song_list);
        this.f = (YYImageView) r0.findViewById(R.id.iv_clear_history);
        this.b = (YYTextView) r0.findViewById(R.id.tv_title_search_history);
        this.i = (RecyclerView) r0.findViewById(R.id.rv_search_history_list);
        this.l = (YYTextView) r0.findViewById(R.id.tv_no_songs);
        this.m = (YYTextView) r0.findViewById(R.id.tv_popular_songs);
        this.g = r0.findViewById(R.id.tv_divider);
        this.d.setOnClickListener(this);
        this.f.setOnClickListener(new com.yy.hiyo.record.common.mtv.musiclib.search.d(this));
        Yc(r5);
        ad();
        bd();
        FlexboxLayoutManager r6 = new FlexboxLayoutManager(getContext());
        r6.setFlexDirection(0);
        r6.setFlexWrap(1);
        this.i.setLayoutManager(r6);
        com.yy.hiyo.record.common.mtv.musiclib.search.adapter.a r7 = new com.yy.hiyo.record.common.mtv.musiclib.search.adapter.a(getContext());
        this.o = r7;
        r7.v(new g(this));
        this.i.setAdapter(this.o);
        new LinearLayoutManager(getContext()).setOrientation(1);
        b0.a.w(this);
        com.yy.hiyo.videorecord.utils.a.a.n("3");
    }

    private int Sc(String r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.r.size()) goto L9;
        if (this.r.get(r0).getSongId().equals(r3) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    private void Uc() {
        this.m.setVisibility(8);
        this.l.setVisibility(8);
        this.g.setVisibility(8);
    }

    private void Vc() {
        this.f.setVisibility(8);
        this.b.setVisibility(8);
        this.i.setVisibility(8);
        this.j.setVisibility(0);
    }

    private void Yc(long r6) {
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f(this.r);
        this.n = r1;
        if (r6 != 4) goto L5;
        BaseItemBinder r7 = new a(this);
    L6:
        r1.w(MusicInfo.class, r7);
        this.h.setLayoutManager(r0);
        this.h.setAdapter(this.n);
        this.h.addOnScrollListener(new c(this));
        return;
    L5:
        r7 = new b(this);
        goto L6
    }

    private void ad() {
        this.a.addTextChangedListener(new d(this));
        this.a.setOnEditorActionListener(new e(this));
        this.c.setOnClickListener(new com.yy.hiyo.record.common.mtv.musiclib.search.d(this));
    }

    private void bd() {
        this.k.U(new f(this));
    }

    private static /* synthetic */ void cd(com.yy.framework.core.ui.dialog.frame.h r2) {
        r2.a();
        com.yy.base.logger.m.l("MusicLibSearchWindow", "hideDownloadDialog", new Object[0]);
    }

    private /* synthetic */ void dd(int r3) {
        this.n.notifyItemChanged(r3, "FRESH");
    }

    private /* synthetic */ void ed(int r3) {
        this.n.notifyItemChanged(r3, "FRESH");
    }

    private /* synthetic */ void gd(int r3) {
        this.n.notifyItemChanged(r3, "FRESH");
    }

    private String getInput() {
        if (this.a.getText() != null) goto L6;
        return "";
    L6:
        return this.a.getText().toString();
    }

    private YYTextView getNoDataExtendView() {
        YYTextView r0 = new YYTextView(getContext());
        r0.setText(x0.k(R.string.title_upload_local_song));
        r0.setTextColor(x0.b(R.color.color_ffc102));
        r0.setTextSize(2, 15.0f);
        r0.getPaint().setFlags(8);
        r0.getPaint().setAntiAlias(true);
        r0.setId(R.id.search_music_lib_no_data_id);
        r0.setOnClickListener(new com.yy.hiyo.record.common.mtv.musiclib.search.d(this));
        return r0;
    }

    private /* synthetic */ void hd(com.yy.framework.core.ui.dialog.frame.h r2) {
        r2.x(this.u);
    }

    private void id(MusicInfo r7) {
        if (com.yy.base.utils.xml.a.e(500) == false) goto L5;
        return;
    L5:
        a0.b(getContext(), this.a);
        if (r.e(r7.getAudioUrl()) == false) goto L12;
        if (l.E() == false) goto L37;
        ToastUtils.q(com.yy.base.g.b, "下载地址为空", 0);
        return;
    L37:
        return;
    L12:
        if (r7.getPlayState() != 3) goto L35;
        MusicInfo r0 = this.s;
        if (r0 == null) goto L21;
        if (r0.getSongId() == null) goto L21;
        if (this.s.getSongId().equals(r7.getSongId()) == true) goto L35;
    L21:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L24;
        ToastUtils.l(com.yy.base.g.b, R.string.network_error);
        return;
    L24:
        MusicInfo r1 = this.s;
        if (r1 == null) goto L27;
        pd(r1);
    L27:
        this.s = r7;
        r7.setPlayState(1);
        r7.setRequested(true);
        if (w1.j0(r7.getDownloadLocalUrl()) == false) goto L30;
        r7.setLocalPath(r7.getDownloadLocalUrl());
        b0 r2 = b0.a;
        String r3 = r7.getLocalPath();
    L31:
        r2.u(r3);
        int r4 = Sc(r7.getSongId());
        if (r4 < 0) goto L34;
        this.n.notifyItemChanged(r4, "FRESH");
        return;
    L34:
        this.s = null;
        r7.setPlayState(3);
        r7.setRequested(false);
        return;
    L30:
        r2 = b0.a;
        r3 = r7.getAudioUrl();
    L35:
        pd(r7);
    }

    private void kd(MusicInfo r7) {
        if (com.yy.base.utils.xml.a.e(500) == false) goto L5;
        return;
    L5:
        a0.b(getContext(), this.a);
        b0.a.C();
        xa();
        com.yy.hiyo.record.common.mtv.musiclib.a r0 = this.q;
        if (r0 != null) goto L8;
        return;
    L8:
        if (this.t != 8) goto L10;
        r0.l(r7, "");
        this.p.n();
        return;
    L10:
        qd(r7);
    }

    private void od() {
        this.j.setVisibility(0);
        this.m.setVisibility(0);
        this.l.setVisibility(0);
        this.g.setVisibility(0);
        com.yy.hiyo.videorecord.utils.a.a.n("12");
    }

    private void pd(MusicInfo r3) {
        r3.setPlayState(3);
        r3.setRequested(false);
        b0.a.C();
        this.s = null;
        int r4 = Sc(r3.getSongId());
        if (r4 < 0) goto L6;
        this.n.notifyItemChanged(r4, "FRESH");
        return;
    }

    private void qd(MusicInfo r2) {
        this.p.R7(r2);
    }

    public static /* synthetic */ void uc(MusicLibSearchWindow r0, int r1) {
        r0.dd(r1);
    }

    public static /* synthetic */ void wc(MusicLibSearchWindow r0, int r1) {
        r0.ed(r1);
    }

    public static /* synthetic */ void xc(MusicLibSearchWindow r0, com.yy.framework.core.ui.dialog.frame.h r1) {
        r0.hd(r1);
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.c
    public void F0(List<MusicInfo> r5) {
        this.k.L(false);
        Object[] r0 = new Object[1];
        if (r5 != null) goto L5;
        int r2 = 0;
    L6:
        r0[0] = Integer.valueOf(r2);
        com.yy.base.logger.m.l("MusicLibSearchWindow", "updateDirectlySearchResult size = %s", r0);
        b0.a.C();
        this.j.setVisibility(0);
        this.r.clear();
        this.r.addAll(r5);
        this.n.notifyDataSetChanged();
        this.h.setVisibility(0);
        this.f.setVisibility(8);
        this.b.setVisibility(8);
        this.i.setVisibility(8);
        Uc();
        return;
    L5:
        r2 = r5.size();
        goto L6
    }

    @Override // com.yy.hiyo.record.common.component.j
    public void Hd() {
        com.yy.base.logger.m.l("MusicLibSearchWindow", "removeSong", new Object[0]);
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.c
    public void I(List<MusicInfo> r5, boolean r6, boolean r7) {
        this.k.L(true);
        com.yy.base.logger.m.l("MusicLibSearchWindow", "setSearchData size and is" + r5.size(), new Object[0]);
        b0.a.C();
        if (r7 == false) goto L5;
        od();
    L6:
        a0.b(getContext(), this.a);
        this.r.clear();
        this.r.addAll(r5);
        SmartRefreshLayout r8 = this.k;
        if (r6 == false) goto L9;
        r8.w();
    L10:
        this.n.notifyDataSetChanged();
        this.j.setVisibility(0);
        return;
    L9:
        r8.r();
        goto L10
    L5:
        Uc();
        goto L6
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void I7() {
        MusicInfo r0 = this.s;
        if (r0 == null) goto L8;
        r0.setPlayState(2);
        this.s.setRequested(true);
        final int r1 = Sc(this.s.getSongId());
        if (r1 < 0) goto L9;
        u.W(new com.yy.hiyo.record.common.mtv.musiclib.search.e(this, r1));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.c
    public void L0(List<String> r5) {
        Object[] r0 = new Object[1];
        int r1 = 0;
        if (r5 != null) goto L5;
        int r2 = 0;
    L6:
        r0[0] = Integer.valueOf(r2);
        com.yy.base.logger.m.l("MusicLibSearchWindow", "updateSearchHistory size = %s", r0);
        if (r.f(r5) == false) goto L9;
        YYImageView r3 = this.f;
        r1 = 8;
    L10:
        r3.setVisibility(r1);
        this.b.setVisibility(r1);
        this.o.setData(r5);
        return;
    L9:
        r3 = this.f;
        goto L10
    L5:
        r2 = r5.size();
        goto L6
    }

    public void Tc() {
        com.yy.hiyo.record.common.music.clip.e r0 = this.v;
        if (r0 == null) goto L6;
        r0.t(this);
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.c
    public void V9() {
        if (this.u == null) goto L9;
        final com.yy.framework.core.ui.dialog.frame.h r0 = getDialogLinkManager();
        if (u.O() == false) goto L7;
        r0.a();
        com.yy.base.logger.m.l("MusicLibSearchWindow", "hideDownloadDialog", new Object[0]);
        return;
    L7:
        u.W(new i(r0));
        return;
    }

    @Override // com.yy.hiyo.record.common.component.j
    @NotNull
    public com.yy.appbase.safelivedata.a<MusicInfo> getSelectMusicLiveData() {
        return null;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.c
    public void hideLoading() {
        this.j.hideLoading();
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.c
    public void hideNoData() {
        this.j.hideNoData();
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void k3() {
        MusicInfo r0 = this.s;
        if (r0 == null) goto L9;
        r0.setPlayState(3);
        this.s.setRequested(false);
        b0.a.C();
        final int r1 = Sc(this.s.getSongId());
        if (r1 < 0) goto L7;
        u.W(new com.yy.hiyo.record.common.mtv.musiclib.search.f(this, r1));
    L7:
        this.s = null;
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.adapter.a.c
    public void n(String r4) {
        this.p.z1(true);
        this.a.setText(r4);
        this.p.r0(r4, true, SearchType.kSearchDefault);
        Vc();
        this.j.showLoading();
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.c
    public void n1() {
        final com.yy.framework.core.ui.dialog.frame.h r0 = getDialogLinkManager();
        if (this.u != null) goto L6;
        this.u = new m0();
    L6:
        if (u.O() == false) goto L8;
        r0.x(this.u);
    L9:
        com.yy.base.logger.m.l("MusicLibSearchWindow", "showDownloadDialog", new Object[0]);
        return;
    L8:
        u.W(new h(this, r0));
        goto L9
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.iv_clear) goto L6;
        this.a.setText("");
        this.c.setVisibility(8);
        return;
    L6:
        if (r3.getId() != R.id.iv_back) goto L9;
        this.p.n();
        return;
    L9:
        if (r3.getId() != R.id.iv_clear_history) goto L12;
        this.p.clearSearchHistory();
        return;
    L12:
        if (r3.getId() != R.id.search_music_lib_no_data_id) goto L18;
        v.r().a(com.yy.framework.core.d.OPEN_UPLOAD_SONG_WINDOW);
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        com.yy.base.logger.m.l("MusicLibSearchWindow", "onDetached", new Object[0]);
        b0 r0 = b0.a;
        r0.F(this);
        r0.C();
        this.q = null;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.p.stop();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        ((Activity) getContext()).getWindow().setSoftInputMode(48);
        this.a.requestFocus();
        a0.c((Activity) getContext(), this.a);
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.c
    public void q0() {
        this.j.showNoData(R.drawable.icon_search_result_no_data, x0.k(R.string.tips_search_song_no_result), getNoDataExtendView());
    }

    /* JADX INFO: renamed from: setPresenter, reason: avoid collision after fix types in other method */
    public void setPresenter2(com.yy.hiyo.record.common.mtv.musiclib.search.model.b r1) {
        this.p = r1;
        r1.start();
    }

    @Override // com.yy.appbase.basecontract.b
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.record.common.mtv.musiclib.search.model.b r1) {
        setPresenter2(r1);
    }

    @Override // com.yy.hiyo.record.common.component.j
    public void setSelectMusicEntry(@NotNull MusicInfo r3) {
        com.yy.hiyo.record.common.mtv.musiclib.a r0 = this.q;
        if (r0 == null) goto L6;
        r0.l(r3, "");
        com.yy.base.logger.m.l("MusicLibSearchWindow", "afterClip select song", new Object[0]);
        Tc();
        this.p.n();
        return;
    }

    public void setSelectSongListener(com.yy.hiyo.record.common.mtv.musiclib.a r1) {
        this.q = r1;
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void xa() {
        MusicInfo r0 = this.s;
        if (r0 == null) goto L9;
        r0.setPlayState(3);
        this.s.setRequested(false);
        b0.a.C();
        final int r1 = Sc(this.s.getSongId());
        if (r1 < 0) goto L7;
        u.W(new com.yy.hiyo.record.common.mtv.musiclib.search.c(this, r1));
    L7:
        this.s = null;
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.c
    public void y6(MusicInfo r3) {
        com.yy.hiyo.record.common.music.clip.e r4 = new com.yy.hiyo.record.common.music.clip.e(getContext(), r3, this).K3(60.0f).L3(true);
        this.v = r4;
        r4.x(this);
    }
}
