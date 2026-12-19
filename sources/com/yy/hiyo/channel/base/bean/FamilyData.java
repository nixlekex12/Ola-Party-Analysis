package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_family_func_call")
    private boolean funcCall;

    @KvoFieldAnnotation(name = "kvo_family_func_coffer")
    private boolean funcCoffer;

    @KvoFieldAnnotation(name = "kvo_family_func_none")
    private boolean funcNone;

    @KvoFieldAnnotation(name = "kvo_family_func_score")
    private boolean funcScore;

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

    public FamilyData() {
    }

    public final boolean getFuncCall() {
        return this.funcCall;
    }

    public final boolean getFuncCoffer() {
        return this.funcCoffer;
    }

    public final boolean getFuncNone() {
        return this.funcNone;
    }

    public final boolean getFuncScore() {
        return this.funcScore;
    }

    public final void setFuncCall(boolean r2) {
        setValue("kvo_family_func_call", Boolean.valueOf(r2));
    }

    public final void setFuncCoffer(boolean r2) {
        setValue("kvo_family_func_coffer", Boolean.valueOf(r2));
    }

    public final void setFuncNone(boolean r2) {
        setValue("kvo_family_func_none", Boolean.valueOf(r2));
    }

    public final void setFuncScore(boolean r2) {
        setValue("kvo_family_func_score", Boolean.valueOf(r2));
    }
}
