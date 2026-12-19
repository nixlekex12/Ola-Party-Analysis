package com.yy.hiyo.camera.camera;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public class i extends com.yy.framework.core.k implements com.yy.hiyo.camera.base.a {
    private com.yy.framework.core.m a;
    private com.yy.appbase.service.callback.m b;
    private com.yy.appbase.service.callback.y c;
    private com.yy.hiyo.camera.base.ablum_select.listener.a d;
    private q f;
    private boolean g;
    private List<String> h;
    private List<String> i;
    private int j;

    class a implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            if (i.BO(this.a) == null) goto L6;
            i.BO(this.a).a();
            i.CO(this.a, null);
            return;
        }
    }

    class b implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ float a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ i d;

        class a extends com.yy.appbase.permission.helper.j {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.permission.helper.a
            public void b(@NonNull String[] r9) {
                q r0 = i.vO(this.a.d);
                b r10 = this.a;
                r0.zO(0, 4, 2, r10.a, r10.b, r10.c, AlbumConfig.getDefault());
            }
        }

        b(i r1, float r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            com.yy.appbase.permission.helper.e.f(this.d.getActivity(), new a(this));
        }
    }

    class c implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ i a;

        c(i r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(c r0) {
            r0.c();
        }

        public static /* synthetic */ void b(Long r0) {
            d(r0);
        }

        private /* synthetic */ void c() {
            this.a.sendMessage(com.yy.framework.core.d.CLOSE_WINDOW_PHOTO);
        }

        private static /* synthetic */ void d(Long r7) {
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_ride_click");
            if (r7.longValue() != 0) goto L5;
            String r1 = "0";
        L6:
            com.yy.yylite.commonbase.hiido.i.O(r0.p("if_soloshow", r1).p("soloshow_page_source", "1").p("other_uid", com.yy.appbase.account.b.n() + "").p("subject_object", "1").p("soloshow_id", r7.toString()));
            return;
        L5:
            r1 = "1";
            goto L6
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            com.duowan.hiyo.soloshow.base.g r1 = new com.duowan.hiyo.soloshow.base.g(SoloShowType.OpenDressUp, com.yy.appbase.account.b.n(), "cameraService");
            HashMap r2 = new HashMap();
            r2.put("source", 2);
            r1.w(r2);
            r1.s(SoloShowEntrance.ProfilePage);
            ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).Rm(r1);
            com.yy.base.taskexecutor.u.X(new com.yy.hiyo.camera.camera.j(this), 2000);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "set_avatar_click"));
            ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).UN(com.yy.appbase.account.b.n(), new com.yy.hiyo.camera.camera.k());
        }
    }

    class d implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ int a;
        final /* synthetic */ float b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ i e;

        d(i r1, int r2, float r3, int r4, String r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public static /* synthetic */ Unit a(d r0, int r1, float r2, int r3, String r4, String[] r5) {
            return r0.b(r1, r2, r3, r4, r5);
        }

        private /* synthetic */ Unit b(int r9, float r10, int r11, String r12, String[] r13) {
            i.vO(this.e).zO(0, 2, r9, r10, r11, r12, AlbumConfig.getDefault());
            return Unit.a;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            com.yy.appbase.permission.helper.i r0 = com.yy.appbase.permission.helper.i.a;
            FragmentActivity r1 = this.e.getActivity();
            String[] r2 = com.yy.appbase.permission.e.a;
            final int r5 = this.a;
            final float r6 = this.b;
            final int r7 = this.c;
            final String r8 = this.d;
            r0.b(r1, r2, null, new com.yy.hiyo.camera.camera.l(this, r5, r6, r7, r8));
        }
    }

    class e implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ float c;
        final /* synthetic */ String d;
        final /* synthetic */ i e;

        e(i r1, int r2, int r3, float r4, String r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public static /* synthetic */ Unit a(e r0, int r1, float r2, int r3, String r4, String[] r5) {
            return r0.b(r1, r2, r3, r4, r5);
        }

        private /* synthetic */ Unit b(int r9, float r10, int r11, String r12, String[] r13) {
            i.vO(this.e).zO(0, 1, r9, r10, r11, r12, AlbumConfig.getDefault());
            return Unit.a;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            if (this.a != 5) goto L5;
            com.yy.appbase.permission.i r0 = new com.yy.appbase.permission.i(10);
        L6:
            com.yy.appbase.permission.helper.i r1 = com.yy.appbase.permission.helper.i.a;
            FragmentActivity r2 = this.e.getActivity();
            String[] r3 = com.yy.appbase.permission.e.g;
            final int r6 = this.b;
            final float r7 = this.c;
            final int r8 = this.a;
            final String r9 = this.d;
            r1.b(r2, r3, r0, new com.yy.hiyo.camera.camera.m(this, r6, r7, r8, r9));
            return;
        L5:
            r0 = null;
            goto L6
        }
    }

    class f implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ i a;

        f(i r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            if (i.wO(this.a) == null) goto L6;
            i.wO(this.a).j8();
            return;
        }
    }

    class g implements View.OnClickListener {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ i c;

        g(i r1, int r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ Unit a(g r0, int r1, String r2, String[] r3) {
            return r0.b(r1, r2, r3);
        }

        private /* synthetic */ Unit b(int r9, String r10, String[] r11) {
            i.vO(this.c).zO(0, 1, 2, 1.0f, r9, r10, AlbumConfig.getDefault());
            return Unit.a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r6) {
            com.yy.appbase.permission.helper.i r7 = com.yy.appbase.permission.helper.i.a;
            FragmentActivity r0 = this.c.getActivity();
            String[] r1 = com.yy.appbase.permission.e.g;
            final int r2 = this.a;
            final String r3 = this.b;
            r7.b(r0, r1, null, new com.yy.hiyo.camera.camera.h(this, r2, r3));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_photo_popup_click").p("click_type", "2"));
        }
    }

    class h implements View.OnClickListener {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ i c;

        h(i r1, int r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ Unit a(h r0, int r1, String r2, String[] r3) {
            return r0.b(r1, r2, r3);
        }

        private /* synthetic */ Unit b(int r9, String r10, String[] r11) {
            i.vO(this.c).zO(0, 2, 2, 1.0f, r9, r10, AlbumConfig.getDefault());
            return Unit.a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r6) {
            com.yy.appbase.permission.helper.i r7 = com.yy.appbase.permission.helper.i.a;
            FragmentActivity r0 = this.c.getActivity();
            String[] r1 = com.yy.appbase.permission.e.a;
            final int r2 = this.a;
            final String r3 = this.b;
            r7.b(r0, r1, null, new com.yy.hiyo.camera.camera.n(this, r2, r3));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_photo_popup_click").p("click_type", "1"));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.camera.camera.i$i, reason: collision with other inner class name */
    class ViewOnClickListenerC1200i implements View.OnClickListener {
        final /* synthetic */ float a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ i d;

        ViewOnClickListenerC1200i(i r1, float r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public static /* synthetic */ Unit a(ViewOnClickListenerC1200i r0, float r1, int r2, String r3, String[] r4) {
            return r0.b(r1, r2, r3, r4);
        }

        private /* synthetic */ Unit b(float r9, int r10, String r11, String[] r12) {
            i.vO(this.d).zO(0, 1, 2, r9, r10, r11, AlbumConfig.getDefault());
            return Unit.a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r7) {
            com.yy.appbase.permission.helper.i r8 = com.yy.appbase.permission.helper.i.a;
            FragmentActivity r0 = this.d.getActivity();
            String[] r1 = com.yy.appbase.permission.e.g;
            final float r2 = this.a;
            final int r3 = this.b;
            final String r4 = this.c;
            r8.b(r0, r1, null, new com.yy.hiyo.camera.camera.o(this, r2, r3, r4));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_photo_popup_click").p("click_type", "2"));
        }
    }

    class j implements View.OnClickListener {
        final /* synthetic */ float a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ i d;

        j(i r1, float r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public static /* synthetic */ Unit a(j r0, float r1, int r2, String r3, String[] r4) {
            return r0.b(r1, r2, r3, r4);
        }

        private /* synthetic */ Unit b(float r9, int r10, String r11, String[] r12) {
            i.vO(this.d).zO(0, 2, 2, r9, r10, r11, AlbumConfig.getDefault());
            return Unit.a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r7) {
            com.yy.appbase.permission.helper.i r8 = com.yy.appbase.permission.helper.i.a;
            FragmentActivity r0 = this.d.getActivity();
            String[] r1 = com.yy.appbase.permission.e.a;
            final float r2 = this.a;
            final int r3 = this.b;
            final String r4 = this.c;
            r8.b(r0, r1, null, new p(this, r2, r3, r4));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_photo_popup_click").p("click_type", "1"));
        }
    }

    class k implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ com.yy.appbase.service.callback.m a;
        final /* synthetic */ String b;
        final /* synthetic */ i c;

        k(i r1, com.yy.appbase.service.callback.m r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r9) {
            i.xO(this.c, this.a);
            i.vO(this.c).zO(0, 1, 1, 1.0f, 3, this.b, AlbumConfig.getDefault());
        }
    }

    class l extends com.yy.appbase.permission.helper.j {
        final /* synthetic */ AlbumConfig a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ i d;

        l(i r1, AlbumConfig r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r9) {
            if (this.a.styleType != 4) goto L5;
            ToastUtils.m(com.yy.base.g.b, R.string.tips_feedback_video_select_too_large, 0);
        L5:
            i.vO(this.d).zO(0, 2, 1, 1.0f, this.b, this.c, this.a);
        }
    }

    class m extends com.yy.appbase.permission.helper.j {
        final /* synthetic */ AlbumConfig a;
        final /* synthetic */ com.yy.hiyo.camera.base.d b;
        final /* synthetic */ String c;
        final /* synthetic */ i d;

        m(i r1, AlbumConfig r2, com.yy.hiyo.camera.base.d r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r9) {
            if (this.a.styleType != 4) goto L5;
            ToastUtils.m(com.yy.base.g.b, R.string.tips_feedback_video_select_too_large, 0);
        L5:
            i.vO(this.d).zO(0, 2, 1, 1.0f, this.b.b(), this.c, this.a);
        }
    }

    class n extends com.yy.appbase.permission.helper.j {
        final /* synthetic */ float a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ AlbumConfig d;
        final /* synthetic */ i e;

        n(i r1, float r2, int r3, String r4, AlbumConfig r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r9) {
            i.vO(this.e).zO(0, 2, 2, this.a, this.b, this.c, this.d);
        }
    }

    class o extends com.yy.appbase.permission.helper.j {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ AlbumConfig c;
        final /* synthetic */ i d;

        class a implements com.yy.appbase.permission.helper.a {
            final /* synthetic */ o a;

            a(o r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.permission.helper.a
            public void a(@NonNull String[] r3) {
                ToastUtils.q(i.yO(this.a.d), x0.k(R.string.permission_record_audio_access_instructions), 0);
                com.yy.base.logger.m.w("CameraService", " audio onPermissionDenied is fail", new Object[0]);
            }

            @Override // com.yy.appbase.permission.helper.a
            public void b(@NonNull String[] r9) {
                q r0 = i.vO(this.a.d);
                o r10 = this.a;
                r0.zO(0, 2, 1, 1.0f, r10.a, r10.b, r10.c);
            }
        }

        o(i r1, int r2, String r3, AlbumConfig r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.permission.helper.j, com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r3) {
            ToastUtils.q(i.zO(this.d), x0.k(R.string.toast_no_camera_permission), 0);
            com.yy.base.logger.m.w("CameraService", " store camera onPermissionDenied is fail", new Object[0]);
            if (i.AO(this.d) == null) goto L6;
            i.AO(this.d).V5();
            return;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r3) {
            com.yy.base.logger.m.l("CameraService", "chooseFromGallery request audiopre", new Object[0]);
            com.yy.appbase.permission.helper.e.J(this.d.getActivity(), new a(this));
        }
    }

    public i(com.yy.framework.core.m r2) {
        super(r2);
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = 1;
        this.a = r2;
        registerMessage(com.yy.framework.core.f.b);
        registerMessage(com.yy.framework.core.d.ALBUM_SELECTED_COUNT);
        registerMessage(com.yy.framework.core.d.ALBUM_SELECTED_VIDEO);
        registerMessage(com.yy.framework.core.f.e);
        registerMessage(com.yy.framework.core.f.f);
        registerMessage(com.yy.framework.core.f.g);
        registerMessage(com.yy.framework.core.f.h);
        init();
    }

    static /* synthetic */ com.yy.hiyo.camera.base.ablum_select.listener.a AO(i r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.appbase.service.callback.y BO(i r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.appbase.service.callback.y CO(i r0, com.yy.appbase.service.callback.y r1) {
        r0.c = r1;
        return r1;
    }

    private /* synthetic */ Unit DO(AlbumConfig r11, com.yy.hiyo.camera.base.d r12, String r13, String[] r14) {
        if (r11.styleType != 4) goto L5;
        ToastUtils.m(com.yy.base.g.b, R.string.tips_feedback_video_select_too_large, 0);
    L5:
        this.f.zO(0, 2, 1, 1.0f, r12.b(), r13, r11);
        return Unit.a;
    }

    private /* synthetic */ void EO(Message r2) {
        this.d.E7((com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a) r2.obj);
    }

    private void FO(int r17, com.yy.hiyo.camera.base.d r18, String r19) {
        ArrayList r7 = new ArrayList();
        int r8 = r18.b();
        float r9 = r18.a();
        if (r8 != 4) goto L6;
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.button_delete), 3, new a(this)));
    L18:
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.choose_photo), 3, new d(this, r17, r9, r8, r19)));
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.take_photo), 3, new e(this, r8, r17, r9, r19)));
        if (r8 == 1) goto L21;
    L23:
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r8 == 1) goto L26;
        com.yy.framework.core.ui.dialog.frame.f r1 = new com.yy.appbase.widget.c(r7);
    L27:
        r0.x(r1);
        return;
    L26:
        r1 = new com.yy.hiyo.camera.camera.a(this.mContext, r7);
        goto L27
    L21:
        if (r18.f() == false) goto L23;
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.btn_restore_original_avatar), new f(this)));
        goto L23
    L6:
        if (r8 != 12) goto L9;
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.choose_video), 3, new b(this, r9, r8, r19)));
        goto L18
    L9:
        if (r8 != 1) goto L18;
        if (r18.e() == false) goto L13;
    L14:
        String r2 = x0.k(R.string.btn_use_3d_avatar);
        if (r18.c() == false) goto L17;
        r2 = x0.k(R.string.btn_modify_3d_avatar);
    L17:
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(r2, 3, new c(this)));
        goto L18
    L13:
        if (r18.c() == false) goto L18;
        goto L14
    }

    private void init() {
        if (this.f == null) goto L5;
        return;
    L5:
        monitor-enter(i.class);
        this.f = new q(this.a);     // Catch: Throwable -> L9
        monitor-exit(i.class);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void tO(i r0, Message r1) {
        r0.EO(r1);
    }

    public static /* synthetic */ Unit uO(i r0, AlbumConfig r1, com.yy.hiyo.camera.base.d r2, String r3, String[] r4) {
        return r0.DO(r1, r2, r3, r4);
    }

    static /* synthetic */ q vO(i r0) {
        return r0.f;
    }

    static /* synthetic */ com.yy.appbase.service.callback.m wO(i r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.appbase.service.callback.m xO(i r0, com.yy.appbase.service.callback.m r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ Context yO(i r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context zO(i r0) {
        return r0.mContext;
    }

    @Override // com.yy.hiyo.camera.base.a
    public void Ep(final String r5, @NonNull final com.yy.hiyo.camera.base.d r6, final AlbumConfig r7, com.yy.appbase.service.callback.m r8) {
        this.b = r8;
        this.g = false;
        this.j = 1;
        com.yy.appbase.permission.i r0 = r6.d();
        if (r0 != null) goto L5;
    L9:
        com.yy.appbase.permission.helper.e.f(getActivity(), new m(this, r7, r6, r5));
        return;
    L5:
        if (r0.a() != 1) goto L7;
    L8:
        com.yy.appbase.permission.helper.i.a.b(getActivity(), com.yy.appbase.permission.e.a, r6.d(), new com.yy.hiyo.camera.camera.g(this, r7, r6, r5));
        return;
    L7:
        if (r0.a() != 2) goto L9;
        goto L8
    }

    @Override // com.yy.hiyo.camera.base.a
    public void HE(String r4, com.yy.appbase.service.callback.m r5, int r6, float r7) {
        this.b = r5;
        this.g = false;
        this.j = 1;
        new y(this.mContext, new ViewOnClickListenerC1200i(this, r7, r6, r4), new j(this, r7, r6, r4)).show();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_photo_popup_show"));
    }

    @Override // com.yy.hiyo.camera.base.a
    public void NI(String r7, int r8, int r9, float r10, com.yy.appbase.service.callback.m r11) {
        this.b = r11;
        this.g = false;
        this.j = 1;
        AlbumConfig r5 = AlbumConfig.getDefault();
        r5.styleType = r9;
        com.yy.appbase.permission.helper.e.e(getActivity(), new n(this, r10, r8, r7, r5));
    }

    @Override // com.yy.hiyo.camera.base.a
    public void OI(String r1, com.yy.appbase.service.callback.m r2, int r3, float r4) {
        this.b = r2;
        this.g = false;
        this.j = 1;
        FO(2, new com.yy.hiyo.camera.base.d(r3, r4), r1);
    }

    @Override // com.yy.hiyo.camera.base.a
    public void Os(String r1, com.yy.appbase.service.callback.m r2, com.yy.appbase.service.callback.y r3, float r4) {
        this.b = r2;
        this.c = r3;
        this.g = false;
        this.j = 1;
        FO(2, new com.yy.hiyo.camera.base.d(4, r4), r1);
    }

    @Override // com.yy.hiyo.camera.base.a
    public void YK(String r3, com.yy.appbase.service.callback.m r4) {
        this.g = false;
        this.j = 1;
        com.yy.appbase.permission.helper.e.D(getActivity(), new k(this, r4, r3));
    }

    @Override // com.yy.hiyo.camera.base.a
    public void Zq() {
        com.yy.base.logger.m.l("CameraService", "Clean callback %s,%s,%s", new Object[]{this.b, this.c, this.d});
        this.b = null;
        this.c = null;
        this.d = null;
    }

    @Override // com.yy.hiyo.camera.base.a
    public void a7(String r6, com.yy.hiyo.camera.base.d r7, AlbumConfig r8, com.yy.hiyo.camera.base.ablum_select.listener.a r9) {
        int r0 = r7.b();
        com.yy.base.logger.m.l("CameraService", "chooseFromGallery from:%s", new Object[]{Integer.valueOf(r0)});
        this.g = true;
        this.j = 1;
        this.h.clear();
        this.i.clear();
        this.d = r9;
        com.yy.appbase.permission.helper.e.L(getActivity(), r7.d(), new o(this, r0, r6, r8));
    }

    @Override // com.yy.hiyo.camera.base.a
    public void ga(@Nullable com.yy.hiyo.camera.base.d r4, AlbumConfig r5, com.yy.hiyo.camera.base.ablum_select.listener.a r6) {
        com.yy.base.logger.m.l("CameraService", "chooseFromGallery for bbs", new Object[0]);
        if (r4 != null) goto L5;
        r4 = new com.yy.hiyo.camera.base.d(7, 1.0f);
    L5:
        a7("FTBBSAlbum", r4, r5, r6);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        int r0 = r4.what;
        if (r0 != com.yy.framework.core.d.ALBUM_SELECTED_COUNT) goto L13;
        this.i.clear();
        Object r1 = r4.obj;
        if ((r1 instanceof List) == false) goto L7;
        this.i.addAll((Collection) r1);
    L7:
        int r2 = r4.arg1;
        if (r2 <= 0) goto L32;
        this.j = r2;
        com.yy.hiyo.camera.base.ablum_select.listener.a r3 = this.d;
        if (r3 == null) goto L32;
        r3.d8(r2);
    L32:
        super.handleMessage(r4);
        return;
    L13:
        if (r0 != com.yy.framework.core.f.g) goto L21;
        com.yy.appbase.service.callback.m r5 = this.d;
        if (r5 == null) goto L17;
    L16:
        r5.onBackPress();
        goto L32
    L17:
        r5 = this.b;
        if (r5 == null) goto L32;
    L21:
        if (r0 != com.yy.framework.core.f.h) goto L26;
        r5 = this.b;
        if (r5 == null) goto L32;
    L26:
        if (r0 != com.yy.framework.core.d.ALBUM_SELECTED_VIDEO) goto L32;
        com.yy.base.logger.m.l("CameraService", "ALBUM_SELECTED_VIDEO", new Object[0]);
        Object r6 = r4.obj;
        if ((r6 instanceof com.yy.base.image.compress.a) == false) goto L32;
        com.yy.base.image.compress.a r7 = (com.yy.base.image.compress.a) r6;
        com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r8 = new com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a();
        r8.e = r7.e;
        r8.b = r7.b;
        r8.c = r7.c;
        r8.d = r7.d;
        r8.a = r7.a;
        r8.f = r7.f;
        r8.g = r7.g;
        r8.h = r7.h;
        com.yy.appbase.service.callback.m r9 = this.b;
        if ((r9 instanceof com.yy.hiyo.camera.base.ablum_select.listener.a) == false) goto L32;
        ((com.yy.hiyo.camera.base.ablum_select.listener.a) r9).W9(r8);
        goto L32
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(final Message r7) {
        int r0 = r7.what;
        if (r0 != com.yy.framework.core.f.b) goto L22;
        Bundle r1 = r7.getData();
        if (r1 == null) goto L43;
        if (r1.getInt("key_result") == 3) goto L43;
        String r2 = r1.getString("key_image_path");
        if (this.g == false) goto L18;
        this.h.add(r2);
        com.yy.hiyo.camera.base.ablum_select.listener.a r3 = this.d;
        if (r3 == null) goto L14;
        r3.L5(r2);
    L14:
        if (this.d == null) goto L43;
        if (this.h.size() < this.j) goto L43;
        this.d.p4(this.h);
        goto L43
    L18:
        com.yy.appbase.service.callback.m r4 = this.b;
        if (r4 == null) goto L43;
        r4.L5(r2);
    L43:
        return super.handleMessageSync(r7);
    L22:
        if (r0 != com.yy.framework.core.f.e) goto L35;
        Object r5 = r7.obj;
        if ((r5 instanceof CopyOnWriteArrayList) == false) goto L43;
        ArrayList r6 = new ArrayList();
        Iterator r8 = ((CopyOnWriteArrayList) r5).iterator();
    L27:
        if (r8.hasNext() == false) goto L31;
        Object r9 = r8.next();
        if ((r9 instanceof com.yy.base.image.compress.a) == false) goto L27;
        r6.add((com.yy.base.image.compress.a) r9);
        goto L27
    L31:
        com.yy.base.logger.m.l("CameraService", "MSG_PATCH_HANDLE_BACK", new Object[0]);
        com.yy.hiyo.camera.base.ablum_select.listener.a r10 = this.d;
        if (r10 == null) goto L43;
        r10.i9(r6);
        goto L43
    L35:
        if (r0 != com.yy.framework.core.f.f) goto L43;
        com.yy.base.logger.m.l("CameraService", "MSG_RECORD_VIDEO_RESULT", new Object[0]);
        if ((r7.obj instanceof com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a) == true) goto L39;
        com.yy.base.logger.m.d("CameraService", "msg param is error", new Object[0]);
        goto L43
    L39:
        if (this.d == null) goto L43;
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.camera.camera.f(this, r7));
        goto L43
    }

    @Override // com.yy.hiyo.camera.base.a
    public void iJ(String r2, int r3, AlbumConfig r4, com.yy.appbase.service.callback.m r5) {
        this.b = r5;
        this.g = false;
        this.j = 1;
        com.yy.appbase.permission.helper.e.e(getActivity(), new l(this, r4, r3, r2));
    }

    @Override // com.yy.hiyo.camera.base.a
    public void kw(com.yy.hiyo.camera.base.ablum_select.listener.a r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.camera.base.a
    public void nj(String r2, int r3, int r4, com.yy.appbase.service.callback.m r5) {
        AlbumConfig r0 = AlbumConfig.getDefault();
        r0.styleType = r4;
        iJ(r2, r3, r0, r5);
    }

    @Override // com.yy.hiyo.camera.base.a
    public void ok(String r4, com.yy.appbase.service.callback.m r5, int r6) {
        this.b = r5;
        this.g = false;
        this.j = 1;
        new y(this.mContext, new g(this, r6, r4), new h(this, r6, r4)).show();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_photo_popup_show"));
    }

    @Override // com.yy.hiyo.camera.base.a
    public void tp(String r4, String r5, String r6, String r7, com.yy.hiyo.camera.base.ablum_select.listener.a r8) {
        com.yy.base.logger.m.l("CameraService", "takeMtvVideoForChannel for bbs", new Object[0]);
        AlbumConfig r0 = AlbumConfig.getDefault();
        r0.mFocusMediaTab = 8;
        r0.mMediaMode = 10;
        r0.toolMap.put("songId", r4);
        r0.toolMap.put("MTV_SONG_NAME", r5);
        r0.toolMap.put("MTV_LOCALMUSIC", r6);
        r0.toolMap.put("MTV_LOCALLYRIC", r7);
        r0.toolMap.put("TOOL_ONE_TAB", "true");
        r0.toolMap.put("TOOL_RECORD_AUDIO_ENABLE", "false");
        r0.toolMap.put("TOOL_RECORD_EXIT_CHANNEL", "false");
        r0.toolMap.put("PAGESOURCE", String.valueOf(11));
        ga(null, r0, r8);
    }

    @Override // com.yy.hiyo.camera.base.a
    public void vu(String r2, com.yy.appbase.service.callback.m r3, int r4) {
        OI(r2, r3, r4, 1.0f);
    }

    @Override // com.yy.hiyo.camera.base.a
    public void xx(String r3, com.yy.appbase.service.callback.m r4, int r5) {
        this.b = r4;
        this.g = false;
        this.j = 1;
        FO(1, new com.yy.hiyo.camera.base.d(r5, 1.0f), r3);
    }

    @Override // com.yy.hiyo.camera.base.a
    public void zt(String r1, com.yy.appbase.service.callback.m r2, com.yy.hiyo.camera.base.d r3) {
        this.b = r2;
        this.g = false;
        this.j = 1;
        FO(2, r3, r1);
    }
}
