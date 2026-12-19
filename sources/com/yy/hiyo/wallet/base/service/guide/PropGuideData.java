package com.yy.hiyo.wallet.base.service.guide;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.itemguide.GuideNotifyUri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class PropGuideData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_guideNotify")
    @Nullable
    private b guideNotify;

    @NotNull
    private List<b> guideNotifyCache;

    @KvoFieldAnnotation(name = "kvo_viewVisible")
    private boolean isViewVisible;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public PropGuideData() {
        this.guideNotifyCache = new ArrayList();
    }

    private final boolean isUnusedReceiveGuideNotify() {
        b r0 = this.guideNotify;
        if (r0 == null) goto L10;
        Intrinsics.e(r0);
        if (r0.c() != GuideNotifyUri.UriGuideFirstReceiveNotify.getValue()) goto L11;
        b r1 = this.guideNotify;
        Intrinsics.e(r1);
        if (r1.a() > 2) goto L12;
        return true;
    L12:
        return false;
    L11:
        return false;
    L10:
        return false;
    }

    public final void addNotify(@NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "notify");
        b r0 = this.guideNotify;
        if (r0 == null) goto L11;
        Intrinsics.e(r0);
        if (r0.c() == r3.c()) goto L11;
        b r1 = this.guideNotify;
        Intrinsics.e(r1);
        if (r1.a() != 1) goto L9;
    L10:
        this.guideNotifyCache.add(r3);
        return;
    L9:
        if (isUnusedReceiveGuideNotify() == true) goto L10;
    L11:
        setGuideNotify(r3);
    }

    @Nullable
    public final b getGuideNotify() {
        return this.guideNotify;
    }

    public final boolean isViewVisible() {
        return this.isViewVisible;
    }

    public final void nextNotify(int r4) {
        boolean r1 = true;
        if ((!this.guideNotifyCache.isEmpty()) == false) goto L6;
        b r5 = this.guideNotifyCache.remove(0);
    L5:
        setGuideNotify(r5);
        return;
    L6:
        b r0 = this.guideNotify;
        if (r0 != null) goto L9;
    L11:
        r1 = false;
    L12:
        if (r1 == false) goto L15;
        r5 = null;
        goto L5
    L15:
        return;
    L9:
        if (r4 != r0.c()) goto L11;
        goto L11
    }

    public final void setGuideNotify(@Nullable b r2) {
        setValue("kvo_guideNotify", r2);
    }

    public final void setViewVisible(boolean r2) {
        setValue("kvo_viewVisible", Boolean.valueOf(r2));
    }

    public final void updateStep(int r4, int r5) {
        b r0 = this.guideNotify;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        if ((!this.guideNotifyCache.isEmpty()) == true) goto L12;
    L18:
        b r6 = this.guideNotify;
        if (r6 == null) goto L23;
        setGuideNotify(new b(r6.c(), r5, r6.b()));
        return;
    L23:
        return;
    L12:
        if (this.guideNotifyCache.get(0).c() == r4) goto L18;
        if (r5 == 1) goto L18;
        if (isUnusedReceiveGuideNotify() == true) goto L18;
        nextNotify(r4);
        return;
    L5:
        if (r0.c() != r4) goto L7;
        r1 = true;
        goto L8
    }
}
