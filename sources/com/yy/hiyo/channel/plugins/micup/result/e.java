package com.yy.hiyo.channel.plugins.micup.result;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public class e extends BaseMicUpResultPage implements View.OnClickListener {
    private RecycleImageView f;
    private MicUpResultItemView g;
    private MicUpResultItemView h;
    private MicUpResultItemView i;
    private RecyclerView j;
    private YYLinearLayout k;
    private d l;

    public e(Context r1, boolean r2) {
        super(r1);
        v3(r1, r2);
        w3();
    }

    private void v3(Context r2, boolean r3) {
        View r4 = LayoutInflater.from(r2).inflate(R.layout.layout_mic_up_audience_page_channel, this);
        if (r3 == false) goto L5;
        int r5 = R.id.iv_bottom_close;
    L6:
        this.f = (RecycleImageView) r4.findViewById(r5);
        this.f.setVisibility(0);
        this.f.setOnClickListener(this);
        this.g = (MicUpResultItemView) r4.findViewById(R.id.item_first);
        this.h = (MicUpResultItemView) r4.findViewById(R.id.item_second);
        MicUpResultItemView r6 = (MicUpResultItemView) r4.findViewById(R.id.item_third);
        this.i = r6;
        r6.s3();
        this.j = (RecyclerView) r4.findViewById(R.id.rank_list);
        this.k = (YYLinearLayout) r4.findViewById(R.id.ll_share_container);
        return;
    L5:
        r5 = R.id.iv_top_close;
        goto L6
    }

    private void w3() {
        d r0 = new d();
        this.l = r0;
        this.j.setAdapter(r0);
    }

    private void y3(int r2) {
        if (r2 != (-1)) goto L5;
        return;
    L5:
        o r0 = this.d;
        if (r0 == null) goto L9;
        r0.P0(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.result.BaseMicUpResultPage, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        int r3 = r2.getId();
        if (r3 != R.id.iv_bottom_close) goto L7;
    L10:
        o r4 = this.d;
        if (r4 == null) goto L15;
        r4.c();
        return;
    L15:
        return;
    L7:
        if (r3 == R.id.iv_top_close) goto L10;
        y3(ShareChannelIdDef.b(r3));
    }

    @Override // com.yy.hiyo.channel.plugins.micup.result.BaseMicUpResultPage
    public void r3(@NonNull List<com.yy.hiyo.channel.plugins.micup.bean.d> r8) {
        com.yy.base.featurelog.d.b("FTMicUpResult", "audience page renderHeader: %s", new Object[]{r8});
        if (r.f(r8) == false) goto L5;
        return;
    L5:
        int r1 = r8.size();
        int r4 = 0;
    L6:
        if (r4 >= r1) goto L23;
        if (r4 != 0) goto L12;
        com.yy.hiyo.channel.plugins.micup.bean.d r5 = r8.get(0);
        if (r5 == null) goto L22;
        MicUpResultItemView r6 = this.g;
    L11:
        r6.t3(r5);
    L22:
        r4 = r4 + 1;
        goto L6
    L12:
        if (r4 != 1) goto L17;
        r5 = r8.get(1);
        if (r5 == null) goto L22;
        r6 = this.h;
        goto L11
    L17:
        if (r4 != 2) goto L21;
        r5 = r8.get(2);
        if (r5 == null) goto L22;
        r6 = this.i;
        goto L11
    L21:
        com.yy.base.featurelog.d.b("FTMicUpResult", "renderHeader error index: %d", new Object[]{Integer.valueOf(r4)});
        goto L22
    }

    @Override // com.yy.hiyo.channel.plugins.micup.result.BaseMicUpResultPage
    public void t3(List<com.yy.hiyo.channel.plugins.micup.bean.d> r4) {
        com.yy.base.featurelog.d.b("FTMicUpResult", "audience renderRankList: %s", new Object[]{r4});
        if (r.f(r4) == false) goto L8;
        RecyclerView r5 = this.j;
        if (r5 == null) goto L10;
        r5.setVisibility(8);
        return;
    L10:
        return;
    L8:
        this.l.setData(r4);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.result.BaseMicUpResultPage
    public void u3(List<com.yy.hiyo.share.base.a> r7) {
        com.yy.base.featurelog.d.b("FTMicUpResult", "audience renderShareChannelList: %s", new Object[]{r7});
        if (r.f(r7) == false) goto L5;
        return;
    L5:
        Iterator<com.yy.hiyo.share.base.a> r8 = r7.iterator();
    L7:
        if (r8.hasNext() == false) goto L30;
        com.yy.hiyo.share.base.a r1 = r8.next();
        if (r1 == null) goto L7;
        RecycleImageView r3 = new RecycleImageView(getContext());
        int r2 = r1.b();
        if (r2 == 0) goto L28;
        if (r2 != 1) goto L15;
        int r4 = R.id.share_platform_line;
        int r5 = R.drawable.ico_share_line;
    L29:
        r3.setId(r4);
        r3.setImageResource(r5);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(w0.d(40.0f), w0.d(40.0f));
        int r9 = w0.d(10.0f);
        r6.leftMargin = r9;
        r6.rightMargin = r9;
        r6.gravity = 17;
        this.k.addView(r3, r6);
        r3.setOnClickListener(this);
        goto L7
    L15:
        if (r2 != 2) goto L17;
        r4 = R.id.share_platform_whatsapp;
        r5 = R.drawable.ico_share_whatsapp;
        goto L29
    L17:
        if (r2 != 3) goto L19;
        r4 = R.id.share_platform_instagram;
        r5 = R.drawable.ico_share_ins;
        goto L29
    L19:
        if (r2 != 5) goto L21;
        r4 = R.id.share_platform_facebook;
        r5 = R.drawable.ico_share_facebook;
        goto L29
    L21:
        if (r2 == 9) goto L23;
        r4 = 0;
        r5 = 0;
        goto L29
    L23:
        r4 = R.id.share_platform_vk;
        r5 = R.drawable.ico_share_vk;
        goto L29
    L28:
        r4 = R.id.share_others;
        r5 = R.drawable.profile_share_others_nor;
        goto L29
    }
}
