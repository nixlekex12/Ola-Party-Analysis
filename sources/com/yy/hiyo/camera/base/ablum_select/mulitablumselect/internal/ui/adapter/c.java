package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.g5;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.MimeType;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Album;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.IncapableCause;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Item;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.CheckView;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.MediaGrid;

/* JADX INFO: loaded from: classes6.dex */
public class c extends h<RecyclerView.a0> implements MediaGrid.a {
    private final com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.c l;
    private final Drawable m;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a n;
    private b o;
    private d p;
    private RecyclerView q;
    private int r;
    private int s;
    private boolean t;
    private boolean u;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a v;

    private static class a extends RecyclerView.a0 {
        private YYTextView b;

        a(View r2) {
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.hint);
        }

        static /* synthetic */ YYTextView s(a r0) {
            return r0.b;
        }
    }

    public interface b {
        Boolean Y4(Album r1, Item r2, int r3);

        void e8(Item r1, int r2);

        void r2();
    }

    /* JADX INFO: renamed from: com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c$c, reason: collision with other inner class name */
    private static class C1197c extends RecyclerView.a0 {
        private MediaGrid b;

        C1197c(View r1) {
            super(r1);
            this.b = (MediaGrid) r1;
        }

        static /* synthetic */ MediaGrid s(C1197c r0) {
            return r0.b;
        }
    }

    public interface d {
        void W5(int r1);
    }

    public interface e {
        void a();
    }

    private static class f extends RecyclerView.a0 {
        public f(@NonNull View r1) {
            super(r1);
        }
    }

    public c(int r2, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a r3, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.c r4, RecyclerView r5) {
        super(null);
        this.s = 9;
        this.k = r2;
        this.v = r3;
        this.n = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b();
        this.l = r4;
        this.m = new ColorDrawable(Color.parseColor("#37474F"));
        this.q = r5;
        int r6 = this.k;
        if (r6 != 2) goto L5;
    L10:
        this.u = true;
        this.t = true;
        return;
    L5:
        if (r6 == 3) goto L10;
        if (r6 == 4) goto L10;
        this.t = false;
        this.u = false;
    }

    private int A(Context r4) {
        if (this.r != 0) goto L6;
        int r0 = ((GridLayoutManager) this.q.getLayoutManager()).k();
        int r1 = (r4.getResources().getDisplayMetrics().widthPixels - (r4.getResources().getDimensionPixelSize(R.dimen.media_grid_spacing) * (r0 - 1))) / r0;
        this.r = r1;
        this.r = (int) (r1 * this.n.m);
    L6:
        return this.r;
    }

    private static /* synthetic */ void B(View r1) {
        if ((r1.getContext() instanceof e) == false) goto L6;
        ((e) r1.getContext()).a();
        return;
    }

    private /* synthetic */ void C(View r2) {
        d r3 = this.p;
        if (r3 == null) goto L6;
        r3.W5(1);
        return;
    }

    private void D() {
        notifyDataSetChanged();
        b r0 = this.o;
        if (r0 == null) goto L6;
        r0.r2();
        return;
    }

    private void E(Item r3, boolean r4) {
        if (this.u == true) goto L5;
        return;
    L5:
        if (MimeType.isVideo(r3.mimeType) == false) goto L10;
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a r5 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b();
        if (r4 == false) goto L9;
        this.s = r5.f;
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().f = 1;
        notifyDataSetChanged();
        return;
    L9:
        r5.f = this.s;
        return;
    L10:
        int r6 = this.l.e();
        if (r4 == false) goto L13;
    L12:
        this.t = false;
        return;
    L13:
        if (r6 != 0) goto L12;
        this.t = true;
    }

    private void H(Item r6, MediaGrid r7) {
        if (this.n.e == false) goto L18;
        int r0 = this.l.d(r6);
        if (r0 <= 0) goto L8;
    L6:
        r7.setCheckEnabled(true);
        r7.setCheckedNum(r0);
        return;
    L8:
        if (this.l.j() == false) goto L11;
    L9:
        r7.setCheckEnabled(false);
        r7.setCheckedNum(Integer.MIN_VALUE);
        return;
    L11:
        if (this.u == false) goto L6;
        if (this.t == true) goto L6;
        if (MimeType.isVideo(r6.mimeType) == false) goto L6;
    L18:
        if (this.l.i(r6) == false) goto L21;
        r7.setCheckEnabled(true);
        r7.setChecked(true);
        return;
    L21:
        if (this.l.j() == false) goto L25;
    L22:
        r7.setCheckEnabled(false);
    L23:
        r7.setChecked(false);
        return;
    L25:
        if (this.u == true) goto L27;
    L31:
        r7.setCheckEnabled(true);
        goto L23
    L27:
        if (this.t == true) goto L31;
        if (MimeType.isVideo(r6.mimeType) == false) goto L31;
        goto L31
    }

    public static /* synthetic */ void w(View r0) {
        B(r0);
    }

    public static /* synthetic */ void x(c r0, View r1) {
        r0.C(r1);
    }

    private boolean y(Context r2, Item r3) {
        IncapableCause r4 = this.l.h(r3);
        IncapableCause.a(r2, r4);
        if (r4 != null) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean z(Context r14, Item r15) {
        if (MimeType.isVideo(r15.mimeType) == false) goto L17;
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a r0 = this.v;
        if (r0 == null) goto L17;
        if (r0.e != 6) goto L17;
        if (r0.f == false) goto L12;
        ToastUtils.q(r14, x0.l(R.string.btn_group_msg_disable_video, new Object[]{Long.valueOf(r0.g)}), 0);
        return false;
    L12:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROUP_VIDEO_MSG);
        if ((r1 instanceof g5) == false) goto L17;
        int r2 = ((g5) r1).a();
        if (r2 <= 0) goto L17;
        long r3 = r2 * 1000;
    L19:
        if (this.u == true) goto L21;
        return true;
    L21:
        if (MimeType.isVideo(r15.mimeType) == true) goto L23;
        return true;
    L23:
        if (this.k == 4) goto L45;
        long r5 = r15.duration;
        if (r5 >= 3000) goto L29;
        String r4 = x0.l(R.string.tips_album_video_too_short, new Object[]{3L});
    L27:
        ToastUtils.q(r14, r4, 0);
    L34:
        long r6 = r15.duration;
        if (r6 >= 3000) goto L37;
    L41:
        return false;
    L37:
        if (r6 > r3) goto L41;
        if (r15.size >= 26214400) goto L41;
        return true;
    L29:
        if (r5 <= r3) goto L32;
        r4 = x0.l(R.string.tips_album_video_too_long, new Object[]{Long.valueOf(r3 / 1000)});
        goto L27
    L32:
        if (r15.size <= 26214400) goto L34;
        ToastUtils.l(r14, R.string.video_file_size_limit);
        goto L34
    L45:
        return true;
    L17:
        r3 = 60000;
        goto L19
    }

    public void F(d r1) {
        this.p = r1;
    }

    public void G(b r1) {
        this.o = r1;
    }

    public void I() {
        this.o = null;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.MediaGrid.a
    public void a(CheckView r5, Item r6, RecyclerView.a0 r7) {
        if (this.n.e == false) goto L12;
        if (this.l.d(r6) == Integer.MIN_VALUE) goto L7;
    L13:
        this.l.m(r6);
        D();
        E(r6, false);
        return;
    L7:
        if (y(r7.itemView.getContext(), r6) == true) goto L9;
        return;
    L9:
        if (z(r5.getContext(), r6) == false) goto L21;
    L18:
        this.l.a(r6);
        D();
        E(r6, true);
        return;
    L21:
        return;
    L12:
        if (this.l.i(r6) == true) goto L13;
        if (z(r5.getContext(), r6) == true) goto L17;
        return;
    L17:
        if (y(r7.itemView.getContext(), r6) == true) goto L18;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.MediaGrid.a
    public boolean b(ImageView r2, Item r3, RecyclerView.a0 r4) {
        b r5 = this.o;
        if (r5 != null) goto L5;
        return false;
    L5:
        if (this.n.s == false) goto L9;
        r5.e8(r3, r4.getAdapterPosition());
        return true;
    L9:
        return r5.Y4(null, r3, r4.getAdapterPosition()).booleanValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup r3, int r4) {
        if (r4 != 1) goto L7;
        a r5 = new a(LayoutInflater.from(r3.getContext()).inflate(R.layout.photo_capture_item, r3, false));
        r5.itemView.setOnClickListener(new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.a());
        return r5;
    L7:
        if (r4 != 2) goto L11;
        return new C1197c(new MediaGrid(r3.getContext()));
    L11:
        if (r4 != 3) goto L14;
        View r6 = LayoutInflater.from(r3.getContext()).inflate(R.layout.item_album_take_photo, r3, false);
        f r7 = new f(r6);
        r6.setOnClickListener(new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.b(this));
        return r7;
    L14:
        return null;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.h
    public int s(int r4, Cursor r5) {
        if (this.k != 2) goto L20;
        if (getItemCount() <= 0) goto L15;
        if (r4 != 0) goto L10;
        return 3;
    L10:
        if (Item.valueOf(r5).isCapture() == true) goto L24;
        return 2;
    L24:
        return 1;
    L15:
        if (Item.valueOf(r5).isCapture() == true) goto L25;
        return 2;
    L25:
        return 1;
    L20:
        if (Item.valueOf(r5).isCapture() == true) goto L26;
        return 2;
    L26:
        return 1;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.h
    protected void u(RecyclerView.a0 r11, Cursor r12) {
        if ((r11 instanceof a) == false) goto L16;
        a r13 = (a) r11;
        Drawable[] r14 = a.s(r13).getCompoundDrawables();
        int r2 = 0;
    L6:
        if (r2 >= r14.length) goto L14;
        Drawable r3 = r14[r2];
        if (r3 == null) goto L13;
        Drawable.ConstantState r4 = r3.getConstantState();
        if (r4 == null) goto L13;
        Drawable r5 = r4.newDrawable().mutate();
        r5.setColorFilter(Color.parseColor("#424242"), PorterDuff.Mode.SRC_IN);
        r5.setBounds(r3.getBounds());
        r14[r2] = r5;
    L13:
        r2 = r2 + 1;
        goto L6
    L14:
        a.s(r13).setCompoundDrawables(r14[0], r14[1], r14[2], r14[3]);
        return;
    L16:
        if ((r11 instanceof C1197c) == false) goto L19;
        C1197c r0 = (C1197c) r11;
        Item r15 = Item.valueOf(r12);
        MediaGrid r6 = C1197c.s(r0);
        int r7 = A(C1197c.s(r0).getContext());
        Drawable r8 = this.m;
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a r9 = this.n;
        r6.lc(new MediaGrid.b(r7, r8, r9.e, r11, !r9.s));
        C1197c.s(r0).gc(r15);
        C1197c.s(r0).setOnMediaGridClickListener(this);
        H(r15, C1197c.s(r0));
        return;
    L19:
        if ((r11 instanceof f) == false) goto L28;
        ViewGroup.LayoutParams r16 = r11.itemView.getLayoutParams();
        r16.height = r16.width;
        r11.itemView.setLayoutParams(r16);
        return;
    }
}
