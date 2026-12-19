package com.yy.pushsvc.template;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RemoteViews;
import android.widget.TextView;
import androidx.core.app.u0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.pushglide.b;
import com.yy.pushsvc.IImgFailCallback;
import com.yy.pushsvc.util.NotificationUtil;
import com.yy.pushsvc.util.PendingIntentUtil;
import com.yy.pushsvc.util.PushLog;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YYPushCustomViewUtil {
    private static LayoutInflater inflater;
    private static int screenWidth;
    private String channelType;
    private Context context;
    private com.yy.pushglide.a glideListener;
    private List<YYPushImageTarget> imageTargetList;
    private IImgFailCallback imgFailCallback;
    private boolean isDark;
    private boolean isLarge;
    private boolean isRemoteViews;
    private OnViewClickListener mViewListener;
    private Handler mainHandler;
    private String mpushId;
    private long msgId;
    private int notificationId;
    private JSONObject payload;
    private String templateData;
    private JSONObject yycustompushdata;

    class ViewClickListener implements View.OnClickListener {
        Intent mNotifyIntent;
        final /* synthetic */ YYPushCustomViewUtil this$0;

        public ViewClickListener(YYPushCustomViewUtil r1, Intent r2) {
            this.this$0 = r1;
            this.mNotifyIntent = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
        L6:
            th = move-exception;
            PushLog.inst().log("parseClick failed:" + Log.getStackTraceString(th));
            return;
        L3:
            if (YYPushCustomViewUtil.access$500(this.this$0) == null) goto L11;
            YYPushCustomViewUtil.access$500(this.this$0).onViewClick(this.mNotifyIntent);     // Catch: Throwable -> L6
            return;
        }
    }

    public YYPushCustomViewUtil() {
        this.imageTargetList = new ArrayList();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    static /* synthetic */ Context access$000(YYPushCustomViewUtil r0) {
        return r0.context;
    }

    static /* synthetic */ com.yy.pushglide.a access$100(YYPushCustomViewUtil r0) {
        return r0.glideListener;
    }

    static /* synthetic */ int access$200(YYPushCustomViewUtil r0, int r1) {
        return r0.getRadius(r1);
    }

    static /* synthetic */ int access$300(YYPushCustomViewUtil r0, float r1) {
        return r0.dpToPx(r1);
    }

    static /* synthetic */ byte[] access$400(YYPushCustomViewUtil r0, Bitmap r1) {
        return r0.bitmap2Bytes(r1);
    }

    static /* synthetic */ OnViewClickListener access$500(YYPushCustomViewUtil r0) {
        return r0.mViewListener;
    }

    private byte[] bitmap2Bytes(Bitmap r4) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        r4.compress(Bitmap.CompressFormat.JPEG, 100, r0);
        return r0.toByteArray();
    }

    private int dpToPx(float r2) {
        return (int) ((r2 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    private static Bitmap getBitmap(Context r4, int r5) {
        Bitmap r0 = null;
    L8:
        th = move-exception;
        PushLog.inst().log("YYPushCustomViewUtil- getBitmap: " + Log.getStackTraceString(th));
    L10:
        return r0;
    L4:
        if (Build.VERSION.SDK_INT <= 21) goto L6;
        Drawable r6 = r4.getDrawable(r5);     // Catch: Throwable -> L8
        r0 = Bitmap.createBitmap(r6.getIntrinsicWidth(), r6.getIntrinsicHeight(), Bitmap.Config.ARGB_4444);     // Catch: Throwable -> L8
        Canvas r7 = new Canvas(r0);     // Catch: Throwable -> L8
        r6.setBounds(0, 0, r7.getWidth(), r7.getHeight());     // Catch: Throwable -> L8
        r6.draw(r7);     // Catch: Throwable -> L8
    L11:
        goto L10
    L6:
        r0 = BitmapFactory.decodeResource(r4.getResources(), r5);     // Catch: Throwable -> L8
        goto L11
    }

    private Rect getPadding(JSONObject r7) {
        if (r7 == null) goto L22;
        int r5 = 0;
        if (r7.has("left") == false) goto L7;
        int r3 = r7.getInt("left");     // Catch: Throwable -> L23
    L9:
        if (r7.has("right") == false) goto L11;
        int r2 = r7.getInt("right");     // Catch: Throwable -> L23
    L13:
        if (r7.has("top") == false) goto L15;
        int r1 = r7.getInt("top");     // Catch: Throwable -> L23
    L17:
        if (r7.has("bottom") == false) goto L19;
        r5 = r7.getInt("bottom");     // Catch: Throwable -> L23
    L19:
        return new Rect(r3, r1, r2, r5);
    L15:
        r1 = 0;
        goto L17
    L11:
        r2 = 0;
        goto L13
    L7:
        r3 = 0;
    L22:
        return new Rect();
    }

    private int getRadius(int r2) {
        return (int) (Resources.getSystem().getDisplayMetrics().density * r2);
    }

    private static void initScreen(Context r3) {
    L7:
        th = move-exception;
        PushLog.inst().log("YYPushCustomViewUtil.erro= " + th.toString());
        return;
    L3:
        if (screenWidth != 0) goto L12;
        if (r3 == null) goto L13;
        WindowManager r0 = (WindowManager) r3.getSystemService("window");     // Catch: Throwable -> L7
        DisplayMetrics r1 = new DisplayMetrics();     // Catch: Throwable -> L7
        r0.getDefaultDisplay().getMetrics(r1);     // Catch: Throwable -> L7
        screenWidth = (int) (r1.widthPixels / r1.density);     // Catch: Throwable -> L7
        inflater = LayoutInflater.from(r3);     // Catch: Throwable -> L7
        return;
    L13:
        return;
    }

    private void parseChildViews(int r15, int r16, ViewEntity r17, int r18, JSONArray r19) {
        int r3 = 0;
    L46:
        if (r3 >= r19.length()) goto L53;
        JSONObject r10 = r19.getJSONObject(r3);     // Catch: Throwable -> L43
        if (r10.has("viewtype") == false) goto L8;
        String r5 = r10.getString("viewtype");     // Catch: Throwable -> L43
    L9:
        int r6 = r10.optInt("width");     // Catch: Throwable -> L43
        int r7 = r10.optInt("height");     // Catch: Throwable -> L43
        if (r6 > 0) goto L12;
        r6 = r15;
    L12:
        if (r7 > 0) goto L15;
        r7 = r16;
    L15:
        if (r10.has("scaletype") == true) goto L17;
    L19:
        PushLog.inst().log("parseChildViews,viewType=" + r5 + ",width=" + r6 + ", height = " + r7);     // Catch: Throwable -> L43
        byte r8 = -1;
        int r9 = r5.hashCode();     // Catch: Throwable -> L43
        if (r9 == (-1109722326)) goto L33;
        if (r9 == 3556653) goto L30;
        if (r9 == 100313435) goto L27;
    L35:
        if (r8 == 0) goto L41;
        if (r8 == 1) goto L40;
        if (r8 == 2) goto L39;
        PushLog.inst().log("parseChildViews default:");     // Catch: Throwable -> L43
    L42:
        r3 = r3 + 1;
        goto L46
    L39:
        parseTextViews(r6, r7, r17, r18, r10);     // Catch: Throwable -> L43
        goto L42
    L40:
        parseImageViews(r6, r7, r17, r18, r10);     // Catch: Throwable -> L43
        goto L42
    L41:
        parseLayoutViews(r6, r7, r17, r18, r10);     // Catch: Throwable -> L43
        goto L42
    L27:
        if (r5.equals("image") == false) goto L35;
        r8 = 1;
        goto L35
    L30:
        if (r5.equals("text") == false) goto L35;
        r8 = 2;
        goto L35
    L33:
        if (r5.equals("layout") == false) goto L35;
        r8 = 0;
        goto L35
    L17:
        if (r10.getString("scaletype").equals("fill") == false) goto L19;
        r6 = r15;
        r7 = r16;
        goto L19
    L8:
        r5 = "";
        goto L9
    L53:
        return;
    L43:
        th = move-exception;
        PushLog.inst().log("parseChildViews failed:" + Log.getStackTraceString(th));
    }

    private void parseClick(ViewEntity r9, JSONObject r10, int r11) {
        String r0 = "";
        if (r10 == null) goto L18;
        String r12 = r10.optString("skiplinkkey", "");     // Catch: Throwable -> L14
        JSONObject r1 = this.yycustompushdata.optJSONObject("skiplinkmap");     // Catch: Throwable -> L14
        if (r1 != null) goto L7;
    L9:
        Intent r13 = ClickIntentUtil.createIntent(this.context, this.payload.toString(), r0, this.mpushId, this.notificationId, this.msgId, this.channelType);     // Catch: Throwable -> L14
        if (r9.isRemoteViews == false) goto L12;
        r9.mRemoteView.setOnClickPendingIntent(r11, PendingIntentUtil.getActivity(this.context, this.notificationId, r13, 134217728));     // Catch: Throwable -> L14
        return;
    L12:
        r9.mView.setOnClickListener(new ViewClickListener(this, r13));     // Catch: Throwable -> L14
        return;
    L7:
        if (r12.equals("") == true) goto L9;
        r0 = r1.optString(r12);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        PushLog.inst().log("parseClick failed:" + Log.getStackTraceString(th));
        return;
    }

    private void parseImageViews(int r11, int r12, ViewEntity r13, int r14, JSONObject r15) {
        JSONObject r0 = r15.optJSONObject("padding");     // Catch: Throwable -> L59
        JSONObject r1 = r15.optJSONObject(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);     // Catch: Throwable -> L59
        YYPushImageTarget r2 = new YYPushImageTarget();     // Catch: Throwable -> L59
        r2.type = r15.optString("type");     // Catch: Throwable -> L59
        String r3 = r15.optString("imagekey");     // Catch: Throwable -> L59
        if (this.isDark == false) goto L6;
        String r4 = "darkcolorkey";
    L5:
        String r5 = r15.optString(r4);     // Catch: Throwable -> L59
        JSONObject r6 = this.yycustompushdata.optJSONObject("imagemap");     // Catch: Throwable -> L59
        JSONObject r7 = this.yycustompushdata.optJSONObject("colormap");     // Catch: Throwable -> L59
        if (r6 != null) goto L11;
    L13:
        if (r7 != null) goto L15;
    L17:
        r2.width = r15.optInt("width");     // Catch: Throwable -> L59
        r2.height = r15.optInt("height");     // Catch: Throwable -> L59
        r2.cornerradius = r15.optInt("cornerradius");     // Catch: Throwable -> L59
        String r16 = r15.optString("scaletype");     // Catch: Throwable -> L59
        byte r8 = -1;
        int r9 = r16.hashCode();     // Catch: Throwable -> L59
        if (r9 == 3143043) goto L26;
        if (r9 == 575424657) goto L23;
    L28:
        RemoteViews r17 = null;
        if (r8 == 0) goto L43;
        if (r13.isRemoteViews == false) goto L33;
        View r10 = null;
        r17 = new RemoteViews(this.context.getPackageName(), R.layout.notification_imageview_fill);     // Catch: Throwable -> L59
    L34:
        r2.id = R.id.notification_image_fill;     // Catch: Throwable -> L59
        int r18 = r2.width;     // Catch: Throwable -> L59
        if (r18 <= 0) goto L37;
        if (r18 == 50) goto L37;
    L38:
        int r19 = r2.height;     // Catch: Throwable -> L59
        if (r19 <= 0) goto L41;
        if (r19 == 50) goto L41;
    L47:
        ViewEntity r110 = new ViewEntity(r17, r10, r13.isRemoteViews);     // Catch: Throwable -> L59
        r2.mViewEntity = r110;     // Catch: Throwable -> L59
        Rect r111 = parsePadding(r110, r2.id, r0);     // Catch: Throwable -> L59
        if (r111 == null) goto L50;
        r2.width -= r111.left + r111.right;     // Catch: Throwable -> L59
        r2.height -= r111.top + r111.bottom;     // Catch: Throwable -> L59
    L50:
        parseClick(r110, r1, r2.id);     // Catch: Throwable -> L59
        int r112 = TemplateManager.getInstance().getConfig().getLargeIconResourceId();     // Catch: Throwable -> L59
        IImgFailCallback r20 = this.imgFailCallback;     // Catch: Throwable -> L59
        if (r20 == null) goto L54;
        r112 = r20.getFailImgId(r2.width, r2.height);     // Catch: Throwable -> L59
    L54:
        if (r13.isRemoteViews == false) goto L56;
        r17.setImageViewResource(r2.id, r112);     // Catch: Throwable -> L59
    L57:
        r13.addView(r14, r110);     // Catch: Throwable -> L59
        this.imageTargetList.add(r2);     // Catch: Throwable -> L59
        return;
    L56:
        ((ImageView) r10).setImageResource(r112);     // Catch: Throwable -> L59
    L41:
        r2.height = r12;     // Catch: Throwable -> L59
    L37:
        r2.width = r11;     // Catch: Throwable -> L59
        goto L38
    L33:
        r10 = inflater.inflate(R.layout.notification_imageview_fill, (ViewGroup) r13.mView, false);     // Catch: Throwable -> L59
        goto L34
    L43:
        if (r13.isRemoteViews == false) goto L45;
        r17 = new RemoteViews(this.context.getPackageName(), R.layout.notification_imageview_center);     // Catch: Throwable -> L59
        View r113 = null;
    L46:
        r2.id = R.id.notification_image_center;     // Catch: Throwable -> L59
        r10 = r113;
        goto L47
    L45:
        r113 = inflater.inflate(R.layout.notification_imageview_center, (ViewGroup) r13.mView, false);     // Catch: Throwable -> L59
        goto L46
    L23:
        if (r16.equals("centerinside") == false) goto L28;
        r8 = 0;
        goto L28
    L26:
        if (r16.equals("fill") == false) goto L28;
        r8 = 2;
        goto L28
    L15:
        if (r5.equals("") == true) goto L17;
        r2.colorvalue = Color.parseColor(r7.optString(r5, "0xFF000000"));     // Catch: Throwable -> L59
        goto L17
    L11:
        if (r3.equals("") == true) goto L13;
        r2.imageUrl = r6.optString(r3);     // Catch: Throwable -> L59
        goto L13
    L6:
        r4 = "defaultcolorkey";
    L59:
        th = move-exception;
        PushLog.inst().log("parseImageViews failed:" + Log.getStackTraceString(th));
    }

    private void parseLayoutViews(int r6, int r7, ViewEntity r8, int r9, JSONObject r10) {
        String r0 = r10.optString("type");     // Catch: Throwable -> L19
        byte r1 = -1;
        int r2 = r0.hashCode();     // Catch: Throwable -> L19
        if (r2 == (-1102672091)) goto L11;
        if (r2 == (-554435892)) goto L8;
    L13:
        if (r1 == 0) goto L17;
        if (r1 == 1) goto L16;
        PushLog.inst().log("parseLayoutViews default:");     // Catch: Throwable -> L19
        return;
    L16:
        parseRelativeLayoutViews(r6, r7, r8, r9, r10);     // Catch: Throwable -> L19
        return;
    L17:
        parseLinearLayoutViews(r6, r7, r8, r9, r10);     // Catch: Throwable -> L19
        return;
    L8:
        if (r0.equals("relative") == false) goto L13;
        r1 = 1;
        goto L13
    L11:
        if (r0.equals("linear") == false) goto L13;
        r1 = 0;
    L19:
        th = move-exception;
        PushLog.inst().log("parseLayoutViews failed:" + Log.getStackTraceString(th));
    }

    private void parseLinearLayoutViews(int r21, int r22, ViewEntity r23, int r24, JSONObject r25) {
        String r1 = r25.optString(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);     // Catch: Throwable -> L159
        int r2 = r25.optInt("size");     // Catch: Throwable -> L159
        JSONObject r9 = r25.optJSONObject("padding");     // Catch: Throwable -> L159
        JSONObject r10 = r25.optJSONObject(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);     // Catch: Throwable -> L159
        Rect r3 = getPadding(r9);     // Catch: Throwable -> L159
        int r11 = (r21 - r3.left) - r3.right;     // Catch: Throwable -> L159
        int r12 = (r22 - r3.top) - r3.bottom;     // Catch: Throwable -> L159
        int[] r14 = new int[3];     // Catch: Throwable -> L159
        byte r4 = -1;
        int r5 = r1.hashCode();     // Catch: Throwable -> L159
        int r6 = 0;
        if (r5 == (-1984141450)) goto L12;
        if (r5 == 1387629604) goto L9;
    L14:
        RemoteViews r7 = null;
        if (r4 == 0) goto L92;
        if (r4 != 1) goto L19;
        if (r2 != 2) goto L53;
        if (this.isLarge == false) goto L27;
        int r8 = R.layout.notification_linearlayout_large_vertical2;
    L29:
        if (this.isRemoteViews == false) goto L31;
        RemoteViews r13 = new RemoteViews(this.context.getPackageName(), r8);     // Catch: Throwable -> L159
        View r15 = null;
        r7 = r13;
    L32:
        ViewEntity r16 = new ViewEntity(r7, r15, this.isRemoteViews);     // Catch: Throwable -> L159
        r14[0] = R.id.notification_vertical2_0;     // Catch: Throwable -> L159
        if (r25.has("childs") == false) goto L35;
        JSONArray r17 = r25.getJSONArray("childs");     // Catch: Throwable -> L159
    L37:
        if (r17.length() <= 0) goto L42;
        JSONArray r18 = r17.getJSONArray(0);     // Catch: Throwable -> L159
        if (r18.length() <= 0) goto L42;
        parseChildViews(r11, r12 / 2, r16, r14[0], r18);     // Catch: Throwable -> L159
    L42:
        r14[1] = R.id.notification_vertical2_1;     // Catch: Throwable -> L159
        if (r25.has("childs") == false) goto L45;
        JSONArray r19 = r25.getJSONArray("childs");     // Catch: Throwable -> L159
    L47:
        if (r19.length() <= 1) goto L51;
        JSONArray r20 = r19.getJSONArray(1);     // Catch: Throwable -> L159
        if (r20.length() <= 0) goto L51;
        parseChildViews(r11, r12 / 2, r16, r14[1], r20);     // Catch: Throwable -> L159
    L51:
        ViewEntity r26 = r16;
        r6 = R.id.notification_vertical2;
    L157:
        parsePadding(r26, r6, r9);     // Catch: Throwable -> L159
        parseClick(r26, r10, r6);     // Catch: Throwable -> L159
        r23.addView(r24, r26);     // Catch: Throwable -> L159
        return;
    L45:
        r19 = new JSONArray();     // Catch: Throwable -> L159
        goto L47
    L35:
        r17 = new JSONArray();     // Catch: Throwable -> L159
        goto L37
    L31:
        r15 = inflater.inflate(r8, (ViewGroup) r23.mView, false);     // Catch: Throwable -> L159
        goto L32
    L27:
        r8 = R.layout.notification_linearlayout_vertical2;
        goto L29
    L53:
        if (r2 != 3) goto L88;
        if (this.isRemoteViews == false) goto L57;
        View r27 = null;
        r7 = new RemoteViews(this.context.getPackageName(), R.layout.notification_linearlayout_vertical3);     // Catch: Throwable -> L159
    L58:
        ViewEntity r28 = new ViewEntity(r7, r27, this.isRemoteViews);     // Catch: Throwable -> L159
        r14[0] = R.id.notification_vertical3_0;     // Catch: Throwable -> L159
        if (r25.has("childs") == false) goto L61;
        JSONArray r29 = r25.getJSONArray("childs");     // Catch: Throwable -> L159
    L63:
        if (r29.length() <= 0) goto L68;
        JSONArray r110 = r29.getJSONArray(0);     // Catch: Throwable -> L159
        if (r110.length() <= 0) goto L68;
        parseChildViews(r11, r12 / 3, r28, r14[0], r110);     // Catch: Throwable -> L159
    L68:
        r14[1] = R.id.notification_vertical3_1;     // Catch: Throwable -> L159
        if (r25.has("childs") == false) goto L71;
        JSONArray r30 = r25.getJSONArray("childs");     // Catch: Throwable -> L159
    L73:
        if (r30.length() <= 1) goto L77;
        JSONArray r31 = r30.getJSONArray(1);     // Catch: Throwable -> L159
        if (r31.length() <= 0) goto L77;
        parseChildViews(r11, r12 / 3, r28, r14[1], r31);     // Catch: Throwable -> L159
    L77:
        r14[2] = R.id.notification_vertical3_2;     // Catch: Throwable -> L159
        if (r25.has("childs") == false) goto L80;
        JSONArray r32 = r25.getJSONArray("childs");     // Catch: Throwable -> L159
    L82:
        if (r32.length() <= 2) goto L86;
        JSONArray r33 = r32.getJSONArray(2);     // Catch: Throwable -> L159
        if (r33.length() <= 0) goto L86;
        parseChildViews(r11, r12 / 3, r28, r14[2], r33);     // Catch: Throwable -> L159
    L86:
        r26 = r28;
        r6 = R.id.notification_vertical3;
        goto L157
    L80:
        r32 = new JSONArray();     // Catch: Throwable -> L159
        goto L82
    L71:
        r30 = new JSONArray();     // Catch: Throwable -> L159
        goto L73
    L61:
        r29 = new JSONArray();     // Catch: Throwable -> L159
        goto L63
    L57:
        r27 = inflater.inflate(R.layout.notification_linearlayout_vertical3, (ViewGroup) r23.mView, false);     // Catch: Throwable -> L159
        goto L58
    L88:
        if (this.isRemoteViews == false) goto L90;
        View r34 = null;
        r7 = new RemoteViews(this.context.getPackageName(), R.layout.notification_framelayout);     // Catch: Throwable -> L159
    L91:
        r26 = new ViewEntity(r7, r34, this.isRemoteViews);     // Catch: Throwable -> L159
        goto L157
    L90:
        r34 = inflater.inflate(R.layout.notification_framelayout, (ViewGroup) r23.mView, false);     // Catch: Throwable -> L159
        goto L91
    L19:
        if (this.isRemoteViews == false) goto L21;
        View r35 = null;
        r7 = new RemoteViews(this.context.getPackageName(), R.layout.notification_framelayout);     // Catch: Throwable -> L159
    L22:
        r26 = new ViewEntity(r7, r35, this.isRemoteViews);     // Catch: Throwable -> L159
        r6 = R.id.notification_main;
        goto L157
    L21:
        r35 = inflater.inflate(R.layout.notification_framelayout, (ViewGroup) r23.mView, false);     // Catch: Throwable -> L159
        goto L22
    L92:
        if (r2 != 2) goto L118;
        if (this.isRemoteViews == false) goto L96;
        View r36 = null;
        r7 = new RemoteViews(this.context.getPackageName(), R.layout.notification_linearlayout_horizontal2);     // Catch: Throwable -> L159
    L97:
        ViewEntity r37 = new ViewEntity(r7, r36, this.isRemoteViews);     // Catch: Throwable -> L159
        r14[0] = R.id.notification_horizontal2_0;     // Catch: Throwable -> L159
        if (r25.has("childs") == false) goto L100;
        JSONArray r38 = r25.getJSONArray("childs");     // Catch: Throwable -> L159
    L102:
        if (r38.length() <= 0) goto L107;
        JSONArray r111 = r38.getJSONArray(0);     // Catch: Throwable -> L159
        if (r111.length() <= 0) goto L107;
        parseChildViews(r11 / 2, r12, r37, r14[0], r111);     // Catch: Throwable -> L159
    L107:
        r14[1] = R.id.notification_horizontal2_1;     // Catch: Throwable -> L159
        if (r25.has("childs") == false) goto L110;
        JSONArray r39 = r25.getJSONArray("childs");     // Catch: Throwable -> L159
    L112:
        if (r39.length() <= 1) goto L116;
        JSONArray r40 = r39.getJSONArray(1);     // Catch: Throwable -> L159
        if (r40.length() <= 0) goto L116;
        parseChildViews(r11 / 2, r12, r37, r14[1], r40);     // Catch: Throwable -> L159
    L116:
        r26 = r37;
        r6 = R.id.notification_horizontal2;
        goto L157
    L110:
        r39 = new JSONArray();     // Catch: Throwable -> L159
        goto L112
    L100:
        r38 = new JSONArray();     // Catch: Throwable -> L159
        goto L102
    L96:
        r36 = inflater.inflate(R.layout.notification_linearlayout_horizontal2, (ViewGroup) r23.mView, false);     // Catch: Throwable -> L159
        goto L97
    L118:
        if (r2 != 3) goto L153;
        if (this.isRemoteViews == false) goto L122;
        View r41 = null;
        r7 = new RemoteViews(this.context.getPackageName(), R.layout.notification_linearlayout_horizontal3);     // Catch: Throwable -> L159
    L123:
        ViewEntity r42 = new ViewEntity(r7, r41, this.isRemoteViews);     // Catch: Throwable -> L159
        r14[0] = R.id.notification_horizontal3_0;     // Catch: Throwable -> L159
        if (r25.has("childs") == false) goto L126;
        JSONArray r43 = r25.getJSONArray("childs");     // Catch: Throwable -> L159
    L128:
        if (r43.length() <= 0) goto L133;
        JSONArray r112 = r43.getJSONArray(0);     // Catch: Throwable -> L159
        if (r112.length() <= 0) goto L133;
        parseChildViews(r11 / 3, r12, r42, r14[0], r112);     // Catch: Throwable -> L159
    L133:
        r14[1] = R.id.notification_horizontal3_1;     // Catch: Throwable -> L159
        if (r25.has("childs") == false) goto L136;
        JSONArray r44 = r25.getJSONArray("childs");     // Catch: Throwable -> L159
    L138:
        if (r44.length() <= 1) goto L142;
        JSONArray r45 = r44.getJSONArray(1);     // Catch: Throwable -> L159
        if (r45.length() <= 0) goto L142;
        parseChildViews(r11 / 3, r12, r42, r14[1], r45);     // Catch: Throwable -> L159
    L142:
        r14[2] = R.id.notification_horizontal3_2;     // Catch: Throwable -> L159
        if (r25.has("childs") == false) goto L145;
        JSONArray r46 = r25.getJSONArray("childs");     // Catch: Throwable -> L159
    L147:
        if (r46.length() <= 2) goto L151;
        JSONArray r47 = r46.getJSONArray(2);     // Catch: Throwable -> L159
        if (r47.length() <= 0) goto L151;
        parseChildViews(r11 / 3, r12, r42, r14[2], r47);     // Catch: Throwable -> L159
    L151:
        r26 = r42;
        r6 = R.id.notification_horizontal3;
        goto L157
    L145:
        r46 = new JSONArray();     // Catch: Throwable -> L159
        goto L147
    L136:
        r44 = new JSONArray();     // Catch: Throwable -> L159
        goto L138
    L126:
        r43 = new JSONArray();     // Catch: Throwable -> L159
        goto L128
    L122:
        r41 = inflater.inflate(R.layout.notification_linearlayout_horizontal3, (ViewGroup) r23.mView, false);     // Catch: Throwable -> L159
        goto L123
    L153:
        if (this.isRemoteViews == false) goto L155;
        View r48 = null;
        r7 = new RemoteViews(this.context.getPackageName(), R.layout.notification_framelayout);     // Catch: Throwable -> L159
    L156:
        r26 = new ViewEntity(r7, r48, this.isRemoteViews);     // Catch: Throwable -> L159
        goto L157
    L155:
        r48 = inflater.inflate(R.layout.notification_framelayout, (ViewGroup) r23.mView, false);     // Catch: Throwable -> L159
        goto L156
    L9:
        if (r1.equals("horizontal") == false) goto L14;
        r4 = 0;
        goto L14
    L12:
        if (r1.equals("vertical") == false) goto L14;
        r4 = 1;
    L159:
        th = move-exception;
        PushLog.inst().log("parseLinearLayoutViews failed:" + Log.getStackTraceString(th));
    }

    private Rect parsePadding(ViewEntity r17, int r18, JSONObject r19) {
        Rect r7 = new Rect();
        if (r19 == null) goto L33;
        int r9 = 0;
        if (r19.has("left") == false) goto L7;
        int r6 = r19.getInt("left");     // Catch: JSONException -> L27
    L9:
        if (r19.has("right") == false) goto L11;
        int r5 = r19.getInt("right");     // Catch: JSONException -> L27
    L13:
        if (r19.has("top") == false) goto L15;
        int r4 = r19.getInt("top");     // Catch: JSONException -> L27
    L17:
        if (r19.has("bottom") == false) goto L19;
        r9 = r19.getInt("bottom");     // Catch: JSONException -> L27
    L19:
        Rect r2 = new Rect(r6, r4, r5, r9);     // Catch: JSONException -> L27
    L25:
        e = e;
        r7 = r2;
    L28:
        e.printStackTrace();
        return r7;
    L21:
        if (r17.isRemoteViews == false) goto L23;
        r17.mRemoteView.setViewPadding(r18, dpToPx(r6), dpToPx(r4), dpToPx(r5), dpToPx(r9));     // Catch: JSONException -> L25
    L34:
        return r2;
    L23:
        r17.mView.setPadding(dpToPx(r6), dpToPx(r4), dpToPx(r5), dpToPx(r9));     // Catch: JSONException -> L25
        goto L34
    L15:
        r4 = 0;
        goto L17
    L11:
        r5 = 0;
        goto L13
    L7:
        r6 = 0;
    L27:
        e = e;
        goto L28
    L33:
        return r7;
    }

    private void parseRelativeLayoutViews(int r16, int r17, ViewEntity r18, int r19, JSONObject r20) {
        PushLog.inst().log("parseRelativeLayoutViews start:" + this.notificationId);     // Catch: Throwable -> L55
        String r2 = r20.optString("align", "");     // Catch: Throwable -> L55
        int r3 = r20.optInt("width", 0);     // Catch: Throwable -> L55
        int r5 = r20.optInt("height", 0);     // Catch: Throwable -> L55
        if (r3 <= 260) goto L6;
        r3 = 260;
    L6:
        if (r5 <= 260) goto L8;
        r5 = 260;
    L8:
        JSONObject r8 = r20.optJSONObject("padding");     // Catch: Throwable -> L55
        JSONObject r9 = r20.optJSONObject(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);     // Catch: Throwable -> L55
        byte r6 = -1;
        switch(r2.hashCode()) {
            case -1383228885: goto L21;
            case 115029: goto L18;
            case 3317767: goto L15;
            case 108511772: goto L12;
            default: goto L24;
        };     // Catch: Throwable -> L55
    L24:
        if (r6 == 0) goto L39;
        if (r6 == 1) goto L36;
        if (r6 == 2) goto L32;
        if (r6 != 3) goto L43;
        Integer[] r4 = new AnonymousClass8(this).get(Integer.valueOf(r5));     // Catch: Throwable -> L55
        if (r4 == null) goto L43;
        int r10 = r4[0].intValue();     // Catch: Throwable -> L55
        Integer r7 = r4[1];     // Catch: Throwable -> L55
    L42:
        int r14 = r10;
        int r11 = r7.intValue();     // Catch: Throwable -> L55
        int r12 = r14;
    L44:
        RemoteViews r13 = null;
        if (this.isRemoteViews == false) goto L47;
        RemoteViews r15 = new RemoteViews(this.context.getPackageName(), r12);     // Catch: Throwable -> L55
        View r21 = null;
        r13 = r15;
    L48:
        ViewEntity r110 = new ViewEntity(r13, r21, this.isRemoteViews);     // Catch: Throwable -> L55
        JSONArray r1 = r20.optJSONArray("childs");     // Catch: Throwable -> L55
        if (r1 == null) goto L53;
        JSONArray r22 = r1.getJSONArray(0);     // Catch: Throwable -> L55
        if (r22.length() <= 0) goto L53;
        Rect r23 = getPadding(r8);     // Catch: Throwable -> L55
        parseChildViews((r16 - r23.left) - r23.right, (r17 - r23.top) - r23.bottom, r110, r11, r22);     // Catch: Throwable -> L55
    L53:
        parsePadding(r110, r11, r8);     // Catch: Throwable -> L55
        parseClick(r110, r9, r11);     // Catch: Throwable -> L55
        r18.addView(r19, r110);     // Catch: Throwable -> L55
        return;
    L47:
        r21 = inflater.inflate(r12, (ViewGroup) r18.mView, false);     // Catch: Throwable -> L55
    L43:
        r12 = R.layout.notification_framelayout;
        r11 = R.id.notification_main;
        goto L44
    L32:
        Integer[] r24 = new AnonymousClass7(this).get(Integer.valueOf(r3));     // Catch: Throwable -> L55
        if (r24 == null) goto L43;
        r10 = r24[0].intValue();     // Catch: Throwable -> L55
        r7 = r24[1];     // Catch: Throwable -> L55
        goto L42
    L36:
        Integer[] r25 = new AnonymousClass6(this).get(Integer.valueOf(r5));     // Catch: Throwable -> L55
        if (r25 == null) goto L43;
        r10 = r25[0].intValue();     // Catch: Throwable -> L55
        r7 = r25[1];     // Catch: Throwable -> L55
        goto L42
    L39:
        Integer[] r26 = new AnonymousClass5(this).get(Integer.valueOf(r3));     // Catch: Throwable -> L55
        if (r26 == null) goto L43;
        r10 = r26[0].intValue();     // Catch: Throwable -> L55
        r7 = r26[1];     // Catch: Throwable -> L55
        goto L42
    L12:
        if (r2.equals("right") == false) goto L24;
        r6 = 0;
        goto L24
    L15:
        if (r2.equals("left") == false) goto L24;
        r6 = 2;
        goto L24
    L18:
        if (r2.equals("top") == false) goto L24;
        r6 = 3;
        goto L24
    L21:
        if (r2.equals("bottom") == false) goto L24;
        r6 = 1;
    L55:
        th = move-exception;
        PushLog.inst().log("YYPushCustomViewUtil,parseRelativeLayoutViews,erro= " + th);
    }

    private void parseTextViews(int r18, int r19, ViewEntity r20, int r21, JSONObject r22) {
        JSONObject r3 = r22.optJSONObject("padding");     // Catch: Throwable -> L99
        JSONObject r4 = r22.optJSONObject(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);     // Catch: Throwable -> L99
        int r5 = r22.optInt("singleline", 1);     // Catch: Throwable -> L99
        if (this.isDark == false) goto L7;
        String r7 = "darkcolorkey";
    L6:
        String r8 = r22.optString(r7);     // Catch: Throwable -> L99
        String r9 = r22.optString("textkey");     // Catch: Throwable -> L99
        JSONObject r10 = this.yycustompushdata.optJSONObject("textmap");     // Catch: Throwable -> L99
        JSONObject r11 = this.yycustompushdata.optJSONObject("colormap");     // Catch: Throwable -> L99
        if (r10 != null) goto L12;
    L14:
        String r12 = "";
    L16:
        if (r11 != null) goto L18;
    L20:
        int r13 = 0;
    L21:
        String r14 = r22.optString("textstyle");     // Catch: Throwable -> L99
        int r15 = r22.optInt("fontsize", 10);     // Catch: Throwable -> L99
        String r2 = r22.optString("align");     // Catch: Throwable -> L99
        switch(r2.hashCode()) {
            case -1436089959: goto L40;
            case -1364013995: goto L37;
            case 100571: goto L34;
            case 55433166: goto L31;
            case 109757538: goto L28;
            case 839444514: goto L25;
            default: goto L42;
        };     // Catch: Throwable -> L99
    L42:
        byte r6 = -1;
    L43:
        if (r6 == 0) goto L65;
        if (r6 == 1) goto L61;
        if (r6 == 2) goto L60;
        if (r6 == 5) goto L56;
        if (r6 == 6) goto L52;
        if (r5 != 0) goto L50;
        int r16 = R.layout.notification_textview_start;
    L51:
        int r17 = R.id.notification_text_start;
    L69:
        SpannableString r110 = new SpannableString(r12);     // Catch: Throwable -> L99
        switch(r14.hashCode()) {
            case -1178781136: goto L82;
            case -1039745817: goto L79;
            case 3029637: goto L76;
            case 1734741290: goto L73;
            default: goto L84;
        };     // Catch: Throwable -> L99
    L84:
        byte r23 = -1;
    L85:
        if (r23 == 0) goto L92;
        if (r23 == 1) goto L91;
        if (r23 == 2) goto L90;
        StyleSpan r24 = new StyleSpan(0);     // Catch: Throwable -> L99
        int r111 = r110.length();     // Catch: Throwable -> L99
    L89:
        r110.setSpan(r24, 0, r111, 0);     // Catch: Throwable -> L99
        RemoteViews r112 = null;
        if (r20.isRemoteViews == false) goto L96;
        RemoteViews r25 = new RemoteViews(this.context.getPackageName(), r16);     // Catch: Throwable -> L99
        r25.setTextColor(r17, r13);     // Catch: Throwable -> L99
        r25.setTextViewTextSize(r17, 1, r15);     // Catch: Throwable -> L99
        r25.setTextViewText(r17, r110);     // Catch: Throwable -> L99
        View r26 = null;
        r112 = r25;
    L97:
        ViewEntity r27 = new ViewEntity(r112, r26, r20.isRemoteViews);     // Catch: Throwable -> L99
        parsePadding(r27, r17, r3);     // Catch: Throwable -> L99
        parseClick(r27, r4, r17);     // Catch: Throwable -> L99
        r20.addView(r21, r27);     // Catch: Throwable -> L99
        return;
    L96:
        r26 = inflater.inflate(r16, (ViewGroup) r20.mView, false);     // Catch: Throwable -> L99
        TextView r28 = (TextView) r26.findViewById(r17);     // Catch: Throwable -> L99
        r28.setTextColor(r13);     // Catch: Throwable -> L99
        r28.setTextSize(r15);     // Catch: Throwable -> L99
        r28.setText(r110);     // Catch: Throwable -> L99
        goto L97
    L90:
        r24 = new StyleSpan(3);     // Catch: Throwable -> L99
        r111 = r110.length();     // Catch: Throwable -> L99
        goto L89
    L91:
        r24 = new StyleSpan(2);     // Catch: Throwable -> L99
        r111 = r110.length();     // Catch: Throwable -> L99
        goto L89
    L92:
        r24 = new StyleSpan(1);     // Catch: Throwable -> L99
        r111 = r110.length();     // Catch: Throwable -> L99
        goto L89
    L73:
        if (r14.equals("bold_italic") == false) goto L84;
        r23 = 2;
        goto L85
    L76:
        if (r14.equals("bold") == false) goto L84;
        r23 = 0;
        goto L85
    L79:
        if (r14.equals("normal") == false) goto L84;
        r23 = 4;
        goto L85
    L82:
        if (r14.equals("italic") == false) goto L84;
        r23 = 1;
        goto L85
    L50:
        r16 = R.layout.notification_textview_start_singgleline;
        goto L51
    L52:
        if (r5 != 0) goto L54;
        r16 = R.layout.notification_textview_right_top;
    L55:
        r17 = R.id.notification_text_right_top;
        goto L69
    L54:
        r16 = R.layout.notification_textview_right_top_singgleline;
        goto L55
    L56:
        if (r5 != 0) goto L58;
        r16 = R.layout.notification_textview_left_top;
    L59:
        r17 = R.id.notification_text_left_top;
        goto L69
    L58:
        r16 = R.layout.notification_textview_left_top_singgleline;
        goto L59
    L60:
        r16 = R.layout.notification_textview_marquee;
        r17 = R.id.notification_marquee_text;
        goto L69
    L61:
        if (r5 != 0) goto L63;
        r16 = R.layout.notification_textview_center;
    L64:
        r17 = R.id.notification_text_center;
        goto L69
    L63:
        r16 = R.layout.notification_textview_center_singleline;
        goto L64
    L65:
        if (r5 != 0) goto L67;
        r16 = R.layout.notification_textview_end;
    L68:
        r17 = R.id.notification_text_end;
        goto L69
    L67:
        r16 = R.layout.notification_textview_end_singgleline;
        goto L68
    L25:
        if (r2.equals("marquee") == false) goto L42;
        r6 = 2;
        goto L43
    L28:
        if (r2.equals("start") == false) goto L42;
        r6 = 4;
        goto L43
    L31:
        if (r2.equals("leftTop") == false) goto L42;
        r6 = 5;
        goto L43
    L34:
        if (r2.equals("end") == false) goto L42;
        r6 = 0;
        goto L43
    L37:
        if (r2.equals("center") == false) goto L42;
        r6 = 1;
        goto L43
    L40:
        if (r2.equals("rightTop") == false) goto L42;
        r6 = 6;
        goto L43
    L18:
        if (r8.equals("") == true) goto L20;
        r13 = Color.parseColor(r11.optString(r8, "#FF000000"));     // Catch: Throwable -> L99
        goto L21
    L12:
        if (r9.equals("") == true) goto L14;
        r12 = r10.optString(r9);     // Catch: Throwable -> L99
        goto L16
    L7:
        r7 = "defaultcolorkey";
    L99:
        th = move-exception;
        PushLog.inst().log("parseTextViews failed:" + Log.getStackTraceString(th));
    }

    private Bitmap reSizeDefaultImg(Context r8, int r9, int r10, int r11) {
        Bitmap r12 = getBitmap(r8, r9);     // Catch: Throwable -> L12
        if (r12.getWidth() <= r10) goto L5;
    L8:
        Matrix r5 = new Matrix();     // Catch: Throwable -> L12
        r5.preScale(r10, r11);     // Catch: Throwable -> L12
        Bitmap r13 = Bitmap.createBitmap(r12, 0, 0, r10, r11, r5, false);     // Catch: Throwable -> L12
        if (r12.isRecycled() == true) goto L11;
        r12.recycle();     // Catch: Throwable -> L12
    L11:
        return r13;
    L5:
        if (r12.getHeight() > r11) goto L8;
        return r12;
    L12:
        th = move-exception;
        PushLog.inst().log("YYPushCustomViewUtil- reSizeDefaultImg: " + Log.getStackTraceString(th));
        return null;
    }

    public void handlePushImages() {
    L23:
        th = move-exception;
        PushLog.inst().log("YYPushCustomViewUtil.erro= " + th.toString());
        return;
    L3:
        if (this.imageTargetList.size() <= 0) goto L21;
        Iterator<YYPushImageTarget> r0 = this.imageTargetList.iterator();     // Catch: Throwable -> L23
    L6:
        if (r0.hasNext() == false) goto L21;
        final YYPushImageTarget r1 = r0.next();     // Catch: Throwable -> L23
        String r2 = r1.type;     // Catch: Throwable -> L23
        byte r3 = -1;
        int r4 = r2.hashCode();     // Catch: Throwable -> L23
        if (r4 == 94842723) goto L16;
        if (r4 == 100313435) goto L13;
    L18:
        if (r3 != 0) goto L19;
        this.mainHandler.post(new AnonymousClass1(this, r1));     // Catch: Throwable -> L23
        goto L6
    L19:
        final Bitmap r5 = Bitmap.createBitmap(dpToPx(r1.width), dpToPx(r1.height), Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L23
        r5.eraseColor(r1.colorvalue);     // Catch: Throwable -> L23
        this.mainHandler.post(new AnonymousClass2(this, r5, r1));     // Catch: Throwable -> L23
        goto L6
    L13:
        if (r2.equals("image") == false) goto L18;
        r3 = 0;
        goto L18
    L16:
        if (r2.equals(RemoteMessageConst.Notification.COLOR) == false) goto L18;
        r3 = 2;
    L21:
        this.imageTargetList.clear();     // Catch: Throwable -> L23
    }

    public void handlePushImages(Notification r19, int r20) {
    L26:
        th = move-exception;
        PushLog.inst().log("YYPushCustomViewUtil.erro= " + th.toString());
        return;
    L4:
        if (this.imageTargetList.size() <= 0) goto L23;
        NotificationHandler r14 = new NotificationHandler(this.context, this.imageTargetList.size(), r20, r19);     // Catch: Throwable -> L26
        Iterator<YYPushImageTarget> r15 = this.imageTargetList.iterator();     // Catch: Throwable -> L26
    L7:
        if (r15.hasNext() == false) goto L24;
        final YYPushImageTarget r12 = r15.next();     // Catch: Throwable -> L26
        Iterator<YYPushImageTarget> r17 = r15;
        final b r11 = new b(this.context, r12.mViewEntity, r12.id, r19, r20, r12.width, r12.height, r12.cornerradius, this.mpushId, r14);     // Catch: Throwable -> L26
        r11.i = r12.imageUrl;     // Catch: Throwable -> L26
        r11.h = this.mpushId;     // Catch: Throwable -> L26
        String r2 = r12.type;     // Catch: Throwable -> L26
        byte r3 = -1;
        int r4 = r2.hashCode();     // Catch: Throwable -> L26
        if (r4 == 94842723) goto L17;
        if (r4 == 100313435) goto L14;
    L19:
        if (r3 == 0) goto L21;
        final Bitmap r5 = Bitmap.createBitmap(dpToPx(r12.width), dpToPx(r12.height), Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L26
        r5.eraseColor(r12.colorvalue);     // Catch: Throwable -> L26
        this.mainHandler.post(new AnonymousClass4(this, r5, r12, r11));     // Catch: Throwable -> L26
    L22:
        r15 = r17;
        goto L7
    L21:
        this.mainHandler.post(new AnonymousClass3(this, r12, r11));     // Catch: Throwable -> L26
        goto L22
    L14:
        if (r2.equals("image") == false) goto L19;
        r3 = 0;
        goto L19
    L17:
        if (r2.equals(RemoteMessageConst.Notification.COLOR) == false) goto L19;
        r3 = 2;
    L24:
        this.imageTargetList.clear();     // Catch: Throwable -> L26
        return;
    L23:
        u0.d(this.context).f(r20, r19);     // Catch: Throwable -> L26
        goto L24
    }

    public void init(String r1, long r2, String r4, JSONObject r5, Context r6, boolean r7, String r8, IImgFailCallback r9) {
        this.mpushId = r1;     // Catch: Throwable -> L4
        this.msgId = r2;     // Catch: Throwable -> L4
        this.channelType = r4;     // Catch: Throwable -> L4
        this.imgFailCallback = r9;     // Catch: Throwable -> L4
        this.context = r6;     // Catch: Throwable -> L4
        this.payload = r5;     // Catch: Throwable -> L4
        this.templateData = r8;     // Catch: Throwable -> L4
        this.isDark = new NoficationBar().isDarkNotificationBar(r6);     // Catch: Throwable -> L4
        this.isLarge = r7;     // Catch: Throwable -> L4
        this.notificationId = NotificationUtil.createNotificationId(r2);     // Catch: Throwable -> L4
        this.glideListener = TemplateManager.getInstance().getConfig().getGlideListener();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        PushLog.inst().log("YYPushCustomViewUtil,init,erro =" + th);
    }

    public ViewEntity parsePushCustomContent() {
        return parsePushCustomContent(true, null, null);
    }

    public ViewEntity parsePushCustomContent(boolean r19, LinearLayout r20, OnViewClickListener r21) {
        String r2 = "";
        this.mViewListener = r21;
        this.isRemoteViews = r19;
        ViewEntity r3 = null;
        initScreen(this.context);     // Catch: Throwable -> L39
        if (this.isLarge == false) goto L10;
        this.yycustompushdata = this.payload.optJSONObject("yycustompushlargedata");     // Catch: Throwable -> L39
        if (r19 == false) goto L8;
        RemoteViews r4 = new RemoteViews(this.context.getPackageName(), R.layout.notification_framelayout_256dp);     // Catch: Throwable -> L39
        View r1 = null;
    L9:
        int r6 = 256;
    L16:
        PushLog.inst().log("width=" + screenWidth + ",height=" + r6);     // Catch: Throwable -> L39
        JSONObject r8 = new JSONObject(this.templateData);     // Catch: Throwable -> L39
        JSONArray r9 = r8.optJSONArray("childs");     // Catch: Throwable -> L39
        JSONObject r10 = r8.optJSONObject(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);     // Catch: Throwable -> L39
        if (r10 == null) goto L29;
        String r11 = r10.optString("skiplinkkey", "");     // Catch: Throwable -> L39
        JSONObject r12 = this.yycustompushdata.optJSONObject("skiplinkmap");     // Catch: Throwable -> L39
        if (r12 != null) goto L21;
    L25:
        int r13 = r6;
        Intent r5 = ClickIntentUtil.createIntent(this.context, this.payload.toString(), r2, this.mpushId, this.notificationId, this.msgId, this.channelType);     // Catch: Throwable -> L39
        if (r19 == false) goto L28;
        r4.setOnClickPendingIntent(R.id.notification_main, PendingIntentUtil.getActivity(this.context, this.notificationId, r5, 134217728));     // Catch: Throwable -> L39
    L30:
        ViewEntity r14 = new ViewEntity(r4, r1, r19);     // Catch: Throwable -> L39
    L37:
        th = th;
        r3 = r14;
    L40:
        PushLog.inst().log("parsePushCustomContent failed:" + Log.getStackTraceString(th));
        return r3;
    L32:
        if (r9.length() <= 0) goto L46;
        JSONArray r7 = r9.getJSONArray(0);     // Catch: Throwable -> L37
        if (r7.length() <= 0) goto L47;
        parseChildViews(screenWidth, r13, r14, R.id.notification_main, r7);     // Catch: Throwable -> L37
        return r14;
    L47:
        return r14;
    L46:
        return r14;
    L28:
        r1.setOnClickListener(new ViewClickListener(this, r5));     // Catch: Throwable -> L39
        goto L30
    L21:
        if (r11.equals("") == true) goto L25;
        if (r12.has(r11) == false) goto L25;
        r2 = r12.getString(r11);     // Catch: Throwable -> L39
        goto L25
    L29:
        r13 = r6;
        goto L30
    L8:
        r1 = inflater.inflate(R.layout.notification_framelayout_256dp, r20, false);     // Catch: Throwable -> L39
        r4 = null;
        goto L9
    L10:
        this.yycustompushdata = this.payload.optJSONObject("yycustompushdata");     // Catch: Throwable -> L39
        int r15 = R.layout.notification_framelayout_64dp;
        r6 = 64;
        if (Build.VERSION.SDK_INT < 31) goto L13;
        r15 = R.layout.notification_framelayout_48dp;
        r6 = 48;
    L13:
        if (r19 == false) goto L15;
        r4 = new RemoteViews(this.context.getPackageName(), r15);     // Catch: Throwable -> L39
        r1 = null;
        goto L16
    L15:
        r1 = inflater.inflate(r15, r20, false);     // Catch: Throwable -> L39
        r4 = null;
    L39:
        th = th;
        goto L40
    }
}
