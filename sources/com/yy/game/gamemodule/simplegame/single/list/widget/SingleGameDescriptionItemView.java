package com.yy.game.gamemodule.simplegame.single.list.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGameDescriptionItemView extends YYLinearLayout {
    private YYTextView a;
    private YYTextView b;

    public SingleGameDescriptionItemView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SingleGameDescriptionItemView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r();
    }

    private void r() {
        View.inflate(getContext(), R.layout.layout_single_game_list_item_stub_game_description, this);
        setOrientation(1);
        setGravity(17);
        YYTextView r0 = (YYTextView) findViewById(R.id.single_game_item_stub_game_title);
        this.a = r0;
        r0.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        this.b = (YYTextView) findViewById(R.id.single_game_item_stub_game_desc);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void s(String r2, String r3) {
        YYTextView r0 = this.a;
        if (r0 == null) goto L5;
        r0.setText(r2);
    L5:
        YYTextView r4 = this.b;
        if (r4 == null) goto L9;
        r4.setText(r3);
        return;
    }
}
