package com.yy.hiyo.channel.plugins.micup.result;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public class MicUpResultPage extends BaseMicUpResultPage implements View.OnClickListener {
    private CircleImageView f;
    private YYTextView g;
    private YYTextView h;
    private YYTextView i;
    private YYTextView j;
    private RecyclerView k;
    private YYTextView l;
    private YYTextView m;
    private RecycleImageView n;
    private d o;
    private CountDownTimer p;

    class a extends CountDownTimer {
        final /* synthetic */ MicUpResultPage a;

        a(MicUpResultPage r1, long r2, long r4) {
            this.a = r1;
            super(r2, r4);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            o r0 = this.a.d;
            if (r0 == null) goto L6;
            r0.R0();
            return;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r4) {
            if (MicUpResultPage.v3(this.a) == null) goto L6;
            MicUpResultPage.v3(this.a).setText(x0.k(R.string.play_again) + " " + (r4 / 1000) + "s");
            return;
        }
    }

    public MicUpResultPage(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public MicUpResultPage(Context r1, boolean r2) {
        super(r1);
        w3(r1, r2);
        y3();
    }

    static /* synthetic */ YYTextView v3(MicUpResultPage r0) {
        return r0.l;
    }

    private void w3(Context r2, boolean r3) {
        View r4 = LayoutInflater.from(r2).inflate(R.layout.layout_mic_up_result_page_channel, this);
        this.f = (CircleImageView) r4.findViewById(R.id.iv_avatar);
        this.g = (YYTextView) r4.findViewById(R.id.tv_nick);
        this.h = (YYTextView) r4.findViewById(R.id.tv_rank);
        this.i = (YYTextView) r4.findViewById(R.id.tv_mic_num);
        this.j = (YYTextView) r4.findViewById(R.id.tv_score);
        this.k = (RecyclerView) r4.findViewById(R.id.rank_list);
        YYTextView r0 = (YYTextView) r4.findViewById(R.id.tv_play_again);
        this.l = r0;
        r0.setOnClickListener(this);
        YYTextView r1 = (YYTextView) r4.findViewById(R.id.tv_share);
        this.m = r1;
        r1.setOnClickListener(this);
        if (r3 == false) goto L5;
        int r5 = R.id.iv_bottom_close;
    L6:
        this.n = (RecycleImageView) r4.findViewById(r5);
        this.n.setVisibility(0);
        this.n.setOnClickListener(this);
        return;
    L5:
        r5 = R.id.iv_top_close;
        goto L6
    }

    private void y3() {
        d r0 = new d();
        this.o = r0;
        this.k.setAdapter(r0);
    }

    private void z3() {
        CountDownTimer r0 = this.p;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.p = new a(this, 8500, 1000).start();
    }

    @Override // com.yy.hiyo.channel.plugins.micup.result.BaseMicUpResultPage, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r4 = r3.getId();
        if (r4 != R.id.tv_play_again) goto L10;
        o r5 = this.d;
        if (r5 == null) goto L30;
        r5.Q0();
        return;
    L30:
        return;
    L10:
        if (r4 != R.id.tv_share) goto L21;
        CountDownTimer r6 = this.p;
        if (r6 == null) goto L14;
        r6.cancel();
    L14:
        o r7 = this.d;
        if (r7 == null) goto L17;
        r7.O0();
    L17:
        YYTextView r8 = this.l;
        if (r8 == null) goto L32;
        r8.setText(x0.k(R.string.play_again));
        return;
    L32:
        return;
    L21:
        if (r4 != R.id.iv_bottom_close) goto L23;
    L26:
        o r9 = this.d;
        if (r9 == null) goto L35;
        r9.c();
        return;
    L35:
        return;
    L23:
        if (r4 == R.id.iv_top_close) goto L26;
        com.yy.base.featurelog.d.a("FTMicUpResult", "cannot handle this onClick: %s", new Object[]{Integer.valueOf(r4)});
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        CountDownTimer r0 = this.p;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        super.onDetachedFromWindow();
    }

    @Override // com.yy.hiyo.channel.plugins.micup.result.BaseMicUpResultPage
    @UiThread
    public void s3(@NonNull com.yy.hiyo.channel.plugins.micup.bean.d r4) {
        CircleImageView r0 = this.f;
        if (r0 == null) goto L5;
        com.yy.base.imageloader.g.S(r0, r4.c, R.drawable.icon_avatar_default_male, R.drawable.icon_avatar_default_male);
    L5:
        YYTextView r1 = this.g;
        if (r1 == null) goto L8;
        r1.setText(r4.d);
    L8:
        YYTextView r2 = this.h;
        if (r2 == null) goto L11;
        r2.setText(String.valueOf(r4.b));
    L11:
        YYTextView r3 = this.i;
        if (r3 == null) goto L14;
        r3.setText(String.valueOf(r4.e));
    L14:
        YYTextView r5 = this.j;
        if (r5 == null) goto L18;
        r5.setText(String.valueOf(r4.f));
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.result.BaseMicUpResultPage
    @UiThread
    public void t3(@NonNull List<com.yy.hiyo.channel.plugins.micup.bean.d> r4) {
        com.yy.base.featurelog.d.b("FTMicUpResult", "render rank list: %s", new Object[]{r4});
        if (r.f(r4) == false) goto L5;
        return;
    L5:
        d r0 = this.o;
        if (r0 == null) goto L8;
        r0.setData(r4);
    L8:
        z3();
    }
}
