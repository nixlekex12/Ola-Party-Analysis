package com.yy.hiyo.channel.plugins.micup.result;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class BaseMicUpResultPage extends YYConstraintLayout implements b {
    protected o d;

    public BaseMicUpResultPage(Context r2) {
        this(r2, null);
    }

    public BaseMicUpResultPage(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public BaseMicUpResultPage(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public /* synthetic */ void r3(List r1) {
        a.a(this, r1);
    }

    public /* synthetic */ void s3(com.yy.hiyo.channel.plugins.micup.bean.d r1) {
        a.b(this, r1);
    }

    public void setViewCallback(o r1) {
        this.d = r1;
    }

    public void t3(List<com.yy.hiyo.channel.plugins.micup.bean.d> r1) {
    }

    public /* synthetic */ void u3(List r1) {
        a.c(this, r1);
    }
}
