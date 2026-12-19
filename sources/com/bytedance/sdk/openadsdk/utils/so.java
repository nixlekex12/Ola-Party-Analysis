package com.bytedance.sdk.openadsdk.utils;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.Pair;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class so {
    private static Integer icD;
    private static final Map<String, Pair<? extends Drawable, Integer>> pvs = null;

    static {
        pvs = new HashMap();
        icD = null;
    }

    public static Drawable pvs(Context r3, String r4) {
        Integer r0 = Integer.valueOf(com.bytedance.sdk.openadsdk.core.mnm.Jd().AEt());
        icD = r0;
        if (r0.intValue() > 0) goto L6;
        "drawable name is: ".concat(String.valueOf(r4));
        return com.bytedance.sdk.component.utils.uc.vG(r3, r4);
    L6:
        "drawable name is: ".concat(String.valueOf(r4));
        Map<String, Pair<? extends Drawable, Integer>> r1 = pvs;
        r1.size();
        if (r1.containsKey(r4) == false) goto L12;
        Pair<? extends Drawable, Integer> r2 = r1.get(r4);
        if (r2 == null) goto L12;
        Drawable r5 = (Drawable) r2.first;
        r1.put(r4, new Pair(r5, Integer.valueOf(((Integer) r2.second).intValue() + 1)));
        return r5;
    L12:
        pvs();
        return pvs(r4, r3);
    }

    private static Drawable pvs(String r30, Context r31) {
        r30.hashCode();
        switch(r30.hashCode()) {
            case -2137782317: goto L254;
            case -2023672829: goto L250;
            case -2010340681: goto L246;
            case -1888785259: goto L242;
            case -1883903877: goto L238;
            case -1881901373: goto L234;
            case -1818605128: goto L230;
            case -1724866088: goto L226;
            case -1698792361: goto L222;
            case -1500492368: goto L218;
            case -1308443384: goto L214;
            case -1222892514: goto L210;
            case -1163545839: goto L206;
            case -1150582740: goto L202;
            case -1147412691: goto L198;
            case -1107858393: goto L194;
            case -876774215: goto L190;
            case -875200849: goto L186;
            case -847552402: goto L182;
            case -561153052: goto L178;
            case -508263579: goto L174;
            case -473198695: goto L170;
            case -404284879: goto L166;
            case -292612462: goto L162;
            case -226695937: goto L158;
            case -154809169: goto L154;
            case -97103333: goto L150;
            case 16094728: goto L146;
            case 27541452: goto L142;
            case 57270120: goto L138;
            case 106179457: goto L134;
            case 242455215: goto L130;
            case 247520514: goto L126;
            case 310787585: goto L122;
            case 314734139: goto L118;
            case 410262782: goto L114;
            case 484030064: goto L110;
            case 494589792: goto L106;
            case 504597563: goto L102;
            case 507305701: goto L98;
            case 708409173: goto L94;
            case 991946046: goto L90;
            case 1054661938: goto L86;
            case 1094767909: goto L82;
            case 1115144587: goto L78;
            case 1193160467: goto L74;
            case 1234814491: goto L70;
            case 1241312517: goto L66;
            case 1360033453: goto L62;
            case 1391934389: goto L58;
            case 1459143575: goto L54;
            case 1473061455: goto L50;
            case 1562327088: goto L46;
            case 1635801742: goto L42;
            case 1733712735: goto L38;
            case 1859118378: goto L34;
            case 1908435428: goto L30;
            case 1967077738: goto L26;
            case 1986221289: goto L22;
            case 1987199879: goto L18;
            case 1995246663: goto L14;
            case 2051103617: goto L10;
            case 2091139328: goto L6;
            default: goto L4;
        };
    L4:
        byte r2 = -1;
    L258:
        switch(r2) {
            case 0: goto L327;
            case 1: goto L326;
            case 2: goto L325;
            case 3: goto L324;
            case 4: goto L323;
            case 5: goto L322;
            case 6: goto L321;
            case 7: goto L320;
            case 8: goto L319;
            case 9: goto L318;
            case 10: goto L317;
            case 11: goto L316;
            case 12: goto L315;
            case 13: goto L314;
            case 14: goto L313;
            case 15: goto L312;
            case 16: goto L310;
            case 17: goto L309;
            case 18: goto L307;
            case 19: goto L306;
            case 20: goto L305;
            case 21: goto L304;
            case 22: goto L303;
            case 23: goto L302;
            case 24: goto L301;
            case 25: goto L300;
            case 26: goto L299;
            case 27: goto L298;
            case 28: goto L297;
            case 29: goto L296;
            case 30: goto L295;
            case 31: goto L294;
            case 32: goto L293;
            case 33: goto L292;
            case 34: goto L291;
            case 35: goto L290;
            case 36: goto L289;
            case 37: goto L288;
            case 38: goto L287;
            case 39: goto L285;
            case 40: goto L284;
            case 41: goto L283;
            case 42: goto L282;
            case 43: goto L281;
            case 44: goto L280;
            case 45: goto L279;
            case 46: goto L278;
            case 47: goto L277;
            case 48: goto L276;
            case 49: goto L275;
            case 50: goto L274;
            case 51: goto L272;
            case 52: goto L271;
            case 53: goto L270;
            case 54: goto L268;
            case 55: goto L267;
            case 56: goto L266;
            case 57: goto L265;
            case 58: goto L264;
            case 59: goto L263;
            case 60: goto L262;
            case 61: goto L261;
            case 62: goto L260;
            default: goto L259;
        };
    L259:
        Drawable r1 = null;
    L328:
        pvs.put(r30, new Pair(r1, 1));
        return r1;
    L260:
        Drawable r3 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_titlebar_close_press");
        String r4 = "tt_titlebar_close_drawable";
    L311:
        Drawable r5 = com.bytedance.sdk.component.utils.uc.vG(r31, r4);
    L273:
        r1 = pvs(r3, r5);
        goto L328
    L261:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#ffffff")), new int[]{Pj.icD(r31, 14.5f)}, null, null, null);
        goto L328
    L262:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#66161823")), new int[]{Pj.icD(r31, 14.0f)}, null, null, null);
        goto L328
    L263:
        RotateDrawable r6 = new RotateDrawable();
        r6.setDrawable(com.bytedance.sdk.component.utils.uc.vG(r31, "tt_normalscreen_loading"));
        r6.setFromDegrees(0.0f);
        r6.setToDegrees(360.0f);
        r6.setPivotX(0.5f);
        r6.setPivotY(0.5f);
        Drawable r7 = r6;
    L286:
        r1 = r7;
        goto L328
    L264:
        r3 = pvs(0, Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_listview_press")), new int[]{Pj.icD(r31, 5.0f), Pj.icD(r31, 5.0f), 0, 0}, null, null, null);
        r5 = pvs(0, Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_listview")), new int[]{Pj.icD(r31, 5.0f), Pj.icD(r31, 5.0f), 0, 0}, null, null, null);
        goto L273
    L265:
        Drawable r8 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_shadow_lefterback_titlebar_press");
        StateListDrawable r9 = pvs(r8, com.bytedance.sdk.component.utils.uc.vG(r31, "tt_shadow_lefterback_titlebar"));
        r9.addState(new int[]{-16842910}, r8);
        r1 = r9;
        goto L328
    L266:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#33FFFFFF")), new int[]{Pj.icD(r31, 15.0f)}, null, null, null);
        goto L328
    L267:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#ff007aff")), new int[]{Pj.icD(r31, 18.0f)}, null, null, null);
        goto L328
    L268:
        Drawable r10 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_lefterbackicon_titlebar_press");
        StateListDrawable r11 = new StateListDrawable();
        r11.addState(new int[0], r10);
        StateListDrawable r12 = r11;
    L269:
        r12.setAutoMirrored(true);
        r7 = r12;
        goto L286
    L270:
        r1 = pvs(1, Integer.valueOf(Color.parseColor("#30333333")), null, new int[]{Pj.icD(r31, 28.0f), Pj.icD(r31, 28.0f)}, null, null);
        goto L328
    L271:
        r1 = pvs(0, null, new int[]{Pj.icD(r31, 6.0f), 0, 0, Pj.icD(r31, 6.0f)}, null, Integer.valueOf(Pj.icD(r31, 1.5f)), Integer.valueOf(Color.parseColor("#ABACB0")));
        goto L328
    L272:
        r3 = pvs(0, Integer.valueOf(Color.parseColor("#0D000000")), new int[]{Pj.icD(r31, 2.0f)}, null, Integer.valueOf(Pj.icD(r31, 1.0f)), Integer.valueOf(Color.parseColor("#1F000000")));
        r5 = pvs(0, Integer.valueOf(Color.parseColor("#ffffff")), new int[]{Pj.icD(r31, 2.0f)}, null, Integer.valueOf(Pj.icD(r31, 1.0f)), Integer.valueOf(Color.parseColor("#1618231F")));
        goto L273
    L274:
        r1 = pvs(0, Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_download_text_background")), new int[]{Pj.icD(r31, 4.0f)}, null, null, null);
        goto L328
    L275:
        r1 = new LayerDrawable(new Drawable[]{pvs(0, Integer.valueOf(Color.parseColor("#AAAAAA")), new int[]{0}, null, null, null), new ClipDrawable(pvs(0, Integer.valueOf(Color.parseColor("#09BB07")), new int[]{0}, null, null, null), 3, 1)});
        goto L328
    L276:
        r1 = pvs(1, Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_ssxinmian1")), null, null, null, null);
        goto L328
    L277:
        Drawable r13 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_shadow_lefterback_titlebar_press_withoutnight");
        StateListDrawable r14 = pvs(r13, com.bytedance.sdk.component.utils.uc.vG(r31, "tt_shadow_lefterback_titlebar_withoutnight"));
        r14.addState(new int[]{-16842910}, r13);
        r1 = r14;
        goto L328
    L278:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#141A73E8")), new int[]{Pj.icD(r31, 5.0f)}, null, null, null);
        goto L328
    L279:
        r1 = pvs(0, null, new int[]{0, Pj.icD(r31, 6.0f), Pj.icD(r31, 6.0f), 0}, null, Integer.valueOf(Pj.icD(r31, 1.5f)), Integer.valueOf(Color.parseColor("#ABACB0")));
        goto L328
    L280:
        r3 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_titlebar_close_press_for_dark");
        r4 = "tt_titlebar_close_for_dark";
        goto L311
    L281:
        Drawable r15 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_unmute");
        StateListDrawable r16 = new StateListDrawable();
        r16.addState(new int[0], r15);
        r12 = r16;
        goto L269
    L282:
        r1 = pvs(1, Integer.valueOf(Color.parseColor("#ffffffff")), null, new int[]{Pj.icD(r31, 22.0f), Pj.icD(r31, 22.0f)}, Integer.valueOf(Pj.icD(r31, 1.0f)), 0);
        goto L328
    L283:
        GradientDrawable r17 = new GradientDrawable();
        r17.setShape(0);
        r17.setSize(Pj.icD(r31, 258.0f), Pj.icD(r31, 43.0f));
        r17.setCornerRadius(Pj.icD(r31, 22.0f));
        r17.setColors(new int[]{Color.parseColor("#73CBFC"), Color.parseColor("#3F9CF7")});
        r17.setGradientType(0);
        r7 = r17;
        goto L286
    L284:
        r1 = new LayerDrawable(new Drawable[]{pvs(0, Integer.valueOf(Color.parseColor("#33007AFF")), null, null, null, null), new ClipDrawable(pvs(0, Integer.valueOf(Color.parseColor("#007AFF")), null, null, null, null), 8388611, 1)});
        goto L328
    L285:
        GradientDrawable r18 = new GradientDrawable();
        r18.setShape(0);
        r18.setSize(Pj.icD(r31, 280.0f), Pj.icD(r31, 38.0f));
        r18.setCornerRadius(Pj.icD(r31, 19.0f));
        r18.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        r18.setColors(new int[]{Color.parseColor("#fff02d42"), Color.parseColor("#fffc4b3c")});
        r18.setGradientType(0);
        r18.setUseLevel(true);
        r7 = r18;
        goto L286
    L287:
        r1 = pvs(0, null, new int[]{0, Pj.icD(r31, 6.0f), Pj.icD(r31, 6.0f), 0}, null, Integer.valueOf(Pj.icD(r31, 1.5f)), Integer.valueOf(Color.parseColor("#ffffff")));
        goto L328
    L288:
        r1 = pvs(pvs(0, Integer.valueOf(Color.parseColor("#2582c3")), null, null, null, null), pvs(0, Integer.valueOf(Color.parseColor("#2a90d7")), null, null, null, null));
        goto L328
    L289:
        r1 = pvs(1, Integer.valueOf(Color.parseColor("#ffffffff")), null, new int[]{Pj.icD(r31, 18.0f), Pj.icD(r31, 18.0f)}, Integer.valueOf(Pj.icD(r31, 1.0f)), 0);
        goto L328
    L290:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#ff2f87f8")), new int[]{Pj.icD(r31, 2.0f)}, new int[]{Pj.icD(r31, 98.0f), Pj.icD(r31, 25.0f)}, null, null);
        goto L328
    L291:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#26000000")), new int[]{Pj.icD(r31, 4.0f)}, null, null, null);
        goto L328
    L292:
        GradientDrawable r19 = pvs(0, Integer.valueOf(Color.parseColor("#EAEAEA")), new int[]{Pj.icD(r31, 50.0f)}, null, null, null);
        GradientDrawable r20 = new GradientDrawable();
        r20.setShape(0);
        r20.setCornerRadius(Pj.icD(r31, 15.0f));
        r20.setColors(new int[]{Color.parseColor("#1A73E8"), Color.parseColor("#569FFF")});
        r20.setGradientType(0);
        r20.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        r1 = new LayerDrawable(new Drawable[]{r19, new ScaleDrawable(r20, 8388611, 1.0f, -1.0f)});
        goto L328
    L293:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#ff0088ff")), new int[]{Pj.icD(r31, 6.0f)}, null, null, null);
        goto L328
    L294:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#ccffffff")), new int[]{Pj.icD(r31, 18.0f)}, null, null, null);
        goto L328
    L295:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#ffffff")), new int[]{Pj.icD(r31, 4.0f)}, null, Integer.valueOf(Pj.icD(r31, 1.0f)), Integer.valueOf(Color.parseColor("#0F161823")));
        goto L328
    L296:
        r1 = pvs(0, Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_listview")), new int[]{Pj.icD(r31, 5.0f), Pj.icD(r31, 5.0f), 0, 0}, null, null, null);
        goto L328
    L297:
        Drawable r21 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_mute");
        StateListDrawable r22 = new StateListDrawable();
        r22.addState(new int[0], r21);
        r12 = r22;
        goto L269
    L298:
        r1 = pvs(0, null, new int[]{Pj.icD(r31, 6.0f), 0, 0, Pj.icD(r31, 6.0f)}, null, Integer.valueOf(Pj.icD(r31, 1.5f)), Integer.valueOf(Color.parseColor("#ffffff")));
        goto L328
    L299:
        GradientDrawable r23 = new GradientDrawable();
        r23.setShape(0);
        r23.setGradientType(0);
        r23.setColors(new int[]{com.bytedance.sdk.component.utils.uc.so(r31, "tt_trans_half_black"), com.bytedance.sdk.component.utils.uc.so(r31, "tt_trans_black")});
        r23.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        r7 = r23;
        goto L286
    L300:
        r1 = pvs(1, Integer.valueOf(Color.parseColor("#99333333")), null, new int[]{Pj.icD(r31, 28.0f), Pj.icD(r31, 28.0f)}, null, null);
        goto L328
    L301:
        r1 = pvs(0, null, null, null, Integer.valueOf(Pj.icD(r31, 1.5f)), Integer.valueOf(Color.parseColor("#ABACB0")));
        goto L328
    L302:
        GradientDrawable r24 = pvs(1, Integer.valueOf(Color.parseColor("#ffffffff")), null, new int[]{Pj.icD(r31, 18.0f), Pj.icD(r31, 18.0f)}, Integer.valueOf(Pj.icD(r31, 1.0f)), 0);
        GradientDrawable r25 = pvs(1, Integer.valueOf(Color.parseColor("#ffffffff")), null, new int[]{Pj.icD(r31, 18.0f), Pj.icD(r31, 18.0f)}, Integer.valueOf(Pj.icD(r31, 1.0f)), 0);
    L308:
        r1 = pvs(r25, r24);
        goto L328
    L303:
        r7 = new LayerDrawable(new Drawable[]{pvs(0, Integer.valueOf(Color.parseColor("#4DFC625C")), new int[]{Pj.icD(r31, 3.0f)}, null, null, null), new ClipDrawable(pvs(0, Integer.valueOf(Color.parseColor("#FC625C")), new int[]{Pj.icD(r31, 3.0f)}, null, null, null), 8388611, 1)});
        goto L286
    L304:
        r3 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_refreshing_video_textpage_pressed");
        r4 = "tt_refreshing_video_textpage_normal";
        goto L311
    L305:
        r3 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_new_play_video");
        r4 = "tt_new_play_video";
        goto L311
    L306:
        r1 = pvs(1, Integer.valueOf(Color.parseColor("#99333333")), null, new int[]{Pj.icD(r31, 28.0f), Pj.icD(r31, 28.0f)}, null, null);
        goto L328
    L307:
        r24 = pvs(1, Integer.valueOf(Color.parseColor("#ffffffff")), null, new int[]{Pj.icD(r31, 15.0f), Pj.icD(r31, 15.0f)}, Integer.valueOf(Pj.icD(r31, 1.0f)), 0);
        r25 = pvs(1, Integer.valueOf(Color.parseColor("#ffffffff")), null, new int[]{Pj.icD(r31, 22.0f), Pj.icD(r31, 22.0f)}, Integer.valueOf(Pj.icD(r31, 1.0f)), 0);
        goto L308
    L309:
        r1 = pvs(1, Integer.valueOf(Color.parseColor("#99333333")), null, new int[]{Pj.icD(r31, 28.0f), Pj.icD(r31, 28.0f)}, null, null);
        goto L328
    L310:
        r3 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_close_move_details_pressed");
        r4 = "tt_close_move_details_normal";
        goto L311
    L312:
        r1 = pvs(0, null, null, null, Integer.valueOf(Pj.icD(r31, 1.5f)), Integer.valueOf(Color.parseColor("#ffffff")));
        goto L328
    L313:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#ffffff")), new int[]{Pj.icD(r31, 6.0f)}, null, Integer.valueOf(Pj.icD(r31, 0.8f)), Integer.valueOf(Color.parseColor("#ffffff")));
        goto L328
    L314:
        r1 = pvs(1, Integer.valueOf(Color.parseColor("#ffffffff")), null, new int[]{Pj.icD(r31, 18.0f), Pj.icD(r31, 18.0f)}, null, null);
        goto L328
    L315:
        r3 = pvs(0, Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_listview_press")), new int[]{0, 0, Pj.icD(r31, 5.0f), Pj.icD(r31, 5.0f)}, null, null, null);
        r5 = pvs(0, Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_listview")), new int[]{0, 0, Pj.icD(r31, 5.0f), Pj.icD(r31, 5.0f)}, null, null, null);
        goto L273
    L316:
        r1 = pvs(0, Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_transparent")), new int[]{Pj.icD(r31, 30.0f)}, null, Integer.valueOf(Pj.icD(r31, 1.0f)), Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_white")));
        goto L328
    L317:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#FFFFFF")), new int[]{Pj.icD(r31, 12.0f), Pj.icD(r31, 12.0f), 0, 0}, null, null, null);
        goto L328
    L318:
        r3 = pvs(0, Integer.valueOf(Color.parseColor("#33f32830")), new int[]{Pj.icD(r31, 4.0f)}, null, null, null);
        r5 = pvs(0, Integer.valueOf(Color.parseColor("#f32830")), new int[]{Pj.icD(r31, 4.0f)}, null, null, null);
        goto L273
    L319:
        r3 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_new_pause_video_press");
        r4 = "tt_new_pause_video";
        goto L311
    L320:
        r1 = pvs(1, Integer.valueOf(Color.parseColor("#ffffffff")), null, new int[]{Pj.icD(r31, 15.0f), Pj.icD(r31, 15.0f)}, Integer.valueOf(Pj.icD(r31, 1.0f)), 0);
        goto L328
    L321:
        r3 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_lefterbackicon_titlebar_press");
        r4 = "tt_lefterbackicon_titlebar";
        goto L311
    L322:
        r1 = pvs(pvs(0, Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_ssxinmian8")), new int[]{Pj.icD(r31, 6.0f)}, null, Integer.valueOf(Pj.icD(r31, 1.0f)), Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "@color/tt_ssxinxian3_press"))), pvs(0, Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_ssxinmian8")), new int[]{Pj.icD(r31, 6.0f)}, null, Integer.valueOf(Pj.icD(r31, 1.0f)), Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "@color/tt_ssxinxian3"))));
        goto L328
    L323:
        r3 = pvs(0, Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_listview_press")), null, null, null, null);
        r5 = pvs(0, Integer.valueOf(com.bytedance.sdk.component.utils.uc.so(r31, "tt_listview")), null, null, null, null);
        goto L273
    L324:
        r7 = new LayerDrawable(new Drawable[]{pvs(0, Integer.valueOf(Color.parseColor("#A5FFFFFF")), new int[]{Pj.icD(r31, 1.5f)}, new int[]{-1, Pj.icD(r31, 1.0f)}, null, null), new ClipDrawable(pvs(0, Integer.valueOf(Color.parseColor("#ffffffff")), new int[]{Pj.icD(r31, 1.5f)}, new int[]{-1, Pj.icD(r31, 1.0f)}, null, null), 8388611, 1), new ClipDrawable(pvs(0, Integer.valueOf(Color.parseColor("#fff85959")), new int[]{Pj.icD(r31, 1.5f)}, new int[]{-1, Pj.icD(r31, 1.0f)}, null, null), 8388611, 1)});
        goto L286
    L325:
        r3 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_white_lefterbackicon_titlebar_press");
        r4 = "tt_white_lefterbackicon_titlebar";
        goto L311
    L326:
        r1 = pvs(0, Integer.valueOf(Color.parseColor("#ffffff")), new int[]{Pj.icD(r31, 8.0f)}, null, null, null);
        goto L328
    L327:
        r3 = com.bytedance.sdk.component.utils.uc.vG(r31, "tt_lefterbackicon_titlebar_press_for_dark");
        r4 = "tt_lefterbackicon_titlebar_for_dark";
        goto L311
    L6:
        if (r30.equals("tt_titlebar_close_seletor") == false) goto L4;
        r2 = 62;
        goto L258
    L10:
        if (r30.equals("tt_privacy_webview_bg") == false) goto L4;
        r2 = 61;
        goto L258
    L14:
        if (r30.equals("tt_ad_skip_btn_bg2") == false) goto L4;
        r2 = 60;
        goto L258
    L18:
        if (r30.equals("tt_video_loading_progress_bar") == false) goto L4;
        r2 = 59;
        goto L258
    L22:
        if (r30.equals("tt_dislike_top_seletor") == false) goto L4;
        r2 = 58;
        goto L258
    L26:
        if (r30.equals("tt_shadow_btn_back") == false) goto L4;
        r2 = 57;
        goto L258
    L30:
        if (r30.equals("tt_ad_loading_rect") == false) goto L4;
        r2 = 56;
        goto L258
    L34:
        if (r30.equals("tt_reward_video_download_btn_bg") == false) goto L4;
        r2 = 55;
        goto L258
    L38:
        if (r30.equals("tt_lefterbackicon_titlebar_press_wrapper") == false) goto L4;
        r2 = 54;
        goto L258
    L42:
        if (r30.equals("tt_pangle_ad_close_btn_bg") == false) goto L4;
        r2 = 53;
        goto L258
    L46:
        if (r30.equals("tt_ad_landing_loading_three_left") == false) goto L4;
        r2 = 52;
        goto L258
    L50:
        if (r30.equals("tt_ad_report_info_button_bg") == false) goto L4;
        r2 = 51;
        goto L258
    L54:
        if (r30.equals("tt_download_corner_bg") == false) goto L4;
        r2 = 50;
        goto L258
    L58:
        if (r30.equals("tt_browser_progress_style") == false) goto L4;
        r2 = 49;
        goto L258
    L62:
        if (r30.equals("tt_circle_solid_mian") == false) goto L4;
        r2 = 48;
        goto L258
    L66:
        if (r30.equals("tt_shadow_btn_back_withoutnight") == false) goto L4;
        r2 = 47;
        goto L258
    L70:
        if (r30.equals("tt_landingpage_loading_text_rect") == false) goto L4;
        r2 = 46;
        goto L258
    L74:
        if (r30.equals("tt_ad_landing_loading_three_right") == false) goto L4;
        r2 = 45;
        goto L258
    L78:
        if (r30.equals("tt_titlebar_close_seletor_for_dark") == false) goto L4;
        r2 = 44;
        goto L258
    L82:
        if (r30.equals("tt_unmute_wrapper") == false) goto L4;
        r2 = 43;
        goto L258
    L86:
        if (r30.equals("tt_seek_thumb_press") == false) goto L4;
        r2 = 42;
        goto L258
    L90:
        if (r30.equals("tt_privacy_btn_bg") == false) goto L4;
        r2 = 41;
        goto L258
    L94:
        if (r30.equals("tt_privacy_progress_style") == false) goto L4;
        r2 = 40;
        goto L258
    L98:
        if (r30.equals("tt_pangle_btn_bg") == false) goto L4;
        r2 = 39;
        goto L258
    L102:
        if (r30.equals("tt_ad_loading_three_right") == false) goto L4;
        r2 = 38;
        goto L258
    L106:
        if (r30.equals("tt_browser_download_selector") == false) goto L4;
        r2 = 37;
        goto L258
    L110:
        if (r30.equals("tt_seek_thumb_fullscreen_press") == false) goto L4;
        r2 = 36;
        goto L258
    L114:
        if (r30.equals("tt_pangle_banner_btn_bg") == false) goto L4;
        r2 = 35;
        goto L258
    L118:
        if (r30.equals("tt_detail_video_btn_bg") == false) goto L4;
        r2 = 34;
        goto L258
    L122:
        if (r30.equals("tt_full_reward_loading_progress_style") == false) goto L4;
        r2 = 33;
        goto L258
    L126:
        if (r30.equals("tt_reward_full_video_backup_btn_bg") == false) goto L4;
        r2 = 32;
        goto L258
    L130:
        if (r30.equals("tt_reward_full_new_bar_bg") == false) goto L4;
        r2 = 31;
        goto L258
    L134:
        if (r30.equals("tt_comment_tv") == false) goto L4;
        r2 = 30;
        goto L258
    L138:
        if (r30.equals("tt_dislike_top_bg") == false) goto L4;
        r2 = 29;
        goto L258
    L142:
        if (r30.equals("tt_mute_wrapper") == false) goto L4;
        r2 = 28;
        goto L258
    L146:
        if (r30.equals("tt_ad_loading_three_left") == false) goto L4;
        r2 = 27;
        goto L258
    L150:
        if (r30.equals("tt_video_black_desc_gradient") == false) goto L4;
        r2 = 26;
        goto L258
    L154:
        if (r30.equals("tt_pangle_ad_mute_btn_bg") == false) goto L4;
        r2 = 25;
        goto L258
    L158:
        if (r30.equals("tt_ad_landing_loading_three_mid") == false) goto L4;
        r2 = 24;
        goto L258
    L162:
        if (r30.equals("tt_seek_thumb_fullscreen_selector") == false) goto L4;
        r2 = 23;
        goto L258
    L166:
        if (r30.equals("tt_playable_progress_style") == false) goto L4;
        r2 = 22;
        goto L258
    L170:
        if (r30.equals("tt_refreshing_video_textpage") == false) goto L4;
        r2 = 21;
        goto L258
    L174:
        if (r30.equals("tt_play_movebar_textpage") == false) goto L4;
        r2 = 20;
        goto L258
    L178:
        if (r30.equals("tt_reward_countdown_bg") == false) goto L4;
        r2 = 19;
        goto L258
    L182:
        if (r30.equals("tt_seek_thumb") == false) goto L4;
        r2 = 18;
        goto L258
    L186:
        if (r30.equals("tt_mute_btn_bg") == false) goto L4;
        r2 = 17;
        goto L258
    L190:
        if (r30.equals("tt_close_move_detail") == false) goto L4;
        r2 = 16;
        goto L258
    L194:
        if (r30.equals("tt_ad_loading_three_mid") == false) goto L4;
        r2 = 15;
        goto L258
    L198:
        if (r30.equals("tt_custom_dialog_bg") == false) goto L4;
        r2 = 14;
        goto L258
    L202:
        if (r30.equals("tt_seek_thumb_fullscreen") == false) goto L4;
        r2 = 13;
        goto L258
    L206:
        if (r30.equals("tt_dislike_bottom_seletor") == false) goto L4;
        r2 = 12;
        goto L258
    L210:
        if (r30.equals("tt_playable_btn_bk") == false) goto L4;
        r2 = 11;
        goto L258
    L214:
        if (r30.equals("tt_ad_report_info_bg") == false) goto L4;
        r2 = 10;
        goto L258
    L218:
        if (r30.equals("tt_backup_btn_1") == false) goto L4;
        r2 = 9;
        goto L258
    L222:
        if (r30.equals("tt_stop_movebar_textpage") == false) goto L4;
        r2 = 8;
        goto L258
    L226:
        if (r30.equals("tt_seek_thumb_normal") == false) goto L4;
        r2 = 7;
        goto L258
    L230:
        if (r30.equals("tt_leftbackicon_selector") == false) goto L4;
        r2 = 6;
        goto L258
    L234:
        if (r30.equals("tt_ad_cover_btn_begin_bg") == false) goto L4;
        r2 = 5;
        goto L258
    L238:
        if (r30.equals("tt_dislike_middle_seletor") == false) goto L4;
        r2 = 4;
        goto L258
    L242:
        if (r30.equals("tt_seek_progress") == false) goto L4;
        r2 = 3;
        goto L258
    L246:
        if (r30.equals("tt_leftbackbutton_titlebar_photo_preview") == false) goto L4;
        r2 = 2;
        goto L258
    L250:
        if (r30.equals("tt_dislike_dialog_bg") == false) goto L4;
        r2 = 1;
        goto L258
    L254:
        if (r30.equals("tt_leftbackicon_selector_for_dark") == false) goto L4;
        r2 = 0;
        goto L258
    }

    private static GradientDrawable pvs(int r7, Integer r8, int[] r9, int[] r10, Integer r11, Integer r12) {
        GradientDrawable r0 = new GradientDrawable();
        r0.setShape(r7);
        if (r8 == null) goto L6;
        r0.setColor(r8.intValue());
    L6:
        if (r9 == null) goto L8;
        int r13 = r9.length;
    L10:
        if (r13 != 1) goto L13;
        r0.setCornerRadius(r9[0]);
    L15:
        if (r10 != null) goto L17;
    L19:
        if (r11 == null) goto L22;
        if (r12 == null) goto L22;
        r0.setStroke(r11.intValue(), r12.intValue());
    L22:
        return r0;
    L17:
        if (r10.length != 2) goto L19;
        r0.setSize(r10[0], r10[1]);
        goto L19
    L13:
        if (r13 != 4) goto L15;
        int r4 = r9[0];
        int r5 = r9[1];
        int r6 = r9[2];
        int r14 = r9[3];
        r0.setCornerRadii(new float[]{r4, r4, r5, r5, r6, r6, r14, r14});
        goto L15
    L8:
        r13 = 0;
        goto L10
    }

    private static StateListDrawable pvs(Drawable r4, Drawable r5) {
        StateListDrawable r0 = new StateListDrawable();
        if (r4 == null) goto L5;
        r0.addState(new int[]{R.attr.state_pressed}, r4);
    L5:
        if (r5 == null) goto L7;
        r0.addState(new int[0], r5);
    L7:
        return r0;
    }

    private static void pvs() {
        Map<String, Pair<? extends Drawable, Integer>> r0 = pvs;
        if (r0.size() >= icD.intValue()) goto L5;
        return;
    L5:
        String r1 = null;
        int r2 = Integer.MAX_VALUE;
        Iterator<Map.Entry<String, Pair<? extends Drawable, Integer>>> r3 = r0.entrySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L13;
        Map.Entry<String, Pair<? extends Drawable, Integer>> r4 = r3.next();
        if (((Integer) r4.getValue().second).intValue() >= r2) goto L7;
        r1 = r4.getKey();
        r2 = ((Integer) r4.getValue().second).intValue();
        if (r2 != 1) goto L7;
    L13:
        pvs.remove(r1);
    }
}
