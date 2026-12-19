package com.yy.voice.debug;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"ClickableViewAccessibility"})
@SourceDebugExtension
public final class MediaRoomDebugInfoPanel extends YYConstraintLayout {

    @NotNull
    private final com.yy.voice.debug.a d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final View h;

    @NotNull
    private final YYRecyclerView i;

    @NotNull
    private final View j;

    @NotNull
    private final View k;

    @NotNull
    private final me.drakeet.multitype.f l;

    @NotNull
    private final List<b> m;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public MediaRoomDebugInfoPanel(@NotNull Context r9) {
        Intrinsics.checkNotNullParameter(r9, "context");
        super(r9);
        com.yy.voice.debug.a r0 = (com.yy.voice.debug.a) ServiceManagerProxy.getService(com.yy.voice.debug.a.class);
        this.d = r0;
        com.yy.base.event.kvo.helper.a r1 = new com.yy.base.event.kvo.helper.a(this);
        this.f = r1;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f();
        this.l = r2;
        this.m = new ArrayList();
        View.inflate(r9, R.layout.layout_live_debug_info_panel, this);
        setLayoutParams(new ViewGroup.LayoutParams(w0.d(280), w0.d(360)));
        setY(w0.d(TJ.FLAG_FORCESSE3));
        setX(w0.d(14));
        setBackgroundColor(Color.parseColor("#33000000"));
        View r3 = findViewById(R.id.debugInfoTitle);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.debugInfoTitle)");
        this.g = (YYTextView) r3;
        View r4 = findViewById(R.id.debugInfoMove);
        r4.setOnTouchListener(new f(this));
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById<View>(R.id.…e\n            }\n        }");
        this.h = r4;
        View r5 = findViewById(R.id.debugInfoContainer);
        YYRecyclerView r6 = (YYRecyclerView) r5;
        r2.w(b.class, d.g.a(new MediaRoomDebugInfoPanel$2$1$1(this)));
        r6.setAdapter(r2);
        r6.setLayoutManager(new LinearLayoutManager(r9));
        RecyclerView.ItemAnimator r10 = r6.getItemAnimator();
        Intrinsics.f(r10, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((y) r10).setSupportsChangeAnimations(false);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById<YYRecyclerV…mations = false\n        }");
        this.i = r6;
        View r11 = findViewById(R.id.debugInfoClose);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById<View>(R.id.debugInfoClose)");
        this.j = r11;
        r11.setOnClickListener(new g());
        View r12 = findViewById(R.id.stream_type_switch);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.stream_type_switch)");
        this.k = r12;
        r12.setOnClickListener(new h());
        r1.d(r0.getData());
    }

    public static /* synthetic */ void r3(View r0) {
        v3(r0);
    }

    public static /* synthetic */ void s3(View r0) {
        u3(r0);
    }

    public static /* synthetic */ boolean t3(MediaRoomDebugInfoPanel r0, View r1, MotionEvent r2) {
        return y3(r0, r1, r2);
    }

    private static final void u3(View r1) {
        v.r().a(com.yy.framework.core.d.HIDE_LIVE_DEBUG_INFO_PANEL);
    }

    private static final void v3(View r1) {
        z.i().l(com.yy.framework.core.y.a(v2.k));
    }

    public static final /* synthetic */ me.drakeet.multitype.f w3(MediaRoomDebugInfoPanel r0) {
        return r0.l;
    }

    private static final boolean y3(MediaRoomDebugInfoPanel r1, View r2, MotionEvent r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r3.getAction() != 2) goto L7;
        r1.setX(r3.getRawX());
        r1.setY(r3.getRawY());
        return true;
    L7:
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "mediaRoomCid", sourceClass = MediaRoomDebugInfoData.class)
    @Nullable
    public final String onCidUpdated(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        String r5 = (String) r4.o();
        if (r5 == null) goto L5;
        this.g.setText("Cid: " + r5);
        return r5;
    L5:
        return null;
    }

    @KvoMethodAnnotation(name = "debugInfoList", sourceClass = MediaRoomDebugInfoData.class)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void onDebugInfoUpdated(@NotNull com.yy.base.event.kvo.b r9) {
        Intrinsics.checkNotNullParameter(r9, "eventIntent");
        com.yy.base.event.kvo.list.a r0 = (com.yy.base.event.kvo.list.a) r9.o();
        if (r0 == null) goto L43;
        KvoListHelper.a r1 = KvoListHelper.a(r9);
        KvoListHelper.KvoListChangeType r10 = KvoListHelper.b(r9);
        int r11 = a.a[r10.ordinal()];
        int r5 = 0;
        if (r11 != 1) goto L7;
        List<b> r12 = this.m;
        int r4 = r1.a;
        List r2 = r0.subList(r4, r1.b + r4);
        Intrinsics.checkNotNullExpressionValue(r2, "debugInfoList.subList(ns…osition + nsRange.length)");
        ArrayList r6 = new ArrayList(r.w(r2, 10));
        Iterator r3 = r2.iterator();
    L33:
        if (r3.hasNext() == false) goto L35;
        HashMap r7 = (HashMap) r3.next();
        Intrinsics.checkNotNullExpressionValue(r7, "it");
        r6.add(new b(r7, false));
        goto L33
    L35:
        r12.addAll(r4, r6);
        this.l.notifyItemRangeInserted(r1.a, r1.b);
        return;
    L7:
        if (r11 != 2) goto L9;
        this.l.notifyItemRangeChanged(r1.a, r1.b);
        return;
    L9:
        if (r11 != 3) goto L11;
        int r13 = r1.a;
        int r8 = r1.b + r13;
        Iterator<b> r14 = this.m.iterator();
    L23:
        if (r14.hasNext() == false) goto L29;
        r14.next();
        if (r5 >= r8) goto L29;
        if (r5 < r13) goto L28;
        r14.remove();
    L28:
        r5 = r5 + 1;
    L29:
        this.l.notifyItemRangeRemoved(r13, r8 - r13);
        return;
    L11:
        if (r11 != 4) goto L13;
        int r15 = r1.a;
        int r16 = r1.b + r15;
        b r17 = this.m.remove(r15);
        this.m.add(r16, r17);
        me.drakeet.multitype.f r18 = this.l;
        int r19 = r1.a;
        r18.notifyItemMoved(r19, r1.b + r19);
        return;
    L13:
        if (r11 != 5) goto L48;
        me.drakeet.multitype.f r20 = this.l;
        List<b> r21 = this.m;
        r21.clear();
        ArrayList r22 = new ArrayList(r.w(r0, 10));
        Iterator<T> r23 = r0.iterator();
    L17:
        if (r23.hasNext() == false) goto L19;
        HashMap r24 = (HashMap) r23.next();
        Intrinsics.checkNotNullExpressionValue(r24, "it");
        r22.add(new b(r24, false));
        goto L17
    L19:
        r21.addAll(r22);
        r20.y(r21);
        this.l.notifyDataSetChanged();
        return;
    L48:
        return;
    }
}
