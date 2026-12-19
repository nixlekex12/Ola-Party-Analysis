package com.yy.hiyo.record.common.mtv.component;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.w1;
import com.yy.hiyo.record.common.mtv.lyric.widget.MTVLyricView;
import com.yy.hiyo.record.common.mtv.presenter.MtvMusiclPresenter;
import com.yy.hiyo.record.common.mtv.presenter.MtvPagePresenter;
import com.yy.hiyo.record.data.LyricClipInfo;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.record.page.RecordPagePresenter;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class g extends com.yy.hiyo.record.common.mtv.component.a {

    @NotNull
    public static final a r = null;

    @Nullable
    private ViewStub k;

    @Nullable
    private View l;

    @Nullable
    private MTVLyricView m;

    @Nullable
    private MusicInfo n;

    @Nullable
    private TextView o;

    @Nullable
    private TextView p;
    private boolean q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        r = new a(null);
    }

    public g() {
    }

    public static /* synthetic */ void A(g r0, String r1) {
        H(r0, r1);
    }

    public static /* synthetic */ void B(g r0) {
        L(r0);
    }

    public static /* synthetic */ void C(g r0, MusicInfo r1) {
        I(r0, r1);
    }

    public static /* synthetic */ void D(g r0, int r1) {
        M(r0, r1);
    }

    public static /* synthetic */ void E(g r0) {
        K(r0);
    }

    private final void F() {
        View r0 = this.l;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        r0.setVisibility(8);
        return;
    }

    private final void G() {
        com.yy.hiyo.mvp.base.h r0 = i();
        if (r0 == null) goto L5;
        MtvMusiclPresenter r1 = (MtvMusiclPresenter) r0.getPresenter(MtvMusiclPresenter.class);
    L6:
        if (r1 == null) goto L10;
        com.yy.appbase.safelivedata.a<String> r2 = r1.kf();
        if (r2 == null) goto L10;
        com.yy.hiyo.mvp.base.x.a r3 = com.yy.hiyo.mvp.base.x.c;
        View r4 = this.l;
        Intrinsics.e(r4);
        r2.j(r3.a(r4), new d(this));
    L10:
        com.yy.hiyo.record.common.component.l r5 = k();
        if (r5 == null) goto L16;
        com.yy.appbase.safelivedata.a<MusicInfo> r6 = r5.getSelectMusicLiveData();
        if (r6 == null) goto L17;
        com.yy.hiyo.mvp.base.x.a r7 = com.yy.hiyo.mvp.base.x.c;
        View r8 = this.l;
        Intrinsics.e(r8);
        r6.j(r7.a(r8), new e(this));
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void H(g r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        TextView r3 = r1.o;
        if (r3 == null) goto L6;
        r3.setText(r2);
    L6:
        com.yy.base.logger.m.l("MtvLyricComponent", "songNamne: " + r2, new Object[0]);
    }

    private static final void I(g r1, MusicInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n = r2;
        if (r2 == null) goto L6;
        r1.N(r1.m, r2);
        return;
    }

    private final void J(boolean r5) {
        ViewStub r0 = this.k;
        if (r0 == null) goto L29;
        if (this.l != null) goto L7;
        Intrinsics.e(r0);
        this.l = r0.inflate();
    L7:
        MTVLyricView r2 = null;
        if (this.o != null) goto L15;
        View r1 = this.l;
        if (r1 == null) goto L12;
        TextView r3 = (TextView) r1.findViewById(R.id.song_name);
    L13:
        this.o = r3;
        goto L15
    L12:
        r3 = null;
    L15:
        if (this.p != null) goto L22;
        View r4 = this.l;
        if (r4 == null) goto L19;
        TextView r6 = (TextView) r4.findViewById(R.id.no_lyric_text);
    L20:
        this.p = r6;
        goto L22
    L19:
        r6 = null;
    L22:
        if (this.m != null) goto L27;
        View r7 = this.l;
        if (r7 == null) goto L26;
        r2 = (MTVLyricView) r7.findViewById(R.id.lyric_view);
    L26:
        this.m = r2;
        G();
    L27:
        View r8 = this.l;
        Intrinsics.e(r8);
        r8.setVisibility(0);
    L29:
        if (r5 == false) goto L42;
        TextView r9 = this.o;
        if (r9 == null) goto L34;
        r9.setVisibility(0);
    L34:
        TextView r10 = this.p;
        if (r10 == null) goto L38;
        r10.setVisibility(8);
    L38:
        MTVLyricView r11 = this.m;
        if (r11 == null) goto L56;
        r11.setVisibility(8);
        return;
    L56:
        return;
    L42:
        TextView r12 = this.o;
        if (r12 == null) goto L46;
        r12.setVisibility(8);
    L46:
        TextView r13 = this.p;
        if (r13 == null) goto L50;
        r13.setVisibility(8);
    L50:
        MTVLyricView r14 = this.m;
        if (r14 == null) goto L57;
        r14.setVisibility(0);
        return;
    }

    private static final void K(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        MTVLyricView r2 = r1.m;
        if (r2 == null) goto L6;
        r2.mc();
        return;
    }

    private static final void L(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        MTVLyricView r2 = r1.m;
        if (r2 == null) goto L6;
        r2.stop();
        return;
    }

    private static final void M(g r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        MTVLyricView r0 = r3.m;
        if (r0 == null) goto L12;
        MusicInfo r5 = r3.n;
        if (r5 == null) goto L9;
        LyricClipInfo r6 = r5.getClipInfo();
        if (r6 == null) goto L9;
        long r1 = r6.startTime + ((long) (r4 * 1000));
    L10:
        r0.qc(r1);
        return;
    L9:
        r1 = 0;
        goto L10
    }

    private final void N(MTVLyricView r18, MusicInfo r19) {
        String r3 = null;
        String r4 = null;
        String r5 = null;
        com.yy.hiyo.record.common.component.x r6 = null;
        if (r19 == null) goto L5;
        String r7 = r19.getLocalLyric();
    L7:
        if (TextUtils.isEmpty(r7) == false) goto L31;
        if (r19 == null) goto L10;
        String r8 = r19.getSongName();
    L12:
        if (TextUtils.isEmpty(r8) == true) goto L27;
        TextView r9 = this.o;
        if (r9 == null) goto L17;
        r9.setVisibility(0);
    L17:
        TextView r10 = this.p;
        if (r10 == null) goto L21;
        r10.setVisibility(0);
    L21:
        TextView r11 = this.o;
        if (r11 == null) goto L27;
        if (r19 == null) goto L26;
        r4 = r19.getSongName();
    L26:
        r11.setText(r4);
    L27:
        if (r18 == null) goto L170;
        r18.setVisibility(8);
        return;
    L170:
        return;
    L10:
        r8 = null;
        goto L12
    L31:
        if (r19 == null) goto L33;
        String r12 = r19.getLocalLyric();
    L35:
        if (w1.j0(r12) == true) goto L63;
        if (r18 == null) goto L39;
        r18.setVisibility(8);
    L39:
        if (r19 == null) goto L42;
        r19.setLocalLyric("");
    L42:
        if (r19 == null) goto L44;
        String r1 = r19.getSongName();
    L46:
        if (TextUtils.isEmpty(r1) == true) goto L171;
        TextView r2 = this.o;
        if (r2 == null) goto L51;
        r2.setVisibility(0);
    L51:
        TextView r13 = this.p;
        if (r13 == null) goto L55;
        r13.setVisibility(0);
    L55:
        TextView r14 = this.o;
        if (r14 == null) goto L172;
        if (r19 == null) goto L60;
        r5 = r19.getSongName();
    L60:
        r14.setText(r5);
        return;
    L172:
        return;
    L171:
        return;
    L44:
        r1 = null;
        goto L46
    L63:
        if (r19 == null) goto L65;
        String r15 = r19.getLocalLyric();
    L66:
        List<com.yy.hiyo.record.data.g> r16 = com.yy.hiyo.record.data.g.e(new File(r15));
        Intrinsics.checkNotNullExpressionValue(r16, "parseLrc(File(musicInfo?.localLyric))");
        long r17 = 0;
        if (r16.isEmpty() == true) goto L135;
        if (r19 == null) goto L70;
        long r110 = r19.getDurationInSec();
    L72:
        if ((r110 * 1000) <= r16.get(r16.size() - 1).c()) goto L135;
        TextView r20 = this.o;
        if (r20 == null) goto L78;
        r20.setVisibility(8);
    L78:
        TextView r21 = this.p;
        if (r21 == null) goto L82;
        r21.setVisibility(8);
    L82:
        if (r18 == null) goto L85;
        r18.setVisibility(0);
    L85:
        if (r19 == null) goto L91;
        LyricClipInfo r22 = r19.getClipInfo();
        if (r22 == null) goto L91;
        if (r22.clipTotalTime != (-1)) goto L91;
        boolean r23 = true;
    L92:
        if (r23 == false) goto L96;
        if (r18 == null) goto L125;
    L94:
        String r24 = r19.getSongName();
    L95:
        r18.pc(r16, r24);
    L125:
        com.yy.hiyo.mvp.base.h r25 = i();
        Intrinsics.e(r25);
        if (((MtvPagePresenter) r25.getPresenter(MtvPagePresenter.class)).Ze() == true) goto L128;
        return;
    L128:
        if (this.q == true) goto L174;
        this.q = true;
        com.yy.base.logger.m.l("MtvLyricComponent", "ktvsharechannelmode", new Object[0]);
        com.yy.hiyo.mvp.base.h r26 = i();
        Intrinsics.e(r26);
        com.yy.hiyo.record.common.component.a r27 = ((RecordPagePresenter) r26.getPresenter(RecordPagePresenter.class)).af("MaskEntryComponent");
        if ((r27 instanceof com.yy.hiyo.record.common.component.x) == false) goto L132;
        r6 = (com.yy.hiyo.record.common.component.x) r27;
    L132:
        if (r6 == null) goto L175;
        r6.N();
        return;
    L175:
        return;
    L174:
        return;
    L96:
        if (r19 == null) goto L100;
        LyricClipInfo r28 = r19.getClipInfo();
        if (r28 == null) goto L100;
        Integer r29 = Integer.valueOf(r28.startLine);
    L101:
        if (r19 == null) goto L105;
        LyricClipInfo r30 = r19.getClipInfo();
        if (r30 == null) goto L105;
        Integer r31 = Integer.valueOf(r30.endLine);
    L106:
        if (r29 == null) goto L121;
        if (r31 == null) goto L121;
        ArrayList r32 = new ArrayList();
        int r33 = r29.intValue();
        int r34 = r31.intValue();
        if (r33 > r34) goto L115;
    L111:
        r32.add(r16.get(r33));
        if (r33 == r34) goto L115;
        r33 = r33 + 1;
    L115:
        if (r32.size() <= 0) goto L125;
        if (r18 == null) goto L125;
        if (r19 == null) goto L119;
        String r35 = r19.getSongName();
    L120:
        r18.pc(r32, r35);
        goto L125
    L119:
        r35 = null;
    L121:
        if (r18 == null) goto L125;
        if (r19 != null) goto L94;
        r24 = null;
    L105:
        r31 = null;
    L100:
        r29 = null;
    L91:
        r23 = false;
        goto L92
    L70:
        r110 = 0;
    L135:
        if (r19 == null) goto L139;
        r19.setLocalLyric("");
    L139:
        if ((!r16.isEmpty()) == false) goto L141;
        r17 = r16.get(r16.size() - 1).c();
    L141:
        StringBuilder r36 = new StringBuilder();
        r36.append("no lyric data, durationInSec: ");
        if (r19 == null) goto L144;
        Long r37 = Long.valueOf(r19.getDurationInSec());
    L145:
        r36.append(r37);
        r36.append(", maxLyricTime: ");
        r36.append(r17);
        com.yy.base.logger.m.l("MtvLyricComponent", r36.toString(), new Object[0]);
        if (r19 == null) goto L148;
        String r38 = r19.getSongName();
    L150:
        if (TextUtils.isEmpty(r38) == true) goto L165;
        TextView r39 = this.o;
        if (r39 == null) goto L155;
        r39.setVisibility(0);
    L155:
        TextView r40 = this.p;
        if (r40 == null) goto L159;
        r40.setVisibility(0);
    L159:
        TextView r41 = this.o;
        if (r41 == null) goto L165;
        if (r19 == null) goto L164;
        r3 = r19.getSongName();
    L164:
        r41.setText(r3);
    L165:
        if (r18 == null) goto L176;
        r18.setVisibility(8);
        return;
    L176:
        return;
    L148:
        r38 = null;
        goto L150
    L144:
        r37 = null;
        goto L145
    L65:
        r15 = null;
        goto L66
    L33:
        r12 = null;
        goto L35
    L5:
        r7 = null;
        goto L7
    }

    private final void O(boolean r1) {
        J(r1);
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void N9() {
        com.yy.base.logger.m.l("MtvLyricComponent", "onPreStopRecord", new Object[0]);
        com.yy.base.taskexecutor.u.W(new c(this));
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void b(long r4) {
        if (r4 == 8) goto L6;
        F();
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    @NotNull
    public String f() {
        return "MtvLyricComponent";
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void o() {
        ViewGroup r0 = h();
        if (r0 == null) goto L5;
        ViewStub r1 = (ViewStub) r0.findViewById(R.id.mtv_lyric_viewstub);
    L6:
        this.k = r1;
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void p() {
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void t() {
        com.yy.base.logger.m.l("MtvLyricComponent", "onPreMTVCapture", new Object[0]);
        O(false);
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void v() {
        com.yy.base.logger.m.l("MtvLyricComponent", "onPreMTVLoading", new Object[0]);
        O(true);
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void w() {
        com.yy.base.logger.m.l("MtvLyricComponent", "onPreMTVSelect", new Object[0]);
        F();
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void x(final int r6) {
        com.yy.base.logger.m.l("MtvLyricComponent", "recordTime: " + r6, new Object[0]);
        if (e() == 8) goto L5;
        return;
    L5:
        if (this.m == null) goto L9;
        com.yy.base.taskexecutor.u.W(new b(this, r6));
        return;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void ya() {
        com.yy.base.logger.m.l("MtvLyricComponent", "onPreStartRecord", new Object[0]);
        com.yy.base.taskexecutor.u.W(new f(this));
    }
}
