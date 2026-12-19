package com.yy.hiyo.camera.album;

import android.annotation.SuppressLint;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.hiyo.camera.AssistActivityController;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.c0;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleActivity extends BaseSimpleActivity {

    @NotNull
    private final a r;

    public static final class a extends ContentObserver {
        final /* synthetic */ SimpleActivity a;

        a(SimpleActivity r1) {
            this.a = r1;
            super(null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean r2, @Nullable Uri r3) {
            super.onChange(r2, r3);
            SimpleActivity r4 = this.a;
            Intrinsics.e(r3);
            String r5 = ContextKt.J(r4, r3);
            if (r5 == null) goto L6;
            ContextKt.m0(this.a, c0.s(r5));
            ContextKt.b(this.a, r5);
            return;
        }
    }

    public SimpleActivity() {
        this.r = new a(this);
    }

    private final void L() {
        WindowManager.LayoutParams r0 = getWindow().getAttributes();
        Intrinsics.checkNotNullExpressionValue(r0, "window.getAttributes()");
        r0.systemUiVisibility = 2050;
        getWindow().setAttributes(r0);
    }

    @SuppressLint({"InlinedApi"})
    protected final void K() {
        if (com.yy.hiyo.camera.base.ablum.helpers.b.m() == true) goto L5;
        return;
    L5:
        if (ContextKt.m(this).q0() == false) goto L7;
        int r0 = 1;
    L8:
        getWindow().getAttributes().layoutInDisplayCutoutMode = r0;
        if (ContextKt.m(this).q0() == false) goto L13;
        getWindow().addFlags(Integer.MIN_VALUE);
        return;
    L13:
        return;
    L7:
        r0 = 2;
        goto L8
    }

    @Override // com.yy.hiyo.camera.album.activities.BaseSimpleActivity
    @NotNull
    public ArrayList<Integer> j() {
        return kotlin.collections.r.g(new Integer[]{Integer.valueOf(R.mipmap.ic_launcher)});
    }

    @Override // com.yy.hiyo.camera.album.activities.BaseSimpleActivity
    @NotNull
    public String k() {
        String r0 = getString(R.string.app_launcher_name);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.app_launcher_name)");
        return r0;
    }

    @Override // com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle r1) {
        super.onCreate(r1);
        AssistActivityController.a.b(this);
        L();
    }

    @Override // com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        AssistActivityController.a.c(this);
    }
}
