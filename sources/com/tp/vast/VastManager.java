package com.tp.vast;

import android.content.Context;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.Preconditions;
import com.tp.common.CacheService;
import com.tp.common.util.AsyncTasks;

/* JADX INFO: loaded from: classes4.dex */
public class VastManager implements VastXmlManagerAggregator.a {
    public boolean a;
    public VastManagerListener b;
    public VastXmlManagerAggregator c;
    public String d;
    public double e;
    public int f;
    public final boolean g;

    public interface VastManagerListener {
        void onVastVideoConfigurationPrepared(VastVideoConfig r1);

        void onVastVideoDownloadStart();
    }

    public class a implements VideoDownloader.a {
        public final /* synthetic */ VastVideoConfig a;
        public final /* synthetic */ VastManager b;

        public a(VastManager r1, VastVideoConfig r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(boolean r2) {
            if (r2 == true) goto L4;
        L6:
            InnerLog.v("Failed to download VAST video.");
            VastManagerListener r3 = this.b.b;
            VastVideoConfig r0 = null;
        L7:
            r3.onVastVideoConfigurationPrepared(r0);
            return;
        L4:
            if (this.b.a(this.a) == false) goto L6;
            r3 = this.b.b;
            r0 = this.a;
            goto L7
        }
    }

    public VastManager(Context r1, boolean r2) {
        a(r1);
        this.g = r2;
        if (r2 == false) goto L6;
        CacheService.initializeDiskCache(r1);
        return;
    }

    public static /* synthetic */ boolean a(VastManager r0, boolean r1) {
        r0.a = r1;
        return r1;
    }

    public static String getVastNetworkMediaUrl(VastVideoConfig r0) {
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.getNetworkMediaFileUrl();
    }

    public final void a(Context r7) {
        Preconditions.checkNotNull(r7, "context cannot be null");
        Display r0 = ((WindowManager) r7.getSystemService("window")).getDefaultDisplay();
        int r1 = r0.getWidth();
        int r2 = r0.getHeight();
        float r8 = r7.getResources().getDisplayMetrics().density;
        if (r8 > 0.0f) goto L5;
        r8 = 1.0f;
    L5:
        this.e = ((double) r1) / ((double) r2);
        this.f = (int) (r1 / r8);
    }

    public final boolean a(VastVideoConfig r3) {
        Preconditions.checkNotNull(r3, "vastVideoConfig cannot be null");
        String r0 = r3.getNetworkMediaFileUrl();
        if (r0 == null) goto L8;
        if (r0.endsWith("mp") == false) goto L8;
        r0 = r0 + "4";
    L8:
        if (CacheService.containsKeyDiskCache(r0) == false) goto L11;
        r3.setDiskMediaFileUrl(CacheService.getFilePathDiskCache(r0));
        return true;
    L11:
        return false;
    }

    public void cancel() {
        VastXmlManagerAggregator r0 = this.c;
        if (r0 == null) goto L6;
        r0.cancel(true);
        this.c = null;
        return;
    }

    public boolean isStartDownload() {
        return this.a;
    }

    @Override // com.tp.vast.VastXmlManagerAggregator.a
    public void onAggregationComplete(VastVideoConfig r3) {
        VastManagerListener r0 = this.b;
        if (r0 == null) goto L25;
        if (r3 != null) goto L9;
        r3 = null;
    L6:
        r0.onVastVideoConfigurationPrepared(r3);
        return;
    L9:
        if (TextUtils.isEmpty(this.d) == true) goto L12;
        r3.setDspCreativeId(this.d);
    L12:
        if (this.g == true) goto L14;
    L23:
        this.a = true;
        this.b.onVastVideoDownloadStart();
        r0 = this.b;
        goto L6
    L14:
        if (a(r3) == true) goto L23;
        a r1 = new a(this, r3);
        String r4 = r3.getNetworkMediaFileUrl();
        if (r4 != null) goto L19;
    L21:
        VideoDownloader.cache(r4, r1);
        return;
    L19:
        if (r4.endsWith(".mp") == false) goto L21;
        r4 = r4 + "4";
        goto L21
    L25:
        throw new IllegalStateException("mVastManagerListener cannot be null here. Did you call prepareVastVideoConfiguration()?");
    }

    public void prepareVastVideoConfiguration(String r8, VastManagerListener r9, String r10, Context r11) {
        Preconditions.checkNotNull(r9, "vastManagerListener cannot be null");
        Preconditions.checkNotNull(r11, "context cannot be null");
        if (this.c != null) goto L12;
        this.b = r9;
        VastXmlManagerAggregator r12 = new VastXmlManagerAggregator(this, this.e, this.f, r11.getApplicationContext());
        this.c = r12;
        this.d = r10;
        AsyncTasks.safeExecuteOnExecutor(r12, new String[]{r8});     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        InnerLog.v("Failed to aggregate vast xml" + e);
        this.b.onVastVideoConfigurationPrepared(null);
        return;
    }
}
