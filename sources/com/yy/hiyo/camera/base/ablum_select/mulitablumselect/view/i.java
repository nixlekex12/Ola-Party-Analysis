package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view;

import android.content.Context;
import android.database.Cursor;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.framework.core.v;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Album;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Item;

/* JADX INFO: loaded from: classes6.dex */
public class i extends YYFrameLayout implements com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.b.a, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.d {
    private final com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.b a;
    private RecyclerView b;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c c;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b d;
    private String f;
    private int g;
    private int h;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a i;

    public i(int r1, int r2, Context r3, Album r4, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a r5, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b r6, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.c r7) {
        super(r3);
        this.a = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.b();
        this.g = r1;
        this.i = r5;
        this.f = r4.getId();
        this.d = r6;
        this.h = r2;
        gc(r4, r7);
    }

    private void gc(Album r5, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.c r6) {
        YYRecyclerView r0 = new YYRecyclerView(getContext(), "MediaSelectionView");
        this.b = r0;
        addView(r0, new RecyclerView.LayoutParams(-1, -1));
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c r1 = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c(this.g, this.i, r6, this.b);
        this.c = r1;
        r1.G(this);
        this.c.F(this);
        this.b.setHasFixedSize(true);
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a r7 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b();
        if (r7.l <= 0) goto L5;
        int r8 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.e.a(getContext(), r7.l);
    L6:
        this.b.setLayoutManager(new GridLayoutManager(getContext(), r8));
        int r2 = getResources().getDimensionPixelSize(R.dimen.media_grid_spacing);
        this.b.addItemDecoration(new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.d(r8, r2, false));
        this.b.setAdapter(this.c);
        this.a.b((FragmentActivity) getContext(), this);
        this.a.a(r5, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().j);
        return;
    L5:
        r8 = r7.k;
        goto L6
    }

    public void F4() {
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.notifyDataSetChanged();
        return;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.b.a
    public void O5() {
        com.yy.base.logger.m.d("vanda", "onAlbumMediaReset", new Object[0]);
        this.c.v(null);
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.d
    public void W5(int r3) {
        int r0 = this.g;
        if (r0 != 2) goto L5;
    L10:
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b r1 = this.d;
        if (r1 != null) goto L13;
    L15:
        com.yy.base.logger.m.d("MediaSelectionView", "No Callback??", new Object[0]);
        return;
    L13:
        if ((r1 instanceof com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.d) == false) goto L15;
        ((com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.d) r1).W5(r3);
        return;
    L5:
        if (r0 == 3) goto L10;
        if (r0 == 4) goto L10;
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.w;
        r4.arg1 = this.h;
        v.r().v(r4);
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b
    public Boolean Y4(Album r2, Item r3, int r4) {
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b r0 = this.d;
        if (r0 == null) goto L7;
        return r0.Y4(r2, r3, r4);
    L7:
        return Boolean.FALSE;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.b.a
    public void d4(Cursor r4) {
        com.yy.base.logger.m.d("vanda", "onAlbumMediaLoad", new Object[0]);
        this.c.v(r4);
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b
    public void e8(Item r2, int r3) {
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b r0 = this.d;
        if (r0 == null) goto L6;
        r0.e8(r2, r3);
        return;
    }

    public String getAlbumId() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.c();
        this.c.I();
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b
    public void r2() {
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b r0 = this.d;
        if (r0 == null) goto L6;
        r0.r2();
        return;
    }
}
