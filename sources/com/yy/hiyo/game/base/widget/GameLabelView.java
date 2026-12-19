package com.yy.hiyo.game.base.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.gamemode.GameLabel;

/* JADX INFO: loaded from: classes8.dex */
public class GameLabelView extends YYRelativeLayout {
    private YYTextView mTvLabel;

    public GameLabelView(Context r2) {
        this(r2, null);
    }

    public GameLabelView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public GameLabelView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        createView(r1);
    }

    static /* synthetic */ YYTextView access$000(GameLabelView r0) {
        return r0.mTvLabel;
    }

    private void createView(Context r2) {
        View.inflate(r2, R.layout.game_label, this);
        this.mTvLabel = (YYTextView) findViewById(R.id.tv_label_text);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    public void setGameLabel(GameLabel r7) {
        if (r7 != null) goto L5;
    L18:
        this.mTvLabel.setVisibility(8);
        return;
    L5:
        if (r7.isLebalValid() == false) goto L18;
        this.mTvLabel.setVisibility(0);
        if (TextUtils.isEmpty(r7.text) == false) goto L9;
        YYTextView r1 = this.mTvLabel;
        String r4 = "";
    L10:
        r1.setText(r4);
        this.mTvLabel.setTextColor(i.c(r7.textColor));     // Catch: Exception -> L13
    L16:
        if (TextUtils.isEmpty(r7.bgUrl) == true) goto L18;
        this.mTvLabel.setVisibility(0);
        int r0 = a1.f().m() / 3;
        g.I(getContext(), r7.bgUrl, new AnonymousClass1(this), r0, r0);
        return;
    L13:
        e = move-exception;
        m.c("GameLabelView", "setGameLabel %s", e, new Object[]{r7});
        goto L16
    L9:
        r1 = this.mTvLabel;
        r4 = p1.o("%s ", new Object[]{r7.text});
        goto L10
    }
}
