package com.yy.appbase.unifyconfig.config;

import android.os.Build;
import com.google.gson.annotations.SerializedName;
import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes5.dex */
public class r2 {

    @SerializedName("speak_guide_time")
    public long A;

    @SerializedName("memopt_playtab_recycletype")
    public int A0;

    @SerializedName("rate_channel_use_time_24h")
    public float A1;

    @SerializedName("feedback_http1")
    public boolean B;

    @SerializedName("memopt_playtab_recycle_reselect")
    public int B0;

    @SerializedName("rate_streak_win_count")
    public int B1;

    @SerializedName("feedback_timeout")
    public long C;

    @SerializedName("memopt_channelwin_recycletype")
    public int C0;

    @SerializedName("rate_play_game_type_count")
    public int C1;

    @SerializedName("report_af_click_gift_interval")
    public long D;

    @SerializedName("memopt_profilewin_recycletype")
    public int D0;

    @SerializedName("rate_bbs_post_count")
    public int D1;

    @SerializedName("rate_guide_switch")
    public boolean E;

    @SerializedName("memopt_playtab_leak_opt")
    public int E0;

    @SerializedName("rate_chat_frequent_threshold_count")
    public int E1;

    @SerializedName("rateG_guide_text")
    public boolean F;

    @SerializedName("memopt_mainpresent_opt")
    public int F0;

    @SerializedName("rate_bbs_unread_like_count")
    public int F1;

    @SerializedName("home_view_oom_switch")
    public boolean G;

    @SerializedName("memopt_minetab_recycle_opt")
    public int G0;

    @SerializedName("rate_continuous_login_day_count")
    public int G1;

    @SerializedName("family_detail_url")
    public String H;

    @SerializedName("memopt_channelservice_release")
    public int H0;

    @SerializedName("rate_receive_gift_masonry_count")
    public int H1;

    @SerializedName("radio_stay_time")
    public long I;

    @SerializedName("function_work_report")
    public int I0;

    @SerializedName("rate_send_im__to_person_count")
    public int I1;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @SerializedName("radio_guide_interval_time")
    public long f885J;

    @SerializedName("image_shader_opt")
    public int J0;

    @SerializedName("game_channel_guide_freeze_day")
    public int J1;

    @SerializedName("gp_account_id_close")
    public boolean K;

    @SerializedName("dialog_release_opt")
    public int K0;

    @SerializedName("hiido_sensor_monitor")
    public boolean K1;

    @SerializedName("fb_event_thread_close")
    public boolean L;

    @SerializedName("call_layout_remove_api")
    public int L0;

    @SerializedName("channel_list_popup_times")
    public int L1;

    @SerializedName("fb_login_disable_event_close")
    public boolean M;

    @SerializedName("recycle_unbind_layout")
    public int M0;

    @SerializedName("channel_list_remain_time")
    public int M1;

    @SerializedName("gp_ad_init_main_thread")
    public boolean N;

    @SerializedName("recycle_window")
    public int N0;

    @SerializedName("channel_invite_guide_max_people")
    public int N1;

    @SerializedName("link_tag_times")
    public int O;

    @SerializedName("recycle_game_window")
    public int O0;

    @SerializedName("rate_complain_page")
    public int O1;

    @SerializedName("link_tag_switch")
    public boolean P;

    @SerializedName("lrucache_clear_opt")
    public int P0;

    @SerializedName("rate_guide_show_type")
    public int P1;

    @SerializedName("web_uri_need_decode")
    public boolean Q;

    @SerializedName("lru_mem_item_size_opt")
    public int Q0;

    @SerializedName("hiido_log_enable")
    public boolean Q1;

    @SerializedName("gift_wall_switch")
    public boolean R;

    @SerializedName("radio_page_recycle")
    public int R0;

    @SerializedName("barrage_switch")
    public int R1;

    @SerializedName("close_act_device")
    public String S;

    @SerializedName("threadpool_queue_opt")
    public int S0;

    @SerializedName("radio_video_container_remove_sv")
    public boolean S1;

    @SerializedName("web_game_path_switch")
    public boolean T;

    @SerializedName("clear_anim_when_view_recycle2")
    public int T0;

    @SerializedName("verticalBias")
    public float T1;

    @SerializedName("game_close_no_mem")
    public boolean U;

    @SerializedName("window_release_delay_time")
    public int U0;

    @SerializedName("showPkGuide")
    public boolean U1;

    @SerializedName("translucent_bar_switch")
    public boolean V;

    @SerializedName("page_release_delay_time")
    public int V0;

    @SerializedName("enable_family_call")
    public boolean V1;

    @SerializedName("use_billing_sdk_v2")
    public boolean W;

    @SerializedName("window_image_release_delay_time")
    public int W0;

    @SerializedName("enable_atmosphere_tool")
    public boolean W1;

    @SerializedName("disable_fb_ad_init_use")
    public boolean X;

    @SerializedName("image_scale_switch")
    public int X0;

    @SerializedName("atmosphere_shop_url")
    public String X1;

    @SerializedName("gift_sdk_cache")
    public boolean Y;

    @SerializedName("image_global_scale_switch")
    public int Y0;

    @SerializedName("can_show_search_func_min_online")
    public int Y1;

    @SerializedName("disable_webview_replace_context")
    public boolean Z;

    @SerializedName("main_activity_resume_catch2")
    public boolean Z0;

    @SerializedName("hat_expire_runnable_time")
    public long Z1;

    @SerializedName("full_play_num")
    public int a;

    @SerializedName("disable_webview_inflater_context")
    public boolean a0;

    @SerializedName("main_activity_resume_hook")
    public boolean a1;

    @SerializedName("can_show_party_game_tab_in_im_page")
    public boolean a2;

    @SerializedName("often_play_user_days")
    public int b;

    @SerializedName("video_cover_support_switch")
    public boolean b0;

    @SerializedName("google_upload_connect_timeout")
    public int b1;

    @SerializedName("full_screen_by_url")
    public boolean b2;

    @SerializedName("often_play_user_times")
    public int c;

    @SerializedName("window_recycle")
    public boolean c0;

    @SerializedName("screen_share_cdn_enable")
    public boolean c1;

    @SerializedName("filter_duplicate_switch")
    public boolean c2;

    @SerializedName("mode_always_select")
    public boolean d;

    @SerializedName("window_swipe_gesture_switch")
    public boolean d0;

    @SerializedName("window_show_focus2")
    public boolean d1;

    @SerializedName("gift_expire_min_time")
    public long d2;

    @SerializedName("contact_quiz_switch")
    public int e;

    @SerializedName("phone_low_memory")
    public long e0;

    @SerializedName("home_offscreen_page_limit_enable")
    public boolean e1;

    @SerializedName("recharge_atm_url")
    public String e2;

    @SerializedName("match_gender_switch")
    public boolean f;

    @SerializedName("favourite_game_jump_switch")
    public boolean f0;

    @SerializedName("home_media_guide_window")
    public boolean f1;

    @SerializedName("advance_init_fb_sdk")
    public boolean f2;

    @SerializedName("recharge_switch")
    public boolean g;

    @SerializedName("nonforce_update_wait_time")
    public long g0;

    @SerializedName("livedata_event_intercept")
    public boolean g1;

    @SerializedName("init_fb_sdk_async")
    public boolean g2;

    @SerializedName("float_window_switch")
    public boolean h;

    @SerializedName("live_list_filling")
    public boolean h0;

    @SerializedName("web_game_patch")
    public boolean h1;

    @SerializedName("disable_proto_send_executor")
    public boolean h2;

    @SerializedName("wemeet_min_data_to_load")
    public int i;

    @SerializedName("game_over_guide_negative_show")
    public int i0;

    @SerializedName("disableGamePatch")
    public boolean i1;

    @SerializedName("home_back_flow_user_game_guide_A")
    public boolean j;

    @SerializedName("gift_res_check_md5")
    public boolean j0;

    @SerializedName("virtualscene_pre_join")
    public boolean j1;

    @SerializedName("sim_recharge_switch")
    public boolean k;

    @SerializedName("ipc_perf_opt")
    public boolean k0;

    @SerializedName("svga_lru_size_cache_opt")
    public boolean k1;

    @SerializedName("im_gift_switch")
    @Deprecated
    public boolean l;

    @SerializedName("web_window_reuse")
    public int l0;

    @SerializedName("svga_lru_size_cache_size_high")
    public int l1;

    @SerializedName("home_coins_game_group")
    public boolean m;

    @SerializedName("yytask_delay_use_mainthread")
    public int m0;

    @SerializedName("svga_lru_size_cache_size_normal")
    public int m1;

    @SerializedName("im_suggest_friend_switch")
    public boolean n;

    @SerializedName("yytask_max_thread_by_lowphone_two")
    public int n0;

    @SerializedName("logout_need_uid")
    public boolean n1;

    @SerializedName("firebase_switch")
    public boolean o;

    @SerializedName("yytask_max_thread_two")
    public int o0;

    @SerializedName("report_crash_webview_version")
    public boolean o1;

    @SerializedName("rn_switch")
    public boolean p;

    @SerializedName("yytask_blocking_queue_opt")
    public boolean p0;

    @SerializedName("is_new_web_window")
    public boolean p1;

    @SerializedName("game_ws_use_same_client")
    public boolean q;

    @SerializedName("close_facebook_fix")
    public boolean q0;

    @SerializedName("banned_warning_dialog_switch")
    public boolean q1;

    @SerializedName("show_tenor_report")
    public boolean r;

    @SerializedName("facebook_logout_tips")
    public String r0;

    @SerializedName("int_social_module_async")
    public boolean r1;

    @SerializedName("game_source_dialog")
    public boolean s;

    @SerializedName("facebook_account_remove_tips")
    public String s0;

    @SerializedName("modules_creator_type")
    public int s1;

    @SerializedName("game_source_limit_size")
    public int t;

    @SerializedName("nobel_card_guide_jump_url")
    public String t0;

    @SerializedName("channel_destroy_post_remove_view")
    public boolean t1;

    @SerializedName("pk_enter_switch")
    public boolean u;

    @SerializedName("dark_mode_report_switch")
    public boolean u0;

    @SerializedName("channel_open_list_count")
    public int u1;

    @SerializedName("im_audio_switch")
    public boolean v;

    @SerializedName("game_top_video_show_counts")
    public int v0;

    @SerializedName("rate_dialog_switch")
    public boolean v1;

    @SerializedName("channel_audio_switch")
    public boolean w;

    @SerializedName("okhttp_dispatcher_max_thread_by_lowphone")
    public int w0;

    @SerializedName("rate_dialog_freeze_interval")
    public int w1;

    @SerializedName("channel_challenge_switch")
    public boolean x;

    @SerializedName("webrequest_proxy_switch_on")
    public int x0;

    @SerializedName("rate_dialog_pop_limit")
    public int x1;

    @SerializedName("gift_all_switch")
    public boolean y;

    @SerializedName("memopt_windowimage_type")
    public int y0;

    @SerializedName("rate_play_game_num_counts")
    public int y1;

    @SerializedName("close_token_check")
    public boolean z;

    @SerializedName("memopt_hometab_recycletype")
    public int z0;

    @SerializedName("rate_channel_use_num_time")
    public float z1;

    public r2() {
        this.a = 50000;
        this.b = 7;
        this.c = 15;
        this.f = true;
        this.h = true;
        this.j = true;
        this.o = true;
        this.q = true;
        this.r = true;
        this.t = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.u = true;
        this.A = 1;
        this.E = true;
        this.F = true;
        this.G = true;
        this.H = "";
        this.I = 60;
        this.f885J = 300;
        this.O = 1;
        this.S = "";
        this.e0 = 2147483648L;
        this.f0 = true;
        this.g0 = 3000;
        this.h0 = true;
        this.i0 = 2;
        this.j0 = true;
        this.k0 = true;
        this.l0 = 1;
        this.m0 = 1;
        this.n0 = 25;
        this.o0 = 35;
        this.p0 = true;
        this.q0 = true;
        this.r0 = "";
        this.s0 = "";
        this.t0 = "";
        this.v0 = 10;
        this.w0 = 20;
        this.x0 = -1;
        this.y0 = -1;
        this.z0 = -1;
        this.A0 = -1;
        this.B0 = -1;
        this.C0 = -1;
        this.D0 = -1;
        this.E0 = -1;
        this.F0 = -1;
        this.G0 = -1;
        this.H0 = -1;
        this.I0 = -1;
        this.J0 = -1;
        this.K0 = -1;
        this.L0 = -1;
        this.M0 = -1;
        this.N0 = -1;
        this.O0 = -1;
        this.P0 = -1;
        this.Q0 = -1;
        this.R0 = -1;
        this.S0 = -1;
        this.T0 = -1;
        this.U0 = -1;
        this.V0 = -1;
        this.W0 = -1;
        this.X0 = -1;
        this.Y0 = -1;
        this.Z0 = true;
        this.a1 = true;
        this.b1 = 40;
        this.d1 = true;
        this.e1 = true;
        this.g1 = true;
        this.i1 = true;
        this.l1 = -1;
        this.m1 = -1;
        this.n1 = true;
        this.o1 = true;
        this.p1 = true;
        this.q1 = true;
        this.r1 = true;
        this.s1 = -1;
        this.t1 = true;
        this.u1 = 3;
        this.v1 = true;
        this.w1 = 7;
        this.x1 = 3;
        this.y1 = 30;
        this.z1 = 1.0f;
        this.A1 = 1.0f;
        this.B1 = 3;
        this.C1 = 3;
        this.D1 = 1;
        this.E1 = 10;
        this.F1 = 3;
        this.G1 = 3;
        this.I1 = 3;
        this.J1 = 7;
        this.K1 = true;
        this.L1 = 1;
        this.M1 = 15;
        this.N1 = 800;
        this.O1 = 1;
        this.P1 = 1;
        this.S1 = true;
        this.U1 = true;
        this.Y1 = 100;
        this.Z1 = -1;
        this.a2 = true;
        this.c2 = true;
        this.d2 = 432000;
        this.e2 = "";
        this.g2 = true;
        this.h2 = true;
    }

    private void a() {
        if (this.S.contains(Build.MANUFACTURER + " " + Build.MODEL) == false) goto L5;
        boolean r0 = true;
    L6:
        com.yy.base.utils.d1.u("close_channel_bottom_activity", r0);
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void b() {
        com.yy.base.env.l.v0 = this.q0;
        com.yy.base.env.l.u0 = this.k0;
        com.yy.base.env.k.a = this.l0;
        if (this.m0 != 1) goto L5;
        boolean r0 = true;
    L6:
        com.yy.base.utils.d1.u("delayusemainthread", r0);
        com.yy.base.utils.d1.w("maxthreadnum", this.o0);
        com.yy.base.utils.d1.w("maxthreadnum_lowphone", this.n0);
        com.yy.base.utils.d1.u("thread_blockingqueueopt", this.p0);
        com.yy.base.utils.d1.u("key_web_new_window", this.p1);
        com.yy.base.utils.d1.u("key_firebase_switch", this.o);
        com.yy.base.utils.d1.u("game_ws_use_same_client", this.q);
        com.yy.base.utils.d1.u("game_source_dialog_switch", this.s);
        com.yy.base.utils.d1.w("game_source_limit_size", this.t);
        com.yy.base.utils.d1.u("hiido_sensor_monitor", this.K1);
        com.yy.base.utils.d1.u("hiido_log_enable", this.Q1);
        com.yy.base.utils.d1.u("close_token_check", this.z);
        com.yy.base.utils.d1.u("key_feedback_http1", this.B);
        com.yy.base.utils.d1.x("key_feedback_timeout", this.C);
        com.yy.base.utils.d1.x("report_af_click_gift_interval", this.D);
        com.yy.base.utils.d1.u("home_view_oom_switch", this.G);
        com.yy.base.utils.d1.u("gp_account_id_close", this.K);
        com.yy.base.utils.d1.u("fb_event_thread_close", this.L);
        com.yy.base.utils.d1.u("fb_login_disable_event_close", this.M);
        com.yy.base.utils.d1.u("web_uri_need_decode", this.Q);
        com.yy.base.utils.d1.u("gp_ad_init_main_thread", this.N);
        com.yy.base.utils.d1.u("key_game_exit_no_mem_switch", this.U);
        com.yy.base.utils.d1.u("key_web_game_path_switch", this.T);
        com.yy.base.utils.d1.u("key_translucent_bar_switch", this.V);
        com.yy.base.utils.d1.u("key_disable_fb_ad_init_use", this.X);
        com.yy.base.utils.d1.u("disable_webview_replace_context", this.Z);
        com.yy.base.utils.d1.u("disable_webview_inflater_context", this.a0);
        com.yy.base.utils.d1.u("key_enable_video_cover_support", this.b0);
        com.yy.base.utils.d1.u("gift_res_check_md5", this.j0);
        com.yy.base.utils.d1.u("dark_mode_report_switch", this.u0);
        com.yy.base.utils.d1.w("key_top_video_play_counts_", this.v0);
        com.yy.base.utils.d1.u("main_activity_resume_catch", this.Z0);
        com.yy.base.utils.d1.u("main_activity_resume_hook", this.a1);
        com.yy.base.utils.d1.w("okhttp_dispatcher_max_thread", this.w0);
        com.yy.base.utils.d1.u("key_window_show_focus", this.d1);
        com.yy.base.utils.d1.u("key_home_offscreen_page_limit", this.e1);
        com.yy.base.utils.d1.u("key_home_media_guide_window_check", this.f1);
        com.yy.base.utils.d1.u("livedata_event_intercept", this.g1);
        com.yy.base.utils.d1.u("web_game_patch", this.h1);
        com.yy.base.utils.d1.u("diable_game_patch", this.i1);
        com.yy.base.utils.d1.u("virtualscene_pre_join", this.j1);
        com.yy.base.utils.d1.u("logout_need_uid", this.n1);
        a();
        int r1 = this.x0;
        if (r1 == (-1)) goto L12;
        if (1 != r1) goto L10;
        boolean r2 = true;
    L11:
        com.yy.base.utils.d1.u("webrequest_proxy_switch_on", r2);
        goto L12
    L10:
        r2 = false;
    L12:
        int r3 = this.y0;
        if (r3 == (-1)) goto L15;
        com.yy.base.utils.d1.w("memopt_windowimage_type", r3);
        com.yy.appbase.util.i.a("CommonConfig");
    L15:
        int r4 = this.z0;
        if (r4 == (-1)) goto L18;
        com.yy.base.utils.d1.w("hometabrecycle", r4);
    L18:
        int r5 = this.A0;
        if (r5 == (-1)) goto L21;
        com.yy.base.utils.d1.w("playtabrecycle", r5);
    L21:
        int r6 = this.B0;
        if (r6 == (-1)) goto L24;
        com.yy.base.utils.d1.w("playtabrecyclelast", r6);
    L24:
        int r7 = this.C0;
        if (r7 == (-1)) goto L27;
        com.yy.base.utils.d1.w("channelWindowrecycle", r7);
    L27:
        int r8 = this.D0;
        if (r8 == (-1)) goto L30;
        com.yy.base.utils.d1.w("profileWindowrecycle", r8);
    L30:
        int r9 = this.E0;
        if (r9 == (-1)) goto L33;
        com.yy.base.utils.d1.w("playtableakopt", r9);
    L33:
        int r10 = this.F0;
        if (r10 == (-1)) goto L36;
        com.yy.base.utils.d1.w("mainpresenteropt", r10);
    L36:
        int r11 = this.G0;
        if (r11 == (-1)) goto L39;
        com.yy.base.utils.d1.w("minetabrecycleopt", r11);
    L39:
        int r12 = this.H0;
        if (r12 == (-1)) goto L42;
        com.yy.base.utils.d1.w("channelservicereleaseopt", r12);
    L42:
        int r13 = this.I0;
        if (r13 == (-1)) goto L45;
        com.yy.base.utils.d1.w("functionworkreport", r13);
    L45:
        int r14 = this.J0;
        if (r14 == (-1)) goto L48;
        com.yy.base.utils.d1.w("imageshaderopt", r14);
    L48:
        int r15 = this.L0;
        if (r15 == (-1)) goto L51;
        com.yy.base.utils.d1.w("call_layout_remove_api", r15);
    L51:
        int r16 = this.M0;
        if (r16 == (-1)) goto L54;
        com.yy.base.utils.d1.w("unbind_layout", r16);
    L54:
        int r17 = this.N0;
        if (r17 == (-1)) goto L57;
        com.yy.base.utils.d1.w("window_recycle", r17);
    L57:
        int r18 = this.O0;
        if (r18 == (-1)) goto L60;
        com.yy.base.utils.d1.w("game_window_recycle", r18);
    L60:
        int r19 = this.R0;
        if (r19 == (-1)) goto L63;
        com.yy.base.utils.d1.w("radio_page_recycle", r19);
    L63:
        int r20 = this.S0;
        if (r20 == (-1)) goto L66;
        com.yy.base.utils.d1.w("threadpool_queue_opt", r20);
    L66:
        int r21 = this.K0;
        if (r21 == (-1)) goto L69;
        com.yy.base.utils.d1.w("dialogreleaseopt", r21);
    L69:
        int r22 = this.P0;
        if (r22 == (-1)) goto L72;
        com.yy.base.utils.d1.w("lru_clear_opt", r22);
    L72:
        int r23 = this.Q0;
        if (r23 == (-1)) goto L75;
        com.yy.base.utils.d1.w("lru_mem_item_size_opt", r23);
        com.yy.base.logger.m.l("CommonConfigData", "lruMemItemSizeOpt:%d", new Object[]{Integer.valueOf(this.Q0)});
    L75:
        com.yy.base.utils.d1.u("svga_lru_cache_opt", this.k1);
        int r24 = this.m1;
        if (r24 == (-1)) goto L78;
        com.yy.base.utils.d1.w("svga_memory_cache_size", r24);
    L78:
        int r25 = this.l1;
        if (r25 == (-1)) goto L81;
        com.yy.base.utils.d1.w("svga_memory_cache_size_high", r25);
    L81:
        int r26 = this.T0;
        if (r26 == (-1)) goto L84;
        com.yy.base.utils.d1.w("clearAnimWhenViewRecycle2", r26);
    L84:
        int r27 = this.U0;
        if (r27 == (-1)) goto L87;
        com.yy.base.utils.d1.w("window_release_delay_time", r27);
    L87:
        int r28 = this.V0;
        if (r28 == (-1)) goto L90;
        com.yy.base.utils.d1.w("page_release_delay_time", r28);
    L90:
        int r29 = this.W0;
        if (r29 == (-1)) goto L93;
        com.yy.base.utils.d1.w("window_image_release_delay_time", r29);
    L93:
        int r30 = this.X0;
        if (r30 == (-1)) goto L96;
        com.yy.base.utils.d1.w("image_scale_switch", r30);
    L96:
        int r31 = this.Y0;
        if (r31 == (-1)) goto L99;
        com.yy.base.utils.d1.w("image_global_scale_switch", r31);
    L99:
        int r32 = this.s1;
        if (r32 == (-1)) goto L102;
        com.yy.base.utils.d1.w("key_modules_creator_type", r32);
    L102:
        com.yy.base.utils.d1.u("int_social_module_async", this.r1);
        com.yy.base.utils.d1.u("advance_init_fb_sdk", this.f2);
        com.yy.base.utils.d1.u("init_fb_sdk_async", this.g2);
        com.yy.base.utils.d1.u("disable_proto_send_executor", this.h2);
        com.yy.base.utils.d1.u("channelDestroyPostRemoveView", this.t1);
        com.yy.base.logger.m.l("CommonConfigData", "channelWindow recycleType:%d, profileWindow recycleType:%d", new Object[]{Integer.valueOf(this.C0), Integer.valueOf(this.D0)});
        return;
    L5:
        r0 = false;
        goto L6
    }
}
