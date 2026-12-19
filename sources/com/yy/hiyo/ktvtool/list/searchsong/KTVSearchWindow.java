package com.yy.hiyo.ktvtool.list.searchsong;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter;
import java.util.ArrayList;
import java.util.List;
import net.ihago.ktv.api.search.SearchType;
import net.ihago.ktv.api.search.SuggestedRecord;
import net.ihago.ktv.api.search.SuggestedRecordType;

/* JADX INFO: loaded from: classes8.dex */
public class KTVSearchWindow extends DefaultWindow implements View.OnClickListener, com.yy.hiyo.channel.cbase.module.ktv.base.e, com.yy.hiyo.ktvtool.list.searchsong.d, KTVMusicItemAdapter.e, f.c, com.yy.hiyo.ktvtool.list.searchsong.b.c {
    private YYEditText a;
    private YYTextView b;
    private View c;
    private YYTextView d;
    private YYImageView f;
    private YYImageView g;
    private YYImageView h;
    private RecyclerView i;
    private RecyclerView j;
    private CommonStatusLayout k;
    private SmartRefreshLayout l;
    private RecyclerView m;
    private YYTextView n;
    private YYTextView o;
    private com.yy.hiyo.ktvtool.list.a p;
    private KTVMusicItemAdapter q;
    private KTVMusicItemAdapter r;
    private f s;
    private com.yy.hiyo.ktvtool.list.searchsong.b t;
    private com.yy.hiyo.ktvtool.list.searchsong.c u;

    class a extends RecyclerView.q {
        final /* synthetic */ KTVSearchWindow a;

        a(KTVSearchWindow r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView r1, int r2) {
            super.onScrollStateChanged(r1, r2);
            a0.b(this.a.getContext(), KTVSearchWindow.uc(this.a));
        }
    }

    class b implements TextWatcher {
        final /* synthetic */ KTVSearchWindow a;

        b(KTVSearchWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r3) {
            if (KTVSearchWindow.wc(this.a).u0() == false) goto L7;
            KTVSearchWindow.wc(this.a).z1(false);
            return;
        L7:
            if (TextUtils.isEmpty(r3.toString()) == true) goto L9;
            KTVSearchWindow.xc(this.a).setVisibility(0);
        L10:
            KTVSearchWindow.wc(this.a).a0(KTVSearchWindow.Ac(this.a));
            return;
        L9:
            KTVSearchWindow.xc(this.a).setVisibility(8);
            goto L10
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    class c implements TextView.OnEditorActionListener {
        final /* synthetic */ KTVSearchWindow a;

        c(KTVSearchWindow r1) {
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
            a0.b(this.a.getContext(), KTVSearchWindow.uc(this.a));
            com.yy.hiyo.ktvtool.report.a.M();
            return true;
        }
    }

    class d implements com.scwang.smartrefresh.layout.listener.e {
        final /* synthetic */ KTVSearchWindow a;

        d(KTVSearchWindow r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NonNull com.scwang.smartrefresh.layout.api.i r4) {
            if (KTVSearchWindow.wc(this.a).F() == false) goto L5;
            KTVSearchWindow.wc(this.a).r0(KTVSearchWindow.Ac(this.a), false, SearchType.kSearchDefault);
            return;
        L5:
            KTVSearchWindow.Bc(this.a).r();
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NonNull com.scwang.smartrefresh.layout.api.i r4) {
            KTVSearchWindow.wc(this.a).r0(KTVSearchWindow.Ac(this.a), true, SearchType.kSearchDefault);
        }
    }

    public KTVSearchWindow(Context r2, g0 r3) {
        super(r2, r3, "KTVSearch");
        Cc();
    }

    static /* synthetic */ String Ac(KTVSearchWindow r0) {
        return r0.getInput();
    }

    static /* synthetic */ SmartRefreshLayout Bc(KTVSearchWindow r0) {
        return r0.l;
    }

    private void Cc() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.window_search_song_channel, getBarLayer(), true);
        this.g = (YYImageView) r0.findViewById(R.id.iv_back);
        this.a = (YYEditText) r0.findViewById(R.id.et_input);
        this.f = (YYImageView) r0.findViewById(R.id.iv_clear);
        this.k = (CommonStatusLayout) r0.findViewById(R.id.csl_status);
        this.l = (SmartRefreshLayout) r0.findViewById(R.id.srl_refresh);
        this.i = (RecyclerView) r0.findViewById(R.id.rv_song_list);
        this.c = r0.findViewById(R.id.btn_container);
        this.b = (YYTextView) r0.findViewById(R.id.tv_btn_song_list);
        this.h = (YYImageView) r0.findViewById(R.id.iv_clear_history);
        this.d = (YYTextView) r0.findViewById(R.id.tv_title_search_history);
        this.j = (RecyclerView) r0.findViewById(R.id.rv_search_history_list);
        this.m = (RecyclerView) r0.findViewById(R.id.rl_ktv_associate_list);
        this.n = (YYTextView) r0.findViewById(R.id.tv_no_songs);
        this.o = (YYTextView) r0.findViewById(R.id.tv_popular_songs);
        this.b.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        this.g.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.h.setOnClickListener(new h(this));
        LinearLayoutManager r1 = new LinearLayoutManager(getContext());
        KTVMusicItemAdapter r2 = new KTVMusicItemAdapter(getContext(), 3);
        this.q = r2;
        r2.t(this);
        this.i.setLayoutManager(r1);
        this.i.setAdapter(this.q);
        KTVMusicItemAdapter r3 = new KTVMusicItemAdapter(getContext(), 3);
        this.r = r3;
        r3.t(new i(this));
        Ic();
        Jc();
        FlexboxLayoutManager r4 = new FlexboxLayoutManager(getContext());
        r4.setFlexDirection(0);
        r4.setFlexWrap(1);
        this.j.setLayoutManager(r4);
        f r5 = new f(getContext());
        this.s = r5;
        r5.v(new j(this));
        this.j.setAdapter(this.s);
        LinearLayoutManager r6 = new LinearLayoutManager(getContext());
        r6.setOrientation(1);
        this.m.setLayoutManager(r6);
        com.yy.hiyo.ktvtool.list.searchsong.b r7 = new com.yy.hiyo.ktvtool.list.searchsong.b(getContext());
        this.t = r7;
        r7.u(this);
        this.m.setAdapter(this.t);
        this.p = new com.yy.hiyo.ktvtool.list.a(getContext());
        this.m.addOnScrollListener(new a(this));
    }

    private void Ec() {
        this.o.setVisibility(8);
        this.n.setVisibility(8);
    }

    private void Fc() {
        this.h.setVisibility(8);
        this.d.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(0);
    }

    private void Ic() {
        this.a.addTextChangedListener(new b(this));
        this.a.setOnEditorActionListener(new c(this));
        this.f.setOnClickListener(new h(this));
    }

    private void Jc() {
        this.l.U(new d(this));
    }

    private void Kc() {
        this.m.setVisibility(8);
        this.k.setVisibility(0);
        this.o.setVisibility(0);
        this.n.setVisibility(0);
    }

    private void Mc() {
        this.k.setVisibility(0);
        this.m.setVisibility(8);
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
        r0.setId(R.id.search_music_no_data_upload_id);
        r0.setOnClickListener(new h(this));
        return r0;
    }

    static /* synthetic */ YYEditText uc(KTVSearchWindow r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.list.searchsong.c wc(KTVSearchWindow r0) {
        return r0.u;
    }

    static /* synthetic */ YYImageView xc(KTVSearchWindow r0) {
        return r0.f;
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.d
    public void C8(int r3) {
        if (r3 <= p1.N(this.b.getText().toString())) goto L5;
        this.b.startAnimation(this.p.a());
    L5:
        this.b.setText(String.valueOf(r3));
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.b.c
    public void E9(int r3, com.yy.hiyo.ktvtool.base.bean.a r4) {
        SuggestedRecord r5 = r4.b();
        if (r5 == null) goto L12;
        Mc();
        SuggestedRecordType r6 = r5.type;
        if (r6 != SuggestedRecordType.kSuggestedIsSong) goto L9;
        com.yy.hiyo.ktvtool.report.a.f(2);
        com.yy.hiyo.ktvtool.list.searchsong.c r7 = this.u;
        String r8 = r5.value;
        SearchType r0 = SearchType.kSearchSong;
    L7:
        r7.r0(r8, true, r0);
        return;
    L9:
        if (r6 != SuggestedRecordType.kSuggestedIsSinger) goto L11;
        com.yy.hiyo.ktvtool.report.a.f(1);
        r7 = this.u;
        r8 = r5.value;
        r0 = SearchType.kSearchSinger;
        goto L7
    L11:
        com.yy.hiyo.ktvtool.report.a.f(3);
        r7 = this.u;
        r8 = r5.value;
        r0 = SearchType.kSearchDefault;
        goto L7
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.d
    public void F0(List<KTVMusicInfo> r5) {
        Object[] r0 = new Object[1];
        if (r5 != null) goto L5;
        int r2 = 0;
    L6:
        r0[0] = Integer.valueOf(r2);
        m.l("KTVSearchWindow", "updateDirectlySearchResult size = %s", r0);
        this.m.setVisibility(0);
        this.k.setVisibility(8);
        this.q.setData(new ArrayList());
        this.q.notifyDataSetChanged();
        this.m.setVisibility(0);
        this.h.setVisibility(8);
        this.d.setVisibility(8);
        this.j.setVisibility(8);
        Ec();
        this.m.setAdapter(this.r);
        this.r.setData(r5);
        return;
    L5:
        r2 = r5.size();
        goto L6
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.d
    public void I(List<KTVMusicInfo> r4, boolean r5, boolean r6) {
        m.l("KTVSearchWindow", "setSearchData size and is" + r4.size(), new Object[0]);
        if (r6 == false) goto L5;
        Kc();
    L6:
        a0.b(getContext(), this.a);
        this.q.setData(r4);
        SmartRefreshLayout r7 = this.l;
        if (r5 == false) goto L9;
        r7.w();
    L10:
        RecyclerView.Adapter r8 = this.i.getAdapter();
        KTVMusicItemAdapter r9 = this.q;
        if (r8 == r9) goto L14;
        this.i.setAdapter(r9);
        return;
    L14:
        return;
    L9:
        r7.r();
        goto L10
    L5:
        Ec();
        goto L6
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.d
    public void L0(List<String> r3) {
        if (r.f(r3) == false) goto L5;
        YYImageView r0 = this.h;
        int r1 = 8;
    L6:
        r0.setVisibility(r1);
        this.d.setVisibility(r1);
        this.s.setData(r3);
        return;
    L5:
        r0 = this.h;
        r1 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter.e
    public void e3(KTVMusicInfo r2) {
        this.u.wa(r2);
        a0.b(getContext(), this.a);
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.d
    public void h6(List<KTVMusicInfo> r4, boolean r5, boolean r6) {
        m.l("KTVSearchWindow", "updateSearchResult size and is" + r4.size(), new Object[0]);
        if (r6 == false) goto L5;
        Kc();
    L6:
        a0.b(getContext(), this.a);
        this.q.setData(r4);
        if (r5 == false) goto L9;
        this.l.w();
    L10:
        this.r.setData(r4);
        this.i.setAdapter(this.r);
        return;
    L9:
        this.l.r();
        goto L10
    L5:
        Ec();
        goto L6
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.d
    public void hideLoading() {
        this.k.hideLoading();
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.d
    public void hideNoData() {
        this.k.hideNoData();
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.f.c
    public void n(String r4) {
        if (com.yy.hiyo.ktvtool.list.musiclibrary.e.p != 0) goto L5;
        com.yy.hiyo.ktvtool.report.a.z();
    L6:
        this.u.z1(true);
        this.a.setText(r4);
        this.u.r0(r4, true, SearchType.kSearchDefault);
        Fc();
        this.k.showLoading();
        return;
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.K();
        goto L6
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.iv_clear) goto L6;
        this.a.setText("");
        this.f.setVisibility(8);
        return;
    L6:
        if (r3.getId() != R.id.iv_back) goto L9;
        this.u.n();
        return;
    L9:
        if (r3.getId() != R.id.btn_container) goto L12;
        this.u.o1();
        com.yy.hiyo.ktvtool.report.a.G("3");
        return;
    L12:
        if (r3.getId() != R.id.iv_clear_history) goto L15;
        this.u.clearSearchHistory();
        return;
    L15:
        if (r3.getId() != R.id.search_music_no_data_upload_id) goto L25;
        v.r().a(com.yy.framework.core.d.OPEN_UPLOAD_SONG_WINDOW);
        if (com.yy.hiyo.ktvtool.list.musiclibrary.e.p != 0) goto L19;
        com.yy.hiyo.ktvtool.report.a.Z("2");
        return;
    L19:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.O0("2");
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.u.stop();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        ((Activity) getContext()).getWindow().setSoftInputMode(48);
        this.a.requestFocus();
        a0.c((Activity) getContext(), this.a);
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.d
    public void q0() {
        this.k.showNoData(R.drawable.icon_search_result_no_data, x0.k(R.string.tips_search_song_no_result), getNoDataExtendView());
    }

    /* JADX INFO: renamed from: setPresenter, reason: avoid collision after fix types in other method */
    public void setPresenter2(com.yy.hiyo.ktvtool.list.searchsong.c r1) {
        this.u = r1;
        r1.start();
    }

    @Override // com.yy.appbase.basecontract.b
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.ktvtool.list.searchsong.c r1) {
        setPresenter2(r1);
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.d
    public void showLoading() {
        this.k.showLoading();
    }
}
