package com.yy.hiyo.app.handleintent;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import com.yy.base.utils.r;
import com.yy.hiyo.camera.base.c;
import java.net.URLEncoder;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class BbsPostIntentActivity extends AppCompatActivity {
    public BbsPostIntentActivity() {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle r7) {
        super.onCreate(r7);
        Intent r8 = getApplicationContext().getPackageManager().getLaunchIntentForPackage("com.live.party");
        Intent r0 = getIntent();
        Parcelable r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getStringExtra("android.intent.extra.TEXT");
    L6:
        Intent r3 = getIntent();
        if (r3 == null) goto L9;
        r1 = r3.getParcelableExtra("android.intent.extra.STREAM");
    L9:
        if (r8 == null) goto L19;
        StringBuffer r4 = new StringBuffer();
        r4.append(com.yy.base.env.a.a() + "bbs/post/publish?backSquare=true");
        if (r.e(r2) == true) goto L13;
        r4.append("&shareText=" + URLEncoder.encode(r2, "utf-8"));
    L13:
        if (r1 != null) goto L15;
    L17:
        r8.setData(Uri.parse(r4.toString()));
        r8.putExtra("intent_from", "post_outer");
        startActivity(r8);
        c.a.l();
        return;
    L15:
        if ((r1 instanceof Uri) == false) goto L17;
        r4.append("&shareMedia=" + URLEncoder.encode(((Uri) r1).toString(), "utf-8"));
        goto L17
    L19:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        finish();
    }
}
