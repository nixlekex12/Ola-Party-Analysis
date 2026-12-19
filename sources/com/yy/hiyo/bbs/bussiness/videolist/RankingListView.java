package com.yy.hiyo.bbs.bussiness.videolist;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class RankingListView extends YYConstraintLayout {
    private RankingHeadView d;
    private RankingHeadView f;
    private RankingHeadView g;
    private View h;
    private YYTextView i;

    public RankingListView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public RankingListView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        LayoutInflater.from(r3).inflate(R.layout.layout_video_list_ranking, this);
        TypedArray r6 = r3.obtainStyledAttributes(r4, new int[]{R.attr.rankStyle});
        this.d = (RankingHeadView) findViewById(R.id.rhvHeader1);
        this.f = (RankingHeadView) findViewById(R.id.rhvHeader2);
        this.g = (RankingHeadView) findViewById(R.id.rhvHeader3);
        this.h = findViewById(R.id.viewBackground);
        this.i = (YYTextView) findViewById(R.id.tvTitle);
        setStyle(0);
        r6.recycle();
    }

    private void setStyle(int r5) {
        this.d.setStyle(r5);
        this.f.setStyle(r5);
        this.g.setStyle(r5);
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.d.getLayoutParams();
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) this.f.getLayoutParams();
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) this.g.getLayoutParams();
        if (r5 != 0) goto L5;
        setBackgroundColor(x0.b(R.color.color_050b15));
        this.h.setBackgroundColor(com.yy.base.utils.i.e("#3d034595"));
        this.i.setTextColor(x0.b(R.color.color_e6c176));
        r0.setMarginEnd(w0.d(9.0f));
        r1.setMarginEnd(w0.d(9.0f));
        float r6 = 10.0f;
    L6:
        ((ViewGroup.MarginLayoutParams) r2).topMargin = w0.d(r6);
        return;
    L5:
        this.h.setBackgroundColor(x0.b(R.color.color_fff6e0));
        this.i.setTextColor(x0.b(R.color.color_ffc102));
        r0.setMarginEnd(w0.d(6.5f));
        r1.setMarginEnd(w0.d(6.5f));
        r6 = 8.5f;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setData(List<g.a> r6) {
        if (com.yy.base.utils.r.t(r6) < 3) goto L7;
        this.d.setVisibility(0);
        this.f.setVisibility(0);
        this.g.setVisibility(0);
        this.d.setData(r6.get(0));
        this.f.setData(r6.get(1));
        RankingHeadView r0 = this.g;
        g.a r7 = r6.get(2);
    L5:
        r0.setData(r7);
        return;
    L7:
        if (com.yy.base.utils.r.t(r6) != 2) goto L10;
        this.d.setVisibility(0);
        this.f.setVisibility(0);
        this.g.setVisibility(8);
        this.d.setData(r6.get(0));
        r0 = this.f;
        r7 = r6.get(1);
        goto L5
    L10:
        if (com.yy.base.utils.r.t(r6) != 1) goto L12;
        this.d.setVisibility(0);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        r0 = this.d;
        r7 = r6.get(0);
        goto L5
    L12:
        this.d.setVisibility(8);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
    }
}
