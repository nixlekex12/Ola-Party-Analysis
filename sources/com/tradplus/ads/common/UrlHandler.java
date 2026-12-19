package com.tradplus.ads.common;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.tradplus.ads.base.network.TrackingRequest;
import com.tradplus.ads.common.event.BaseEvent;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.exceptions.IntentNotResolvableException;
import java.util.EnumSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class UrlHandler {
    private static final ResultActions EMPTY_CLICK_LISTENER = null;
    private static final TPSchemeListener EMPTY_MOPUB_SCHEME_LISTENER = null;
    private boolean mAlreadySucceeded;
    private String mDspCreativeId;
    private ResultActions mResultActions;
    private EnumSet<UrlAction> mSupportedUrlActions;
    private TPSchemeListener mTPSchemeListener;
    private boolean mTaskPending;
    private boolean mskipShowTpBrowser;

    public static class Builder {
        private TPSchemeListener TPSchemeListener;
        private String creativeId;
        private ResultActions resultActions;
        private boolean skipShowTpBrowser;
        private EnumSet<UrlAction> supportedUrlActions;

        public Builder() {
            this.supportedUrlActions = EnumSet.of(UrlAction.NOOP);
            this.resultActions = UrlHandler.access$000();
            this.TPSchemeListener = UrlHandler.access$100();
            this.skipShowTpBrowser = false;
        }

        public UrlHandler build() {
            return new UrlHandler(this.supportedUrlActions, this.resultActions, this.TPSchemeListener, this.skipShowTpBrowser, this.creativeId, null);
        }

        public Builder withDspCreativeId(String r1) {
            this.creativeId = r1;
            return this;
        }

        public Builder withResultActions(ResultActions r1) {
            this.resultActions = r1;
            return this;
        }

        public Builder withSupportedUrlActions(UrlAction r1, UrlAction... r2) {
            this.supportedUrlActions = EnumSet.of(r1, r2);
            return this;
        }

        public Builder withSupportedUrlActions(EnumSet<UrlAction> r1) {
            this.supportedUrlActions = EnumSet.copyOf(r1);
            return this;
        }

        public Builder withTPSchemeListener(TPSchemeListener r1) {
            this.TPSchemeListener = r1;
            return this;
        }

        public Builder withoutTPBrowser() {
            this.skipShowTpBrowser = true;
            return this;
        }
    }

    public interface ResultActions {
        void urlHandlingFailed(String r1, UrlAction r2);

        void urlHandlingSucceeded(String r1, UrlAction r2);
    }

    public interface TPSchemeListener {
        void onClose();

        void onFailLoad();

        void onFinishLoad();
    }

    static {
        EMPTY_CLICK_LISTENER = new AnonymousClass1();
        EMPTY_MOPUB_SCHEME_LISTENER = new AnonymousClass2();
    }

    private UrlHandler(EnumSet<UrlAction> r1, ResultActions r2, TPSchemeListener r3, boolean r4, String r5) {
        this.mSupportedUrlActions = EnumSet.copyOf(r1);
        this.mResultActions = r2;
        this.mTPSchemeListener = r3;
        this.mskipShowTpBrowser = r4;
        this.mDspCreativeId = r5;
        this.mAlreadySucceeded = false;
        this.mTaskPending = false;
    }

    /* synthetic */ UrlHandler(EnumSet r1, ResultActions r2, TPSchemeListener r3, boolean r4, String r5, AnonymousClass1 r6) {
        this(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ ResultActions access$000() {
        return EMPTY_CLICK_LISTENER;
    }

    static /* synthetic */ TPSchemeListener access$100() {
        return EMPTY_MOPUB_SCHEME_LISTENER;
    }

    static /* synthetic */ boolean access$302(UrlHandler r0, boolean r1) {
        r0.mTaskPending = r1;
        return r1;
    }

    static /* synthetic */ void access$400(UrlHandler r0, String r1, UrlAction r2, String r3, Throwable r4) {
        r0.failUrlHandling(r1, r2, r3, r4);
    }

    private void failUrlHandling(String r1, UrlAction r2, String r3, Throwable r4) {
        Preconditions.checkNotNull(r3);
        if (r2 != null) goto L5;
        r2 = UrlAction.NOOP;
    L5:
        LogUtil.show(r3, r4);
        this.mResultActions.urlHandlingFailed(r1, r2);
    }

    ResultActions getResultActions() {
        return this.mResultActions;
    }

    EnumSet<UrlAction> getSupportedUrlActions() {
        return EnumSet.copyOf(this.mSupportedUrlActions);
    }

    TPSchemeListener getTPSchemeListener() {
        return this.mTPSchemeListener;
    }

    public boolean handleResolvedUrl(Context r15, String r16, boolean r17, Iterable<String> r18) {
        if (TextUtils.isEmpty(r16) == false) goto L6;
        failUrlHandling(r16, null, "Attempted to handle empty url.", null);
        return false;
    L6:
        UrlAction r0 = UrlAction.NOOP;
        Uri r11 = Uri.parse(r16);
        Iterator<UrlAction> r12 = this.mSupportedUrlActions.iterator();
    L8:
        if (r12.hasNext() == false) goto L30;
        UrlAction r13 = r12.next();
        if (r13.shouldTryHandlingUrl(r11) == false) goto L8;
        r13.handleUrl(this, r15, r11, r17, this.mDspCreativeId);     // Catch: IntentNotResolvableException -> L26
        if (this.mAlreadySucceeded == true) goto L25;
        if (this.mTaskPending == true) goto L25;
        if (UrlAction.IGNORE_ABOUT_SCHEME.equals(r13) == true) goto L25;
        if (UrlAction.HANDLE_TP_SCHEME.equals(r13) == true) goto L25;
        TrackingRequest.makeTrackingHttpRequest(r18, r15, BaseEvent.Name.CLICK_REQUEST);     // Catch: IntentNotResolvableException -> L23
        this.mResultActions.urlHandlingSucceeded(r11.toString(), r13);     // Catch: IntentNotResolvableException -> L23
        this.mAlreadySucceeded = true;     // Catch: IntentNotResolvableException -> L23
    L23:
        e = e;
    L28:
        LogUtil.show(e.getMessage(), e);
        r0 = r13;
    L25:
        return true;
    L26:
        e = e;
        goto L28
    L30:
        failUrlHandling(r16, r0, "Link ignored. Unable to handle url: " + r16, null);
        return false;
    }

    public void handleUrl(Context r2, String r3) {
        Preconditions.checkNotNull(r2);
        handleUrl(r2, r3, true);
    }

    public void handleUrl(Context r2, String r3, boolean r4) {
        Preconditions.checkNotNull(r2);
        handleUrl(r2, r3, r4, null);
    }

    public void handleUrl(final Context r8, final String r9, final boolean r10, final Iterable<String> r11) {
        Preconditions.checkNotNull(r8);
        if (TextUtils.isEmpty(r9) == false) goto L6;
        failUrlHandling(r9, null, "Attempted to handle empty url.", null);
        return;
    L6:
        UrlResolutionTask.getResolvedUrl(r9, new AnonymousClass3(this, r8, r10, r11, r9));
        this.mTaskPending = true;
    }

    boolean shouldskipShowTpBrowser() {
        return this.mskipShowTpBrowser;
    }
}
