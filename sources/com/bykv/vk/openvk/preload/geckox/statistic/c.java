package com.bykv.vk.openvk.preload.geckox.statistic;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.h;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static Integer a(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        if (r1.isEmpty() == false) goto L7;
        return null;
    L7:
        return Integer.valueOf(r1.size());
    }

    private static JSONObject a(StatisticModel.PackageStatisticModel r6, Common r7) throws Exception {
        JSONObject r0 = new JSONObject();
        r0.put("params_for_special", "gecko");
        r0.put("region", r7.region);
        r0.put("err_code", r6.errCode);
        r0.put("err_msg", r6.errMsg);
        r0.put(HianalyticsBaseData.SDK_VERSION, r7.sdkVersion);
        r0.put("access_key", r6.accessKey);
        r0.put("stats_type", r6.statsType);
        r0.put("device_id", r7.deviceId);
        Long r1 = r6.patchId;
        long r2 = 0;
        if (r1 != null) goto L5;
        long r4 = 0;
    L6:
        r0.put("patch_id", r4);
        r0.put("group_name", r6.groupName);
        r0.put("os", r7.os);
        r0.put("app_version", r7.appVersion);
        r0.put("device_model", r7.deviceModel);
        r0.put("channel", r6.channel);
        Long r3 = r6.id;
        if (r3 != null) goto L9;
        long r5 = 0;
    L10:
        r0.put("id", r5);
        r0.put("ac", r7.ac);
        Integer r8 = r6.downloadRetryTimes;
        if (r8 != null) goto L13;
        int r9 = 0;
    L14:
        r0.put("download_retry_times", r9);
        String r10 = r6.downloadUrl;
        Object r11 = "";
        if (r10 != null) goto L17;
        r10 = "";
    L17:
        r0.put("download_url", r10);
        r0.put("download_duration", r6.downloadDuration);
        List<StatisticModel.PackageStatisticModel.DownloadFailRecords> r12 = r6.downloadFailRecords;
        if (r12 == null) goto L21;
        r11 = r12;
    L21:
        r0.put("download_fail_records", r11);
        r0.put("log_id", r6.logId);
        Long r13 = r6.activeCheckDuration;
        if (r13 != null) goto L24;
        long r14 = 0;
    L25:
        r0.put("active_check_duration", r14);
        Long r15 = r6.applyDuration;
        if (r15 == null) goto L29;
        r2 = r15.longValue();
    L29:
        r0.put("apply_duration", r2);
        return r0;
    L24:
        r14 = r13.longValue();
        goto L25
    L13:
        r9 = r8.intValue();
        goto L14
    L9:
        r5 = r3.longValue();
        goto L10
    L5:
        r4 = r1.longValue();
        goto L6
    }

    public static void a(com.bykv.vk.openvk.preload.geckox.b r5, a r6) {
        StatisticModel r7 = b(r5, r6);
        if (r7 == null) goto L30;
        List<StatisticModel.PackageStatisticModel> r0 = r7.packages;
        if (r0 == null) goto L32;
        IStatisticMonitor r1 = r5.c;
        if (r1 == null) goto L17;
        Iterator<StatisticModel.PackageStatisticModel> r2 = r0.iterator();     // Catch: Throwable -> L14
    L11:
        if (r2.hasNext() == false) goto L17;
        r1.upload("geckosdk_update_stats", a(r2.next(), r7.f838common));     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        GeckoLogger.w("gecko-debug-tag", "UploadStatistic.upload:", th);
    L17:
        if (r5.o == false) goto L31;
        String r8 = com.bykv.vk.openvk.preload.geckox.c.b.a().a.a(r7);     // Catch: Throwable -> L23
        if (TextUtils.isEmpty(r8) == false) goto L21;
        return;
    L21:
        a(r5, r8);     // Catch: Throwable -> L23
        return;
    L33:
        return;
    L31:
        return;
    L32:
        return;
    }

    public static void a(com.bykv.vk.openvk.preload.geckox.b r2, com.bykv.vk.openvk.preload.geckox.statistic.model.b r3) {
        IStatisticMonitor r0 = r2.c;
        if (r0 == null) goto L11;
        r0.upload("geckosdk_query_pkgs", b(r2, r3));     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        GeckoLogger.w("gecko-debug-tag", "UploadStatistic.upload:", th);
        return;
    }

    private static void a(final com.bykv.vk.openvk.preload.geckox.b r3, final String r4) {
        final String r0 = "https://" + r3.k + "/gecko/server/packages/stats";
        com.bykv.vk.openvk.preload.geckox.b.a().execute(new AnonymousClass1(r3, r0, r4));
    }

    private static void a(com.bykv.vk.openvk.preload.geckox.statistic.model.a r5, List<StatisticModel.PackageStatisticModel> r6) {
        if (r5.B == true) goto L5;
    L12:
        StatisticModel.PackageStatisticModel r0 = new StatisticModel.PackageStatisticModel();
        r6.add(r0);
        r0.statsType = 1;
        r0.accessKey = r5.a;
        r0.groupName = r5.b;
        r0.channel = r5.c;
        r0.ac = r5.p;
        r0.id = r5.r;
        r0.downloadRetryTimes = a(r5.w);
        r0.downloadUrl = r5.v;
        r0.downloadFailRecords = b(r5.w);
        if (r5.B == true) goto L21;
        r0.errCode = "300";
        List<StatisticModel.PackageStatisticModel.DownloadFailRecords> r7 = r5.w;
        if (r7 != null) goto L17;
        return;
    L17:
        if (r7.isEmpty() == true) goto L25;
        r0.errMsg = r5.w.get(0).reason;
        return;
    L25:
        return;
    L21:
        if (r5.C == true) goto L26;
        r0.errCode = "450";
        r0.errMsg = r5.E;
        return;
    L26:
        return;
    L5:
        if (r5.C == false) goto L12;
        StatisticModel.PackageStatisticModel r1 = new StatisticModel.PackageStatisticModel();
        r6.add(r1);
        r1.statsType = 0;
        r1.accessKey = r5.a;
        r1.groupName = r5.b;
        r1.channel = r5.c;
        r1.ac = r5.p;
        r1.id = r5.r;
        r1.downloadRetryTimes = a(r5.w);
        r1.downloadUrl = r5.v;
        r1.downloadFailRecords = b(r5.w);
        r1.downloadDuration = Long.valueOf(r5.y - r5.x);
        if (r5.D == false) goto L10;
        StatisticModel.PackageStatisticModel r2 = new StatisticModel.PackageStatisticModel();
        r6.add(r2);
        r2.accessKey = r5.a;
        r2.groupName = r5.b;
        r2.statsType = 2;
        r2.id = r5.r;
        r2.channel = r5.c;
        r2.activeCheckDuration = Long.valueOf(r5.z - r5.y);
        r2.applyDuration = Long.valueOf(r5.A - r5.z);
        return;
    L10:
        StatisticModel.PackageStatisticModel r3 = new StatisticModel.PackageStatisticModel();
        r6.add(r3);
        r3.statsType = 3;
        r3.accessKey = r5.a;
        r3.groupName = r5.b;
        r3.errCode = "500";
        r3.id = r5.r;
        r3.channel = r5.c;
        r3.errMsg = r5.F;
    }

    private static StatisticModel b(com.bykv.vk.openvk.preload.geckox.b r10, a r11) {
        ArrayList r0 = new ArrayList();
        Iterator<com.bykv.vk.openvk.preload.geckox.statistic.model.a> r12 = r11.a().iterator();
    L4:
        if (r12.hasNext() == false) goto L32;
        com.bykv.vk.openvk.preload.geckox.statistic.model.a r1 = r12.next();
        if (r1.d != null) goto L10;
        if (r1.f != 0) goto L10;
    L16:
        a(r1, r0);
    L10:
        if (r1.h == false) goto L22;
        if (r1.i == false) goto L22;
        StatisticModel.PackageStatisticModel r2 = new StatisticModel.PackageStatisticModel();
        r0.add(r2);
        r2.statsType = 100;
        r2.groupName = r1.b;
        r2.accessKey = r1.a;
        r2.channel = r1.c;
        r2.ac = r1.p;
        r2.id = r1.r;
        r2.patchId = r1.q;
        r2.downloadRetryTimes = a(r1.e);
        r2.downloadUrl = r1.d;
        r2.downloadFailRecords = b(r1.e);
        r2.downloadDuration = Long.valueOf(r1.g - r1.f);
        if (r1.j == false) goto L15;
        if (r1.k == false) goto L20;
        StatisticModel.PackageStatisticModel r3 = new StatisticModel.PackageStatisticModel();
        r0.add(r3);
        r3.accessKey = r1.a;
        r3.groupName = r1.b;
        r3.statsType = Integer.valueOf(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        r3.patchId = r1.q;
        r3.id = r1.r;
        r3.channel = r1.c;
        r3.activeCheckDuration = Long.valueOf(r1.n - r1.g);
        r3.applyDuration = Long.valueOf(r1.o - r1.n);
        goto L4
    L20:
        StatisticModel.PackageStatisticModel r4 = new StatisticModel.PackageStatisticModel();
        r0.add(r4);
        r4.accessKey = r1.a;
        r4.groupName = r1.b;
        r4.statsType = 103;
        r4.errCode = "501";
        r4.channel = r1.c;
        r4.patchId = r1.q;
        r4.id = r1.r;
        String r5 = r1.u;
    L21:
        r4.errMsg = r5;
        goto L16
    L15:
        StatisticModel.PackageStatisticModel r6 = new StatisticModel.PackageStatisticModel();
        r0.add(r6);
        r6.statsType = 100;
        r6.channel = r1.c;
        r6.errCode = "403";
        r6.errMsg = r1.t;
        r6.ac = r1.p;
        r6.patchId = r1.q;
        r6.id = r1.r;
        r6.downloadRetryTimes = a(r1.e);
        r6.downloadUrl = r1.d;
        r6.downloadFailRecords = b(r1.e);
    L22:
        r4 = new StatisticModel.PackageStatisticModel();
        r0.add(r4);
        r4.statsType = 101;
        r4.accessKey = r1.a;
        r4.groupName = r1.b;
        r4.channel = r1.c;
        r4.ac = r1.p;
        r4.patchId = r1.q;
        r4.id = r1.r;
        r4.downloadRetryTimes = a(r1.e);
        r4.downloadUrl = r1.d;
        r4.downloadFailRecords = b(r1.e);
        if (r1.h == true) goto L30;
        r4.errCode = "301";
        List<StatisticModel.PackageStatisticModel.DownloadFailRecords> r7 = r1.e;
        if (r7 == null) goto L16;
        if (r7.isEmpty() == true) goto L16;
        r5 = r1.e.get(0).reason;
        goto L21
    L30:
        if (r1.i == true) goto L16;
        r4.errCode = "402";
        r5 = r1.s;
        goto L21
    L32:
        Context r13 = r10.a;
        r0.addAll(com.bykv.vk.openvk.preload.geckox.a.b.a(r13).a());
        if (r0.isEmpty() == false) goto L36;
        return null;
    L36:
        String r8 = com.bykv.vk.openvk.preload.geckox.utils.a.b(r13);
        String r9 = h.a(r13);
        Common r14 = new Common(r10.h.longValue(), r10.i, r10.j, r8, r9, r10.m, r10.l);
        StatisticModel r15 = new StatisticModel();
        r15.f838common = r14;
        r15.packages = r0;
        String r16 = UUID.randomUUID().toString();
        Iterator r17 = r0.iterator();
    L38:
        if (r17.hasNext() == false) goto L40;
        ((StatisticModel.PackageStatisticModel) r17.next()).logId = r16;
        goto L38
    L40:
        return r15;
    }

    private static List<StatisticModel.PackageStatisticModel.DownloadFailRecords> b(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        if (r1.isEmpty() == true) goto L9;
        return r1;
    L9:
        return null;
    }

    private static JSONObject b(com.bykv.vk.openvk.preload.geckox.b r4, com.bykv.vk.openvk.preload.geckox.statistic.model.b r5) throws Exception {
        JSONObject r0 = new JSONObject();
        r0.put("params_for_special", "gecko");
        r0.put("device_id", r4.j);
        r0.put("os", 0);
        r0.put("app_version", r4.i);
        r0.put("api_version", "v3");
        r0.put("aid", r4.h.longValue());
        r0.put("x_tt_logid", r5.e);
        r0.put("http_status", r5.g);
        r0.put("err_msg", r5.d);
        if (TextUtils.isEmpty(r5.e) == false) goto L5;
        r0.put("deployments_info", r5.b);
        r0.put("local_info", r5.a);
        String r6 = r5.c;
    L6:
        r0.put("custom_info", r6);
        StringBuilder r7 = new StringBuilder();
        r7.append(Build.VERSION.SDK_INT);
        r0.put("os_version", r7.toString());
        r0.put("device_platform", "android");
        r0.put("device_model", Build.MODEL);
        r0.put("ac", r5.f);
        return r0;
    L5:
        r6 = "";
        r0.put("deployments_info", "");
        r0.put("local_info", "");
        goto L6
    }
}
