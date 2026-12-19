package com.vk.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.vk.sdk.api.VKRequest;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class VKServiceActivity extends Activity implements DialogInterface.OnDismissListener {

    public static final enum VKServiceType extends Enum<VKServiceType> {
        private static final /* synthetic */ VKServiceType[] $VALUES = null;
        public static final VKServiceType Authorization = null;
        public static final VKServiceType Captcha = null;
        public static final VKServiceType Validation = null;
        private int outerCode;

        static {
            VKServiceType r0 = new VKServiceType("Authorization", 0, 10485);
            Authorization = r0;
            VKServiceType r1 = new VKServiceType("Captcha", 1, 14079);
            Captcha = r1;
            VKServiceType r3 = new VKServiceType("Validation", 2, 11477);
            Validation = r3;
            $VALUES = new VKServiceType[]{r0, r1, r3};
        }

        private VKServiceType(String r1, int r2, int r3) {
            super(r1, r2);
            this.outerCode = r3;
        }

        public static VKServiceType valueOf(String r1) {
            return (VKServiceType) Enum.valueOf(VKServiceType.class, r1);
        }

        public static VKServiceType[] values() {
            return (VKServiceType[]) $VALUES.clone();
        }

        public int getOuterCode() {
            return this.outerCode;
        }
    }

    class a implements c<com.vk.sdk.a> {
        final /* synthetic */ VKServiceActivity a;

        a(VKServiceActivity r1) {
            this.a = r1;
        }

        @Override // com.vk.sdk.c
        public void a(com.vk.sdk.api.c r6) {
            d r0 = d.getRegisteredObject(VKServiceActivity.a(this.a));
            if ((r0 instanceof com.vk.sdk.api.c) == false) goto L10;
            com.vk.sdk.api.c r1 = (com.vk.sdk.api.c) r0;
            VKRequest r2 = r1.c;
            if (r2 == null) goto L10;
            r2.j();
            VKRequest.d r3 = r1.c.n;
            if (r3 == null) goto L10;
            r3.c(r6);
        L10:
            if (r6 == null) goto L12;
            VKServiceActivity r4 = this.a;
            r4.setResult(0, r4.getIntent().putExtra("vk_extra_error_id", r6.registerObject()));
        L13:
            this.a.finish();
            return;
        L12:
            this.a.setResult(0);
            goto L13
        }

        public void b(com.vk.sdk.a r2) {
            this.a.setResult(-1);
            this.a.finish();
        }

        @Override // com.vk.sdk.c
        public /* bridge */ /* synthetic */ void onResult(com.vk.sdk.a r1) {
            b(r1);
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[VKServiceType.values().length];
            a = r0;
            r0[VKServiceType.Authorization.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[VKServiceType.Captcha.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[VKServiceType.Validation.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public VKServiceActivity() {
    }

    static /* synthetic */ long a(VKServiceActivity r2) {
        return r2.c();
    }

    @NonNull
    private static Intent b(Context r2, VKServiceType r3) {
        Intent r0 = new Intent(r2, VKServiceActivity.class);
        r0.putExtra("arg1", r3.name());
        r0.putExtra("arg4", VKSdk.isCustomInitialize());
        return r0;
    }

    private long c() {
        return getIntent().getLongExtra("arg3", 0);
    }

    @Nullable
    private ArrayList<String> d() {
        return getIntent().getStringArrayListExtra("arg2");
    }

    @NonNull
    private VKServiceType e() {
        return VKServiceType.valueOf(getIntent().getStringExtra("arg1"));
    }

    public static void f(Context r2, com.vk.sdk.api.c r3, VKServiceType r4) {
        Intent r5 = b(r2, r4);
        r5.setFlags(268435456);
        r5.putExtra("arg3", r3.registerObject());
        if (r2 == null) goto L6;
        r2.startActivity(r5);
        return;
    }

    static void h(@NonNull Activity r3, @NonNull ArrayList<String> r4) {
        Context r0 = r3.getApplicationContext();
        VKServiceType r1 = VKServiceType.Authorization;
        Intent r2 = b(r0, r1);
        r2.putStringArrayListExtra("arg2", r4);
        r3.startActivityForResult(r2, r1.getOuterCode());
    }

    @TargetApi(11)
    static void i(@NonNull Fragment r3, ArrayList<String> r4) {
        Application r0 = r3.getActivity().getApplication();
        VKServiceType r1 = VKServiceType.Authorization;
        Intent r2 = b(r0, r1);
        r2.putStringArrayListExtra("arg2", r4);
        r3.startActivityForResult(r2, r1.getOuterCode());
    }

    public void g(int r1, int r2, Intent r3) {
        onActivityResult(r1, r2, r3);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int r2, int r3, Intent r4) {
        if (r2 != VKServiceType.Authorization.getOuterCode()) goto L5;
    L6:
        VKSdk.processActivityResult(this, r3, r4, new a(this));
        return;
    L5:
        if (r2 == VKServiceType.Validation.getOuterCode()) goto L6;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r8) {
        super.onCreate(r8);
        if (getIntent().getBooleanExtra("arg4", false) == false) goto L5;
        VKSdk.customInitialize(this, 0, null);
    L5:
        VKSdk.wakeUpSession(getApplicationContext());
        int r0 = b.a[e().ordinal()];
        if (r0 != 1) goto L8;
        Context r1 = getApplicationContext();
        Bundle r4 = new Bundle();
        r4.putString("version", VKSdk.getApiVersion());
        r4.putInt("client_id", VKSdk.getsCurrentAppId());
        r4.putBoolean("revoke", true);
        r4.putString("scope", com.vk.sdk.util.b.a(d(), ","));
        String[] r5 = com.vk.sdk.util.c.c(r1, "com.vkontakte.android");
        if (com.vk.sdk.util.c.e(r1, "com.vkontakte.android") == true) goto L33;
    L40:
        new com.vk.sdk.dialogs.b().h(this, r4, VKServiceType.Authorization.getOuterCode(), null);
        return;
    L33:
        if (com.vk.sdk.util.c.f(r1, "com.vkontakte.android.action.SDK_AUTH") == false) goto L40;
        if (r5.length <= 0) goto L40;
        if (r5[0].equals("48761EEF50EE53AFC4CC9C5F10E6BDE7F8F5B82F") == false) goto L40;
        if (r8 != null) goto L45;
        Intent r9 = new Intent("com.vkontakte.android.action.SDK_AUTH", null);
        r9.setPackage("com.vkontakte.android");
        r9.putExtras(r4);
        startActivityForResult(r9, VKServiceType.Authorization.getOuterCode());
        return;
    L45:
        return;
    L8:
        if (r0 != 2) goto L10;
        com.vk.sdk.api.c r10 = (com.vk.sdk.api.c) d.getRegisteredObject(c());
        if (r10 == null) goto L29;
        new com.vk.sdk.dialogs.a(r10).h(this, this);
        return;
    L29:
        finish();
        return;
    L10:
        if (r0 != 3) goto L47;
        com.vk.sdk.api.c r11 = (com.vk.sdk.api.c) d.getRegisteredObject(c());
        if (r11 == null) goto L29;
        if (TextUtils.isEmpty(r11.k) == false) goto L17;
    L25:
        new com.vk.sdk.dialogs.b().h(this, new Bundle(), VKServiceType.Validation.getOuterCode(), r11);
        return;
    L17:
        if (r11.k.contains("&ui=vk_sdk") == true) goto L25;
        if (r11.k.contains("?ui=vk_sdk") == true) goto L25;
        if (r11.k.indexOf(63) <= 0) goto L23;
        StringBuilder r2 = new StringBuilder();
        r2.append(r11.k);
        r2.append("&ui=vk_sdk");
    L24:
        r11.k = r2.toString();
        goto L25
    L23:
        r2 = new StringBuilder();
        r2.append(r11.k);
        r2.append("?ui=vk_sdk");
        goto L24
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface r1) {
        finish();
    }
}
