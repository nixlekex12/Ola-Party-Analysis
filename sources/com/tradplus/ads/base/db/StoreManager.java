package com.tradplus.ads.base.db;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.tradplus.ads.BuildConfig;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.bean.UserValueInfo;
import com.tradplus.ads.base.db.api.cache.Store;
import com.tradplus.ads.base.db.api.cache.StoreProvider;
import com.tradplus.ads.base.db.entity.AdSourceFrenquency;
import com.tradplus.ads.base.db.entity.AdUnitConfig;
import com.tradplus.ads.base.db.entity.AdUnitFrenquency;
import com.tradplus.ads.base.db.entity.Event;
import com.tradplus.ads.base.db.entity.EventAdx;
import com.tradplus.ads.base.db.entity.EventCross;
import com.tradplus.ads.base.db.entity.EventSimplify;
import com.tradplus.ads.base.db.entity.KVEntity;
import com.tradplus.ads.base.db.entity.Tracks;
import com.tradplus.ads.base.db.entity.UvaEcpmConfig;
import com.tradplus.ads.base.filter.NetWorkFrequencyUtils;
import com.tradplus.ads.base.network.TPOpenResponse;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.JSONHelper;
import com.tradplus.ads.common.util.DateAndTime;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.pushcenter.event.EventBaseRequest;
import com.tradplus.ads.pushcenter.event.request.SimplifyEvent;
import com.tradplus.ads.pushcenter.reqeust.BaseRequest;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class StoreManager {
    private static StoreProvider<String> storeProvider;

    public StoreManager() {
    }

    public static void addFrequencyShowCount(String r5) {
        Store r0 = getStore(AdUnitFrenquency.class);
        AdUnitFrenquency r6 = (AdUnitFrenquency) r0.get(r5);
        if (r6 != null) goto L5;
        return;
    L5:
        r6.setShow_count(r6.getShow_count() + 1);
        r6.setShow_time(System.currentTimeMillis());
        LogUtil.ownShow("StoreManager adUnitFrequency - ShowCount == " + r6.toString(), "TPFrequency");
        r0.save(new AdUnitFrenquency[]{r6});
    }

    public static void addNetworkIdFrequencyShowCount(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return;
    L5:
        Store r0 = getStore(AdUnitFrenquency.class);
        AdUnitFrenquency r1 = (AdUnitFrenquency) r0.get(r6);
        String r3 = DateAndTime.getDate(0);
        if (r1 != null) goto L10;
        r1 = new AdUnitFrenquency();
        r1.setId(r6);
    L8:
        r1.setShow_time(Integer.parseInt(r3));
    L12:
        r1.setShow_count(r1.getShow_count() + 1);
        r0.save(new AdUnitFrenquency[]{r1});
        return;
    L10:
        if (r3.equals(String.valueOf(r1.getShow_time())) == true) goto L12;
        r1.setShow_count(0);
        goto L8
    }

    public static int checkNetworkIdFrequencyShowCount(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return 0;
    L5:
        Store r0 = getStore(AdUnitFrenquency.class);
        AdUnitFrenquency r2 = (AdUnitFrenquency) r0.get(r6);
        String r3 = DateAndTime.getDate(0);
        if (r2 != null) goto L9;
        return 0;
    L9:
        if (r3.equals(String.valueOf(r2.getShow_time())) == true) goto L11;
        r2.setShow_count(0);
        r2.setShow_time(Integer.parseInt(r3));
        r0.save(new AdUnitFrenquency[]{r2});
    L11:
        LogUtil.ownShow("StoreManager adSourceFrequency - save networkId ：" + r6 + " == " + r2.toString(), "TPFrequency");
        return r2.getShow_count();
    }

    public static boolean checkVersion(String r1) {
        if (getVersionName().compareTo(r1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static void clearAdxEvent() {
        getStore(EventAdx.class).clear();
    }

    public static void clearAll() {
        clearEvent();
        clearCrossEvent();
        clearAdxEvent();
        clearSimplifyEvent();
    }

    public static void clearConfigResponse() {
        getStore(AdUnitConfig.class).clear();
    }

    public static void clearCrossEvent() {
        getStore(EventCross.class).clear();
    }

    public static void clearEvent() {
        getStore(Event.class).clear();
    }

    public static void clearSimplifyEvent() {
        getStore(EventSimplify.class).clear();
    }

    public static void clearUvaConfig() {
        Store r0 = getStore(UvaEcpmConfig.class);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.clear();
    }

    private static <T> T fromJson(String r0, Class<T> r1) {
        return (T) JSONHelper.fromJson(r0, r1);
    }

    public static Pair<String[], String[]> getEvent(int r7) {
        List r8 = getStore(Event.class).getList(r7);
        if (r8 != null) goto L5;
        return null;
    L5:
        if (r8.size() == 0) goto L14;
        int r0 = r8.size();
        String[] r1 = new String[r0];
        String[] r2 = new String[r0];
        Pair<String[], String[]> r3 = new Pair(r1, r2);
        int r4 = 0;
    L8:
        if (r4 >= r0) goto L10;
        Event r5 = (Event) r8.get(r4);
        r1[r4] = r5.getId();
        r2[r4] = r5.getContent();
        r4 = r4 + 1;
        goto L8
    L10:
        return r3;
    L14:
        return null;
    }

    public static Pair<String[], String[]> getEventAdx(int r7) {
        List r8 = getStore(EventAdx.class).getList(r7);
        if (r8 != null) goto L5;
        return null;
    L5:
        if (r8.size() == 0) goto L14;
        int r0 = r8.size();
        String[] r1 = new String[r0];
        String[] r2 = new String[r0];
        Pair<String[], String[]> r3 = new Pair(r1, r2);
        int r4 = 0;
    L8:
        if (r4 >= r0) goto L10;
        EventAdx r5 = (EventAdx) r8.get(r4);
        r1[r4] = r5.getId();
        r2[r4] = r5.getContent();
        r4 = r4 + 1;
        goto L8
    L10:
        return r3;
    L14:
        return null;
    }

    public static int getEventCount() {
        return getStore(Event.class).count();
    }

    public static int getEventCountAdx() {
        return getStore(EventAdx.class).count();
    }

    public static int getEventCountCross() {
        return getStore(EventCross.class).count();
    }

    public static Pair<String[], String[]> getEventCross(int r7) {
        List r8 = getStore(EventCross.class).getList(r7);
        if (r8 != null) goto L5;
        return null;
    L5:
        if (r8.size() == 0) goto L14;
        int r0 = r8.size();
        String[] r1 = new String[r0];
        String[] r2 = new String[r0];
        Pair<String[], String[]> r3 = new Pair(r1, r2);
        int r4 = 0;
    L8:
        if (r4 >= r0) goto L10;
        EventCross r5 = (EventCross) r8.get(r4);
        r1[r4] = r5.getId();
        r2[r4] = r5.getContent();
        r4 = r4 + 1;
        goto L8
    L10:
        return r3;
    L14:
        return null;
    }

    public static ConfigResponse.FrequencyBean getFrequency(String r1, boolean r2) {
        AdUnitFrenquency r3 = (AdUnitFrenquency) getStore(AdUnitFrenquency.class).get(r1);
        if (r3 == null) goto L10;
        if (r2 == true) goto L6;
    L8:
        ConfigResponse.FrequencyBean r4 = new ConfigResponse.FrequencyBean();
        r4.setLimit(r3.getTime_limit());
        r4.setTime(r3.getTime());
        return r4;
    L6:
        if (checkVersion(r3.getVersion_name()) == false) goto L8;
        return null;
    L10:
        return null;
    }

    public static NetWorkFrequencyUtils.NetworkFrequencyBean getGroupFrequency(String r3) {
        AdSourceFrenquency r4 = (AdSourceFrenquency) getStore(AdSourceFrenquency.class).get(r3);
        if (r4 != null) goto L6;
        return null;
    L6:
        NetWorkFrequencyUtils.NetworkFrequencyBean r0 = new NetWorkFrequencyUtils.NetworkFrequencyBean();
        r0.setHourTime(r4.getHourTime());
        r0.setDayTime(r4.getDayTime());
        r0.setDayCount(r4.getDayCount());
        r0.setHourCount(r4.getHourCount());
        r0.setShowTime(r4.getShowTime());
        r0.setCapping_day(r4.getCapping_day());
        r0.setCapping_hour(r4.getCapping_hour());
        r0.setPacing_min(r4.getPacing_min());
        return r0;
    }

    public static ConfigResponse getLocalConfigResponse(String r1, boolean r2) {
        AdUnitConfig r3 = (AdUnitConfig) getStore(AdUnitConfig.class).get(r1);
        if (r3 == null) goto L10;
        if (r2 == false) goto L9;
        if (checkVersion(r3.getVersion_name()) == false) goto L9;
        return null;
    L9:
        return (ConfigResponse) fromJson(r3.getBean(), ConfigResponse.class);
    L10:
        return null;
    }

    public static String getLocalKeyEntity(String r1) {
        KVEntity r2 = (KVEntity) getStore(KVEntity.class).get(r1);
        if (r2 != null) goto L5;
        String r3 = null;
    L6:
        if (r3 != null) goto L8;
        return null;
    L8:
        return r3;
    L5:
        r3 = r2.getValue();
        goto L6
    }

    public static TPOpenResponse getLocalTPOpenResponse(boolean r3) {
        KVEntity r0 = (KVEntity) getStore(KVEntity.class).get(TPOpenResponse.class.getName());
        if (r0 != null) goto L5;
        TPOpenResponse r1 = null;
    L6:
        if (r1 == null) goto L12;
        if (r3 == true) goto L9;
    L11:
        return r1;
    L9:
        if (checkVersion(r1.getVersion_name()) == false) goto L11;
    L12:
        return null;
    L5:
        r1 = (TPOpenResponse) fromJson(r0.getValue(), TPOpenResponse.class);
        goto L6
    }

    public static NetWorkFrequencyUtils.NetworkFrequencyBean getNetworkFrequency(String r2, boolean r3) {
        AdSourceFrenquency r4 = (AdSourceFrenquency) getStore(AdSourceFrenquency.class).get(r2);
        if (r4 == null) goto L10;
        if (r3 == true) goto L6;
    L8:
        LogUtil.ownShow("StoreManager GroupFrequency - get == " + r4);
        NetWorkFrequencyUtils.NetworkFrequencyBean r5 = new NetWorkFrequencyUtils.NetworkFrequencyBean();
        r5.setHourTime(r4.getHourTime());
        r5.setDayTime(r4.getDayTime());
        r5.setDayCount(r4.getDayCount());
        r5.setHourCount(r4.getHourCount());
        r5.setShowTime(r4.getShowTime());
        r5.setCapping_day(r4.getCapping_day());
        r5.setCapping_hour(r4.getCapping_hour());
        r5.setPacing_min(r4.getPacing_min());
        return r5;
    L6:
        if (checkVersion(r4.getVersion_name()) == false) goto L8;
        return null;
    L10:
        return null;
    }

    public static Pair<String[], String[]> getSimplifyEvent(int r7) {
        List r8 = getStore(EventSimplify.class).getList(r7);
        if (r8 != null) goto L5;
        return null;
    L5:
        if (r8.size() == 0) goto L14;
        int r0 = r8.size();
        String[] r1 = new String[r0];
        String[] r2 = new String[r0];
        Pair<String[], String[]> r3 = new Pair(r1, r2);
        int r4 = 0;
    L8:
        if (r4 >= r0) goto L10;
        EventSimplify r5 = (EventSimplify) r8.get(r4);
        r1[r4] = r5.getId();
        r2[r4] = r5.getContent();
        r4 = r4 + 1;
        goto L8
    L10:
        return r3;
    L14:
        return null;
    }

    public static int getSimplifyEventCount() {
        return getStore(EventSimplify.class).count();
    }

    private static <T> Store<String, T> getStore(Class<T> r1) {
        if (storeProvider != null) goto L6;
        init(GlobalTradPlus.getInstance().getContext());
    L6:
        return (Store<String, T>) storeProvider.getStore(r1);
    }

    public static Pair<String[], String[]> getTracksContent(int r6) {
        List r7 = getStore(Tracks.class).getList(r6);
        if (r7 != null) goto L5;
        return null;
    L5:
        if (r7.size() == 0) goto L15;
        int r0 = r7.size();
        String[] r1 = new String[r0];
        String[] r2 = new String[r0];
        int r3 = 0;
    L8:
        if (r3 >= r0) goto L11;
        Tracks r4 = (Tracks) r7.get(r3);
        r1[r3] = r4.getId();
        r2[r3] = r4.getContent();
        r3 = r3 + 1;
        goto L8
    L11:
        return new Pair(r1, r2);
    L15:
        return null;
    }

    public static String getTracksContent(String r1) {
        Tracks r2 = (Tracks) getStore(Tracks.class).get(r1);
        if (r2 != null) goto L5;
        return null;
    L5:
        if (TextUtils.isEmpty(r2.getContent()) == false) goto L8;
        return null;
    L8:
        return r2.getContent();
    }

    public static UserValueInfo getUvaConfigByUid(String r1) {
        UvaEcpmConfig r2 = (UvaEcpmConfig) getStore(UvaEcpmConfig.class).get(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return (UserValueInfo) fromJson(r2.getBean(), UserValueInfo.class);
    }

    public static String getVersionName() {
        return BuildConfig.VERSION_NAME;
    }

    public static void init(Context r2) {
        if (storeProvider == null) goto L5;
        return;
    L5:
        monitor-enter(StoreManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (storeProvider != null) goto L9;
        storeProvider = DBStoreProvider.create(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(StoreManager.class);     // Catch: Throwable -> L11
    }

    public static boolean needShowAd(String r10) {
        Store r0 = getStore(AdUnitFrenquency.class);
        AdUnitFrenquency r11 = (AdUnitFrenquency) r0.get(r10);
        if (r11 != null) goto L5;
    L17:
        return true;
    L5:
        if (r11.getTime_limit() == (-1)) goto L17;
        if (r11.getTime() == (-1)) goto L17;
        long r2 = System.currentTimeMillis();
        if (((r2 - r11.getShow_time()) / 60000) < r11.getTime()) goto L14;
        r11.setLoad_time(r2);
        r11.setShow_count(0);
        r0.save(new AdUnitFrenquency[]{r11});
        return true;
    L14:
        if (r11.getTime_limit() <= r11.getShow_count()) goto L16;
        return true;
    L16:
        return false;
    }

    public static void removeAdxEvent(String[] r1) {
        getStore(EventAdx.class).delete(r1);
    }

    public static void removeCrossEvent(String[] r1) {
        getStore(EventCross.class).delete(r1);
    }

    public static void removeEvent(String[] r1) {
        getStore(Event.class).delete(r1);
    }

    public static void removeSimplifyEvent(String[] r1) {
        getStore(EventSimplify.class).delete(r1);
    }

    public static void removeTracks(String r3) {
        getStore(Tracks.class).delete(new String[]{r3});
    }

    public static void saveAdxEvent(Object r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventAdx r0 = new EventAdx();
        r0.setId(UUID.randomUUID().toString());
        r0.setContent(toJson(r3));
        getStore(EventAdx.class).save(new EventAdx[]{r0});
    }

    public static Pair<String[], String[]> saveAdxEventJSONArray(JSONArray r7) {
        if (r7 != null) goto L4;
        return null;
    L4:
        if (r7.length() == 0) goto L20;
        int r0 = r7.length();
        EventAdx[] r1 = new EventAdx[r7.length()];
        String[] r2 = new String[r0];
        String[] r3 = new String[r0];
        int r4 = 0;
        int r5 = r7.length();
    L7:
        if (r4 >= r5) goto L11;
        EventAdx r6 = new EventAdx();
        r6.setId(UUID.randomUUID().toString());
        r2[r4] = r6.getId();
        r6.setContent(toJson(r7.get(r4)));     // Catch: Exception -> L15
    L10:
        r3[r4] = r6.getContent();
        r1[r4] = r6;
        r4 = r4 + 1;
        goto L7
    L11:
        getStore(EventAdx.class).save(r1);
        return new Pair(r2, r3);
    L20:
        return null;
    }

    public static void saveConfigResponse(String r2, ConfigResponse r3) {
        AdUnitConfig r0 = new AdUnitConfig();
        r0.setId(r2);
        r0.setVersion_name(getVersionName());
        r0.setBean(toJson(r3));
        getStore(AdUnitConfig.class).save(new AdUnitConfig[]{r0});
    }

    public static void saveCrossEvent(EventBaseRequest r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventCross r0 = new EventCross();
        r0.setId(UUID.randomUUID().toString());
        r0.setContent(toJson(r3));
        getStore(EventCross.class).save(new EventCross[]{r0});
    }

    public static Pair<String[], String[]> saveCrossEventJSONArray(JSONArray r7) {
        if (r7 != null) goto L4;
        return null;
    L4:
        if (r7.length() == 0) goto L20;
        int r0 = r7.length();
        EventCross[] r1 = new EventCross[r7.length()];
        String[] r2 = new String[r0];
        String[] r3 = new String[r0];
        int r4 = 0;
        int r5 = r7.length();
    L7:
        if (r4 >= r5) goto L11;
        EventCross r6 = new EventCross();
        r6.setId(UUID.randomUUID().toString());
        r2[r4] = r6.getId();
        r6.setContent(toJson(r7.get(r4)));     // Catch: Exception -> L15
    L10:
        r3[r4] = r6.getContent();
        r1[r4] = r6;
        r4 = r4 + 1;
        goto L7
    L11:
        getStore(EventCross.class).save(r1);
        return new Pair(r2, r3);
    L20:
        return null;
    }

    public static void saveEvent(BaseRequest r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Event r0 = new Event();
        r0.setId(UUID.randomUUID().toString());
        r0.setContent(toJson(r3));
        getStore(Event.class).save(new Event[]{r0});
    }

    public static Pair<String[], String[]> saveEventJSONArray(JSONArray r7) {
        if (r7 != null) goto L4;
        return null;
    L4:
        if (r7.length() == 0) goto L20;
        int r0 = r7.length();
        Event[] r1 = new Event[r0];
        String[] r2 = new String[r0];
        String[] r3 = new String[r0];
        int r4 = 0;
    L7:
        if (r4 >= r0) goto L11;
        Event r5 = new Event();
        r5.setId(UUID.randomUUID().toString());
        r2[r4] = r5.getId();
        r5.setContent(toJson(r7.get(r4)));     // Catch: Exception -> L15
    L10:
        r3[r4] = r5.getContent();
        r1[r4] = r5;
        r4 = r4 + 1;
        goto L7
    L11:
        getStore(Event.class).save(r1);
        return new Pair(r2, r3);
    L20:
        return null;
    }

    public static void saveFrequency(String r13, ConfigResponse.FrequencyBean r14) {
        Store r1 = getStore(AdUnitFrenquency.class);
        AdUnitFrenquency r2 = (AdUnitFrenquency) r1.get(r13);
        if (r14 != null) goto L8;
        if (r2 == null) goto L25;
        r1.delete(new String[]{r13});
        return;
    L25:
        return;
    L8:
        if (r14.getCapping_day() <= 0) goto L10;
    L22:
        if (r2 == null) goto L26;
        r2.setTime_limit(-1);
        r2.setTime(-1);
        LogUtil.ownShow("StoreManager adUnitFrequency - save == " + r2.toString(), "TPFrequency");
        getStore(AdUnitFrenquency.class).save(new AdUnitFrenquency[]{r2});
        return;
    L26:
        return;
    L10:
        if (r14.getCapping_hour() > 0) goto L22;
        if (r14.getPacing_min() > 0) goto L22;
        long r7 = System.currentTimeMillis();
        if (r2 != null) goto L18;
        r2 = new AdUnitFrenquency();
        r2.setId(r13);
        r2.setLoad_time(r7);
        r2.setShow_time(r7);
    L20:
        r2.setTime_limit(r14.getLimit());
        r2.setTime(r14.getTime());
        r2.setVersion_name(getVersionName());
        LogUtil.ownShow("StoreManager adUnitFrequency - save == " + r2.toString(), "TPFrequency");
        getStore(AdUnitFrenquency.class).save(new AdUnitFrenquency[]{r2});
        return;
    L18:
        if (((r7 - r2.getShow_time()) / 60000) < r2.getTime()) goto L20;
        r2.setShow_time(r7);
        r2.setShow_count(0);
        goto L20
    }

    public static void saveGroupFrequency(String r3, NetWorkFrequencyUtils.NetworkFrequencyBean r4) {
        AdSourceFrenquency r0 = new AdSourceFrenquency();
        r0.setId(r3);
        r0.setVersion_name(getVersionName());
        r0.setDayTime(r4.getDayTime());
        r0.setHourTime(r4.getHourTime());
        r0.setHourCount(r4.getHourCount());
        r0.setDayCount(r4.getDayCount());
        r0.setShowTime(r4.getShowTime());
        r0.setCapping_day(r4.getCapping_day());
        r0.setCapping_hour(r4.getCapping_hour());
        r0.setPacing_min(r4.getPacing_min());
        LogUtil.ownShow("StoreManager GroupFrequency - save == " + r4.toString(), "TPFrequency");
        getStore(AdSourceFrenquency.class).save(new AdSourceFrenquency[]{r0});
    }

    public static void saveKeyEntity(String r2, String r3) {
        KVEntity r0 = new KVEntity();
        r0.setKey(r2);
        r0.setValue(r3);
        r0.setType(r2);
        getStore(KVEntity.class).save(new KVEntity[]{r0});
    }

    public static void saveNetworkFrequency(String r3, NetWorkFrequencyUtils.NetworkFrequencyBean r4) {
        AdSourceFrenquency r0 = new AdSourceFrenquency();
        r0.setId(r3);
        r0.setVersion_name(getVersionName());
        r0.setDayTime(r4.getDayTime());
        r0.setHourTime(r4.getHourTime());
        r0.setHourCount(r4.getHourCount());
        r0.setDayCount(r4.getDayCount());
        r0.setShowTime(r4.getShowTime());
        r0.setCapping_day(r4.getCapping_day());
        r0.setCapping_hour(r4.getCapping_hour());
        r0.setPacing_min(r4.getPacing_min());
        getStore(AdSourceFrenquency.class).save(new AdSourceFrenquency[]{r0});
    }

    public static void saveSimplifyEvent(SimplifyEvent r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventSimplify r0 = new EventSimplify();
        r0.setId(UUID.randomUUID().toString());
        r0.setContent(toJson(r3));
        getStore(EventSimplify.class).save(new EventSimplify[]{r0});
    }

    public static Pair<String[], String[]> saveSimplifyEventJSONArray(JSONArray r7) {
        if (r7 != null) goto L4;
        return null;
    L4:
        if (r7.length() == 0) goto L20;
        int r0 = r7.length();
        EventSimplify[] r1 = new EventSimplify[r0];
        String[] r2 = new String[r0];
        String[] r3 = new String[r0];
        int r4 = 0;
    L7:
        if (r4 >= r0) goto L11;
        EventSimplify r5 = new EventSimplify();
        r5.setId(UUID.randomUUID().toString());
        r2[r4] = r5.getId();
        r5.setContent(toJson(r7.get(r4)));     // Catch: Exception -> L15
    L10:
        r3[r4] = r5.getContent();
        r1[r4] = r5;
        r4 = r4 + 1;
        goto L7
    L11:
        getStore(EventSimplify.class).save(r1);
        return new Pair(r2, r3);
    L20:
        return null;
    }

    public static void saveTPOpenResponse(TPOpenResponse r3) {
        r3.setCreate_time(System.currentTimeMillis());
        r3.setVersion_name(getVersionName());
        KVEntity r0 = new KVEntity();
        r0.setKey(r3.getClass().getName());
        r0.setValue(toJson(r3));
        r0.setType(r3.getClass().getName());
        getStore(KVEntity.class).save(new KVEntity[]{r0});
    }

    public static void saveTrack(Pair<String[], String[]> r5) {
        int r0 = ((String[]) r5.first).length;
        Tracks[] r1 = new Tracks[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        Tracks r3 = new Tracks();
        r3.setId(((String[]) r5.first)[r2]);
        r3.setUrl(((String[]) r5.first)[r2]);
        Object r4 = r5.second;
        if (r4 == null) goto L7;
        r3.setContent(((String[]) r4)[r2]);
    L7:
        r1[r2] = r3;
        r2 = r2 + 1;
        goto L3
    L8:
        getStore(Tracks.class).save(r1);
    }

    public static void saveUvaConfig(String r2, UserValueInfo r3) {
        UvaEcpmConfig r0 = new UvaEcpmConfig();
        r0.setId(r2);
        r0.setShow_ecpm(toJson(r3.getImpressionEcpm()));
        r0.setUva_ecpm(String.valueOf(r3.getUvaEcpm()));
        r0.setBean(toJson(r3));
        getStore(UvaEcpmConfig.class).save(new UvaEcpmConfig[]{r0});
    }

    private static String toJson(Object r1) {
        if ((r1 instanceof JSONObject) == false) goto L7;
        return r1.toString();
    L7:
        return JSONHelper.toJSON(r1);
    }
}
