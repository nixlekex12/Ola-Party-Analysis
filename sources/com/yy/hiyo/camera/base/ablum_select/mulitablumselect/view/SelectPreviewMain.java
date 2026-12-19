package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.IncapableCause;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Item;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.CheckView;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.PreviewViewPager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SelectPreviewMain extends DefaultWindow implements com.yy.appbase.room.b, View.OnClickListener, ViewPager.OnPageChangeListener {
    private final String a;
    private YYImageView b;
    private CheckView c;
    private RelativeLayout d;
    private YYFrameLayout f;
    private PreviewViewPager g;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.g h;
    private Bundle i;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.c j;
    protected int k;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c l;
    private boolean m;
    private final int n;

    public SelectPreviewMain(Context r2, g0 r3, Bundle r4, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.c r5, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r6, Boolean r7, int r8) {
        super(r2, r3, "SelectPreviewMain");
        this.a = "SelectPreviewMain";
        this.k = -1;
        this.m = r7.booleanValue();
        this.i = r4;
        this.j = r5;
        this.l = r6;
        this.n = r8;
        init();
    }

    private static /* synthetic */ void Ac(View r1) {
        v.r().a(com.yy.hiyo.camera.base.ablum_select.a.f);
    }

    private /* synthetic */ void Bc(View r3) {
        Item r4 = this.h.e(this.g.getCurrentItem());
        if (this.j.i(r4) == false) goto L10;
        this.j.m(r4);
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().e == false) goto L7;
        this.c.setCheckedNum(Integer.MIN_VALUE);
    L15:
        v.r().i(com.yy.hiyo.camera.base.ablum_select.a.c);
        v.r().i(com.yy.appbase.a.f870J);
        Cc();
        return;
    L7:
        CheckView r5 = this.c;
        boolean r0 = false;
    L8:
        r5.setChecked(r0);
        goto L15
    L10:
        if (xc(r4) == false) goto L15;
        this.j.a(r4);
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().e == false) goto L14;
        this.c.setCheckedNum(this.j.d(r4));
        goto L15
    L14:
        r5 = this.c;
        r0 = true;
        goto L8
    }

    private void Cc() {
        int r0 = this.j.e();
        if (r0 != 0) goto L6;
        YYFrameLayout r1 = this.f;
        boolean r2 = false;
    L5:
        r1.setEnabled(r2);
        return;
    L6:
        r2 = true;
        if (r0 != 1) goto L9;
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().f();
    L9:
        r1 = this.f;
        goto L5
    }

    private void init() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.album_preview_main, null);
        this.b = (YYImageView) r0.findViewById(R.id.simple_title_left_image);
        Drawable r1 = getResources().getDrawable(R.drawable.icon_nav_back);
        r1.setColorFilter(com.yy.base.utils.i.e("#ffffff"), PorterDuff.Mode.SRC_IN);
        this.b.setImageDrawable(r1);
        this.b.setOnClickListener(new j());
        this.d = (RelativeLayout) r0.findViewById(R.id.rl_top);
        this.c = (CheckView) r0.findViewById(R.id.check_view);
        YYFrameLayout r2 = (YYFrameLayout) r0.findViewById(R.id.album_fl_send);
        this.f = r2;
        r2.setOnClickListener(this);
        PreviewViewPager r3 = (PreviewViewPager) r0.findViewById(R.id.pager);
        this.g = r3;
        r3.addOnPageChangeListener(this);
        getBaseLayer().addView(r0);
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.g r4 = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.g(getContext());
        this.h = r4;
        this.g.setAdapter(r4);
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().e = true;
        this.c.setOnClickListener(new k(this));
        ArrayList r5 = this.i.getParcelableArrayList("state_selection");
        int r6 = this.i.getInt("cur_select_position");
        this.h.d(r5);
        this.h.notifyDataSetChanged();
        this.g.setCurrentItem(r6, true);
        this.c.setCountable(true);
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().e == false) goto L5;
        this.c.setCheckedNum(r6 + 1);
        return;
    L5:
        this.c.setChecked(true);
    }

    public static /* synthetic */ void uc(View r0) {
        Ac(r0);
    }

    public static /* synthetic */ void wc(SelectPreviewMain r0, View r1) {
        r0.Bc(r1);
    }

    private boolean xc(Item r2) {
        IncapableCause r3 = this.j.h(r2);
        IncapableCause.a(getContext(), r3);
        if (r3 != null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public View getNeedOffsetView() {
        return this.d;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarColor() {
        return -16777216;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.album_fl_send) goto L9;
        v.r().a(com.yy.hiyo.camera.base.ablum_select.a.f);
        List<String> r4 = this.j.c();
        if (com.yy.base.utils.r.f(r4) == true) goto L7;
        v.r().e(com.yy.appbase.a.N, r4);
        return;
    L7:
        ToastUtils.l(com.yy.base.g.b, R.string.select_file_not_exist);
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int r1) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int r2, float r3, int r4) {
        int r5 = this.k;
        if (r5 == (-1)) goto L14;
        if (r5 == r2) goto L14;
        this.h.j(this.g, r5);
        Item r6 = this.h.e(r2);
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().e == false) goto L10;
        int r7 = this.j.d(r6);
        this.c.setCheckedNum(r7);
        if (r7 > 0) goto L12;
    L13:
        this.c.setEnabled(!this.j.j());
    L12:
        this.c.setEnabled(true);
        goto L14
    L10:
        boolean r8 = this.j.i(r6);
        this.c.setChecked(r8);
        if (r8 == false) goto L13;
    L14:
        this.k = r2;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r1) {
    }

    @Override // com.yy.appbase.room.b
    public boolean s7() {
        return this.m;
    }
}
