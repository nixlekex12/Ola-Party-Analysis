package com.yy.hiyo.im.session.ui.component;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.session.databinding.d0;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public class EmptySessionComponent implements com.yy.hiyo.im.session.interfaces.c {
    private d0 a;

    @Retention(RetentionPolicy.SOURCE)
    @interface FuncState {
    }

    public EmptySessionComponent(Context r3, ViewGroup r4, ChatSessionViewModel r5) {
        d0 r6 = (d0) androidx.databinding.g.e(LayoutInflater.from(r3), R.layout.im_empty_tips_component, r4, false);
        this.a = r6;
        r6.Q(r5);
    }

    public EmptySessionComponent a(int r2) {
        this.a.M(Integer.valueOf(r2));
        this.a.C.setHeight(x0.d(R.dimen.dist_40dp));
        return this;
    }

    public EmptySessionComponent b(int r2) {
        this.a.B.setImageResource(r2);
        return this;
    }

    public EmptySessionComponent c(int r2) {
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.a.B.getLayoutParams();
        r0.topMargin = r2;
        this.a.B.setLayoutParams(r0);
        return this;
    }

    public EmptySessionComponent d(boolean r2) {
        this.a.N(Boolean.valueOf(r2));
        return this;
    }

    public EmptySessionComponent e(int r2) {
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.a.D.getLayoutParams();
        r0.topMargin = r2;
        this.a.D.setLayoutParams(r0);
        return this;
    }

    public EmptySessionComponent f(int r2) {
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.a.E.getLayoutParams();
        r0.topMargin = r2;
        this.a.E.setLayoutParams(r0);
        return this;
    }

    public EmptySessionComponent g(String r2) {
        this.a.O(r2);
        return this;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public View getRoot() {
        return this.a.getRoot();
    }

    public EmptySessionComponent h(String r2) {
        this.a.P(r2);
        return this;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i1() {
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i3() {
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public /* synthetic */ void setPageCallback(LiveData r1) {
        com.yy.hiyo.im.session.interfaces.b.a(this, r1);
    }
}
