package com.yy.appbase.permission.helper;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    private static boolean a;
    private static boolean b;

    class a implements com.yy.appbase.permission.helper.a {
        a() {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
            e.a(false);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r1) {
            e.a(false);
        }
    }

    class b implements h0 {
        final /* synthetic */ Activity a;
        final /* synthetic */ com.yy.appbase.permission.helper.a b;

        b(Activity r1, com.yy.appbase.permission.helper.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            this.a.finish();
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            e.f(this.a, this.b);
        }
    }

    class c implements DialogInterface.OnCancelListener {
        final /* synthetic */ Activity a;

        c(Activity r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            this.a.finish();
        }
    }

    class d implements com.yy.appbase.permission.helper.a {
        d() {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
            e.b(false);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r1) {
            e.b(false);
        }
    }

    static {
    }

    private static boolean A(Context r1, Intent r2) {
        if (r1.getPackageManager().resolveActivity(r2, 64) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public static void B(Activity r6, com.yy.appbase.permission.helper.a r7) {
        String[] r4 = com.yy.appbase.permission.e.l;
        g.j(r6, "", x0.k(R.string.tips_request_permission_calendar_remider), x0.k(R.string.tips_request_permission_calendar_deny), r4, r7);
    }

    public static void C(Activity r10, @Nullable com.yy.appbase.permission.i r11, com.yy.appbase.permission.helper.a r12) {
        m.l("PermissionHelper", "checkCameraPermission", new Object[0]);
        String[] r8 = com.yy.appbase.permission.e.g;
        if (r11 != null) goto L5;
    L13:
        int r13 = R.string.permission_camera_access_instructions;
    L14:
        g.j(r10, "", x0.k(r13), r10.getString(R.string.toast_no_camera_permission), r8, r12);
        m.l("PermissionHelper", "checkCameraPermission end", new Object[0]);
        return;
    L5:
        if (r11.a() != 6) goto L7;
    L12:
        r13 = R.string.tips_apply_camera_permission;
        goto L14
    L7:
        if (r11.a() == 7) goto L12;
        if (r11.a() == 8) goto L12;
        if (r11.a() != 10) goto L13;
        goto L12
    }

    public static void D(Activity r10, com.yy.appbase.permission.helper.a r11) {
        m.l("PermissionHelper", "checkCameraPermission", new Object[0]);
        String[] r8 = com.yy.appbase.permission.e.g;
        g.j(r10, "", x0.k(R.string.permission_camera_access_instructions), r10.getString(R.string.toast_no_camera_permission), r8, r11);
        m.l("PermissionHelper", "checkCameraPermission end", new Object[0]);
    }

    public static void E(Activity r3, com.yy.appbase.permission.helper.a r4) {
        String[] r0 = com.yy.appbase.permission.e.k;
        if (t() == true) goto L9;
        if (b == true) goto L9;
        String r1 = x0.k(R.string.contact_pemission_access_illustate);
    L13:
        F(r3, r4, r1, false);
        return;
    L9:
        if (r(r3) == false) goto L12;
        if (r4 == null) goto L15;
        r4.b(r0);
        return;
    L15:
        return;
    L12:
        r1 = "";
        goto L13
    }

    private static void F(Activity r11, com.yy.appbase.permission.helper.a r12, String r13, boolean r14) {
        m.l("PermissionHelper", "checkContactPermission", new Object[0]);
        String[] r7 = com.yy.appbase.permission.e.k;
        g.k(r11, r13, "", x0.k(R.string.contact_pemission_tips), r7, r14, null, r12);
    }

    public static void G(Activity r8, com.yy.appbase.permission.helper.a r9, String r10) {
        String[] r4 = com.yy.appbase.permission.e.f;
        if (v(r8) == false) goto L7;
        if (r9 == null) goto L9;
        r9.b(r4);
        return;
    L9:
        return;
    L7:
        g.k(r8, r10, "", x0.k(R.string.permission_location_settting_instructions), r4, false, null, r9);
    }

    public static void H(Activity r3, com.yy.appbase.permission.helper.a r4, boolean r5) {
        String[] r0 = com.yy.appbase.permission.e.f;
        if (v(r3) == false) goto L8;
        if (r4 == null) goto L16;
        r4.b(r0);
        return;
    L16:
        return;
    L8:
        if (y() == false) goto L13;
        if (r5 == false) goto L11;
        String r6 = "";
    L14:
        I(r3, r4, r6, false);
        return;
    L11:
        if (r4 == null) goto L17;
        r4.a(r0);
        return;
    L17:
        return;
    L13:
        r6 = x0.k(R.string.permission_location_access_illustate);
        goto L14
    }

    private static void I(Activity r12, com.yy.appbase.permission.helper.a r13, String r14, boolean r15) {
        m.l("PermissionHelper", "checkLocationPermission", new Object[0]);
        d1.u("show_location_tips", true);
        String[] r8 = com.yy.appbase.permission.e.f;
        g.k(r12, r14, "", x0.k(R.string.permission_location_settting_instructions), r8, r15, null, r13);
        m.l("PermissionHelper", "checkLocationPermission end", new Object[0]);
    }

    public static void J(Activity r10, com.yy.appbase.permission.helper.a r11) {
        m.l("PermissionHelper", "checkRecordAudioPermission", new Object[0]);
        String[] r8 = com.yy.appbase.permission.e.h;
        g.j(r10, "", x0.k(R.string.permissionhelper_record_audio_access_instructions), x0.k(R.string.permission_record_audio_setting_instructions), r8, r11);
        m.l("PermissionHelper", "checkRecordAudioPermission end", new Object[0]);
    }

    public static void K(Activity r10, String r11, com.yy.appbase.permission.helper.a r12) {
        m.l("PermissionHelper", "checkRecordAudioPermission", new Object[0]);
        String[] r8 = com.yy.appbase.permission.e.h;
        g.j(r10, "", r11, x0.k(R.string.permission_record_audio_setting_instructions), r8, r12);
        m.l("PermissionHelper", "checkRecordAudioPermission end", new Object[0]);
    }

    public static void L(Activity r11, @Nullable com.yy.appbase.permission.i r12, com.yy.appbase.permission.helper.a r13) {
        m.l("PermissionHelper", "requestStoreAndCameraPermission", new Object[0]);
        if (Build.VERSION.SDK_INT < 33) goto L5;
        String[] r1 = {"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.CAMERA"};
    L6:
        String[] r7 = r1;
        if (r12 != null) goto L9;
    L11:
        int r2 = R.string.permission_camera_access_instructions;
    L12:
        g.k(r11, "", x0.k(r2), r11.getString(R.string.toast_no_camera_permission), r7, false, r12, r13);
        m.l("PermissionHelper", "requestStoreAndCameraPermission end", new Object[0]);
        return;
    L9:
        if (r12.a() != 9) goto L11;
        r2 = R.string.tips_apply_camera_permission;
        goto L12
    L5:
        r1 = new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
        goto L6
    }

    public static void M(Activity r9, com.yy.appbase.permission.helper.a r10) {
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(r9);
        f0 r8 = new f0(x0.k(R.string.permission_storage_access_suggestion), x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, false, new b(r9, r10));
        r8.c(new c(r9));
        r0.x(r8);
    }

    static /* synthetic */ boolean a(boolean r0) {
        a = r0;
        return r0;
    }

    static /* synthetic */ boolean b(boolean r0) {
        b = r0;
        return r0;
    }

    public static void c(Activity r0) {
        com.yy.appbase.permission.b.g(r0).execute();
    }

    public static void d(Activity r10, com.yy.appbase.permission.helper.a r11) {
        m.l("PermissionHelper", "checkAudioPermission", new Object[0]);
        if (Build.VERSION.SDK_INT >= 33) goto L6;
        i(r10, r11);
        return;
    L6:
        String[] r8 = com.yy.appbase.permission.e.c;
        g.j(r10, "", "", x0.k(R.string.permission_storage_setting_instructions), r8, r11);
        m.l("PermissionHelper", "checkAudioPermission end", new Object[0]);
    }

    public static void e(Activity r10, com.yy.appbase.permission.helper.a r11) {
        m.l("PermissionHelper", "checkImagePermission", new Object[0]);
        if (Build.VERSION.SDK_INT >= 33) goto L6;
        i(r10, r11);
        return;
    L6:
        String[] r8 = com.yy.appbase.permission.e.b;
        g.j(r10, "", "", x0.k(R.string.permission_storage_setting_instructions), r8, r11);
        m.l("PermissionHelper", "checkImagePermission end", new Object[0]);
    }

    public static void f(Activity r10, com.yy.appbase.permission.helper.a r11) {
        m.l("PermissionHelper", "checkMediaPermission", new Object[0]);
        if (Build.VERSION.SDK_INT >= 33) goto L6;
        i(r10, r11);
        return;
    L6:
        String[] r8 = com.yy.appbase.permission.e.d;
        g.j(r10, "", "", x0.k(R.string.permission_storage_setting_instructions), r8, r11);
        m.l("PermissionHelper", "checkAudioPermission end", new Object[0]);
    }

    @SuppressLint({"NewApi"})
    public static boolean g(Context r0) {
        return r0.a(com.yy.base.g.b);
    }

    public static boolean h(Activity r1) {
        return g.c(r1, new String[]{"com.android.launcher.permission.INSTALL_SHORTCUT"});
    }

    public static void i(Activity r10, com.yy.appbase.permission.helper.a r11) {
        m.l("PermissionHelper", "checkStoragePermission", new Object[0]);
        String[] r8 = com.yy.appbase.permission.e.a;
        g.j(r10, "", "", x0.k(R.string.permission_storage_setting_instructions), r8, r11);
        m.l("PermissionHelper", "checkStoragePermission end", new Object[0]);
    }

    public static boolean j() {
        if ("vivo".equalsIgnoreCase(Build.MANUFACTURER) == false) goto L10;
        int r0 = Build.VERSION.SDK_INT;
        if (r0 >= 23) goto L7;
        return false;
    L7:
        if (r0 >= 28) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    public static int k(Context r8) {
        if (r8 == null) goto L14;
        String r0 = r8.getPackageName();
        Cursor r1 = r8.getContentResolver().query(Uri.parse("content://com.iqoo.secure.provider.secureprovider/allowfloatwindowapp"), null, "pkgname = ?", new String[]{r0}, null);
        if (r1 == null) goto L12;
        r1.getColumnNames();
        if (r1.moveToFirst() == false) goto L9;
        int r9 = r1.getInt(r1.getColumnIndex("currentlmode"));
        r1.close();
        return r9;
    L9:
        r1.close();
        return l(r8);
    L12:
        return l(r8);
    L14:
        throw new IllegalArgumentException("context is null");
    }

    private static int l(Context r8) {
        String r0 = r8.getPackageName();
        Cursor r9 = r8.getContentResolver().query(Uri.parse("content://com.vivo.permissionmanager.provider.permission/float_window_apps"), null, "pkgname = ?", new String[]{r0}, null);
        if (r9 != null) goto L5;
    L9:
        return 1;
    L5:
        if (r9.moveToFirst() == false) goto L8;
        int r1 = r9.getInt(r9.getColumnIndex("currentmode"));
        r9.close();
        return r1;
    L8:
        r9.close();
        goto L9
    }

    private static void m(Activity r6) {
        m.l("PermissionHelper", "gotoFloatWinSetting", new Object[0]);
        r6.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + com.yy.base.g.b.getPackageName())), 99);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        m.d("PermissionHelper", "open float win exception", new Object[0]);
    }

    public static void n(Activity r3) {
        m.l("PermissionHelper", "gotoSetFloatWinPermission", new Object[0]);
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return;
    L5:
        if ("vivo".equalsIgnoreCase(Build.MANUFACTURER) == true) goto L7;
    L8:
        m(r3);
        return;
    L7:
        if (o(r3) == false) goto L8;
    }

    private static boolean o(Activity r4) {
        m.l("PermissionHelper", "gotoVivoFuntouchFloatWinSetting", new Object[0]);
        Intent r1 = new Intent();
        r1.setPackage("com.vivo.permissionmanager");
        r1.setAction("com.iqoo.secure.FLOATWINDOWMANAGER");
        if (A(r4, r1) == false) goto L6;
        r4.startActivity(r1);
        return true;
    L6:
        return false;
    }

    public static boolean p(Activity r1) {
        return g.d(r1, com.yy.appbase.permission.e.l);
    }

    public static boolean q(Activity r3) {
        m.l("PermissionHelper", "hasCameraPermission", new Object[0]);
        return g.d(r3, com.yy.appbase.permission.e.g);
    }

    public static boolean r(Activity r4) {
        m.o();
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return s(r4);
    L7:
        if (b == false) goto L10;
        return false;
    L10:
        if (t() == false) goto L13;
        String[] r0 = com.yy.appbase.permission.e.k;
        b = false;
        return g.d(r4, r0);
    L13:
        b = true;
        String r2 = x0.k(R.string.contact_pemission_access_illustate);
        F(r4, new d(), r2, true);
        return false;
    }

    private static boolean s(Activity r3) {
        boolean r4 = g.d(r3, com.yy.appbase.permission.e.k);
        Object[] r0 = new Object[1];
        if (r4 == false) goto L5;
        String r1 = "true";
    L6:
        r0[0] = r1;
        m.l("PermissionHelper", "hasContactPermissionInner %s", r0);
        return r4;
    L5:
        r1 = "false";
        goto L6
    }

    public static boolean t() {
        return d1.g("show_contacts_use_tips", false);
    }

    public static boolean u(Activity r7) {
        m.l("PermissionHelper", "hasFloatWinPermission", new Object[0]);
        int r1 = Build.VERSION.SDK_INT;
        if (r1 < 23) goto L15;
        m.l("PermissionHelper", "Build.VERSION_CODES$" + r1, new Object[0]);
        if ("vivo".equalsIgnoreCase(Build.MANUFACTURER) == false) goto L14;
        if (r1 >= 28) goto L14;
        int r8 = k(r7);
        m.l("PermissionHelper", "query " + r8, new Object[0]);
        if (r8 != 0) goto L12;
        m.l("PermissionHelper", "hasFloatWinPermission", new Object[0]);
        return true;
    L12:
        return false;
    L14:
        return com.yy.appbase.permission.helper.d.a(r7);
    L15:
        return true;
    }

    public static boolean v(Activity r3) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return w(r3);
    L7:
        if (a == false) goto L9;
        return false;
    L9:
        a = true;
        if (y() == false) goto L13;
        String[] r0 = com.yy.appbase.permission.e.f;
        m.o();
        a = false;
        return g.d(r3, r0);
    L13:
        I(r3, new a(), x0.k(R.string.permission_location_access_illustate), false);
        return false;
    }

    private static boolean w(Activity r1) {
        return g.d(r1, com.yy.appbase.permission.e.f);
    }

    public static boolean x(Activity r0) {
        return w(r0);
    }

    public static boolean y() {
        return d1.g("show_location_tips", false);
    }

    public static boolean z(Activity r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        String[] r1 = com.yy.appbase.permission.e.h;
        StringBuilder r2 = new StringBuilder();
        String r3 = Build.BRAND;
        r2.append(r3);
        String r4 = Build.DEVICE;
        r2.append(r4);
        p1.k(r2.toString(), "");
        boolean r7 = g.c(r6, r1);
        Object[] r5 = new Object[2];
        if (r7 == false) goto L8;
        String r8 = "true";
    L9:
        r5[0] = r8;
        r5[1] = r3 + r4;
        m.l("PermissionHelper", "hasRecordAudioPermission %s %s", r5);
        return r7;
    L8:
        r8 = "false";
        goto L9
    }
}
