package com.yy.im.module.room.refactor.viewmodel;

import com.duowan.hiyo.soloshow.base.SoloPageData;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.soloshow.EnterShowType;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.im.chatim.IMViewModel;
import com.yy.im.chatim.ui.MsgWindow;
import com.yy.im.chatim.ui.VirtualGameContainer;
import com.yy.im.ui.widget.ImSoloShowSettingPanel;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImSoloShowVM extends IMViewModel {

    @NotNull
    public static final a n = null;

    @Nullable
    private VirtualGameContainer f;

    @NotNull
    private final kotlin.j g;

    @Nullable
    private ImSoloShowSettingPanel h;
    private boolean i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final com.yy.base.event.kvo.helper.a k;

    @NotNull
    private final com.duowan.hiyo.soloshow.base.a l;

    @NotNull
    private final kotlin.j m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.duowan.hiyo.soloshow.base.a {
        final /* synthetic */ ImSoloShowVM a;

        b(ImSoloShowVM r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.soloshow.base.a
        public void a(@NotNull com.duowan.hiyo.soloshow.base.b r5) {
            Intrinsics.checkNotNullParameter(r5, "status");
            if (r5.b() != 0) goto L15;
            if (Intrinsics.c(r5.a(), "ImSoloShowVM") == false) goto L15;
            VirtualGameContainer r0 = this.a.m819if();
            if (r0 == null) goto L9;
            r0.setIntercept(false);
        L9:
            MsgWindow r1 = this.a.getMvpContext().m();
            if (r1 == null) goto L13;
            r1.setSoftInputMode(48);
        L13:
            com.yy.base.logger.m.l("ImSoloShowVM", "onNotify start play", new Object[0]);
        L15:
            if (r5.b() == 1) goto L17;
            return;
        L17:
            if (Intrinsics.c(r5.a(), "ImSoloShowVM") == false) goto L28;
            VirtualGameContainer r6 = this.a.m819if();
            if (r6 == null) goto L21;
            r6.setIntercept(true);
        L21:
            MsgWindow r7 = this.a.getMvpContext().m();
            if (r7 == null) goto L25;
            r7.setSoftInputMode(16);
        L25:
            com.yy.base.logger.m.l("ImSoloShowVM", "onNotify finish play", new Object[0]);
            ImSoloShowVM.cf(this.a, null);
            return;
        }
    }

    static {
        n = new a(null);
    }

    public ImSoloShowVM() {
        this.g = kotlin.k.b(ImSoloShowVM$soloService$2.INSTANCE);
        this.j = kotlin.k.b(new ImSoloShowVM$mGameSessionId$2(this));
        this.k = new com.yy.base.event.kvo.helper.a(this);
        this.l = new b(this);
        this.m = kotlin.k.b(ImSoloShowVM$deviceMap$2.INSTANCE);
    }

    public static /* synthetic */ void bf(ImSoloShowVM r0, com.duowan.hiyo.soloshow.base.c r1) {
        hf(r0, r1);
    }

    public static final /* synthetic */ void cf(ImSoloShowVM r0, com.duowan.hiyo.soloshow.base.c r1) {
        r0.gf(r1);
    }

    public static final /* synthetic */ String df(ImSoloShowVM r0) {
        return r0.kf();
    }

    private final void ef() {
        com.yy.yylite.commonbase.hiido.i.J("soloshow/im", 0, "1", jf());
    }

    private final void gf(final com.duowan.hiyo.soloshow.base.c r4) {
        com.yy.base.logger.m.l("ImSoloShowVM", "exitSoloShow mIsInGame:" + this.i, new Object[0]);
        mf().kz(lf(), new n0(this, r4));
        mf().U0(lf());
    }

    private static final void hf(ImSoloShowVM r2, com.duowan.hiyo.soloshow.base.c r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.i = false;
        VirtualGameContainer r0 = r2.f;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        if (r3 == null) goto L8;
        r3.a();
    L8:
        r2.ef();
    }

    private final Map<String, String> jf() {
        return (Map) this.m.getValue();
    }

    private final String kf() {
        return "ImSoloShowVM" + System.currentTimeMillis();
    }

    private final String lf() {
        return (String) this.j.getValue();
    }

    private final com.duowan.hiyo.soloshow.base.e mf() {
        return (com.duowan.hiyo.soloshow.base.e) this.g.getValue();
    }

    private final void nf() {
        mf().j0(lf(), this.l);
        mf().y2(lf(), EnterShowType.IM, getMvpContext().I().Ye(), "ImSoloShowVM");
    }

    public final void ff(@Nullable com.duowan.hiyo.soloshow.base.c r1) {
    }

    @Nullable
    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final VirtualGameContainer m819if() {
        return this.f;
    }

    @KvoMethodAnnotation(name = "kvo_solo_page_load_game_completed", sourceClass = SoloPageData.class)
    public final void loadGameCompleted(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (mf().l1(lf()).getLoadGameCompleted() == false) goto L6;
        nf();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.framework.core.ui.dialog.frame.h r0 = getMvpContext().M();
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.h = null;
        this.i = false;
        this.f = null;
        this.k.a();
    }

    public final void pf(@Nullable VirtualGameContainer r1) {
    }

    public final void qf() {
        if (this.h == null) goto L5;
    L7:
        ImSoloShowSettingPanel r0 = this.h;
        if (r0 == null) goto L11;
        r0.m(getMvpContext().M());
        return;
    L11:
        return;
    L5:
        if (getMvpContext().I().pf() == null) goto L7;
        UserInfoKS r1 = getMvpContext().I().pf();
        Intrinsics.e(r1);
        this.h = new ImSoloShowSettingPanel(r1, getMvpContext());
        goto L7
    }
}
