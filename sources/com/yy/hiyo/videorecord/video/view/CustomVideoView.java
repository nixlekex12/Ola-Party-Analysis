package com.yy.hiyo.videorecord.video.view;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.hgrouter.HgRouter;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.videorecord.VideoConstant;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public abstract class CustomVideoView extends YYFrameLayout {
    public static final Parcelable.Creator<SavedState> k = null;
    private int a;
    private String b;
    private String c;
    private com.yy.appbase.screen.c d;
    private long f;
    private long g;
    private boolean h;
    private boolean i;
    private int j;

    static class SavedState extends View.BaseSavedState {
        private String cacheDir;
        private boolean mIsRealPause;
        private long progress;
        private String url;
        private long videoLength;

        public SavedState(Parcel r3) {
            super(r3);
            this.url = r3.readString();
            this.cacheDir = r3.readString();
            this.progress = r3.readLong();
            this.videoLength = r3.readLong();
            if (r3.readByte() == 0) goto L5;
            boolean r4 = true;
        L6:
            this.mIsRealPause = r4;
            return;
        L5:
            r4 = false;
            goto L6
        }

        public SavedState(Parcelable r1) {
            super(r1);
        }

        static /* synthetic */ String access$000(SavedState r0) {
            return r0.url;
        }

        static /* synthetic */ String access$002(SavedState r0, String r1) {
            r0.url = r1;
            return r1;
        }

        static /* synthetic */ String access$100(SavedState r0) {
            return r0.cacheDir;
        }

        static /* synthetic */ String access$102(SavedState r0, String r1) {
            r0.cacheDir = r1;
            return r1;
        }

        static /* synthetic */ long access$200(SavedState r2) {
            return r2.videoLength;
        }

        static /* synthetic */ long access$202(SavedState r0, long r1) {
            r0.videoLength = r1;
            return r1;
        }

        static /* synthetic */ long access$300(SavedState r2) {
            return r2.progress;
        }

        static /* synthetic */ long access$302(SavedState r0, long r1) {
            r0.progress = r1;
            return r1;
        }

        static /* synthetic */ boolean access$400(SavedState r0) {
            return r0.mIsRealPause;
        }

        static /* synthetic */ boolean access$402(SavedState r0, boolean r1) {
            r0.mIsRealPause = r1;
            return r1;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeString(this.url);
            r3.writeString(this.cacheDir);
            r3.writeLong(this.progress);
            r3.writeLong(this.videoLength);
            r3.writeByte(this.mIsRealPause ? 1 : 0);
        }
    }

    class a implements com.yy.appbase.screen.c {
        final /* synthetic */ CustomVideoView a;

        a(CustomVideoView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.screen.c
        public void a(Context r2) {
            if (CustomVideoView.gc(this.a) != 1) goto L6;
            this.a.pc(false);
            return;
        }

        @Override // com.yy.appbase.screen.c
        public void b(Context r2) {
            if (CustomVideoView.gc(this.a) == 2) goto L5;
            return;
        L5:
            if (CustomVideoView.hc(this.a) == false) goto L7;
            this.a.pc(true);
            return;
        L7:
            this.a.resume();
        }

        @Override // com.yy.appbase.screen.c
        public /* synthetic */ void c(Context r1) {
            com.yy.appbase.screen.b.a(this, r1);
        }
    }

    class b implements Parcelable.Creator<SavedState> {
        b() {
        }

        public SavedState a(Parcel r2) {
            return new SavedState(r2);
        }

        public SavedState[] b(int r1) {
            return new SavedState[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ SavedState[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        k = new b();
    }

    public CustomVideoView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.j = 2;
        wc();
    }

    private void Fc() {
        if (this.d == null) goto L6;
        ((com.yy.appbase.screen.a) HgRouter.g(com.yy.appbase.screen.a.class)).Gj(this.d);
        this.d = null;
        return;
    }

    static /* synthetic */ int gc(CustomVideoView r0) {
        return r0.a;
    }

    private String getVideoCache() {
        File r0 = new File(getContext().getCacheDir(), VideoConstant.a);
        if (r0.exists() == true) goto L8;
        if (r0.mkdirs() == true) goto L8;
        m.d("CustomVideoView", "create video cache path error", new Object[0]);
    L8:
        return r0.getAbsolutePath();
    }

    static /* synthetic */ boolean hc(CustomVideoView r0) {
        return r0.h;
    }

    private boolean lc() {
        return false;
    }

    private void setRecycle(boolean r1) {
        this.i = r1;
    }

    private void wc() {
        if (this.d != null) goto L6;
        this.d = new a(this);
        ((com.yy.appbase.screen.a) HgRouter.g(com.yy.appbase.screen.a.class)).n3(this.d);
        return;
    }

    public CustomVideoView Ac(String r1) {
        this.b = r1;
        return this;
    }

    protected void Bc() {
    }

    protected void Cc() {
    }

    protected void Ec() {
    }

    public void destroy() {
    }

    public Boolean getIsRealPause() {
        return Boolean.valueOf(this.h);
    }

    protected int getPlayState() {
        return this.a;
    }

    public long getProgress() {
        return this.f;
    }

    protected abstract ViewGroup getTextureContainer();

    public long getVideoLength() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public synchronized void jc() {
        monitor-enter(this);
        monitor-exit(this);
    }

    public Boolean mc() {
        return Boolean.FALSE;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        destroy();
        Fc();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r3) {
        SavedState r4 = (SavedState) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        Ac(SavedState.access$000(r4));
        setCacheDir(SavedState.access$100(r4));
        setVideoLength(SavedState.access$200(r4));
        setProgress(SavedState.access$300(r4));
        setRealPause(SavedState.access$400(r4));
    }

    @Override // android.view.View
    @Nullable
    protected Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        SavedState.access$002(r1, this.b);
        SavedState.access$102(r1, this.c);
        SavedState.access$202(r1, this.g);
        SavedState.access$302(r1, this.f);
        SavedState.access$402(r1, this.h);
        return r1;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        if (r2 == 0) goto L5;
    L14:
        boolean r3 = false;
    L15:
        pc(r3);
        return;
    L5:
        if (this.a != 2) goto L14;
        if (this.h == false) goto L10;
        r3 = true;
        goto L15
    L10:
        if (com.yy.appbase.unifyconfig.config.opt.crash.a.j() == true) goto L12;
    L13:
        resume();
        return;
    L12:
        if (getVisibility() == 0) goto L13;
    }

    public void pc(boolean r3) {
        if (this.a == 1) goto L5;
        return;
    L5:
        setRealPause(r3);
        setPlayState(2);
        mc().booleanValue();
        Cc();
    }

    public void qc() {
        if (this.a == 0) goto L5;
        return;
    L5:
        setPlayState(0);
        Bc();
        jc();
    }

    public void resume() {
        if (this.a == 2) goto L6;
        return;
    L6:
        if (mc().booleanValue() == false) goto L8;
        return;
    L8:
        if (lc() == true) goto L12;
        setPlayState(1);
        Ec();
        return;
    }

    public void setCacheDir(String r1) {
        this.c = r1;
    }

    protected void setPlayState(int r1) {
        this.a = r1;
    }

    public void setProgress(long r1) {
        this.f = r1;
    }

    public void setRealPause(boolean r1) {
        this.h = r1;
    }

    public void setVideoLength(long r1) {
        this.g = r1;
    }

    public void uc() {
        if (this.a == (-1)) goto L5;
        return;
    L5:
        setPlayState(0);
        qc();
    }

    public void xc(int r2) {
        int r3 = this.a;
        if (r3 == (-1)) goto L13;
        if (r3 != 0) goto L7;
        return;
    L7:
        if (lc() == false) goto L10;
        return;
    L10:
        if (mc().booleanValue() == false) goto L14;
        Bc();
        setPlayState(1);
        return;
    L14:
        return;
    }
}
