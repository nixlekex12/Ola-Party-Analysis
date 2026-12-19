package com.yy.hiyo.channel.component.music.searchmusic;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.i;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.music.MusicHelper;
import com.yy.hiyo.channel.component.music.addmusic.e;
import com.yy.hiyo.channel.databinding.k4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class d extends YYFrameLayout implements e {
    private Context a;
    private k4 b;
    private List<MusicPlaylistDBBean> c;
    private List<MusicPlaylistDBBean> d;
    private com.yy.hiyo.channel.component.music.addmusic.a f;
    private com.yy.hiyo.channel.component.music.searchmusic.b g;
    private boolean h;

    class a implements View.OnClickListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (d.gc(this.a) == null) goto L6;
            d.gc(this.a).Wt(this.a.getSourceList());
            return;
        }
    }

    class b implements TextWatcher {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.toString().length() <= 0) goto L6;
            YYFrameLayout r0 = d.hc(this.a).c;
            int r1 = 0;
        L7:
            r0.setVisibility(r1);
            d.jc(this.a, r3.toString());
            return;
        L6:
            r0 = d.hc(this.a).c;
            r1 = 8;
            goto L7
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            d.hc(this.a).d.setText("");
        }
    }

    public d(Context r2, List<MusicPlaylistDBBean> r3, com.yy.hiyo.channel.component.music.searchmusic.b r4) {
        super(r2);
        this.h = MusicHelper.n();
        this.a = r2;
        this.g = r4;
        ArrayList r5 = new ArrayList();
        this.c = r5;
        r5.addAll(r3);
        initView();
    }

    static /* synthetic */ com.yy.hiyo.channel.component.music.searchmusic.b gc(d r0) {
        return r0.g;
    }

    static /* synthetic */ k4 hc(d r0) {
        return r0.b;
    }

    private void initView() {
        k4 r0 = k4.c(LayoutInflater.from(this.a), this, true);
        this.b = r0;
        r0.b.setOnClickListener(new a(this));
        this.b.d.addTextChangedListener(new b(this));
        this.b.g.setLayoutManager(new LinearLayoutManager(this.a));
        ArrayList r1 = new ArrayList();
        this.d = r1;
        com.yy.hiyo.channel.component.music.addmusic.a r2 = new com.yy.hiyo.channel.component.music.addmusic.a(this.a, r1, this);
        this.f = r2;
        this.b.g.setAdapter(r2);
        this.b.c.setOnClickListener(new c(this));
        if (this.h == false) goto L5;
        this.b.i.setBackgroundColor(-1);
        this.b.h.setBackgroundColor(-1);
        this.b.b.setImageResource(R.drawable.tool_bar_back);
        this.b.d.setTextColor(-16055035);
        this.b.d.setHintTextColor(-6710887);
        Drawable r3 = x0.e(R.drawable.music_playlist_search).mutate();
        r3.setTint(-6710887);
        this.b.d.setCompoundDrawablesWithIntrinsicBounds(r3, null, null, null);
        this.b.f.setColorFilter(-3355444);
        i r4 = new i(this.a, 1);
        int r5 = R.drawable.shape_playlist_divider_gray;
    L6:
        r4.setDrawable(x0.e(r5));
        this.b.g.addItemDecoration(r4);
        return;
    L5:
        r4 = new i(this.a, 1);
        r5 = R.drawable.shape_playlist_divider;
        goto L6
    }

    static /* synthetic */ void jc(d r0, String r1) {
        r0.lc(r1);
    }

    private void lc(String r5) {
        this.d.clear();
        if ("".equals(r5) == false) goto L6;
        this.f.z(null);
        this.f.notifyDataSetChanged();
        mc();
        return;
    L6:
        Iterator<MusicPlaylistDBBean> r0 = this.c.iterator();
    L8:
        if (r0.hasNext() == false) goto L15;
        MusicPlaylistDBBean r1 = r0.next();
        String r2 = r1.getMusicName();
        if (p1.E(r2) == true) goto L8;
        if (r2.toLowerCase().contains(r5) == false) goto L8;
        this.d.add(r1);
        goto L8
    L15:
        if (this.d.size() != 0) goto L17;
        mc();
    L18:
        this.f.z(r5);
        this.f.notifyDataSetChanged();
        return;
    L17:
        this.b.h.hideAllStatus();
        goto L18
    }

    private void mc() {
        this.b.h.showNoDataCenter();
        this.b.h.findViewById(R.id.status_frame).setBackgroundColor(x0.b(R.color.transparent));
        YYImageView r0 = (YYImageView) findViewById(R.id.icon_status);
        YYTextView r1 = (YYTextView) findViewById(R.id.text_status);
        r1.setText(x0.k(R.string.tips_playlist_nomusic));
        if (this.h == false) goto L5;
        r0.setBackgroundResource(R.drawable.playlist_empty_gray);
        int r2 = -3355444;
    L6:
        r1.setTextColor(r2);
        return;
    L5:
        r0.setBackgroundResource(R.drawable.playlist_empty);
        r2 = x0.b(R.color.white);
        goto L6
    }

    public List<MusicPlaylistDBBean> getSourceList() {
        return this.c;
    }

    public View getTitleBar() {
        return this.b.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.music.addmusic.e
    public void j2(boolean r4, int r5) {
        List<MusicPlaylistDBBean> r6 = this.d;
        if (r6 != null) goto L5;
        return;
    L5:
        if (r5 < r6.size()) goto L7;
        return;
    L7:
        if (this.c == null) goto L39;
        MusicPlaylistDBBean r7 = this.d.get(r5);
        if (r7 == null) goto L40;
        com.yy.hiyo.channel.component.music.addmusic.a r8 = this.f;
        if (r8 != null) goto L13;
    L18:
        Iterator<MusicPlaylistDBBean> r9 = this.c.iterator();
    L20:
        if (r9.hasNext() == false) goto L43;
        MusicPlaylistDBBean r0 = r9.next();
        if (r0 == null) goto L20;
        if (TextUtils.isEmpty(r7.getMusicName()) == true) goto L20;
        if (r7.getMusicName().equals(r0.getMusicName()) == false) goto L20;
        r0.setSelected(r7.isSelected());
        goto L20
    L43:
        return;
    L13:
        if (r8.t() == true) goto L18;
        com.yy.hiyo.channel.component.music.searchmusic.b r10 = this.g;
        if (r10 == null) goto L41;
        r10.Da(r7);
        return;
    L41:
        return;
    L40:
        return;
    }

    public void onHidden() {
        a0.a((Activity) getContext());
    }

    public void onShown() {
        if (this.f.getItemCount() != 0) goto L6;
        this.b.d.requestFocus();
        a0.e((Activity) getContext(), this.b.d);
        return;
    }

    public void setSelectMode(boolean r2) {
        com.yy.hiyo.channel.component.music.addmusic.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.w(r2);
        return;
    }
}
