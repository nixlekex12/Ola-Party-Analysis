package com.yy.hiyo.mixmodule.shortcut;

import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.appcompat.widget.j0;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.content.pm.ShortcutManagerCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.u0;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class d extends com.yy.framework.core.b {
    public d(m r1) {
        super(r1);
    }

    public static boolean AO(Context r8, String r9) {
        if (r8 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r9) == true) goto L39;
        String r1 = "";
        if (TextUtils.isEmpty("") == false) goto L10;
        r1 = vO(r8);
    L10:
        ContentResolver r2 = r8.getContentResolver();
        if (TextUtils.isEmpty(r1) == true) goto L38;
        boolean r3 = true;
        Cursor r10 = r2.query(Uri.parse(r1), new String[]{"title", "iconResource"}, "title=?", new String[]{r9}, null);     // Catch: Exception -> L28
        if (r10 == null) goto L18;
        if (r10.getCount() <= 0) goto L18;
    L21:
        if (r10 == null) goto L32;
    L26:
        e = e;
    L30:
        com.yy.base.logger.m.c("Shortcut", "isShortCutExist", e, new Object[0]);
        goto L32
    L23:
        if (r10.isClosed() == true) goto L32;
        r10.close();     // Catch: Exception -> L26
    L32:
        return r3;
    L18:
        if (Build.VERSION.SDK_INT < 25) goto L20;
        b.a((ShortcutManager) j0.a(r8, ShortcutManager.class));     // Catch: Exception -> L28
    L20:
        r3 = false;
    L28:
        e = e;
        r3 = false;
        goto L30
    L38:
        return false;
    L39:
        return false;
    }

    private boolean BO(String r4, String r5) {
        if (this.mContext != null) goto L5;
        return false;
    L5:
        Intent r0 = new Intent("com.android.launcher.action.UNINSTALL_SHORTCUT");
        r0.putExtra("android.intent.extra.shortcut.NAME", r4);
        r0.putExtra("android.intent.extra.shortcut.INTENT", uO(this.mContext, r4, r5));
        this.mContext.sendBroadcast(r0);     // Catch: Exception -> L9
        return true;
    L9:
        e = move-exception;
        com.yy.base.logger.m.e("Shortcut", e);
        return false;
    }

    private boolean CO(String r3, String r4, Bitmap r5, String r6) {
        Context r0 = this.mContext;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (zO(r0, r6) == false) goto L9;
        com.yy.base.logger.m.l("Shortcut", "sendShortcutToDesktop shortcut had exit, id: %s", new Object[]{r6});
        return true;
    L9:
        Context r1 = this.mContext;
        return tO(r1, r3, uO(r1, r3, r4), r5, r6);
    }

    public static boolean tO(Context r2, String r3, Intent r4, Bitmap r5, String r6) {
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("Shortcut", e);
    L10:
        return false;
    L4:
        if (ShortcutManagerCompat.a(r2) == false) goto L10;
        r4.setAction("android.intent.action.VIEW");     // Catch: Exception -> L8
        r4.putExtra("duplicate", false);     // Catch: Exception -> L8
        ShortcutManagerCompat.b(r2, new ShortcutInfoCompat.a(r2, r6).b(IconCompat.g(r5)).e(r3).c(r4).a(), PendingIntent.getBroadcast(r2, 0, new Intent(r2, ShortcutReceiver.class), u0.a(134217728)).getIntentSender());     // Catch: Exception -> L8
        return true;
    }

    private static Intent uO(Context r1, String r2, String r3) {
        Intent r4 = ((com.yy.appbase.service.app.a) ServiceManagerProxy.getService(com.yy.appbase.service.app.a.class)).Hh(r1, r3);
        r4.setAction("shortcut_action");
        r4.putExtra("shortcut_title", r2);
        r4.putExtra("shortcut_url", URLEncoder.encode(r3));
        r4.putExtra("android.intent.extra.shortcut.INTENT", r2);
        return r4;
    }

    public static String vO(Context r3) {
        String r0 = wO(r3);
        if (r0 != null) goto L5;
    L6:
        r0 = yO(r3, xO(r3) + ".permission.READ_SETTINGS");
    L8:
        if (TextUtils.isEmpty(r0) == false) goto L11;
        r0 = "com.android.launcher3.settings";
    L11:
        return "content://" + r0 + "/favorites?notify=true";
    L5:
        if (r0.trim().equals("") == false) goto L8;
        goto L6
    }

    public static String wO(Context r1) {
        return yO(r1, "com.android.launcher.permission.READ_SETTINGS");
    }

    public static String xO(Context r3) {
        Intent r0 = new Intent("android.intent.action.MAIN");
        r0.addCategory("android.intent.category.HOME");
        ResolveInfo r4 = r3.getPackageManager().resolveActivity(r0, 0);
        if (r4 == null) goto L12;
        ActivityInfo r1 = r4.activityInfo;
        if (r1 == null) goto L12;
        if (r1.packageName.equals("android") == false) goto L11;
        return "";
    L11:
        return r4.activityInfo.packageName;
    L12:
        return "";
    }

    public static String yO(Context r0, String r1) {
        return "";
    }

    public static boolean zO(Context r2, String r3) {
        if (Build.VERSION.SDK_INT < 25) goto L18;
        ShortcutManager r4 = (ShortcutManager) j0.a(r2, ShortcutManager.class);
        if (r4 == null) goto L15;
        List r5 = b.a(r4);
        if (r.f(r5) == true) goto L22;
        Iterator r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L23;
        if (p1.k(c.a((ShortcutInfo) r6.next()), r3) == false) goto L10;
        return true;
    L23:
        return false;
    L22:
        return false;
    L15:
        return false;
    L18:
        return AO(r2, r3);
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r6) {
        Bitmap r0 = null;
        if (r6 != null) goto L5;
        return null;
    L5:
        int r1 = r6.what;
        if (r1 != com.yy.framework.core.d.MSG_SEND_SHORTCUT_TO_DESKTOP) goto L29;
        Bundle r7 = r6.getData();
        if (r7 == null) goto L27;
        int r2 = r7.getInt("iconRes", -1);
        if (r2 <= 0) goto L14;
        Drawable r3 = x0.e(r2);
        if ((r3 instanceof BitmapDrawable) == false) goto L14;
        r0 = ((BitmapDrawable) r3).getBitmap();
    L14:
        String r4 = r7.getString(RemoteMessageConst.Notification.URL);
        String r5 = r7.getString("title");
        String r8 = r7.getString("shortcut_id");
        if (TextUtils.isEmpty(r8) == false) goto L17;
        r8 = r5;
    L17:
        if (r0 != null) goto L20;
        r0 = (Bitmap) r7.getParcelable("iconBmp");
    L20:
        if (p1.G(r5) == false) goto L27;
        if (p1.G(r4) == false) goto L27;
        boolean r9 = CO(r5, r4, r0, r8);
    L25:
        return Boolean.valueOf(r9);
    L27:
        return Boolean.FALSE;
    L29:
        if (r1 != com.yy.framework.core.d.MSG_REMOVE_SHORTCUT_FROM_DESKTOP) goto L38;
        Bundle r10 = r6.getData();
        if (r10 == null) goto L47;
        String r11 = r10.getString(RemoteMessageConst.Notification.URL);
        String r12 = r10.getString("title");
        if (p1.G(r12) == false) goto L47;
        if (p1.G(r11) == false) goto L47;
        r9 = BO(r12, r11);
    L47:
        return super.handleMessageSync(r6);
    L38:
        if (r1 != com.yy.framework.core.d.MSG_CHECK_SHORTCUT_EXIST) goto L47;
        Object r13 = r6.obj;
        if ((r13 instanceof String) == false) goto L47;
        Context r14 = this.mContext;
        if (r14 == null) goto L44;
        r9 = zO(r14, (String) r13);
        goto L25
    L44:
        return Boolean.FALSE;
    }
}
