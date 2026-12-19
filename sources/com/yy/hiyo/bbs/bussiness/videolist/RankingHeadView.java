package com.yy.hiyo.bbs.bussiness.videolist;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes6.dex */
public class RankingHeadView extends YYConstraintLayout {
    private int d;
    private YYTextView f;
    private CircleImageView g;

    public RankingHeadView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public RankingHeadView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.d = 1;
        LayoutInflater.from(r3).inflate(R.layout.layout_video_list_ranking_header, this);
        TypedArray r6 = r3.obtainStyledAttributes(r4, new int[]{R.attr.place, R.attr.rankStyle});
        int r0 = r6.getInt(1, 0);
        int r7 = r6.getInt(0, 1);
        this.f = (YYTextView) findViewById(R.id.tvPlace);
        this.g = (CircleImageView) findViewById(R.id.civAvatar);
        this.d = r7;
        this.f.setText(String.valueOf(r7));
        setStyle(r0);
        FontUtils.d(this.f, FontUtils.b(FontUtils.FontType.HagoNumber));
        r6.recycle();
    }

    private void setAvatarBorder(int r3) {
        if (r3 != 1) goto L15;
        this.g.setBorderWidth(w0.d(1.5f));
        int r4 = this.d;
        if (r4 != 1) goto L7;
        CircleImageView r5 = this.g;
        int r0 = R.color.color_ffc500;
    L14:
        r5.setBorderColor(x0.b(r0));
        return;
    L7:
        if (r4 != 2) goto L9;
        r5 = this.g;
        r0 = R.color.color_becdd5;
        goto L14
    L9:
        if (r4 != 3) goto L18;
        r5 = this.g;
        r0 = R.color.color_c5a382;
        goto L14
    L18:
        return;
    L15:
        this.g.setBorderWidth(w0.d(0.0f));
    }

    private void setPlaceStyle(int r4) {
        int r0 = this.d;
        if (r0 != 1) goto L5;
        YYTextView r1 = this.f;
        if (r4 != 1) goto L20;
        int r5 = R.drawable.shape_ranking_place1_border_bg;
    L21:
        r1.setBackgroundResource(r5);
        return;
    L20:
        r5 = R.drawable.shape_ranking_place1_bg;
        goto L21
    L5:
        if (r0 != 2) goto L7;
        r1 = this.f;
        if (r4 != 1) goto L16;
        r5 = R.drawable.shape_ranking_place2_border_bg;
        goto L21
    L16:
        r5 = R.drawable.shape_ranking_place2_bg;
        goto L21
    L7:
        if (r0 != 3) goto L23;
        r1 = this.f;
        if (r4 != 1) goto L12;
        r5 = R.drawable.shape_ranking_place3_border_bg;
        goto L21
    L12:
        r5 = R.drawable.shape_ranking_place3_bg;
        goto L21
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setData(g.a r3) {
        com.yy.base.imageloader.g.R(this.g, r3.a(), R.drawable.icon_default_photo);
    }

    public void setData(String r3) {
        com.yy.base.imageloader.g.R(this.g, r3, R.drawable.icon_default_photo);
    }

    public void setStyle(int r5) {
        setPlaceStyle(r5);
        setAvatarBorder(r5);
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.g.getLayoutParams();
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) this.f.getLayoutParams();
        if (r5 != 1) goto L5;
        ((ViewGroup.MarginLayoutParams) r0).width = w0.d(23.0f);
        ((ViewGroup.MarginLayoutParams) r0).height = w0.d(23.0f);
        ((ViewGroup.MarginLayoutParams) r1).width = w0.d(14.0f);
        ((ViewGroup.MarginLayoutParams) r1).height = w0.d(14.0f);
        r1.setMarginStart(w0.d(14.5f));
        float r6 = 10.5f;
    L6:
        ((ViewGroup.MarginLayoutParams) r1).topMargin = w0.d(r6);
        return;
    L5:
        ((ViewGroup.MarginLayoutParams) r0).width = w0.d(20.0f);
        ((ViewGroup.MarginLayoutParams) r0).height = w0.d(20.0f);
        ((ViewGroup.MarginLayoutParams) r1).width = w0.d(12.0f);
        ((ViewGroup.MarginLayoutParams) r1).height = w0.d(12.0f);
        r1.setMarginStart(w0.d(14.0f));
        r6 = 10.0f;
        goto L6
    }
}
