package com.yy.appbase.deeplink;

import android.net.Uri;
import android.os.SystemClock;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.t1;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    public static final f a = null;

    @NotNull
    private static AtomicBoolean b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DeeplinkSource.values().length];
            r0[DeeplinkSource.APP_FLYER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L19:
            r0[DeeplinkSource.FACEBOOK.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L27:
            r0[DeeplinkSource.GOOGLE_S2S.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L21:
            r0[DeeplinkSource.GOOGLE_PLAY.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[DeeplinkSource.APK_CHANNEL.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L17:
            r0[DeeplinkSource.APP_INTENT.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L9:
            a = r0;
        }
    }

    static {
        a = new f();
        b = new AtomicBoolean(true);
    }

    private f() {
    }

    @JvmStatic
    @NotNull
    public static final String a(@Nullable Uri r1) {
        if (r1 != null) goto L4;
        return "";
    L4:
        String r2 = t1.t(r1.toString());
        Intrinsics.checkNotNullExpressionValue(r2, "{\n            URLUtils.u…Uri.toString())\n        }");
        return r2;
    }

    @JvmStatic
    @NotNull
    public static final String b(@Nullable String r1) {
        if (r1 != null) goto L4;
        return "";
    L4:
        String r2 = t1.t(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "{\n            URLUtils.u…ncode(deeplink)\n        }");
        return r2;
    }

    @JvmStatic
    public static final void c(@Nullable String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.TIME);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028473").p("function_id", "get_code_deeplink").p("code_source", r4).p("time_consuming", r5).p("deeplink", b(r3)));
    }

    @JvmStatic
    public static final void d(@Nullable Uri r6, @Nullable DeepLinkBundle r7) {
        boolean r0 = true;
        String r2 = "homepage";
        if (r7 == null) goto L13;
        String r3 = r7.getScene();
        if (r3 == null) goto L13;
        if (r3.length() != 0) goto L9;
        boolean r4 = true;
    L10:
        if (r4 == true) goto L13;
        r2 = r3;
        goto L13
    L9:
        r4 = false;
    L13:
        String r5 = "-1";
        if (r7 == null) goto L24;
        String r8 = r7.getDpId();
        if (r8 == null) goto L24;
        if (r8.length() == 0) goto L21;
        r0 = false;
    L21:
        if (r0 == true) goto L24;
        r5 = r8;
    L24:
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20028473").p("function_id", "use_first_deeplink");
        if (r6 == null) goto L27;
        String r9 = r6.toString();
    L28:
        com.yy.yylite.commonbase.hiido.a r10 = r1.p("deeplink", b(r9));
        String r11 = "";
        if (r7 == null) goto L34;
        DeeplinkSource r12 = r7.getFrom();
        if (r12 == null) goto L34;
        String r13 = a.k(r12);
        if (r13 == null) goto L34;
    L35:
        com.yy.yylite.commonbase.hiido.a r14 = r10.p(HianalyticsBaseData.SDK_TYPE, r13);
        if (r7 == null) goto L39;
        String r15 = r7.getMediaSource();
        if (r15 == null) goto L39;
    L40:
        com.yy.yylite.commonbase.hiido.a r16 = r14.p("media_source", r15).p(UserInfoKS.kvo_scene, r2).p("campaign_code", r5);
        if (r7 == null) goto L46;
        String r17 = r7.getCampaign();
        if (r17 == null) goto L46;
        r11 = r17;
    L46:
        com.yy.yylite.commonbase.hiido.i.O(r16.p("campaign", r11));
        return;
    L39:
        r15 = "";
    L34:
        r13 = "";
        goto L35
    L27:
        r9 = null;
        goto L28
    }

    @JvmStatic
    public static final void e(@Nullable Uri r6, @NotNull String r7, @Nullable DeepLinkBundle r8) {
        Intrinsics.checkNotNullParameter(r7, "roomId");
        boolean r0 = true;
        String r2 = "homepage";
        if (r8 == null) goto L13;
        String r3 = r8.getScene();
        if (r3 == null) goto L13;
        if (r3.length() != 0) goto L9;
        boolean r4 = true;
    L10:
        if (r4 == true) goto L13;
        r2 = r3;
        goto L13
    L9:
        r4 = false;
    L13:
        String r5 = "-1";
        if (r8 == null) goto L24;
        String r9 = r8.getDpId();
        if (r9 == null) goto L24;
        if (r9.length() == 0) goto L21;
        r0 = false;
    L21:
        if (r0 == true) goto L24;
        r5 = r9;
    L24:
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20028473").p("function_id", "use_first_deeplink_room");
        if (r6 == null) goto L27;
        String r10 = r6.toString();
    L28:
        com.yy.yylite.commonbase.hiido.a r11 = r1.p("deeplink", b(r10)).p("room_id", r7);
        String r12 = "";
        if (r8 == null) goto L34;
        DeeplinkSource r13 = r8.getFrom();
        if (r13 == null) goto L34;
        String r14 = a.k(r13);
        if (r14 == null) goto L34;
    L35:
        com.yy.yylite.commonbase.hiido.a r15 = r11.p(HianalyticsBaseData.SDK_TYPE, r14);
        if (r8 == null) goto L39;
        String r16 = r8.getMediaSource();
        if (r16 == null) goto L39;
    L40:
        com.yy.yylite.commonbase.hiido.a r17 = r15.p("media_source", r16).p(UserInfoKS.kvo_scene, r2).p("campaign_code", r5);
        if (r8 == null) goto L46;
        String r18 = r8.getCampaign();
        if (r18 == null) goto L46;
        r12 = r18;
    L46:
        com.yy.yylite.commonbase.hiido.i.O(r17.p("campaign", r12));
        return;
    L39:
        r16 = "";
    L34:
        r14 = "";
        goto L35
    L27:
        r10 = null;
        goto L28
    }

    @JvmStatic
    public static final void f(@Nullable DeepLinkBundle r10) {
        if (r10 == null) goto L30;
        Uri r0 = r10.getUri();
        if (r0 == null) goto L32;
        boolean r2 = false;
        if (b.getAndSet(false) == false) goto L31;
        String r1 = r0.getQueryParameter("game_id");
        if (r1 != null) goto L11;
        r1 = r0.getQueryParameter("gameId");
    L11:
        String r3 = r0.getQueryParameter("adId");
        String r4 = a(r0);
        String r5 = r10.getScene();
        if (r5.length() != 0) goto L14;
        boolean r6 = true;
    L15:
        if (r6 == false) goto L17;
        r5 = "homepage";
    L17:
        String r7 = r10.getDpId();
        if (r7.length() != 0) goto L20;
        r2 = true;
    L20:
        if (r2 == false) goto L22;
        r7 = "-1";
    L22:
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20028473").p("function_id", "first_deeplink").p("deeplink", r4).p("time_consuming", String.valueOf(SystemClock.uptimeMillis() - com.yy.base.g.k)).p(HianalyticsBaseData.SDK_TYPE, a.k(r10.getFrom())).p("media_source", r10.getMediaSource()).p(UserInfoKS.kvo_scene, r5).p("campaign_code", r7).p("campaign", r10.getCampaign());
        if (r1 != null) goto L25;
        r1 = "";
    L25:
        com.yy.yylite.commonbase.hiido.a r12 = r11.p("gid", r1);
        if (r3 != null) goto L28;
        r3 = "";
    L28:
        com.yy.yylite.commonbase.hiido.i.P(r12.p("adid", r3));
        return;
    L14:
        r6 = false;
        goto L15
    L31:
        return;
    L32:
        return;
    }

    @JvmStatic
    public static final void g(@Nullable Uri r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "sdkType");
        if (r6 != null) goto L5;
        return;
    L5:
        String r0 = r6.getQueryParameter("game_id");
        if (r0 != null) goto L8;
        r0 = r6.getQueryParameter("gameId");
    L8:
        String r1 = r6.getQueryParameter("adId");
        String r8 = a(r6);
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028473").p("function_id", "first_deeplink").p("deeplink", r8).p("time_consuming", String.valueOf(SystemClock.uptimeMillis() - com.yy.base.g.k)).p(HianalyticsBaseData.SDK_TYPE, r7);
        if (r0 != null) goto L11;
        r0 = "";
    L11:
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("gid", r0);
        if (r1 != null) goto L14;
        r1 = "";
    L14:
        com.yy.yylite.commonbase.hiido.i.P(r10.p("adid", r1));
    }

    @JvmStatic
    public static final void h(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "sdkType");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028473").p("function_id", "req_code").p(HianalyticsBaseData.SDK_TYPE, r3));
    }

    @JvmStatic
    public static final void i(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "sdkType");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028473").p("function_id", "req_sdk").p(HianalyticsBaseData.SDK_TYPE, r3));
    }

    @JvmStatic
    public static final void j(@NotNull String r2, @Nullable String r3, @Nullable String r4, @Nullable Map<String, String> r5) {
        Intrinsics.checkNotNullParameter(r2, "sdkType");
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028473").p(HianalyticsBaseData.SDK_TYPE, r2).p("function_id", "req_sdk_result");
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("media_source", r3);
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("time_consuming", r4).q(r5));
    }

    private final String k(DeeplinkSource r2) {
        switch(a.a[r2.ordinal()]) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        return "6";
    L7:
        return "5";
    L8:
        return "4";
    L9:
        return "3";
    L10:
        return "1";
    L11:
        return "2";
    L5:
        throw new NoWhenBranchMatchedException();
    }
}
