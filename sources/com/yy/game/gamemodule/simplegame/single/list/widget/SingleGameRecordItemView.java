package com.yy.game.gamemodule.simplegame.single.list.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameMiddleInfo;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGameRecordItemView extends YYLinearLayout {
    private static final int c = 0;
    private YYTextView a;
    private YYTextView b;

    static {
        c = Color.parseColor("#80ffffff");
    }

    public SingleGameRecordItemView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SingleGameRecordItemView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r();
    }

    private void r() {
        View.inflate(getContext(), R.layout.layout_single_game_record_item_view, this);
        this.a = (YYTextView) findViewById(R.id.tv_top);
        this.b = (YYTextView) findViewById(R.id.tv_bottom);
        this.a.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void s(SingleGameMiddleInfo r8, int r9) {
        if (r8 != null) goto L4;
        return;
    L4:
        String r1 = "-";
        if (r9 != 0) goto L15;
        if (TextUtils.isEmpty(r8.recentPlayDate) == false) goto L9;
        YYTextView r10 = this.a;
    L10:
        r10.setText(r1);
        this.a.setTextSize(2, 35.0f);
        this.b.setVisibility(0);
        this.b.setTextSize(2, 13.0f);
        if (TextUtils.isEmpty(r8.scoreType) == true) goto L13;
    L12:
        this.b.setText(r8.scoreType.toUpperCase());
    L21:
        this.b.setTextColor(c);
        return;
    L13:
        this.b.setText(R.string.single_game_middle_page_record_stages);
        goto L21
    L9:
        r10 = this.a;
        r1 = String.valueOf(r8.recentScore);
        goto L10
    L15:
        if (r9 != 1) goto L17;
        this.a.setText(x0.k(R.string.single_game_list_no_recent_record));
        this.a.setTextSize(2, 15.0f);
        this.b.setVisibility(8);
        return;
    L17:
        if (r9 != 2) goto L23;
        this.a.setText(String.valueOf(r8.todayBest));
        this.a.setTextSize(2, 35.0f);
        this.b.setVisibility(0);
        this.b.setTextSize(2, 13.0f);
        if (TextUtils.isEmpty(r8.scoreType) == true) goto L13;
    L23:
        if (r9 != 3) goto L30;
        if (TextUtils.isEmpty(r8.recentPlayDate) == false) goto L27;
        this.a.setText("-");
    L28:
        this.a.setTextSize(2, 35.0f);
        this.b.setVisibility(0);
        this.b.setBackgroundToNull();
        this.b.setTextSize(2, 13.0f);
        this.b.setText(R.string.single_game_middle_page_record_date);
        goto L21
    L27:
        this.a.setText(String.valueOf(r8.recentPlayDate));
        goto L28
    L30:
        if (r9 != 4) goto L34;
        this.a.setText(String.valueOf(r8.rank));
        this.a.setTextSize(2, 35.0f);
        this.b.setVisibility(0);
        this.b.setTextSize(2, 11.0f);
        this.b.setText(R.string.single_game_middle_page_rank_top_three);
        this.b.setTextColor(-1);
        YYTextView r11 = this.b;
        int r12 = R.drawable.single_game_list_middle_item_rank_top_three;
    L32:
        r11.setBackgroundResource(r12);
        return;
    L34:
        if (r9 != 5) goto L37;
        this.a.setText(String.valueOf(r8.rank));
        this.a.setTextSize(2, 35.0f);
        this.b.setVisibility(0);
        this.b.setTextSize(2, 11.0f);
        this.b.setText(R.string.single_game_middle_page_rank_top_ten);
        this.b.setTextColor(-1);
        r11 = this.b;
        r12 = R.drawable.single_game_list_middle_item_rank_top_ten;
        goto L32
    L37:
        if (r9 != 6) goto L42;
        this.a.setText(String.valueOf(r8.rank));
        this.a.setTextSize(2, 35.0f);
        this.b.setVisibility(0);
        this.b.setTextSize(2, 11.0f);
        this.b.setText(R.string.single_game_middle_page_rank_other);
        this.b.setTextColor(-1);
        r11 = this.b;
        r12 = R.drawable.single_game_llist_middle_item_rank_other;
        goto L32
    }
}
