package com.duowan.hiyo.virtualscene.module.dressup;

import android.text.TextUtils;
import android.util.Log;
import com.duowan.hiyo.dress.base.bean.DressCustomizationOperationInfo;
import com.duowan.hiyo.dress.base.bean.DressUpInfo;
import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.duowan.hiyo.virtualscene.core.BaseVirtualScenePresent;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.duowan.hiyo.virtualscene.module.GameMessagePresent;
import com.duowan.hiyo.virtualscene.module.SceneContainerPresent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import java.io.File;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressPresent extends BaseVirtualScenePresent {

    @Nullable
    private com.duowan.hiyo.dress.base.dresspage.c c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final Function1<DressUpListInfo, Unit> g;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h h;
    private boolean i;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ DressPresent b;

        public a(com.yy.appbase.callback.b r1, DressPresent r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r1 = "";
            File r4 = com.yy.base.utils.filestorage.b.l().u();     // Catch: Exception -> L15
            if (r4.exists() == true) goto L6;
            r4.mkdirs();     // Catch: Exception -> L15
        L6:
            String r5 = new File(r4.getAbsolutePath(), "avatar3d_base64_image_" + System.currentTimeMillis()).getAbsolutePath();     // Catch: Exception -> L15
            Intrinsics.checkNotNullExpressionValue(r5, "File(\n                di…           ).absolutePath");     // Catch: Exception -> L15
            String r6 = new File(r4.getAbsolutePath(), "body_shot_image_" + System.currentTimeMillis()).getAbsolutePath();     // Catch: Exception -> L12
            Intrinsics.checkNotNullExpressionValue(r6, "File(\n                di…           ).absolutePath");     // Catch: Exception -> L12
            com.yy.base.logger.m.l("DressPresent", "callGameGen3dAvatar avatarBase64ImagePath: " + r5 + ", fullBodyImagePath: " + r6, new Object[0]);     // Catch: Exception -> L10
        L19:
            if (kotlin.text.h.C(r5) == false) goto L23;
            com.yy.base.logger.m.d("DressPresent", "callGameGen3dAvatar error avatarBase64ImagePath is null", new Object[0]);
            com.yy.appbase.callback.b r0 = this.a;
            if (r0 == null) goto L31;
            r0.W8(-1, "avatarBase64ImagePath is illegal.", new Object[0]);
            return;
        L31:
            return;
        L23:
            JSONObject r2 = new JSONObject();
            r2.put("format", "image/png");
            r2.put("reqSceneImage", true);
            r2.put("reqBodyWithoutBg", true);
            r2.put("avatarImagePath", r5);
            r2.put("bodyWithoutBgImagePath", r6);
            GameMessagePresent r3 = (GameMessagePresent) this.b.getMvpContext().getPresenter(GameMessagePresent.class);
            String r7 = r2.toString();
            Intrinsics.checkNotNullExpressionValue(r7, "requestParams.toString()");
            r3.af(r7, AppNotifyGameDefine.DRESS_GET_SPACE_AVATAR, new b("image/png", this.a));
            return;
        L10:
            e = e;
        L14:
            r1 = r5;
        L17:
            com.yy.base.logger.m.d("DressPresent", "callGameGen3dAvatar file error: " + Log.getStackTraceString(e), new Object[0]);
            r5 = r1;
        L12:
            e = e;
            r6 = "";
        L15:
            e = e;
            r6 = "";
            goto L17
        }
    }

    @SourceDebugExtension
    public static final class b implements IAppCallGameCallback {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.appbase.callback.b<UserInfoKS> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ com.yy.appbase.callback.b c;

            public a(String r1, String r2, com.yy.appbase.callback.b r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.duowan.hiyo.virtualscene.module.dressup.c r2 = (com.duowan.hiyo.virtualscene.module.dressup.c) com.yy.base.utils.json.a.j(this.a, com.duowan.hiyo.virtualscene.module.dressup.c.class);     // Catch: Exception -> L23
                if (r2.a() == 0) goto L6;
            L21:
                com.yy.base.logger.m.d("DressPresent", "callGameGen3dAvatar res: " + r2, new Object[0]);     // Catch: Exception -> L23
            L26:
                return;
            L6:
                if (Intrinsics.c(r2.b().c(), this.b) == false) goto L21;
                if (kotlin.text.h.C(r2.b().a().b()) == true) goto L21;
                if (r2.b().a().c() <= 0) goto L21;
                if (r2.b().a().a() <= 0) goto L21;
                if (kotlin.text.h.C(r2.b().b().b()) == true) goto L21;
                if (r2.b().b().c() <= 0) goto L21;
                if (r2.b().b().a() <= 0) goto L21;
                com.duowan.hiyo.virtualscene.module.dressup.a r3 = r2.b();     // Catch: Exception -> L23
                ((g0) ServiceManagerProxy.getService(g0.class)).BD(r2.b().c(), r3.a().b(), r3.a().c(), r3.a().a(), r3.b().b(), r3.b().c(), r3.b().a(), this.c);     // Catch: Exception -> L23
            L23:
                e = move-exception;
                com.yy.base.logger.m.d("DressPresent", "callGameGen3dAvatar error: " + Log.getStackTraceString(e), new Object[0]);
            }
        }

        b(String r1, com.yy.appbase.callback.b<UserInfoKS> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r14) {
            Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l("DressPresent", "callGameGen3dAvatar callback data: " + r14, new Object[0]);
            String r0 = this.a;
            com.yy.appbase.callback.b<UserInfoKS> r12 = this.b;
            if (u.O() == false) goto L29;
            u.S(new a(r14, r0, r12));
            return;
        L29:
            com.duowan.hiyo.virtualscene.module.dressup.c r15 = (com.duowan.hiyo.virtualscene.module.dressup.c) com.yy.base.utils.json.a.j(r14, com.duowan.hiyo.virtualscene.module.dressup.c.class);     // Catch: Exception -> L25
            if (r15.a() == 0) goto L8;
        L23:
            com.yy.base.logger.m.d("DressPresent", "callGameGen3dAvatar res: " + r15, new Object[0]);     // Catch: Exception -> L25
        L28:
            return;
        L8:
            if (Intrinsics.c(r15.b().c(), r0) == false) goto L23;
            if (kotlin.text.h.C(r15.b().a().b()) == true) goto L23;
            if (r15.b().a().c() <= 0) goto L23;
            if (r15.b().a().a() <= 0) goto L23;
            if (kotlin.text.h.C(r15.b().b().b()) == true) goto L23;
            if (r15.b().b().c() <= 0) goto L23;
            if (r15.b().b().a() <= 0) goto L23;
            com.duowan.hiyo.virtualscene.module.dressup.a r1 = r15.b();     // Catch: Exception -> L25
            ((g0) ServiceManagerProxy.getService(g0.class)).BD(r15.b().c(), r1.a().b(), r1.a().c(), r1.a().a(), r1.b().b(), r1.b().c(), r1.b().a(), r12);     // Catch: Exception -> L25
        L25:
            e = move-exception;
            com.yy.base.logger.m.d("DressPresent", "callGameGen3dAvatar error: " + Log.getStackTraceString(e), new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class c implements IAppCallGameCallback {
        final /* synthetic */ DressPresent a;
        final /* synthetic */ n<Integer, String, DressUpListInfo, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DressPresent r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.cf(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(DressPresent r1, n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l("DressPresent", "changedGenderAsync callback=" + r4, new Object[0]);
            DressPresent r0 = this.a;
            n<Integer, String, DressUpListInfo, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DressPresent.cf(r0, r4, r1);
        }
    }

    @SourceDebugExtension
    public static final class d implements IAppCallGameCallback {
        final /* synthetic */ DressPresent a;
        final /* synthetic */ n<Integer, String, DressCustomizationOperationInfo, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DressPresent r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.bf(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d(DressPresent r1, n<? super Integer, ? super String, ? super DressCustomizationOperationInfo, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l("DressPresent", "rollbackFaceAsync callback=" + r4, new Object[0]);
            DressPresent r0 = this.a;
            n<Integer, String, DressCustomizationOperationInfo, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DressPresent.bf(r0, r4, r1);
        }
    }

    @SourceDebugExtension
    public static final class e implements IAppCallGameCallback {
        final /* synthetic */ n<Integer, String, DressUpItem, Unit> a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ n a;
            final /* synthetic */ JsonParam b;

            public a(n r1, JsonParam r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n r0 = this.a;
                if (r0 == null) goto L20;
                JsonParam r1 = this.b;
                if (r1 == null) goto L7;
                int r2 = r1.getCode();
            L8:
                Integer r3 = Integer.valueOf(r2);
                JsonParam r4 = this.b;
                if (r4 == null) goto L13;
                String r5 = r4.getMsg();
                if (r5 == null) goto L13;
            L14:
                JsonParam r6 = this.b;
                if (r6 == null) goto L17;
                DressUpItem r7 = (DressUpItem) r6.getData();
            L18:
                r0.invoke(r3, r5, r7);
                return;
            L17:
                r7 = null;
            L13:
                r5 = "";
                goto L14
            L7:
                r2 = -1;
                goto L8
            }
        }

        public static final class b extends com.google.gson.reflect.a<JsonParam<DressUpItem>> {
            b() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        e(n<? super Integer, ? super String, ? super DressUpItem, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l("DressPresent", "wearAsync callback=" + r5, new Object[0]);
            Object r6 = com.yy.base.utils.json.a.k(r5, new b().getType());
            DressUpItem r1 = null;
            if ((r6 instanceof JsonParam) == false) goto L5;
            JsonParam r7 = (JsonParam) r6;
        L6:
            n<Integer, String, DressUpItem, Unit> r0 = this.a;
            if (u.O() == false) goto L9;
            u.S(new a(r0, r7));
            return;
        L9:
            if (r0 == null) goto L23;
            if (r7 == null) goto L12;
            int r2 = r7.getCode();
        L13:
            Integer r3 = Integer.valueOf(r2);
            if (r7 == null) goto L17;
            String r4 = r7.getMsg();
            if (r4 == null) goto L17;
        L18:
            if (r7 == null) goto L20;
            r1 = (DressUpItem) r7.getData();
        L20:
            r0.invoke(r3, r4, r1);
            return;
        L17:
            r4 = "";
            goto L18
        L12:
            r2 = -1;
            goto L13
        L23:
            return;
        L5:
            r7 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class f implements com.duowan.hiyo.dress.base.dresspage.b {
        final /* synthetic */ IComGameCallAppCallBack a;
        final /* synthetic */ DressPresent b;
        final /* synthetic */ com.duowan.hiyo.dress.base.dresspage.a c;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ int b;
            final /* synthetic */ n c;

            public a(DressPresent r1, int r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.af(this.a, this.b, this.c);
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ n b;

            public b(DressPresent r1, n r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.df(this.a, this.b);
            }
        }

        @SourceDebugExtension
        public static final class c implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ DressUpItem b;
            final /* synthetic */ n c;

            public c(DressPresent r1, DressUpItem r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.ef(this.a, this.b, this.c);
            }
        }

        @SourceDebugExtension
        public static final class d implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ DressPresent b;

            public d(int r1, DressPresent r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Map r0 = j0.e(o.a("category", Integer.valueOf(this.a)));
                GameMessagePresent r1 = (GameMessagePresent) this.b.getMvpContext().getPresenter(GameMessagePresent.class);
                String r2 = com.yy.base.utils.json.a.o(r0);
                Intrinsics.checkNotNullExpressionValue(r2, "toJson(map)");
                r1.bf(r2, AppNotifyGameDefine.OnDressCategoryChangedNotify);
            }
        }

        @SourceDebugExtension
        public static final class e implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ DressPresent b;

            public e(boolean r1, DressPresent r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Map r0 = j0.e(o.a("angle", Integer.valueOf(!this.a ? 1 : 0)));
                GameMessagePresent r1 = (GameMessagePresent) this.b.getMvpContext().getPresenter(GameMessagePresent.class);
                String r2 = com.yy.base.utils.json.a.o(r0);
                Intrinsics.checkNotNullExpressionValue(r2, "toJson(map)");
                r1.bf(r2, AppNotifyGameDefine.OnDressFaceAngleChangedNotify);
            }
        }

        /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.module.dressup.DressPresent$f$f, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC0296f implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ DressPresent b;

            public RunnableC0296f(int r1, DressPresent r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Map r0 = j0.e(o.a("id", Integer.valueOf(this.a)));
                GameMessagePresent r1 = (GameMessagePresent) this.b.getMvpContext().getPresenter(GameMessagePresent.class);
                String r2 = com.yy.base.utils.json.a.o(r0);
                Intrinsics.checkNotNullExpressionValue(r2, "toJson(map)");
                r1.bf(r2, AppNotifyGameDefine.OnDressFaceApparatusChangedNotify);
            }
        }

        @SourceDebugExtension
        public static final class g implements Runnable {
            final /* synthetic */ DressPresent a;

            public g(DressPresent r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ((GameMessagePresent) this.a.getMvpContext().getPresenter(GameMessagePresent.class)).bf("", AppNotifyGameDefine.OpenPvpNotify);
            }
        }

        @SourceDebugExtension
        public static final class h implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ DressUpListInfo b;
            final /* synthetic */ n c;

            public h(DressPresent r1, DressUpListInfo r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.gf(this.a, this.b, this.c);
            }
        }

        @SourceDebugExtension
        public static final class i implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ DressCustomizationOperationInfo b;
            final /* synthetic */ n c;

            public i(DressPresent r1, DressCustomizationOperationInfo r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.hf(this.a, this.b, this.c);
            }
        }

        @SourceDebugExtension
        public static final class j implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ DressUpInfo b;
            final /* synthetic */ n c;

            public j(DressPresent r1, DressUpInfo r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.kf(this.a, this.b, this.c);
            }
        }

        @SourceDebugExtension
        public static final class k implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ DressUpItem b;
            final /* synthetic */ n c;

            public k(DressPresent r1, DressUpItem r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.lf(this.a, this.b, this.c);
            }
        }

        @SourceDebugExtension
        public static final class l implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ DressUpInfo b;
            final /* synthetic */ n c;

            public l(DressPresent r1, DressUpInfo r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.mf(this.a, this.b, this.c);
            }
        }

        @SourceDebugExtension
        public static final class m implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ DressUpListInfo b;
            final /* synthetic */ n c;

            public m(DressPresent r1, DressUpListInfo r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.nf(this.a, this.b, this.c);
            }
        }

        f(IComGameCallAppCallBack r1, DressPresent r2, com.duowan.hiyo.dress.base.dresspage.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void b() {
            DressPresent r0 = this.b;
            if (u.O() == false) goto L5;
            u.S(new g(r0));
            return;
        L5:
            ((GameMessagePresent) r0.getMvpContext().getPresenter(GameMessagePresent.class)).bf("", AppNotifyGameDefine.OpenPvpNotify);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void c(int r3) {
            DressPresent r0 = this.b;
            if (u.O() == false) goto L5;
            u.S(new RunnableC0296f(r3, r0));
            return;
        L5:
            Map r4 = j0.e(o.a("id", Integer.valueOf(r3)));
            GameMessagePresent r1 = (GameMessagePresent) r0.getMvpContext().getPresenter(GameMessagePresent.class);
            String r5 = com.yy.base.utils.json.a.o(r4);
            Intrinsics.checkNotNullExpressionValue(r5, "toJson(map)");
            r1.bf(r5, AppNotifyGameDefine.OnDressFaceApparatusChangedNotify);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void e(boolean r3) {
            DressPresent r0 = this.b;
            if (u.O() == false) goto L5;
            u.S(new e(r3, r0));
            return;
        L5:
            Map r4 = j0.e(o.a("angle", Integer.valueOf(!r3 ? 1 : 0)));
            GameMessagePresent r1 = (GameMessagePresent) r0.getMvpContext().getPresenter(GameMessagePresent.class);
            String r5 = com.yy.base.utils.json.a.o(r4);
            Intrinsics.checkNotNullExpressionValue(r5, "toJson(map)");
            r1.bf(r5, AppNotifyGameDefine.OnDressFaceAngleChangedNotify);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void f(int r2, int r3) {
            DressPresent r4 = this.b;
            if (u.O() == false) goto L5;
            u.S(new d(r3, r4));
            return;
        L5:
            Map r5 = j0.e(o.a("category", Integer.valueOf(r3)));
            GameMessagePresent r6 = (GameMessagePresent) r4.getMvpContext().getPresenter(GameMessagePresent.class);
            String r7 = com.yy.base.utils.json.a.o(r5);
            Intrinsics.checkNotNullExpressionValue(r7, "toJson(map)");
            r6.bf(r7, AppNotifyGameDefine.OnDressCategoryChangedNotify);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void g(@NotNull DressUpInfo r3, @Nullable n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r4) {
            Intrinsics.checkNotNullParameter(r3, "info");
            DressPresent r0 = this.b;
            if (u.O() == false) goto L5;
            u.S(new l(r0, r3, r4));
            return;
        L5:
            DressPresent.mf(r0, r3, r4);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void h(@NotNull DressUpListInfo r3, @Nullable n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r4) {
            Intrinsics.checkNotNullParameter(r3, "curList");
            DressPresent r0 = this.b;
            if (u.O() == false) goto L5;
            u.S(new h(r0, r3, r4));
            return;
        L5:
            DressPresent.gf(r0, r3, r4);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void i(@NotNull DressUpItem r3, @Nullable n<? super Integer, ? super String, ? super DressUpItem, Unit> r4) {
            Intrinsics.checkNotNullParameter(r3, "item");
            DressPresent r0 = this.b;
            if (u.O() == false) goto L5;
            u.S(new k(r0, r3, r4));
            return;
        L5:
            DressPresent.lf(r0, r3, r4);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void j(@NotNull DressUpListInfo r3, @Nullable n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r4) {
            Intrinsics.checkNotNullParameter(r3, "curList");
            DressPresent r0 = this.b;
            if (u.O() == false) goto L5;
            u.S(new m(r0, r3, r4));
            return;
        L5:
            DressPresent.nf(r0, r3, r4);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void k(@NotNull DressCustomizationOperationInfo r3, @Nullable n<? super Integer, ? super String, ? super DressCustomizationOperationInfo, Unit> r4) {
            Intrinsics.checkNotNullParameter(r3, "faceData");
            DressPresent r0 = this.b;
            if (u.O() == false) goto L5;
            u.S(new i(r0, r3, r4));
            return;
        L5:
            DressPresent.hf(r0, r3, r4);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void l(@Nullable com.yy.appbase.callback.b<UserInfoKS> r2) {
            this.b.pf(r2);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void m() {
            this.a.callGame("{}");
            DressPresent.jf(this.b, null);
            DressPresent.m2if(this.b, null);
            ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).ZH(this.c);
            z.i().l(y.a(a0.y0));
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void n(int r3, @Nullable n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r4) {
            DressPresent r0 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r3, r4));
            return;
        L5:
            DressPresent.af(r0, r3, r4);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void o(@NotNull DressUpInfo r3, @Nullable n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r4) {
            Intrinsics.checkNotNullParameter(r3, "info");
            DressPresent r0 = this.b;
            if (u.O() == false) goto L5;
            u.S(new j(r0, r3, r4));
            return;
        L5:
            DressPresent.kf(r0, r3, r4);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void p(@NotNull DressUpItem r3, @Nullable n<? super Integer, ? super String, ? super DressUpItem, Unit> r4) {
            Intrinsics.checkNotNullParameter(r3, "item");
            DressPresent r0 = this.b;
            if (u.O() == false) goto L5;
            u.S(new c(r0, r3, r4));
            return;
        L5:
            DressPresent.ef(r0, r3, r4);
        }

        @Override // com.duowan.hiyo.dress.base.dresspage.b
        public void q(@Nullable n<? super Integer, ? super String, ? super DressCustomizationOperationInfo, Unit> r3) {
            DressPresent r0 = this.b;
            if (u.O() == false) goto L5;
            u.S(new b(r0, r3));
            return;
        L5:
            DressPresent.df(r0, r3);
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ DressUpListInfo a;
        final /* synthetic */ DressPresent b;

        public g(DressUpListInfo r1, DressPresent r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = com.yy.base.utils.json.a.o(this.a);
            com.yy.base.logger.m.l("DressPresent", "onUserDressChanged " + r0, new Object[0]);
            GameMessagePresent r1 = (GameMessagePresent) this.b.getMvpContext().getPresenter(GameMessagePresent.class);
            Intrinsics.checkNotNullExpressionValue(r0, "json");
            r1.bf(r0, AppNotifyGameDefine.DressChangedNotify);
        }
    }

    @SourceDebugExtension
    public static final class h implements IAppCallGameCallback {
        final /* synthetic */ DressPresent a;
        final /* synthetic */ n<Integer, String, DressUpListInfo, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DressPresent r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.cf(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        h(DressPresent r1, n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l("DressPresent", "rollbackAsync callback=" + r4, new Object[0]);
            DressPresent r0 = this.a;
            n<Integer, String, DressUpListInfo, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DressPresent.cf(r0, r4, r1);
        }
    }

    @SourceDebugExtension
    public static final class i implements IAppCallGameCallback {
        final /* synthetic */ DressPresent a;
        final /* synthetic */ n<Integer, String, DressCustomizationOperationInfo, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DressPresent r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.bf(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        i(DressPresent r1, n<? super Integer, ? super String, ? super DressCustomizationOperationInfo, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l("DressPresent", "rollbackFaceAsync callback=" + r4, new Object[0]);
            DressPresent r0 = this.a;
            n<Integer, String, DressCustomizationOperationInfo, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DressPresent.bf(r0, r4, r1);
        }
    }

    @SourceDebugExtension
    public static final class j implements IAppCallGameCallback {
        final /* synthetic */ DressPresent a;
        final /* synthetic */ n<Integer, String, DressUpListInfo, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DressPresent r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.cf(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        j(DressPresent r1, n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l("DressPresent", "takeoffAsync callback=" + r4, new Object[0]);
            DressPresent r0 = this.a;
            n<Integer, String, DressUpListInfo, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DressPresent.cf(r0, r4, r1);
        }
    }

    @SourceDebugExtension
    public static final class k implements IAppCallGameCallback {
        final /* synthetic */ n<Integer, String, DressUpItem, Unit> a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ n a;
            final /* synthetic */ JsonParam b;

            public a(n r1, JsonParam r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n r0 = this.a;
                if (r0 == null) goto L20;
                JsonParam r1 = this.b;
                if (r1 == null) goto L7;
                int r2 = r1.getCode();
            L8:
                Integer r3 = Integer.valueOf(r2);
                JsonParam r4 = this.b;
                if (r4 == null) goto L13;
                String r5 = r4.getMsg();
                if (r5 == null) goto L13;
            L14:
                JsonParam r6 = this.b;
                if (r6 == null) goto L17;
                DressUpItem r7 = (DressUpItem) r6.getData();
            L18:
                r0.invoke(r3, r5, r7);
                return;
            L17:
                r7 = null;
            L13:
                r5 = "";
                goto L14
            L7:
                r2 = -1;
                goto L8
            }
        }

        public static final class b extends com.google.gson.reflect.a<JsonParam<DressUpItem>> {
            b() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        k(n<? super Integer, ? super String, ? super DressUpItem, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l("DressPresent", "wearAsync callback=" + r5, new Object[0]);
            Object r6 = com.yy.base.utils.json.a.k(r5, new b().getType());
            DressUpItem r1 = null;
            if ((r6 instanceof JsonParam) == false) goto L5;
            JsonParam r7 = (JsonParam) r6;
        L6:
            n<Integer, String, DressUpItem, Unit> r0 = this.a;
            if (u.O() == false) goto L9;
            u.S(new a(r0, r7));
            return;
        L9:
            if (r0 == null) goto L23;
            if (r7 == null) goto L12;
            int r2 = r7.getCode();
        L13:
            Integer r3 = Integer.valueOf(r2);
            if (r7 == null) goto L17;
            String r4 = r7.getMsg();
            if (r4 == null) goto L17;
        L18:
            if (r7 == null) goto L20;
            r1 = (DressUpItem) r7.getData();
        L20:
            r0.invoke(r3, r4, r1);
            return;
        L17:
            r4 = "";
            goto L18
        L12:
            r2 = -1;
            goto L13
        L23:
            return;
        L5:
            r7 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class l implements IAppCallGameCallback {
        final /* synthetic */ DressPresent a;
        final /* synthetic */ n<Integer, String, DressUpListInfo, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DressPresent r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.cf(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        l(DressPresent r1, n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l("DressPresent", "wearAsync callback=" + r4, new Object[0]);
            DressPresent r0 = this.a;
            n<Integer, String, DressUpListInfo, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DressPresent.cf(r0, r4, r1);
        }
    }

    @SourceDebugExtension
    public static final class m implements IAppCallGameCallback {
        final /* synthetic */ DressPresent a;
        final /* synthetic */ n<Integer, String, DressUpListInfo, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DressPresent a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DressPresent r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DressPresent.cf(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        m(DressPresent r1, n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l("DressPresent", "wearListAsync callback=" + r4, new Object[0]);
            DressPresent r0 = this.a;
            n<Integer, String, DressUpListInfo, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DressPresent.cf(r0, r4, r1);
        }
    }

    public DressPresent() {
        this.d = kotlin.k.b(DressPresent$optionCallbackDataType$2.INSTANCE);
        this.f = kotlin.k.b(DressPresent$optionFaceCallbackDataType$2.INSTANCE);
        this.g = new DressPresent$onDressChangedListener$1(this);
        this.i = true;
    }

    private final void Df(DressUpListInfo r4) {
        if (u.O() == false) goto L5;
        u.S(new g(r4, this));
        return;
    L5:
        String r5 = com.yy.base.utils.json.a.o(r4);
        com.yy.base.logger.m.l("DressPresent", "onUserDressChanged " + r5, new Object[0]);
        GameMessagePresent r0 = (GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r5, "json");
        r0.bf(r5, AppNotifyGameDefine.DressChangedNotify);
    }

    private final void Ef(DressUpListInfo r4, n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r5) {
        String r6 = com.yy.base.utils.json.a.o(r4);
        GameMessagePresent r0 = (GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r6, "json");
        r0.af(r6, AppNotifyGameDefine.DRESS_ROLLBACK, new h(this, r5));
    }

    private final void Ff(DressCustomizationOperationInfo r4, n<? super Integer, ? super String, ? super DressCustomizationOperationInfo, Unit> r5) {
        String r6 = com.yy.base.utils.json.a.o(r4);
        GameMessagePresent r0 = (GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r6, "json");
        r0.af(r6, AppNotifyGameDefine.OnDressCustomizationCommand, new i(this, r5));
    }

    private final void Gf(DressUpInfo r4, n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r5) {
        String r6 = com.yy.base.utils.json.a.o(r4);
        GameMessagePresent r0 = (GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r6, "json");
        r0.af(r6, AppNotifyGameDefine.DRESS_TAKEOFF, new j(this, r5));
    }

    private final void Hf(DressUpItem r4, n<? super Integer, ? super String, ? super DressUpItem, Unit> r5) {
        String r6 = com.yy.base.utils.json.a.o(r4);
        GameMessagePresent r0 = (GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r6, "json");
        r0.af(r6, AppNotifyGameDefine.UnMakeupColor, new k(r5));
    }

    private final void If(DressUpInfo r4, n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r5) {
        String r6 = com.yy.base.utils.json.a.o(r4);
        GameMessagePresent r0 = (GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r6, "json");
        r0.af(r6, AppNotifyGameDefine.DRESS_WEAR, new l(this, r5));
    }

    private final void Jf(DressUpListInfo r4, n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r5) {
        String r6 = com.yy.base.utils.json.a.o(r4);
        GameMessagePresent r0 = (GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r6, "json");
        r0.af(r6, AppNotifyGameDefine.DRESS_WEAR_LIST, new m(this, r5));
    }

    public static final /* synthetic */ void af(DressPresent r0, int r1, n r2) {
        r0.rf(r1, r2);
    }

    public static final /* synthetic */ void bf(DressPresent r0, String r1, n r2) {
        r0.tf(r1, r2);
    }

    public static final /* synthetic */ void cf(DressPresent r0, String r1, n r2) {
        r0.uf(r1, r2);
    }

    public static final /* synthetic */ void df(DressPresent r0, n r1) {
        r0.vf(r1);
    }

    public static final /* synthetic */ void ef(DressPresent r0, DressUpItem r1, n r2) {
        r0.zf(r1, r2);
    }

    public static final /* synthetic */ void ff(DressPresent r0, DressUpListInfo r1) {
        r0.Df(r1);
    }

    public static final /* synthetic */ void gf(DressPresent r0, DressUpListInfo r1, n r2) {
        r0.Ef(r1, r2);
    }

    public static final /* synthetic */ void hf(DressPresent r0, DressCustomizationOperationInfo r1, n r2) {
        r0.Ff(r1, r2);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public static final /* synthetic */ void m2if(DressPresent r0, com.yy.framework.core.ui.dialog.frame.h r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void jf(DressPresent r0, com.duowan.hiyo.dress.base.dresspage.c r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void kf(DressPresent r0, DressUpInfo r1, n r2) {
        r0.Gf(r1, r2);
    }

    public static final /* synthetic */ void lf(DressPresent r0, DressUpItem r1, n r2) {
        r0.Hf(r1, r2);
    }

    public static final /* synthetic */ void mf(DressPresent r0, DressUpInfo r1, n r2) {
        r0.If(r1, r2);
    }

    public static final /* synthetic */ void nf(DressPresent r0, DressUpListInfo r1, n r2) {
        r0.Jf(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void qf(DressPresent r0, com.yy.appbase.callback.b r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.pf(r1);
    }

    private final void rf(int r4, n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r5) {
        ((GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class)).af("{\"gender\":" + r4 + '}', AppNotifyGameDefine.DRESS_CHANGE_GENDER, new c(this, r5));
    }

    private final com.duowan.hiyo.dress.base.bean.e sf(String r5) {
        String r0 = yf();
        com.duowan.hiyo.dress.base.bean.e r1 = new com.duowan.hiyo.dress.base.bean.e();
        if (TextUtils.isEmpty(r0) == true) goto L12;
        com.yy.hiyo.channel.base.service.j r2 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r2 == null) goto L12;
        if (Intrinsics.c(r2.e(), r0) == false) goto L12;
        r1.d(r0);
        String r6 = r2.R2().yf().getPluginId();
        if (r6 != null) goto L11;
        r6 = "";
    L11:
        r1.e(r6);
        r1.f(r2.R2().yf().mode);
    L13:
        return r1;
    L12:
        r1.e(r5);
        goto L13
    }

    private final void tf(String r3, final n<? super Integer, ? super String, ? super DressCustomizationOperationInfo, Unit> r4) {
        Object r0 = com.yy.base.utils.json.a.k(r3, xf());
        if ((r0 instanceof JsonParam) == false) goto L5;
        final JsonParam r1 = (JsonParam) r0;
    L6:
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.w(this, new DressPresent$faceBSCallback$1(r4, r1));
        return;
    L8:
        String r5 = "game callback param illegal " + r3;
        if (com.yy.base.utils.g.e() == true) goto L13;
        com.yy.base.logger.m.d("DressPresent", r5, new Object[0]);
        return;
    L13:
        throw new IllegalStateException(r5);
    L5:
        r1 = null;
        goto L6
    }

    private final void uf(String r3, final n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r4) {
        Object r0 = com.yy.base.utils.json.a.k(r3, wf());
        if ((r0 instanceof JsonParam) == false) goto L5;
        final JsonParam r1 = (JsonParam) r0;
    L6:
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.w(this, new DressPresent$gameCallback$1(r4, r1));
        return;
    L8:
        String r5 = "game callback param illegal " + r3;
        if (com.yy.base.utils.g.e() == true) goto L13;
        com.yy.base.logger.m.d("DressPresent", r5, new Object[0]);
        return;
    L13:
        throw new IllegalStateException(r5);
    L5:
        r1 = null;
        goto L6
    }

    private final void vf(n<? super Integer, ? super String, ? super DressCustomizationOperationInfo, Unit> r4) {
        ((GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class)).af("{}", AppNotifyGameDefine.OnDressGetCurrentCustomizationInfo, new d(this, r4));
    }

    private final Type wf() {
        return (Type) this.d.getValue();
    }

    private final Type xf() {
        return (Type) this.f.getValue();
    }

    private final String yf() {
        com.duowan.hiyo.virtualscene.base.bean.b r0 = Xe().e();
        if (r0 == null) goto L6;
        String r1 = r0.a();
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    private final void zf(DressUpItem r4, n<? super Integer, ? super String, ? super DressUpItem, Unit> r5) {
        String r6 = com.yy.base.utils.json.a.o(r4);
        GameMessagePresent r0 = (GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r6, "json");
        r0.af(r6, AppNotifyGameDefine.MakeupColor, new e(r5));
    }

    public final void Af() {
        com.duowan.hiyo.dress.base.dresspage.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.y0();
        return;
    }

    public final void Bf(@NotNull IComGameCallAppCallBack r11) {
        Intrinsics.checkNotNullParameter(r11, "openCallback");
        e0 r2 = ((SceneContainerPresent) getMvpContext().getPresenter(SceneContainerPresent.class)).af();
        if (r2 != null) goto L9;
        com.yy.base.logger.m.d("DressPresent", "onDressPageOpen why panel is null", new Object[0]);
        if (com.yy.base.g.f == true) goto L8;
        return;
    L8:
        throw new IllegalStateException("onDressPageOpen why panel is null");
    L9:
        com.duowan.hiyo.dress.base.dresspage.a r4 = new com.duowan.hiyo.dress.base.dresspage.a(Xe().d());
        r4.d(((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).get3DSceneGameInfoByGid(Xe().b()));
        this.c = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).rd(r4, new f(r11, this, r4));
        com.duowan.hiyo.virtualscene.base.c r12 = ((SceneContainerPresent) getMvpContext().getPresenter(SceneContainerPresent.class)).bf();
        String r1 = "";
        com.duowan.hiyo.dress.base.bean.g r5 = null;
        Boolean r6 = null;
        if (r12 == null) goto L41;
        Map<String, Object> r13 = r12.d(true);
        if (r13 == null) goto L41;
        com.duowan.hiyo.dress.base.bean.g r7 = com.duowan.hiyo.dress.base.bean.g.n.a(r13);
        Object r8 = r13.get("needRecommend");
        if ((r8 instanceof Boolean) == false) goto L16;
        Boolean r9 = (Boolean) r8;
    L17:
        if (r9 == null) goto L19;
        boolean r10 = r9.booleanValue();
    L20:
        Object r14 = r13.get("delaySyncAvatar");
        if ((r14 instanceof Integer) == false) goto L23;
        Integer r15 = (Integer) r14;
    L24:
        if (r15 == null) goto L26;
        int r16 = r15.intValue();
    L27:
        Object r17 = r13.get("ddlUri");
        if ((r17 instanceof String) == false) goto L30;
        String r18 = (String) r17;
    L31:
        if (r18 == null) goto L34;
        r1 = r18;
    L34:
        Object r19 = r13.get("is_set_3davatar");
        if ((r19 instanceof Boolean) == false) goto L37;
        r6 = (Boolean) r19;
    L37:
        if (r6 == null) goto L39;
        boolean r110 = r6.booleanValue();
    L40:
        r5 = r7;
    L42:
        com.duowan.hiyo.dress.base.bean.f r20 = new com.duowan.hiyo.dress.base.bean.f(r5);
        r20.j(r10);
        r20.h(r1);
        r20.i(r16);
        r20.g(((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).get3DSceneGameInfoByGid(Xe().b()));
        r20.k(r110);
        com.duowan.hiyo.dress.base.dresspage.c r111 = this.c;
        Intrinsics.e(r111);
        r111.a(r2, this.i, getEnv(), r20);
        this.i = false;
        return;
    L39:
        r110 = false;
        goto L40
    L30:
        r18 = null;
        goto L31
    L26:
        r16 = 0;
        goto L27
    L23:
        r15 = null;
        goto L24
    L19:
        r10 = false;
        goto L20
    L16:
        r9 = null;
    L41:
        r110 = false;
        r10 = false;
        r16 = 0;
        goto L42
    }

    public void Cf(@NotNull VirtualSceneMvpContext r5) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.onInit(r5);
        com.duowan.hiyo.dress.base.b r6 = (com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
        com.duowan.hiyo.dress.base.bean.e r0 = sf(Xe().b());
        com.yy.base.logger.m.l("DressPresent", "onGameLoad " + r0, new Object[0]);
        r6.yv(Xe().d(), r0);
        r6.Iy(this.g);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.duowan.hiyo.dress.base.dresspage.c r0 = this.c;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        com.duowan.hiyo.dress.base.b r1 = (com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
        r1.hw(Xe().d());
        r1.nh(this.g);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        Cf((VirtualSceneMvpContext) r1);
    }

    public final void pf(@Nullable com.yy.appbase.callback.b<UserInfoKS> r11) {
        String r1 = "";
        if (u.O() == false) goto L28;
        u.S(new a(r11, this));
        return;
    L28:
        File r4 = com.yy.base.utils.filestorage.b.l().u();     // Catch: Exception -> L18
        if (r4.exists() == true) goto L9;
        r4.mkdirs();     // Catch: Exception -> L18
    L9:
        String r5 = new File(r4.getAbsolutePath(), "avatar3d_base64_image_" + System.currentTimeMillis()).getAbsolutePath();     // Catch: Exception -> L18
        Intrinsics.checkNotNullExpressionValue(r5, "File(\n                di…           ).absolutePath");     // Catch: Exception -> L18
        String r6 = new File(r4.getAbsolutePath(), "body_shot_image_" + System.currentTimeMillis()).getAbsolutePath();     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r6, "File(\n                di…           ).absolutePath");     // Catch: Exception -> L15
        com.yy.base.logger.m.l("DressPresent", "callGameGen3dAvatar avatarBase64ImagePath: " + r5 + ", fullBodyImagePath: " + r6, new Object[0]);     // Catch: Exception -> L13
    L22:
        if (kotlin.text.h.C(r5) == false) goto L26;
        com.yy.base.logger.m.d("DressPresent", "callGameGen3dAvatar error avatarBase64ImagePath is null", new Object[0]);
        if (r11 == null) goto L35;
        r11.W8(-1, "avatarBase64ImagePath is illegal.", new Object[0]);
        return;
    L35:
        return;
    L26:
        JSONObject r0 = new JSONObject();
        r0.put("format", "image/png");
        r0.put("reqSceneImage", true);
        r0.put("reqBodyWithoutBg", true);
        r0.put("avatarImagePath", r5);
        r0.put("bodyWithoutBgImagePath", r6);
        GameMessagePresent r2 = (GameMessagePresent) getMvpContext().getPresenter(GameMessagePresent.class);
        String r3 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "requestParams.toString()");
        r2.af(r3, AppNotifyGameDefine.DRESS_GET_SPACE_AVATAR, new b("image/png", r11));
        return;
    L13:
        e = e;
    L17:
        r1 = r5;
    L20:
        com.yy.base.logger.m.d("DressPresent", "callGameGen3dAvatar file error: " + Log.getStackTraceString(e), new Object[0]);
        r5 = r1;
    L15:
        e = e;
        r6 = "";
    L18:
        e = e;
        r6 = "";
        goto L20
    }
}
