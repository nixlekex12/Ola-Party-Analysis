package com.yy.hiyo.channel.component.bigface;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.bigface.base.data.BigFaceModuleData;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import net.ihago.room.api.bigemoji.ETabType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FaceRedDotViewModel extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private static final a l = null;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Pair<Boolean, List<BigFaceTabInfoBean>>> h;
    private int i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ FaceRedDotViewModel a;

        public b(FaceRedDotViewModel r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FaceRedDotViewModel r0 = this.a;
            FaceRedDotViewModel.kf(r0, FaceRedDotViewModel.lf(r0).a().getMBigFaceTabInfo(), true);
        }
    }

    static {
        l = new a(null);
    }

    public FaceRedDotViewModel() {
        this.h = new com.yy.appbase.safelivedata.a();
        this.j = kotlin.k.b(FaceRedDotViewModel$faceService$2.INSTANCE);
        this.k = kotlin.k.b(new FaceRedDotViewModel$binder$2(this));
    }

    public static /* synthetic */ void jf(FaceRedDotViewModel r0) {
        tf(r0);
    }

    public static final /* synthetic */ void kf(FaceRedDotViewModel r0, List r1, boolean r2) {
        r0.mf(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.bigface.b lf(FaceRedDotViewModel r0) {
        return r0.pf();
    }

    private final void mf(List<BigFaceTabInfoBean> r12, boolean r13) {
        com.yy.base.logger.m.l("FaceRedDotViewModel", "checkNewFace", new Object[0]);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r12.iterator();
    L6:
        boolean r4 = true;
        if (r2.hasNext() == false) goto L16;
        Object r3 = r2.next();
        BigFaceTabInfoBean r5 = (BigFaceTabInfoBean) r3;
        if (com.yy.hiyo.channel.cbase.e.b.getLong(rf(r5.getTabId()), 0) < CommonExtensionsKt.p(Long.valueOf(r5.getRedPointVersion()))) goto L11;
    L13:
        r4 = false;
    L14:
        if (r4 == false) goto L6;
        r1.add(r3);
        goto L6
    L11:
        if (r5.getTabType() == ETabType.ETabTheme.getValue()) goto L13;
    L16:
        Pair<Boolean, List<BigFaceTabInfoBean>> r6 = this.h.f();
        if (r6 == null) goto L23;
        List<BigFaceTabInfoBean> r7 = r6.getSecond();
        if (r7 == null) goto L23;
        BigFaceTabInfoBean r8 = (BigFaceTabInfoBean) kotlin.collections.r.k0(r7, 0);
        if (r8 == null) goto L23;
        long r9 = r8.getTabId();
    L24:
        int r10 = ((com.yy.hiyo.channel.service.themeroom.e) getChannel().c3(com.yy.hiyo.channel.service.themeroom.e.class)).fi();
        String r11 = null;
        if (r10 <= 0) goto L62;
        if (r13 == false) goto L30;
        if (r13 == false) goto L62;
        if (this.i == r10) goto L62;
    L30:
        Iterator<T> r14 = r12.iterator();
    L32:
        if (r14.hasNext() == false) goto L43;
        Object r15 = r14.next();
        BigFaceTabInfoBean r16 = (BigFaceTabInfoBean) r15;
        if (r16.getTabType() == ETabType.ETabTheme.getValue()) goto L36;
    L40:
        boolean r17 = false;
    L41:
        if (r17 == false) goto L32;
    L44:
        BigFaceTabInfoBean r18 = (BigFaceTabInfoBean) r15;
        if (r18 != null) goto L47;
    L64:
        this.h.n(new Pair(Boolean.valueOf(true ^ r1.isEmpty()), r1));
        BigFaceTabInfoBean r19 = (BigFaceTabInfoBean) kotlin.collections.r.k0(r1, 0);
        BottomPresenter r110 = (BottomPresenter) getPresenter(BottomPresenter.class);
        if (r19 == null) goto L67;
        r11 = r19.getIconUrl();
    L67:
        if (r11 != null) goto L69;
        r11 = "";
    L69:
        r110.Hi(r11);
        if (r19 != null) goto L72;
        return;
    L72:
        if (r9 == r19.getTabId()) goto L86;
        com.yy.yylite.commonbase.hiido.a r111 = com.yy.yylite.commonbase.hiido.a.o().d("60089482").p("function_id", "bigface_pannel_newenter_show").p("tab_id", String.valueOf(r19.getTabId()));
        Intrinsics.checkNotNullExpressionValue(r111, "obtain().eventId(\"600894…(\"tab_id\", \"${it.tabId}\")");
        com.yy.appbase.extensions.e.b(r111);
        return;
    L86:
        return;
    L47:
        if (r1.contains(r18) == false) goto L55;
        if (e0.n(r1) == false) goto L51;
        ArrayList r112 = r1;
    L52:
        if (r112 == null) goto L55;
        r112.remove(r18);
        goto L55
    L51:
        r112 = null;
    L55:
        if (e0.n(r1) == false) goto L57;
        ArrayList r113 = r1;
    L58:
        if (r113 == null) goto L60;
        r113.add(0, r18);
    L60:
        if (r13 == false) goto L64;
        this.i = r10;
        goto L64
    L57:
        r113 = null;
        goto L58
    L36:
        if (r16.getThemeId() != r10) goto L40;
        if (r16.isOffline() == true) goto L40;
        r17 = true;
        goto L41
    L43:
        r15 = null;
    L62:
        if (r10 != 0) goto L64;
        this.i = 0;
    L23:
        r9 = -1;
        goto L24
    }

    private final com.yy.base.event.kvo.helper.a nf() {
        return (com.yy.base.event.kvo.helper.a) this.k.getValue();
    }

    private final com.yy.hiyo.bigface.b pf() {
        return (com.yy.hiyo.bigface.b) this.j.getValue();
    }

    private final String rf(long r3) {
        return "big_face_version_" + r3 + '_' + com.yy.appbase.account.b.n();
    }

    private static final void tf(FaceRedDotViewModel r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.nf().d(r1.pf().a());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        if (r4 == true) goto L6;
        com.yy.base.taskexecutor.u.X(com.yy.hiyo.mvp.base.callback.n.f(this, new n(this)), 2000);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        nf().a();
        this.i = 0;
    }

    @KvoMethodAnnotation(name = "bigface_tab_list", sourceClass = BigFaceModuleData.class)
    public final void onFaceTabChanged(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        com.yy.base.logger.m.l("FaceRedDotViewModel", "onFaceTabChanged", new Object[0]);
        List<BigFaceTabInfoBean> r6 = (List) r5.o();
        if (r6 == null) goto L6;
        mf(r6, false);
        return;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<Pair<Boolean, List<BigFaceTabInfoBean>>> qf() {
        return this.h;
    }

    public final void sf(@NotNull BigFaceTabInfoBean r5) {
        Intrinsics.checkNotNullParameter(r5, "tab");
        com.yy.base.logger.m.l("FaceRedDotViewModel", "onBigFaceTabShowed " + r5, new Object[0]);
        com.yy.hiyo.channel.cbase.e.b.putLong(rf(r5.getTabId()), CommonExtensionsKt.p(Long.valueOf(r5.getRedPointVersion()))).commit();
        com.yy.base.taskexecutor.u.X(new b(this), 0);
    }
}
