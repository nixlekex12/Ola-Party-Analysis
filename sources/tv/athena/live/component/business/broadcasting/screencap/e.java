package tv.athena.live.component.business.broadcasting.screencap;

import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes12.dex */
public class e extends Fragment {
    private d h;

    public e() {
    }

    @RequiresApi
    public void a(MediaProjectionManager r2, d r3) {
        startActivityForResult(r2.createScreenCaptureIntent(), 256);
        b(r3);
    }

    public void b(d r1) {
        this.h = r1;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int r2, int r3, Intent r4) {
        super.onActivityResult(r2, r3, r4);
        if (r2 != 256) goto L6;
        this.h.onResult(r3, r4);
        return;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle r1) {
        super.onCreate(r1);
        setRetainInstance(true);
    }
}
