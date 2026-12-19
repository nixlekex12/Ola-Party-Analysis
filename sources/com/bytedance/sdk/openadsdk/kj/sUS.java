package com.bytedance.sdk.openadsdk.kj;

import android.content.Context;
import android.hardware.SensorEventListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sUS {
    private SensorEventListener Jd;
    private SensorEventListener NB;
    private WeakReference<so> icD;
    private Context pvs;
    private SensorEventListener sUS;
    private Map<String, pvs> vG;
    private SensorEventListener yiw;

    interface pvs {
        JSONObject pvs(JSONObject r1) throws Throwable;
    }

    public sUS(so r2) {
        this.vG = new HashMap();
        this.Jd = new AnonymousClass1(this);
        this.NB = new AnonymousClass12(this);
        this.sUS = new AnonymousClass23(this);
        this.yiw = new AnonymousClass34(this);
        this.pvs = r2.pvs();
        this.icD = new WeakReference(r2);
        vG();
    }

    static /* synthetic */ SensorEventListener Jd(sUS r0) {
        return r0.Jd;
    }

    private so Jd() {
        WeakReference<so> r0 = this.icD;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    static /* synthetic */ SensorEventListener NB(sUS r0) {
        return r0.NB;
    }

    private com.bytedance.sdk.openadsdk.kj.pvs NB() {
        so r0 = Jd();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.vA();
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.kj.pvs icD(sUS r0) {
        return r0.NB();
    }

    static /* synthetic */ so pvs(sUS r0) {
        return r0.Jd();
    }

    static /* synthetic */ SensorEventListener sUS(sUS r0) {
        return r0.sUS;
    }

    static /* synthetic */ Context vG(sUS r0) {
        return r0.pvs;
    }

    private void vG() {
        this.vG.put("adInfo", new AnonymousClass45(this));
        this.vG.put("appInfo", new AnonymousClass56(this));
        this.vG.put("playableSDKInfo", new AnonymousClass61(this));
        this.vG.put("subscribe_app_ad", new AnonymousClass62(this));
        this.vG.put("download_app_ad", new AnonymousClass63(this));
        this.vG.put("isViewable", new AnonymousClass2(this));
        this.vG.put("getVolume", new AnonymousClass3(this));
        this.vG.put("getScreenSize", new AnonymousClass4(this));
        this.vG.put("start_accelerometer_observer", new AnonymousClass5(this));
        this.vG.put("close_accelerometer_observer", new AnonymousClass6(this));
        this.vG.put("start_gyro_observer", new AnonymousClass7(this));
        this.vG.put("close_gyro_observer", new AnonymousClass8(this));
        this.vG.put("start_accelerometer_grativityless_observer", new AnonymousClass9(this));
        this.vG.put("close_accelerometer_grativityless_observer", new AnonymousClass10(this));
        this.vG.put("start_rotation_vector_observer", new AnonymousClass11(this));
        this.vG.put("close_rotation_vector_observer", new AnonymousClass13(this));
        this.vG.put("device_shake", new AnonymousClass14(this));
        this.vG.put("device_shake_short", new AnonymousClass15(this));
        this.vG.put("playable_style", new AnonymousClass16(this));
        this.vG.put("sendReward", new AnonymousClass17(this));
        this.vG.put("webview_time_track", new AnonymousClass18(this));
        this.vG.put("playable_event", new AnonymousClass19(this));
        this.vG.put("reportAd", new AnonymousClass20(this));
        this.vG.put("close", new AnonymousClass21(this));
        this.vG.put("openAdLandPageLinks", new AnonymousClass22(this));
        this.vG.put("get_viewport", new AnonymousClass24(this));
        this.vG.put("jssdk_load_finish", new AnonymousClass25(this));
        this.vG.put("playable_material_render_result", new AnonymousClass26(this));
        this.vG.put("detect_change_playable_click", new AnonymousClass27(this));
        this.vG.put("check_camera_permission", new AnonymousClass28(this));
        this.vG.put("check_external_storage", new AnonymousClass29(this));
        this.vG.put("playable_open_camera", new AnonymousClass30(this));
        this.vG.put("playable_pick_photo", new AnonymousClass31(this));
        this.vG.put("playable_download_media_in_photos", new AnonymousClass32(this));
        this.vG.put("playable_preventTouchEvent", new AnonymousClass33(this));
        this.vG.put("playable_settings_info", new AnonymousClass35(this));
        this.vG.put("playable_load_main_scene", new AnonymousClass36(this));
        this.vG.put("playable_enter_section", new AnonymousClass37(this));
        this.vG.put("playable_end", new AnonymousClass38(this));
        this.vG.put("playable_finish_play_playable", new AnonymousClass39(this));
        this.vG.put("playable_transfrom_module_show", new AnonymousClass40(this));
        this.vG.put("playable_transfrom_module_change_color", new AnonymousClass41(this));
        this.vG.put("playable_set_scroll_rect", new AnonymousClass42(this));
        this.vG.put("playable_click_area", new AnonymousClass43(this));
        this.vG.put("playable_real_play_start", new AnonymousClass44(this));
        this.vG.put("playable_material_first_frame_show", new AnonymousClass46(this));
        this.vG.put("playable_stuck_check_pong", new AnonymousClass47(this));
        this.vG.put("playable_material_adnormal_mask", new AnonymousClass48(this));
        this.vG.put("playable_long_press_panel", new AnonymousClass49(this));
        this.vG.put("playable_alpha_player_play", new AnonymousClass50(this));
        this.vG.put("playable_transfrom_module_highlight", new AnonymousClass51(this));
        this.vG.put("playable_send_click_event", new AnonymousClass52(this));
        this.vG.put("playable_query_media_permission_declare", new AnonymousClass53(this));
        this.vG.put("playable_query_media_permission_enable", new AnonymousClass54(this));
        this.vG.put("playable_apply_media_permission", new AnonymousClass55(this));
        this.vG.put("playable_start_kws", new AnonymousClass57(this));
        this.vG.put("playable_close_kws", new AnonymousClass58(this));
        this.vG.put("playable_video_preload_task_add", new AnonymousClass59(this));
        this.vG.put("playable_video_preload_task_cancel", new AnonymousClass60(this));
    }

    static /* synthetic */ SensorEventListener yiw(sUS r0) {
        return r0.yiw;
    }

    public void icD() {
        Wyp.pvs(this.pvs, this.Jd);
        Wyp.pvs(this.pvs, this.NB);
        Wyp.pvs(this.pvs, this.sUS);
        Wyp.pvs(this.pvs, this.yiw);
    }

    public Set<String> pvs() {
        return this.vG.keySet();
    }

    public JSONObject pvs(String r2, JSONObject r3) {
        pvs r4 = this.vG.get(r2);     // Catch: Throwable -> L8
        if (r4 != null) goto L7;
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L8
        r5.put("code", -1);     // Catch: Throwable -> L8
        return r5;
    L7:
        return r4.pvs(r3);
    L8:
        th = move-exception;
        yiw.pvs("PlayableJsBridge", "invoke error", th);
        return null;
    }
}
