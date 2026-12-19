package com.tradplus.ads.base.network;

import android.content.Context;
import android.text.TextUtils;
import com.tradplus.ads.common.event.BaseEvent;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class TrackingRequest {

    public interface Listener {
        void onErrorResponse(int r1, String r2);

        void onResponse(String r1);
    }

    public TrackingRequest() {
    }

    public static void makeTrackingHttpRequest(Iterable<String> r1, Context r2) {
        makeTrackingHttpRequest(r1, r2, null, null);
    }

    public static void makeTrackingHttpRequest(Iterable<String> r3, Context r4, final Listener r5, BaseEvent.Name r6) {
        if (r3 == null) goto L12;
        if (r4 == null) goto L18;
        Iterator<String> r7 = r3.iterator();
    L7:
        if (r7.hasNext() == false) goto L19;
        final String r8 = r7.next();
        if (TextUtils.isEmpty(r8) == true) goto L7;
        TPRequestManager.getInstance().requestNormalGet(r8, "http_timeout_event", new AnonymousClass1(r8, r5), 1);
        goto L7
    L19:
        return;
    L18:
        return;
    }

    public static void makeTrackingHttpRequest(Iterable<String> r1, Context r2, BaseEvent.Name r3) {
        makeTrackingHttpRequest(r1, r2, null, r3);
    }

    public static void makeTrackingHttpRequest(String r1, Context r2) {
        makeTrackingHttpRequest(r1, r2, null, null);
    }

    public static void makeTrackingHttpRequest(String r1, Context r2, Listener r3) {
        makeTrackingHttpRequest(r1, r2, r3, null);
    }

    public static void makeTrackingHttpRequest(String r2, Context r3, Listener r4, BaseEvent.Name r5) {
        if (r2 == null) goto L5;
        makeTrackingHttpRequest(Arrays.asList(new String[]{r2}), r3, r4, r5);
        return;
    }

    public static void makeTrackingHttpRequest(String r1, Context r2, BaseEvent.Name r3) {
        makeTrackingHttpRequest(r1, r2, null, r3);
    }
}
