package com.yy.hiyo.camera.photo;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.data.ViewDimension;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.c0;
import com.yy.appbase.service.callback.m;
import com.yy.appbase.service.callback.v;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.imageloader.o;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import net.ihago.inform.srv.mgr.PunishType;
import net.ihago.uinfo.api.uinfo.ERet;

/* JADX INFO: loaded from: classes6.dex */
public class PhotoWindow extends DefaultWindow implements com.yy.appbase.room.b {
    private final m A;
    private final Context a;
    private final com.yy.hiyo.camera.photo.a b;
    private YYToolBar c;
    private View d;
    private YYImageView f;
    private YYImageView g;
    private YYTextView h;
    private YYTextView i;
    private YYTextView j;
    private long k;
    private com.yy.hiyo.camera.photo.b l;
    private ViewPagerFixed m;
    private int n;
    private List<String> o;
    private View p;
    private final ViewDimension q;
    private boolean r;
    private boolean s;
    private boolean t;
    private com.yy.hiyo.camera.base.photo.a u;
    private int v;

    @Nullable
    private String w;
    private boolean x;
    private boolean y;
    private boolean z;

    class a implements m {
        final /* synthetic */ PhotoWindow a;

        /* JADX INFO: renamed from: com.yy.hiyo.camera.photo.PhotoWindow$a$a, reason: collision with other inner class name */
        class C1201a implements com.yy.hiyo.camera.album.helpers.a.InterfaceC1190a {
            final /* synthetic */ a a;

            C1201a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.camera.album.helpers.a.InterfaceC1190a
            public void a(boolean r3) {
                if (r3 == false) goto L5;
                Context r4 = PhotoWindow.wc(this.a.a);
                int r1 = R.string.upload_success;
            L6:
                ToastUtils.q(r4, x0.k(r1), 0);
                return;
            L5:
                r4 = PhotoWindow.wc(this.a.a);
                r1 = R.string.upload_failed;
                goto L6
            }
        }

        a(PhotoWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(String r4) {
            if (TextUtils.isEmpty(r4) == false) goto L6;
            com.yy.base.featurelog.c.k("onAddPhotoClick album photo path is null");
            com.yy.base.featurelog.d.b("FTAddAvatarProfile", "onAddPhotoClick album photo path is null", new Object[0]);
            ToastUtils.q(PhotoWindow.wc(this.a), x0.k(R.string.upload_failed), 0);
            return;
        L6:
            com.yy.hiyo.camera.album.helpers.a.c(PhotoWindow.wc(this.a), r4, new C1201a(this));
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void j8() {
            com.yy.appbase.service.callback.l.b(this);
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void onBackPress() {
            com.yy.appbase.service.callback.l.a(this);
        }
    }

    class b implements m {
        final /* synthetic */ PhotoWindow a;

        class a implements c0 {
            final /* synthetic */ String a;
            final /* synthetic */ b b;

            a(b r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.appbase.service.callback.c0
            public void c(String r10, int r11) {
                UserInfoKS r4 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
                HashMap r7 = new HashMap();
                r7.put("cancel_type", "2");
                ((g0) ServiceManagerProxy.getService(g0.class)).sz(r4, false, -1, r7, null);
                com.yy.base.featurelog.c.l("onChangeAvatarClick upload onUISuccess path = " + this.a + " imageUrl = " + r10);
                com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick upload onUISuccess path = " + this.a + " imageUrl = " + r10, new Object[0]);
                PhotoWindow.Cc(this.b.a, true);
                PhotoWindow.Ec(this.b.a, false);
                PhotoWindow.Fc(this.b.a, false);
                PhotoWindow.xc(this.b.a).clear();
                PhotoWindow.xc(this.b.a).add(r10);
                PhotoWindow.Ic(this.b.a).notifyDataSetChanged();
                z.i().l(y.b(a0.A, Long.valueOf(PhotoWindow.Jc(this.b.a))));
                ToastUtils.q(PhotoWindow.wc(this.b.a), x0.k(R.string.upload_success), 0);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "click").p("element_id", "10015"));
            }

            @Override // com.yy.appbase.service.callback.b0
            public void k(int r3, String r4, String r5) {
                com.yy.base.featurelog.c.l("onChangeAvatarClick upload onResponseError response = " + r5);
                com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick upload onResponseError response = " + r5, new Object[0]);
                if (r3 == ERet.KRetUinfoAvatarLimit.getValue()) goto L6;
                ToastUtils.q(PhotoWindow.wc(this.b.a), x0.k(R.string.upload_failed), 0);
                return;
            }

            @Override // com.yy.appbase.service.callback.b0
            public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
                com.yy.base.featurelog.c.l("onChangeAvatarClick upload onError = " + r3);
                com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick upload onError = " + r3, new Object[0]);
                ToastUtils.q(PhotoWindow.wc(this.b.a), x0.k(R.string.upload_failed), 0);
            }
        }

        b(PhotoWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(String r5) {
            if (TextUtils.isEmpty(r5) == false) goto L6;
            ToastUtils.q(PhotoWindow.wc(this.a), x0.k(R.string.upload_failed), 0);
            com.yy.base.featurelog.c.l("onChangeAvatarClick avatar path is null");
            com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick avatar path is null", new Object[0]);
            return;
        L6:
            com.yy.base.featurelog.c.l("onChangeAvatarClick path = " + r5);
            com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick path = " + r5, new Object[0]);
            com.yy.base.featurelog.c.l("onChangeAvatarClick start upload image");
            com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onChangeAvatarClick start upload image", new Object[0]);
            ((g0) ServiceManagerProxy.getService(g0.class)).updateAvatar(r5, new a(this, r5));
        }

        @Override // com.yy.appbase.service.callback.m
        public void j8() {
            com.yy.appbase.service.callback.l.b(this);
            PhotoWindow.Bc(this.a);
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void onBackPress() {
            com.yy.appbase.service.callback.l.a(this);
        }
    }

    class c implements v {
        final /* synthetic */ PhotoWindow a;

        c(PhotoWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r1, long r2) {
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull UserInfoKS r3) {
            PhotoWindow.Cc(this.a, true);
            PhotoWindow.Ec(this.a, false);
            PhotoWindow.Fc(this.a, false);
            PhotoWindow.xc(this.a).clear();
            PhotoWindow.xc(this.a).add(r3.avatar);
            PhotoWindow.Ic(this.a).notifyDataSetChanged();
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_restore_avatar_success), 0);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("reuse_previous_avatar_click"));
        }
    }

    class d implements h0 {
        final /* synthetic */ PhotoWindow a;

        d(PhotoWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            PhotoWindow.Kc(this.a);
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ PhotoWindow a;

        e(PhotoWindow r1) {
            this.a = r1;
        }

        public static /* synthetic */ Unit a(e r0, String[] r1) {
            return r0.b(r1);
        }

        private /* synthetic */ Unit b(String[] r4) {
            PhotoWindow.Tc(this.a).xd(PhotoWindow.Oc(this.a), (String) PhotoWindow.xc(this.a).get(PhotoWindow.Mc(this.a)), PhotoWindow.Sc(this.a));
            return Unit.a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (r.f(PhotoWindow.xc(this.a)) == false) goto L5;
            return;
        L5:
            if (PhotoWindow.Mc(this.a) >= 0) goto L7;
            return;
        L7:
            if (PhotoWindow.Mc(this.a) >= PhotoWindow.xc(this.a).size()) goto L12;
            com.yy.appbase.permission.helper.i.a.a((Activity) PhotoWindow.wc(this.a), new com.yy.hiyo.camera.photo.h(this));
            return;
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ PhotoWindow a;

        f(PhotoWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            if (PhotoWindow.xc(this.a) == null) goto L5;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "add_photo_btn_click").p("num", String.valueOf(PhotoWindow.xc(this.a).size())));
        L5:
            ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).OI("FTAddAvatarProfile", PhotoWindow.Uc(this.a), 2, 1.2857143f);
        }
    }

    class g implements View.OnClickListener {
        final /* synthetic */ PhotoWindow a;

        g(PhotoWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            PhotoWindow.Tc(this.a).t();
        }
    }

    class h implements ZoomImageView.e {
        final /* synthetic */ PhotoWindow a;

        h(PhotoWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.camera.photo.ZoomImageView.e
        public void a(View r1) {
            PhotoWindow.Tc(this.a).t();
        }

        @Override // com.yy.hiyo.camera.photo.ZoomImageView.e
        public void b(View r1, float r2, float r3) {
            PhotoWindow.Tc(this.a).t();
        }
    }

    class i implements ViewPager.OnPageChangeListener {
        final /* synthetic */ PhotoWindow a;

        i(PhotoWindow r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            PhotoWindow.Nc(this.a, r3);
            PhotoWindow.Vc(this.a, r3);
            PhotoWindow.Yc(this.a).setText((PhotoWindow.Mc(this.a) + 1) + "/" + PhotoWindow.xc(this.a).size());
        }
    }

    class j implements Runnable {
        final /* synthetic */ Rect a;
        final /* synthetic */ PhotoWindow b;

        j(PhotoWindow r1, Rect r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.camera.base.b.a.g(PhotoWindow.ad(this.b), this.a, null);
        }
    }

    class k implements Runnable {
        final /* synthetic */ PhotoWindow a;

        k(PhotoWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).OI("FTAddAvatarProfile", PhotoWindow.Uc(this.a), 2, 1.2857143f);
        }
    }

    class l implements View.OnClickListener {
        final /* synthetic */ PhotoWindow a;

        l(PhotoWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            PhotoWindow.Ac(this.a);
            ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_USER_IMG});
        }
    }

    public PhotoWindow(Context r2, com.yy.hiyo.camera.photo.a r3, ViewDimension r4, boolean r5, @Nullable String r6) {
        super(r2, r3, "Photo");
        this.s = true;
        this.A = new a(this);
        this.q = r4;
        this.a = r2;
        this.b = r3;
        this.t = r5;
        this.w = r6;
        cd();
    }

    static /* synthetic */ void Ac(PhotoWindow r0) {
        r0.hd();
    }

    static /* synthetic */ void Bc(PhotoWindow r0) {
        r0.od();
    }

    static /* synthetic */ boolean Cc(PhotoWindow r0, boolean r1) {
        r0.x = r1;
        return r1;
    }

    static /* synthetic */ boolean Ec(PhotoWindow r0, boolean r1) {
        r0.y = r1;
        return r1;
    }

    static /* synthetic */ boolean Fc(PhotoWindow r0, boolean r1) {
        r0.z = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.camera.photo.b Ic(PhotoWindow r0) {
        return r0.l;
    }

    static /* synthetic */ long Jc(PhotoWindow r2) {
        return r2.k;
    }

    static /* synthetic */ void Kc(PhotoWindow r0) {
        r0.id();
    }

    static /* synthetic */ int Mc(PhotoWindow r0) {
        return r0.n;
    }

    static /* synthetic */ int Nc(PhotoWindow r0, int r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ boolean Oc(PhotoWindow r0) {
        return r0.t;
    }

    static /* synthetic */ String Sc(PhotoWindow r0) {
        return r0.w;
    }

    static /* synthetic */ com.yy.hiyo.camera.photo.a Tc(PhotoWindow r0) {
        return r0.b;
    }

    static /* synthetic */ m Uc(PhotoWindow r0) {
        return r0.A;
    }

    static /* synthetic */ void Vc(PhotoWindow r0, int r1) {
        r0.bd(r1);
    }

    static /* synthetic */ YYTextView Yc(PhotoWindow r0) {
        return r0.h;
    }

    static /* synthetic */ ViewPagerFixed ad(PhotoWindow r0) {
        return r0.m;
    }

    private void bd(int r8) {
        if (r8 >= 0) goto L4;
        return;
    L4:
        if (r.f(this.o) == false) goto L6;
        return;
    L6:
        if (r8 >= r.t(this.o)) goto L38;
        String r9 = this.o.get(r8);
        boolean r1 = true;
        int r2 = 0;
        if (this.r == true) goto L10;
    L12:
        boolean r0 = false;
    L13:
        if (r0 == false) goto L15;
    L23:
        r1 = r0;
    L24:
        UserInfoKS r10 = ((g0) ServiceManagerProxy.c().U(g0.class)).u3(this.k);
        long r3 = this.k;
        if (r3 > 0) goto L27;
    L31:
        YYImageView r11 = this.g;
        if (r1 == false) goto L34;
        r2 = 4;
    L34:
        r11.setVisibility(r2);
        return;
    L27:
        if (r3 == com.yy.appbase.account.b.n()) goto L31;
        if (com.yy.appbase.extensions.f.c(r10) == false) goto L31;
        this.g.setVisibility(8);
        return;
    L15:
        if (TextUtils.isEmpty(r9) == true) goto L23;
        if (r9.startsWith("http") == true) goto L23;
        File r4 = new File(r9);
        if (r4.exists() == false) goto L24;
        if (r4.isFile() == true) goto L23;
    L10:
        if (o.l(r9) == false) goto L12;
        r0 = true;
        goto L13
    }

    private void cd() {
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.window_photo, null);
        this.p = r0;
        if (r0 == null) goto L5;
        this.f = (YYImageView) r0.findViewById(R.id.iv_delete);
        this.g = (YYImageView) this.p.findViewById(R.id.iv_download);
        this.c = (YYToolBar) this.p.findViewById(R.id.toolBar);
        this.d = this.p.findViewById(R.id.backIv);
        this.h = (YYTextView) this.p.findViewById(R.id.tvTitle);
        this.i = (YYTextView) this.p.findViewById(R.id.btnAdd);
        this.m = (ViewPagerFixed) this.p.findViewById(R.id.iv_view_pager);
        this.f.setOnClickListener(new com.yy.hiyo.camera.photo.g(this));
        this.g.setOnClickListener(new e(this));
        this.i.setOnClickListener(new f(this));
        dd();
    L5:
        getBaseLayer().addView(this.p);
    }

    private void dd() {
        this.d.setOnClickListener(new g(this));
    }

    private /* synthetic */ void gd(View r1) {
        pd();
    }

    private float getRadio() {
        float r0 = 1.0f;
        ViewDimension r1 = this.q;     // Catch: Exception -> L25
        if (r1 == null) goto L27;
        int r2 = r1.width;     // Catch: Exception -> L25
        if (r2 != 0) goto L8;
        return 1.0f;
    L8:
        float r3 = r1.height / r2;     // Catch: Exception -> L25
        float r4 = (a1.f().e() * 1.0f) / a1.f().m();     // Catch: Exception -> L25
        if (this.q.width != a1.f().m()) goto L11;
    L24:
        return 1.0f;
    L11:
        if (this.q.height == (a1.f().e() - SystemUtils.m(getContext()))) goto L24;
        ViewDimension r5 = this.q;     // Catch: Exception -> L25
        int r6 = r5.height;     // Catch: Exception -> L25
        int r7 = r5.width;     // Catch: Exception -> L25
        if (r6 >= r7) goto L16;
        float r8 = r7 * 1.0f;     // Catch: Exception -> L25
        a1 r9 = a1.f();     // Catch: Exception -> L25
    L21:
        r0 = r9.m();     // Catch: Exception -> L25
    L18:
        return r8 / r0;
    L16:
        if (r3 < r4) goto L20;
        r8 = r6 * 1.0f;     // Catch: Exception -> L25
        r0 = a1.f().e() - SystemUtils.m(getContext());     // Catch: Exception -> L25
        goto L18
    L20:
        r8 = r7 * 1.0f;     // Catch: Exception -> L25
        r9 = a1.f();     // Catch: Exception -> L25
    L27:
        return r0;
    L25:
        e = move-exception;
        e.printStackTrace();
        goto L27
    }

    private void hd() {
        com.yy.hiyo.camera.base.d r0 = new com.yy.hiyo.camera.base.d(1, 1.0f);
        r0.i(this.x);
        r0.g(this.y);
        r0.j(this.z);
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).zt("FTEditAvatarProfile", new b(this), r0);
    }

    private void id() {
        if (r.f(this.o) == true) goto L10;
        int r0 = this.n;
        if (r0 >= 0) goto L7;
        return;
    L7:
        if (r0 >= this.o.size()) goto L12;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "delete_photo_btn_click").p("num", String.valueOf(this.o.size())));
        this.b.y7(this.o.get(this.n));
        return;
    L12:
        return;
    }

    private void od() {
        UserInfoKS r5 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        HashMap r8 = new HashMap();
        r8.put("cancel_type", "2");
        ((g0) ServiceManagerProxy.getService(g0.class)).sz(r5, false, -1, r8, new c(this));
    }

    private void pd() {
        com.yy.base.logger.m.l("PhotoWindow", "showDeleteConfirmDialog", new Object[0]);
        new com.yy.framework.core.ui.dialog.frame.h(this.a).x(new f0(x0.k(R.string.delete_photo_confirm), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, new d(this)));
    }

    public static /* synthetic */ void uc(PhotoWindow r0, View r1) {
        r0.gd(r1);
    }

    static /* synthetic */ Context wc(PhotoWindow r0) {
        return r0.a;
    }

    static /* synthetic */ List xc(PhotoWindow r0) {
        return r0.o;
    }

    public void ed(List<String> r9, List<String> r10, long r11, int r13, boolean r14) {
        this.k = r11;
        if (r11 != com.yy.appbase.account.b.n()) goto L12;
        int r0 = this.v;
        if (r0 == 3) goto L9;
        if (r0 != 4) goto L12;
    L9:
        if (r9.size() >= 9) goto L11;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "add_photo_btn_show").p("num", String.valueOf(r9.size())));
    L11:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "delete_photo_btn_show").p("num", String.valueOf(r9.size())));
    L13:
        this.r = r14;
        this.o = r9;
        if (r9 != null) goto L16;
        this.o = new ArrayList(0);
    L16:
        this.n = r13;
        com.yy.hiyo.camera.photo.b r1 = new com.yy.hiyo.camera.photo.b(r9, r10);
        this.l = r1;
        r1.d(new h(this));
        this.m.setAdapter(this.l);
        this.m.setCurrentItem(r13);
        this.m.addOnPageChangeListener(new i(this));
        bd(r13);
        Rect r12 = com.yy.hiyo.camera.base.b.a.a();
        if (r12 != null) goto L19;
        this.m.setVisibility(0);
    L20:
        this.h.setText((r13 + 1) + "/" + r9.size());
        YYTextView r15 = this.i;
        if (r9.size() >= 9) goto L23;
        int r16 = R.color.color_ffb802;
    L24:
        r15.setBackgroundResource(r16);
        YYTextView r17 = this.i;
        if (r9.size() >= 9) goto L27;
        boolean r18 = true;
    L28:
        r17.setEnabled(r18);
        if (this.v != 4) goto L32;
        post(new k(this));
    L32:
        if (this.v == 5) goto L34;
    L36:
        YYTextView r19 = this.j;
        if (r19 == null) goto L39;
        r19.setVisibility(8);
    L39:
        UserInfoKS r20 = ((g0) ServiceManagerProxy.c().U(g0.class)).u3(r11);
        if (r11 > 0) goto L42;
        return;
    L42:
        if (r11 != com.yy.appbase.account.b.n()) goto L44;
        return;
    L44:
        if (com.yy.appbase.extensions.f.c(r20) == false) goto L51;
        this.g.setVisibility(8);
        com.yy.hiyo.camera.photo.a r21 = this.b;
        if (r21 == null) goto L52;
        com.yy.appbase.screenshot.d.a.b(r21.getEnv().getActivity().getWindow(), true);
        return;
    L52:
        return;
    L51:
        return;
    L34:
        if (r11 != com.yy.appbase.account.b.n()) goto L36;
        YYTextView r22 = (YYTextView) findViewById(R.id.btn_upload_avatar);
        this.j = r22;
        r22.setVisibility(0);
        this.j.setOnClickListener(new l(this));
        goto L39
    L27:
        r18 = false;
        goto L28
    L23:
        r16 = R.color.color_dedede;
        goto L24
    L19:
        this.m.post(new j(this, r12));
    L12:
        this.f.setVisibility(8);
        this.i.setVisibility(8);
        goto L13
    }

    public int getFromEntrance() {
        return this.v;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.c;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public Animation getPushAnimation() {
        float r3 = getRadio();
        ViewDimension r0 = this.q;
        if (r0 == null) goto L5;
        int[] r1 = r0.location;
        float r2 = r1[1] + (r0.height / 2);
        float r4 = r1[0];
        float r9 = (r2 - SystemUtils.m(getContext())) - (((a1.f().e() - SystemUtils.m(getContext())) / 2) * r3);
        float r10 = r4;
    L6:
        ScaleAnimation r11 = new ScaleAnimation(r3, 1.0f, r3, 1.0f, 0.5f, 0.5f);
        TranslateAnimation r5 = new TranslateAnimation(r10, 0.0f, r9, 0.0f);
        AnimationSet r6 = new AnimationSet(true);
        r6.setDuration(200);
        r6.setInterpolator(new DecelerateInterpolator());
        r6.addAnimation(r11);
        r6.addAnimation(r5);
        return r6;
    L5:
        r9 = 0.0f;
        r10 = 0.0f;
        goto L6
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarBackgroundColor() {
        return StatusBarManager.COLOR_TRANSLUCENT;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarColor() {
        return -16777216;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    public void kd(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L13;
        int r4 = this.o.indexOf(r3);
        if (r4 != this.n) goto L8;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.im_img_has_revoked), 0);
        this.b.t();
        return;
    L8:
        if (r4 == (-1)) goto L15;
        this.l.b(r4);
        int r0 = this.n;
        if (r0 <= r4) goto L16;
        int r1 = r0 - 1;
        this.n = r1;
        this.m.setCurrentItem(r1);
        return;
    L16:
        return;
    L15:
        return;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.framework.core.t
    public void notify(y r3) {
        super.notify(r3);
        if (r3.a != com.yy.framework.core.e.e) goto L15;
        Object r4 = r3.b;
        if ((r4 instanceof Boolean) == true) goto L7;
        return;
    L7:
        if (((Boolean) r4).booleanValue() == false) goto L11;
        com.yy.hiyo.camera.base.photo.a r5 = this.u;
        if (r5 == null) goto L17;
        r5.a();
        return;
    L17:
        return;
    L11:
        com.yy.hiyo.camera.base.photo.a r6 = this.u;
        if (r6 == null) goto L19;
        r6.c();
        return;
    L19:
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        z.i().p(com.yy.framework.core.e.e, this);
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        z.i().t(com.yy.framework.core.e.e, this);
        com.yy.hiyo.camera.base.a r0 = (com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class);
        if (r0 == null) goto L5;
        r0.Zq();
    L5:
        com.yy.hiyo.camera.photo.a r1 = this.b;
        if (r1 == null) goto L9;
        com.yy.appbase.screenshot.d.a.b(r1.getEnv().getActivity().getWindow(), false);
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        com.yy.hiyo.camera.base.photo.a r0 = this.u;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        com.yy.hiyo.camera.base.photo.a r0 = this.u;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public void qd(List<String> r5) {
        if (r5 != null) goto L4;
    L23:
        this.b.t();
        return;
    L4:
        if (r5.isEmpty() == true) goto L23;
        boolean r2 = true;
        if (r5.size() <= this.o.size()) goto L9;
        boolean r0 = true;
    L10:
        this.o.clear();
        this.o.addAll(r5);
        Collections.reverse(this.o);
        this.l.notifyDataSetChanged();
        if (r0 == false) goto L13;
        int r1 = 0;
    L14:
        this.n = r1;
        this.h.setText((this.n + 1) + "/" + this.o.size());
        this.m.setCurrentItem(this.n);
        YYTextView r6 = this.i;
        if (this.o.size() >= 9) goto L17;
        int r3 = R.color.color_ffb802;
    L18:
        r6.setBackgroundResource(r3);
        YYTextView r7 = this.i;
        if (this.o.size() < 9) goto L22;
        r2 = false;
    L22:
        r7.setEnabled(r2);
        return;
    L17:
        r3 = R.color.color_dedede;
        goto L18
    L13:
        r1 = this.n % r5.size();
        goto L14
    L9:
        r0 = false;
        goto L10
    }

    @Override // com.yy.appbase.room.b
    public boolean s7() {
        return this.s;
    }

    public void setDisableChannelMini(boolean r1) {
        this.s = r1;
    }

    public void setFromEntrance(int r1) {
        this.v = r1;
    }

    public void setIPhotoWindowCallback(com.yy.hiyo.camera.base.photo.a r2) {
        this.u = r2;
        this.l.c(r2);
        this.l.notifyDataSetChanged();
    }

    public void setModify3dAvatar(boolean r1) {
        this.y = r1;
    }

    public void setRecovery2dAvatar(boolean r1) {
        this.z = r1;
    }

    public void setUse3dAvatar(boolean r1) {
        this.x = r1;
    }
}
