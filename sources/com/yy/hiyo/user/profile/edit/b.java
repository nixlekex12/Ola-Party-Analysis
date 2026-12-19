package com.yy.hiyo.user.profile.edit;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.bbs.base.bean.o0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.user.profile.k2;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class b extends com.yy.framework.core.k implements com.yy.hiyo.user.profile.edit.j {
    private NewEditProfileInfoWindow a;
    private UserInfoKS b;
    private List<k> c;
    private List<k> d;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private List<String> j;
    private final com.yy.base.event.kvo.helper.a k;
    private com.yy.appbase.service.callback.m l;
    private String m;
    private int n;
    private com.yy.appbase.service.callback.m o;
    private com.yy.appbase.service.callback.y p;

    class a implements com.yy.appbase.service.callback.m {
        final /* synthetic */ b a;

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.edit.b$a$a, reason: collision with other inner class name */
        class C2401a implements com.yy.appbase.service.callback.c0 {
            final /* synthetic */ String a;
            final /* synthetic */ Point b;
            final /* synthetic */ a c;

            C2401a(a r1, String r2, Point r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // com.yy.appbase.service.callback.c0
            public void c(String r5, int r6) {
                com.yy.base.featurelog.c.k("onAddPhotoClick success path = " + this.a + " imageUrl = " + r5);
                com.yy.base.logger.m.l("EditProfileController", "onAddPhotoClick success path=%s，imageUrl=%s", new Object[]{this.a, r5});
                b.OO(this.c.a);
                b r7 = this.c.a;
                Point r2 = this.b;
                b.RO(r7, new k(r7, r5, r2.x, r2.y));
                com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.a0.B, Boolean.TRUE));
                ToastUtils.q(b.SO(this.c.a), x0.k(R.string.upload_success), 0);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "click").p("element_id", "10016"));
                k2.m(b.TO(this.c.a).size());
            }

            @Override // com.yy.appbase.service.callback.b0
            public void k(int r2, String r3, String r4) {
                com.yy.base.featurelog.c.k("onAddPhotoClick onResponseError response = " + r4);
                com.yy.base.featurelog.d.b("FTAddAvatarProfile", "onAddPhotoClick onResponseError response = " + r4, new Object[0]);
                ToastUtils.q(b.VO(this.c.a), x0.k(R.string.upload_failed), 0);
                b.OO(this.c.a);
            }

            @Override // com.yy.appbase.service.callback.b0
            public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
                com.yy.base.featurelog.c.k("onAddPhotoClick onError = " + r3);
                com.yy.base.featurelog.d.b("FTAddAvatarProfile", "onAddPhotoClick onError = " + r3, new Object[0]);
                ToastUtils.q(b.UO(this.c.a), x0.k(R.string.upload_failed), 0);
                b.OO(this.c.a);
            }
        }

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(String r4) {
            if (TextUtils.isEmpty(r4) == false) goto L6;
            com.yy.base.featurelog.c.k("onAddPhotoClick album photo path is null");
            com.yy.base.featurelog.d.b("FTAddAvatarProfile", "onAddPhotoClick album photo path is null", new Object[0]);
            ToastUtils.q(b.uO(this.a), x0.k(R.string.upload_failed), 0);
            return;
        L6:
            com.yy.base.featurelog.d.b("FTAddAvatarProfile", "onAddPhotoClick album photo path: %s", new Object[]{r4});
            b.vO(this.a);
            ((g0) this.a.getServiceManager().U(g0.class)).di(r4, new C2401a(this, r4, x1.h(b.GO(this.a).getContentResolver(), Uri.fromFile(new File(r4)))));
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

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.edit.b$b, reason: collision with other inner class name */
    class C2402b implements com.yy.hiyo.bbs.base.callback.p {
        final /* synthetic */ b a;

        C2402b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.p
        public void a(@Nullable String r2, int r3) {
            ToastUtils.q(b.QO(this.a), x0.k(R.string.short_tips_profile_bbs_upload_fail), 1);
        }

        @Override // com.yy.hiyo.bbs.base.callback.p
        public void b(@Nullable BasePostInfo r4) {
            ToastUtils.q(b.PO(this.a), x0.k(R.string.short_tips_profile_bbs_upload_success), 1);
            this.a.sendMessage(com.yy.hiyo.user.base.e.B);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "photo_album_release_click").p("if_synchronize_to_bbs", "1").p("post_id", r4.getPostId()));
        }
    }

    class c implements com.yy.appbase.service.callback.m {
        final /* synthetic */ b a;

        class a implements com.yy.appbase.service.callback.c0 {
            final /* synthetic */ c a;

            /* JADX INFO: renamed from: com.yy.hiyo.user.profile.edit.b$c$a$a, reason: collision with other inner class name */
            class RunnableC2403a implements Runnable {
                final /* synthetic */ a a;

                RunnableC2403a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ToastUtils.q(b.BO(this.a.a.a), x0.k(R.string.submission_failed), 0);
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.user.profile.edit.b$c$a$b, reason: collision with other inner class name */
            class RunnableC2404b implements Runnable {
                final /* synthetic */ a a;

                RunnableC2404b(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ToastUtils.q(b.CO(this.a.a.a), x0.k(R.string.submission_failed), 0);
                }
            }

            a(c r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.c0
            public void c(String r4, int r5) {
                com.yy.base.featurelog.c.l("onAlbumPhotoClick replaceFromAlbum onUISuccess imageUrl = " + r4);
                com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onAlbumPhotoClick replaceFromAlbum onUISuccess", new Object[0]);
                ArrayList r0 = new ArrayList();
                r0.add(r4);
                b.yO(this.a.a, r0, true);
                com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.a0.B, b.wO(this.a.a)));
                b.zO(this.a.a);
                ToastUtils.q(b.AO(this.a.a), x0.k(R.string.upload_success), 0);
            }

            @Override // com.yy.appbase.service.callback.b0
            public void k(int r1, String r2, String r3) {
                com.yy.base.featurelog.c.l("onAlbumPhotoClick onResponseError response = " + r3);
                com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onAlbumPhotoClick onResponseError response = " + r3, new Object[0]);
                com.yy.base.taskexecutor.u.W(new RunnableC2404b(this));
                b.zO(this.a.a);
            }

            @Override // com.yy.appbase.service.callback.b0
            public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
                com.yy.base.featurelog.c.l("onAlbumPhotoClick onError = " + r2);
                com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onAlbumPhotoClick onError = " + r2, new Object[0]);
                com.yy.base.taskexecutor.u.W(new RunnableC2403a(this));
                b.zO(this.a.a);
            }
        }

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(String r5) {
            com.yy.base.featurelog.c.l("onAlbumPhotoClick path = " + r5);
            com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onAlbumPhotoClick path = " + r5, new Object[0]);
            if (TextUtils.isEmpty(r5) == false) goto L5;
            return;
        L5:
            b.WO(this.a);
            ((g0) this.a.getServiceManager().U(g0.class)).M5(r5, b.wO(this.a), b.xO(this.a), new a(this));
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

    class d implements com.yy.appbase.service.callback.y {
        final /* synthetic */ b a;

        class a implements com.yy.appbase.service.callback.c0 {
            final /* synthetic */ d a;

            /* JADX INFO: renamed from: com.yy.hiyo.user.profile.edit.b$d$a$a, reason: collision with other inner class name */
            class RunnableC2405a implements Runnable {
                final /* synthetic */ a a;

                RunnableC2405a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ToastUtils.q(b.EO(this.a.a.a), x0.k(R.string.check_network_and_retry), 0);
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.user.profile.edit.b$d$a$b, reason: collision with other inner class name */
            class RunnableC2406b implements Runnable {
                final /* synthetic */ a a;

                RunnableC2406b(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ToastUtils.q(b.FO(this.a.a.a), x0.k(R.string.toast_delete_failed), 0);
                }
            }

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.c0
            public void c(String r3, int r4) {
                com.yy.base.featurelog.c.l("onAlbumPhotoClick onDelete onUISuccess imageUrl = " + r3);
                com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onAlbumPhotoClick onDelete onUISuccess", new Object[0]);
                ToastUtils.q(b.DO(this.a.a), x0.k(R.string.toast_delete_success), 0);
                com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.a0.B, b.wO(this.a.a)));
            }

            @Override // com.yy.appbase.service.callback.b0
            public void k(int r1, String r2, String r3) {
                com.yy.base.featurelog.c.l("onAlbumPhotoClick onDelete onResponseError response = " + r3);
                com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onAlbumPhotoClick onDelete onResponseError response = " + r3, new Object[0]);
                com.yy.base.taskexecutor.u.W(new RunnableC2406b(this));
            }

            @Override // com.yy.appbase.service.callback.b0
            public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
                com.yy.base.featurelog.c.l("onAlbumPhotoClick onDelete onError = " + r2);
                com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onAlbumPhotoClick onDelete onError = " + r2, new Object[0]);
                com.yy.base.taskexecutor.u.W(new RunnableC2405a(this));
            }
        }

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.y
        public void a() {
            com.yy.base.featurelog.c.l("onAlbumPhotoClick onDelete");
            com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onAlbumPhotoClick onDelete", new Object[0]);
            ((g0) this.a.getServiceManager().U(g0.class)).Kl(b.wO(this.a), new a(this));
        }
    }

    class e implements com.yy.appbase.service.callback.t {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r3, long r4) {
            com.yy.base.logger.m.d("EditProfileController", "getUserInfo onError code %d, reason %s", new Object[]{Long.valueOf(r4), r3});
            if (b.IO(this.a) != null) goto L5;
        L6:
            ToastUtils.l(b.JO(this.a), R.string.user_info_get_error);
            return;
        L5:
            if (b.IO(this.a).ver <= 0) goto L6;
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.size() <= 0) goto L8;
            b.HO(this.a, r3.get(0));
            return;
        }
    }

    class f implements com.yy.appbase.service.callback.k {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.k
        public void o(List<String> r4, long r5) {
            if (b.IO(this.a) != null) goto L5;
            return;
        L5:
            if (b.IO(this.a).uid != r5) goto L9;
            b.KO(this.a, r4, false);
            b.yO(this.a, r4, false);
            return;
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
        }
    }

    class g implements Runnable {
        final /* synthetic */ b a;

        g(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.LO(this.a).x(new m0("", true, false, null));
        }
    }

    class h implements Runnable {
        final /* synthetic */ b a;

        h(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.MO(this.a).a();
        }
    }

    class i implements Runnable {
        final /* synthetic */ b a;

        i(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.NO(this.a) == null) goto L6;
            b.NO(this.a).showLoading();
            return;
        }
    }

    class j implements Runnable {
        final /* synthetic */ b a;

        j(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.NO(this.a) == null) goto L6;
            b.NO(this.a).hideLoading();
            return;
        }
    }

    class k {
        private int a;
        private int b;
        private String c;
        final /* synthetic */ b d;

        k(b r1, String r2) {
            this.d = r1;
            this.c = r2;
        }

        k(b r1, String r2, int r3, int r4) {
            this.d = r1;
            this.c = r2;
            this.a = r3;
            this.b = r4;
        }

        static /* synthetic */ String a(k r0) {
            return r0.c;
        }

        static /* synthetic */ int b(k r0) {
            return r0.b;
        }

        static /* synthetic */ int c(k r0) {
            return r0.a;
        }

        public boolean equals(@androidx.annotation.Nullable Object r3) {
            if (r3 != null) goto L5;
        L14:
            return false;
        L5:
            if ((r3 instanceof k) == false) goto L14;
            String r1 = this.c;
            String r4 = ((k) r3).c;
            if (r1 != null) goto L13;
            if (r4 != null) goto L15;
            return true;
        L15:
            return false;
        L13:
            return r1.equals(r4);
        }

        public int hashCode() {
            String r0 = this.c;
            if (r0 != null) goto L6;
            r0 = "";
        L6:
            return r0.hashCode();
        }
    }

    public b(com.yy.framework.core.m r2) {
        super(r2);
        this.j = new ArrayList();
        this.k = new com.yy.base.event.kvo.helper.a(this);
        this.l = new a(this);
        this.m = "";
        this.o = new c(this);
        this.p = new d(this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.G, this);
        gP();
    }

    static /* synthetic */ Context AO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context BO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context CO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context DO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context EO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context FO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context GO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ void HO(b r0, UserInfoKS r1) {
        r0.nP(r1);
    }

    static /* synthetic */ UserInfoKS IO(b r0) {
        return r0.b;
    }

    static /* synthetic */ Context JO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ void KO(b r0, List r1, boolean r2) {
        r0.kP(r1, r2);
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h LO(b r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h MO(b r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ NewEditProfileInfoWindow NO(b r0) {
        return r0.a;
    }

    static /* synthetic */ void OO(b r0) {
        r0.fP();
    }

    static /* synthetic */ Context PO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context QO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ void RO(b r0, k r1) {
        r0.XO(r1);
    }

    static /* synthetic */ Context SO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ List TO(b r0) {
        return r0.c;
    }

    static /* synthetic */ Context UO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context VO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ void WO(b r0) {
        r0.mP();
    }

    private void XO(k r3) {
        List<k> r0 = this.c;
        if (r0 == null) goto L5;
        r0.add(1, r3);
    L5:
        NewEditProfileInfoWindow r4 = this.a;
        if (r4 == null) goto L9;
        r4.ze(ZO(this.c));
        return;
    }

    private void YO(UserInfoKS r2) {
        if (r2 == null) goto L5;
        this.k.d(r2);
        return;
    }

    private ArrayList<String> ZO(List<k> r3) {
        ArrayList<String> r0 = new ArrayList();
        Iterator<k> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(k.a(r4.next()));
        goto L4
    L6:
        return r0;
    }

    private void aP() {
        com.yy.base.taskexecutor.u.W(new h(this));
    }

    private void bP() {
        if (this.b != null) goto L5;
        return;
    L5:
        ((g0) getServiceManager().U(g0.class)).requestAlbum(this.b.uid, new f(this));
    }

    private List<k> cP() {
        if (this.d != null) goto L5;
        return null;
    L5:
        if (this.c == null) goto L25;
        ArrayList r0 = new ArrayList();
        Iterator<k> r1 = this.c.iterator();
    L9:
        if (r1.hasNext() == false) goto L15;
        k r2 = r1.next();
        if (com.yy.base.utils.r.e(k.a(r2)) == true) goto L9;
        if (this.d.contains(r2) == true) goto L9;
        r0.add(r2);
        goto L9
    L15:
        return r0;
    L25:
        return null;
    }

    private String dP() {
        int r0 = new Random().nextInt(3);
        if (r0 < this.j.size()) goto L7;
        return "";
    L7:
        return this.j.get(r0);
    }

    private void eP() {
        g0 r0 = (g0) getServiceManager().U(g0.class);
        nP(r0.u3(com.yy.appbase.account.b.n()));
        r0.EB(com.yy.appbase.account.b.n(), new e(this));
    }

    private void fP() {
        com.yy.base.taskexecutor.u.W(new j(this));
    }

    private void gP() {
        this.j.add(x0.k(R.string.short_tips_profile_bbs_tips_first));
        this.j.add(x0.k(R.string.short_tips_profile_bbs_tips_second));
        this.j.add(x0.k(R.string.short_tips_profile_bbs_tips_third));
    }

    private /* synthetic */ void hP(List r4) {
        o0 r5 = o0.r().y(r4).J(dP(), null, 0).c();
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).jO(r5, new C2402b(this));
    }

    private void iP(UserInfoKS r4, int r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025801");
        if (r4.sex != 0) goto L7;
        String r1 = "F";
    L8:
        r0.p("gender", r1);
        r0.p("data_source_id", String.valueOf(r5));
        if (TextUtils.isEmpty(r4.birthday) == true) goto L12;
        r0.p("birthday", r4.birthday);
    L12:
        if (TextUtils.isEmpty(r4.nick) == true) goto L15;
        r0.p("nick_name", r4.nick);
    L15:
        if (TextUtils.isEmpty(r4.job) == true) goto L18;
        r0.p("job", r4.job);
    L18:
        if (TextUtils.isEmpty(r4.hometown) == true) goto L21;
        r0.p("hometown", r4.hometown);
    L21:
        if (TextUtils.isEmpty(r4.sign) == true) goto L23;
        r0.p("signature", r4.sign);
    L23:
        com.yy.yylite.commonbase.hiido.i.O(r0);
        return;
    L7:
        r1 = "M";
        goto L8
    }

    private void jP(List<String> r4, boolean r5) {
        if (this.b != null) goto L5;
        return;
    L5:
        if (r5 == true) goto L7;
        ArrayList r6 = new ArrayList();
        this.c = r6;
        r6.add(new k(this, ""));
    L7:
        if (r4 != null) goto L9;
    L14:
        NewEditProfileInfoWindow r7 = this.a;
        if (r7 == null) goto L19;
        r7.ze(ZO(this.c));
        return;
    L19:
        return;
    L9:
        if (r4.size() <= 0) goto L14;
        Iterator<String> r8 = r4.iterator();
    L12:
        if (r8.hasNext() == false) goto L14;
        String r9 = r8.next();
        this.c.add(1, new k(this, r9));
        goto L12
    }

    private void kP(List<String> r4, boolean r5) {
        if (r5 == true) goto L4;
        ArrayList r6 = new ArrayList();
        this.d = r6;
        r6.add(new k(this, ""));
    L4:
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.size() <= 0) goto L13;
        Iterator<String> r7 = r4.iterator();
    L9:
        if (r7.hasNext() == false) goto L14;
        String r8 = r7.next();
        this.d.add(1, new k(this, r8));
        goto L9
    L14:
        return;
    }

    private void lP() {
        com.yy.base.taskexecutor.u.W(new i(this));
    }

    private void mP() {
        com.yy.base.taskexecutor.u.W(new g(this));
    }

    private void nP(UserInfoKS r6) {
        if (this.a != null) goto L5;
        return;
    L5:
        if (r6.ver <= 0) goto L9;
        this.b = r6;
        YO(r6);
        this.a.Je(this.b);
        return;
    }

    private void oP() {
        NewEditProfileInfoWindow r0 = this.a;
        if (r0 != null) goto L5;
    L8:
        List<k> r1 = cP();
        if (r1 != null) goto L11;
    L22:
        com.yy.base.logger.m.d("EditProfileController", "uploadAvatarToBbs imageList empty", new Object[0]);
        return;
    L11:
        if (r1.isEmpty() == true) goto L22;
        ToastUtils.q(this.mContext, x0.k(R.string.short_tips_profile_bbs_uploading), 1);
        ArrayList r2 = new ArrayList();
        Iterator<k> r3 = r1.iterator();
    L15:
        if (r3.hasNext() == false) goto L20;
        k r4 = r3.next();
        if (com.yy.base.utils.r.e(k.a(r4)) == true) goto L15;
        PostImage r5 = new PostImage();
        r5.setMUrl(k.a(r4));
        r5.setMHeight(Integer.valueOf(k.b(r4)));
        r5.setMWidth(Integer.valueOf(k.c(r4)));
        r2.add(r5);
        goto L15
    L20:
        pP(r2);
        return;
    L5:
        if (r0.Wd() == true) goto L8;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "photo_album_release_click").p("if_synchronize_to_bbs", "2"));
    }

    private void pP(final List<PostImage> r2) {
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.user.profile.edit.a(this, r2));
    }

    public static /* synthetic */ void tO(b r0, List r1) {
        r0.hP(r1);
    }

    static /* synthetic */ Context uO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ void vO(b r0) {
        r0.lP();
    }

    static /* synthetic */ String wO(b r0) {
        return r0.m;
    }

    static /* synthetic */ int xO(b r0) {
        return r0.n;
    }

    static /* synthetic */ void yO(b r0, List r1, boolean r2) {
        r0.jP(r1, r2);
    }

    static /* synthetic */ void zO(b r0) {
        r0.aP();
    }

    @Override // com.yy.hiyo.user.profile.edit.j
    public void Mh(String r4, int r5) {
        com.yy.base.featurelog.d.b("FTEditAvatarProfile", "onAlbumPhotoClick", new Object[0]);
        com.yy.base.featurelog.c.l("onAlbumPhotoClick");
        this.m = r4;
        this.n = r5;
        ((com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class)).Os("FTEditAvatarProfile", this.o, this.p, 1.2857143f);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r9) {
        super.handleMessage(r9);
        int r0 = r9.what;
        if (r0 != com.yy.hiyo.user.base.e.f) goto L24;
        NewEditProfileInfoWindow r1 = this.a;
        if (r1 == null) goto L7;
        this.mWindowMgr.p(false, r1);
    L7:
        Object r10 = r9.obj;
        if ((r10 instanceof Bundle) == false) goto L10;
        Bundle r11 = (Bundle) r10;
        this.f = r11.getBoolean("profile_bio");
        this.i = r11.getBoolean("profile_home_town");
        this.g = r11.getBoolean("showBirthday", false);
        this.h = r11.getBoolean("showGender", false);
    L10:
        NewEditProfileInfoWindow r12 = new NewEditProfileInfoWindow(this.mContext, this);
        this.a = r12;
        if (this.f == false) goto L14;
        r12.Xd();
    L14:
        if (this.i == false) goto L16;
        this.a.he();
    L16:
        eP();
        if (this.g == false) goto L20;
        this.a.Zd();
    L20:
        if (this.h == false) goto L22;
        this.a.fe();
    L22:
        jP(null, false);
        bP();
        this.mWindowMgr.r(this.a, true);
        com.yy.base.logger.m.l("EditProfileController", "show edit profile window", new Object[0]);
        com.yy.base.featurelog.d.b("FTEditAvatarProfile", "open edit profile window", new Object[0]);
        com.yy.base.featurelog.c.l("open edit profile window");
        iP(this.b, 4);
        return;
    L24:
        if (r0 != com.yy.hiyo.user.base.e.g) goto L27;
        this.mWindowMgr.p(false, this.a);
        this.a = null;
        return;
    L27:
        if (r0 != com.yy.framework.core.d.OPEN_WINDOW_EDIT_PROFILE_WHIE_OPEN_DIALOG) goto L33;
        NewEditProfileInfoWindow r13 = this.a;
        if (r13 == null) goto L31;
        this.mWindowMgr.p(false, r13);
    L31:
        this.a = new NewEditProfileInfoWindow(this.mContext, this);
        eP();
        jP(null, false);
        bP();
        this.mWindowMgr.r(this.a, true);
        com.yy.base.logger.m.l("EditProfileController", "show edit profile window", new Object[0]);
        iP(this.b, 4);
        this.a.de();
        return;
    L33:
        if (r0 != com.yy.hiyo.user.base.e.h) goto L41;
        Object r14 = r9.obj;
        if ((r14 instanceof PostImage) == false) goto L42;
        pP(Arrays.asList(new PostImage[]{(PostImage) r14}));
        return;
    L42:
        return;
    }

    @Override // com.yy.hiyo.user.profile.edit.j
    public void k4() {
        com.yy.base.featurelog.d.b("FTAddAvatarProfile", "onAddPhotoClick", new Object[0]);
        com.yy.base.featurelog.c.k("onAddPhotoClick");
        List<k> r1 = this.c;
        if (r1 != null) goto L5;
    L7:
        ((com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class)).HE("FTAddAvatarProfile", this.l, 2, 1.2857143f);
    L8:
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_USER_PHOTO});
        return;
    L5:
        if (r1.size() < 10) goto L7;
        com.yy.base.featurelog.c.k("onAddPhotoClick album limit size = " + this.c.size());
        com.yy.base.featurelog.d.b("FTAddAvatarProfile", "onAddPhotoClick album limit size = " + this.c.size(), new Object[0]);
        ToastUtils.q(this.mContext, x0.k(R.string.toast_photo_up_limit), 0);
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r3) {
        super.notify(r3);
        if (r3.a != com.yy.framework.core.a0.B) goto L12;
        Object r4 = r3.b;
        if (r4 != null) goto L7;
        return;
    L7:
        if ((r4 instanceof String) == true) goto L9;
        return;
    L9:
        if (this.b == null) goto L15;
        jP(((g0) getServiceManager().U(g0.class)).u3(this.b.uid).album, false);
        return;
    L15:
        return;
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public void onAvatarChanged(com.yy.base.event.kvo.b r3) {
        UserInfoKS r4 = (UserInfoKS) r3.t();
        if (this.a != null) goto L5;
        return;
    L5:
        if (p1.G(r4.avatar) == false) goto L9;
        this.a.Be(r4.avatar, r4.sex);
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        NewEditProfileInfoWindow r0 = this.a;
        if (r0 == null) goto L9;
        r0.onBack();
        if (this.a.getMHasChanged() == false) goto L10;
        k2.p(2);
        return true;
    L10:
        return true;
    L9:
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        this.k.a();
        oP();
        if (this.a != r2) goto L5;
        this.a = null;
    L5:
        this.f = false;
        this.i = false;
        this.g = false;
        this.h = false;
    }
}
