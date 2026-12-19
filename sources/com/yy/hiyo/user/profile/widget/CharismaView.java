package com.yy.hiyo.user.profile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes9.dex */
public class CharismaView extends YYRelativeLayout {
    private Context a;
    private RecyclerView b;
    private com.yy.hiyo.user.profile.adapter.a c;
    private YYTextView d;
    private YYTextView f;

    public CharismaView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = r1;
        S();
    }

    private void S() {
        View.inflate(this.a, R.layout.layout_profile_gift, this);
        setLayoutParams(new LinearLayout.LayoutParams(-1, w0.d(70.0f)));
        this.d = (YYTextView) findViewById(R.id.profile_charisma_num_tv);
        this.b = (RecyclerView) findViewById(R.id.charisma_recycle);
        YYTextView r0 = (YYTextView) findViewById(R.id.profile_charisma_tv);
        this.f = r0;
        r0.setText(x0.k(R.string.short_tips_charisma) + ":");
        this.c = new com.yy.hiyo.user.profile.adapter.a();
        this.b.setLayoutManager(new LinearLayoutManager(this.a, 0, false));
        this.b.setAdapter(this.c);
        this.b.setLayoutFrozen(true);
        setBackgroundResource(R.drawable.select_f3f3f3_bg);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setCharismaBean(com.yy.hiyo.user.profile.bean.c r3) {
        this.c.setData(r3.b());
        String r4 = p1.t(r3.a(), 1);
        this.d.setText(r4);
    }
}
