package com.yy.hiyo.record.common.component;

import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.record.data.MusicInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class j0 extends com.yy.hiyo.record.common.component.a {

    @NotNull
    public static final a n = null;

    @Nullable
    private ProgressBar k;

    @Nullable
    private YYTextView l;

    @Nullable
    private YYView m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        n = new a(null);
    }

    public j0() {
    }

    public static /* synthetic */ void A(j0 r0, MusicInfo r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void B(j0 r0, int r1) {
        G(r0, r1);
    }

    private final String C(int r3) {
        if (r3 >= 10) goto L6;
        StringBuilder r0 = new StringBuilder();
        r0.append('0');
        r0.append(r3);
        return r0.toString();
    L6:
        return String.valueOf(r3);
    }

    private final String D(int r3) {
        return C(r3 / 60) + ':' + C(r3 % 60);
    }

    private static final void F(j0 r10, MusicInfo r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        if (r11 != null) goto L5;
        return;
    L5:
        if (r10.e() != 8) goto L12;
        long r2 = 1000;
        long r0 = r11.getClipInfo().clipTotalTime / r2;
        ProgressBar r1 = r10.k;
        Intrinsics.e(r1);
        if (r0 <= 4) goto L9;
        r1.setMax((int) (r11.getClipInfo().clipTotalTime / r2));
        com.yy.hiyo.record.model.a r12 = com.yy.hiyo.record.model.a.a;
        ProgressBar r3 = r10.k;
        Intrinsics.e(r3);
        r12.k(r3.getMax());
        StringBuilder r13 = new StringBuilder();
        r13.append("adjust max ");
        ProgressBar r14 = r10.k;
        Intrinsics.e(r14);
        r13.append(r14.getMax());
        com.yy.base.logger.m.l("RecordProgressComponent", r13.toString(), new Object[0]);
        return;
    L9:
        r1.setMax(Math.min((int) r11.getDurationInSec(), 600));
        com.yy.hiyo.record.model.a r15 = com.yy.hiyo.record.model.a.a;
        ProgressBar r4 = r10.k;
        Intrinsics.e(r4);
        r15.k(r4.getMax());
        StringBuilder r16 = new StringBuilder();
        r16.append("adjust max ");
        ProgressBar r17 = r10.k;
        Intrinsics.e(r17);
        r16.append(r17.getMax());
        com.yy.base.logger.m.l("RecordProgressComponent", r16.toString(), new Object[0]);
        return;
    }

    private static final void G(j0 r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ProgressBar r0 = r1.k;
        Intrinsics.e(r0);
        r0.setProgress(r2);
        YYTextView r3 = r1.l;
        Intrinsics.e(r3);
        r3.setText(r1.D(r2));
    }

    @Nullable
    public final ProgressBar E() {
        return this.k;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void N9() {
        ProgressBar r0 = this.k;
        Intrinsics.e(r0);
        r0.setVisibility(4);
        YYTextView r1 = this.l;
        Intrinsics.e(r1);
        r1.setVisibility(4);
        YYView r2 = this.m;
        Intrinsics.e(r2);
        r2.setVisibility(4);
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void b(long r5) {
        ProgressBar r0 = this.k;
        Intrinsics.e(r0);
        r0.setVisibility(4);
        YYTextView r1 = this.l;
        Intrinsics.e(r1);
        r1.setVisibility(4);
        YYView r2 = this.m;
        Intrinsics.e(r2);
        r2.setVisibility(4);
        if (r5 == 8) goto L15;
        com.yy.hiyo.record.model.a r6 = com.yy.hiyo.record.model.a.a;
        int r7 = r6.a();
        if (4 <= r7) goto L7;
    L9:
        boolean r8 = false;
    L10:
        if (r8 == false) goto L12;
        ProgressBar r9 = this.k;
        Intrinsics.e(r9);
        r9.setMax(r6.a());
    L13:
        StringBuilder r10 = new StringBuilder();
        r10.append("adjust max ");
        ProgressBar r11 = this.k;
        Intrinsics.e(r11);
        r10.append(r11.getMax());
        com.yy.base.logger.m.l("RecordProgressComponent", r10.toString(), new Object[0]);
        return;
    L12:
        ProgressBar r12 = this.k;
        Intrinsics.e(r12);
        r12.setMax(60);
        ProgressBar r13 = this.k;
        Intrinsics.e(r13);
        r6.k(r13.getMax());
        goto L13
    L7:
        if (r7 >= 600) goto L9;
        r8 = true;
        goto L10
    }

    @Override // com.yy.hiyo.record.common.component.a
    @NotNull
    public String f() {
        return "RecordProgressComponent";
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void o() {
        ViewGroup r0 = h();
        Intrinsics.e(r0);
        this.k = (ProgressBar) r0.findViewById(R.id.mRecordVideoProgress);
        ViewGroup r1 = h();
        Intrinsics.e(r1);
        this.l = (YYTextView) r1.findViewById(R.id.mRecordVideoTime);
        ViewGroup r2 = h();
        Intrinsics.e(r2);
        this.m = (YYView) r2.findViewById(R.id.mRecordRedDot);
        ProgressBar r3 = this.k;
        Intrinsics.e(r3);
        r3.setMax(com.yy.hiyo.record.model.a.a.a());
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void p() {
        l r0 = k();
        Intrinsics.e(r0);
        com.yy.appbase.safelivedata.a<MusicInfo> r1 = r0.getSelectMusicLiveData();
        com.yy.hiyo.mvp.base.h r2 = i();
        Intrinsics.e(r2);
        r1.j(r2, new i0(this));
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void t() {
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void u() {
        ProgressBar r0 = this.k;
        Intrinsics.e(r0);
        r0.setVisibility(4);
        YYTextView r1 = this.l;
        Intrinsics.e(r1);
        r1.setVisibility(4);
        YYView r2 = this.m;
        Intrinsics.e(r2);
        r2.setVisibility(4);
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void x(final int r2) {
        com.yy.base.taskexecutor.u.W(new h0(this, r2));
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void ya() {
        ProgressBar r0 = this.k;
        Intrinsics.e(r0);
        r0.setVisibility(0);
        ProgressBar r1 = this.k;
        Intrinsics.e(r1);
        r1.setProgress(0);
        YYTextView r2 = this.l;
        Intrinsics.e(r2);
        r2.setVisibility(0);
        YYTextView r3 = this.l;
        Intrinsics.e(r3);
        r3.setText("00:00");
        YYView r4 = this.m;
        Intrinsics.e(r4);
        r4.setVisibility(0);
    }
}
