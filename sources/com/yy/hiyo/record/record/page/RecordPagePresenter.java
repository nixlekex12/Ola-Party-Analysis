package com.yy.hiyo.record.record.page;

import android.view.ViewGroup;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.record.common.component.RecordUIComponentPresenter;
import com.yy.hiyo.record.common.component.k;
import com.yy.hiyo.record.common.effect.PhotoExpressionPresenter;
import com.yy.hiyo.record.common.effect.VideoExpressionPresenter;
import com.yy.hiyo.record.common.filter.FilterPresenter;
import com.yy.hiyo.record.common.mtv.component.x;
import com.yy.hiyo.record.common.mtv.presenter.MtvPagePresenter;
import com.yy.hiyo.record.common.music.MusicPreloadPresenter;
import com.yy.hiyo.record.record.frame.FrameMainPresenter;
import com.yy.hiyo.record.record.viewmodel.RecordPresenter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RecordPagePresenter extends BasePresenter<h> implements k {

    @NotNull
    public static final a h = null;

    @NotNull
    private final Map<String, com.yy.hiyo.record.common.component.a> a;

    @Nullable
    private ViewGroup b;
    private long c;
    private long d;
    private long f;
    private boolean g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public RecordPagePresenter() {
        this.a = new LinkedHashMap();
        this.c = 1;
        this.d = 2;
        this.f = 2;
    }

    private final void Ze() {
        if (com.yy.hiyo.record.model.a.a.f() == true) goto L6;
        m.l("RecordPagePresenter", "clearRecordEnv by mode change", new Object[0]);
        ((RecordPresenter) getPresenter(RecordPresenter.class)).mf();
        ((RecordPresenter) getPresenter(RecordPresenter.class)).Z();
        ((RecordPresenter) getPresenter(RecordPresenter.class)).ie();
        ((FilterPresenter) getPresenter(FilterPresenter.class)).pf();
        ((VideoExpressionPresenter) getPresenter(VideoExpressionPresenter.class)).tf();
        ((PhotoExpressionPresenter) getPresenter(PhotoExpressionPresenter.class)).tf();
        ((RecordUIComponentPresenter) getPresenter(RecordUIComponentPresenter.class)).getSelectMusicLiveData().n(null);
        return;
    }

    private final void ff() {
        com.yy.hiyo.record.common.component.a r0 = af("MtvMusicSelectComponent");
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.record.common.mtv.component.MtvMusicSelectComponent");
        x r1 = (x) r0;
        StatusBarManager r2 = StatusBarManager.INSTANCE;
        r2.offsetView(getMvpContext().getContext(), r1.R());
        r2.offsetView(getMvpContext().getContext(), r1.S());
    }

    public void G5(int r3) {
        com.yy.hiyo.record.common.component.a r0 = this.a.get("TopFunctionComponent");
        if (r0 == null) goto L6;
        r0.G5(r3);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void N9() {
        Iterator<T> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.hiyo.record.common.component.a) r0.next()).N9();
        goto L4
    L6:
        RecordPresenter r1 = (RecordPresenter) getPresenter(RecordPresenter.class);
        if (r1 == null) goto L9;
        r1.mf();
    L9:
        FrameMainPresenter r2 = (FrameMainPresenter) getPresenter(FrameMainPresenter.class);
        if (r2 == null) goto L14;
        r2.N9();
        return;
    }

    public void Xe(@NotNull com.yy.hiyo.record.common.component.a r3) {
        Intrinsics.checkNotNullParameter(r3, "component");
        this.a.put(r3.f(), r3);
        h r0 = getMvpContext();
        ViewGroup r1 = this.b;
        Intrinsics.e(r1);
        r3.q(r0, r1);
    }

    public void Ye(long r9) {
        m.l("RecordPagePresenter", "changeRecordMode " + r9, new Object[0]);
        if (this.g == false) goto L6;
        m.l("RecordPagePresenter", "isPreloadmusic return " + r9, new Object[0]);
        return;
    L6:
        this.d = r9;
        Iterator<T> r0 = this.a.values().iterator();
    L8:
        if (r0.hasNext() == false) goto L11;
        ((com.yy.hiyo.record.common.component.a) r0.next()).b(r9);
        goto L8
    L11:
        if (this.f != r9) goto L15;
        m.l("RecordPagePresenter", "lastMode == mode return", new Object[0]);
        return;
    L15:
        if (r9 != 8) goto L23;
        MtvPagePresenter r2 = (MtvPagePresenter) getPresenter(MtvPagePresenter.class);
        if (r2 == null) goto L20;
        r2.Xe();
    L20:
        if (this.f == 8) goto L23;
        Ze();
    L23:
        if (r9 != 4) goto L30;
        MusicPreloadPresenter r5 = (MusicPreloadPresenter) getPresenter(MusicPreloadPresenter.class);
        if (r5 == null) goto L28;
        r5.Ye();
    L28:
        if (this.f == 4) goto L30;
        Ze();
    L30:
        if (r9 != 4) goto L32;
    L33:
        RecordUIComponentPresenter r3 = (RecordUIComponentPresenter) getPresenter(RecordUIComponentPresenter.class);
        if (r3 == null) goto L37;
        r3.l4();
    L37:
        if (this.f != 8) goto L39;
        Ze();
    L39:
        this.f = r9;
        return;
    L32:
        if (r9 != 2) goto L37;
        goto L33
    }

    @Nullable
    public com.yy.hiyo.record.common.component.a af(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "hashcode");
        return this.a.get(r2);
    }

    @NotNull
    public Map<String, com.yy.hiyo.record.common.component.a> bf() {
        return this.a;
    }

    public long cf() {
        return this.d;
    }

    public long df() {
        return this.c;
    }

    public final boolean ef() {
        return this.g;
    }

    public void gf() {
        this.g = false;
        m.l("RecordPagePresenter", "onBgmLoadEnd", new Object[0]);
        Iterator<T> r1 = this.a.values().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((com.yy.hiyo.record.common.component.a) r1.next()).r();
        goto L4
    L6:
        FrameMainPresenter r2 = (FrameMainPresenter) getPresenter(FrameMainPresenter.class);
        if (r2 == null) goto L11;
        r2.hf(false);
        return;
    }

    public void hf() {
        m.l("RecordPagePresenter", "onBgmLoading", new Object[0]);
        this.g = true;
        Iterator<T> r1 = this.a.values().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((com.yy.hiyo.record.common.component.a) r1.next()).s();
        goto L4
    L6:
        FrameMainPresenter r2 = (FrameMainPresenter) getPresenter(FrameMainPresenter.class);
        if (r2 == null) goto L11;
        r2.hf(true);
        return;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public void m798if() {
        this.c = 3;
        Iterator<T> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.hiyo.record.common.component.a) r0.next()).t();
        goto L4
    L6:
        FrameMainPresenter r1 = (FrameMainPresenter) getPresenter(FrameMainPresenter.class);
        if (r1 == null) goto L11;
        r1.hf(true);
        return;
    }

    public void jf() {
        Iterator<T> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.hiyo.record.common.component.a) r0.next()).u();
        goto L4
    L6:
        FrameMainPresenter r1 = (FrameMainPresenter) getPresenter(FrameMainPresenter.class);
        if (r1 == null) goto L11;
        r1.hf(true);
        return;
    }

    public void kf() {
        this.c = 2;
        Iterator<T> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.hiyo.record.common.component.a) r0.next()).v();
        goto L4
    L6:
        FrameMainPresenter r1 = (FrameMainPresenter) getPresenter(FrameMainPresenter.class);
        if (r1 == null) goto L11;
        r1.hf(true);
        return;
    }

    public void lf() {
        this.c = 1;
        Iterator<T> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.hiyo.record.common.component.a) r0.next()).w();
        goto L4
    L6:
        FrameMainPresenter r1 = (FrameMainPresenter) getPresenter(FrameMainPresenter.class);
        if (r1 == null) goto L9;
        r1.hf(false);
    L9:
        ff();
    }

    public void mf() {
        FrameMainPresenter r0 = (FrameMainPresenter) getPresenter(FrameMainPresenter.class);
        if (r0 == null) goto L6;
        r0.N9();
        return;
    }

    public void nf() {
        N9();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.a.clear();
        this.b = null;
    }

    public void pf(int r3) {
        com.yy.hiyo.record.common.component.a r0 = this.a.get("RecordProgressComponent");
        if (r0 == null) goto L5;
        r0.x(r3);
    L5:
        com.yy.hiyo.record.common.component.a r1 = this.a.get("MtvLyricComponent");
        if (r1 == null) goto L9;
        r1.x(r3);
        return;
    }

    public void qf(@NotNull ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        this.b = r2;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void ya() {
        Iterator<T> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.hiyo.record.common.component.a) r0.next()).ya();
        goto L4
    L6:
        FrameMainPresenter r1 = (FrameMainPresenter) getPresenter(FrameMainPresenter.class);
        if (r1 == null) goto L11;
        r1.ya();
        return;
    }
}
