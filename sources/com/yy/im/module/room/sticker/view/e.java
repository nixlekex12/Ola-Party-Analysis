package com.yy.im.module.room.sticker.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import com.yy.im.module.room.sticker.g;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class e extends CommonStatusLayout {
    private b a;
    private RecyclerView b;
    private Context c;
    private com.yy.im.module.room.sticker.e d;
    private com.yy.im.module.room.sticker.b f;

    class a extends RecyclerView.l {
        private int a;
        final /* synthetic */ e b;

        a(e r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(Rect r1, View r2, RecyclerView r3, RecyclerView.x r4) {
            r1.top = this.a;
        }
    }

    public e(@NonNull Context r1, com.yy.im.module.room.sticker.e r2, com.yy.im.module.room.sticker.b r3) {
        super(r1);
        this.c = r1;
        this.d = r2;
        this.f = r3;
        initView(r1);
    }

    private void gc() {
        b r0 = new b(this.c);
        this.a = r0;
        r0.w(this.f);
        this.b.setAdapter(this.a);
    }

    private void initView(Context r3) {
        this.b = new YYRecyclerView(r3, "WhatsAppStickerPanel");
        GridLayoutManager r0 = new GridLayoutManager(r3, 4);
        this.b.setLayoutManager(r0);
        this.b.setHasFixedSize(true);
        this.b.addItemDecoration(new a(this, w0.d(2.0f)));
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r4.leftMargin = w0.d(10.0f);
        addView(this.b, r4);
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hc() {
        if (this.a != null) goto L5;
        showLoading();
    L5:
        com.yy.im.module.room.sticker.e r0 = this.d;
        if (r0 == null) goto L9;
        r0.r();
        return;
    }

    public void setStickList(List<g> r2) {
        if (this.a != null) goto L5;
        gc();
        hideAllStatus();
    L5:
        this.a.s(r2);
    }
}
