package com.yy.hiyo.channel.component.music.addmusic;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.i;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.music.MusicHelper;
import com.yy.hiyo.channel.databinding.i1;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.mvp.base.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class c extends YYRelativeLayout implements g, com.yy.hiyo.channel.component.music.addmusic.e {
    private Context a;
    private i1 b;
    private List<MusicPlaylistDBBean> c;
    private com.yy.hiyo.channel.component.music.addmusic.a d;
    private com.yy.hiyo.channel.component.music.addmusic.mvp.a f;
    private u g;
    private long h;
    private boolean i;
    private int j;
    private boolean k;

    class a implements View.OnClickListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (c.S(this.a) != null) goto L5;
            return;
        L5:
            if (c.T(this.a) <= 0) goto L7;
            c.S(this.a).O();
            return;
        L7:
            c.S(this.a).exit();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (c.V(this.a) == false) goto L5;
            return;
        L5:
            c.U(this.a, 0);
            c.W(this.a);
            c.Y(this.a, System.currentTimeMillis());
            if (c.S(this.a) == null) goto L9;
            c.S(this.a).N3(true);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.music.addmusic.c$c, reason: collision with other inner class name */
    class ViewOnClickListenerC1327c implements View.OnClickListener {
        final /* synthetic */ c a;

        ViewOnClickListenerC1327c(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (c.Z(this.a).i.isSelected() == false) goto L5;
            RecycleImageView r3 = c.Z(this.a).i;
            boolean r0 = false;
        L6:
            r3.setSelected(r0);
            c.b0(this.a, r0);
            return;
        L5:
            r3 = c.Z(this.a).i;
            r0 = true;
            goto L6
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ c a;

        d(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (c.c0(this.a).size() != 0) goto L6;
            return;
        L6:
            if (c.S(this.a) == null) goto L9;
            c.S(this.a).s2(this.a.getSelectedMusicList());
            return;
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ c a;

        e(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (c.S(this.a) == null) goto L6;
            c.S(this.a).k0(c.c0(this.a));
            return;
        }
    }

    class f implements u<List<MusicPlaylistDBBean>> {
        final /* synthetic */ c a;

        class a implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ f b;

            a(f r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.d0(this.b.a, this.a);
            }
        }

        f(c r1) {
            this.a = r1;
        }

        public void a(@Nullable List<MusicPlaylistDBBean> r6) {
            if (c.X(this.a) != 0) goto L5;
        L7:
            c.d0(this.a, r6);
            return;
        L5:
            if ((System.currentTimeMillis() - c.X(this.a)) >= 3000) goto L7;
            com.yy.base.taskexecutor.u.X(new a(this, r6), 2000);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<MusicPlaylistDBBean> r1) {
            a(r1);
        }
    }

    public c(Context r2) {
        super(r2);
        this.k = MusicHelper.n();
        this.a = r2;
        f0(null);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.music.addmusic.mvp.a S(c r0) {
        return r0.f;
    }

    static /* synthetic */ int T(c r0) {
        return r0.j;
    }

    static /* synthetic */ int U(c r0, int r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ boolean V(c r0) {
        return r0.i;
    }

    static /* synthetic */ void W(c r0) {
        r0.m0();
    }

    static /* synthetic */ long X(c r2) {
        return r2.h;
    }

    static /* synthetic */ long Y(c r0, long r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ i1 Z(c r0) {
        return r0.b;
    }

    static /* synthetic */ void b0(c r0, boolean r1) {
        r0.setAllSelected(r1);
    }

    static /* synthetic */ List c0(c r0) {
        return r0.c;
    }

    static /* synthetic */ void d0(c r0, List r1) {
        r0.k0(r1);
    }

    private void g0() {
        this.g = new f(this);
    }

    private void h0() {
        if (this.j <= 0) goto L5;
        this.b.b.setText(getResources().getString(R.string.btn_playlist_confirm_add_music_count, new Object[]{Integer.valueOf(this.j)}));
        this.b.b.setAlpha(1.0f);
        this.b.b.setEnabled(true);
        return;
    L5:
        this.b.b.setText(getResources().getString(R.string.btn_playlist_confirm_add_music));
        this.b.b.setAlpha(0.2f);
        this.b.b.setEnabled(false);
    }

    private void i0() {
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        this.b.d.setVisibility(8);
        if (this.k == false) goto L8;
        this.b.l.showNoDataCenter(R.drawable.playlist_empty_gray, x0.k(R.string.tips_no_music_available), null);
        YYTextView r0 = (YYTextView) findViewById(R.id.text_status);
        int r2 = -3355444;
    L9:
        r0.setTextColor(r2);
        this.b.l.findViewById(R.id.status_frame).setBackgroundColor(x0.b(R.color.transparent));
        this.b.h.setVisibility(8);
        this.b.k.setVisibility(8);
        this.b.o.setVisibility(0);
        return;
    L8:
        this.b.l.showNoDataCenter(R.drawable.playlist_empty, x0.k(R.string.tips_no_music_available), null);
        r0 = (YYTextView) findViewById(R.id.text_status);
        r2 = x0.b(R.color.white);
        goto L9
    }

    private void initView() {
        this.b.c.setOnClickListener(new a(this));
        this.b.o.setOnClickListener(new b(this));
        this.b.k.setOnClickListener(new ViewOnClickListenerC1327c(this));
        this.b.d.setLayoutManager(new LinearLayoutManager(this.a));
        ArrayList r0 = new ArrayList();
        this.c = r0;
        com.yy.hiyo.channel.component.music.addmusic.a r1 = new com.yy.hiyo.channel.component.music.addmusic.a(this.a, r0, this);
        this.d = r1;
        r1.s();
        this.b.d.setAdapter(this.d);
        this.b.b.setOnClickListener(new d(this));
        this.b.h.setOnClickListener(new e(this));
        m0();
        if (this.k == false) goto L5;
        this.b.m.setBackgroundColor(-1);
        this.b.f.setBackgroundColor(-1);
        this.b.c.setImageResource(R.drawable.tool_bar_back);
        this.b.n.setTextColor(-16055035);
        this.b.o.setTextColor(-16055035);
        this.b.g.setBackgroundColor(-1118482);
        this.b.h.setTextColor(-6710887);
        Drawable r2 = x0.e(R.drawable.music_playlist_search).mutate();
        r2.setTint(-6710887);
        this.b.h.setCompoundDrawablesWithIntrinsicBounds(r2, null, null, null);
        i r3 = new i(this.a, 1);
        r3.setDrawable(x0.e(R.drawable.shape_playlist_divider_gray));
        this.b.d.addItemDecoration(r3);
        this.b.k.setBackgroundColor(-1);
        this.b.j.setTextColor(-6710887);
        this.b.i.setImageResource(R.drawable.selector_rb_playlist_white);
        this.b.b.setBackgroundResource(R.drawable.shape_ff4a6d_round_rect);
        this.b.b.setTextColor(-1);
        return;
    L5:
        i r4 = new i(this.a, 1);
        r4.setDrawable(x0.e(R.drawable.shape_playlist_divider));
        this.b.d.addItemDecoration(r4);
    }

    private void j0() {
        this.b.l.hideAllStatus();
        this.b.h.setVisibility(0);
        this.b.k.setVisibility(0);
        this.b.d.setVisibility(0);
        this.b.o.setVisibility(0);
    }

    private void k0(List<MusicPlaylistDBBean> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (com.yy.appbase.util.u.j(this) == true) goto L9;
        m.l("AddMusicPage", "onChanged %d", new Object[]{Integer.valueOf(r5.size())});
        if (r5.size() != 0) goto L8;
        this.b.l.hideAllStatus();
        i0();
        goto L9
    L8:
        this.c.clear();
        this.c.addAll(r5);
        j0();
        n0();
    L9:
        this.i = false;
    }

    private void m0() {
        this.i = true;
        this.b.d.setVisibility(8);
        if (this.k == false) goto L5;
        this.b.l.showLoading(x0.k(R.string.tips_scanning), x2.K, w0.d(130.0f), w0.d(130.0f));
        this.b.k.setVisibility(8);
        YYTextView r0 = (YYTextView) findViewById(R.id.loading_text);
        int r2 = -3355444;
    L6:
        r0.setTextColor(r2);
        this.b.l.findViewById(R.id.loadingFragment).setBackgroundColor(x0.b(R.color.transparent));
        this.b.h.setVisibility(8);
        this.b.o.setVisibility(8);
        return;
    L5:
        this.b.l.showLoading(x0.k(R.string.tips_scanning), x2.f958J, w0.d(130.0f), w0.d(130.0f));
        this.b.k.setVisibility(8);
        r0 = (YYTextView) findViewById(R.id.loading_text);
        r2 = x0.b(R.color.white);
        goto L6
    }

    private void n0() {
        boolean r0 = false;
        this.j = 0;
        Iterator<MusicPlaylistDBBean> r1 = this.c.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        if (r1.next().isSelected() == false) goto L4;
        this.j++;
        goto L4
    L8:
        this.d.notifyDataSetChanged();
        h0();
        RecycleImageView r2 = this.b.i;
        if (this.j != this.c.size()) goto L11;
        r0 = true;
    L11:
        r2.setSelected(r0);
    }

    private void setAllSelected(boolean r3) {
        Iterator<MusicPlaylistDBBean> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().setSelected(r3);
        goto L4
    L6:
        this.d.notifyDataSetChanged();
        if (r3 == false) goto L9;
        int r4 = this.c.size();
    L10:
        this.j = r4;
        h0();
        return;
    L9:
        r4 = 0;
        goto L10
    }

    public void f0(@Nullable AttributeSet r2) {
        this.b = i1.c(LayoutInflater.from(getContext()), this, true);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        initView();
        g0();
    }

    public int getSelectCount() {
        return this.j;
    }

    public List<MusicPlaylistDBBean> getSelectedMusicList() {
        ArrayList r0 = new ArrayList();
        Iterator<MusicPlaylistDBBean> r1 = this.c.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        MusicPlaylistDBBean r2 = r1.next();
        if (r2.isSelected() == false) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    public View getTitleBar() {
        return this.b.m;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.music.addmusic.e
    public void j2(boolean r3, int r4) {
        boolean r5 = true;
        if (r3 == false) goto L5;
        int r6 = this.j + 1;
    L6:
        this.j = r6;
        h0();
        RecycleImageView r7 = this.b.i;
        if (this.j == this.c.size()) goto L10;
        r5 = false;
    L10:
        r7.setSelected(r5);
        return;
    L5:
        r6 = this.j - 1;
        goto L6
    }

    public void setPresenter(com.yy.hiyo.channel.component.music.addmusic.mvp.a r3) {
        this.f = r3;
        r3.N3(false).j(r3.getMvpContext().G2(), this.g);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.component.music.addmusic.mvp.a) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
