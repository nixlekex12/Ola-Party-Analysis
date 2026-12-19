package com.yy.hiyo.user.profile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public class NewEditProfileItemView extends YYLinearLayout {
    private YYTextView a;
    private YYTextView b;

    public NewEditProfileItemView(Context r1, AttributeSet r2) {
        super(r1, r2);
        initView();
    }

    private void initView() {
        View.inflate(getContext(), R.layout.layout_profile_edit_new_item, this);
        this.a = (YYTextView) findViewById(R.id.tvTitle);
        this.b = (YYTextView) findViewById(R.id.tvContent);
    }

    public String getTextContent() {
        return this.b.getText().toString();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setTextContent(String r2) {
        this.b.setText(r2);
    }

    public void setTextTitle(String r2) {
        this.a.setText(r2);
    }
}
