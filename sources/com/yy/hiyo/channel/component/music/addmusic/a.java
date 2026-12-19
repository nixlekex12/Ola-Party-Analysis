package com.yy.hiyo.channel.component.music.addmusic;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class a extends com.yy.hiyo.channel.component.music.playlist.b {
    private e n;
    private String o;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.music.addmusic.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC1326a implements View.OnClickListener {
        final /* synthetic */ MusicPlaylistDBBean a;
        final /* synthetic */ com.yy.hiyo.channel.component.music.playlist.b.C1330b b;
        final /* synthetic */ int c;
        final /* synthetic */ a d;

        ViewOnClickListenerC1326a(a r1, MusicPlaylistDBBean r2, com.yy.hiyo.channel.component.music.playlist.b.C1330b r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (a.x(this.d) == false) goto L6;
            boolean r4 = this.a.isSelected();
            this.b.g.setSelected(!r4);
            this.a.setSelected(!r4);
        L6:
            if (a.y(this.d) == null) goto L9;
            a.y(this.d).j2(this.a.isSelected(), this.c);
            return;
        }
    }

    public a(Context r1, List<MusicPlaylistDBBean> r2, e r3) {
        this.i = r1;
        this.j = r2;
        this.n = r3;
    }

    static /* synthetic */ boolean x(a r0) {
        return r0.l;
    }

    static /* synthetic */ e y(a r0) {
        return r0.n;
    }

    @Override // com.yy.hiyo.channel.component.music.playlist.b, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        u((com.yy.hiyo.channel.component.music.playlist.b.C1330b) r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.music.playlist.b
    public void u(@NonNull com.yy.hiyo.channel.component.music.playlist.b.C1330b r7, int r8) {
        MusicPlaylistDBBean r0 = this.j.get(r8);
        r7.c.setText(r0.getMusicName());
        if (p1.E(r0.getSinger()) == true) goto L5;
        YYTextView r1 = r7.d;
        String r2 = r0.getSinger();
    L6:
        r1.setText(r2);
        if (this.l == false) goto L9;
        r7.g.setVisibility(0);
        r7.g.setSelected(r0.isSelected());
    L11:
        if (this.m == false) goto L13;
        r7.c.setTextColor(-16055035);
        YYTextView r3 = r7.d;
        int r4 = -6710887;
    L14:
        r3.setTextColor(r4);
        r7.b.setOnClickListener(new ViewOnClickListenerC1326a(this, r0, r7, r8));
        if (this.o == null) goto L30;
        String r9 = r0.getMusicName();
        SpannableString r5 = new SpannableString(r9);
        Matcher r10 = Pattern.compile(this.o, 2).matcher(r9);     // Catch: Exception -> L22
    L19:
        if (r10.find() == false) goto L24;
        String r6 = r10.group();     // Catch: Exception -> L22
        r5.setSpan(new ForegroundColorSpan(Color.parseColor("#fed778")), r10.start(), r10.start() + r6.length(), 33);     // Catch: Exception -> L22
    L24:
        r7.c.setText(r5);
        return;
    L22:
        e = move-exception;
        m.l("AddMusicAdapter", e.toString(), new Object[0]);
        goto L24
    L30:
        return;
    L13:
        r7.c.setTextColor(Color.parseColor("#ffffff"));
        r3 = r7.d;
        r4 = Color.parseColor("#80ffffff");
        goto L14
    L9:
        r7.g.setVisibility(8);
        goto L11
    L5:
        r1 = r7.d;
        r2 = x0.k(R.string.title_unknown);
        goto L6
    }

    public void z(String r1) {
        this.o = r1;
    }
}
