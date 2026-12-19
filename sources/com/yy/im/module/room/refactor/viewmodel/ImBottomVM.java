package com.yy.im.module.room.refactor.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.squareup.wire.internal.Internal;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ja;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.base.MsgContentCreator;
import com.yy.hiyo.voice.base.offlinevoice.VoiceScene;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import com.yy.im.module.room.InteractiveEmojiViewManager;
import ikxd.msg.MsgInnerType;
import ikxd.msg.MsgType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.bigemoji.EmojiCase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImBottomVM extends IMViewModel {
    private int f;

    @Nullable
    private com.yy.im.module.room.sticker.e g;

    @Nullable
    private YYTextView h;
    private long i;
    private int j;

    @Nullable
    private ImMessageDBBean k;
    private int l;

    @Nullable
    private com.yy.im.model.a m;
    private boolean n;

    @NotNull
    private final c o;

    @NotNull
    private final kotlin.j p;

    public static final class a implements com.yy.hiyo.channel.base.callback.bigface.a {
        a() {
        }

        @Override // com.yy.hiyo.channel.base.callback.bigface.a
        public boolean a(@NotNull FaceDbBean r2) {
            Intrinsics.checkNotNullParameter(r2, "faceBean");
            if (com.yy.base.utils.r.f(r2.getRandoms()) == true) goto L5;
        L7:
            return false;
        L5:
            if (r2.getCases() == EmojiCase.EMOJI_CASE_VIDEO_ROOM.getValue()) goto L7;
            return true;
        }
    }

    public static final class b implements com.yy.im.chatim.d {
        final /* synthetic */ ImBottomVM a;

        b(ImBottomVM r1) {
            this.a = r1;
        }

        @Override // com.yy.im.chatim.d
        public void a(@NotNull List<com.yy.hiyo.im.base.data.c> r1, @NotNull com.yy.hiyo.im.base.data.c r2) {
            com.yy.im.chatim.d.a.a(this, r1, r2);
        }

        @Override // com.yy.im.chatim.d
        public void b(@NotNull List<com.yy.hiyo.im.base.data.c> r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "imList");
            ImBottomVM.hf(this.a, r2, r3);
        }
    }

    public static final class c implements com.yy.appbase.service.callback.m {
        final /* synthetic */ ImBottomVM a;

        c(ImBottomVM r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(@Nullable String r17) {
            if (CommonExtensionsKt.k(r17) == false) goto L6;
            this.a.getMvpContext().A().Of(r17, "", r17 + System.currentTimeMillis(), this.a.Ye(), null, "", CrashConfig.DEFAULT_MAX_NO_OF_LINES, CrashConfig.DEFAULT_MAX_NO_OF_LINES, 0, null, 0, 0);
            return;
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

    public static final class d implements com.yy.hiyo.voice.base.offlinevoice.d {
        final /* synthetic */ ImBottomVM a;
        final /* synthetic */ Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> b;
        final /* synthetic */ com.yy.hiyo.voice.base.offlinevoice.c c;
        final /* synthetic */ long d;

        public static final class a implements com.yy.hiyo.im.base.d<com.yy.hiyo.im.base.s> {
            final /* synthetic */ com.yy.hiyo.voice.base.offlinevoice.c a;
            final /* synthetic */ ImBottomVM b;

            a(com.yy.hiyo.voice.base.offlinevoice.c r1, ImBottomVM r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.im.base.d
            public void a(long r1, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r3, "reason");
                com.yy.hiyo.voice.base.offlinevoice.c r2 = this.a;
                if (r2 == null) goto L6;
                r2.a();
                return;
            }

            @Override // com.yy.hiyo.im.base.d
            public /* bridge */ /* synthetic */ void b(com.yy.hiyo.im.base.s r1) {
                c(r1);
            }

            public void c(@Nullable com.yy.hiyo.im.base.s r3) {
                com.yy.hiyo.voice.base.offlinevoice.c r4 = this.a;
                if (r4 == null) goto L5;
                r4.onSuccess();
            L5:
                HiidoReportVM r5 = this.b.getMvpContext().r();
                if (this.b.getMvpContext().Q().w() == false) goto L8;
                String r1 = "discoverpeople";
            L9:
                r5.jg(2, r1);
                return;
            L8:
                r1 = null;
                goto L9
            }
        }

        d(ImBottomVM r1, Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r2, com.yy.hiyo.voice.base.offlinevoice.c r3, long r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void b(ImBottomVM r0, String r1, long r2, Pair r4, com.yy.hiyo.voice.base.offlinevoice.c r5) {
            c(r0, r1, r2, r4, r5);
        }

        private static final void c(ImBottomVM r7, String r8, long r9, Pair r11, com.yy.hiyo.voice.base.offlinevoice.c r12) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            Intrinsics.checkNotNullParameter(r11, "$pair");
            com.yy.hiyo.im.base.m r10 = com.yy.hiyo.im.base.m.o().p(com.yy.appbase.account.b.n()).A(r7.Ye()).s(MsgType.kMsgTypeUser.getValue()).q(MsgInnerType.kMsgInnerVoice.getValue()).r(MsgContentCreator.Instance.initVoiceImMsgContent(r8, r9, r7.getMvpContext().Q().r(), r7.getMvpContext().Q().w())).o();
            ImMessageDBBean r13 = (ImMessageDBBean) r11.second;
            if (r13 == null) goto L6;
            r13.setContent(r8);
        L6:
            ImBottomVM.ff(r7, (ImMessageDBBean) r11.second);
            ((com.yy.hiyo.im.r) r7.getServiceManager().U(com.yy.hiyo.im.r.class)).wx().c(r10, (ImMessageDBBean) r11.second, new a(r12, r7));
            r7.getMvpContext().T().lf();
        }

        @Override // com.yy.hiyo.voice.base.offlinevoice.d
        public void a() {
            ImBottomVM.m811if(this.a, (ImMessageDBBean) this.b.second, 1);
        }

        @Override // com.yy.hiyo.voice.base.offlinevoice.d
        public void finish(@Nullable final String r10) {
            if (r10 != null) goto L14;
            com.yy.hiyo.voice.base.offlinevoice.c r11 = this.c;
            if (r11 == null) goto L7;
            r11.a();
        L7:
            com.yy.base.logger.m.d("IMViewModel", "sendVoiceImMsg url is Null", new Object[0]);
            return;
        L14:
            final ImBottomVM r3 = this.a;     // Catch: Exception -> L11
            final long r5 = this.d;     // Catch: Exception -> L11
            final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r7 = this.b;     // Catch: Exception -> L11
            final com.yy.hiyo.voice.base.offlinevoice.c r8 = this.c;     // Catch: Exception -> L11
            com.yy.base.taskexecutor.u.q(new m(r3, r10, r5, r7, r8));     // Catch: Exception -> L11
            return;
        L11:
            e = move-exception;
            com.yy.base.logger.m.e("IMViewModel", e);
        }

        @Override // com.yy.hiyo.voice.base.offlinevoice.d
        public void prepare() {
            ImBottomVM.ff(this.a, (ImMessageDBBean) this.b.second);
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.f, this.b.second));
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.a, this.b.second));
        }
    }

    public ImBottomVM() {
        this.l = -1;
        this.o = new c(this);
        this.p = kotlin.k.b(new ImBottomVM$mVoiceChatHandler$2(this));
    }

    private final void Df() {
        ((com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class)).xx("FTImSelectImage", this.o, 5);
    }

    private final com.yy.hiyo.voice.base.offlinevoice.d Ef(String r19, long r20, com.yy.hiyo.voice.base.offlinevoice.c r22) {
        long r7 = System.currentTimeMillis();     // Catch: Exception -> L4
        return new d(this, com.yy.hiyo.im.n.a.M(r19, r20, r7, r7, Ye(), getMvpContext().Q().r()), r22, r20);
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("IMViewModel", e);
        return null;
    }

    private final void Ff(ImMessageDBBean r8) {
        if (r8 != null) goto L5;
    L6:
        ImMessageDBBean r2 = this.k;
        if (r2 == null) goto L24;
        if (r8 == null) goto L25;
        if (r2 != null) goto L11;
    L13:
        boolean r3 = false;
    L14:
        if (r3 == false) goto L16;
        return;
    L16:
        if (TextUtils.isEmpty(r8.getReserve2()) == true) goto L27;
        this.k = r8;     // Catch: Exception -> L19
        InteractiveEmojiViewManager.INSTANCE.showView(getMvpContext().h(), new com.yy.im.module.room.data.a(p1.N(r8.getReserve1())));     // Catch: Exception -> L19
        return;
    L19:
        e = move-exception;
        com.yy.base.logger.m.l("IMViewModel", "onQuerySuccess error=%s", new Object[]{e.toString()});
        return;
    L27:
        return;
    L11:
        if (r2.getMsgId() != r8.getMsgId()) goto L13;
        r3 = true;
        goto L14
    L25:
        return;
    L24:
        return;
    L5:
        if (this.k == null) goto L16;
        goto L6
    }

    private final void Gf() {
        com.yy.im.module.room.sticker.e r0 = new com.yy.im.module.room.sticker.e(new j(this));
        this.g = r0;
        Intrinsics.e(r0);
        boolean r1 = r0.o();
        com.yy.base.logger.m.l("IMViewModel", "showWhatsAppPageRedPointTips show: %s", new Object[]{Boolean.valueOf(r1)});
        if (r1 == false) goto L6;
        getMvpContext().y().Gf(true);
        return;
    }

    private static final void Hf(ImBottomVM r16, com.yy.im.module.room.sticker.g r17) {
        Intrinsics.checkNotNullParameter(r16, "this$0");
        Intrinsics.checkNotNullParameter(r17, "info");
        r16.getMvpContext().A().Of(r17.b, r17.c, r17.c + System.currentTimeMillis(), r16.Ye(), "", "", CrashConfig.DEFAULT_MAX_NO_OF_LINES, CrashConfig.DEFAULT_MAX_NO_OF_LINES, 0, "", 2, 12);
    }

    private final void If(List<com.yy.hiyo.im.base.data.c> r14, boolean r15) {
        if (r14.isEmpty() == false) goto L6;
        return;
    L6:
        if (getMvpContext().isDestroy() == false) goto L8;
        com.yy.base.logger.m.d("IMViewModel", "getLastMsgId", new Object[0]);
    L8:
        tf();
        this.j = 0;
        ArrayList r0 = new ArrayList();
        Iterator<com.yy.hiyo.im.base.data.c> r5 = r14.iterator();     // Catch: Exception -> L38
        ImMessageDBBean r6 = null;
    L48:
        if (r5.hasNext() == false) goto L41;
        com.yy.hiyo.im.base.data.c r7 = r5.next();     // Catch: Exception -> L36
        if (this.i <= 0) goto L29;
        ImMessageDBBean r8 = r7.a();     // Catch: Exception -> L36
        if (r8 == null) goto L18;
        Long r9 = Long.valueOf(r8.getMsgId());     // Catch: Exception -> L36
    L20:
        if (CommonExtensionsKt.p(r9) <= this.i) goto L29;
        ImMessageDBBean r10 = r7.a();     // Catch: Exception -> L36
        if (r10 != null) goto L24;
    L26:
        boolean r11 = false;
    L27:
        if (r11 == false) goto L29;
        this.j++;     // Catch: Exception -> L36
        goto L29
    L24:
        if (r10.isSendByMe() == true) goto L26;
        r11 = true;
        goto L27
    L18:
        r9 = null;
    L29:
        ImMessageDBBean r12 = r7.a();     // Catch: Exception -> L36
        if (r12 == null) goto L33;
        ImMessageDBBean r13 = kf(r12, r0);     // Catch: Exception -> L36
    L34:
        if (r13 == null) goto L48;
        r6 = r13;
        goto L48
    L33:
        r13 = null;
    L41:
        Kf(r0);
        if (r15 == false) goto L44;
        zf(r14);
    L44:
        Ff(r6);
        return;
    L36:
        Exception e = e;
    L40:
        com.yy.base.logger.m.l("IMViewModel", "onQuerySuccess error=%s", new Object[]{e.toString()});
    L38:
        e = move-exception;
        r6 = null;
        e = e;
        goto L40
    }

    private final void Jf(final ImMessageDBBean r1, int r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        r1.setStatus(r2);
        jf(r1);
        com.yy.weight.extensions.k.w(this, new ImBottomVM$updateMessage$1(r1));
    }

    private final void Kf(List<ImMessageDBBean> r2) {
        getMvpContext().A().Xf(r2);
    }

    public static /* synthetic */ void bf(ImBottomVM r0, View r1) {
        xf(r0, r1);
    }

    public static /* synthetic */ void cf(ImBottomVM r0, FaceDbBean r1) {
        rf(r0, r1);
    }

    public static /* synthetic */ void df(ImBottomVM r0, FaceDbBean r1) {
        sf(r0, r1);
    }

    public static /* synthetic */ void ef(ImBottomVM r0, com.yy.im.module.room.sticker.g r1) {
        Hf(r0, r1);
    }

    public static final /* synthetic */ void ff(ImBottomVM r0, ImMessageDBBean r1) {
        r0.jf(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.voice.base.offlinevoice.d gf(ImBottomVM r0, String r1, long r2, com.yy.hiyo.voice.base.offlinevoice.c r4) {
        return r0.Ef(r1, r2, r4);
    }

    public static final /* synthetic */ void hf(ImBottomVM r0, List r1, boolean r2) {
        r0.If(r1, r2);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public static final /* synthetic */ void m811if(ImBottomVM r0, ImMessageDBBean r1, int r2) {
        r0.Jf(r1, r2);
    }

    private final void jf(ImMessageDBBean r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L12;
        com.yy.appbase.service.o r1 = (com.yy.appbase.service.o) r0.U(com.yy.appbase.service.o.class);
        if (r1 == null) goto L13;
        com.yy.appbase.data.j r2 = r1.Pk(ImMessageDBBean.class);
        if (r2 == null) goto L14;
        r2.U(r3, true);
        return;
    L14:
        return;
    L13:
        return;
    }

    private final ImMessageDBBean kf(ImMessageDBBean r3, List<ImMessageDBBean> r4) {
        if (r3.isSendByMe() == false) goto L5;
    L11:
        return null;
    L5:
        if (r3.getMsgType() != 14) goto L11;
        if (TextUtils.isEmpty(r3.getReserve2()) == true) goto L11;
        if (p1.O(r3.getReserve2(), -1) != 0) goto L11;
        r3.setReserve2("1");
        r4.add(r3);
        return r3;
    }

    private final void qf() {
        ((com.yy.hiyo.voice.base.offlinevoice.f) getServiceManager().U(com.yy.hiyo.voice.base.offlinevoice.f.class)).E7(String.valueOf(Ye()));
        uf().destroy();
    }

    private static final void rf(final ImBottomVM r4, final FaceDbBean r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 != null) goto L5;
        return;
    L5:
        HiidoReportVM.kg(r4.getMvpContext().r(), 6, null, 2, null);
        com.yy.base.taskexecutor.u.q(new l(r4, r5));
    }

    private static final void sf(ImBottomVM r6, FaceDbBean r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r8 = com.yy.hiyo.im.n.a.g(r6.Ye(), r7.getFaceId());
        com.yy.hiyo.im.l r0 = ((com.yy.hiyo.im.r) r6.getServiceManager().U(com.yy.hiyo.im.r.class)).wx();
        Intrinsics.checkNotNullExpressionValue(r0, "getServiceManager().getS…::class.java).sendService");
        ImMessageDBBean r9 = null;
        if (r8 == null) goto L5;
        com.yy.hiyo.im.base.m r1 = (com.yy.hiyo.im.base.m) r8.first;
    L6:
        if (r8 == null) goto L8;
        r9 = (ImMessageDBBean) r8.second;
    L8:
        com.yy.hiyo.im.l.a.a(r0, r1, r9, null, 4, null);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final long tf() {
        Iterator r0 = kotlin.collections.r.D0(Internal.copyOf(getMvpContext().D().lf())).iterator();
    L4:
        if (r0.hasNext() == false) goto L16;
        com.yy.hiyo.im.base.data.c r1 = (com.yy.hiyo.im.base.data.c) r0.next();
        ImMessageDBBean r2 = r1.a();
        Long r3 = null;
        if (r2 == null) goto L8;
        Long r4 = Long.valueOf(r2.getUid());
    L10:
        if (CommonExtensionsKt.p(r4) <= 0) goto L4;
        ImMessageDBBean r5 = r1.a();
        if (r5 == null) goto L14;
        r3 = Long.valueOf(r5.getMsgId());
    L14:
        this.i = CommonExtensionsKt.p(r3);
        goto L16
    L8:
        r4 = null;
    L16:
        return this.i;
    }

    private final com.yy.hiyo.voice.base.offlinevoice.e uf() {
        return (com.yy.hiyo.voice.base.offlinevoice.e) this.p.getValue();
    }

    private static final void xf(ImBottomVM r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getMvpContext().D().Cf(false);
        r1.f = 0;
        YYTextView r3 = r1.h;
        if (r3 == null) goto L7;
        r3.setVisibility(8);
        return;
    }

    private final void zf(List<com.yy.hiyo.im.base.data.c> r6) {
        if (this.n == true) goto L25;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RISK_TIPS_CONFIG);
        if ((r0 instanceof ja) == false) goto L25;
        ja r1 = (ja) r0;
        if (r1.d() == false) goto L25;
        CharSequence r2 = r1.a();
        Intrinsics.checkNotNullExpressionValue(r2, "config.content");
        if (r2.length() <= 0) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L25;
        com.yy.im.model.a r4 = com.yy.im.module.room.utils.b.k(r1.a().toString(), Ye());
        this.m = r4;
        if (r4 == null) goto L17;
        r4.f(r1.a());
    L17:
        com.yy.im.model.a r5 = this.m;
        if (r5 == null) goto L20;
        ImMessageDBBean r7 = r5.a;
    L21:
        if (r7 == null) goto L24;
        r7.setContentType(26);
    L24:
        this.l = r6.size() - 1;
        goto L25
    L20:
        r7 = null;
        goto L21
    L11:
        r3 = false;
    L25:
        int r8 = this.l;
        if (r8 >= 0) goto L28;
        return;
    L28:
        if (this.m != null) goto L30;
        return;
    L30:
        if (r8 <= r6.size()) goto L32;
        int r9 = r6.size() - 1;
    L33:
        this.l = r9;
        com.yy.im.model.a r10 = this.m;
        Intrinsics.e(r10);
        r6.add(r9, r10);
        return;
    L32:
        r9 = this.l;
        goto L33
    }

    public final void Af(boolean r5) {
        if (getMvpContext().Q().A() == false) goto L6;
        return;
    L6:
        if (r5 == false) goto L8;
        com.yy.hiyo.voice.base.offlinevoice.e r6 = uf();
        String r2 = x0.k(R.string.tips_mic_open_can_not_record);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_mic_open_can_not_record)");
        r6.b(true, false, r2);
        return;
    L8:
        RelationInfo r7 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(Ye());
        com.yy.hiyo.voice.base.offlinevoice.e r1 = uf();
        boolean r8 = r7.isFriend();
        String r3 = x0.k(R.string.tips_friend_voice_tips);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_friend_voice_tips)");
        r1.b(true, r8, r3);
    }

    public final void Bf() {
        if (com.yy.hiyo.login.base.utils.a.a(35) == false) goto L6;
        return;
    L6:
        if (af(Ye()) == false) goto L8;
        j1.e(Xe(), x0.k(R.string.im_add_black_tips));
    L9:
        getMvpContext().r().Gf();
        return;
    L8:
        Df();
        goto L9
    }

    public final void Cf() {
        this.f = 0;
        this.j = 0;
        this.i = 0;
        YYTextView r0 = this.h;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    public final void Lf() {
        if (this.i > 0) goto L5;
        return;
    L5:
        if (this.j <= 0) goto L20;
        getMvpContext().p().Cf();
        this.f += this.j;
        YYTextView r0 = this.h;
        if (r0 == null) goto L10;
        r0.setVisibility(0);
    L10:
        YYTextView r1 = this.h;
        if (r1 == null) goto L21;
        int r2 = this.f;
        if (r2 <= 99) goto L16;
        String r3 = "99+";
    L17:
        r1.setText(r3);
        return;
    L16:
        r3 = String.valueOf(r2);
        goto L17
    L21:
        return;
    }

    @NotNull
    public final View lf() {
        return uf().d(getMvpContext().getContext(), VoiceScene.IM);
    }

    @NotNull
    public final View me(@Nullable Context r5) {
        com.yy.hiyo.channel.base.service.e r0 = (com.yy.hiyo.channel.base.service.e) getServiceManager().U(com.yy.hiyo.channel.base.service.e.class);
        Intrinsics.e(r5);
        return r0.RA(r5, "" + Ye(), new k(this), new a());
    }

    @NotNull
    public final View mf() {
        return uf().a(getMvpContext().getContext());
    }

    @NotNull
    public final View nf(boolean r3) {
        return uf().j(getMvpContext().getContext(), r3);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        InteractiveEmojiViewManager.INSTANCE.release();
        com.yy.im.module.room.sticker.e r1 = this.g;
        com.hgrouter.service.b r2 = null;
        if (r1 == null) goto L7;
        if (r1 == null) goto L6;
        r1.s();
    L6:
        this.g = null;
    L7:
        qf();
        if (ServiceManagerProxy.e() == true) goto L10;
    L12:
        com.yy.hiyo.camera.base.a r3 = (com.yy.hiyo.camera.base.a) r2;
        if (r3 == null) goto L16;
        r3.Zq();
        return;
    L16:
        return;
    L10:
        if (ServiceManagerProxy.c().b(com.yy.hiyo.camera.base.a.class) == false) goto L12;
        r2 = ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class);
        goto L12
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        yf((IMContext) r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        Gf();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        uf().stop();
    }

    public final void pf(@Nullable String r2) {
        if (r2 == null) goto L5;
        uf().f(r2);
        return;
    }

    @Nullable
    public final com.yy.im.module.room.sticker.view.e vf(@Nullable Context r2) {
        com.yy.im.module.room.sticker.e r0 = this.g;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.m(r2);
    }

    public final void wf(@Nullable YYTextView r2) {
        this.h = r2;
        if (r2 == null) goto L5;
        r2.setOnClickListener(new i(this));
    L5:
        getMvpContext().A().sf(new b(this));
    }

    public void yf(@NotNull IMContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        com.yy.hiyo.channel.base.service.e r4 = (com.yy.hiyo.channel.base.service.e) getServiceManager().U(com.yy.hiyo.channel.base.service.e.class);
        if (r4 == null) goto L6;
        r4.BL(String.valueOf(Ye()));
        return;
    }
}
