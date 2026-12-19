package com.yy.game.gamemodule.simplegame.single.gameresult.ui;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.game.gamemodule.simplegame.single.model.SingleGameResultRankItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGameResultRankView extends YYConstraintLayout {
    private SingleGameResultRankItemView d;
    private SingleGameResultRankItemView f;
    private SingleGameResultRankItemView g;
    private List<SingleGameResultRankItemView> h;

    class a implements SingleGameResultRankItemView.d {
        final /* synthetic */ SingleGameResultRankView a;

        a(SingleGameResultRankView r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.simplegame.single.gameresult.ui.SingleGameResultRankItemView.d
        public void a() {
            SingleGameResultRankView.r3(this.a);
        }
    }

    public SingleGameResultRankView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.h = new ArrayList(3);
        s3();
    }

    public SingleGameResultRankView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.h = new ArrayList(3);
        s3();
    }

    static /* synthetic */ void r3(SingleGameResultRankView r0) {
        r0.t3();
    }

    private void s3() {
        View.inflate(getContext(), R.layout.game_result_rank, this);
        setClipChildren(false);
        this.d = (SingleGameResultRankItemView) findViewById(R.id.result_rank_1);
        this.f = (SingleGameResultRankItemView) findViewById(R.id.result_rank_2);
        this.g = (SingleGameResultRankItemView) findViewById(R.id.result_rank_3);
    }

    private void t3() {
        Iterator<SingleGameResultRankItemView> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().setVisibility(0);
        goto L4
    }

    private void u3() {
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        r0.leftMargin = w0.d(16.0f);
        this.d.setLayoutParams(r0);
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) this.g.getLayoutParams();
        r1.rightMargin = w0.d(16.0f);
        this.g.setLayoutParams(r1);
    }

    private void v3() {
        if (r.f(this.h) == true) goto L14;
        setLayoutTransition(new LayoutTransition());
        Iterator<SingleGameResultRankItemView> r0 = this.h.iterator();
    L6:
        if (r0.hasNext() == false) goto L15;
        SingleGameResultRankItemView r1 = r0.next();
        if (r1.v3() == false) goto L6;
        r1.setVisibility(0);
        r1.setRankItemListener(new a(this));
        return;
    L15:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setData(@Nullable List<SingleGameResultRankItem> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.isEmpty() == true) goto L20;
        int r0 = r7.size();
        if (r0 != 1) goto L9;
        this.d.setVisibility(0);
        this.d.setData(r7.get(0));
    L17:
        v3();
        return;
    L9:
        if (r0 != 2) goto L11;
        u3();
        this.d.setData(r7.get(0));
        this.f.setData(r7.get(1));
        this.d.setVisibility(4);
        this.f.setVisibility(4);
        this.h.add(this.d);
        List<SingleGameResultRankItemView> r8 = this.h;
        SingleGameResultRankItemView r1 = this.f;
    L15:
        r8.add(r1);
        goto L17
    L11:
        if (r0 != 3) goto L17;
        u3();
        this.d.setData(r7.get(0));
        this.f.setData(r7.get(1));
        this.g.setData(r7.get(2));
        this.d.setVisibility(4);
        this.f.setVisibility(4);
        this.g.setVisibility(4);
        this.h.add(this.d);
        this.h.add(this.f);
        r8 = this.h;
        r1 = this.g;
        goto L15
    }
}
