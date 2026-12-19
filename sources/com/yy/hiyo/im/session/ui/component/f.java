package com.yy.hiyo.im.session.ui.component;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;

/* JADX INFO: loaded from: classes8.dex */
public class f implements com.yy.hiyo.im.session.interfaces.c {
    private View a;

    public f(Context r3, ViewGroup r4, ChatSessionViewModel r5) {
        com.yy.hiyo.im.session.databinding.h r6 = (com.yy.hiyo.im.session.databinding.h) androidx.databinding.g.e(LayoutInflater.from(r3), R.layout.im_bind_fb_header_v2, r4, false);
        r6.M(r5);
        this.a = r6.getRoot();
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public View getRoot() {
        return this.a;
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
