package com.yy.game.gamemodule.argame;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.cevent.CEventReportService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.b1;
import com.yy.base.utils.filestorage.FileOperatorQ;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.game.databinding.j0;
import com.yy.game.gamemodule.argame.ui.GameVideoShareWindow;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.MimeType;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.hiyo.game.framework.bean.ShareParam;
import com.yy.hiyo.mvp.base.x;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import com.yy.socialplatformbase.data.BBSShareData;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import com.yy.weight.image.RoundConerImageView;
import java.io.File;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.SourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameVideoShareController extends com.yy.framework.core.k implements p {

    @NotNull
    public static final a q = null;

    @NotNull
    private final kotlin.j a;

    @Nullable
    private GameVideoShareWindow b;

    @Nullable
    private v c;

    @Nullable
    private VideoExportPresent d;

    @Nullable
    private ShareParam f;

    @NotNull
    private String g;

    @NotNull
    private String h;

    @NotNull
    private String i;

    @NotNull
    private final kotlin.j j;
    private volatile int k;
    private volatile int l;

    @Nullable
    private com.yy.hiyo.share.base.a m;
    private int n;
    private boolean o;

    @NotNull
    private final Runnable p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements VideoExportPresent.a {
        final /* synthetic */ GameVideoShareController a;

        b(GameVideoShareController r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.argame.VideoExportPresent.a
        @Nullable
        public androidx.lifecycle.n a() {
            GameVideoShareWindow r0 = GameVideoShareController.IO(this.a);
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.getLifeCycleOwner();
        }
    }

    public static final class c implements v.a {
        final /* synthetic */ GameVideoShareController a;

        c(GameVideoShareController r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.argame.v.a
        public void a() {
            GameVideoShareWindow r0 = GameVideoShareController.IO(this.a);
            if (r0 == null) goto L7;
            j0 r1 = r0.getBinding();
            if (r1 == null) goto L7;
            RoundConerImageView r2 = r1.c;
        L8:
            if (r2 == null) goto L12;
            r2.setVisibility(0);
            return;
        L12:
            return;
        L7:
            r2 = null;
            goto L8
        }

        @Override // com.yy.game.gamemodule.argame.v.a
        public void b() {
            GameVideoShareWindow r0 = GameVideoShareController.IO(this.a);
            if (r0 == null) goto L7;
            j0 r1 = r0.getBinding();
            if (r1 == null) goto L7;
            RoundConerImageView r2 = r1.c;
        L8:
            if (r2 == null) goto L12;
            r2.setVisibility(8);
            return;
        L12:
            return;
        L7:
            r2 = null;
            goto L8
        }

        @Override // com.yy.game.gamemodule.argame.v.a
        @Nullable
        public ViewGroup getContainer() {
            GameVideoShareWindow r0 = GameVideoShareController.IO(this.a);
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.getPreveiwConitner();
        }

        @Override // com.yy.game.gamemodule.argame.v.a
        public void p1() {
            GameVideoShareWindow r0 = GameVideoShareController.IO(this.a);
            if (r0 == null) goto L13;
            v r1 = GameVideoShareController.HO(this.a);
            if (r1 == null) goto L10;
            androidx.lifecycle.t<Boolean> r2 = r1.n();
            if (r2 == null) goto L10;
            Boolean r3 = r2.f();
            if (r3 == null) goto L10;
        L11:
            r0.Tc(r3.booleanValue());
            return;
        L10:
            r3 = Boolean.FALSE;
            goto L11
        }
    }

    public static final class d implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ GameVideoShareController a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.hiyo.share.base.a d;

        d(GameVideoShareController r1, long r2, String r4, com.yy.hiyo.share.base.a r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(@NotNull String r2, int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r2, "input");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            GameVideoShareWindow r5 = GameVideoShareController.IO(this.a);
            if (r5 == null) goto L5;
            r5.Jc();
        L5:
            com.yy.base.logger.m.l("GameVideoShareController", "share, get short url onFailure, code=" + r3 + ", msg=" + r4, new Object[0]);
            ToastUtils.l(this.a.getEnvironment().getContext(), R.string.check_network_and_retry);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(@NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r5, "input");
            Intrinsics.checkNotNullParameter(r6, "shortUrl");
            GameVideoShareWindow r7 = GameVideoShareController.IO(this.a);
            if (r7 == null) goto L5;
            r7.Jc();
        L5:
            com.yy.base.logger.m.l("GameVideoShareController", "share, get short url success：" + r6 + ", cost = " + (System.currentTimeMillis() - this.b), new Object[0]);
            StringBuilder r8 = new StringBuilder();
            r8.append(this.c);
            r8.append('\n');
            r8.append(r6);
            GameVideoShareController.OO(this.a, this.d.b(), r8.toString());
            CEventReportService r9 = CEventReportService.a;
            ShareParam r10 = GameVideoShareController.FO(this.a);
            if (r10 == null) goto L8;
            String r11 = r10.getGameId();
        L9:
            r9.l(false, r11, ShareChannelIdDef.c(this.d.b()));
            return;
        L8:
            r11 = null;
            goto L9
        }
    }

    public static final class e implements q {
        final /* synthetic */ String a;
        final /* synthetic */ GameVideoShareController b;

        e(String r1, GameVideoShareController r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.game.gamemodule.argame.q
        public void a(@NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r4, "videoUrl");
            Intrinsics.checkNotNullParameter(r5, "coverUrl");
            com.yy.base.logger.m.l("GameVideoShareController", "upload success localPath =" + this.a + ",videoUrl=" + r4 + ", coverUrl=" + r5 + ",mCurbaseShareChannel=" + GameVideoShareController.EO(this.b), new Object[0]);
            GameVideoShareController.NO(this.b, r4);
            GameVideoShareController.LO(this.b, r5);
            this.b.bP();
            com.yy.hiyo.share.base.a r6 = GameVideoShareController.EO(this.b);
            if (r6 == null) goto L6;
            this.b.Sx(r6);
            return;
        }

        @Override // com.yy.game.gamemodule.argame.q
        public void onFailed(int r3, @Nullable String r4) {
            com.yy.base.logger.m.l("GameVideoShareController", "upload onFailed code =" + r3 + ", msg =" + r4 + " localPath=" + this.a + " upLoadRetryTime=" + GameVideoShareController.GO(this.b), new Object[0]);
            if (GameVideoShareController.JO(this.b) == false) goto L5;
            ToastUtils.q(this.b.getEnvironment().getContext(), x0.k(R.string.export_error_retry), 0);
        L5:
            GameVideoShareController.KO(this.b, this.a);
        }
    }

    static {
        q = new a(null);
    }

    public GameVideoShareController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.a = kotlin.k.b(new GameVideoShareController$mGameLifeWrapper$2(this));
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(VO());
        registerMessage(com.yy.hiyo.share.base.m.a);
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = kotlin.k.b(GameVideoShareController$mModel$2.INSTANCE);
        z.i().p(com.yy.framework.core.e.e, this);
        this.n = 1;
        this.p = new com.yy.game.gamemodule.argame.e(this);
    }

    public static /* synthetic */ void AO(String r0, Uri r1) {
        rP(r0, r1);
    }

    private final void AP(String r4) {
        com.yy.base.logger.m.l("GameVideoShareController", "upload localPath =" + r4, new Object[0]);
        m r0 = WO();
        ShareParam r1 = this.f;
        Intrinsics.e(r1);
        r0.l(r4, r1, new e(r4, this));
    }

    public static /* synthetic */ void BO(GameVideoShareController r0, String r1, Integer r2) {
        fP(r0, r1, r2);
    }

    public static /* synthetic */ String CO() {
        return ZO();
    }

    public static /* synthetic */ void DO(GameVideoShareController r0) {
        yP(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.share.base.a EO(GameVideoShareController r0) {
        return r0.m;
    }

    public static final /* synthetic */ ShareParam FO(GameVideoShareController r0) {
        return r0.f;
    }

    public static final /* synthetic */ int GO(GameVideoShareController r0) {
        return r0.l;
    }

    public static final /* synthetic */ v HO(GameVideoShareController r0) {
        return r0.c;
    }

    public static final /* synthetic */ GameVideoShareWindow IO(GameVideoShareController r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean JO(GameVideoShareController r0) {
        return r0.o;
    }

    public static final /* synthetic */ void KO(GameVideoShareController r0, String r1) {
        r0.oP(r1);
    }

    public static final /* synthetic */ void LO(GameVideoShareController r0, String r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void MO(GameVideoShareController r0, String r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void NO(GameVideoShareController r0, String r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void OO(GameVideoShareController r0, int r1, String r2) {
        r0.tP(r1, r2);
    }

    public static final /* synthetic */ void PO(GameVideoShareController r0, String r1) {
        r0.AP(r1);
    }

    private final boolean RO() {
        if (p1.E(this.h) == true) goto L5;
        return true;
    L5:
        if (QO() == false) goto L7;
        wP();
    L8:
        return false;
    L7:
        bP();
        ToastUtils.q(getEnvironment().getContext(), x0.k(R.string.export_error_retry), 0);
        goto L8
    }

    private final String SO(int r3) {
        return "&videoURL=" + URLEncoder.encode(this.h) + "&channel=" + XO(r3) + "&coverUrl=" + URLEncoder.encode(WO().j());
    }

    private final void TO(String r6) {
        VideoExportPresent r0 = this.d;
        if (r0 == null) goto L22;
        ShareParam r1 = this.f;
        String r2 = "";
        if (r1 == null) goto L8;
        String r3 = r1.getPreViewPath();
        if (r3 == null) goto L8;
    L9:
        ShareParam r4 = this.f;
        if (r4 == null) goto L13;
        String r5 = r4.getComPath();
        if (r5 == null) goto L13;
    L14:
        ShareParam r7 = this.f;
        if (r7 == null) goto L20;
        String r8 = r7.getBgSoundPath();
        if (r8 == null) goto L20;
        r2 = r8;
    L20:
        r0.l(r3, r5, r6, r2);
        return;
    L13:
        r5 = "";
    L8:
        r3 = "";
        goto L9
    }

    private final String UO(String r9, String r10) {
        List r11 = kotlin.text.h.J0(r9, new String[]{r10}, false, 0, 6, null);
        if ((!r11.isEmpty()) == true) goto L7;
        return "";
    L7:
        return (String) r11.get(0);
    }

    private final GameVideoShareController$mGameLifeWrapper$2.a VO() {
        return (GameVideoShareController$mGameLifeWrapper$2.a) this.a.getValue();
    }

    private final m WO() {
        return (m) this.j.getValue();
    }

    private final int XO(int r5) {
        if (r5 == 0) goto L20;
        if (r5 == 1) goto L18;
        if (r5 == 2) goto L17;
        if (r5 == 5) goto L16;
        if (r5 != 6) goto L9;
        return 2;
    L9:
        if (r5 != 11) goto L11;
        return 5;
    L11:
        if (r5 == 15) goto L13;
        return 7;
    L13:
        return 0;
    L16:
        return 3;
    L17:
        return 1;
    L18:
        return 4;
    L20:
        return 6;
    }

    private final void YO() {
        List<com.yy.hiyo.share.base.a> r0 = ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).r0(new com.yy.game.gamemodule.argame.d());
        ArrayList r1 = new ArrayList();
        if (r0.size() <= 3) goto L5;
        r1.addAll(r0.subList(0, 3));
        com.yy.hiyo.share.base.a r2 = new com.yy.hiyo.share.base.a();
        r2.d(0);
        r1.add(r2);
    L12:
        com.yy.hiyo.share.base.a r3 = new com.yy.hiyo.share.base.a();
        r3.d(15);
        r1.add(r3);
        GameVideoShareWindow r4 = this.b;
        if (r4 == null) goto L17;
        r4.Vc(r1);
        return;
    L17:
        return;
    L5:
        int r5 = r0.size();
        Intrinsics.checkNotNullExpressionValue(r0, "shareChannels");
        if (r5 <= 0) goto L8;
        r1.addAll(r0);
        goto L12
    L8:
        Iterator<T> r6 = r0.iterator();
    L10:
        if (r6.hasNext() == false) goto L12;
        com.yy.hiyo.share.base.a r7 = (com.yy.hiyo.share.base.a) r6.next();
        Intrinsics.checkNotNullExpressionValue(r7, "it");
        r1.add(r7);
        goto L10
    }

    private static final String ZO() {
        return "game_video_share";
    }

    private final String aP(String r9, String r10) {
        List r11 = kotlin.text.h.J0(r9, new String[]{r10}, false, 0, 6, null);
        if (r11.size() < 2) goto L7;
        Object r12 = r11.get(1);
    L11:
        return (String) r12;
    L7:
        if (r11.size() != 1) goto L9;
        r12 = r11.get(0);
        goto L11
    L9:
        return "";
    }

    private final void cP() {
        ShareParam r1 = this.f;
        if (r1 == null) goto L5;
        int r2 = r1.getInnerMode();
    L6:
        this.d = new VideoExportPresent(r2, new b(this));
        com.yy.base.taskexecutor.u.q(new com.yy.game.gamemodule.argame.a(this));
        VideoExportPresent r0 = this.d;
        if (r0 == null) goto L12;
        androidx.lifecycle.t<String> r3 = r0.r();
        if (r3 == null) goto L13;
        final Function1<String, Unit> r4 = new GameVideoShareController$initExporter$3(this);
        r3.k(new com.yy.game.gamemodule.argame.c(r4));
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r2 = 0;
        goto L6
    }

    private static final void dP(final GameVideoShareController r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        StringBuilder r0 = new StringBuilder();
        r0.append(com.yy.base.utils.filestorage.b.l().h());
        String r1 = File.separator;
        r0.append(r1);
        r0.append("argametmp");
        r0.append(r1);
        r0.append(System.currentTimeMillis());
        r0.append(".mp4");
        final String r2 = r0.toString();
        if (new File(r2).exists() == true) goto L5;
        w1.y(r2);
    L5:
        com.yy.base.taskexecutor.u.W(new g(r3, r2));
    }

    private static final void eP(final GameVideoShareController r3, final String r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$videoPath");
        r3.TO(r4);
        GameVideoShareWindow r0 = r3.b;
        if (r0 == null) goto L12;
        x r1 = r0.getLifeCycleOwner();
        if (r1 == null) goto L13;
        VideoExportPresent r2 = r3.d;
        if (r2 == null) goto L14;
        androidx.lifecycle.r<Integer> r5 = r2.s();
        if (r5 == null) goto L15;
        r5.j(r1, new com.yy.game.gamemodule.argame.b(r3, r4));
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private static final void fP(GameVideoShareController r2, String r3, Integer r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$videoPath");
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.intValue() == (-1)) goto L8;
        return;
    L8:
        if (r2.o == false) goto L10;
        ToastUtils.q(r2.getEnvironment().getContext(), x0.k(R.string.export_error_retry), 0);
    L10:
        r2.nP(r3);
    }

    private static final void gP(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private final void hP() {
        this.c = new v(new c(this));
        GameVideoShareWindow r0 = this.b;
        if (r0 == null) goto L9;
        ShareParam r1 = this.f;
        if (r1 == null) goto L7;
        String r2 = r1.getCoverPath();
    L8:
        r0.Sc(r2);
        goto L9
    L7:
        r2 = null;
    L9:
        v r3 = this.c;
        if (r3 == null) goto L28;
        ShareParam r4 = this.f;
        String r5 = "";
        if (r4 == null) goto L15;
        String r6 = r4.getPreViewPath();
        if (r6 == null) goto L15;
    L16:
        ShareParam r7 = this.f;
        if (r7 == null) goto L20;
        String r8 = r7.getComPath();
        if (r8 == null) goto L20;
    L21:
        ShareParam r9 = this.f;
        if (r9 == null) goto L27;
        String r10 = r9.getBgSoundPath();
        if (r10 == null) goto L27;
        r5 = r10;
    L27:
        r3.p(r6, r8, r5);
    L20:
        r8 = "";
    L15:
        r6 = "";
    L28:
        GameVideoShareWindow r11 = this.b;
        if (r11 == null) goto L36;
        v r12 = this.c;
        if (r12 == null) goto L37;
        androidx.lifecycle.t<Boolean> r13 = r12.n();
        if (r13 == null) goto L38;
        r13.j(r11.getLifeCycleOwner(), new f(this));
        return;
    L38:
        return;
    L37:
        return;
    }

    private final void i9() {
        GameVideoShareWindow r0 = this.b;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        Context r1 = getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "environment.context");
        GameVideoShareWindow r2 = new GameVideoShareWindow(r1, this);
        this.b = r2;
        this.mWindowMgr.r(r2, true);
        hP();
        cP();
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20045485").p("function_id", "show");
        ShareParam r4 = this.f;
        String r5 = null;
        if (r4 == null) goto L8;
        String r6 = r4.getGameId();
    L9:
        com.yy.yylite.commonbase.hiido.a r7 = r3.p("gid", r6);
        ShareParam r8 = this.f;
        if (r8 == null) goto L12;
        r5 = Integer.valueOf(r8.getInnerMode()).toString();
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("source", r5));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "create_post_but_show"));
        return;
    L8:
        r6 = null;
        goto L9
    }

    private static final void iP(GameVideoShareController r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        GameVideoShareWindow r3 = r1.b;
        if (r3 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.Tc(r2.booleanValue());
        return;
    }

    private final void jP() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "create_post_but_click"));
        ShareParam r0 = this.f;
        if (r0 == null) goto L9;
        BBSShareData r14 = new BBSShareData(r0.getGameId(), r0.getInnerMode(), r0.getOtherUid(), r0.getInnerJumpLink(), r0.getCoverPath(), this.g, r0.getTagId(), r0.getScore(), r0.getStar());
        r14.setSourceType(SourceType.GAME_Source.getValue());
        ShareData r1 = ShareData.builder().k(3).a(r14).b();
        com.yy.hiyo.share.base.c r3 = (com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class);
        if (r3 == null) goto L7;
        r3.IJ(14, r1, null);
    L7:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "create_post_pop_show"));
        return;
    }

    private final void mP() {
        this.h = "";
        this.g = "";
        this.i = "";
        this.n = 1;
        this.k = 0;
        this.l = 0;
    }

    private final void nP(String r3) {
        if (this.k >= 2) goto L8;
        this.k++;
        bP();
        VideoExportPresent r4 = this.d;
        if (r4 == null) goto L7;
        r4.k();
    L7:
        cP();
        return;
    L8:
        bP();
        ToastUtils.q(getEnvironment().getContext(), x0.k(R.string.export_error), 0);
    }

    private final void oP(String r3) {
        if (this.l >= 2) goto L5;
        this.l++;
        bP();
        AP(r3);
        return;
    L5:
        bP();
        ToastUtils.q(getEnvironment().getContext(), x0.k(R.string.export_error), 0);
    }

    private final void pP() {
        com.yy.base.taskexecutor.u.q(new j(this));
    }

    private static final void qP(GameVideoShareController r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (TextUtils.isEmpty(r7.g) == true) goto L15;
        String r0 = w1.O(r7.g);
        String r1 = w1.Y() + File.separator + r0;
        String[] r3 = {r1};
        String[] r5 = {MimeType.MP4.toString()};
        if (b1.c() == false) goto L7;
        FileOperatorQ r4 = FileOperatorQ.a;
        String r6 = r7.g;
        Intrinsics.checkNotNullExpressionValue(r0, "fileName");
        boolean r2 = r4.b(r6, true, r0);
    L10:
        if (r2 == false) goto L12;
        Context r8 = r7.getEnvironment().getContext();
        int r9 = R.string.toast_save_success;
    L13:
        ToastUtils.l(r8, r9);
        return;
    L12:
        com.yy.base.logger.m.l("GameVideoShareController", "copy failed:" + r1, new Object[0]);
        r8 = r7.getEnvironment().getContext();
        r9 = R.string.tip_save_notice_failed;
        goto L13
    L7:
        r2 = w1.t(r7.g, r1);
        if (r2 == false) goto L10;
        MediaScannerConnection.scanFile(r7.getEnvironment().getContext(), r3, r5, new k());
        goto L10
    }

    private static final void rP(String r0, Uri r1) {
    }

    private final void sP(boolean r3) {
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        if (r0.isSupportStatusBar() == false) goto L5;
        r0.setTransparentState(getActivity(), r3);
        return;
    L5:
        FragmentActivity r1 = getActivity();
        if (r3 == false) goto L8;
        int r4 = -1;
    L9:
        r0.setStatusBarColor(r1, r4);
        return;
    L8:
        r4 = -16777216;
        goto L9
    }

    public static /* synthetic */ void tO(GameVideoShareController r0, String r1) {
        eP(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v16, types: [T, com.yy.socialplatformbase.data.ShareData] */
    /* JADX WARN: Type inference failed for: r8v5, types: [T, com.yy.socialplatformbase.data.ShareData] */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, com.yy.socialplatformbase.data.ShareData] */
    private final void tP(final int r8, String r9) {
        m r1 = WO();
        ShareParam r2 = this.f;
        Intrinsics.e(r2);
        r1.m(r2);
        final String r3 = aP(r9, "\n");
        final Ref$ObjectRef r4 = new Ref$ObjectRef();
        if (r8 != 1) goto L5;
        ShareData.b r5 = ShareData.builder().k(3).j(1);
    L23:
        ShareData.b r10 = r5.h(r9).l(this.g).g(true);
    L24:
        r4.element = r10.b();
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(r8, (ShareData) r4.element);
        return;
    L5:
        if (r8 == 2) goto L21;
        if (r8 == 3) goto L21;
        if (r8 != 10) goto L10;
        r4.element = ShareData.builder().k(0).g(true).h(r3).b();
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(10, (ShareData) r4.element);
        return;
    L10:
        if (r8 != 11) goto L12;
        ArrayList r11 = new ArrayList();
        r11.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.share_to_friend), 3, new h(r4, this, r3, r8)));
        r11.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.share_to_timeline), 3, new i(r4, this, r3, r8)));
        this.mDialogLinkManager.v(r11, true, true);
        return;
    L12:
        if (r8 == 13) goto L14;
        r10 = ShareData.builder().k(2).j(2).c(r3);
        goto L24
    L14:
        ShareParam r12 = this.f;
        if (r12 == null) goto L17;
        String r13 = r12.getHagoShareParam();
    L18:
        r4.element = ShareData.builder().d((HagoShareData) com.yy.base.utils.json.a.j(r13, HagoShareData.class)).b();
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).IC(13, (ShareData) r4.element, null);
        return;
    L17:
        r13 = null;
    L21:
        r5 = ShareData.builder().k(3).j(2);
        goto L23
    }

    public static /* synthetic */ void uO(Ref$ObjectRef r0, GameVideoShareController r1, String r2, int r3) {
        vP(r0, r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.yy.socialplatformbase.data.ShareData] */
    private static final void uP(Ref$ObjectRef r2, GameVideoShareController r3, String r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "$shareData");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$shortUrl");
        r2.element = ShareData.builder().k(3).j(1).l(r3.g).c(r4).b();
        ((com.yy.hiyo.share.base.c) r3.getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(r5, (ShareData) r2.element);
    }

    public static /* synthetic */ void vO(Ref$ObjectRef r0, GameVideoShareController r1, String r2, int r3) {
        uP(r0, r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.yy.socialplatformbase.data.ShareData] */
    private static final void vP(Ref$ObjectRef r2, GameVideoShareController r3, String r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "$shareData");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$shortUrl");
        r2.element = ShareData.builder().k(3).j(2).l(r3.g).c(r4).b();
        ((com.yy.hiyo.share.base.c) r3.getServiceManager().U(com.yy.hiyo.share.base.c.class)).iu(r5, (ShareData) r2.element);
    }

    public static /* synthetic */ void wO(Function1 r0, Object r1) {
        gP(r0, r1);
    }

    public static /* synthetic */ void xO(GameVideoShareController r0) {
        qP(r0);
    }

    private final void xP() {
        com.hgrouter.service.b r1 = getServiceManager().U(com.yy.hiyo.share.base.c.class);
        Intrinsics.checkNotNullExpressionValue(r1, "serviceManager.getServic…ShareService::class.java)");
        com.yy.game.gamemodule.argame.dialog.b r0 = new com.yy.game.gamemodule.argame.dialog.b((com.yy.hiyo.share.base.c) r1, this);
        this.mDialogLinkManager.x(r0);
    }

    public static /* synthetic */ void yO(GameVideoShareController r0) {
        dP(r0);
    }

    private static final void yP(GameVideoShareController r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.zP();
        r1.n++;
    }

    public static /* synthetic */ void zO(GameVideoShareController r0, Boolean r1) {
        iP(r0, r1);
    }

    private final void zP() {
        int r0 = (int) (new BigDecimal((Math.atan(((double) this.n) / 3.5d) / 3.141592653589793d) * ((double) 2)).setScale(2, 1).doubleValue() * ((double) 100));
        GameVideoShareWindow r1 = this.b;
        if (r1 == null) goto L5;
        r1.Uc(r0);
    L5:
        com.yy.base.taskexecutor.u.X(this.p, 1000);
    }

    @Override // com.yy.game.gamemodule.argame.p
    public void Pi() {
        v r0 = this.c;
        if (r0 == null) goto L6;
        r0.f();
        return;
    }

    public final boolean QO() {
        if (this.k < 2) goto L5;
    L7:
        return false;
    L5:
        if (this.l >= 2) goto L7;
        return true;
    }

    @Override // com.yy.game.gamemodule.argame.p
    public void Sx(@NotNull com.yy.hiyo.share.base.a r10) {
        Intrinsics.checkNotNullParameter(r10, "baseShareChannel");
        int r0 = r10.b();
        String r1 = null;
        if (r0 == 0) goto L36;
        if (r0 == 14) goto L28;
        if (r0 == 15) goto L21;
        if (RO() == true) goto L12;
        this.m = r10;
        return;
    L12:
        this.m = null;
        ShareParam r2 = this.f;
        if (r2 == null) goto L47;
        String r7 = UO(r2.getWebUrl(), "*");
        String r3 = aP(r2.getWebUrl(), "*");
        if (TextUtils.isEmpty(r3) == true) goto L48;
        String r4 = r3 + SO(r10.b());
        long r5 = System.currentTimeMillis();
        GameVideoShareWindow r6 = this.b;
        if (r6 == null) goto L19;
        r6.Oc();
    L19:
        ShortUrlUtil.getShortUrl(r4, new d(this, r5, r7, r10));
        return;
    L48:
        return;
    L47:
        return;
    L21:
        if (RO() == true) goto L24;
        this.m = r10;
        return;
    L24:
        this.m = null;
        pP();
        CEventReportService r8 = CEventReportService.a;
        ShareParam r9 = this.f;
        if (r9 != null) goto L33;
    L34:
        r8.l(true, r1, ShareChannelIdDef.c(r10.b()));
        return;
    L33:
        r1 = r9.getGameId();
        goto L34
    L28:
        if (RO() == true) goto L31;
        this.m = r10;
        return;
    L31:
        this.m = null;
        jP();
        r8 = CEventReportService.a;
        r9 = this.f;
        if (r9 == null) goto L34;
    L36:
        if (this.o == true) goto L51;
        xP();
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20045485").p("function_id", "share_others_pop_show");
        ShareParam r12 = this.f;
        if (r12 == null) goto L40;
        String r13 = r12.getGameId();
    L41:
        com.yy.yylite.commonbase.hiido.a r14 = r11.p("gid", r13);
        ShareParam r15 = this.f;
        if (r15 == null) goto L44;
        String r16 = Integer.valueOf(r15.getInnerMode()).toString();
    L45:
        com.yy.yylite.commonbase.hiido.i.O(r14.p("source", r16));
        this.m = null;
        return;
    L44:
        r16 = null;
        goto L45
    L40:
        r13 = null;
        goto L41
    }

    public final void bP() {
        this.o = false;
        com.yy.base.taskexecutor.u.Y(this.p);
        GameVideoShareWindow r0 = this.b;
        if (r0 == null) goto L5;
        r0.hideLoading();
    L5:
        this.n = 1;
    }

    @Override // com.yy.game.gamemodule.argame.p
    public void closeWindow(boolean r4) {
        lP();
        kP();
        this.mWindowMgr.p(true, this.b);
        String r0 = null;
        this.b = null;
        if (r4 == false) goto L9;
        StringBuilder r5 = new StringBuilder();
        ShareParam r1 = this.f;
        if (r1 == null) goto L7;
        r0 = r1.getInnerJumpLink();
    L7:
        r5.append(r0);
        r5.append("&openGameSource=21");
        String r6 = r5.toString();
        ((i0) getServiceManager().U(i0.class)).nO(r6);
        return;
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@Nullable Message r5) {
        ShareParam r0 = null;
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.what);
    L6:
        int r2 = com.yy.hiyo.game.framework.msg.a.k;
        if (r1 != null) goto L10;
    L15:
        int r3 = com.yy.hiyo.share.base.m.a;
        if (r1 != null) goto L19;
    L22:
        return super.handleMessageSync(r5);
    L19:
        if (r1.intValue() != r3) goto L22;
        closeWindow(false);
        goto L22
    L10:
        if (r1.intValue() != r2) goto L15;
        Object r4 = r5.obj;
        if ((r4 instanceof ShareParam) == false) goto L14;
        r0 = (ShareParam) r4;
    L14:
        this.f = r0;
        i9();
        YO();
        goto L22
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.game.gamemodule.argame.p
    @Nullable
    public ShareParam kA() {
        return this.f;
    }

    public final synchronized void kP() {
        monitor-enter(this);
        VideoExportPresent r0 = this.d;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        if (r0 == null) goto L7;
        r0.k();     // Catch: Throwable -> L10
    L7:
        this.d = null;     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void lP() {
        monitor-enter(this);
        v r0 = this.c;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        if (r0 == null) goto L7;
        r0.k();     // Catch: Throwable -> L10
    L7:
        this.c = null;     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        super.notify(r3);
        if (r3.a != com.yy.framework.core.e.e) goto L18;
        Object r4 = r3.b;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r4).booleanValue() == true) goto L19;
        v r5 = this.c;
        if (r5 == null) goto L11;
        androidx.lifecycle.t<Boolean> r6 = r5.n();
        if (r6 == null) goto L11;
        Boolean r7 = r6.f();
    L13:
        if (com.yy.appbase.extension.a.a(r7) == false) goto L20;
        v r8 = this.c;
        if (r8 == null) goto L21;
        r8.f();
        return;
    L21:
        return;
    L20:
        return;
    L11:
        r7 = null;
        goto L13
    L19:
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        closeWindow(true);
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        lP();
        kP();
        mP();
        bP();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r1) {
        super.onWindowHidden(r1);
        v r2 = this.c;
        if (r2 == null) goto L7;
        androidx.lifecycle.t<Boolean> r3 = r2.n();
        if (r3 == null) goto L7;
        Boolean r4 = r3.f();
    L9:
        if (com.yy.appbase.extension.a.a(r4) == false) goto L14;
        v r5 = this.c;
        if (r5 == null) goto L15;
        r5.f();
        return;
    L15:
        return;
    L14:
        return;
    L7:
        r4 = null;
        goto L9
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        sP(false);
    }

    @Override // com.yy.game.gamemodule.argame.p
    public void p1() {
    }

    public final void wP() {
        if (this.o == false) goto L5;
        return;
    L5:
        this.o = true;
        com.yy.base.taskexecutor.u.Y(this.p);
        this.p.run();
    }
}
