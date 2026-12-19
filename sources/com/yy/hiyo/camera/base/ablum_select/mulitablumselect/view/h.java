package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.b1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.MimeType;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Album;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Item;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class h extends YYLinearLayout implements AdapterView.OnItemSelectedListener, com.yy.appbase.room.b, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.a.b, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b, View.OnClickListener, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.d {
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.b a;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.d b;
    private SimpleTitleBar c;
    private i d;
    private RelativeLayout f;
    private final com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.a g;
    private final com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.c h;
    private YYTextView i;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c j;
    private boolean k;
    private int l;
    private int m;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a n;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.d o;

    public h(Context r2, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a r3) {
        super(r2);
        this.g = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.a();
        this.h = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.c(getContext());
        this.o = null;
        this.j = r3.d;
        this.l = r3.b;
        this.m = r3.a;
        this.n = r3;
        this.k = r3.c;
        H();
        F();
    }

    public static /* synthetic */ void A(h r0, List r1) {
        r0.K(r1);
    }

    public static /* synthetic */ void B(List r0) {
        J(r0);
    }

    public static /* synthetic */ void C(View r0) {
        N(r0);
    }

    private void D(final List<Item> r2) {
        u.q(new b(this, r2));
    }

    private void E(final Item r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        u.q(new a(this, r2));
    }

    private void F() {
        setBackgroundColor(getResources().getColor(R.color.common_widget_bg));
        setOrientation(1);
        SimpleTitleBar r0 = new SimpleTitleBar(getContext());
        this.c = r0;
        r0.C3(R.drawable.icon_nav_back, new f());
        this.c.H3(getResources().getString(R.string.btn_create_samecity_next), this);
        this.b = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.d(getContext(), null, false);
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.b r1 = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.b(getContext());
        this.a = r1;
        r1.g(this);
        this.a.j(this.c.getLeftTextView());
        this.a.i(this.c);
        this.a.f(this.b);
        this.a.h(new g(this));
        this.g.d((FragmentActivity) getContext(), this);
        this.g.c();
        addView(this.c, new LinearLayout.LayoutParams(-1, w0.d(48.0f)));
        this.f = new YYRelativeLayout(getContext());
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-1, 0);
        r2.weight = 1.0f;
        r2.bottomMargin = w0.d(70.0f);
        addView(this.f, r2);
        this.i = (YYTextView) this.c.getRightView();
        int r3 = getResources().getDimensionPixelOffset(R.dimen.dist_6dp);
        int r4 = getResources().getDimensionPixelOffset(R.dimen.dist_12dp);
        this.i.setPadding(r4, r3, r4, r3);
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) this.i.getLayoutParams();
        r5.setMarginEnd(r4);
        this.i.setLayoutParams(r5);
        this.i.setTextColor(-1);
        this.i.setBackgroundResource(R.drawable.selector_radius_rectangle_action_btn_16);
        this.i.setEnabled(false);
        this.i.setOnClickListener(this);
        X();
    }

    private void H() {
        this.h.k(null);
    }

    private static /* synthetic */ void J(List r2) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.camera.base.ablum_select.a.d;
        r0.obj = r2;
        r0.arg1 = 1;
        v.r().v(r0);
    }

    private /* synthetic */ void K(List r10) {
        final ArrayList r0 = new ArrayList();
        int r2 = 0;
    L4:
        if (r2 >= r10.size()) goto L18;
        com.yy.base.image.compress.a r3 = new com.yy.base.image.compress.a();
        String r5 = w1.Q(getContext(), ((Item) r10.get(r2)).uri);
        r3.b = r5;
        if (w1.j0(r5) == false) goto L16;
        r3.c = ((Item) r10.get(r2)).width;
        int r6 = ((Item) r10.get(r2)).height;
        r3.d = r6;
        if (r3.c != 0) goto L12;
        if (r6 != 0) goto L12;
        Point r7 = x1.g(getContext().getContentResolver(), ((Item) r10.get(r2)).uri);
        r3.c = r7.x;
        r3.d = r7.y;
    L12:
        com.yy.base.logger.m.l("AlbumSelectPage", " photo need index=" + r2 + "，photo size:" + r3.c + " " + r3.d, new Object[0]);
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.c.d(r3.b) == false) goto L15;
        int r8 = r3.c;
        int r9 = r3.d;
        int r11 = r8 ^ r9;
        int r12 = r9 ^ r11;
        r3.d = r12;
        r3.c = r11 ^ r12;
        com.yy.base.logger.m.l("AlbumSelectPage", " photo need rotate index=" + r2 + "，photo size:" + r3.c + " " + r3.d, new Object[0]);
    L15:
        r0.add(r3);
    L16:
        r2 = r2 + 1;
        goto L4
    L18:
        if (r0.size() <= 0) goto L20;
        u.W(new c(r0));
        return;
    L20:
        ToastUtils.l(com.yy.base.g.b, R.string.select_file_not_exist);
        com.yy.base.logger.m.w("AlbumSelectPage", "photoFile is empty", new Object[0]);
    }

    private static /* synthetic */ void L(com.yy.base.image.compress.a r2) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.camera.base.ablum_select.a.d;
        r0.obj = r2;
        v.r().v(r0);
    }

    private /* synthetic */ void M(Item r7) {
        String r0 = w1.Q(getContext(), r7.getContentUri());
        if (TextUtils.isEmpty(r0) == true) goto L5;
        com.yy.hiyo.videorecord.bean.c r1 = ((com.yy.hiyo.videorecord.u) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.u.class)).sv(r0);
    L6:
        final com.yy.base.image.compress.a r2 = new com.yy.base.image.compress.a();
        r2.e = (int) (r7.duration / 1000);
        r2.c = r7.width;
        r2.d = r7.height;
        r2.g = r1.g;
        r2.h = r1.i;
        if (r1.j > 0) goto L9;
    L17:
        u.W(new d(r2));
        return;
    L9:
        if (r1.k <= 0) goto L17;
        if (Math.abs(r1.n) != 90.0d) goto L13;
    L16:
        r2.c = r1.k;
        r2.d = r1.j;
        com.yy.base.logger.m.l("AlbumSelectPage", " vedio need rotate=" + r2.c + " " + r2.d, new Object[0]);
        goto L17
    L13:
        if (Math.abs(r1.n) == 270.0d) goto L16;
        r2.c = r1.j;
        r2.d = r1.k;
        goto L17
    L5:
        r1 = null;
        goto L6
    }

    private static /* synthetic */ void N(View r2) {
        v.r().b(com.yy.appbase.a.I, 1000);
    }

    private /* synthetic */ void O() {
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r0 = this.j;
        if ((r0 instanceof com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.InterfaceC1194b) == true) goto L5;
        return;
    L5:
        if (((com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.InterfaceC1194b) r0).ga() == null) goto L9;
        com.yy.yylite.commonbase.hiido.i.O(((com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.InterfaceC1194b) this.j).ga().p("function_id", "choose_photo_album_click"));
        return;
    }

    private /* synthetic */ void P(Cursor r4) {
        r4.moveToPosition(this.g.b());
        this.a.k(getContext(), this.g.b());
        Album r5 = Album.valueOf(r4);
        if (r5.isAll() == true) goto L5;
    L7:
        V(r5);
        return;
    L5:
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().j == false) goto L7;
        r5.addCaptureCount();
        goto L7
    }

    private void T(Album r10) {
        if (r10 != null) goto L5;
        return;
    L5:
        if (this.d != null) goto L7;
    L10:
        this.d = new i(this.l, this.m, getContext(), r10, this.n, this, this.h);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-1, -1);
        this.f.addView(this.d, r11);
        return;
    L7:
        if (p1.n(r10.getId(), this.d.getAlbumId()) == false) goto L9;
        return;
    L9:
        this.f.removeView(this.d);
        this.d = null;
        goto L10
    }

    private void U() {
        int r0 = this.l;
        if (r0 != 2) goto L5;
    L8:
        List<Item> r1 = this.h.b();
        if (r1.size() == 1) goto L11;
    L13:
        D(r1);
        return;
    L11:
        if (MimeType.isVideo(r1.get(0).mimeType) == false) goto L13;
        E(r1.get(0));
        return;
    L5:
        if (r0 == 3) goto L8;
        if (r0 == 4) goto L8;
    }

    private void V(Album r2) {
        if (r2.isAll() == true) goto L5;
    L7:
        T(r2);
        return;
    L5:
        if (r2.isEmpty() == false) goto L7;
    }

    private void X() {
        if (this.h.e() != 0) goto L5;
        YYTextView r0 = this.i;
        boolean r1 = false;
    L6:
        r0.setEnabled(r1);
        return;
    L5:
        r0 = this.i;
        r1 = true;
        goto L6
    }

    public static /* synthetic */ void r(h r0) {
        r0.O();
    }

    public static /* synthetic */ void s(h r0, Item r1) {
        r0.M(r1);
    }

    public static /* synthetic */ void u(com.yy.base.image.compress.a r0) {
        L(r0);
    }

    public static /* synthetic */ void z(h r0, Cursor r1) {
        r0.P(r1);
    }

    public void F4() {
        i r0 = this.d;
        if (r0 == null) goto L5;
        r0.F4();
    L5:
        X();
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.a.b
    public void U9() {
        this.b.swapCursor(null);
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.d
    public void W5(int r2) {
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.d r0 = this.o;
        if (r0 == null) goto L6;
        r0.W5(r2);
        return;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b
    public Boolean Y4(Album r5, Item r6, int r7) {
        if (this.h.i(r6) == false) goto L15;
        Object[] r8 = {this.h.g(r6), this.h, this.j};
        Message r9 = Message.obtain();
        Bundle r2 = new Bundle();
        if (MimeType.isVideo(r6.mimeType) == false) goto L11;
        r9.what = com.yy.appbase.a.A;
        r9.arg1 = 1;
        if (b1.c() == false) goto L9;
        String r10 = w1.U(r6.uri);
    L10:
        r2.putString(RemoteMessageConst.Notification.URL, r10);
        r2.putFloat("width", r6.width);
        r2.putFloat("height", r6.height);
        r2.putInt("dataSource", 2);
        r9.obj = r2;
    L12:
        v.r().v(r9);
        return Boolean.TRUE;
    L9:
        r10 = w1.Q(getContext(), r6.uri);
        goto L10
    L11:
        r2.putBoolean("disable_channel_mini", this.k);
        r9.what = com.yy.hiyo.camera.base.ablum_select.a.e;
        r9.obj = r8;
        r9.setData(r2);
        goto L12
    L15:
        return Boolean.FALSE;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b
    public void e8(Item r1, int r2) {
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3 != this.i) goto L17;
        List<Item> r4 = this.h.b();
        if (r4.size() == 1) goto L7;
    L12:
        List<String> r5 = this.h.c();
        if (com.yy.base.utils.r.f(r5) == true) goto L15;
        v.r().e(com.yy.appbase.a.N, r5);
        return;
    L15:
        ToastUtils.l(com.yy.base.g.b, R.string.select_file_not_exist);
        return;
    L7:
        if (MimeType.isVideo(r4.get(0).mimeType) == false) goto L12;
        v.r().a(com.yy.hiyo.camera.base.ablum_select.a.f);
        v.r().a(com.yy.hiyo.camera.base.ablum_select.a.b);
        U();
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r6 = this.j;
        if (r6 == null) goto L11;
        r6.g0(this.h.c());
    L11:
        v.r().a(com.yy.appbase.a.I);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g.e();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> r1, View r2, int r3, long r4) {
        this.g.g(r3);
        this.b.getCursor().moveToPosition(r3);
        Album r5 = Album.valueOf(this.b.getCursor());
        if (r5.isAll() == true) goto L5;
    L7:
        V(r5);
        return;
    L5:
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().j == false) goto L7;
        r5.addCaptureCount();
        goto L7
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> r1) {
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b
    public void r2() {
        X();
    }

    @Override // com.yy.appbase.room.b
    public boolean s7() {
        return this.k;
    }

    public void setCameraClick(com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.d r1) {
        this.o = r1;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.a.b
    public void x2(final Cursor r3) {
        this.b.swapCursor(r3);
        new Handler(Looper.getMainLooper()).post(new e(this, r3));
    }
}
