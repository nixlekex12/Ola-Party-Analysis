package com.yy.hiyo.record.common.component;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.base.utils.g1;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.record.page.RecordPagePresenter;
import com.yy.hiyo.record.record.viewmodel.RecordPresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class RecordUIComponentPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements l {

    @NotNull
    public static final a f = null;
    private long a;

    @NotNull
    private com.yy.appbase.safelivedata.a<MusicInfo> b;

    @NotNull
    private com.yy.appbase.safelivedata.a<Integer> c;

    @Nullable
    private SharedPreferences d;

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

    public RecordUIComponentPresenter() {
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = new com.yy.appbase.safelivedata.a();
    }

    public static /* synthetic */ void Xe(RecordUIComponentPresenter r0, boolean r1, long r2, boolean r4) {
        Ye(r0, r1, r2, r4);
    }

    private static final void Ye(RecordUIComponentPresenter r3, boolean r4, long r5, boolean r7) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (((RecordPagePresenter) r3.getPresenter(RecordPagePresenter.class)).ef() == false) goto L5;
        com.yy.base.logger.m.l("RecordUIComponentPresenter", "MUSIC IS PRELOAD AND STOP GUIDE", new Object[0]);
        return;
    L5:
        if (r4 == false) goto L7;
    L11:
        if (r7 == true) goto L16;
        r3.af().edit().putBoolean("maskpop", true).apply();
        com.yy.appbase.safelivedata.a<Integer> r6 = r3.c;
        int r8 = 2;
    L13:
        r6.n(r8);
        return;
    L16:
        return;
    L7:
        if (r5 != 4) goto L11;
        if (com.yy.hiyo.record.common.music.b0.a.p() == false) goto L11;
        r3.af().edit().putBoolean("musicpop", true).apply();
        r6 = r3.c;
        r8 = 1;
        goto L13
    }

    private final SharedPreferences af() {
        long r0 = com.yy.appbase.account.b.n();
        if (this.d != null) goto L5;
        g1 r2 = g1.a;
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        this.d = r2.e(r3, "NEWRECORD_" + r0, 0);
    L5:
        SharedPreferences r1 = this.d;
        Intrinsics.e(r1);
        return r1;
    }

    @Override // com.yy.hiyo.record.common.component.j
    public void Hd() {
        this.b.n(null);
    }

    @Override // com.yy.hiyo.record.common.component.l
    public void Ia() {
        RecordPagePresenter r0 = (RecordPagePresenter) getPresenter(RecordPagePresenter.class);
        if (r0 == null) goto L6;
        r0.ya();
        return;
    }

    @Override // com.yy.hiyo.record.common.component.l
    public void M3() {
        RecordPagePresenter r0 = (RecordPagePresenter) getPresenter(RecordPagePresenter.class);
        if (r0 == null) goto L6;
        r0.jf();
        return;
    }

    @Override // com.yy.hiyo.record.common.component.l
    @NotNull
    public com.yy.appbase.safelivedata.a<Integer> X1() {
        return this.c;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<MusicInfo> Ze() {
        return this.b;
    }

    @Override // com.yy.hiyo.record.common.component.j
    @NotNull
    public com.yy.appbase.safelivedata.a<MusicInfo> getSelectMusicLiveData() {
        return this.b;
    }

    @Override // com.yy.hiyo.record.common.component.l
    public void je() {
        RecordPresenter r0 = (RecordPresenter) getPresenter(RecordPresenter.class);
        if (r0 == null) goto L6;
        r0.nf();
        return;
    }

    @Override // com.yy.hiyo.record.common.component.l
    public void l4() {
        final long r4 = ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).cf();
        if (r4 != 1) goto L5;
        return;
    L5:
        long r0 = System.currentTimeMillis();
        if ((r0 - this.a) >= 500) goto L8;
        return;
    L8:
        this.a = r0;
        final boolean r3 = af().getBoolean("musicpop", false);
        final boolean r6 = af().getBoolean("maskpop", false);
        com.yy.base.taskexecutor.u.r(new k0(this, r3, r4, r6), 200);
    }

    @Override // com.yy.hiyo.record.common.component.j
    public void setSelectMusicEntry(@NotNull MusicInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "musicInfo");
        this.b.n(r2);
    }

    @Override // com.yy.hiyo.record.common.component.l
    public void startRecord() {
        RecordPresenter r0 = (RecordPresenter) getPresenter(RecordPresenter.class);
        if (r0 == null) goto L6;
        r0.startRecord();
        return;
    }

    @Override // com.yy.hiyo.record.common.component.l
    public void switchCamera() {
        RecordPresenter r0 = (RecordPresenter) getPresenter(RecordPresenter.class);
        if (r0 == null) goto L6;
        r0.switchCamera();
        return;
    }

    @Override // com.yy.hiyo.record.common.component.l
    public void te() {
        RecordPagePresenter r0 = (RecordPagePresenter) getPresenter(RecordPagePresenter.class);
        if (r0 == null) goto L6;
        r0.N9();
        return;
    }
}
