package com.yy.socialplatformbase;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.socialplatformbase.data.ShareData;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final enum ShareClient extends Enum<ShareClient> {
    private static final /* synthetic */ ShareClient[] $VALUES = null;
    public static final ShareClient instance = null;

    class a implements Runnable {
        final /* synthetic */ ShareData a;
        final /* synthetic */ String b;
        final /* synthetic */ Context c;
        final /* synthetic */ ShareClient d;

        a(ShareClient r1, ShareData r2, String r3, Context r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent r0 = new Intent();
            r0.setAction("android.intent.action.SEND");
            if (this.a.getType() != 0) goto L11;
            if (r.e(this.a.getText()) == false) goto L8;
            m.d("ShareClient", "type == TEXT, shareData.text must not be null", new Object[0]);
            return;
        L8:
            String r1 = this.a.getText();
        L9:
            r0.putExtra("android.intent.extra.TEXT", r1);
            r0.setType("text/*");
        L55:
            r0.setComponent(new ComponentName(this.a.systemSharePkgName, this.b));
            r0.setFlags(268435457);
            if (r0.resolveActivity(this.c.getPackageManager()) == null) goto L68;
            this.c.startActivity(r0);     // Catch: Exception -> L59
            return;
        L59:
            e = move-exception;
            m.e("ShareClient", e);
            return;
        L68:
            return;
        L11:
            if (this.a.getType() != 2) goto L18;
            if (r.e(this.a.getGotoUrl()) == false) goto L16;
            m.d("ShareClient", "type == LINK, shareData.url must not be null", new Object[0]);
            return;
        L16:
            r1 = this.a.getGotoUrl();
            goto L9
        L18:
            if (this.a.getType() != 1) goto L37;
            if (r.e(this.a.getImgPath()) == false) goto L23;
            m.d("ShareClient", "type == IMAGE, shareData.imgPath must not be null", new Object[0]);
            return;
        L23:
            r0.setType("image/*");
            File r2 = new File(this.a.getImgPath());
        L31:
            e = move-exception;
            m.e("ShareClient", e);
        L34:
            if (r.e(this.a.getText()) == true) goto L55;
        L54:
            r0.putExtra("android.intent.extra.TEXT", this.a.getText());
            goto L55
        L25:
            if (Build.VERSION.SDK_INT < 24) goto L27;
            Uri r3 = FileProvider.f(g.b, g.b.getPackageName() + ".fileprovider", r2);     // Catch: Exception -> L31
        L28:
            if (r3 == null) goto L34;
            r0.putExtra("android.intent.extra.STREAM", r3);     // Catch: Exception -> L31
            goto L34
        L27:
            r3 = Uri.fromFile(r2);     // Catch: Exception -> L31
            goto L28
        L37:
            if (this.a.getType() != 3) goto L55;
            if (r.e(this.a.getVideoPath()) == false) goto L42;
            m.d("ShareClient", "type == VIDEO, shareData.audioPath must not be null", new Object[0]);
            return;
        L42:
            r0.setType("video/*");
            File r4 = new File(this.a.getVideoPath());
        L50:
            e = move-exception;
            m.e("ShareClient", e);
        L53:
            if (r.e(this.a.getText()) == true) goto L55;
        L44:
            if (Build.VERSION.SDK_INT < 24) goto L46;
            Uri r5 = FileProvider.f(g.b, g.b.getPackageName() + ".fileprovider", r4);     // Catch: Exception -> L50
        L47:
            if (r5 == null) goto L53;
            r0.putExtra("android.intent.extra.STREAM", r5);     // Catch: Exception -> L50
            goto L53
        L46:
            r5 = Uri.fromFile(r4);     // Catch: Exception -> L50
            goto L47
        }
    }

    class b implements Runnable {
        final /* synthetic */ ShareData a;
        final /* synthetic */ Context b;
        final /* synthetic */ ShareClient c;

        b(ShareClient r1, ShareData r2, Context r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent r0 = new Intent();
            r0.setAction("android.intent.action.SEND");
            if (this.a.getType() != 0) goto L10;
            if (r.e(this.a.getText()) == false) goto L8;
            m.d("ShareClient", "type == TEXT, shareData.text must not be null", new Object[0]);
            return;
        L8:
            r0.putExtra("android.intent.extra.TEXT", this.a.getText());
            r0.setType("text/*");
        L47:
            r0.setPackage(this.a.systemSharePkgName);
            this.b.startActivity(Intent.createChooser(r0, "Share to"));     // Catch: Exception -> L50
            return;
        L50:
            e = move-exception;
            m.e("ShareClient", e);
            return;
        L10:
            if (this.a.getType() != 1) goto L29;
            if (r.e(this.a.getImgPath()) == false) goto L15;
            m.d("ShareClient", "type == IMAGE, shareData.imgPath must not be null", new Object[0]);
            return;
        L15:
            r0.setType("image/*");
            File r1 = new File(this.a.getImgPath());
        L23:
            e = move-exception;
            m.e("ShareClient", e);
        L26:
            if (r.e(this.a.getText()) == true) goto L47;
        L46:
            r0.putExtra("android.intent.extra.TEXT", this.a.getText());
            goto L47
        L17:
            if (Build.VERSION.SDK_INT < 24) goto L19;
            Uri r2 = FileProvider.f(g.b, g.b.getPackageName() + ".fileprovider", r1);     // Catch: Exception -> L23
        L20:
            if (r2 == null) goto L26;
            r0.putExtra("android.intent.extra.STREAM", r2);     // Catch: Exception -> L23
            goto L26
        L19:
            r2 = Uri.fromFile(r1);     // Catch: Exception -> L23
            goto L20
        L29:
            if (this.a.getType() != 3) goto L47;
            if (r.e(this.a.getVideoPath()) == false) goto L34;
            m.d("ShareClient", "type == VIDEO, shareData.audioPath must not be null", new Object[0]);
            return;
        L34:
            r0.setType("video/*");
            File r3 = new File(this.a.getVideoPath());
        L42:
            e = move-exception;
            m.e("ShareClient", e);
        L45:
            if (r.e(this.a.getText()) == true) goto L47;
        L36:
            if (Build.VERSION.SDK_INT < 24) goto L38;
            Uri r4 = FileProvider.f(g.b, g.b.getPackageName() + ".fileprovider", r3);     // Catch: Exception -> L42
        L39:
            if (r4 == null) goto L45;
            r0.putExtra("android.intent.extra.STREAM", r4);     // Catch: Exception -> L42
            goto L45
        L38:
            r4 = Uri.fromFile(r3);     // Catch: Exception -> L42
            goto L39
        }
    }

    static {
        ShareClient r0 = new ShareClient("instance", 0);
        instance = r0;
        $VALUES = new ShareClient[]{r0};
    }

    private ShareClient(String r1, int r2) {
        super(r1, r2);
    }

    public static ShareClient valueOf(String r1) {
        return (ShareClient) Enum.valueOf(ShareClient.class, r1);
    }

    public static ShareClient[] values() {
        return (ShareClient[]) $VALUES.clone();
    }

    public ArrayList<String> getSupportShareTarget(Context r4, String r5, int r6) {
        PackageManager r7 = r4.getPackageManager();
        Intent r0 = new Intent("android.intent.action.SEND", null);
        r0.addCategory("android.intent.category.DEFAULT");
        if (r6 != 0) goto L7;
        String r8 = "text/*";
    L5:
        r0.setType(r8);
        ArrayList<String> r9 = new ArrayList();
        int r1 = 0;
        List<ResolveInfo> r10 = r7.queryIntentActivities(r0, 0);     // Catch: Exception -> L20
    L13:
        if (r1 >= r10.size()) goto L22;
        ResolveInfo r2 = r10.get(r1);     // Catch: Exception -> L20
        if (TextUtils.isEmpty(r5) == true) goto L19;
        if (r5.equals(r2.activityInfo.packageName) == false) goto L19;
        r9.add(r2.activityInfo.name);     // Catch: Exception -> L20
    L19:
        r1 = r1 + 1;
    L22:
        return r9;
    L20:
        e = move-exception;
        m.e("ShareClient", e);
        goto L22
    L7:
        if (r6 != 3) goto L9;
        r8 = "video/*";
        goto L5
    L9:
        r8 = "image/*";
        goto L5
    }

    public void startSystemShare(Context r2, ShareData r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        b r0 = new b(this, r3, r2);
        if (u.O() == false) goto L7;
        r0.run();
        return;
    L7:
        u.W(r0);
    }

    public void startSystemShare(Context r2, ShareData r3, String r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        a r0 = new a(this, r3, r4, r2);
        if (u.O() == false) goto L7;
        r0.run();
        return;
    L7:
        u.W(r0);
    }
}
