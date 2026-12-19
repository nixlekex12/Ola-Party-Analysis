package com.yy.hiyo.translate.base.data.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class JTransTextData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "originText")
    @NotNull
    private final String originText;

    @KvoFieldAnnotation(name = "targetLang")
    @NotNull
    private final String targetLang;

    @KvoFieldAnnotation(name = "transState")
    private int transState;

    @KvoFieldAnnotation(name = "transText")
    @Nullable
    private CharSequence transText;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface State {
    }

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

    public JTransTextData(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "originText");
        Intrinsics.checkNotNullParameter(r3, "targetLang");
        this.originText = r2;
        this.targetLang = r3;
    }

    public static /* synthetic */ void getTransState$annotations() {
    }

    @NotNull
    public final String getOriginText() {
        return this.originText;
    }

    @NotNull
    public final String getTargetLang() {
        return this.targetLang;
    }

    public final int getTransState() {
        return this.transState;
    }

    @Nullable
    public final CharSequence getTransText() {
        return this.transText;
    }

    public final boolean isTranslated() {
        if (this.transText == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final void setTransState(int r1) {
        this.transState = r1;
    }

    public final void setTransText(@Nullable CharSequence r1) {
        this.transText = r1;
    }
}
