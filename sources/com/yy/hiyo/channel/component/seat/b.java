package com.yy.hiyo.channel.component.seat;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes6.dex */
public interface b extends k {
    void P5(int r1, int r2, String r3);

    void Q4(int r1);

    void a1(int r1);

    void createView(Context r1, ViewGroup r2);

    void destroy();

    com.yy.hiyo.channel.base.service.j getChannel();

    int getVisibility();

    View k6();

    com.yy.hiyo.channel.cbase.tools.c m3(YYPlaceHolderView r1);

    YYPlaceHolderView n2(int r1);

    void setOnLayoutChangeListener(View.OnLayoutChangeListener r1);
}
