package com.yy.hiyo.channel.component.music.playlist;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.component.music.MusicHelper;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class b extends RecyclerView.Adapter<C1330b> {
    protected Context i;
    protected List<MusicPlaylistDBBean> j;
    private com.yy.hiyo.channel.component.music.playlist.a k;
    protected boolean l;
    protected final boolean m;

    class a implements View.OnClickListener {
        final /* synthetic */ MusicPlaylistDBBean a;
        final /* synthetic */ b b;

        a(b r1, MusicPlaylistDBBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            b r3 = this.b;
            boolean r0 = r3.l;
            com.yy.hiyo.channel.component.music.playlist.a r4 = b.r(r3);
            if (r0 == false) goto L5;
            r4.be(this.a);
            return;
        L5:
            r4.zc(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.music.playlist.b$b, reason: collision with other inner class name */
    protected class C1330b extends RecyclerView.a0 {
        public View b;
        public YYTextView c;
        public YYTextView d;
        public YYImageView f;
        public YYImageView g;
        public YYTextView h;
        final /* synthetic */ b i;

        public C1330b(b r1, View r2) {
            this.i = r1;
            super(r2);
            this.b = r2;
            this.c = (YYTextView) r2.findViewById(R.id.tv_name);
            this.d = (YYTextView) r2.findViewById(R.id.tv_content);
            this.f = (YYImageView) r2.findViewById(R.id.svga_playing);
            this.g = (YYImageView) r2.findViewById(R.id.iv_select);
            this.h = (YYTextView) r2.findViewById(R.id.tv_name_tag);
        }
    }

    public b() {
        this.m = MusicHelper.n();
    }

    public b(Context r2, List<MusicPlaylistDBBean> r3, com.yy.hiyo.channel.component.music.playlist.a r4) {
        this.m = MusicHelper.n();
        this.i = r2;
        this.k = r4;
        this.j = r3;
    }

    static /* synthetic */ com.yy.hiyo.channel.component.music.playlist.a r(b r0) {
        return r0.k;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r1) {
        return super.getItemViewType(r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        u((C1330b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return v(r1, r2);
    }

    public void s() {
        this.l = !this.l;
        notifyDataSetChanged();
    }

    public boolean t() {
        return this.l;
    }

    public void u(@NonNull C1330b r5, int r6) {
        MusicPlaylistDBBean r7 = this.j.get(r6);
        r5.c.setText(r7.getMusicName());
        r5.d.setText(r7.getSinger());
        if (TextUtils.isEmpty(r7.getChatThemeTag()) == true) goto L5;
        r5.h.setVisibility(0);
        r5.h.setText(r7.getChatThemeTag());
    L7:
        if (this.l == false) goto L9;
        r5.g.setVisibility(0);
        r5.g.setSelected(r7.isSelected());
    L11:
        if (MusicHelper.f() != r7) goto L18;
        if (this.m == false) goto L15;
        r5.c.setTextColor(-16593771);
        r5.d.setTextColor(-6710887);
        r5.f.setColorFilter(-16593771);
    L16:
        r5.f.setVisibility(0);
    L29:
        r5.b.setOnClickListener(new a(this, r7));
        return;
    L15:
        r5.c.setTextColor(Color.parseColor("#18ffff"));
        r5.d.setTextColor(Color.parseColor("#8018ffff"));
        goto L16
    L18:
        if (r7.isFileExist() == false) goto L24;
        if (this.m == false) goto L22;
        r5.c.setTextColor(-16055035);
        r5.d.setTextColor(-6710887);
    L28:
        r5.f.setVisibility(8);
        goto L29
    L22:
        r5.c.setTextColor(Color.parseColor("#ffffff"));
        YYTextView r0 = r5.d;
        int r1 = Color.parseColor("#80ffffff");
    L27:
        r0.setTextColor(r1);
        goto L28
    L24:
        if (this.m == false) goto L26;
        r5.c.setTextColor(1292567813);
        r0 = r5.d;
        r1 = 1301911961;
        goto L27
    L26:
        r5.c.setTextColor(Color.parseColor("#4dffffff"));
        r0 = r5.d;
        r1 = Color.parseColor("#4dffffff");
        goto L27
    L9:
        r5.g.setVisibility(8);
        goto L11
    L5:
        r5.h.setVisibility(8);
        goto L7
    }

    @NonNull
    public C1330b v(@NonNull ViewGroup r3, int r4) {
        C1330b r5 = new C1330b(this, View.inflate(this.i, R.layout.item_music_playlist_channel, null));
        if (this.m == false) goto L5;
        YYImageView r6 = r5.g;
        int r0 = R.drawable.selector_rb_playlist_white;
    L6:
        r6.setImageResource(r0);
        return r5;
    L5:
        r6 = r5.g;
        r0 = R.drawable.selector_rb_playlist;
        goto L6
    }

    public void w(boolean r1) {
        this.l = r1;
        notifyDataSetChanged();
    }
}
