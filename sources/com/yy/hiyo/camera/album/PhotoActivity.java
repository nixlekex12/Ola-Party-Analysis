package com.yy.hiyo.camera.album;

import android.os.Bundle;
import com.yy.appbase.wake.AppWakeStat;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class PhotoActivity extends PhotoVideoActivity {
    public PhotoActivity() {
    }

    @Override // com.yy.hiyo.camera.album.PhotoVideoActivity, com.yy.hiyo.camera.album.SimpleActivity, com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle r2) {
        g0(false);
        super.onCreate(r2);
        com.yy.hiyo.camera.base.c.a.c();
        AppWakeStat.a.H("image_viewer");
    }
}
