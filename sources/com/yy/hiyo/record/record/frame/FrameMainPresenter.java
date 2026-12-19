package com.yy.hiyo.record.record.frame;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.MimeType;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.record.common.component.k;
import com.yy.hiyo.record.common.effect.PhotoExpressionPresenter;
import com.yy.hiyo.record.common.effect.VideoExpressionPresenter;
import com.yy.hiyo.record.common.music.b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FrameMainPresenter extends BasePresenter<h> implements g, k, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c {

    @NotNull
    public static final a k = null;

    @NotNull
    private static final ArrayList<Long> l = null;

    @NotNull
    private static final ArrayList<Long> m = null;

    @NotNull
    private static final List<String> n = null;

    @Nullable
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view.h a;

    @Nullable
    private com.yy.hiyo.record.record.page.b b;

    @Nullable
    private DefaultWindow c;

    @NotNull
    private com.yy.appbase.safelivedata.a<Long> d;

    @NotNull
    private com.yy.appbase.safelivedata.a<Boolean> f;

    @NotNull
    private AlbumConfig g;

    @Nullable
    private com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c h;

    @NotNull
    private final t<ArrayList<Long>> i;

    @NotNull
    private final ArrayList<String> j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
        l = r.g(new Long[]{1L, 2L, 4L});
        m = r.g(new Long[]{1L, 2L, 4L});
        n = r.p(new String[]{x0.k(R.string.record_tab_gallery), x0.k(R.string.record_tab_photo), x0.k(R.string.record_tab_video)});
    }

    public FrameMainPresenter() {
        this.d = new com.yy.appbase.safelivedata.a();
        this.f = new com.yy.appbase.safelivedata.a();
        AlbumConfig r0 = AlbumConfig.getDefault();
        Intrinsics.checkNotNullExpressionValue(r0, "getDefault()");
        this.g = r0;
        t<ArrayList<Long>> r1 = new t();
        this.i = r1;
        this.j = new ArrayList();
        r1.q(new ArrayList(3));
    }

    public static /* synthetic */ void Xe(FrameMainPresenter r0, int r1) {
        Ze(r0, r1);
    }

    private final View Ye() {
        if (this.a != null) goto L18;
        m.l("FrameMainPresenter", "new gallayPage", new Object[0]);
        int r1 = this.g.type;
        if (r1 != 1) goto L8;
        Set<MimeType> r2 = MimeType.ofAll();
    L17:
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a r3 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.a();
        r3.f = this.g.maxCount;
        r3.a = r2;
        r3.n = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.impl.a();
        r3.k = 4;
        r3.r = Integer.MAX_VALUE;
        r3.p = true;
        Context r4 = getMvpContext().getContext();
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a r5 = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.a();
        AlbumConfig r6 = this.g;
        r5.a = r6.mMediaMode;
        r5.b = r6.styleType;
        r5.c = false;
        r5.d = this;
        r5.f = r6.videoDisable;
        r5.g = r6.groupVideoPermissionDays;
        Unit r0 = Unit.a;
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view.h r7 = new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view.h(r4, r5);
        this.a = r7;
        Intrinsics.e(r7);
        r7.setCameraClick(new f(this));
        goto L18
    L8:
        if (r1 != 6) goto L11;
        r2 = MimeType.ofExclusiveGif();
        goto L17
    L11:
        if (r1 != 5) goto L14;
        r2 = MimeType.ofImageExclusiveGif();
        goto L17
    L14:
        if (r1 != 3) goto L16;
        r2 = MimeType.ofVideo();
        goto L17
    L16:
        r2 = MimeType.ofImage();
    L18:
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view.h r8 = this.a;
        Intrinsics.e(r8);
        return r8;
    }

    private static final void Ze(FrameMainPresenter r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.d.q(Long.valueOf(r2.df()));
        com.yy.hiyo.videorecord.utils.a.a.f("video_take_click");
    }

    private final View af(int r3) {
        if (this.b != null) goto L8;
        m.l("FrameMainPresenter", "new RecordPage", new Object[0]);
        com.yy.hiyo.record.record.page.b r4 = new com.yy.hiyo.record.record.page.b(getMvpContext());
        this.b = r4;
        Intrinsics.e(r4);
        Object r0 = this.g.toolMap.get("PAGESOURCE");
        if (r0 != null) goto L7;
        r0 = "-1";
    L7:
        r4.setPageSource((String) r0);
    L8:
        com.yy.hiyo.record.record.page.b r5 = this.b;
        Intrinsics.e(r5);
        return r5;
    }

    private final long df() {
        ArrayList<Long> r0 = this.i.f();
        Intrinsics.e(r0);
        if (r0.contains(2L) == false) goto L5;
        return 2;
    L5:
        ArrayList<Long> r1 = this.i.f();
        Intrinsics.e(r1);
        if (r1.contains(4L) == false) goto L8;
        return 4;
    L8:
        ArrayList<Long> r2 = this.i.f();
        Intrinsics.e(r2);
        if (r2.contains(8L) == false) goto L11;
        return 8;
    L11:
        return 1;
    }

    @Override // com.yy.hiyo.record.record.frame.g
    @NotNull
    public com.yy.appbase.safelivedata.a<Boolean> D0() {
        return this.f;
    }

    @Override // com.yy.hiyo.record.record.frame.g
    public boolean M0(int r9) {
        Object r0 = this.g.toolMap.get("PAGESOURCE");
        if (r0 != null) goto L6;
        r0 = "-1";
    L6:
        if (Intrinsics.c((String) r0, "6") == true) goto L8;
    L22:
        return false;
    L8:
        if (this.g.videoDisable == false) goto L18;
        if (1 != r9) goto L12;
        com.yy.hiyo.videorecord.utils.b.a.b("group_video_take_click", r.r(new Pair[]{new Pair("if_enable", "2")}));
    L14:
        if (r9 == 0) goto L22;
        ToastUtils.q(getMvpContext().getContext(), x0.l(R.string.btn_group_msg_disable_video, new Object[]{Long.valueOf(this.g.groupVideoPermissionDays)}), 0);
        return true;
    L12:
        if (2 != r9) goto L14;
        com.yy.hiyo.videorecord.utils.b.a.b("group_caraoke_click", r.r(new Pair[]{new Pair("if_enable", "2")}));
        goto L14
    L18:
        if (1 != r9) goto L20;
        com.yy.hiyo.videorecord.utils.b.a.b("group_video_take_click", r.r(new Pair[]{new Pair("if_enable", "1")}));
        goto L22
    L20:
        if (2 != r9) goto L22;
        com.yy.hiyo.videorecord.utils.b.a.b("group_caraoke_click", r.r(new Pair[]{new Pair("if_enable", "1")}));
        goto L22
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void N9() {
        Long r0 = this.d.f();
        if (r0 != null) goto L6;
    L7:
        this.f.n(Boolean.FALSE);
        return;
    L6:
        if (r0.longValue() != 8) goto L7;
    }

    @Override // com.yy.hiyo.record.record.frame.g
    public void R3(int r3) {
        ArrayList<Long> r0 = this.i.f();
        Intrinsics.e(r0);
        if (r3 < r0.size()) goto L5;
        return;
    L5:
        com.yy.appbase.safelivedata.a<Long> r1 = this.d;
        ArrayList<Long> r2 = this.i.f();
        Intrinsics.e(r2);
        r1.n(r2.get(r3));
    }

    @Override // com.yy.hiyo.record.record.frame.g
    public void Rd() {
        m.l("FrameMainPresenter", "preLoadExpressData====", new Object[0]);
        PhotoExpressionPresenter r0 = (PhotoExpressionPresenter) getPresenter(PhotoExpressionPresenter.class);
        if (r0 == null) goto L5;
        r0.pf();
    L5:
        VideoExpressionPresenter r1 = (VideoExpressionPresenter) getPresenter(VideoExpressionPresenter.class);
        if (r1 == null) goto L9;
        r1.pf();
        return;
    }

    @Override // com.yy.hiyo.record.record.frame.g
    public int b3() {
        ArrayList<Long> r0 = this.i.f();
        Intrinsics.e(r0);
        return r0.size();
    }

    public final int bf() {
        Long r0 = this.d.f();
        ArrayList<Long> r1 = this.i.f();
        if (r1 == null) goto L17;
        Iterator<T> r2 = r1.iterator();
        int r3 = 0;
    L6:
        if (r2.hasNext() == false) goto L17;
        Object r4 = r2.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L10;
        r.v();
    L10:
        long r6 = ((Number) r4).longValue();
        if (r0 == null) goto L16;
        if (r6 != r0.longValue()) goto L16;
        return r3;
    L16:
        r3 = r5;
    L17:
        return 0;
    }

    public final void cf() {
        if (this.a == null) goto L8;
        m.l("FrameMainPresenter", "albumPage notifyDataSetChanged", new Object[0]);
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view.h r0 = this.a;
        if (r0 == null) goto L9;
        r0.F4();
        return;
    L9:
        return;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<Long> ef() {
        return this.d;
    }

    @NotNull
    public final t<ArrayList<Long>> ff() {
        return this.i;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c
    public void g0(@Nullable List<String> r2) {
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r0 = this.h;
        if (r0 == null) goto L6;
        r0.g0(r2);
        return;
    }

    @Nullable
    public final DefaultWindow getWindow() {
        return this.c;
    }

    @NotNull
    public final ArrayList<String> gf() {
        return this.j;
    }

    public final void hf(boolean r2) {
        this.f.n(Boolean.valueOf(r2));
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m797if(long r21, long r23, @NotNull AlbumConfig r25, @Nullable com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r26) {
        long r1 = r21;
        Intrinsics.checkNotNullParameter(r25, "albumConfig");
        m.l("FrameMainPresenter", "setData AND MODE =" + r1 + " enable=" + r23, new Object[0]);
        this.g = r25;
        this.h = r26;
        ArrayList<Long> r6 = new ArrayList(3);
        if (r1 != 8) goto L5;
        r1 = 1;
    L5:
        com.yy.hiyo.record.model.a r8 = com.yy.hiyo.record.model.a.a;
        r8.j(r25.toolMap, r1);
        if (b0.a.q() == false) goto L8;
    L23:
        Iterator<T> r5 = l.iterator();
        int r7 = 0;
        long r9 = 0;
    L25:
        if (r5.hasNext() == false) goto L37;
        Object r12 = r5.next();
        int r13 = r7 + 1;
        if (r7 >= 0) goto L29;
        r.v();
    L29:
        long r14 = ((Number) r12).longValue();
        if ((r23 & r14) != r14) goto L33;
        r6.add(Long.valueOf(r14));
        this.j.add(n.get(r7));
    L33:
        if (r14 != r1) goto L35;
        r9 = r14;
    L35:
        r7 = r13;
    L37:
        if (r9 != 0) goto L42;
        if (r1 != 8) goto L40;
        r9 = 4;
        goto L42
    L40:
        Long r4 = r6.get(0);
        Intrinsics.checkNotNullExpressionValue(r4, "{\n                modeList[0]\n            }");
        r9 = r4.longValue();
    L42:
        if (r6.isEmpty() == false) goto L45;
        r6.add(4L);
        this.j.add(x0.k(R.string.record_tab_video));
    L45:
        if (r6.contains(Long.valueOf(r9)) == true) goto L48;
        Long r2 = r6.get(0);
        Intrinsics.checkNotNullExpressionValue(r2, "modeList[0]");
        r9 = r2.longValue();
    L48:
        if (r6.size() != 1) goto L50;
        com.yy.hiyo.record.model.a.a.l(true);
    L50:
        this.d.q(Long.valueOf(r9));
        this.i.q(r6);
        return;
    L8:
        if (r8.f() == true) goto L23;
        Iterator<T> r10 = m.iterator();
        r9 = 0;
        int r15 = 0;
    L12:
        if (r10.hasNext() == false) goto L37;
        Object r16 = r10.next();
        int r17 = r15 + 1;
        if (r15 >= 0) goto L16;
        r.v();
    L16:
        long r18 = ((Number) r16).longValue();
        if ((r23 & r18) != r18) goto L20;
        r6.add(Long.valueOf(r18));
        this.j.add(n.get(r15));
    L20:
        if (r18 != r1) goto L22;
        r9 = r18;
    L22:
        r15 = r17;
        goto L12
    }

    public final void jf(@NotNull DefaultWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        this.c = r2;
    }

    public final void kf() {
        if (this.b == null) goto L6;
        m.l("FrameMainPresenter", "mainPresenter onWindowHidden", new Object[0]);
        com.yy.hiyo.record.record.page.b r0 = this.b;
        Intrinsics.e(r0);
        r0.pc(true);
        return;
    }

    public final void lf() {
        if (this.b == null) goto L6;
        m.l("FrameMainPresenter", "mainPresenter onWindowSHOWN", new Object[0]);
        com.yy.hiyo.record.record.page.b r1 = this.b;
        Intrinsics.e(r1);
        r1.pc(false);
        return;
    }

    @Override // com.yy.hiyo.record.record.frame.g
    @NotNull
    public View o2(int r6) {
        ArrayList<Long> r0 = this.i.f();
        Intrinsics.e(r0);
        Long r1 = r0.get(r6);
        if (r1 == null) goto L9;
        if (r1.longValue() != 1) goto L9;
        return Ye();
    L9:
        return af(r6);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.view.h r0 = this.a;
        if (r0 == null) goto L5;
        r0.setCameraClick(null);
    L5:
        this.a = null;
        this.c = null;
        this.b = null;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void ya() {
        this.f.n(Boolean.TRUE);
    }
}
