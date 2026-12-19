package com.yy.game.gamemodule.simplegame.single.list.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameMiddleInfo;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGameMiddleView extends YYFrameLayout implements View.OnClickListener {
    private View a;
    private View b;
    private View c;
    private YYTextView d;
    private SingleGameRecordItemView f;
    private SingleGameRecordItemView g;
    private SingleGameEncourageView h;
    private YYLinearLayout i;
    private YYTextView j;
    private b k;

    class a implements Runnable {
        final /* synthetic */ SingleGameMiddleInfo a;
        final /* synthetic */ SingleGameMiddleView b;

        a(SingleGameMiddleView r1, SingleGameMiddleInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            SingleGameMiddleView.gc(this.b).setVisibility(8);
            SingleGameMiddleView.hc(this.b).setVisibility(0);
            SingleGameMiddleView.hc(this.b).setText(R.string.single_game_middle_page_played_today);
            SingleGameMiddleView.jc(this.b).setVisibility(0);
            SingleGameMiddleView.jc(this.b).s(this.a, 2);
        }
    }

    public interface b {
        void a();
    }

    public SingleGameMiddleView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SingleGameMiddleView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        init();
    }

    private void Ac(boolean r4) {
        if (r4 == false) goto L5;
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(w0.d(271.0f), w0.d(190.0f));
        this.c.setLayoutParams(r5);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-2, -2);
        this.b.setLayoutParams(r6);
        FrameLayout.LayoutParams r7 = new FrameLayout.LayoutParams(-2, -2);
    L6:
        this.a.setLayoutParams(r7);
        return;
    L5:
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(w0.d(271.0f), w0.d(150.0f));
        this.c.setLayoutParams(r8);
        FrameLayout.LayoutParams r9 = new FrameLayout.LayoutParams(-2, -2);
        this.b.setLayoutParams(r9);
        r7 = new FrameLayout.LayoutParams(-2, -2);
        goto L6
    }

    static /* synthetic */ SingleGameRecordItemView gc(SingleGameMiddleView r0) {
        return r0.g;
    }

    static /* synthetic */ YYTextView hc(SingleGameMiddleView r0) {
        return r0.d;
    }

    private void init() {
        View.inflate(getContext(), R.layout.layout_single_game_middle_view, this);
        this.a = findViewById(R.id.card_view);
        this.b = findViewById(R.id.top_container);
        this.c = findViewById(R.id.middle_view_top);
        this.d = (YYTextView) findViewById(R.id.tv_tip_record);
        this.f = (SingleGameRecordItemView) findViewById(R.id.first_item_view);
        this.g = (SingleGameRecordItemView) findViewById(R.id.second_item_view);
        this.h = (SingleGameEncourageView) findViewById(R.id.single_game_encourage_view);
        YYLinearLayout r0 = (YYLinearLayout) findViewById(R.id.ll_daily_board);
        this.i = r0;
        r0.setOnClickListener(this);
        this.j = (YYTextView) findViewById(R.id.tv_disconnect_tip);
    }

    static /* synthetic */ SingleGameRecordItemView jc(SingleGameMiddleView r0) {
        return r0.f;
    }

    private int lc(SingleGameMiddleInfo r4) {
        if (r4 != null) goto L6;
        return -1;
    L6:
        if (r4.isDisconnect == false) goto L10;
        return 4;
    L10:
        if (r4.havePlayed == true) goto L12;
    L34:
        return -1;
    L12:
        if (r4.todayPlayed == true) goto L34;
        int r1 = r4.rank;
        if (r1 <= 0) goto L20;
        if (r1 > r4.ranklimit) goto L20;
        return 0;
    L20:
        if (r1 > r4.ranklimit) goto L22;
    L25:
        if (r1 != (-1)) goto L31;
        if (r4.overPeople == 0) goto L31;
        return 2;
    L31:
        if (TextUtils.isEmpty(r4.encouragementText) == true) goto L34;
        return 3;
    L22:
        if (r1 > r4.biggerRank) goto L25;
        return 1;
    }

    private int mc(SingleGameMiddleInfo r7) {
        if (r7 != null) goto L6;
        return -1;
    L6:
        if (r7.todayPlayed == false) goto L20;
        int r1 = r7.rank;
        if (r1 == (-1)) goto L20;
        int r8 = (int) (((double) r7.totalRankCount) * 0.1d);
        if (r1 > 0) goto L12;
    L14:
        if (r1 < 4) goto L18;
        if (r1 > r8) goto L21;
        return 5;
    L21:
        return 6;
    L18:
        return 6;
    L12:
        if (r1 > 3) goto L14;
        return 4;
    L20:
        return -1;
    }

    private int pc(SingleGameMiddleInfo r3) {
        if (r3 != null) goto L6;
        return -1;
    L6:
        if (r3.isDisconnect == false) goto L10;
        return 5;
    L10:
        if (r3.havePlayed == true) goto L14;
        return 0;
    L14:
        if (r3.todayPlayed == true) goto L22;
        if (TextUtils.isEmpty(r3.recentPlayDate) == true) goto L22;
        if (r3.recentScore == 0) goto L22;
        return 1;
    L22:
        if (r3.todayPlayed == true) goto L30;
        if (TextUtils.isEmpty(r3.recentPlayDate) == false) goto L30;
        if (r3.recentScore != 0) goto L30;
        return 2;
    L30:
        if (r3.rank != (-1)) goto L33;
        return 3;
    L33:
        return 4;
    }

    private void qc(SingleGameMiddleInfo r4) {
        int r5 = r4.bgColor;
        int r1 = (r5 & 16777215) | (-452984832);
        this.c.setBackgroundColor(r1);
        YYLinearLayout r0 = this.i;
        r0.setBackgroundColor((r5 & 16777215) | (-1308622848));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.ll_daily_board) goto L8;
        b r3 = this.k;
        if (r3 == null) goto L9;
        r3.a();
        return;
    L9:
        return;
    }

    public void setItemClickListener(b r1) {
        this.k = r1;
    }

    public void uc(SingleGameMiddleInfo r4) {
        int r0 = lc(r4);
        if (r0 != (-1)) goto L5;
    L8:
        this.h.setVisibility(8);
        Ac(false);
        return;
    L5:
        if (r0 == 4) goto L8;
        this.h.setVisibility(0);
        Ac(true);
        this.h.v3(r4, r0);
    }

    public void wc(SingleGameMiddleInfo r7) {
        int r0 = pc(r7);
        this.j.setVisibility(8);
        int r3 = 3;
        if (r0 != 1) goto L7;
    L4:
        this.d.setVisibility(0);
        this.d.setText(R.string.single_game_middle_page_played_ever);
        this.f.setVisibility(0);
        this.f.s(r7, 0);
    L5:
        this.g.setVisibility(0);
        this.g.s(r7, r3);
        return;
    L7:
        if (r0 == 2) goto L4;
        if (r0 != 3) goto L11;
        post(new a(this, r7));
        return;
    L11:
        int r1 = 5;
        r3 = 4;
        if (r0 != 4) goto L21;
        this.d.setVisibility(0);
        this.d.setText(R.string.single_game_middle_page_played_today);
        int r2 = mc(r7);
        if (r2 != 4) goto L16;
        this.f.setVisibility(0);
        this.f.s(r7, 2);
        goto L5
    L16:
        if (r2 != 5) goto L18;
    L17:
        this.f.setVisibility(0);
        this.f.s(r7, 2);
        this.g.setVisibility(0);
        this.g.s(r7, r1);
        return;
    L18:
        r1 = 6;
        if (r2 == 6) goto L17;
        return;
    L21:
        if (r0 != 5) goto L28;
        this.d.setVisibility(8);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        this.j.setVisibility(0);
        return;
    }

    public void xc(SingleGameMiddleInfo r1) {
        wc(r1);
        uc(r1);
        qc(r1);
    }
}
