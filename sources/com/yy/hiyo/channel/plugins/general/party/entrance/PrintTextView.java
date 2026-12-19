package com.yy.hiyo.channel.plugins.general.party.entrance;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public class PrintTextView extends YYTextView {
    private int a;
    private a b;

    public interface a {
    }

    public PrintTextView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public PrintTextView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = 100;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setDuration(int r1) {
        this.a = r1;
    }

    public void setListener(a r1) {
        this.b = r1;
    }
}
