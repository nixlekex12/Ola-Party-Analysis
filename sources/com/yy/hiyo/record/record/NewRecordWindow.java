package com.yy.hiyo.record.record;

import android.content.Context;
import android.os.Message;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.record.common.mtv.presenter.MtvPagePresenter;
import com.yy.hiyo.record.record.frame.FrameMainPresenter;
import com.yy.hiyo.record.record.frame.e;
import com.yy.hiyo.record.record.viewmodel.RecordPresenter;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NewRecordWindow extends DefaultWindow implements b.c, com.yy.appbase.room.b {

    @NotNull
    public static final a f = null;

    @NotNull
    private final h a;
    private e b;
    private FrameMainPresenter c;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public NewRecordWindow(@NotNull Context r2, @NotNull g0 r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callBacks");
        Intrinsics.checkNotNullParameter(r4, "name");
        super(r2, r3, r4);
        this.a = PageMvpContext.k.c(this);
        this.d = true;
        uc();
    }

    private final void Ac() {
        FrameMainPresenter r0 = this.c;
        if (r0 != null) goto L6;
        Intrinsics.x("mainPresenter");
        r0 = null;
    L6:
        if (r0.isDestroyed() == true) goto L8;
        m.l("NewRecordWindow", "self onPause===", new Object[0]);
        ((RecordPresenter) this.a.getPresenter(RecordPresenter.class)).onPause();
        return;
    L8:
        m.w("NewRecordWindow", "mainPresenter is null or destory", new Object[0]);
    }

    private final void Cc() {
        FrameMainPresenter r0 = this.c;
        if (r0 != null) goto L6;
        Intrinsics.x("mainPresenter");
        r0 = null;
    L6:
        if (r0.isDestroyed() == false) goto L8;
        m.w("NewRecordWindow", "mainPresenter is null or destory", new Object[0]);
        return;
    L8:
        if (this.mCurWindowShow == false) goto L10;
        m.l("NewRecordWindow", "self onResume===", new Object[0]);
        ((RecordPresenter) this.a.getPresenter(RecordPresenter.class)).onResume();
        return;
    L10:
        m.l("NewRecordWindow", " window is hidden=== not to resume", new Object[0]);
    }

    private final void wc() {
        if (com.yy.hiyo.record.model.a.a.c() == false) goto L5;
        m.l("NewRecordWindow", "begin to exitchannel", new Object[0]);
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.g;
        v.r().v(r0);
        return;
    L5:
        m.l("NewRecordWindow", "NOT begin to exitchannel", new Object[0]);
    }

    public final boolean Bc() {
        FrameMainPresenter r0 = this.c;
        FrameMainPresenter r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("mainPresenter");
        r0 = null;
    L6:
        if (r0.isDestroyed() == true) goto L15;
        m.l("NewRecordWindow", "proBackKeyEvent", new Object[0]);
        FrameMainPresenter r2 = this.c;
        if (r2 != null) goto L10;
        Intrinsics.x("mainPresenter");
    L11:
        Long r3 = r1.ef().f();
        Intrinsics.e(r3);
        if (r3.longValue() == 8) goto L14;
        return false;
    L14:
        return ((MtvPagePresenter) this.a.getPresenter(MtvPagePresenter.class)).Ye();
    L10:
        r1 = r2;
        goto L11
    L15:
        return false;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c
    public void g0(@Nullable List<String> r1) {
    }

    @NotNull
    public final h getMvpContext() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.framework.core.t
    public void notify(@NotNull y r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.NOTIFICATION);
        super.notify(r4);
        if (r4.a != com.yy.framework.core.e.e) goto L11;
        Object r5 = r4.b;
        if ((r5 instanceof Boolean) == false) goto L12;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        boolean r6 = ((Boolean) r5).booleanValue();
        m.l("NewRecordWindow", "notify N_FOREGROUND_CHANGE " + r6 + ' ', new Object[0]);
        if (r6 == false) goto L9;
        Cc();
        return;
    L9:
        Ac();
        return;
    L12:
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
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        m.l("NewRecordWindow", "window onHidden===", new Object[0]);
        Ac();
        FrameMainPresenter r1 = this.c;
        FrameMainPresenter r3 = null;
        if (r1 != null) goto L6;
        Intrinsics.x("mainPresenter");
        r1 = null;
    L6:
        if (r1.isDestroyed() == true) goto L13;
        m.l("NewRecordWindow", "notifyHidden window", new Object[0]);
        FrameMainPresenter r0 = this.c;
        if (r0 != null) goto L10;
        Intrinsics.x("mainPresenter");
    L11:
        r3.kf();
        return;
    L10:
        r3 = r0;
        goto L11
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        m.l("NewRecordWindow", "window onShown===", new Object[0]);
        if (this.d == true) goto L5;
        Cc();
    L5:
        this.d = false;
        FrameMainPresenter r1 = this.c;
        FrameMainPresenter r3 = null;
        if (r1 != null) goto L9;
        Intrinsics.x("mainPresenter");
        r1 = null;
    L9:
        if (r1.isDestroyed() == true) goto L16;
        m.l("NewRecordWindow", "notifyShowWindow", new Object[0]);
        FrameMainPresenter r0 = this.c;
        if (r0 != null) goto L13;
        Intrinsics.x("mainPresenter");
    L14:
        r3.lf();
        return;
    L13:
        r3 = r0;
        goto L14
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void setData(@NotNull Map<?, ?> r11) {
        Intrinsics.checkNotNullParameter(r11, "bundle");
        Object r0 = r11.get("extra_record_mode");
        if ((r0 instanceof Long) == false) goto L5;
        Long r1 = (Long) r0;
    L6:
        if (r1 == null) goto L8;
        long r2 = r1.longValue();
    L9:
        long r4 = r2;
        Object r3 = r11.get("extra_enable_mode");
        if ((r3 instanceof Long) == false) goto L12;
        Long r5 = (Long) r3;
    L13:
        if (r5 == null) goto L15;
        long r6 = r5.longValue();
    L16:
        long r7 = r6;
        Object r8 = r11.get("extra_album_argument");
        if ((r8 instanceof AlbumConfig) == false) goto L19;
        AlbumConfig r9 = (AlbumConfig) r8;
    L20:
        if (r9 != null) goto L22;
        r9 = AlbumConfig.getDefault();
        Intrinsics.checkNotNullExpressionValue(r9, "getDefault()");
    L22:
        AlbumConfig r10 = r9;
        Object r12 = r11.get("extra_album_onselect_callback");
        if ((r12 instanceof b.c) == false) goto L25;
        b.c r13 = (b.c) r12;
    L26:
        FrameMainPresenter r14 = this.c;
        if (r14 != null) goto L29;
        Intrinsics.x("mainPresenter");
        FrameMainPresenter r15 = null;
    L30:
        r15.m797if(r4, r7, r10, r13);
        wc();
        return;
    L29:
        r15 = r14;
        goto L30
    L25:
        r13 = null;
        goto L26
    L19:
        r9 = null;
        goto L20
    L15:
        r6 = 15;
        goto L16
    L12:
        r5 = null;
        goto L13
    L8:
        r2 = 1;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    public final void uc() {
        FrameMainPresenter r0 = (FrameMainPresenter) this.a.getPresenter(FrameMainPresenter.class);
        this.c = r0;
        e r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mainPresenter");
        r0 = null;
    L5:
        r0.jf(this);
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        e r1 = new e(r3);
        this.b = r1;
        FrameMainPresenter r4 = this.c;
        if (r4 != null) goto L8;
        Intrinsics.x("mainPresenter");
        r4 = null;
    L8:
        r1.setPresenter(r4);
        ViewGroup r5 = getBaseLayer();
        e r6 = this.b;
        if (r6 != null) goto L11;
        Intrinsics.x("mainPage");
    L12:
        r5.addView(r2);
        return;
    L11:
        r2 = r6;
        goto L12
    }

    public final void xc() {
        FrameMainPresenter r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("mainPresenter");
        r0 = null;
    L5:
        r0.cf();
    }
}
