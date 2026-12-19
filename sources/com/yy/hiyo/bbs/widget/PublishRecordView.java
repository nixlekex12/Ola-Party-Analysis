package com.yy.hiyo.bbs.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes6.dex */
public class PublishRecordView extends YYLinearLayout implements View.OnClickListener {
    private int a;
    private YYTextView b;
    private YYImageView c;
    private YYImageView d;
    private YYImageView f;
    private CircleProgress g;
    private YYTextView h;
    private YYImageView i;
    private YYLinearLayout j;
    private b k;
    private long l;
    private long m;

    static /* synthetic */ class a {
    }

    private class b implements Runnable {
        final /* synthetic */ PublishRecordView a;

        private b(PublishRecordView r1) {
            this.a = r1;
        }

        /* synthetic */ b(PublishRecordView r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = System.currentTimeMillis() - PublishRecordView.r(this.a);
            if (PublishRecordView.s(this.a) != 3) goto L7;
            PublishRecordView r2 = this.a;
            String r3 = "%s";
        L5:
            PublishRecordView.u(r2, r0, r3);
            return;
        L7:
            if (r0 > 60000) goto L9;
            r2 = this.a;
            r3 = "%s/01:00";
            goto L5
        L9:
            PublishRecordView.z(this.a);
        }
    }

    public PublishRecordView(Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        initView();
    }

    private void A(long r5, String r7) {
        this.i.postDelayed(this.k, 100);
        this.b.setText(String.format(r7, new Object[]{a1.w(r5)}));
        this.g.setSweepAngle(((r5 * 1.0f) / 60000.0f) * 360.0f);
    }

    private void B() {
        this.m = System.currentTimeMillis() - this.l;
        setRecordState(4);
        this.i.getHandler().removeCallbacks(this.k);
        this.i.setImageResource(R.drawable.icon_record_pause);
        this.h.setText(x0.k(R.string.click_recording_play));
    }

    private void C() {
        setRecordState(2);
        this.i.setImageResource(R.drawable.icon_record_pause);
        this.i.getHandler().removeCallbacks(this.k);
        this.h.setText(x0.k(R.string.click_recording_play));
    }

    private void D() {
        setRecordState(3);
        this.l = System.currentTimeMillis();
        this.i.setImageResource(R.drawable.icon_record_play);
        this.i.getHandler().post(this.k);
        this.h.setText(x0.k(R.string.click_recording_pause));
    }

    private void E() {
        setRecordState(1);
        this.c.setVisibility(8);
        this.j.setVisibility(0);
        if (this.k != null) goto L5;
        this.k = new b(this, null);
    L5:
        this.i.getHandler().post(this.k);
        this.l = System.currentTimeMillis();
        this.i.setImageResource(R.drawable.icon_record_ready);
        this.h.setText(x0.k(R.string.click_recording_end));
    }

    private void F() {
        this.j.setVisibility(8);
        this.c.setVisibility(0);
        this.b.setText("");
        this.h.setText(x0.k(R.string.click_recording));
    }

    private void H() {
        int r0 = this.a;
        if (r0 != 1) goto L6;
        B();
        return;
    L6:
        if (r0 != 2) goto L8;
    L13:
        D();
        return;
    L8:
        if (r0 == 4) goto L13;
        if (r0 != 3) goto L16;
        C();
        return;
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_record, this, true);
        this.b = (YYTextView) findViewById(R.id.tvRecordTime);
        this.c = (YYImageView) findViewById(R.id.imStartRecord);
        this.d = (YYImageView) findViewById(R.id.imRecordPlay);
        this.f = (YYImageView) findViewById(R.id.imRecordDelete);
        this.g = (CircleProgress) findViewById(R.id.recordProgress);
        this.h = (YYTextView) findViewById(R.id.tvRecordTip);
        this.j = (YYLinearLayout) findViewById(R.id.llRecord);
        this.i = (YYImageView) findViewById(R.id.imRecordState);
        this.c.setOnClickListener(this);
        this.i.setOnClickListener(this);
    }

    static /* synthetic */ long r(PublishRecordView r2) {
        return r2.l;
    }

    static /* synthetic */ int s(PublishRecordView r0) {
        return r0.a;
    }

    static /* synthetic */ void u(PublishRecordView r0, long r1, String r3) {
        r0.A(r1, r3);
    }

    static /* synthetic */ void z(PublishRecordView r0) {
        r0.B();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.imStartRecord) goto L6;
        E();
        return;
    L6:
        if (r3.getId() != R.id.imRecordState) goto L9;
        H();
        return;
    L9:
        if (r3.getId() != R.id.imRecordPlay) goto L12;
        return;
    L12:
        if (r3.getId() != R.id.imRecordDelete) goto L17;
        F();
        return;
    }

    public void setRecordState(int r1) {
        this.a = r1;
    }
}
