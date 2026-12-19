package com.facebook.ads;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.AudienceNetworkActivityApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@SuppressLint({"MissingSuperCall"})
public class AudienceNetworkActivity extends Activity {
    private AudienceNetworkActivityApi mAudienceNetworkActivityApi;
    private final AudienceNetworkActivityApi mAudienceNetworkActivityParentApi;

    class a implements AudienceNetworkActivityApi {
        final /* synthetic */ AudienceNetworkActivity a;

        a(AudienceNetworkActivity r1) {
            this.a = r1;
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public void dump(String r2, @Nullable FileDescriptor r3, PrintWriter r4, @Nullable String[] r5) {
            AudienceNetworkActivity.access$1201(this.a, r2, r3, r4, r5);
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public void finish(int r1) {
            AudienceNetworkActivity.access$601(this.a);
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public void onActivityResult(int r2, int r3, Intent r4) {
            AudienceNetworkActivity.access$1101(this.a, r2, r3, r4);
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public void onBackPressed() {
            AudienceNetworkActivity.access$801(this.a);
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public void onConfigurationChanged(Configuration r2) {
            AudienceNetworkActivity.access$901(this.a, r2);
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public void onCreate(Bundle r2) {
            AudienceNetworkActivity.access$001(this.a, r2);
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public void onDestroy() {
            AudienceNetworkActivity.access$701(this.a);
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public void onPause() {
            AudienceNetworkActivity.access$201(this.a);
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public void onResume() {
            AudienceNetworkActivity.access$301(this.a);
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public void onSaveInstanceState(Bundle r2) {
            AudienceNetworkActivity.access$501(this.a, r2);
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public void onStart() {
            AudienceNetworkActivity.access$101(this.a);
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public void onStop() {
            AudienceNetworkActivity.access$401(this.a);
        }

        @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
        public boolean onTouchEvent(MotionEvent r2) {
            return AudienceNetworkActivity.access$1001(this.a, r2);
        }
    }

    public AudienceNetworkActivity() {
        this.mAudienceNetworkActivityParentApi = new a(this);
    }

    static /* synthetic */ void access$001(AudienceNetworkActivity r0, Bundle r1) {
        super.onCreate(r1);
    }

    static /* synthetic */ boolean access$1001(AudienceNetworkActivity r0, MotionEvent r1) {
        return super.onTouchEvent(r1);
    }

    static /* synthetic */ void access$101(AudienceNetworkActivity r0) {
        super.onStart();
    }

    static /* synthetic */ void access$1101(AudienceNetworkActivity r0, int r1, int r2, Intent r3) {
        super.onActivityResult(r1, r2, r3);
    }

    static /* synthetic */ void access$1201(AudienceNetworkActivity r0, String r1, FileDescriptor r2, PrintWriter r3, String[] r4) {
        super.dump(r1, r2, r3, r4);
    }

    static /* synthetic */ void access$201(AudienceNetworkActivity r0) {
        super.onPause();
    }

    static /* synthetic */ void access$301(AudienceNetworkActivity r0) {
        super.onResume();
    }

    static /* synthetic */ void access$401(AudienceNetworkActivity r0) {
        super.onStop();
    }

    static /* synthetic */ void access$501(AudienceNetworkActivity r0, Bundle r1) {
        super.onSaveInstanceState(r1);
    }

    static /* synthetic */ void access$601(AudienceNetworkActivity r0) {
        super.finish();
    }

    static /* synthetic */ void access$701(AudienceNetworkActivity r0) {
        super.onDestroy();
    }

    static /* synthetic */ void access$801(AudienceNetworkActivity r0) {
        super.onBackPressed();
    }

    static /* synthetic */ void access$901(AudienceNetworkActivity r0, Configuration r1) {
        super.onConfigurationChanged(r1);
    }

    @Override // android.app.Activity
    public void dump(String r2, @Nullable FileDescriptor r3, PrintWriter r4, @Nullable String[] r5) {
        this.mAudienceNetworkActivityApi.dump(r2, r3, r4, r5);
    }

    @Override // android.app.Activity
    public void finish() {
        this.mAudienceNetworkActivityApi.finish(0);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int r2, int r3, Intent r4) {
        this.mAudienceNetworkActivityApi.onActivityResult(r2, r3, r4);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.mAudienceNetworkActivityApi.onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r2) {
        this.mAudienceNetworkActivityApi.onConfigurationChanged(r2);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle r3) {
        AudienceNetworkActivityApi r0 = DynamicLoaderFactory.makeLoader(this).createAudienceNetworkActivity(this, this.mAudienceNetworkActivityParentApi);
        this.mAudienceNetworkActivityApi = r0;
        r0.onCreate(r3);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.mAudienceNetworkActivityApi.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        this.mAudienceNetworkActivityApi.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mAudienceNetworkActivityApi.onResume();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle r2) {
        this.mAudienceNetworkActivityApi.onSaveInstanceState(r2);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mAudienceNetworkActivityApi.onStart();
    }

    @Override // android.app.Activity
    protected void onStop() {
        this.mAudienceNetworkActivityApi.onStop();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent r2) {
        return this.mAudienceNetworkActivityApi.onTouchEvent(r2);
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int r3) {
        if (Build.VERSION.SDK_INT != 26) goto L5;
        return;
    L5:
        super.setRequestedOrientation(r3);
    }
}
