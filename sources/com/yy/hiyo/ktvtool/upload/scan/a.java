package com.yy.hiyo.ktvtool.upload.scan;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundConerImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a extends RecyclerView.Adapter<b> {
    private Context i;
    private List<MusicPlaylistDBBean> j;
    private c k;

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.upload.scan.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC2011a implements View.OnClickListener {
        final /* synthetic */ MusicPlaylistDBBean a;
        final /* synthetic */ a b;

        ViewOnClickListenerC2011a(a r1, MusicPlaylistDBBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (a.r(this.b) == null) goto L6;
            a.r(this.b).L1(this.a);
            return;
        }
    }

    public class b extends RecyclerView.a0 {
        public YYTextView b;
        public YYTextView c;
        public YYTextView d;
        public RoundConerImageView f;
        final /* synthetic */ a g;

        public b(a r1, View r2) {
            this.g = r1;
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.tv_singer);
            this.c = (YYTextView) r2.findViewById(R.id.tv_btn_sing);
            this.d = (YYTextView) r2.findViewById(R.id.tv_name);
            this.f = (RoundConerImageView) r2.findViewById(R.id.rviv_cover);
        }
    }

    public interface c {
        void L1(MusicPlaylistDBBean r1);
    }

    public a(Context r1) {
        this.i = r1;
        this.j = new ArrayList();
    }

    static /* synthetic */ c r(a r0) {
        return r0.k;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        s((b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public void s(@NonNull b r4, int r5) {
        MusicPlaylistDBBean r6 = this.j.get(r5);
        if (r6 == null) goto L5;
        g.R(r4.f, "", R.drawable.icon_song_cover_default);
        r4.d.setText(r6.getMusicName());
        r4.b.setText(r6.getSinger());
        r4.c.setVisibility(8);
    L5:
        r4.itemView.setOnClickListener(new ViewOnClickListenerC2011a(this, r6));
    }

    public void setData(List<MusicPlaylistDBBean> r2) {
        this.j.clear();
        this.j.addAll(r2);
        notifyDataSetChanged();
    }

    @NonNull
    public b t(@NonNull ViewGroup r3, int r4) {
        return new b(this, LayoutInflater.from(this.i).inflate(R.layout.item_song_library_channel, r3, false));
    }

    public void u(c r1) {
        this.k = r1;
    }
}
