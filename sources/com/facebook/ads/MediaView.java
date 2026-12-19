package com.facebook.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdComponentViewApiProvider;
import com.facebook.ads.internal.api.AdNativeComponentView;
import com.facebook.ads.internal.api.AdViewConstructorParams;
import com.facebook.ads.internal.api.MediaViewApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@UiThread
@Nullsafe(Nullsafe.Mode.LOCAL)
public class MediaView extends AdNativeComponentView {
    private AdViewConstructorParams mConstructorParams;
    private MediaViewApi mMediaViewApi;

    class a implements Runnable {
        final /* synthetic */ MediaView a;

        a(MediaView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.removeAllViews();
            MediaView.access$002(this.a, null);
            MediaView r0 = this.a;
            MediaView.access$102(r0, DynamicLoaderFactory.makeLoader(MediaView.access$200(r0).getContext()).createMediaViewApi());
            MediaView r1 = this.a;
            MediaView.access$300(r1, MediaView.access$100(r1));
            MediaView.access$100(this.a).initialize(MediaView.access$200(this.a), this.a);
        }
    }

    public MediaView(Context r2) {
        super(r2);
        initializeSelf(new AdViewConstructorParams(r2));
    }

    public MediaView(Context r2, AttributeSet r3) {
        super(r2, r3);
        initializeSelf(new AdViewConstructorParams(r2, r3));
    }

    public MediaView(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        initializeSelf(new AdViewConstructorParams(r2, r3, r4));
    }

    @TargetApi(21)
    public MediaView(Context r2, AttributeSet r3, int r4, int r5) {
        super(r2, r3, r4, r5);
        initializeSelf(new AdViewConstructorParams(r2, r3, r4, r5));
    }

    static /* synthetic */ AdComponentViewApi access$002(MediaView r0, AdComponentViewApi r1) {
        r0.mAdComponentViewApi = r1;
        return r1;
    }

    static /* synthetic */ MediaViewApi access$100(MediaView r0) {
        return r0.mMediaViewApi;
    }

    static /* synthetic */ MediaViewApi access$102(MediaView r0, MediaViewApi r1) {
        r0.mMediaViewApi = r1;
        return r1;
    }

    static /* synthetic */ AdViewConstructorParams access$200(MediaView r0) {
        return r0.mConstructorParams;
    }

    static /* synthetic */ void access$300(MediaView r0, AdComponentViewApiProvider r1) {
        r0.attachAdComponentViewApi(r1);
    }

    private void initializeSelf(AdViewConstructorParams r2) {
        this.mConstructorParams = r2;
        MediaViewApi r0 = DynamicLoaderFactory.makeLoader(r2.getContext()).createMediaViewApi();
        this.mMediaViewApi = r0;
        attachAdComponentViewApi(r0);
        this.mMediaViewApi.initialize(r2, this);
    }

    public void destroy() {
        this.mMediaViewApi.destroy();
    }

    @Override // com.facebook.ads.internal.api.AdNativeComponentView
    public View getAdContentsView() {
        return this.mMediaViewApi.getAdContentsView();
    }

    public int getMediaHeight() {
        return this.mMediaViewApi.getMediaHeight();
    }

    public MediaViewApi getMediaViewApi() {
        return this.mMediaViewApi;
    }

    public int getMediaWidth() {
        return this.mMediaViewApi.getMediaWidth();
    }

    public void repair(Throwable r1) {
        post(new a(this));
    }

    public void setListener(MediaViewListener r2) {
        this.mMediaViewApi.setListener(r2);
    }

    public void setVideoRenderer(MediaViewVideoRenderer r2) {
        this.mMediaViewApi.setVideoRenderer(r2);
    }
}
