package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.b1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.MimeType;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Album;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.IncapableCause;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Item;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SelectViewMain extends DefaultWindow implements AdapterView.OnItemSelectedListener, com.yy.appbase.room.b, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.a.b, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b, View.OnClickListener {
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.b a;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.d b;
    private SimpleTitleBar c;
    private i d;
    private RelativeLayout f;
    private final com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.a g;
    private final com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.c h;
    private YYTextView i;
    private YYFrameLayout j;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a p;

    class a extends com.yy.appbase.permission.helper.j {
        final /* synthetic */ Message a;
        final /* synthetic */ Bundle b;
        final /* synthetic */ Item c;
        final /* synthetic */ SelectViewMain d;

        a(SelectViewMain r1, Message r2, Bundle r3, Item r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r3) {
            Message r4 = this.a;
            r4.what = com.yy.appbase.a.A;
            r4.arg1 = 1;
            this.b.putString(RemoteMessageConst.Notification.URL, w1.Q(this.d.getContext(), this.c.uri));
            this.b.putFloat("width", this.c.width);
            this.b.putFloat("height", this.c.height);
            this.b.putInt("dataSource", 2);
            if (SelectViewMain.Fc(this.d) != 6) goto L5;
            this.b.putBoolean("close_channel", false);
        L5:
            this.a.obj = this.b;
        }
    }

    public interface b {
        void a();
    }

    public SelectViewMain(Context r2, g0 r3, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a r4) {
        super(r2, r3, "Ablum");
        this.g = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.a();
        this.h = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.c(getContext());
        this.k = r4.d;
        this.m = r4.b;
        this.n = r4.a;
        this.o = r4.e;
        this.p = r4;
        this.l = r4.c;
        Kc();
        init();
    }

    public static /* synthetic */ void Ac(SelectViewMain r0, List r1) {
        r0.Nc(r1);
    }

    public static /* synthetic */ void Bc(SelectViewMain r0, Item r1) {
        r0.Sc(r1);
    }

    public static /* synthetic */ void Cc(SelectViewMain r0) {
        r0.Uc();
    }

    public static /* synthetic */ void Ec(SelectViewMain r0, com.yy.base.image.compress.a r1, Item r2) {
        r0.Oc(r1, r2);
    }

    static /* synthetic */ int Fc(SelectViewMain r0) {
        return r0.o;
    }

    private void Ic(final List<Item> r2) {
        u.q(new m(this, r2));
    }

    private void Jc(final Item r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        u.q(new l(this, r2));
    }

    private void Kc() {
        this.h.k(null);
    }

    private static /* synthetic */ void Mc(List r2) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.camera.base.ablum_select.a.d;
        r0.obj = r2;
        r0.arg1 = 1;
        v.r().v(r0);
    }

    private /* synthetic */ void Nc(List r9) {
        final ArrayList r0 = new ArrayList();
        int r2 = 0;
    L4:
        if (r2 >= r9.size()) goto L18;
        com.yy.base.image.compress.a r3 = new com.yy.base.image.compress.a();
        String r4 = w1.Q(getContext(), ((Item) r9.get(r2)).uri);
        r3.b = r4;
        if (w1.j0(r4) == false) goto L16;
        r3.c = ((Item) r9.get(r2)).width;
        int r5 = ((Item) r9.get(r2)).height;
        r3.d = r5;
        if (r3.c != 0) goto L12;
        if (r5 != 0) goto L12;
        Point r6 = x1.g(getContext().getContentResolver(), ((Item) r9.get(r2)).uri);
        r3.c = r6.x;
        r3.d = r6.y;
    L12:
        com.yy.base.logger.m.l("SelectViewMain", " photo need index=" + r2 + "，photo size:" + r3.c + " " + r3.d, new Object[0]);
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.c.d(r3.b) == false) goto L15;
        r3.d = ((Item) r9.get(r2)).width;
        r3.c = ((Item) r9.get(r2)).height;
        com.yy.base.logger.m.l("SelectViewMain", " photo need rotate index=" + r2 + " " + r3.c + " " + r3.d, new Object[0]);
    L15:
        r0.add(r3);
    L16:
        r2 = r2 + 1;
        goto L4
    L18:
        if (com.yy.appbase.account.b.n() <= 0) goto L24;
        u.W(new q(r0));
        return;
    }

    private /* synthetic */ void Oc(com.yy.base.image.compress.a r4, Item r5) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.camera.base.ablum_select.a.d;
        r0.obj = r4;
        v.r().v(r0);
        if (this.o != 6) goto L6;
        Message r1 = Message.obtain();
        r1.what = com.yy.framework.core.d.ALBUM_SELECTED_VIDEO;
        r4.e = (int) r5.duration;
        r1.obj = r4;
        v.r().v(r1);
        return;
    }

    private /* synthetic */ void Sc(final Item r8) {
        String r0 = w1.Q(getContext(), r8.getContentUri());
        if (w1.j0(r0) == false) goto L16;
        if (b1.c() == false) goto L16;
        if (w1.m0(r0) == true) goto L16;
        if (w1.e0(r8.getContentUri().toString()) == false) goto L16;
        int r1 = r0.lastIndexOf(".");
        if (r1 < 0) goto L13;
        String r2 = r0.substring(r1);
    L14:
        File r3 = w1.b0(com.yy.base.g.b, com.yy.appbase.account.b.n() + "_" + System.currentTimeMillis() + "_copy" + r2);
        w1.u(r8.getContentUri(), r3.getAbsolutePath());
        r0 = r3.getAbsolutePath();
        goto L16
    L13:
        r2 = ".mp4";
    L16:
        if (TextUtils.isEmpty(r0) == true) goto L18;
        com.yy.hiyo.videorecord.bean.c r4 = ((com.yy.hiyo.videorecord.u) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.u.class)).sv(r0);
    L19:
        final com.yy.base.image.compress.a r5 = new com.yy.base.image.compress.a();
        r5.e = (int) (r8.duration / 1000);
        r5.c = r8.width;
        r5.d = r8.height;
        r5.b = r0;
        if (r4 != null) goto L22;
    L32:
        u.W(new p(this, r5, r8));
        return;
    L22:
        if (r4.j <= 0) goto L32;
        if (r4.k <= 0) goto L32;
        if (Math.abs(r4.n) != 90.0d) goto L28;
    L31:
        r5.c = r4.k;
        r5.d = r4.j;
        com.yy.base.logger.m.l("SelectViewMain", " vedio need rotate=" + r5.c + " " + r5.d, new Object[0]);
        goto L32
    L28:
        if (Math.abs(r4.n) == 270.0d) goto L31;
        r5.c = r4.j;
        r5.d = r4.k;
        goto L32
    L18:
        r4 = null;
        goto L19
    }

    private static /* synthetic */ void Tc(View r2) {
        v.r().b(com.yy.hiyo.camera.base.ablum_select.a.b, 1001);
    }

    private /* synthetic */ void Uc() {
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r0 = this.k;
        if ((r0 instanceof com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.InterfaceC1194b) == true) goto L5;
        return;
    L5:
        if (((com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.InterfaceC1194b) r0).ga() == null) goto L9;
        com.yy.yylite.commonbase.hiido.i.O(((com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.InterfaceC1194b) this.k).ga().p("function_id", "choose_photo_album_click"));
        return;
    }

    private /* synthetic */ void Vc(Cursor r4) {
        r4.moveToPosition(this.g.b());
        this.a.k(getContext(), this.g.b());
        Album r5 = Album.valueOf(r4);
        if (r5.isAll() == true) goto L5;
    L7:
        cd(r5);
        return;
    L5:
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().j == false) goto L7;
        r5.addCaptureCount();
        goto L7
    }

    private void Yc(Album r10) {
        if (r10 != null) goto L5;
        return;
    L5:
        if (this.d != null) goto L7;
    L10:
        this.d = new i(this.m, this.n, getContext(), r10, this.p, this, this.h);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-1, -1);
        r11.topMargin = w0.d(48.0f) + SystemUtils.m(getContext());
        r11.bottomMargin = w0.d(50.0f);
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

    private void ad(List<String> r3) {
        if (this.o == 10) goto L5;
        v.r().a(com.yy.hiyo.camera.base.ablum_select.a.f);
        v.r().a(com.yy.hiyo.camera.base.ablum_select.a.b);
    L5:
        bd();
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r0 = this.k;
        if (r0 == null) goto L9;
        r0.g0(r3);
        return;
    }

    private void bd() {
        if (this.m != 2) goto L5;
    L6:
        List<Item> r0 = this.h.b();
        if (r0.size() == 1) goto L9;
    L11:
        Ic(r0);
        return;
    L9:
        if (MimeType.isVideo(r0.get(0).mimeType) == false) goto L11;
        Jc(r0.get(0));
        return;
    L5:
        if (this.o == 6) goto L6;
    }

    private void cd(Album r2) {
        if (r2.isAll() == true) goto L5;
    L7:
        Yc(r2);
        return;
    L5:
        if (r2.isEmpty() == false) goto L7;
    }

    private void dd() {
        int r0 = this.h.e();
        if (r0 != 0) goto L5;
        this.j.setEnabled(false);
        this.i.setText(x0.k(R.string.button_sure_default));
        this.i.setAlpha(0.5f);
        return;
    L5:
        this.j.setEnabled(true);
        this.i.setAlpha(1.0f);
        this.i.setText(Html.fromHtml(x0.l(R.string.button_sure, new Object[]{Integer.valueOf(r0)})));
    }

    private void init() {
        setBackgroundColor(getResources().getColor(R.color.common_widget_bg));
        SimpleTitleBar r0 = new SimpleTitleBar(getContext());
        this.c = r0;
        r0.C3(R.drawable.icon_nav_back, new n());
        this.b = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.d(getContext(), null, false);
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.b r1 = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.b(getContext());
        this.a = r1;
        r1.g(this);
        this.a.j(this.c.getLeftTextView());
        this.a.i(this.c);
        this.a.f(this.b);
        this.a.h(new o(this));
        this.g.d((FragmentActivity) getContext(), this);
        this.g.c();
        getBarLayer().addView(this.c, new FrameLayout.LayoutParams(-1, w0.d(48.0f)));
        this.f = new YYRelativeLayout(getContext());
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, -1);
        getBarLayer().addView(this.f, r2);
        if (this.m != 1) goto L5;
        int r3 = R.layout.album_bottom_send_emoji;
    L6:
        View r4 = LayoutInflater.from(getContext()).inflate(r3, null);
        YYFrameLayout r5 = (YYFrameLayout) r4.findViewById(R.id.album_fl_send);
        this.j = r5;
        r5.setEnabled(false);
        this.j.setOnClickListener(this);
        this.i = (YYTextView) r4.findViewById(R.id.album_tv_select_num);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, w0.d(50.0f));
        r6.addRule(12);
        this.f.addView(r4, r6);
        return;
    L5:
        r3 = R.layout.album_bottom_send;
        goto L6
    }

    public static /* synthetic */ void uc(SelectViewMain r0, Cursor r1) {
        r0.Vc(r1);
    }

    public static /* synthetic */ void wc(View r0) {
        Tc(r0);
    }

    public static /* synthetic */ void xc(List r0) {
        Mc(r0);
    }

    public void F4() {
        i r0 = this.d;
        if (r0 == null) goto L5;
        r0.F4();
    L5:
        dd();
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.a.b
    public void U9() {
        this.b.swapCursor(null);
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b
    public Boolean Y4(Album r4, Item r5, int r6) {
        if (this.h.i(r5) == false) goto L14;
        Object[] r7 = {this.h.g(r5), this.h, this.k};
        Message r8 = Message.obtain();
        Bundle r0 = new Bundle();
        r0.putInt(RemoteMessageConst.FROM, this.o);
        if (MimeType.isVideo(r5.mimeType) == true) goto L15;
        r0.putBoolean("disable_channel_mini", this.l);
        r8.what = com.yy.hiyo.camera.base.ablum_select.a.e;
        r8.obj = r7;
        r8.setData(r0);
    L11:
        v.r().v(r8);
        return Boolean.TRUE;
    L15:
        com.yy.appbase.permission.helper.e.f((Activity) getContext(), new a(this, r8, r0, r5));     // Catch: Exception -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L11
    L14:
        return Boolean.FALSE;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.adapter.c.b
    public void e8(Item r2, int r3) {
        IncapableCause r4 = this.h.h(r2);
        if (r4 == null) goto L5;
        IncapableCause.a(getContext(), r4);
        return;
    L5:
        ArrayList r5 = new ArrayList(1);
        r5.add(w1.Q(getContext(), r2.getContentUri()));
        ad(r5);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.c;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.album_fl_send) goto L6;
        ad(this.h.c());
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.g.e();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> r1, View r2, int r3, long r4) {
        this.g.g(r3);
        this.b.getCursor().moveToPosition(r3);
        Album r5 = Album.valueOf(this.b.getCursor());
        if (r5.isAll() == true) goto L5;
    L7:
        cd(r5);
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
        dd();
    }

    @Override // com.yy.appbase.room.b
    public boolean s7() {
        return this.l;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.a.b
    public void x2(final Cursor r3) {
        this.b.swapCursor(r3);
        new Handler(Looper.getMainLooper()).post(new r(this, r3));
    }
}
