package com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.imageloader.q;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.framework.bean.s;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import java.io.ByteArrayOutputStream;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameMediaShareController extends com.yy.framework.core.k implements k {

    @NotNull
    public static final a g = null;

    @Nullable
    private GameMediaShareWindow a;

    @Nullable
    private Bitmap b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @Nullable
    private GameMediaShareData f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ GameMediaShareController b;
        final /* synthetic */ String c;

        public b(boolean r1, GameMediaShareController r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a == false) goto L13;
            GameMediaShareController.AO(this.b, x1.d(this.c));
            if (u.O() == false) goto L12;
            GameMediaShareWindow r0 = GameMediaShareController.zO(this.b);
            if (r0 == null) goto L9;
            r0.Ic(this.c);
        L9:
            GameMediaShareWindow r1 = GameMediaShareController.zO(this.b);
            if (r1 == null) goto L28;
        L11:
            r1.hideLoading();
            return;
        L28:
            return;
        L12:
            u.W(new c(this.b, this.c));
            return;
        L13:
            String r2 = this.c;
            if (kotlin.text.h.U(r2, ",", false, 2, null) == false) goto L16;
            r2 = (String) kotlin.text.h.J0(this.c, new String[]{","}, false, 0, 6, null).get(1);
        L16:
            GameMediaShareController.AO(this.b, com.yy.base.utils.e.i(r2));
            Bitmap r3 = GameMediaShareController.uO(this.b);
            if (r3 != null) goto L19;
            return;
        L19:
            if (u.O() == false) goto L26;
            GameMediaShareWindow r4 = GameMediaShareController.zO(this.b);
            if (r4 == null) goto L23;
            r4.Fc(r3);
        L23:
            r1 = GameMediaShareController.zO(this.b);
            if (r1 != null) goto L11;
            return;
        L26:
            u.W(new d(this.b, r3));
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ GameMediaShareController a;
        final /* synthetic */ String b;

        public c(GameMediaShareController r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GameMediaShareWindow r0 = GameMediaShareController.zO(this.a);
            if (r0 == null) goto L5;
            r0.Ic(this.b);
        L5:
            GameMediaShareWindow r1 = GameMediaShareController.zO(this.a);
            if (r1 == null) goto L9;
            r1.hideLoading();
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ GameMediaShareController a;
        final /* synthetic */ Bitmap b;

        public d(GameMediaShareController r1, Bitmap r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GameMediaShareWindow r0 = GameMediaShareController.zO(this.a);
            if (r0 == null) goto L5;
            r0.Fc(this.b);
        L5:
            GameMediaShareWindow r1 = GameMediaShareController.zO(this.a);
            if (r1 == null) goto L9;
            r1.hideLoading();
            return;
        }
    }

    @SourceDebugExtension
    public static final class e extends com.yy.appbase.permission.helper.j {
        final /* synthetic */ GameMediaShareController a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ GameMediaShareController a;

            public a(GameMediaShareController r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String r0 = "game_image_share_" + System.currentTimeMillis() + ".jpg";
                String r1 = w1.d0();
                GameMediaShareController r2 = this.a;
                String r3 = q.g(GameMediaShareController.uO(r2), r0, r1, Bitmap.CompressFormat.JPEG, true);
                Intrinsics.checkNotNullExpressionValue(r3, "saveImgToAlbum(\n        …                        )");
                GameMediaShareController.CO(r2, r3);
                if (TextUtils.isEmpty(GameMediaShareController.yO(this.a)) == true) goto L5;
                Context r4 = GameMediaShareController.wO(this.a);
                int r5 = R.string.toast_save_success;
            L6:
                ToastUtils.l(r4, r5);
                return;
            L5:
                r4 = GameMediaShareController.wO(this.a);
                r5 = R.string.tip_save_notice_failed;
                goto L6
            }
        }

        e(GameMediaShareController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r6) {
            Intrinsics.checkNotNullParameter(r6, "permission");
            GameMediaShareController r7 = this.a;
            if (u.O() == false) goto L5;
            u.S(new a(r7));
            return;
        L5:
            String r0 = q.g(GameMediaShareController.uO(r7), "game_image_share_" + System.currentTimeMillis() + ".jpg", w1.d0(), Bitmap.CompressFormat.JPEG, true);
            Intrinsics.checkNotNullExpressionValue(r0, "saveImgToAlbum(\n        …                        )");
            GameMediaShareController.CO(r7, r0);
            boolean r1 = TextUtils.isEmpty(GameMediaShareController.yO(r7));
            Context r8 = GameMediaShareController.wO(r7);
            if (r1 == true) goto L8;
            int r2 = R.string.toast_save_success;
        L9:
            ToastUtils.l(r8, r2);
            return;
        L8:
            r2 = R.string.tip_save_notice_failed;
            goto L9
        }
    }

    public static final class f implements com.yy.hiyo.share.base.g {
        final /* synthetic */ GameMediaShareController a;
        final /* synthetic */ int b;

        f(GameMediaShareController r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull com.yy.hiyo.share.base.g.a r4) {
            Intrinsics.checkNotNullParameter(r4, "result");
            GameMediaShareController.DO(this.a, this.b, r4.a(), r4.b());
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ GameMediaShareController a;
        final /* synthetic */ Function2 b;
        final /* synthetic */ Bitmap c;

        public g(GameMediaShareController r1, Function2 r2, Bitmap r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (TextUtils.isEmpty(GameMediaShareController.vO(this.a)) == true) goto L8;
            Function2 r0 = this.b;
            if (r0 == null) goto L15;
            r0.invoke(1, GameMediaShareController.vO(this.a));
            return;
        L15:
            return;
        L8:
            if (u.O() == false) goto L12;
            GameMediaShareWindow r1 = GameMediaShareController.zO(this.a);
            if (r1 == null) goto L13;
            r1.showLoading();
        L13:
            String r2 = "game_media_share_" + System.currentTimeMillis() + ".jpg";
            ByteArrayOutputStream r3 = new ByteArrayOutputStream(this.c.getByteCount());
            this.c.compress(Bitmap.CompressFormat.JPEG, 80, r3);
            byte[] r4 = r3.toByteArray();
            r3.flush();
            r3.close();
            ((y) this.a.getServiceManager().U(y.class)).Ed(r2, r4, new h(this.a, this.b));
            return;
        L12:
            u.W(new i(this.a));
            goto L13
        }
    }

    @SourceDebugExtension
    public static final class h implements com.yy.appbase.service.oos.b {
        final /* synthetic */ GameMediaShareController a;
        final /* synthetic */ Function2<Integer, String, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ Function2 a;
            final /* synthetic */ GameMediaShareController b;

            public a(Function2 r1, GameMediaShareController r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Function2 r0 = this.a;
                if (r0 == null) goto L5;
                r0.invoke(0, "");
            L5:
                GameMediaShareWindow r1 = GameMediaShareController.zO(this.b);
                if (r1 == null) goto L9;
                r1.hideLoading();
                return;
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ UploadObjectRequest a;
            final /* synthetic */ GameMediaShareController b;
            final /* synthetic */ Function2 c;

            public b(UploadObjectRequest r1, GameMediaShareController r2, Function2 r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                UploadObjectRequest r0 = this.a;
                if (r0 == null) goto L5;
                String r1 = r0.mUrl;
            L7:
                if (TextUtils.isEmpty(r1) == true) goto L11;
                GameMediaShareController r2 = this.b;
                UploadObjectRequest r3 = this.a;
                Intrinsics.e(r3);
                String r4 = r3.mUrl;
                Intrinsics.checkNotNullExpressionValue(r4, "request!!.mUrl");
                GameMediaShareController.BO(r2, r4);
                Function2 r5 = this.c;
                if (r5 == null) goto L15;
                int r6 = 1;
                String r7 = GameMediaShareController.vO(this.b);
            L14:
                r5.invoke(r6, r7);
            L15:
                GameMediaShareWindow r8 = GameMediaShareController.zO(this.b);
                if (r8 == null) goto L19;
                r8.hideLoading();
                return;
            L19:
                return;
            L11:
                r5 = this.c;
                if (r5 == null) goto L15;
                r6 = 0;
                r7 = "";
                goto L14
            L5:
                r1 = null;
                goto L7
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        h(GameMediaShareController r1, Function2<? super Integer, ? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            com.yy.base.logger.m.d("GameMediaShareController", "uploadPhoto,onFailure:" + r3 + ',' + r4, new Object[0]);
            Function2<Integer, String, Unit> r5 = this.b;
            GameMediaShareController r6 = this.a;
            if (u.O() == false) goto L9;
            if (r5 == null) goto L6;
            r5.invoke(0, "");
        L6:
            GameMediaShareWindow r7 = GameMediaShareController.zO(r6);
            if (r7 == null) goto L11;
            r7.hideLoading();
            return;
        L11:
            return;
        L9:
            u.W(new a(r5, r6));
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r6) {
            StringBuilder r0 = new StringBuilder();
            r0.append("uploadPhoto,onSuccess:");
            String r1 = null;
            if (r6 == null) goto L5;
            String r2 = r6.mUrl;
        L6:
            r0.append(r2);
            com.yy.base.logger.m.l("GameMediaShareController", r0.toString(), new Object[0]);
            GameMediaShareController r3 = this.a;
            Function2<Integer, String, Unit> r4 = this.b;
            if (u.O() == false) goto L21;
            if (r6 == null) goto L11;
            r1 = r6.mUrl;
        L11:
            if (TextUtils.isEmpty(r1) == true) goto L15;
            Intrinsics.e(r6);
            String r7 = r6.mUrl;
            Intrinsics.checkNotNullExpressionValue(r7, "request!!.mUrl");
            GameMediaShareController.BO(r3, r7);
            if (r4 == null) goto L18;
            int r8 = 1;
            String r5 = GameMediaShareController.vO(r3);
        L17:
            r4.invoke(r8, r5);
        L18:
            GameMediaShareWindow r9 = GameMediaShareController.zO(r3);
            if (r9 == null) goto L23;
            r9.hideLoading();
            return;
        L23:
            return;
        L15:
            if (r4 == null) goto L18;
            r8 = 0;
            r5 = "";
            goto L17
        L21:
            u.W(new b(r6, r3, r4));
            return;
        L5:
            r2 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class i implements Runnable {
        final /* synthetic */ GameMediaShareController a;

        public i(GameMediaShareController r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GameMediaShareWindow r0 = GameMediaShareController.zO(this.a);
            if (r0 == null) goto L6;
            r0.showLoading();
            return;
        }
    }

    static {
        g = new a(null);
    }

    public GameMediaShareController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.c = "";
        this.d = "";
        registerMessage(com.yy.framework.core.d.SEND_GAME_PHOTO);
        registerMessage(com.yy.framework.core.d.HIDE_UPLOADE_BUTTON);
    }

    public static final /* synthetic */ void AO(GameMediaShareController r0, Bitmap r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void BO(GameMediaShareController r0, String r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void CO(GameMediaShareController r0, String r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void DO(GameMediaShareController r0, int r1, int r2, String r3) {
        r0.JO(r1, r2, r3);
    }

    private final void EO(boolean r10, String r11) {
        if (u.O() == false) goto L5;
        u.S(new b(r10, this, r11));
        return;
    L5:
        if (r10 == false) goto L16;
        AO(this, x1.d(r11));
        if (u.O() == false) goto L14;
        GameMediaShareWindow r12 = zO(this);
        if (r12 == null) goto L11;
        r12.Ic(r11);
    L11:
        GameMediaShareWindow r13 = zO(this);
        if (r13 == null) goto L31;
    L13:
        r13.hideLoading();
        return;
    L31:
        return;
    L14:
        u.W(new c(this, r11));
        return;
    L16:
        if (kotlin.text.h.U(r11, ",", false, 2, null) == false) goto L18;
        r11 = (String) kotlin.text.h.J0(r11, new String[]{","}, false, 0, 6, null).get(1);
    L18:
        AO(this, com.yy.base.utils.e.i(r11));
        Bitmap r14 = uO(this);
        if (r14 != null) goto L21;
        return;
    L21:
        if (u.O() == false) goto L28;
        GameMediaShareWindow r15 = zO(this);
        if (r15 == null) goto L25;
        r15.Fc(r14);
    L25:
        r13 = zO(this);
        if (r13 != null) goto L13;
        return;
    L28:
        u.W(new d(this, r14));
    }

    private final String FO() {
        if (this.b == null) goto L8;
        if (TextUtils.isEmpty(this.d) == false) goto L8;
        String r0 = w1.d0();
        String r1 = q.g(this.b, "game_image_share_" + System.currentTimeMillis() + ".png", r0, Bitmap.CompressFormat.PNG, false);
        Intrinsics.checkNotNullExpressionValue(r1, "saveImgToAlbum(bitmap, i…ompressFormat.PNG, false)");
        this.d = r1;
    L8:
        return this.d;
    }

    private final void GO() {
        List<com.yy.hiyo.share.base.a> r0 = ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).r0(new com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.d());
        GameMediaShareWindow r1 = this.a;
        if (r1 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r0, "shareChannels");
        r1.Kc(r0);
        return;
    }

    private static final String HO() {
        return "game_image_share";
    }

    private final void IO() {
        GameMediaShareData r0 = this.f;
        if (r0 == null) goto L5;
        String r1 = r0.getShareLink();
    L7:
        if (TextUtils.isEmpty(r1) == true) goto L13;
        GameMediaShareData r2 = this.f;
        if (r2 == null) goto L14;
        String r3 = p1.p("%s?%s", new Object[]{r1, UriProvider.e()});
        Intrinsics.checkNotNullExpressionValue(r3, "formatWitUSLocal(\"%s?%s\"…pendCommonWebUrlParams())");
        r2.setShareLink(r3);
        return;
    L14:
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void JO(int r3, int r4, String r5) {
        String r6 = com.yy.appbase.data.f.e().f("shareChannel", Integer.valueOf(r3)).f("shareCode", Integer.valueOf(r4)).f("shareMsg", r5).a();
        GameMediaShareData r7 = this.f;
        if (r7 == null) goto L8;
        IComGameCallAppCallBack r8 = r7.getCallback();
        if (r8 == null) goto L9;
        r8.callGame(r6);
        return;
    L9:
        return;
    }

    private final void KO(int r5) {
        int r0 = 5;
        if (r5 == 1) goto L19;
        if (r5 == 2) goto L18;
        if (r5 == 3) goto L17;
        if (r5 != 5) goto L8;
        r0 = 3;
    L20:
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "photo_click");
        GameMediaShareData r1 = this.f;
        String r2 = null;
        if (r1 == null) goto L27;
        com.yy.hiyo.game.service.bean.j r3 = r1.getPlayContext();
        if (r3 == null) goto L27;
        GameInfo r4 = r3.getGameInfo();
        if (r4 == null) goto L27;
        String r7 = r4.gid;
    L28:
        com.yy.yylite.commonbase.hiido.a r8 = r6.p("game_id", r7);
        GameMediaShareData r9 = this.f;
        if (r9 == null) goto L33;
        com.yy.hiyo.game.service.bean.j r10 = r9.getPlayContext();
        if (r10 == null) goto L33;
        r2 = r10.getPlayerSessionId();
    L33:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("room_id", r2).p("photo_share_way", String.valueOf(r0)));
        return;
    L27:
        r7 = null;
        goto L28
    L8:
        if (r5 != 10) goto L10;
        r0 = 4;
        goto L20
    L10:
        if (r5 == 13) goto L20;
        if (r5 == 15) goto L14;
        r0 = 0;
        goto L20
    L14:
        r0 = 7;
        goto L20
    L17:
        r0 = 1;
        goto L20
    L18:
        r0 = 2;
        goto L20
    L19:
        r0 = 6;
        goto L20
    }

    private final void LO(int r28) {
        if (TextUtils.isEmpty(FO()) == false) goto L6;
        JO(r28, 0, "share failed");
        ToastUtils.m(this.mContext, R.string.toast_share_failed, 0);
        return;
    L6:
        ShareData.b r2 = ShareData.builder();
        String r5 = null;
        if (r28 == 0) goto L72;
        if (r28 != 1) goto L10;
        ShareData.b r3 = r2.k(1).j(1);
        GameMediaShareData r4 = this.f;
        if (r4 == null) goto L66;
        String r6 = r4.getTitle();
    L67:
        ShareData.b r7 = r3.i(r6);
        GameMediaShareData r8 = this.f;
        if (r8 == null) goto L70;
        r5 = r8.getDesc();
    L70:
        ShareData.b r9 = r7.h(r5);
    L71:
        r2 = r9.e(this.d).g(true);
    L80:
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).IC(r28, r2.b(), new f(this, r28));
        return;
    L66:
        r6 = null;
        goto L67
    L10:
        if (r28 != 2) goto L12;
        ShareData.b r10 = r2.k(1).j(2);
        StringBuilder r11 = new StringBuilder();
        GameMediaShareData r12 = this.f;
        if (r12 == null) goto L58;
        String r13 = r12.getTitle();
    L59:
        r11.append(r13);
        r11.append('\n');
        GameMediaShareData r14 = this.f;
        if (r14 == null) goto L62;
    L61:
        r5 = r14.getDesc();
    L62:
        r11.append(r5);
        r9 = r10.h(r11.toString());
        goto L71
    L58:
        r13 = null;
        goto L59
    L12:
        if (r28 != 3) goto L14;
        ShareData.b r15 = r2.k(1);
        GameMediaShareData r16 = this.f;
        if (r16 == null) goto L47;
        String r17 = r16.getTitle();
    L48:
        r10 = r15.i(r17);
        r11 = new StringBuilder();
        GameMediaShareData r18 = this.f;
        if (r18 == null) goto L51;
        String r19 = r18.getTitle();
    L52:
        r11.append(r19);
        r11.append('\n');
        r14 = this.f;
        if (r14 == null) goto L62;
    L51:
        r19 = null;
        goto L52
    L47:
        r17 = null;
        goto L48
    L14:
        if (r28 == 9) goto L32;
        if (r28 != 10) goto L17;
        StringBuilder r20 = new StringBuilder();
        GameMediaShareData r21 = this.f;
        if (r21 == null) goto L23;
        String r22 = r21.getTitle();
    L24:
        r20.append(r22);
        r20.append('\n');
        GameMediaShareData r23 = this.f;
        if (r23 == null) goto L27;
        String r24 = r23.getDesc();
    L28:
        r20.append(r24);
        r20.append(' ');
        GameMediaShareData r25 = this.f;
        if (r25 == null) goto L31;
        r5 = r25.getShareLink();
    L31:
        r20.append(r5);
        r2 = r2.h(r20.toString());
        goto L80
    L27:
        r24 = null;
        goto L28
    L23:
        r22 = null;
        goto L24
    L17:
        if (r28 != 13) goto L80;
        HagoShareData.c r26 = HagoShareData.Companion;
        r2 = r2.d(new HagoShareData.a(0, "image", com.yy.appbase.account.b.n(), "", "", "", "", "", this.d, 3, "", "", null, null, null, null, 0, 0, 258048, null).a());
        goto L80
    L32:
        ShareData.b r27 = r2.k(1).j(2);
        GameMediaShareData r29 = this.f;
        if (r29 == null) goto L35;
        String r30 = r29.getTitle();
    L36:
        ShareData.b r31 = r27.i(r30);
        GameMediaShareData r32 = this.f;
        if (r32 == null) goto L39;
        String r33 = r32.getDesc();
    L40:
        ShareData.b r34 = r31.h(r33).e(this.d);
        GameMediaShareData r35 = this.f;
        if (r35 == null) goto L43;
        r5 = r35.getShareLink();
    L43:
        r2 = r34.c(r5);
        goto L80
    L39:
        r33 = null;
        goto L40
    L35:
        r30 = null;
        goto L36
    L72:
        ShareData.b r36 = r2.k(1).g(true);
        StringBuilder r37 = new StringBuilder();
        GameMediaShareData r38 = this.f;
        if (r38 == null) goto L75;
        String r39 = r38.getTitle();
    L76:
        r37.append(r39);
        r37.append('\n');
        GameMediaShareData r40 = this.f;
        if (r40 == null) goto L79;
        r5 = r40.getDesc();
    L79:
        r37.append(r5);
        r2 = r36.h(r37.toString()).e(this.d);
        goto L80
    L75:
        r39 = null;
        goto L76
    }

    private final void MO(Bitmap r5, Function2<? super Integer, ? super String, Unit> r6) {
        if (u.O() == false) goto L6;
        u.S(new g(this, r6, r5));
        return;
    L6:
        if (TextUtils.isEmpty(vO(this)) == true) goto L10;
        if (r6 == null) goto L18;
        r6.invoke(1, vO(this));
        return;
    L18:
        return;
    L10:
        if (u.O() == false) goto L14;
        GameMediaShareWindow r0 = zO(this);
        if (r0 == null) goto L15;
        r0.showLoading();
    L15:
        String r1 = "game_media_share_" + System.currentTimeMillis() + ".jpg";
        ByteArrayOutputStream r2 = new ByteArrayOutputStream(r5.getByteCount());
        r5.compress(Bitmap.CompressFormat.JPEG, 80, r2);
        byte[] r7 = r2.toByteArray();
        r2.flush();
        r2.close();
        ((y) getServiceManager().U(y.class)).Ed(r1, r7, new h(this, r6));
        return;
    L14:
        u.W(new i(this));
        goto L15
    }

    public static /* synthetic */ String tO() {
        return HO();
    }

    public static final /* synthetic */ Bitmap uO(GameMediaShareController r0) {
        return r0.b;
    }

    public static final /* synthetic */ String vO(GameMediaShareController r0) {
        return r0.c;
    }

    public static final /* synthetic */ Context wO(GameMediaShareController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ GameMediaShareData xO(GameMediaShareController r0) {
        return r0.f;
    }

    public static final /* synthetic */ String yO(GameMediaShareController r0) {
        return r0.d;
    }

    public static final /* synthetic */ GameMediaShareWindow zO(GameMediaShareController r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.k
    public void DE(final int r3) {
        if (this.b != null) goto L6;
        JO(r3, 0, "image is invalid");
        return;
    L6:
        KO(r3);
        if (r3 != 5) goto L9;
        Bitmap r0 = this.b;
        Intrinsics.e(r0);
        Function2<Integer, String, Unit> r1 = new GameMediaShareController$onShareClick$2(this, r3);
    L19:
        MO(r0, r1);
        return;
    L9:
        if (r3 != 6) goto L11;
        r0 = this.b;
        Intrinsics.e(r0);
        r1 = new GameMediaShareController$onShareClick$3(this, r3);
        goto L19
    L11:
        if (r3 != 11) goto L13;
        r0 = this.b;
        Intrinsics.e(r0);
        r1 = new GameMediaShareController$onShareClick$4(this, r3);
        goto L19
    L13:
        if (r3 == 15) goto L15;
        LO(r3);
        return;
    L15:
        Context r4 = this.mContext;
        Intrinsics.f(r4, "null cannot be cast to non-null type android.app.Activity");
        com.yy.appbase.permission.helper.e.f((Activity) r4, new e(this));
    }

    @Override // com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.k
    public void c() {
        this.mWindowMgr.p(true, this.a);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 == null) goto L5;
        Integer r0 = Integer.valueOf(r4.what);
    L6:
        int r1 = com.yy.framework.core.d.SHOW_GAME_IMAGE_SHARE_WINDOW;
        if (r0 != null) goto L10;
    L14:
        int r2 = com.yy.framework.core.d.SEND_GAME_PHOTO;
        if (r0 != null) goto L18;
    L31:
        int r5 = com.yy.framework.core.d.HIDE_UPLOADE_BUTTON;
        if (r0 != null) goto L35;
        return;
    L35:
        if (r0.intValue() != r5) goto L46;
        GameMediaShareWindow r6 = this.a;
        if (r6 == null) goto L47;
        r6.Ec();
        return;
    L47:
        return;
    L46:
        return;
    L18:
        if (r0.intValue() != r2) goto L31;
        Object r7 = r4.obj;
        if ((r7 instanceof s) == false) goto L42;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.game.framework.bean.SavePicPathBean");
        s r8 = (s) r7;
        String r3 = r8.a();
        if (TextUtils.isEmpty(r3) == true) goto L28;
        GameMediaShareData r9 = this.f;
        if (r9 == null) goto L27;
        r9.setImageBase64(r3);
    L27:
        EO(r8.b(), r3);
        return;
    L28:
        GameMediaShareWindow r10 = this.a;
        if (r10 == null) goto L44;
        r10.hideLoading();
        return;
    L44:
        return;
    L42:
        return;
    L10:
        if (r0.intValue() != r1) goto L14;
        Object r11 = r4.obj;
        if ((r11 instanceof GameMediaShareData) == false) goto L40;
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.GameMediaShareData");
        this.f = (GameMediaShareData) r11;
        IO();
        Context r12 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r12, "mContext");
        GameMediaShareWindow r13 = new GameMediaShareWindow(r12, this);
        this.a = r13;
        Intrinsics.e(r13);
        r13.showLoading();
        this.mWindowMgr.r(this.a, true);
        GO();
        return;
    L40:
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.k
    public void hy() {
        Bitmap r0 = this.b;
        if (r0 == null) goto L6;
        sendMessage(com.yy.framework.core.d.SHOW_GAME_IMAGE_CROP_WINDOW, 0, 0, r0);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        this.f = null;
        this.d = "";
        this.b = null;
        this.a = null;
        this.c = "";
    }
}
