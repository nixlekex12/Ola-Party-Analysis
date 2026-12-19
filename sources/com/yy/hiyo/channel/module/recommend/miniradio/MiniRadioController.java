package com.yy.hiyo.channel.module.recommend.miniradio;

import android.content.Context;
import android.os.Message;
import android.view.KeyEvent;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.d0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.mediaservice.x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class MiniRadioController extends com.yy.framework.core.l implements com.yy.hiyo.channel.module.recommend.miniradio.a, MiniRadioModel.a {

    @NotNull
    public static final a i = null;

    @Nullable
    private MiniRadioWindow a;

    @Nullable
    private MiniRadioModel b;

    @Nullable
    private b c;
    private long d;

    @NotNull
    private final MiniRadioController$rtcAudioEventCallback$1 f;

    @NotNull
    private final Runnable g;

    @NotNull
    private final ArrayList<Long> h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.yy.hiyo.channel.module.recommend.miniradio.MiniRadioController$rtcAudioEventCallback$1] */
    public MiniRadioController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = new MiniRadioModel(this);
        this.f = new MiniRadioController$rtcAudioEventCallback$1(this);
        this.g = new c(this);
        this.h = new ArrayList();
    }

    public static final /* synthetic */ MiniRadioWindow AO(MiniRadioController r0) {
        return r0.a;
    }

    private final void BO() {
        b r1 = this.c;
        if (r1 == null) goto L13;
        String r2 = r1.a();
        if (r2 == null) goto L14;
        com.hgrouter.service.b r3 = getServiceManager().U(x.class);
        Intrinsics.checkNotNullExpressionValue(r3, "serviceManager.getServic…diaComponent::class.java)");
        com.yy.mediaservice.room.a r4 = x.a.a((x) r3, r2, false, 2, null);
        if (r4 == null) goto L9;
        r4.L();
    L9:
        com.hgrouter.service.b r0 = getServiceManager().U(x.class);
        Intrinsics.checkNotNullExpressionValue(r0, "serviceManager.getServic…diaComponent::class.java)");
        com.yy.mediaservice.room.a r5 = x.a.a((x) r0, r2, false, 2, null);
        if (r5 == null) goto L15;
        r5.exit();
        return;
    L15:
        return;
    L14:
        return;
    }

    private static final void CO(MiniRadioController r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.DO();
    }

    private final void DO() {
        v.r().d(com.yy.appbase.a.d.g, -1, -1, null);
        this.d = System.currentTimeMillis();
        b r0 = this.c;
        if (r0 == null) goto L16;
        String r1 = r0.a();
        if (r1 == null) goto L16;
        JSONObject r2 = com.yy.base.utils.json.a.e();
        r2.put("PublishAudioToGroup", true);
        com.yy.mediaservice.room.a r3 = ((x) getServiceManager().U(x.class)).SE(r1, true);
        if (r3 == null) goto L16;
        r3.c0(this.f);
        r3.setSceneId(com.yy.hiyo.voice.base.c.d);
        b r4 = this.c;
        if (r4 == null) goto L14;
        String r5 = r4.b();
        if (r5 == null) goto L14;
        byte[] r6 = r5.getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).getBytes(charset)");
        if (r6 == null) goto L14;
    L15:
        r3.K(new String(r6, kotlin.text.b.b), false, r2.toString());
    L14:
        r6 = new byte[0];
    L16:
        MiniRadioWindow r7 = this.a;
        if (r7 == null) goto L22;
        MiniRadioPage r8 = r7.getMPage();
        if (r8 == null) goto L23;
        r8.Yc(this.c);
        return;
    L23:
        return;
    }

    private final void EO() {
        if (this.c != null) goto L6;
        com.yy.base.featurelog.d.a("FTVoiceRoomMiniRadio", "mMatchedInfo=null", new Object[0]);
        return;
    L6:
        ArrayList r0 = new ArrayList();
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.short_tips_report_voice_room_violation), new d(this)));
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.tips_report_avatar), new e(this)));
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.tips_report_album), new f(this)));
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.tips_report_nickname_and_sign), new g(this)));
        this.mDialogLinkManager.v(r0, true, true);
    }

    private static final void FO(MiniRadioController r10) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(\n            …nfo(AccountUtil.getUid())");
        MiniRadioModel r2 = r10.b;
        if (r2 == null) goto L28;
        Context r3 = r10.mContext;
        com.yy.framework.core.ui.dialog.frame.h r4 = r10.mDialogLinkManager;
        b r1 = r10.c;
        if (r1 == null) goto L9;
        b.C1440b r5 = r1.c();
        if (r5 == null) goto L9;
        Long r6 = r5.f();
    L10:
        b r7 = r10.c;
        if (r7 == null) goto L13;
        String r8 = r7.a();
    L14:
        b r9 = r10.c;
        if (r9 == null) goto L19;
        b.C1440b r11 = r9.c();
        if (r11 == null) goto L19;
        String r12 = r11.d();
    L20:
        b r13 = r10.c;
        if (r13 == null) goto L25;
        b.C1440b r14 = r13.c();
        if (r14 == null) goto L25;
        String r15 = r14.a();
    L26:
        r2.g(r3, r4, r6, r8, r12, r15, r0.nick);
        return;
    L25:
        r15 = null;
    L19:
        r12 = null;
        goto L20
    L13:
        r8 = null;
    L9:
        r6 = null;
        goto L10
    }

    private static final void GO(MiniRadioController r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Message r0 = Message.obtain();
        r0.what = d0.e;
        b r4 = r3.c;
        if (r4 == null) goto L8;
        b.C1440b r5 = r4.c();
        if (r5 == null) goto L8;
        long r6 = r5.f();
        if (r6 == null) goto L8;
    L9:
        r0.obj = r6;
        r0.arg1 = 83;
        v.r().v(r0);
        return;
    L8:
        r6 = 0L;
        goto L9
    }

    private static final void HO(MiniRadioController r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Message r0 = Message.obtain();
        r0.what = d0.e;
        b r4 = r3.c;
        if (r4 == null) goto L8;
        b.C1440b r5 = r4.c();
        if (r5 == null) goto L8;
        long r6 = r5.f();
        if (r6 == null) goto L8;
    L9:
        r0.obj = r6;
        r0.arg1 = 84;
        v.r().v(r0);
        return;
    L8:
        r6 = 0L;
        goto L9
    }

    private static final void IO(MiniRadioController r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Message r0 = Message.obtain();
        r0.what = d0.d;
        b r4 = r3.c;
        if (r4 == null) goto L8;
        b.C1440b r5 = r4.c();
        if (r5 == null) goto L8;
        long r6 = r5.f();
        if (r6 == null) goto L8;
    L9:
        r0.obj = r6;
        r0.arg1 = 60002;
        v.r().v(r0);
        return;
    L8:
        r6 = 0L;
        goto L9
    }

    private final void exit() {
        BO();
        MiniRadioWindow r0 = this.a;
        if (r0 == null) goto L8;
        com.yy.framework.core.ui.f r2 = this.mWindowMgr;
        if (r2 == null) goto L7;
        r2.p(true, r0);
    L7:
        this.a = null;
    L8:
        com.yy.base.taskexecutor.u.Y(this.g);
        this.h.clear();
        this.c = null;
        long r1 = this.d;
        if (0 == r1) goto L12;
        u.a.f(r1, System.currentTimeMillis());
        this.d = 0;
        return;
    }

    private final void showWindow() {
        MiniRadioWindow r0 = this.a;
        if (r0 == null) goto L7;
        com.yy.framework.core.ui.f r1 = this.mWindowMgr;
        if (r1 == null) goto L7;
        r1.p(false, r0);
    L7:
        MiniRadioWindow r2 = new MiniRadioWindow(this.mContext, this);
        this.a = r2;
        this.mWindowMgr.r(r2, true);
    }

    public static /* synthetic */ void tO(MiniRadioController r0) {
        IO(r0);
    }

    public static /* synthetic */ void uO(MiniRadioController r0) {
        GO(r0);
    }

    public static /* synthetic */ void vO(MiniRadioController r0) {
        HO(r0);
    }

    public static /* synthetic */ void wO(MiniRadioController r0) {
        FO(r0);
    }

    public static /* synthetic */ void xO(MiniRadioController r0) {
        CO(r0);
    }

    public static final /* synthetic */ b yO(MiniRadioController r0) {
        return r0.c;
    }

    public static final /* synthetic */ ArrayList zO(MiniRadioController r0) {
        return r0.h;
    }

    @Override // com.yy.hiyo.channel.module.recommend.miniradio.a
    public void B5() {
        com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "clickReport", new Object[0]);
        EO();
    }

    @Override // com.yy.hiyo.channel.module.recommend.miniradio.a
    public void Ee() {
        com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "clickGochat", new Object[0]);
        b r0 = this.c;
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.a();
    L7:
        if (com.yy.base.utils.r.e(r2) == true) goto L25;
        BO();
        b r3 = this.c;
        if (r3 == null) goto L11;
        String r4 = r3.a();
    L12:
        EnterParam r5 = EnterParam.obtain(r4, 20, "");
        r5.entryInfo = new EntryInfo(FirstEntType.OTHER_ROOM_LIST, "6", null, 4, null);
        b r6 = this.c;
        if (r6 == null) goto L19;
        b.C1440b r7 = r6.c();
        if (r7 == null) goto L19;
        Long r8 = r7.f();
        if (r8 == null) goto L19;
        long r9 = r8.longValue();
    L20:
        r5.matchedUid = r9;
        Message r10 = Message.obtain();
        r10.what = com.yy.appbase.a.d.f;
        r10.obj = r5;
        sendMessage(r10);
        u r11 = u.a;
        b r12 = this.c;
        if (r12 == null) goto L23;
        r1 = r12.a();
    L23:
        r11.d(r1);
        exit();
        return;
    L19:
        r9 = 0;
        goto L20
    L11:
        r4 = null;
        goto L12
    L25:
        return;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.module.recommend.miniradio.MiniRadioModel.a
    public void b(long r1, @Nullable String r3) {
        ToastUtils.q(this.mContext, r3, 0);
        exit();
    }

    @Override // com.yy.hiyo.channel.module.recommend.miniradio.a
    public void clickBack() {
        com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "clickBack", new Object[0]);
        if (this.c != null) goto L5;
        u.a.g();
    L6:
        exit();
        return;
    L5:
        u.a.e();
        goto L6
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        if (r4 == false) goto L13;
        com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "message: OPEN_MINIRADIO_CHANNEL", new Object[0]);
        this.d = 0;
        MiniRadioModel r5 = this.b;
        if (r5 == null) goto L14;
        r5.e();
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (r3.what != com.yy.framework.core.d.OPEN_MINIRADIO_CHANNEL) goto L7;
        r4 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.module.recommend.miniradio.a
    public void mE() {
        com.yy.base.featurelog.d.b("FTVoiceRoomMiniRadio", "clickChange", new Object[0]);
        long r0 = this.d;
        if (0 == r0) goto L5;
        u.a.f(r0, System.currentTimeMillis());
        this.d = 0;
    L5:
        u.a.c();
        BO();
        this.h.clear();
        this.c = null;
        MiniRadioModel r1 = this.b;
        if (r1 == null) goto L9;
        r1.e();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.miniradio.MiniRadioModel.a
    public void onSuccess(@Nullable List<String> r2) {
        MiniRadioModel.a.C1439a.b(this, r2);
        if (this.a != null) goto L5;
        showWindow();
    L5:
        MiniRadioWindow r0 = this.a;
        if (r0 == null) goto L10;
        MiniRadioPage r1 = r0.getMPage();
        if (r1 == null) goto L10;
        r1.ad(r2);
    L10:
        MiniRadioModel r3 = this.b;
        if (r3 == null) goto L14;
        r3.f();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.a != r2) goto L6;
        this.a = null;
        exit();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r3, @NotNull KeyEvent r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (r3 != 4) goto L9;
        if (r4.getAction() != 1) goto L9;
        clickBack();
        return true;
    L9:
        return super.onWindowKeyEvent(r3, r4);
    }

    @Override // com.yy.hiyo.channel.module.recommend.miniradio.MiniRadioModel.a
    public void vg(@Nullable b r3, long r4) {
        MiniRadioModel.a.C1439a.a(this, r3, r4);
        this.c = r3;
        if (r4 >= 3000) goto L5;
        com.yy.base.taskexecutor.u.X(this.g, 3000 - r4);
        return;
    L5:
        DO();
    }
}
