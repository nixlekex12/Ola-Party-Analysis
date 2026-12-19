package com.yy.hiyo.relation.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.DrawableRes;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes9.dex */
public class BaseListEmptyView extends YYRelativeLayout {
    private RecycleImageView a;
    private YYTextView b;
    private YYTextView c;

    public BaseListEmptyView(Context r1, AttributeSet r2) {
        super(r1, r2);
        S();
    }

    public BaseListEmptyView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        S();
    }

    private void S() {
        View.inflate(getContext(), R.layout.base_list_empty_view_channel, this);
        this.a = (RecycleImageView) findViewById(R.id.iv_img);
        this.b = (YYTextView) findViewById(R.id.tv_title);
        this.c = (YYTextView) findViewById(R.id.tv_msg);
    }

    public void T(@DrawableRes int r2, String r3, String r4) {
        this.a.setImageResource(r2);
        this.b.setText(r3);
        this.c.setText(r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
