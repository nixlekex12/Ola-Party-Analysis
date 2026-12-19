package com.yy.hiyo.channel.component.music.playlist;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.i;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.appbase.util.u;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.music.MusicHelper;
import com.yy.hiyo.channel.databinding.w3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class d extends YYFrameLayout implements View.OnClickListener {
    private Context a;
    private boolean b;
    private w3 c;
    private b d;
    private List<MusicPlaylistDBBean> f;
    private com.yy.hiyo.channel.component.music.playlist.a g;

    class a implements MusicHelper.c {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.music.MusicHelper.c
        public void a(List<MusicPlaylistDBBean> r8) {
            if (r8 == null) goto L21;
            if (r8.isEmpty() == true) goto L21;
            if (u.j(this.a) == true) goto L21;
            int r3 = 0;
            int r4 = -1;
        L10:
            if (r3 >= r8.size()) goto L17;
            r8.get(r3).setSelected(false);
            if (MusicHelper.f() == null) goto L16;
            if (r8.get(r3).getMusicPath().equals(MusicHelper.f().getMusicPath()) == false) goto L16;
            r4 = r3;
        L16:
            r3 = r3 + 1;
            goto L10
        L17:
            d.gc(this.a).j.hideAllStatus();
            d.gc(this.a).n.setVisibility(0);
            this.a.findViewById(R.id.divider_search).setVisibility(0);
            d.gc(this.a).m.setVisibility(0);
            d.gc(this.a).i.setVisibility(0);
            d.gc(this.a).p.setText(x0.l(R.string.title_playlist, new Object[]{Integer.valueOf(r8.size())}));
            d.hc(this.a).clear();
            d.hc(this.a).addAll(r8);
            d r9 = this.a;
            d.lc(r9, new b(d.mc(r9), d.hc(this.a), d.pc(this.a)));
            d.gc(this.a).i.setAdapter(d.jc(this.a));
            if ((-1) == r4) goto L32;
            d.gc(this.a).i.scrollToPosition(r4);
            return;
        L32:
            return;
        L21:
            if (u.j(this.a) == true) goto L34;
            d.gc(this.a).j.showNoDataCenter();
            d.gc(this.a).j.findViewById(R.id.status_frame).setBackgroundColor(x0.b(R.color.transparent));
            d.gc(this.a).n.setVisibility(8);
            this.a.findViewById(R.id.divider_search).setVisibility(8);
            d.gc(this.a).m.setVisibility(8);
            d.gc(this.a).i.setVisibility(8);
            d.gc(this.a).p.setText(R.string.title_playlist_none);
            YYImageView r10 = (YYImageView) this.a.findViewById(R.id.icon_status);
            YYTextView r0 = (YYTextView) this.a.findViewById(R.id.text_status);
            r0.setText(x0.k(R.string.tips_playlist_nomusic));
            if (d.qc(this.a) == false) goto L25;
            r10.setBackgroundResource(R.drawable.playlist_empty_gray);
            int r11 = -3355444;
        L26:
            r0.setTextColor(r11);
            return;
        L25:
            r10.setBackgroundResource(R.drawable.playlist_empty);
            r11 = x0.b(R.color.white);
            goto L26
        }
    }

    public d(Context r2, com.yy.hiyo.channel.component.music.playlist.a r3) {
        super(r2);
        this.b = MusicHelper.n();
        this.a = r2;
        this.g = r3;
        wc();
        Bc();
    }

    private void Ac() {
        List<MusicPlaylistDBBean> r0 = this.f;
        if (r0 == null) goto L27;
        Iterator<MusicPlaylistDBBean> r1 = r0.iterator();
        boolean r2 = true;
    L6:
        if (r1.hasNext() == false) goto L10;
        MusicPlaylistDBBean r3 = r1.next();
        if (r3.isSelected() == true) goto L6;
        r3.setSelected(true);
        r2 = false;
        goto L6
    L10:
        if (r2 == false) goto L15;
        Iterator<MusicPlaylistDBBean> r4 = this.f.iterator();
    L13:
        if (r4.hasNext() == false) goto L15;
        r4.next().setSelected(false);
    L15:
        YYTextView r5 = this.c.o;
        if (r2 == false) goto L18;
        r5.setSelected(false);
        setDeleteBtn(0);
    L19:
        F4();
        return;
    L18:
        r5.setSelected(true);
        setDeleteBtn(this.f.size());
        goto L19
    }

    static /* synthetic */ w3 gc(d r0) {
        return r0.c;
    }

    static /* synthetic */ List hc(d r0) {
        return r0.f;
    }

    static /* synthetic */ b jc(d r0) {
        return r0.d;
    }

    static /* synthetic */ b lc(d r0, b r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ Context mc(d r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.channel.component.music.playlist.a pc(d r0) {
        return r0.g;
    }

    static /* synthetic */ boolean qc(d r0) {
        return r0.b;
    }

    private void setDeleteBtn(int r6) {
        if (r6 != 0) goto L5;
        this.c.l.setText(R.string.btn_delete_music_selected_none);
        this.c.l.setAlpha(0.2f);
        this.c.l.setEnabled(false);
        return;
    L5:
        this.c.l.setText(x0.l(R.string.btn_delete_music, new Object[]{Integer.valueOf(r6)}));
        this.c.l.setAlpha(1.0f);
        this.c.l.setEnabled(true);
    }

    private void wc() {
        w3 r0 = w3.c(LayoutInflater.from(this.a), this, true);
        this.c = r0;
        r0.o.setOnClickListener(this);
        this.c.m.setOnClickListener(this);
        this.c.l.setOnClickListener(this);
        this.c.n.setOnClickListener(this);
        this.c.c.setOnClickListener(this);
        findViewById(R.id.tv_add_music).setOnClickListener(this);
        this.c.i.setLayoutManager(new LinearLayoutManager(this.a));
        this.f = new ArrayList();
        if (this.b == false) goto L5;
        this.c.h.setBackgroundColor(-1);
        this.c.g.setBackgroundColor(-1);
        this.c.c.setImageResource(R.drawable.tool_bar_back);
        this.c.p.setTextColor(-16055035);
        this.c.m.setTextColor(-16055035);
        this.c.b.setBackgroundColor(-1118482);
        this.c.n.setTextColor(-6710887);
        Drawable r1 = x0.e(R.drawable.music_playlist_search).mutate();
        r1.setTint(-6710887);
        this.c.n.setCompoundDrawablesWithIntrinsicBounds(r1, null, null, null);
        i r2 = new i(this.a, 1);
        r2.setDrawable(x0.e(R.drawable.shape_playlist_divider_gray));
        this.c.i.addItemDecoration(r2);
        this.c.d.setBackgroundColor(-1);
        this.c.k.setBackgroundResource(R.drawable.shape_ff4a6d_round_rect);
        this.c.k.setTextColor(-1);
        this.c.f.setBackgroundColor(-1);
        this.c.o.setTextColor(-6710887);
        this.c.l.setBackgroundResource(R.drawable.shape_ff4a6d_round_rect);
        this.c.l.setTextColor(-1);
        this.c.o.setCompoundDrawablesWithIntrinsicBounds(R.drawable.selector_rb_playlist_white, 0, 0, 0);
        return;
    L5:
        i r3 = new i(this.a, 1);
        r3.setDrawable(x0.e(R.drawable.shape_playlist_divider));
        this.c.i.addItemDecoration(r3);
    }

    public void Bc() {
        this.c.m.setText(R.string.btn_playlist_edit);
        this.c.f.setVisibility(8);
        this.c.d.setVisibility(0);
        MusicHelper.i(new a(this));
    }

    public void F4() {
        b r0 = this.d;
        if (r0 == null) goto L6;
        r0.notifyDataSetChanged();
        return;
    }

    public View getTitleBar() {
        return this.c.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r4) {
        if (r4.getId() != R.id.tv_edit) goto L14;
        b r5 = this.d;
        if (r5 == null) goto L51;
        r5.s();
        if (this.d.t() == false) goto L9;
        this.c.m.setText(R.string.cancel);
        this.c.f.setVisibility(0);
        this.c.d.setVisibility(8);
        this.c.o.setSelected(false);
        setDeleteBtn(0);
        return;
    L9:
        this.c.m.setText(R.string.btn_playlist_edit);
        this.c.f.setVisibility(8);
        this.c.d.setVisibility(0);
        Iterator<MusicPlaylistDBBean> r6 = this.f.iterator();
    L11:
        if (r6.hasNext() == false) goto L63;
        r6.next().setSelected(false);
        goto L11
    L63:
        return;
    L51:
        return;
    L14:
        if (r4.getId() != R.id.iv_back) goto L19;
        com.yy.hiyo.channel.component.music.playlist.a r7 = this.g;
        if (r7 == null) goto L53;
        r7.clickBack();
        return;
    L53:
        return;
    L19:
        if (r4.getId() != R.id.tv_add_music) goto L24;
        com.yy.hiyo.channel.component.music.playlist.a r8 = this.g;
        if (r8 == null) goto L55;
        r8.P0();
        return;
    L55:
        return;
    L24:
        if (r4.getId() != R.id.tv_selectall) goto L27;
        Ac();
        return;
    L27:
        if (r4.getId() != R.id.tv_delete) goto L38;
        ArrayList r9 = new ArrayList();
        Iterator<MusicPlaylistDBBean> r0 = this.f.iterator();
    L30:
        if (r0.hasNext() == false) goto L34;
        MusicPlaylistDBBean r1 = r0.next();
        if (r1.isSelected() == false) goto L30;
        r9.add(r1);
        goto L30
    L34:
        com.yy.hiyo.channel.component.music.playlist.a r2 = this.g;
        if (r2 == null) goto L58;
        r2.AJ(r9);
        return;
    L58:
        return;
    L38:
        if (r4.getId() != R.id.tv_search) goto L60;
        com.yy.hiyo.channel.component.music.playlist.a r10 = this.g;
        if (r10 == null) goto L61;
        b r3 = this.d;
        if (r3 == null) goto L62;
        r10.t5(r3.t());
        return;
    L62:
        return;
    L61:
        return;
    }

    public void uc(MusicPlaylistDBBean r2) {
        if (r2 == null) goto L5;
        r2.setSelected(!r2.isSelected());
        xc();
        return;
    }

    public void xc() {
        Iterator<MusicPlaylistDBBean> r0 = this.f.iterator();
        boolean r1 = false;
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r0.next().isSelected() == false) goto L4;
        r2 = r2 + 1;
        goto L4
    L8:
        YYTextView r3 = this.c.o;
        if (r2 != this.f.size()) goto L11;
        r1 = true;
    L11:
        r3.setSelected(r1);
        setDeleteBtn(r2);
        F4();
    }
}
