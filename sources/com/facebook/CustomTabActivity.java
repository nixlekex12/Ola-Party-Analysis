package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class CustomTabActivity extends Activity {

    @NotNull
    public static final a b = null;

    @JvmField
    @NotNull
    public static final String c = null;

    @JvmField
    @NotNull
    public static final String d = null;

    @Nullable
    private BroadcastReceiver a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
        c = Intrinsics.o(CustomTabActivity.class.getSimpleName(), ".action_customTabRedirect");
        d = Intrinsics.o(CustomTabActivity.class.getSimpleName(), ".action_destroy");
    }

    public CustomTabActivity() {
    }

    @Override // android.app.Activity
    protected void onActivityResult(int r2, int r3, @Nullable Intent r4) {
        super.onActivityResult(r2, r3, r4);
        if (r3 != 0) goto L6;
        Intent r5 = new Intent(c);
        r5.putExtra(CustomTabMainActivity.h, getIntent().getDataString());
        androidx.localbroadcastmanager.content.a.b(this).d(r5);
        BroadcastReceiver r6 = new CustomTabActivity$onActivityResult$closeReceiver$1(this);
        androidx.localbroadcastmanager.content.a.b(this).c(r6, new IntentFilter(d));
        this.a = r6;
        return;
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r3) {
        super.onCreate(r3);
        Intent r4 = new Intent(this, CustomTabMainActivity.class);
        r4.setAction(c);
        r4.putExtra(CustomTabMainActivity.h, getIntent().getDataString());
        r4.addFlags(603979776);
        startActivityForResult(r4, 2);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        BroadcastReceiver r0 = this.a;
        if (r0 == null) goto L6;
        androidx.localbroadcastmanager.content.a.b(this).e(r0);
    L6:
        super.onDestroy();
    }
}
