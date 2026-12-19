package com.yy.hiyo.channel.plugins.micup.panel.leadsing;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.live.party.R;
import com.yy.base.featurelog.d;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.plugins.micup.interfaces.f;
import com.yy.weight.image.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MicUpAudienceLeadSingView extends BaseMicUpLeadSingView implements View.OnClickListener, f {
    private com.yy.hiyo.channel.plugins.micup.panel.c k;
    private CircleImageView l;
    private YYTextView m;
    private RecycleImageView n;
    private YYTextView o;
    private YYTextView p;
    private YYTextView q;

    public MicUpAudienceLeadSingView(Context r2) {
        this(r2, null);
    }

    public MicUpAudienceLeadSingView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MicUpAudienceLeadSingView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        setBackgroundResource(R.drawable.bg_mic_up_complete_panel);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.leadsing.BaseMicUpLeadSingView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        int r3 = r2.getId();
        if (r3 != R.id.iv_copyright) goto L8;
        w3(this.n, R.string.tips_mic_up_copy_right);
        return;
    L8:
        if (r3 != R.id.iv_rules) goto L14;
        com.yy.hiyo.channel.plugins.micup.panel.c r4 = this.k;
        if (r4 == null) goto L15;
        r4.g();
        return;
    L15:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.f
    public void onDestroy() {
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.leadsing.BaseMicUpLeadSingView, com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        s3();
        super.onDetachedFromWindow();
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.leadsing.BaseMicUpLeadSingView
    protected void r3(Context r2) {
        View r3 = LayoutInflater.from(r2).inflate(R.layout.layout_mic_up_audience_lead_sing_channel, this);
        this.l = (CircleImageView) r3.findViewById(R.id.iv_avatar);
        this.m = (YYTextView) r3.findViewById(R.id.tv_song_name);
        this.n = (RecycleImageView) r3.findViewById(R.id.iv_copyright);
        this.o = (YYTextView) r3.findViewById(R.id.tv_singer_name);
        this.p = (YYTextView) r3.findViewById(R.id.tv_first_lyric);
        this.q = (YYTextView) r3.findViewById(R.id.tv_second_lyric);
        ((RecycleImageView) r3.findViewById(R.id.iv_rules)).setOnClickListener(this);
        this.n.setOnClickListener(this);
    }

    @UiThread
    public void setCurrentRound(int r1) {
        setProgress(r1);
    }

    @UiThread
    public void setMaxRound(int r1) {
        setMaxProgress(r1);
    }

    public void setUICallback(com.yy.hiyo.channel.plugins.micup.panel.c r1) {
        this.k = r1;
    }

    @UiThread
    public void y3(@NonNull com.yy.hiyo.channel.plugins.micup.bean.f r6) {
        if (r6 != null) goto L6;
        d.a("FTMicUpPanel", "audience updateSongInfo songInfo == null.", new Object[0]);
        return;
    L6:
        g.S(this.l, r6.c, R.drawable.icon_avatar_default_male, R.drawable.icon_avatar_default_male);
        this.m.setText(r6.d);
        this.o.setText(r6.b);
        this.p.setText("");
        this.q.setText("");
        List<String> r7 = r6.g;
        if (r.f(r7) == false) goto L9;
        return;
    L9:
        int r1 = r7.size();
        int r2 = 0;
    L10:
        if (r2 >= r1) goto L18;
        if (r2 != 0) goto L15;
        String r3 = r7.get(0);
        YYTextView r4 = this.p;
    L13:
        r4.setText(r3);
        r2 = r2 + 1;
        goto L10
    L15:
        if (r2 != 1) goto L21;
        r3 = r7.get(1);
        r4 = this.q;
        goto L13
    L21:
        return;
    }
}
