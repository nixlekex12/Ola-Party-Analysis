package com.yy.hiyo.ktvtool.list.musiclibrary.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.weight.image.RoundConerImageView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class KTVMusicItemAdapter extends RecyclerView.Adapter<f> {
    public Context i;
    public Set<String> j;
    public e k;
    public g l;
    public List<KTVMusicInfo> m;
    private int n;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FromType {
    }

    class a implements View.OnClickListener {
        final /* synthetic */ KTVMusicItemAdapter a;

        a(KTVMusicItemAdapter r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            g r2 = this.a.l;
            if (r2 == null) goto L6;
            r2.U();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ KTVMusicItemAdapter a;

        b(KTVMusicItemAdapter r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            g r2 = this.a.l;
            if (r2 == null) goto L6;
            r2.p0();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ KTVMusicItemAdapter a;

        c(KTVMusicItemAdapter r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            g r2 = this.a.l;
            if (r2 == null) goto L6;
            r2.c0();
            return;
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ KTVMusicInfo a;
        final /* synthetic */ KTVMusicItemAdapter b;

        d(KTVMusicItemAdapter r1, KTVMusicInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            e r3 = this.b.k;
            if (r3 == null) goto L6;
            r3.e3(this.a);
            return;
        }
    }

    public interface e {
        void e3(KTVMusicInfo r1);
    }

    public class f extends RecyclerView.a0 {
        public YYTextView b;
        public YYTextView c;
        public YYTextView d;
        public YYTextView f;
        public ViewGroup g;
        public ConstraintLayout h;
        public RoundConerImageView i;
        private YYTextView j;
        private YYTextView k;
        private YYTextView l;
        private YYImageView m;
        private YYTextView n;
        private View o;
        final /* synthetic */ KTVMusicItemAdapter p;

        public f(KTVMusicItemAdapter r1, View r2) {
            this.p = r1;
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.tv_singer);
            this.c = (YYTextView) r2.findViewById(R.id.tv_bottom);
            this.d = (YYTextView) r2.findViewById(R.id.tv_btn_sing);
            this.f = (YYTextView) r2.findViewById(R.id.tv_name);
            this.i = (RoundConerImageView) r2.findViewById(R.id.rviv_cover);
            this.h = (ConstraintLayout) r2.findViewById(R.id.cl_item);
            this.g = (ViewGroup) r2.findViewById(R.id.layout_tab);
            this.j = (YYTextView) r2.findViewById(R.id.tv_tab_1);
            this.k = (YYTextView) r2.findViewById(R.id.tv_tab_2);
            this.l = (YYTextView) r2.findViewById(R.id.tv_tab_3);
            this.m = (YYImageView) r2.findViewById(R.id.iv_crown);
            this.n = (YYTextView) r2.findViewById(R.id.tv_ranking);
            this.o = r2.findViewById(R.id.rank_label);
        }

        static /* synthetic */ YYTextView s(f r0) {
            return r0.j;
        }

        static /* synthetic */ YYTextView t(f r0) {
            return r0.k;
        }

        static /* synthetic */ YYTextView u(f r0) {
            return r0.l;
        }

        static /* synthetic */ View v(f r0) {
            return r0.o;
        }

        static /* synthetic */ YYImageView w(f r0) {
            return r0.m;
        }

        static /* synthetic */ YYTextView x(f r0) {
            return r0.n;
        }
    }

    public interface g {
        boolean G0();

        void U();

        void c0();

        void p0();
    }

    public KTVMusicItemAdapter(Context r2, int r3) {
        this.i = r2;
        this.j = new HashSet();
        ArrayList r4 = new ArrayList();
        this.m = r4;
        this.n = r3;
        if (r3 != 1) goto L6;
        r4.add(KTVMusicInfo.newBuilder().B());
        return;
    }

    public List<KTVMusicInfo> getData() {
        return this.m;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (r.f(this.m) == false) goto L5;
        return 0;
    L5:
        return this.m.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        r((f) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NonNull f r8, int r9) {
        KTVMusicInfo r0 = this.m.get(r9);
        if (r9 != (this.m.size() - 1)) goto L5;
        r8.c.setVisibility(0);
    L6:
        if (r0 != null) goto L8;
    L33:
        r8.d.setOnClickListener(new d(this, r0));
        return;
    L8:
        if (TextUtils.isEmpty(r0.getSongId()) == true) goto L10;
        r8.h.setVisibility(0);
        r8.g.setVisibility(8);
    L17:
        com.yy.base.imageloader.g.R(r8.i, r0.getCoverImageUrl() + x1.s(75), R.drawable.icon_song_cover_default);
        r8.f.setText(r0.getSongName());
        r8.b.setText(r0.getArtistName());
        r8.d.setSelected(r0.isRequested());
        if (r0.isRequested() == false) goto L20;
        YYTextView r1 = r8.d;
        int r5 = R.string.btn_ktv_requested;
    L21:
        r1.setText(x0.k(r5));
        if (this.n == 5) goto L24;
    L32:
        f.w(r8).setVisibility(8);
        f.x(r8).setVisibility(8);
        goto L33
    L24:
        if (r9 > 2) goto L32;
        f.w(r8).setVisibility(0);
        f.x(r8).setVisibility(0);
        if (r9 != 0) goto L29;
        f.x(r8).setText("1");
        f.x(r8).setBackgroundResource(R.drawable.ktv_ranking_1);
        YYImageView r10 = f.w(r8);
        int r2 = R.drawable.ktv_ranking_crown_1;
    L28:
        r10.setImageResource(r2);
        goto L33
    L29:
        if (1 != r9) goto L31;
        f.x(r8).setText("2");
        f.x(r8).setBackgroundResource(R.drawable.ktv_ranking_2);
        r10 = f.w(r8);
        r2 = R.drawable.ktv_ranking_crown_2;
        goto L28
    L31:
        f.x(r8).setText("3");
        f.x(r8).setBackgroundResource(R.drawable.ktv_ranking_3);
        r10 = f.w(r8);
        r2 = R.drawable.ktv_ranking_crown_3;
        goto L28
    L20:
        r1 = r8.d;
        r5 = R.string.btn_sing;
        goto L21
    L10:
        r8.h.setVisibility(8);
        r8.g.setVisibility(0);
        f.s(r8).setCompoundDrawablesWithIntrinsicBounds(null, this.i.getResources().getDrawable(R.drawable.ktv_songlist_ranking), null, null);
        f.s(r8).setText(x0.k(R.string.title_ktv_ranking_ab));
        f.t(r8).setCompoundDrawablesWithIntrinsicBounds(null, this.i.getResources().getDrawable(R.drawable.ktv_songlist_singers), null, null);
        f.t(r8).setText(x0.k(R.string.title_ktv_singers));
        f.s(r8).setOnClickListener(new a(this));
        f.t(r8).setOnClickListener(new b(this));
        f.u(r8).setOnClickListener(new c(this));
        if (this.l == null) goto L17;
        View r3 = f.v(r8);
        if (this.l.G0() == false) goto L15;
        int r6 = 0;
    L16:
        r3.setVisibility(r6);
        goto L17
    L15:
        r6 = 8;
        goto L16
    L5:
        r8.c.setVisibility(8);
        goto L6
    }

    @NonNull
    public f s(@NonNull ViewGroup r3, int r4) {
        return new f(this, LayoutInflater.from(this.i).inflate(R.layout.item_song_library_channel, r3, false));
    }

    public void setData(List<KTVMusicInfo> r4) {
        if (r.f(r4) == true) goto L23;
        this.j.clear();
        Iterator<KTVMusicInfo> r0 = r4.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        KTVMusicInfo r1 = r0.next();
        if (this.j.contains(r1.getSongId()) == false) goto L6;
        r0.remove();
        goto L6
    L10:
        this.m.clear();
        if (this.n != 1) goto L14;
        this.m.add(KTVMusicInfo.newBuilder().B());
    L14:
        if (r.f(r4) == true) goto L16;
        this.m.addAll(r4);
    L16:
        notifyDataSetChanged();
        return;
    }

    public void t(e r1) {
        this.k = r1;
    }

    public void u(g r1) {
        this.l = r1;
    }
}
