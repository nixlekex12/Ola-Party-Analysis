package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzfgt;
import com.google.android.gms.internal.ads.zzfxr;
import com.google.android.gms.internal.ads.zzfyt;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbz {
    public static Point zza(MotionEvent r2, @Nullable View r3) {
        int[] r4 = zzj(r3);
        return new Point(((int) r2.getRawX()) - r4[0], ((int) r2.getRawY()) - r4[1]);
    }

    public static WindowManager.LayoutParams zzb() {
        WindowManager.LayoutParams r6 = new WindowManager.LayoutParams(-2, -2, 0, 0, -2);
        zzbeg r0 = zzbep.zzie;
        r6.flags = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).intValue();
        r6.type = 2;
        r6.gravity = 8388659;
        return r6;
    }

    public static JSONObject zzc(@Nullable String r7, Context r8, Point r9, Point r10) {
        JSONObject r0 = null;
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L13
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L11
        int r5 = r10.x;     // Catch: JSONException -> L7 Exception -> L11
        r3.put("x", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r8, r5));     // Catch: JSONException -> L7 Exception -> L11
        int r11 = r10.y;     // Catch: JSONException -> L7 Exception -> L11
        r3.put("y", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r8, r11));     // Catch: JSONException -> L7 Exception -> L11
        int r4 = r9.x;     // Catch: JSONException -> L7 Exception -> L11
        r3.put("start_x", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r8, r4));     // Catch: JSONException -> L7 Exception -> L11
        int r12 = r9.y;     // Catch: JSONException -> L7 Exception -> L11
        r3.put("start_y", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r8, r12));     // Catch: JSONException -> L7 Exception -> L11
        r0 = r3;
    L9:
        r1.put("click_point", r0);     // Catch: Exception -> L11
        r1.put("asset_id", r7);     // Catch: Exception -> L11
        return r1;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while putting signals into JSON object.", e);     // Catch: Exception -> L11
    L11:
        e = e;
        r0 = r1;
    L14:
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while grabbing click signals.", e);
        return r0;
    L13:
        e = e;
        goto L14
    }

    public static JSONObject zzd(Context r19, @Nullable Map r20, @Nullable Map r21, @Nullable View r22, @Nullable ImageView.ScaleType r23) {
        String r2 = "ad_view";
        String r3 = "relative_to";
        JSONObject r8 = new JSONObject();
        if (r20 == null) goto L59;
        if (r22 == null) goto L59;
        int[] r9 = zzj(r22);
        Iterator r10 = r20.entrySet().iterator();
    L8:
        if (r10.hasNext() == false) goto L59;
        Map.Entry r11 = (Map.Entry) r10.next();
        View r12 = (View) ((WeakReference) r11.getValue()).get();
        if (r12 == null) goto L8;
        int[] r13 = zzj(r12);
        JSONObject r14 = new JSONObject();
        JSONObject r15 = new JSONObject();
        Iterator r24 = r10;
        JSONObject r16 = r8;
        r15.put("width", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r19, r12.getMeasuredWidth()));     // Catch: JSONException -> L53
        r15.put("height", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r19, r12.getMeasuredHeight()));     // Catch: JSONException -> L53
        r15.put("x", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r19, r13[0] - r9[0]));     // Catch: JSONException -> L53
        r15.put("y", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r19, r13[1] - r9[1]));     // Catch: JSONException -> L53
        r15.put(r3, r2);     // Catch: JSONException -> L53
        r14.put("frame", r15);     // Catch: JSONException -> L53
        Rect r17 = new Rect();     // Catch: JSONException -> L53
        if (r12.getLocalVisibleRect(r17) == false) goto L17;
        JSONObject r18 = zzk(r19, r17);     // Catch: JSONException -> L53
    L18:
        r14.put("visible_bounds", r18);     // Catch: JSONException -> L53
        if (((String) r11.getKey()).equals("3010") == false) goto L36;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhZ)).booleanValue() == false) goto L24;
        r14.put("mediaview_graphics_matrix", r12.getMatrix().toShortString());     // Catch: JSONException -> L53
    L24:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzia)).booleanValue() == false) goto L27;
        ViewGroup.LayoutParams r25 = r12.getLayoutParams();     // Catch: JSONException -> L53
        r14.put("view_width_layout_type", zzl(r25.width) - 1);     // Catch: JSONException -> L53
        r14.put("view_height_layout_type", zzl(r25.height) - 1);     // Catch: JSONException -> L53
    L27:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzib)).booleanValue() == false) goto L33;
        ArrayList r110 = new ArrayList();     // Catch: JSONException -> L53
        r110.add(Integer.valueOf(r12.getId()));     // Catch: JSONException -> L53
        ViewParent r111 = r12.getParent();     // Catch: JSONException -> L53
    L30:
        if ((r111 instanceof View) == false) goto L32;
        r110.add(Integer.valueOf(((View) r111).getId()));     // Catch: JSONException -> L53
        r111 = r111.getParent();     // Catch: JSONException -> L53
        goto L30
    L32:
        r14.put("view_path", TextUtils.join("/", r110));     // Catch: JSONException -> L53
    L33:
        if (r23 == null) goto L36;
        r14.put("mediaview_scale_type", r23.ordinal());     // Catch: JSONException -> L53
    L36:
        if ((r12 instanceof TextView) == false) goto L40;
        TextView r26 = (TextView) r12;     // Catch: JSONException -> L53
        r14.put("text_color", r26.getCurrentTextColor());     // Catch: JSONException -> L53
        String r112 = r2;
        String r113 = r3;
        r14.put("font_size", r26.getTextSize());     // Catch: JSONException -> L61
        r14.put("text", r26.getText());     // Catch: JSONException -> L61
    L42:
        if (r21 != null) goto L44;
    L48:
        boolean r27 = false;
    L49:
        r14.put("is_clickable", r27);     // Catch: JSONException -> L61
        JSONObject r4 = r16;
        r4.put((String) r11.getKey(), r14);     // Catch: JSONException -> L60
    L57:
        r10 = r24;
        r8 = r4;
        r2 = r112;
        r3 = r113;
    L56:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unable to get asset views information");
        goto L57
    L44:
        if (r21.containsKey(r11.getKey()) == false) goto L48;
        if (r12.isClickable() == false) goto L48;
        r27 = true;
    L54:
        r4 = r16;
        goto L56
    L40:
        r112 = r2;
        r113 = r3;
        goto L42
    L17:
        r18 = new JSONObject();     // Catch: JSONException -> L53
        r18.put("width", 0);     // Catch: JSONException -> L53
        r18.put("height", 0);     // Catch: JSONException -> L53
        r18.put("x", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r19, r13[0] - r9[0]));     // Catch: JSONException -> L53
        r18.put("y", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r19, r13[1] - r9[1]));     // Catch: JSONException -> L53
        r18.put(r3, r2);     // Catch: JSONException -> L53
    L53:
        r112 = r2;
        r113 = r3;
    L55:
        r112 = r2;
        r113 = r3;
        r4 = r8;
    L59:
        return r8;
    }

    public static JSONObject zze(Context r2, @Nullable View r3) {
        JSONObject r0 = new JSONObject();
        if (r3 != null) goto L8;
    L7:
        return r0;
    L8:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: JSONException -> L6
        r0.put("can_show_on_lock_screen", zzt.zzn(r3));     // Catch: JSONException -> L6
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: JSONException -> L6
        r0.put("is_keyguard_locked", zzt.zzD(r2));     // Catch: JSONException -> L6
    L6:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unable to get lock screen information");
        goto L7
    }

    public static JSONObject zzf(@Nullable View r6) {
        JSONObject r0 = new JSONObject();
        if (r6 != null) goto L30;
    L28:
        return r0;
    L30:
        zzbeg r1 = zzbep.zzhY;     // Catch: Exception -> L29
        boolean r2 = false;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L17;
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Exception -> L29
        ViewParent r7 = r6.getParent();     // Catch: Exception -> L29
    L9:
        if (r7 == null) goto L13;
        if ((r7 instanceof ScrollView) == true) goto L13;
        r7 = r7.getParent();     // Catch: Exception -> L29
    L13:
        if (r7 == null) goto L16;
    L15:
        r2 = true;
    L16:
        r0.put("contained_in_scroll_view", r2);     // Catch: Exception -> L29
        goto L28
    L17:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Exception -> L29
        ViewParent r3 = r6.getParent();     // Catch: Exception -> L29
    L18:
        if (r3 == null) goto L23;
        if ((r3 instanceof AdapterView) == true) goto L23;
        r3 = r3.getParent();     // Catch: Exception -> L29
    L23:
        if (r3 != null) goto L25;
        int r8 = -1;
    L26:
        if (r8 == (-1)) goto L16;
    L25:
        r8 = ((AdapterView) r3).getPositionForView(r6);     // Catch: Exception -> L29
        goto L26
    }

    public static JSONObject zzg(Context r16, @Nullable View r17) {
        JSONObject r8 = new JSONObject();
        if (r17 != null) goto L62;
    L57:
        return r8;
    L62:
        int[] r12 = zzj(r17);     // Catch: Exception -> L16
        int[] r13 = {r17.getMeasuredWidth(), r17.getMeasuredHeight()};     // Catch: Exception -> L16
        ViewParent r14 = r17.getParent();     // Catch: Exception -> L16
    L8:
        if ((r14 instanceof ViewGroup) == false) goto L10;
        ViewGroup r15 = (ViewGroup) r14;     // Catch: Exception -> L16
        r13[0] = Math.min(r15.getMeasuredWidth(), r13[0]);     // Catch: Exception -> L16
        r13[1] = Math.min(r15.getMeasuredHeight(), r13[1]);     // Catch: Exception -> L16
        r14 = r14.getParent();     // Catch: Exception -> L16
        goto L8
    L10:
        JSONObject r9 = new JSONObject();     // Catch: Exception -> L16
        r9.put("width", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r16, r17.getMeasuredWidth()));     // Catch: Exception -> L16
        r9.put("height", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r16, r17.getMeasuredHeight()));     // Catch: Exception -> L16
        r9.put("x", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r16, r12[0]));     // Catch: Exception -> L16
        r9.put("y", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r16, r12[1]));     // Catch: Exception -> L16
        r9.put("maximum_visible_width", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r16, r13[0]));     // Catch: Exception -> L16
        r9.put("maximum_visible_height", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r16, r13[1]));     // Catch: Exception -> L16
        r9.put("relative_to", "window");     // Catch: Exception -> L16
        r8.put("frame", r9);     // Catch: Exception -> L16
        Rect r10 = new Rect();     // Catch: Exception -> L16
        if (r17.getGlobalVisibleRect(r10) == false) goto L13;
        JSONObject r0 = zzk(r16, r10);     // Catch: Exception -> L16
    L14:
        r8.put("visible_bounds", r0);     // Catch: Exception -> L16
    L18:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzgu)).booleanValue() == false) goto L53;
        ViewParent r1 = r17.getParent();
        if (r1 != null) goto L66;
    L29:
        String r2 = "";
    L60:
        int r3 = r2.hashCode();     // Catch: JSONException -> L50
        if (r3 == (-2066603854)) goto L40;
        if (r3 == 2019754500) goto L37;
    L42:
        byte r4 = -1;
    L43:
        int r5 = 1;
        if (r4 == 0) goto L48;
        if (r4 == 1) goto L47;
        r8.put("native_template_type", 0);     // Catch: JSONException -> L50
    L59:
        goto L53
    L47:
        r5 = 2;
    L48:
        r8.put("native_template_type", r5);     // Catch: JSONException -> L50
        goto L59
    L37:
        if (r2.equals("medium_template") == false) goto L42;
        r4 = 1;
        goto L43
    L40:
        if (r2.equals("small_template") == false) goto L42;
        r4 = 0;
    L50:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Could not log native template signal to JSON", e);
        goto L53
    L66:
        r2 = (String) r1.getClass().getMethod("getTemplateTypeName", new Class[0]).invoke(r1, new Object[0]);     // Catch: InvocationTargetException -> L23 IllegalAccessException -> L25 SecurityException -> L27 NoSuchMethodException -> L58
    L25:
        e = e;
    L28:
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Cannot access method getTemplateTypeName: ", e);
    L27:
        e = e;
    L23:
        e = e;
    L53:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzia)).booleanValue() == false) goto L57;
        ViewGroup.LayoutParams r6 = r17.getLayoutParams();     // Catch: Exception -> L56
        r8.put("view_width_layout_type", zzl(r6.width) - 1);     // Catch: Exception -> L56
        r8.put("view_height_layout_type", zzl(r6.height) - 1);     // Catch: Exception -> L56
    L56:
        zze.zza("Unable to get native ad view layout types");
        goto L57
    L13:
        JSONObject r11 = new JSONObject();     // Catch: Exception -> L16
        r11.put("width", 0);     // Catch: Exception -> L16
        r11.put("height", 0);     // Catch: Exception -> L16
        r11.put("x", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r16, r12[0]));     // Catch: Exception -> L16
        r11.put("y", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r16, r12[1]));     // Catch: Exception -> L16
        r11.put("relative_to", "window");     // Catch: Exception -> L16
        r0 = r11;
    L16:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unable to get native ad view bounding box");
        goto L18
    }

    public static boolean zzh(Context r2, zzfgt r3) {
        if (r3.zzO == true) goto L5;
        return false;
    L5:
        zzbeg r4 = zzbep.zzic;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L9;
        zzbeg r5 = zzbep.zzif;
        return ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue();
    L9:
        zzbeg r6 = zzbep.zzid;
        String r7 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6);
        if (r7.isEmpty() == true) goto L20;
        if (r2 == null) goto L20;
        String r8 = r2.getPackageName();
        Iterator r9 = zzfyt.zzc(zzfxr.zzc(';')).zzd(r7).iterator();
    L15:
        if (r9.hasNext() == false) goto L20;
        if (((String) r9.next()).equals(r8) == false) goto L15;
        return true;
    L20:
        return false;
    }

    public static boolean zzi(int r2) {
        zzbeg r0 = zzbep.zzdv;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        zzbeg r1 = zzbep.zzdw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L7;
        return true;
    L7:
        if (r2 <= 15299999) goto L14;
        return false;
    L14:
        return true;
    L11:
        return true;
    }

    public static int[] zzj(@Nullable View r1) {
        int[] r0 = new int[2];
        if (r1 == null) goto L5;
        r1.getLocationOnScreen(r0);
    L5:
        return r0;
    }

    private static JSONObject zzk(Context r3, Rect r4) throws JSONException {
        JSONObject r0 = new JSONObject();
        int r1 = r4.right - r4.left;
        r0.put("width", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r3, r1));
        int r2 = r4.bottom - r4.top;
        r0.put("height", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r3, r2));
        int r5 = r4.left;
        r0.put("x", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r3, r5));
        int r6 = r4.top;
        r0.put("y", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r3, r6));
        r0.put("relative_to", "self");
        return r0;
    }

    private static int zzl(int r1) {
        if (r1 != (-2)) goto L5;
        return 4;
    L5:
        if (r1 == (-1)) goto L8;
        return 2;
    L8:
        return 3;
    }
}
