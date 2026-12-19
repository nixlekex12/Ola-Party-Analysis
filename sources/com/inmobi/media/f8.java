package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class f8 {

    @Nullable
    public final ub a;

    @Nullable
    public final l5 b;

    @Nullable
    public y7 c;

    @Nullable
    public w7 d;

    @Nullable
    public w7 e;

    @Nullable
    public w7 f;

    public final class a extends BroadcastReceiver implements w7 {

        @NotNull
        public final String a;
        public final /* synthetic */ f8 b;

        public a(f8 r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "jsCallbackNamespace");
            this.b = r2;
            this.a = r3;
        }

        @Override // com.inmobi.media.w7
        public void a() {
            Context r0 = vc.d();
            if (r0 != null) goto L5;
            return;
        L5:
            r0.unregisterReceiver(this);
        }

        @Override // com.inmobi.media.w7
        public void b() {
            Context r0 = vc.d();
            if (r0 != null) goto L5;
            return;
        L5:
            r0.registerReceiver(this, new IntentFilter("android.intent.action.HEADSET_PLUG"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context r5, @NotNull Intent r6) {
            Intrinsics.checkNotNullParameter(r5, "context");
            Intrinsics.checkNotNullParameter(r6, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            if (Intrinsics.c("android.intent.action.HEADSET_PLUG", r6.getAction()) == false) goto L20;
            boolean r0 = false;
            int r7 = r6.getIntExtra("state", 0);
            l5 r8 = this.b.b;
            if (r8 == null) goto L8;
            r8.c("MraidMediaProcessor", Intrinsics.o("Headphone plugged state changed: ", Integer.valueOf(r7)));
        L8:
            f8 r9 = this.b;
            String r2 = this.a;
            if (1 != r7) goto L11;
            r0 = true;
        L11:
            l5 r10 = r9.b;
            if (r10 == null) goto L15;
            r10.a("MraidMediaProcessor", "fireHeadphonePluggedEvent");
        L15:
            ub r11 = r9.a;
            if (r11 == null) goto L21;
            r11.a(r2, "fireHeadphonePluggedEvent(" + r0 + ");");
            return;
        L21:
            return;
        }
    }

    public final class b extends BroadcastReceiver implements w7 {

        @NotNull
        public final String a;
        public final /* synthetic */ f8 b;

        public b(f8 r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "jsCallbackNamespace");
            this.b = r2;
            this.a = r3;
        }

        @Override // com.inmobi.media.w7
        public void a() {
            Context r0 = vc.d();
            if (r0 != null) goto L5;
            return;
        L5:
            r0.unregisterReceiver(this);
        }

        @Override // com.inmobi.media.w7
        public void b() {
            Context r0 = vc.d();
            if (r0 != null) goto L5;
            return;
        L5:
            r0.registerReceiver(this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context r5, @NotNull Intent r6) {
            Intrinsics.checkNotNullParameter(r5, "context");
            Intrinsics.checkNotNullParameter(r6, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            if (Intrinsics.c("android.media.RINGER_MODE_CHANGED", r6.getAction()) == false) goto L21;
            int r7 = r6.getIntExtra("android.media.EXTRA_RINGER_MODE", 2);
            l5 r8 = this.b.b;
            if (r8 == null) goto L8;
            r8.c("MraidMediaProcessor", Intrinsics.o("Ringer mode action changed: ", Integer.valueOf(r7)));
        L8:
            f8 r9 = this.b;
            String r2 = this.a;
            if (2 == r7) goto L11;
            boolean r10 = true;
        L12:
            l5 r0 = r9.b;
            if (r0 == null) goto L16;
            r0.a("MraidMediaProcessor", "fireDeviceMuteChangeEvent");
        L16:
            ub r11 = r9.a;
            if (r11 == null) goto L22;
            r11.a(r2, "fireDeviceMuteChangeEvent(" + r10 + ");");
            return;
        L22:
            return;
        L11:
            r10 = false;
            goto L12
        }
    }

    public final class c extends ContentObserver implements w7 {

        @NotNull
        public final String a;

        @Nullable
        public final Context b;
        public int c;
        public final /* synthetic */ f8 d;

        public c(f8 r2, @NotNull String r3, @Nullable Context r4, @Nullable Handler r5) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "mJsCallbackNamespace");
            this.d = r2;
            super(r5);
            this.a = r3;
            this.b = r4;
            this.c = -1;
        }

        public static final void a(c r4, f8 r5, boolean r6) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            Intrinsics.checkNotNullParameter(r5, "this$1");
            Context r1 = r4.b;
            if (r1 == null) goto L33;
            Object r2 = r1.getSystemService("audio");
            if ((r2 instanceof AudioManager) == false) goto L7;
            AudioManager r3 = (AudioManager) r2;
        L8:
            if (r3 != null) goto L31;
            return;
        L31:
            int r7 = r3.getStreamVolume(3);     // Catch: Exception -> L25
            if (r7 == r4.c) goto L35;
            r4.c = r7;     // Catch: Exception -> L25
            l5 r8 = r5.b;     // Catch: Exception -> L25
            if (r8 == null) goto L16;
            r8.c("MraidMediaProcessor", Intrinsics.o("volume change detected - ", Boolean.valueOf(r6)));     // Catch: Exception -> L25
        L16:
            String r9 = r4.a;     // Catch: Exception -> L25
            l5 r10 = r5.b;     // Catch: Exception -> L25
            if (r10 == null) goto L20;
            r10.a("MraidMediaProcessor", "fireDeviceVolumeChangeEvent");     // Catch: Exception -> L25
        L20:
            ub r11 = r5.a;     // Catch: Exception -> L25
            if (r11 == null) goto L36;
            r11.a(r9, "fireDeviceVolumeChangeEvent(" + r7 + ");");     // Catch: Exception -> L25
            return;
        L36:
            return;
        L35:
            return;
        L25:
            e = move-exception;
            l5 r12 = r5.b;
            if (r12 == null) goto L38;
            r12.a("MraidMediaProcessor", "Unexpected error in volume listener", e);
            return;
        L38:
            return;
        L7:
            r3 = null;
            goto L8
        }

        @Override // com.inmobi.media.w7
        public void a() {
            Context r0 = vc.d();
            if (r0 != null) goto L5;
            return;
        L5:
            r0.getContentResolver().unregisterContentObserver(this);
        }

        @Override // com.inmobi.media.w7
        public void b() {
            Context r0 = vc.d();
            if (r0 != null) goto L5;
            return;
        L5:
            r0.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
        }

        @Override // android.database.ContentObserver
        public void onChange(final boolean r4) {
            super.onChange(r4);
            ScheduledThreadPoolExecutor r0 = n4.a.b();
            final f8 r1 = this.d;
            r0.execute(new ng(this, r1, r4));
        }
    }

    public static final class d implements y7.b {
        public final /* synthetic */ f8 a;

        public d(f8 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.y7.b
        public void a(@NotNull y7 r3) {
            Intrinsics.checkNotNullParameter(r3, "mp");
            l5 r4 = this.a.b;
            if (r4 == null) goto L7;
            r4.c("MraidMediaProcessor", ">>> onPlayerPrepared");
            return;
        }

        @Override // com.inmobi.media.y7.b
        public void b(@NotNull y7 r5) {
            Intrinsics.checkNotNullParameter(r5, "mp");
            l5 r0 = this.a.b;
            if (r0 == null) goto L6;
            r0.c("MraidMediaProcessor", ">>> onPlayerCompleted");
        L6:
            ViewGroup r1 = r5.getViewContainer();
            if (r1 == null) goto L15;
            ViewParent r2 = r1.getParent();
            if ((r2 instanceof ViewGroup) == false) goto L11;
            ViewGroup r3 = (ViewGroup) r2;
        L12:
            if (r3 == null) goto L15;
            r3.removeView(r1);
            goto L15
        L11:
            r3 = null;
        L15:
            r5.setViewContainer(null);
        }
    }

    public f8(@Nullable ub r1, @Nullable l5 r2) {
        this.a = r1;
        this.b = r2;
    }

    public static final boolean a(View r0, MotionEvent r1) {
        return true;
    }

    public static final boolean a(f8 r0, View r1, int r2, KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (4 == r2) goto L5;
        return false;
    L5:
        if (r3.getAction() != 0) goto L15;
        y7 r4 = r0.c;
        if (r4 == null) goto L14;
        r4.a();
        return true;
    L14:
        return true;
    L15:
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(@NotNull String r5, @NotNull Activity r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r6, "activity");
        l5 r0 = this.b;
        if (r0 == null) goto L6;
        r0.a("MraidMediaProcessor", "doPlayMedia");
    L6:
        y7 r1 = new y7(r6, this.b);
        this.c = r1;
        r1.setPlaybackData(r5);
        ViewGroup r7 = (ViewGroup) r6.findViewById(R.id.content);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -1);
        r2.addRule(13);
        y7 r3 = this.c;
        if (r3 == null) goto L10;
        r3.setLayoutParams(r2);
    L10:
        z7 r4 = new z7(r6);
        r4.setOnTouchListener(new lg());
        r4.setBackgroundColor(-16777216);
        r4.addView(this.c);
        l5 r8 = this.b;
        if (r8 == null) goto L14;
        r8.c("MraidMediaProcessor", "adding media view on top");
    L14:
        r7.addView(r4, new ViewGroup.LayoutParams(-1, -1));
        y7 r9 = this.c;
        if (r9 == null) goto L18;
        r9.setViewContainer(r4);
    L18:
        y7 r10 = this.c;
        if (r10 == null) goto L22;
        r10.requestFocus();
    L22:
        y7 r11 = this.c;
        if (r11 == null) goto L26;
        r11.setOnKeyListener(new mg(this));
    L26:
        y7 r12 = this.c;
        if (r12 == null) goto L30;
        r12.setListener(new d(this));
    L30:
        y7 r13 = this.c;
        if (r13 == null) goto L38;
        r13.setVideoPath(r13.j);
        r13.setOnCompletionListener(r13);
        r13.setOnPreparedListener(r13);
        r13.setOnErrorListener(r13);
        if (r13.b != null) goto L37;
        y7.a r14 = new y7.a(r13.getContext());
        r13.b = r14;
        r14.setAnchorView(r13);
        r13.setMediaController(r13.b);
        return;
    L37:
        return;
    }
}
