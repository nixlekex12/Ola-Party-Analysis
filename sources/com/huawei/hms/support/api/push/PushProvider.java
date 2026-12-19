package com.huawei.hms.support.api.push;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.core.content.e;
import androidx.core.content.f;
import com.huawei.hms.support.log.HMSLog;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class PushProvider extends ContentProvider {
    public PushProvider() {
    }

    @Override // android.content.ContentProvider
    public int delete(Uri r1, String r2, String[] r3) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri r2) {
        if (r2 != null) goto L4;
        return null;
    L4:
        if (r2.toString().endsWith(".xml") == false) goto L9;
        return "xml";
    L9:
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri r1, ContentValues r2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri r6, String r7) throws FileNotFoundException {
        HMSLog.i("PushProvider", "use sdk PushProvider openFile");
        if ("xml".equals(getType(r6)) == true) goto L5;
        HMSLog.w("PushProvider", "Incorrect file uri");
        throw new FileNotFoundException(r6.getPath());
    L5:
        if (Build.VERSION.SDK_INT < 24) goto L14;
        StringBuilder r0 = new StringBuilder();
        Context r3 = getContext();
        Objects.requireNonNull(r3);
        r0.append(f.a(e.a(r3)));
        r0.append("/shared_prefs/push_notify_flag.xml");
        File r8 = new File(r0.toString());
        if (r8.exists() == true) goto L9;
        File r9 = new File(f.a(getContext()) + "/shared_prefs/push_notify_flag.xml");
        if (r9.exists() == false) goto L21;
        return ParcelFileDescriptor.open(r9, 268435456);
    L21:
        throw new FileNotFoundException(r6.getPath());
    L9:
        return ParcelFileDescriptor.open(r8, 268435456);
    L14:
        String r10 = getContext().getFilesDir() + "";
        if (TextUtils.isEmpty(r10) == true) goto L21;
        File r1 = new File(r10.substring(0, r10.length() - 6) + "/shared_prefs/push_notify_flag.xml");
        if (r1.exists() == false) goto L21;
        return ParcelFileDescriptor.open(r1, 268435456);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri r1, String[] r2, String r3, String[] r4, String r5) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri r1, ContentValues r2, String r3, String[] r4) {
        return 0;
    }
}
