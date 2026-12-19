package com.applovin.impl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.live.party.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class zb extends BaseAdapter implements View.OnClickListener {
    protected Context a;
    private List b;
    private Map c;
    private a d;

    public interface a {
        void a(hb r1, yb r2);
    }

    protected zb(Context r2) {
        this.b = new ArrayList();
        this.c = new HashMap();
        this.a = r2.getApplicationContext();
    }

    private Drawable a(View r6) {
        Drawable r7 = r6.getBackground();
        GradientDrawable r0 = new GradientDrawable();
        r0.setColor(r3.a(R.color.applovin_sdk_highlightListItemColor, this.a));
        StateListDrawable r1 = new StateListDrawable();
        r1.addState(new int[]{android.R.attr.state_pressed}, r0);
        r1.addState(new int[0], r7);
        return r1;
    }

    private hb a(int r5) {
        int r0 = 0;
    L4:
        if (r0 >= b()) goto L13;
        Integer r1 = (Integer) this.c.get(Integer.valueOf(r0));
        if (r1 == null) goto L12;
        int r2 = d(r0);
        if (r5 > (r1.intValue() + r2)) goto L12;
        return new hb(r0, r5 - (r1.intValue() + 1));
    L12:
        r0 = r0 + 1;
        goto L4
    L13:
        return null;
    }

    protected yb a() {
        return null;
    }

    public void a(a r1) {
        this.d = r1;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    protected abstract int b();

    public yb b(int r2) {
        return (yb) this.b.get(r2);
    }

    protected abstract List c(int r1);

    public void c() {
        AppLovinSdkUtils.runOnUiThread(new nb0(this));
    }

    protected abstract int d(int r1);

    protected abstract yb e(int r1);

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int r1) {
        return b(r1);
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int r1) {
        return b(r1).m();
    }

    @Override // android.widget.Adapter
    public View getView(int r4, View r5, ViewGroup r6) {
        yb r0 = b(r4);
        if (r5 != null) goto L5;
        r5 = LayoutInflater.from(r6.getContext()).inflate(r0.j(), r6, false);
        xb r7 = new xb();
        r7.a = (TextView) r5.findViewById(android.R.id.text1);
        r7.b = (TextView) r5.findViewById(android.R.id.text2);
        r7.c = (ImageView) r5.findViewById(R.id.imageView);
        r7.d = (ImageView) r5.findViewById(R.id.detailImageView);
        r5.setTag(r7);
        r5.setOnClickListener(this);
        r5.setBackground(a(r5));
    L6:
        r7.a(r4);
        r7.a(r0);
        r5.setEnabled(r0.o());
        return r5;
    L5:
        r7 = (xb) r5.getTag();
        goto L6
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return yb.n();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int r1) {
        return b(r1).o();
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        this.b = new ArrayList();
        int r0 = b();
        this.c = new HashMap(r0);
        yb r1 = a();
        int r2 = 0;
        if (r1 == null) goto L5;
        this.b.add(r1);
        int r3 = 1;
    L6:
        if (r2 >= r0) goto L12;
        int r4 = d(r2);
        if (r4 == 0) goto L11;
        this.b.add(e(r2));
        this.b.addAll(c(r2));
        this.c.put(Integer.valueOf(r2), Integer.valueOf(r3));
        r3 = r3 + (r4 + 1);
    L11:
        r2 = r2 + 1;
        goto L6
    L12:
        this.b.add(new bj(""));
        super.notifyDataSetChanged();
        return;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        xb r4 = (xb) r3.getTag();
        yb r0 = r4.b();
        hb r5 = a(r4.a());
        a r1 = this.d;
        if (r1 == null) goto L7;
        if (r5 == null) goto L8;
        r1.a(r5, r0);
        return;
    L8:
        return;
    }
}
