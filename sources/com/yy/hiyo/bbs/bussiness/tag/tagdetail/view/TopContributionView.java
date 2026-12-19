package com.yy.hiyo.bbs.bussiness.tag.tagdetail.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.bussiness.videolist.RankingHeadView;
import com.yy.weight.image.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TopContributionView extends YYConstraintLayout {
    private RankingHeadView d;
    private RankingHeadView f;
    private RankingHeadView g;
    private View h;
    private YYTextView i;
    private CircleImageView j;
    private YYTextView k;
    private YYTextView l;
    private YYView m;
    private RecycleImageView n;
    private RecycleImageView o;
    private b p;
    private YYView q;
    private YYView r;
    private boolean s;

    class a implements View.OnClickListener {
        final /* synthetic */ long a;
        final /* synthetic */ TopContributionView b;

        a(TopContributionView r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (TopContributionView.t3(this.b) == null) goto L6;
            TopContributionView.t3(this.b).a(this.a);
            return;
        }
    }

    public interface b {
        void a(long r1);

        void b();
    }

    public TopContributionView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TopContributionView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        LayoutInflater.from(r1).inflate(R.layout.layout_tag_detail_top_contribution_creator, this);
        this.d = (RankingHeadView) findViewById(R.id.rhvHeader1);
        this.f = (RankingHeadView) findViewById(R.id.rhvHeader2);
        this.g = (RankingHeadView) findViewById(R.id.rhvHeader3);
        this.h = findViewById(R.id.viewBackground);
        this.i = (YYTextView) findViewById(R.id.titleTv);
        this.j = (CircleImageView) findViewById(R.id.tagCreatorAvatar);
        this.k = (YYTextView) findViewById(R.id.tagCreatorDesc);
        this.l = (YYTextView) findViewById(R.id.tagCreatorName);
        this.m = (YYView) findViewById(R.id.divider);
        this.n = (RecycleImageView) findViewById(R.id.boardIv);
        this.o = (RecycleImageView) findViewById(R.id.arrow);
        this.q = (YYView) findViewById(R.id.leftView);
        this.r = (YYView) findViewById(R.id.rightView);
        setStyle(0);
    }

    public static /* synthetic */ void r3(TopContributionView r0, View r1) {
        r0.u3(r1);
    }

    public static /* synthetic */ void s3(TopContributionView r0, View r1) {
        r0.v3(r1);
    }

    private void setStyle(int r4) {
        this.d.setStyle(r4);
        this.f.setStyle(r4);
        this.g.setStyle(r4);
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) this.d.getLayoutParams();
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.f.getLayoutParams();
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) this.g.getLayoutParams();
        r5.setMarginEnd(w0.d(10.0f));
        r0.setMarginEnd(w0.d(10.0f));
    }

    static /* synthetic */ b t3(TopContributionView r0) {
        return r0.p;
    }

    private /* synthetic */ void u3(View r1) {
        b r2 = this.p;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    private /* synthetic */ void v3(View r1) {
        b r2 = this.p;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setContainCreator(boolean r3) {
        this.s = r3;
        if (r3 == false) goto L5;
        this.j.setVisibility(0);
        this.k.setVisibility(0);
        this.l.setVisibility(0);
        this.m.setVisibility(0);
        this.n.setVisibility(0);
        this.i.setVisibility(8);
        this.r.setOnClickListener(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.view.a(this));
        return;
    L5:
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        this.m.setVisibility(8);
        this.n.setVisibility(8);
        this.i.setVisibility(0);
        setOnClickListener(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.view.b(this));
    }

    public void setData(List<String> r6) {
        if (r.t(r6) < 3) goto L7;
        this.d.setVisibility(0);
        this.f.setVisibility(0);
        this.g.setVisibility(0);
        this.d.setData(r6.get(0));
        this.f.setData(r6.get(1));
        RankingHeadView r0 = this.g;
        String r7 = r6.get(2);
    L5:
        r0.setData(r7);
        return;
    L7:
        if (r.t(r6) != 2) goto L10;
        this.d.setVisibility(0);
        this.f.setVisibility(0);
        this.g.setVisibility(8);
        this.d.setData(r6.get(0));
        r0 = this.f;
        r7 = r6.get(1);
        goto L5
    L10:
        if (r.t(r6) != 1) goto L12;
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

    public void setTopListCallback(b r1) {
        this.p = r1;
    }

    public void w3(long r3, String r5, String r6) {
        g.K(this.j, r5 + x1.r(), R.drawable.icon_avatar_default_female);
        this.l.setText(r6);
        this.q.setOnClickListener(new a(this, r3));
    }
}
