package com.tradplus.ads.base.event;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.tradplus.ads.base.db.StoreManager;
import com.tradplus.ads.base.util.ACache;
import com.tradplus.ads.base.util.TradPlusDataConstants;
import com.tradplus.ads.common.JSONHelper;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.pushcenter.event.EventBaseRequest;
import com.tradplus.ads.pushcenter.event.request.EventShowEndRequest;
import com.tradplus.ads.pushcenter.event.request.SimplifyEvent;
import com.tradplus.ads.pushcenter.reqeust.BaseRequest;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class TPMessageUtils {
    public TPMessageUtils() {
    }

    private static Pair<String[], String[]> checkLimit(Pair<String[], String[]> r4, int r5) {
        if (r4 == null) goto L13;
        Object r0 = r4.first;
        if (r0 == null) goto L15;
        String[] r1 = (String[]) r0;
        if (r1.length != 0) goto L9;
        return null;
    L9:
        if (r1.length != r5) goto L11;
        return r4;
    L11:
        int r6 = Math.min(r1.length, r5);
        String[] r2 = new String[r6];
        String[] r3 = new String[r6];
        System.arraycopy(r4.first, 0, r2, 0, r6);
        System.arraycopy(r4.second, 0, r3, 0, r6);
        return new Pair(r2, r3);
    L15:
        return null;
    L13:
        return null;
    }

    public static Pair<String[], String[]> getCrossEvent(Context r5, int r6) {
        int r0 = TradPlusDataConstants.CACHETYPE;
        if (ACache.get(r5, r0) == null) goto L21;
        if (ACache.get(r5, r0).hasCache("push_message_array") == false) goto L21;
        JSONArray r1 = ACache.get(r5, r0).getAsJSONArray("push_message_array");
        StringBuilder r3 = new StringBuilder();
        r3.append("get journalJSONArray from CrossProCache , count: ");
        if (r1 != null) goto L10;
        int r4 = -1;
    L11:
        r3.append(r4);
        LogUtil.show(r3.toString());
        if (r1 != null) goto L14;
    L18:
        ACache.get(r5, r0).remove("push_message_array");
        return null;
    L14:
        if (r1.length() == 0) goto L18;
        Pair<String[], String[]> r7 = checkLimit(StoreManager.saveCrossEventJSONArray(r1), r6);
        ACache.get(r5, r0).remove("push_message_array");
        return r7;
    L10:
        r4 = r1.length();
    L21:
        return StoreManager.getEventCross(r6);
    }

    public static Pair<String[], String[]> getEvent(Context r5, int r6) {
        int r0 = TradPlusDataConstants.CACHETRADPLUSTYPE;
        if (ACache.get(r5, r0) == null) goto L21;
        if (ACache.get(r5, r0).hasCache("push_message_array") == false) goto L21;
        JSONArray r1 = ACache.get(r5, r0).getAsJSONArray("push_message_array");
        StringBuilder r3 = new StringBuilder();
        r3.append("get journalJSONArray from TradPlusCache , count: ");
        if (r1 != null) goto L10;
        int r4 = -1;
    L11:
        r3.append(r4);
        LogUtil.show(r3.toString());
        if (r1 != null) goto L14;
    L18:
        ACache.get(r5, r0).remove("push_message_array");
        return null;
    L14:
        if (r1.length() == 0) goto L18;
        Pair<String[], String[]> r7 = checkLimit(StoreManager.saveEventJSONArray(r1), r6);
        ACache.get(r5, r0).remove("push_message_array");
        return r7;
    L10:
        r4 = r1.length();
    L21:
        return StoreManager.getEvent(r6);
    }

    @Deprecated
    public static EventShowEndRequest getTrackMessage(Context r7, String r8) {
        int r0 = TradPlusDataConstants.TRACKTYPE;
        EventShowEndRequest r2 = null;
        if (ACache.get(r7, r0) != null) goto L5;
    L12:
        String r9 = StoreManager.getTracksContent(r8);
        if (TextUtils.isEmpty(r9) == false) goto L16;
        return null;
    L16:
        return (EventShowEndRequest) JSONHelper.fromJson(r9, EventShowEndRequest.class);
    L5:
        if (ACache.get(r7, r0).hasCache(r8) == false) goto L12;
        Object r1 = ACache.get(r7, r0).getAsObject(r8);
        if (r1 == null) goto L10;
        r2 = (EventShowEndRequest) r1;
        StoreManager.saveTrack(new Pair(new String[]{r8}, new String[]{JSONHelper.toJSON(r2)}));
    L10:
        ACache.get(r7, r0).remove(r8);
        return r2;
    }

    public static EventShowEndRequest getTrackMessage(String r1) {
        String r2 = StoreManager.getTracksContent(r1);
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return null;
    L7:
        return (EventShowEndRequest) JSONHelper.fromJson(r2, EventShowEndRequest.class);
    }

    public static Pair<String[], EventShowEndRequest[]> getTrackUrlAndMessage(int r5) {
        Pair<String[], String[]> r6 = StoreManager.getTracksContent(r5);
        if (r6 != null) goto L6;
        return null;
    L6:
        int r0 = ((String[]) r6.second).length;
        EventShowEndRequest[] r1 = new EventShowEndRequest[r0];
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L10;
        r1[r2] = (EventShowEndRequest) JSONHelper.fromJson(((String[]) r6.second)[r2], EventShowEndRequest.class);
        r2 = r2 + 1;
        goto L7
    L10:
        return new Pair((String[]) r6.first, r1);
    }

    @Deprecated
    public static Pair<String[], EventShowEndRequest[]> getTrackUrlAndMessage(Context r6, int r7) {
        int r0 = TradPlusDataConstants.TRACKTYPE;
        if (ACache.get(r6, r0) == null) goto L20;
        if (ACache.get(r6, r0).hasCache("ev_track") == false) goto L20;
        String r8 = ACache.get(r6, r0).getAsString("ev_track");
        if (TextUtils.isEmpty(r8) == true) goto L17;
        String[] r9 = r8.split(",");
        if (r9 == null) goto L22;
        EventShowEndRequest[] r1 = new EventShowEndRequest[r9.length];
        String[] r2 = new String[r9.length];
        String[] r3 = new String[r9.length];
        int r4 = 0;
    L13:
        if (r4 >= r9.length) goto L15;
        EventShowEndRequest r5 = getTrackMessage(r6, r9[r4]);
        r1[r4] = r5;
        r2[r4] = JSONHelper.toJSON(r5);
        r4 = r4 + 1;
        goto L13
    L15:
        ACache.get(r6, TradPlusDataConstants.TRACKTYPE).remove("ev_track");
        return new Pair(r3, r1);
    L22:
        return null;
    L17:
        return null;
    L20:
        return getTrackUrlAndMessage(r7);
    }

    public static void removeCrossEvent(String... r0) {
        StoreManager.removeCrossEvent(r0);
    }

    public static void removeEvent(String... r0) {
        StoreManager.removeEvent(r0);
    }

    public static void removeSimplifyEvent(String... r0) {
        StoreManager.removeSimplifyEvent(r0);
    }

    public static void removeTracks(String r0) {
        StoreManager.removeTracks(r0);
    }

    public static void saveCrossEvent(EventBaseRequest r0) {
        StoreManager.saveCrossEvent(r0);
    }

    public static void saveEvent(BaseRequest r0) {
        StoreManager.saveEvent(r0);
    }

    public static void saveSimplifyEvent(SimplifyEvent r0) {
        StoreManager.saveSimplifyEvent(r0);
    }

    public static void saveTrackMessage(String r4, EventShowEndRequest r5) {
        StoreManager.saveTrack(new Pair(new String[]{r4}, new String[]{JSONHelper.toJSON(r5)}));
    }
}
